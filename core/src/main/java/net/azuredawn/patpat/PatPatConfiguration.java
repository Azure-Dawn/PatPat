package net.azuredawn.patpat;

import net.labymod.api.addon.AddonConfig;
import net.labymod.api.client.gui.screen.key.Key;
import net.labymod.api.client.gui.screen.widget.widgets.input.KeybindWidget.KeyBindSetting;
import net.labymod.api.client.gui.screen.widget.widgets.input.SwitchWidget.SwitchSetting;
import net.labymod.api.configuration.loader.annotation.ConfigName;
import net.labymod.api.configuration.loader.property.ConfigProperty;

@ConfigName("settings")
public class PatPatConfiguration extends AddonConfig {

  @SwitchSetting
  private final ConfigProperty<Boolean> enabled = new ConfigProperty<>(true);

  @KeyBindSetting
  private final ConfigProperty<Key> patKey = new ConfigProperty<>(Key.R);

  @SwitchSetting
  private final ConfigProperty<Boolean> animateTarget = new ConfigProperty<>(true);

  @SwitchSetting
  private final ConfigProperty<Boolean> animatePattingArm = new ConfigProperty<>(true);

  @SwitchSetting
  private final ConfigProperty<Boolean> requireEmptyHand = new ConfigProperty<>(true);

  @Override
  public ConfigProperty<Boolean> enabled() {
    return this.enabled;
  }

  public ConfigProperty<Key> patKey() {
    return this.patKey;
  }

  public ConfigProperty<Boolean> animateTarget() {
    return this.animateTarget;
  }

  public ConfigProperty<Boolean> animatePattingArm() {
    return this.animatePattingArm;
  }

  public ConfigProperty<Boolean> requireEmptyHand() {
    return this.requireEmptyHand;
  }
}
