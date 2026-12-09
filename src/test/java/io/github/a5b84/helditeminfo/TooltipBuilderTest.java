package io.github.a5b84.helditeminfo;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.a5b84.helditeminfo.config.HeldItemInfoConfig;
import java.util.List;
import net.minecraft.network.chat.Component;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;

@ExtendWith(BootstrapExtension.class)
class TooltipBuilderTest {

  @Test
  public void testBuildTooltip() {
    TooltipBuilder builder =
        new TooltipBuilder(
            Mockito.mock(),
            new HeldItemInfoConfig() {
              @Override
              public int maxLines() {
                return 0;
              }
            },
            Mockito.mock(),
            Mockito.mock(),
            false);
    builder.append(Component.literal("Some text"));
    List<Component> tooltip = builder.build();
    assertThat(tooltip).isEmpty();
  }
}
