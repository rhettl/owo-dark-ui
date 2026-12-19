package io.github.rhettl.owodarkui;

import io.github.rhettl.owodarkui.playground.PlaygroundScreen;
import io.github.rhettl.owodarkui.playground.LibraryTabs;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.gui.screens.MenuScreens;

/** Client entrypoint: binds the playground screen and registers the library's own tabs. */
public final class OwoDarkUiClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        MenuScreens.register(OwoDarkUi.PLAYGROUND_MENU, PlaygroundScreen::new);

        LibraryTabs.register();
    }
}
