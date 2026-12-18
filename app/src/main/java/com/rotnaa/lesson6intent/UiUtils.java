package com.rotnaa.lesson6intent;

import android.view.View;

import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;

/**
 * Shared UI and intent input helpers for Lesson6Intent activities.
 */
final class UiUtils {

    static final String DEFAULT_WEB_URL = "https://www.google.com";

    private UiUtils() {
    }

    /**
     * Enables edge-to-edge rendering, inflates the content view, and pads the root container
     * for system bars and IME insets.
     */
    static void setContentViewEdgeToEdge(
            @NonNull AppCompatActivity activity,
            @LayoutRes int layoutResId,
            @IdRes int rootViewId
    ) {
        WindowCompat.enableEdgeToEdge(activity.getWindow());
        activity.setContentView(layoutResId);
        View rootView = activity.findViewById(rootViewId);
        ViewCompat.setOnApplyWindowInsetsListener(rootView, (v, insets) -> {
            Insets systemAndIme = insets.getInsets(
                    WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.ime()
            );
            v.setPadding(
                    systemAndIme.left,
                    systemAndIme.top,
                    systemAndIme.right,
                    systemAndIme.bottom
            );
            return insets;
        });
    }

    /**
     * Trims user input and ensures a valid HTTP(S) scheme, falling back to Google when empty.
     */
    @NonNull
    static String normalizeWebUrl(@Nullable String rawInput) {
        String trimmed = rawInput == null ? "" : rawInput.trim();
        if (trimmed.isEmpty()) {
            return DEFAULT_WEB_URL;
        }
        String lower = trimmed.toLowerCase(Locale.ROOT);
        if (lower.startsWith("http://")) {
            return "http://" + trimmed.substring("http://".length());
        }
        if (lower.startsWith("https://")) {
            return "https://" + trimmed.substring("https://".length());
        }
        return "https://" + trimmed;
    }
}
