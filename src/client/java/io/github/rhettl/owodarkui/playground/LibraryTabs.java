package io.github.rhettl.owodarkui.playground;

import io.github.rhettl.owodarkui.playground.tabs.FramesAndTabsTab;
import io.github.rhettl.owodarkui.playground.tabs.InventoryTab;
import io.github.rhettl.owodarkui.playground.tabs.ListWellTab;
import io.github.rhettl.owodarkui.playground.tabs.ThemeTab;

public final class LibraryTabs {
    private LibraryTabs() {}

    public static void register() {
        PlaygroundTabs.register(PlaygroundTabs.LIBRARY_ORDER, context -> new FramesAndTabsTab());
        PlaygroundTabs.register(PlaygroundTabs.LIBRARY_ORDER, InventoryTab::new);
        PlaygroundTabs.register(PlaygroundTabs.LIBRARY_ORDER, context -> new ListWellTab());
        PlaygroundTabs.register(PlaygroundTabs.LIBRARY_ORDER, context -> new ThemeTab());
    }
}
