package io.github.rhettl.owodarkui.playground;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class LibraryTabsTest {
    @Test void bothLoadersUseTheSameTabOrderAndFreshInstancesPerScreen() {
        LibraryTabs.register();
        PlaygroundContext context = index -> { throw new AssertionError("Slots are resolved during layout"); };
        var first = PlaygroundTabs.create(context);
        var second = PlaygroundTabs.create(context);
        assertThat(first).extracting(tab -> tab.getClass().getSimpleName())
                .containsExactly("FramesAndTabsTab", "InventoryTab", "ListWellTab", "ThemeTab");
        assertThat(second).hasSameSizeAs(first);
        for (int i = 0; i < first.size(); i++) assertThat(first.get(i)).isNotSameAs(second.get(i));
    }
}
