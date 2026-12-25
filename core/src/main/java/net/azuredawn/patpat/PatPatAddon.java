package net.azuredawn.patpat;

import net.labymod.api.addon.LabyAddon;
import net.labymod.api.models.addon.annotation.AddonMain;

@AddonMain
public class PatPatAddon extends LabyAddon<PatPatConfiguration> {

  @Override
  protected void enable() {
    this.registerSettingCategory();
    this.logger().info(
        "PatPat LabyMod shell loaded. The original hand renderer and multiplayer logic "
            + "are provided by the separate Fabric 1.21.11 companion mod."
    );
  }

  @Override
  protected Class<PatPatConfiguration> configurationClass() {
    return PatPatConfiguration.class;
  }
}
