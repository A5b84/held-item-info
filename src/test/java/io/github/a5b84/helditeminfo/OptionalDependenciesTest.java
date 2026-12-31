package io.github.a5b84.helditeminfo;

import static org.assertj.core.api.Assertions.assertThat;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import io.github.a5b84.helditeminfo.config.HeldItemInfoAutoConfig;
import io.github.a5b84.helditeminfo.config.HeldItemInfoConfig;
import io.github.a5b84.helditeminfo.config.ModMenuIntegration;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.AutoConfigClient;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.gui.screens.Screen;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

class OptionalDependenciesTest {

  @ParameterizedTest(name = "clothConfig={0}, modMenu={1}")
  @CsvSource({
    "true, true",
    "true, false",
    "false, true",
    "false, false",
  })
  void initializesWithOptionalDependencies(
      boolean clothConfigPresent, boolean modMenuPresent, @TempDir Path configDir)
      throws Throwable {
    FabricLoader fabricLoader = Mockito.mock(FabricLoader.class);
    Mockito.when(fabricLoader.isModLoaded("cloth-config2")).thenReturn(clothConfigPresent);
    Mockito.when(fabricLoader.isModLoaded("modmenu")).thenReturn(modMenuPresent);
    Mockito.when(fabricLoader.isDevelopmentEnvironment()).thenReturn(false);
    Mockito.when(fabricLoader.getConfigDir()).thenReturn(configDir);

    try (MockedStatic<FabricLoader> fabricLoaderStatic = Mockito.mockStatic(FabricLoader.class);
        FilteredModClassLoader classLoader =
            new FilteredModClassLoader(clothConfigPresent, modMenuPresent)) {
      fabricLoaderStatic.when(FabricLoader::getInstance).thenReturn(fabricLoader);

      Class<?> heldItemInfoClass = classLoader.loadClass(HeldItemInfo.class.getName());
      Object mod = heldItemInfoClass.getDeclaredConstructor().newInstance();
      invokeUnwrapping(heldItemInfoClass.getMethod("onInitializeClient"), mod);

      Object config = invokeUnwrapping(heldItemInfoClass.getMethod("getConfig"), null);
      assertThat(config).isNotNull();

      if (clothConfigPresent) {
        assertThat(config.getClass().getName()).isEqualTo(HeldItemInfoAutoConfig.class.getName());
        assertThat(configDir.resolve("held-item-info.json")).exists();
      } else {
        assertThat(config.getClass().getName()).isEqualTo(HeldItemInfoConfig.class.getName());
      }

      if (modMenuPresent) {
        Class<?> modMenuIntegrationClass =
            classLoader.loadClass(ModMenuIntegration.class.getName());
        Object integration = modMenuIntegrationClass.getDeclaredConstructor().newInstance();
        Object screenFactory =
            invokeUnwrapping(
                modMenuIntegrationClass.getMethod("getModConfigScreenFactory"), integration);

        Class<?> configScreenFactoryClass =
            classLoader.loadClass(ConfigScreenFactory.class.getName());
        assertThat(configScreenFactoryClass.isInstance(screenFactory)).isTrue();

        if (clothConfigPresent) {
          Class<?> autoConfigClientClass = classLoader.loadClass(AutoConfigClient.class.getName());
          Screen parentScreen = Mockito.mock(Screen.class);
          Screen configScreen = Mockito.mock(Screen.class);
          try (MockedStatic<?> autoConfigClientStatic = Mockito.mockStatic(autoConfigClientClass)) {
            autoConfigClientStatic
                .when(
                    () ->
                        invokeUnwrapping(
                            autoConfigClientClass.getMethod(
                                "getConfigScreen", Class.class, Screen.class),
                            null,
                            config.getClass(),
                            parentScreen))
                .thenReturn((Supplier<Screen>) () -> configScreen);

            Object screen =
                invokeUnwrapping(
                    configScreenFactoryClass.getMethod("create", Screen.class),
                    screenFactory,
                    parentScreen);
            assertThat(screen).isSameAs(configScreen);
          }
        } else {
          Object screen =
              invokeUnwrapping(
                  configScreenFactoryClass.getMethod("create", Screen.class),
                  screenFactory,
                  (Object) null);
          assertThat(screen).isNull();
        }
      }
    }
  }

  private static @Nullable Object invokeUnwrapping(
      Method method, @Nullable Object target, @Nullable Object... args) throws Throwable {
    try {
      return method.invoke(target, args);
    } catch (InvocationTargetException e) {
      throw e.getTargetException();
    }
  }

  private static final class FilteredModClassLoader extends URLClassLoader {

    private final boolean clothConfigPresent;
    private final boolean modMenuPresent;

    private FilteredModClassLoader(boolean clothConfigPresent, boolean modMenuPresent) {
      super(
          buildUrls(clothConfigPresent, modMenuPresent),
          OptionalDependenciesTest.class.getClassLoader());
      this.clothConfigPresent = clothConfigPresent;
      this.modMenuPresent = modMenuPresent;
    }

    private static URL[] buildUrls(boolean clothConfigPresent, boolean modMenuPresent) {
      List<URL> urls = new ArrayList<>();
      urls.add(HeldItemInfo.class.getProtectionDomain().getCodeSource().getLocation());
      if (clothConfigPresent) {
        urls.add(AutoConfig.class.getProtectionDomain().getCodeSource().getLocation());
      }
      if (modMenuPresent) {
        urls.add(ModMenuApi.class.getProtectionDomain().getCodeSource().getLocation());
      }
      return urls.toArray(URL[]::new);
    }

    @Override
    protected Class<?> loadClass(String name, boolean resolve) throws ClassNotFoundException {
      synchronized (getClassLoadingLock(name)) {
        Class<?> loaded = findLoadedClass(name);
        if (loaded != null) {
          return loaded;
        }

        if (!clothConfigPresent && name.startsWith("me.shedaniel.")) {
          throw new ClassNotFoundException(name);
        }
        if (!modMenuPresent && name.startsWith("com.terraformersmc.modmenu.")) {
          throw new ClassNotFoundException(name);
        }

        if (shouldLoadChildFirst(name)) {
          Class<?> c = findClass(name);
          if (resolve) {
            resolveClass(c);
          }
          return c;
        }

        return super.loadClass(name, resolve);
      }
    }

    private boolean shouldLoadChildFirst(String name) {
      return name.startsWith("io.github.a5b84.helditeminfo.")
          || (clothConfigPresent && name.startsWith("me.shedaniel."))
          || (modMenuPresent && name.startsWith("com.terraformersmc.modmenu."));
    }
  }
}
