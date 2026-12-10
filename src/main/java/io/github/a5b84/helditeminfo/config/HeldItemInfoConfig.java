package io.github.a5b84.helditeminfo.config;

import static io.github.a5b84.helditeminfo.Util.FONT_HEIGHT;

import java.util.Collections;
import java.util.Set;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.resources.Identifier;

public class HeldItemInfoConfig {

  // General stuff

  public int maxLines() {
    return 6;
  }

  public int maxLineLength() {
    return 48;
  }

  public boolean respectHideFlags() {
    return true;
  }

  public int lineHeight() {
    return FONT_HEIGHT - 1;
  }

  public float offsetPerExtraLine() {
    return .3334f;
  }

  public int itemNameSpacing() {
    return 2;
  }

  public int verticalOffset() {
    return 0;
  }

  public float baseFadeDuration() {
    return 2;
  }

  public float fadeDurationPerExtraLine() {
    return 0.2f;
  }

  public boolean preventOverlap() {
    return true;
  }

  public TextBackgroundVisiblity tooltipBackgroundVisibility() {
    return TextBackgroundVisiblity.VANILLA;
  }

  // Toggles

  public boolean showName() {
    return true;
  }

  public boolean showEnchantments() {
    return true;
  }

  public boolean showPotionEffects() {
    return true;
  }

  public boolean showContainerContent() {
    return true;
  }

  public boolean mergeSimilarContainerItems() {
    return true;
  }

  public boolean showFireworkAttributes() {
    return true;
  }

  public boolean showCommandBlockInfo() {
    return true;
  }

  public int maxCommandLines() {
    return 2;
  }

  public boolean showBeehiveContent() {
    return true;
  }

  public boolean showSpawnerEntity() {
    return true;
  }

  public boolean showCrossbowProjectiles() {
    return true;
  }

  public boolean showLore() {
    return true;
  }

  public int maxLoreLines() {
    return 3;
  }

  public boolean showUnbreakable() {
    return true;
  }

  public boolean showSignText() {
    return true;
  }

  public boolean showMusicDiscDescription() {
    return true;
  }

  public boolean showPaintingDescription() {
    return true;
  }

  public boolean showGoatHornInstrument() {
    return true;
  }

  public boolean showBookMeta() {
    return true;
  }

  public boolean showFilledMapId() {
    return false;
  }

  public boolean showEntityBucketContent() {
    return true;
  }

  public boolean showBlockState() {
    return true;
  }

  public boolean showHiddenLinesCount() {
    return true;
  }

  public Set<Identifier> filteredEnchantments() {
    return Collections.emptySet();
  }

  // Enchantments

  public boolean showOnlyFilteredEnchantments() {
    return false;
  }

  @SuppressWarnings("unchecked")
  public static Class<? extends HeldItemInfoConfig> getAutoConfigClass()
      throws ClassNotFoundException {
    return (Class<? extends HeldItemInfoConfig>)
        HeldItemInfoConfig.class
            .getClassLoader()
            .loadClass("io.github.a5b84.helditeminfo.config.HeldItemInfoAutoConfig");
  }

  public enum TextBackgroundVisiblity {
    VANILLA,
    ALWAYS,
    NEVER;

    @Override
    public String toString() {
      return I18n.get(
          "text.autoconfig.held-item-info.option.tooltipBackgroundVisibility." + name());
    }
  }
}
