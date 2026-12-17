package dedeadend.killmyapps.util;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;

import androidx.core.content.res.ResourcesCompat;

import java.lang.reflect.Constructor;
import java.util.Locale;

import dedeadend.killmyapps.R;

/** Loads the UKIJ Zilwa typeface and applies it to the UI when the app runs in Uyghur. */
public final class UyghurFont {

    private static Typeface cached;

    private UyghurFont() {
    }

    public static boolean isUyghur(Context context) {
        Configuration config = context.getResources().getConfiguration();
        Locale locale;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N)
            locale = config.getLocales().get(0);
        else
            locale = config.locale;
        return locale != null && "ug".equals(locale.getLanguage());
    }

    public static Typeface get(Context context) {
        if (cached == null) {
            try {
                cached = ResourcesCompat.getFont(context, R.font.ukij_zilwa);
            } catch (Resources.NotFoundException ignored) {
                cached = null;
            }
        }
        return cached;
    }

    /** Call from Activity.onCreate() after super.onCreate() and before setContentView(). */
    public static void install(Activity activity) {
        if (!isUyghur(activity))
            return;
        final Typeface typeface = get(activity);
        if (typeface == null)
            return;
        LayoutInflater inflater = activity.getLayoutInflater();
        final LayoutInflater.Factory2 delegate = inflater.getFactory2();
        inflater.setFactory2(new LayoutInflater.Factory2() {
            @Override
            public View onCreateView(View parent, String name, Context context, AttributeSet attrs) {
                View view = delegate != null ? delegate.onCreateView(parent, name, context, attrs) : null;
                if (view == null && name != null
                        && (name.startsWith("com.google.android.material.") || name.startsWith("androidx.")))
                    view = instantiate(name, context, attrs);
                applyTo(view, typeface);
                return view;
            }

            @Override
            public View onCreateView(String name, Context context, AttributeSet attrs) {
                return onCreateView(null, name, context, attrs);
            }
        });
    }

    private static View instantiate(String name, Context context, AttributeSet attrs) {
        try {
            Class<?> clazz = Class.forName(name);
            Constructor<?> constructor = clazz.getConstructor(Context.class, AttributeSet.class);
            return (View) constructor.newInstance(context, attrs);
        } catch (Throwable ignored) {
            return null;
        }
    }

    private static void applyTo(View view, Typeface typeface) {
        if (!(view instanceof TextView))
            return;
        TextView textView = (TextView) view;
        Typeface old = textView.getTypeface();
        textView.setTypeface(typeface, old != null ? old.getStyle() : Typeface.NORMAL);
    }

    /** Applies the font to views that were created outside the activity layout inflater (e.g. toolbar titles). */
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
        applyTo(view, typeface);
        if (view instanceof android.view.ViewGroup) {
            android.view.ViewGroup group = (android.view.ViewGroup) view;
            for (int i = 0; i < group.getChildCount(); i++)
                applyTree(group.getChildAt(i), typeface);
        }
    }
}
