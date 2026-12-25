package net.azuredawn.patpat.listener;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.azuredawn.patpat.PatPatAddon;
import net.labymod.api.Laby;
import net.labymod.api.client.Minecraft;
import net.labymod.api.client.entity.Entity;
import net.labymod.api.client.entity.LivingEntity;
import net.labymod.api.client.entity.player.Player;
import net.labymod.api.client.render.model.entity.HumanoidModel;
import net.labymod.api.event.Phase;
import net.labymod.api.event.Subscribe;
import net.labymod.api.event.client.input.KeyEvent;
import net.labymod.api.event.client.lifecycle.GameTickEvent;
import net.labymod.api.event.client.render.model.entity.HumanoidModelAnimateEvent;

/**
 * Client-only implementation of the core PatPat interaction.
 *
 * Animations are deliberately local: no server plugin, chat relay or custom
 * network packet is used. Each installed client can trigger and render its
 * own PatPat animation.
 */
public final class PatPatListener {

  private static final long PAT_DURATION_TICKS = 16L;
  private static final long PAT_COOLDOWN_TICKS = 4L;
  private static final double MAX_PAT_DISTANCE_SQUARED = 3.5D * 3.5D;

  private final PatPatAddon addon;
  private final Map<UUID, Animation> animations = new ConcurrentHashMap<>();
  private long ticks;
  private long nextPatTick;

  public PatPatListener(PatPatAddon addon) {
    this.addon = addon;
  }

  @Subscribe
  public void onKeyPress(KeyEvent event) {
    if (event.state() != KeyEvent.State.PRESS || !this.addon.configuration().enabled().get()) {
      return;
    }

    if (!event.key().equals(this.addon.configuration().patKey().get())) {
      return;
    }

    Minecraft minecraft = Laby.labyAPI().minecraft();
    if (!minecraft.isIngame()) {
      return;
    }

    if (this.ticks < this.nextPatTick) {
      return;
    }

    Entity target = minecraft.getTargetEntity();
    Player player = minecraft.getClientPlayer();
    if (!(target instanceof LivingEntity livingTarget) || player == null) {
      return;
    }

    if (player.getDistanceSquared(target) > MAX_PAT_DISTANCE_SQUARED) {
      return;
    }

    if (this.addon.configuration().requireEmptyHand().get()
        && player.getMainHandItemStack().getSize() > 0) {
      return;
    }

    long started = this.ticks;
    this.animations.put(livingTarget.getUniqueId(), new Animation(started, false));
    this.animations.put(player.getUniqueId(), new Animation(started, true));
    this.nextPatTick = this.ticks + PAT_COOLDOWN_TICKS;
  }

  @Subscribe
  public void onTick(GameTickEvent event) {
    if (event.phase() != Phase.POST) {
      return;
    }

    this.ticks++;
    this.animations.entrySet().removeIf(entry ->
        this.ticks - entry.getValue().startedAt() > PAT_DURATION_TICKS);
  }

  @Subscribe
  public void onHumanoidModelAnimate(HumanoidModelAnimateEvent event) {
    if (event.phase() == Phase.PRE) {
      event.model().reset();
      return;
    }

    if (!this.addon.configuration().enabled().get()) {
      return;
    }

    Animation animation = this.animations.get(event.livingEntity().getUniqueId());
    if (animation == null) {
      return;
    }

    float progress = Math.min(1.0F,
        (float) (this.ticks - animation.startedAt()) / (float) PAT_DURATION_TICKS);
    // Three smooth downward pats are played over the interaction window.
    // Clamping the sine wave to zero keeps the arm relaxed between strokes.
    float patPulse = Math.max(0.0F, (float) Math.sin(progress * Math.PI * 3.0F));
    float recovery = patPulse * patPulse;
    HumanoidModel model = event.model();

    if (animation.patter()) {
      if (this.addon.configuration().animatePattingArm().get()) {
        float armPitch = -0.85F - recovery * 1.05F;
        float armRoll = -0.10F - patPulse * 0.18F;
        model.getRightArm().getAnimationTransformation().setRotation(armPitch, 0.0F, armRoll);
      }
      return;
    }

    if (this.addon.configuration().animateTarget().get()) {
      // The target reacts to every pat with a short nod and a subtle body recoil.
      float headNod = patPulse * 0.16F;
      float bodyRecoil = patPulse * 0.025F;
      model.getHead().getAnimationTransformation().setTranslation(0.0F, recovery * 1.8F, 0.0F);
      model.getHead().getAnimationTransformation().setRotation(headNod, 0.0F, patPulse * 0.035F);
      model.getBody().getAnimationTransformation().setTranslation(0.0F, recovery * 0.3F, 0.0F);
      model.getBody().getAnimationTransformation().setRotation(bodyRecoil, 0.0F, 0.0F);
    }
  }

  private record Animation(long startedAt, boolean patter) {
  }
}
