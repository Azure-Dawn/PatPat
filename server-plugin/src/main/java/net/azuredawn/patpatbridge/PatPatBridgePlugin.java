package net.azuredawn.patpatbridge;

import java.io.ByteArrayOutputStream;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.plugin.messaging.PluginMessageListener;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * Paper bridge for the original PatPat V2 wire protocol.
 *
 * Client -> server: patpat:pat_entity_c2s_packet_v2 (VarInt target entity id)
 * Server -> client: patpat:pat_entity_s2c_packet_v2 (VarInt target id, VarInt patter id)
 */
public final class PatPatBridgePlugin extends JavaPlugin implements PluginMessageListener {

    private static final String C2S_CHANNEL = "patpat:pat_entity_c2s_packet_v2";
    private static final String S2C_CHANNEL = "patpat:pat_entity_s2c_packet_v2";
    private static final double MAX_DISTANCE_SQUARED = 4.5D * 4.5D;
    private static final double MAX_BROADCAST_DISTANCE_SQUARED = 128.0D * 128.0D;
    private static final long COOLDOWN_NANOS = 200_000_000L;

    private final Map<UUID, Long> lastPatAt = new ConcurrentHashMap<>();

    @Override
    public void onEnable() {
        Bukkit.getMessenger().registerIncomingPluginChannel(this, C2S_CHANNEL, this);
        Bukkit.getMessenger().registerOutgoingPluginChannel(this, S2C_CHANNEL);
        getLogger().info("PatPat V2 bridge enabled. Waiting for compatible PatPat clients.");
    }

    @Override
    public void onDisable() {
        Bukkit.getMessenger().unregisterIncomingPluginChannel(this);
        Bukkit.getMessenger().unregisterOutgoingPluginChannel(this);
        lastPatAt.clear();
    }

    @Override
    public void onPluginMessageReceived(String channel, Player sender, byte[] message) {
        if (!C2S_CHANNEL.equals(channel) || !sender.isOnline() || sender.isDead()) {
            return;
        }

        final int targetId;
        try {
            VarIntReader reader = new VarIntReader(message);
            targetId = reader.read();
            if (!reader.isAtEnd()) {
                return;
            }
        } catch (IllegalArgumentException exception) {
            getLogger().warning("Rejected malformed PatPat packet from " + sender.getName());
            return;
        }

        long now = System.nanoTime();
        Long previous = lastPatAt.get(sender.getUniqueId());
        if (previous != null && now - previous < COOLDOWN_NANOS) {
            return;
        }

        Entity entity = findEntity(sender.getWorld(), targetId);
        if (!(entity instanceof LivingEntity target) || target.isDead() || target.isInvisible()) {
            return;
        }
        if (sender.getLocation().distanceSquared(target.getLocation()) > MAX_DISTANCE_SQUARED) {
            return;
        }

        lastPatAt.put(sender.getUniqueId(), now);
        byte[] response = encodeVarInts(target.getEntityId(), sender.getEntityId());
        World world = target.getWorld();
        for (Player recipient : world.getPlayers()) {
            if (recipient.equals(sender) || !recipient.isOnline()) {
                continue;
            }
            if (recipient.getLocation().distanceSquared(target.getLocation()) > MAX_BROADCAST_DISTANCE_SQUARED) {
                continue;
            }
            if (!recipient.getListeningPluginChannels().contains(S2C_CHANNEL)) {
                continue;
            }
            recipient.sendPluginMessage(this, S2C_CHANNEL, response);
        }
    }

    private static Entity findEntity(World world, int entityId) {
        for (Entity entity : world.getEntities()) {
            if (entity.getEntityId() == entityId) {
                return entity;
            }
        }
        return null;
    }

    private static byte[] encodeVarInts(int... values) {
        ByteArrayOutputStream output = new ByteArrayOutputStream(values.length * 2);
        for (int value : values) {
            do {
                int part = value & 0x7F;
                value >>>= 7;
                if (value != 0) {
                    part |= 0x80;
                }
                output.write(part);
            } while (value != 0);
        }
        return output.toByteArray();
    }

    private static final class VarIntReader {
        private final byte[] data;
        private int index;

        private VarIntReader(byte[] data) {
            this.data = data;
        }

        private int read() {
            int result = 0;
            int position = 0;
            byte current;
            do {
                if (index >= data.length || position >= 35) {
                    throw new IllegalArgumentException("Invalid VarInt");
                }
                current = data[index++];
                result |= (current & 0x7F) << position;
                position += 7;
            } while ((current & 0x80) != 0);
            return result;
        }

        private boolean isAtEnd() {
            return index == data.length;
        }
    }
}
