package io.github.a5b84.helditeminfo.config;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import io.github.a5b84.helditeminfo.HeldItemInfo;

public class ModMenuIntegration implements ModMenuApi {

  @Override
  public ConfigScreenFactory<?> getModConfigScreenFactory() {
    if (HeldItemInfo.USE_CLOTH_CONFIG) {
      try {
        return (ConfigScreenFactory<?>)
            HeldItemInfoConfig.getAutoConfigClass()
                .getDeclaredMethod("getConfigScreenFactory")
                .invoke(null);
      } catch (ReflectiveOperationException e) {
        throw new RuntimeException(e);
      }
    } else {
      return ModMenuApi.super.getModConfigScreenFactory();
    }
  }
}
