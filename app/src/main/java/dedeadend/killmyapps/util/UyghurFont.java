package dedeadend.killmyapps.util;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;

import androidx.core.content.res.ResourcesCompat;

import java.util.Locale;

import dedeadend.killmyapps.R;

/** Loads the UKIJ Zilwa typeface and applies it to the UI when the app runs in Uyghur. */
public final class UyghurFont {

    private static Typeface cached;
    private static boolean loadFailed;

    private UyghurFont() {
    }

    public static boolean isUyghur(Context context) {
        if (context == null)
            return false;
        Configuration config = context.getResources().getConfiguration();
        Locale locale;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N)
            locale = config.getLocales().get(0);
        else
            locale = config.locale;
        return locale != null && "ug".equals(locale.getLanguage());
    }

    public static Typeface get(Context context) {
        if (cached == null && !loadFailed) {
            try {
                cached = ResourcesCompat.getFont(context, R.font.ukij_zilwa);
            } catch (Throwable ignored) {
                cached = null;
            }
            if (cached == null)
                loadFailed = true;
        }
        return cached;
    }

    /** Applies the Uyghur typeface to every TextView inside an activity window. */
    public static void applyToActivity(Activity activity) {
        if (activity == null)
            return;
        Window window = activity.getWindow();
        if (window == null)
            return;
        applyRecursive(window.getDecorView());
    }

    /** Applies the Uyghur typeface to every TextView inside a dialog window. */
    public static void applyToDialog(Dialog dialog) {
        if (dialog == null)
            return;
        Window window = dialog.getWindow();
        if (window == null)
            return;
        applyRecursive(window.getDecorView());
    }

    /** Applies the font to the given view and all of its TextView descendants. */
    public static void applyRecursive(View root) {
        if (root == null)
            return;
        Context context = root.getContext();
        if (context == null || !isUyghur(context))
            return;
        Typeface typeface = get(context);
        if (typeface == null)
            return;
        applyTree(root, typeface);
    }

    private static void applyTree(View view, Typeface typeface) {
        if (view == null)
            return;
        applyTo(view, typeface);
        if (view instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) view;
            for (int i = 0; i < group.getChildCount(); i++)
                applyTree(group.getChildAt(i), typeface);
        }
    }

    private static void applyTo(View view, Typeface typeface) {
        if (!(view instanceof TextView))
            return;
        TextView textView = (TextView) view;
        Typeface old = textView.getTypeface();
        if (old == typeface)
            return;
        try {
            textView.setTypeface(typeface, old != null ? old.getStyle() : Typeface.NORMAL);
        } catch (Throwable ignored) {
        }
    }
}
