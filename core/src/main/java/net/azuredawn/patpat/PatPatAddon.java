package net.azuredawn.patpat;

import net.labymod.api.addon.LabyAddon;
import net.labymod.api.models.addon.annotation.AddonMain;

@AddonMain
public class PatPatAddon extends LabyAddon<PatPatConfiguration> {

  @Override
  protected void enable() {
    this.registerSettingCategory();
    this.logger().info("PatPat loaded. Interaction and animation port is being developed.");
  }

  @Override
  protected Class<PatPatConfiguration> configurationClass() {
    return PatPatConfiguration.class;
  }
}
