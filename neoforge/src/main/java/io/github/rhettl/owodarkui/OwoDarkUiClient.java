package io.github.rhettl.owodarkui;

import io.github.rhettl.owodarkui.playground.PlaygroundScreen;
import io.github.rhettl.owodarkui.playground.LibraryTabs;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;

@Mod(value = "rhettl_owo_dark_ui", dist = Dist.CLIENT)
public final class OwoDarkUiClient {
    public OwoDarkUiClient(IEventBus bus) {
        bus.addListener((RegisterMenuScreensEvent event) -> {
            event.register(OwoDarkUi.PLAYGROUND_MENU, PlaygroundScreen::new);
            LibraryTabs.register();
        });
    }
}
