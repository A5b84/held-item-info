package io.github.a5b84.helditeminfo.config;

import io.github.a5b84.helditeminfo.HeldItemInfo;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.AutoConfigClient;
import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.ConfigHolder;
import me.shedaniel.autoconfig.annotation.Config;
import me.shedaniel.autoconfig.annotation.ConfigEntry;
import me.shedaniel.autoconfig.serializer.GsonConfigSerializer;
import net.minecraft.IdentifierException;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.resources.Identifier;
import net.minecraft.world.InteractionResult;
import org.jspecify.annotations.Nullable;

/** Config class for use with AutoConfig. */
@SuppressWarnings({"FieldMayBeFinal", "CanBeFinal"})
@Config(name = HeldItemInfo.MOD_ID)
public class HeldItemInfoAutoConfig extends HeldItemInfoConfig implements ConfigData {

  @ConfigEntry.BoundedDiscrete(min = 0, max = 40)
  @ConfigEntry.Gui.Tooltip
  private int maxLines = super.maxLines();

  @ConfigEntry.BoundedDiscrete(max = 240)
  @ConfigEntry.Gui.Tooltip(count = 2)
  private int maxLineLength = super.maxLineLength();

  @ConfigEntry.Gui.Tooltip private boolean respectHideFlags = super.respectHideFlags();

  @ConfigEntry.Gui.Tooltip private int lineHeight = super.lineHeight();

  @ConfigEntry.Gui.Tooltip(count = 2)
  private float offsetPerExtraLine = super.offsetPerExtraLine();

  @ConfigEntry.Gui.Tooltip private int itemNameSpacing = super.itemNameSpacing();
  private int verticalOffset = super.verticalOffset();
  @ConfigEntry.Gui.Tooltip private float baseFadeDuration = super.baseFadeDuration();

  @ConfigEntry.Gui.Tooltip
  private float fadeDurationPerExtraLine = super.fadeDurationPerExtraLine();

  @ConfigEntry.Gui.Tooltip(count = 2)
  private boolean preventOverlap = super.preventOverlap();

  @ConfigEntry.Gui.Tooltip(count = 2)
  @ConfigEntry.Gui.EnumHandler(option = ConfigEntry.Gui.EnumHandler.EnumDisplayOption.BUTTON)
  private TextBackgroundVisiblity tooltipBackgroundVisibility = super.tooltipBackgroundVisibility();

  @ConfigEntry.Gui.PrefixText private boolean showName = super.showName();
  private boolean showEnchantments = super.showEnchantments();
  private boolean showPotionEffects = super.showPotionEffects();
  private boolean showContainerContent = super.showContainerContent();
  private boolean mergeSimilarContainerItems = super.mergeSimilarContainerItems();
  private boolean showFireworkAttributes = super.showFireworkAttributes();
  private boolean showCommandBlockInfo = super.showCommandBlockInfo();

  @ConfigEntry.BoundedDiscrete(max = 40)
  @ConfigEntry.Gui.Tooltip
  private int maxCommandLines = super.maxCommandLines();

  private boolean showBeehiveContent = super.showBeehiveContent();
  private boolean showSpawnerEntity = super.showSpawnerEntity();
  private boolean showCrossbowProjectiles = super.showCrossbowProjectiles();
  private boolean showLore = super.showLore();

  @ConfigEntry.BoundedDiscrete(max = 40)
  private int maxLoreLines = super.maxLoreLines();

  private boolean showUnbreakable = super.showUnbreakable();
  private boolean showSignText = super.showSignText();
  private boolean showMusicDiscDescription = super.showMusicDiscDescription();
  private boolean showPaintingDescription = super.showPaintingDescription();
  private boolean showGoatHornInstrument = super.showGoatHornInstrument();
  private boolean showBookMeta = super.showBookMeta();
  private boolean showFilledMapId = super.showFilledMapId();
  private boolean showEntityBucketContent = super.showEntityBucketContent();
  @ConfigEntry.Gui.Tooltip private boolean showBlockState = super.showBlockState();
  private boolean showHiddenLinesCount = super.showHiddenLinesCount();

  @ConfigEntry.Category("enchantments")
  @ConfigEntry.Gui.Tooltip(count = 2)
  private boolean showOnlyFilteredEnchantments = super.showOnlyFilteredEnchantments();

  @ConfigEntry.Category("enchantments")
  @ConfigEntry.Gui.Tooltip(count = 2)
  private List<String> filteredEnchantments =
      super.filteredEnchantments().stream().map(Identifier::toString).toList();

  @ConfigEntry.Gui.Excluded
  private final transient Set<Identifier> filteredEnchantmentIds = new HashSet<>();

  @Override
  public int maxLines() {
    return maxLines;
  }

  @Override
  public int maxLineLength() {
    return maxLineLength;
  }

  @Override
  public boolean respectHideFlags() {
    return respectHideFlags;
  }

  @Override
  public int lineHeight() {
    return lineHeight;
  }

  @Override
  public float offsetPerExtraLine() {
    return offsetPerExtraLine;
  }

  @Override
  public int itemNameSpacing() {
    return itemNameSpacing;
  }

  @Override
  public int verticalOffset() {
    return verticalOffset;
  }

  @Override
  public float baseFadeDuration() {
    return baseFadeDuration;
  }

  @Override
  public float fadeDurationPerExtraLine() {
    return fadeDurationPerExtraLine;
  }

  @Override
  public boolean preventOverlap() {
    return preventOverlap;
  }

  @Override
  public TextBackgroundVisiblity tooltipBackgroundVisibility() {
    return tooltipBackgroundVisibility;
  }

  @Override
  public boolean showName() {
    return showName;
  }

  @Override
  public boolean showEnchantments() {
    return showEnchantments;
  }

  @Override
  public boolean showPotionEffects() {
    return showPotionEffects;
  }

  @Override
  public boolean showContainerContent() {
    return showContainerContent;
  }

  @Override
  public boolean mergeSimilarContainerItems() {
    return mergeSimilarContainerItems;
  }

  @Override
  public boolean showFireworkAttributes() {
    return showFireworkAttributes;
  }

  @Override
  public boolean showCommandBlockInfo() {
    return showCommandBlockInfo;
  }

  @Override
  public int maxCommandLines() {
    return maxCommandLines;
  }

  @Override
  public boolean showBeehiveContent() {
    return showBeehiveContent;
  }

  @Override
  public boolean showSpawnerEntity() {
    return showSpawnerEntity;
  }

  @Override
  public boolean showCrossbowProjectiles() {
    return showCrossbowProjectiles;
  }

  @Override
  public boolean showLore() {
    return showLore;
  }

  @Override
  public int maxLoreLines() {
    return maxLoreLines;
  }

  @Override
  public boolean showUnbreakable() {
    return showUnbreakable;
  }

  @Override
  public boolean showSignText() {
    return showSignText;
  }

  @Override
  public boolean showMusicDiscDescription() {
    return showMusicDiscDescription;
  }

  @Override
  public boolean showPaintingDescription() {
    return showPaintingDescription;
  }

  @Override
  public boolean showGoatHornInstrument() {
    return showGoatHornInstrument;
  }

  @Override
  public boolean showBookMeta() {
    return showBookMeta;
  }

  @Override
  public boolean showFilledMapId() {
    return showFilledMapId;
  }

  @Override
  public boolean showEntityBucketContent() {
    return showEntityBucketContent;
  }

  @Override
  public boolean showBlockState() {
    return showBlockState;
  }

  @Override
  public boolean showHiddenLinesCount() {
    return showHiddenLinesCount;
  }

  @Override
  public boolean showOnlyFilteredEnchantments() {
    return showOnlyFilteredEnchantments;
  }

  @Override
  public Set<Identifier> filteredEnchantments() {
    return filteredEnchantmentIds;
  }

  private void onSavedOrLoaded() {
    updateFilteredEnchantmentIds();
  }

  private void updateFilteredEnchantmentIds() {
    filteredEnchantmentIds.clear();

    for (String id : filteredEnchantments) {
      try {
        filteredEnchantmentIds.add(Identifier.parse(id));
      } catch (IdentifierException e) {
        HeldItemInfo.LOGGER.error("[Held Item Info] Invalid enchantment identifier '{}'", id, e);
      }
    }
  }

  @SuppressWarnings("unused") // Used through reflection
  public static HeldItemInfoAutoConfig registerAndGet() {
    ConfigHolder<HeldItemInfoAutoConfig> holder =
        AutoConfig.register(HeldItemInfoAutoConfig.class, GsonConfigSerializer::new);

    holder.registerSaveListener((_, config) -> {
      config.onSavedOrLoaded();
      return InteractionResult.SUCCESS;
    });

    holder.registerLoadListener((_, config) -> {
      config.onSavedOrLoaded();
      return InteractionResult.SUCCESS;
    });

    HeldItemInfoAutoConfig config = holder.getConfig();
    config.onSavedOrLoaded();
    return config;
  }

  @SuppressWarnings("unused") // Used through reflection
  public static Function<@Nullable Screen, Screen> getConfigScreenFactory() {
    return parent -> AutoConfigClient.getConfigScreen(HeldItemInfoAutoConfig.class, parent).get();
  }
}
