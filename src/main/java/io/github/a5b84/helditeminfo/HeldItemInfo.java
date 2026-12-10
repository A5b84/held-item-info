package io.github.a5b84.helditeminfo;

import io.github.a5b84.helditeminfo.config.HeldItemInfoConfig;
import java.util.Objects;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.loader.api.FabricLoader;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HeldItemInfo implements ClientModInitializer {

  public static final String MOD_ID = "held-item-info";
  public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
  public static final boolean USE_CLOTH_CONFIG =
      FabricLoader.getInstance().isModLoaded("cloth-config2");

  @Nullable private static HeldItemInfoConfig config;

  @Override
  public void onInitializeClient() {
    if (USE_CLOTH_CONFIG) {
      try {
        config =
            (HeldItemInfoConfig)
                HeldItemInfoConfig.getAutoConfigClass()
                    .getDeclaredMethod("registerAndGet")
                    .invoke(null);
      } catch (ReflectiveOperationException e) {
        throw new RuntimeException(e);
      }
    } else {
      config = new HeldItemInfoConfig();
    }

    if (FabricLoader.getInstance().isDevelopmentEnvironment()) {
      ClientCommandRegistrationCallback.EVENT.register(
          (dispatcher, _) -> HeldItemInfoDebugCommand.register(dispatcher));
    }
  }

  public static HeldItemInfoConfig getConfig() {
    return Objects.requireNonNull(config);
  }
}
