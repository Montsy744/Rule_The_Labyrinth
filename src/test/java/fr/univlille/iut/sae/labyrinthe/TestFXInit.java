package fr.univlille.iut.sae.labyrinthe;

import java.util.concurrent.atomic.AtomicBoolean;
import javafx.application.Platform;

public final class TestFXInit {
    private static final AtomicBoolean initialized = new AtomicBoolean(false);

    private TestFXInit() {}

    public static void init() {
        if (initialized.get()) return;

        String ci = System.getenv("CI");
        String gitlabCi = System.getenv("GITLAB_CI");
        if ("true".equalsIgnoreCase(ci) || "true".equalsIgnoreCase(gitlabCi)) {
            initialized.set(true);
            return;
        }

        try {
            Platform.startup(() -> {});
        } catch (IllegalStateException ignored) {
        } catch (Throwable t) {

        }

        initialized.set(true);
    }
}
