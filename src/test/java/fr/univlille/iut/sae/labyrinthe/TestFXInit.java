package fr.univlille.iut.sae.labyrinthe;

import java.util.concurrent.atomic.AtomicBoolean;
import javafx.application.Platform;

public final class TestFXInit {
    private static final AtomicBoolean initialized = new AtomicBoolean(false);

    private TestFXInit() {}

    public static void init() {
        if (initialized.get()) return;
        try {
            Platform.startup(() -> {});
        } catch (IllegalStateException ignored) {
            // toolkit already initialized
        }
        initialized.set(true);
    }
}

