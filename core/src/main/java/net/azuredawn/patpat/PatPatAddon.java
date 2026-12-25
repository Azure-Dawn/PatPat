package net.azuredawn.patpat;

import net.labymod.api.addon.LabyAddon;
import net.labymod.api.models.addon.annotation.AddonMain;
import net.azuredawn.patpat.listener.PatPatListener;

@AddonMain
public class PatPatAddon extends LabyAddon<PatPatConfiguration> {

  @Override
  protected void enable() {
    this.registerSettingCategory();
    this.registerListener(new PatPatListener(this));
    this.logger().info("PatPat enabled: local pat interaction and animation are ready.");
  }

  @Override
  protected Class<PatPatConfiguration> configurationClass() {
    return PatPatConfiguration.class;
  }
}
