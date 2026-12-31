package io.github.a5b84.helditeminfo.config;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import io.github.a5b84.helditeminfo.HeldItemInfo;
import java.util.function.Function;
import net.minecraft.client.gui.screens.Screen;
import org.jspecify.annotations.Nullable;

public class ModMenuIntegration implements ModMenuApi {

  @Override
  public ConfigScreenFactory<?> getModConfigScreenFactory() {
    if (HeldItemInfo.USE_CLOTH_CONFIG) {
      try {
        @SuppressWarnings("unchecked")
        Function<@Nullable Screen, Screen> configScreenFactory =
            (Function<@Nullable Screen, Screen>)
                HeldItemInfoConfig.getAutoConfigClass()
                    .getDeclaredMethod("getConfigScreenFactory")
                    .invoke(null);
        return configScreenFactory::apply;
      } catch (ReflectiveOperationException e) {
        throw new RuntimeException(e);
      }
    } else {
      return ModMenuApi.super.getModConfigScreenFactory();
    }
  }
}
