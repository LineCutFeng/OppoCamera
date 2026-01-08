package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.Window;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.oplus.gallery.foundation.ui.R$dimen;
import com.oplus.gallery.foundation.ui.UILog;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SystemBarController.kt */
/* loaded from: classes9.dex */
public final class qol {
    public static final void a(una una, Window window, String str) {
        if (window == null) {
            StringBuilder b = zm7.b(str, ". class:");
            b.append(una.getClass().getSimpleName());
            b.append(". window is null.");
            UILog.f13995a.w("SystemBarController", b.toString(), null);
        }
    }

    public static final boolean b(View view) {
        Resources resources;
        WindowInsetsCompat rootWindowInsets;
        Context applicationContext;
        Intrinsics.checkNotNullParameter(view, "<this>");
        f(view, "hasVirtualKey");
        Context context = view.getContext();
        if (context == null || (applicationContext = context.getApplicationContext()) == null) {
            resources = null;
        } else {
            resources = applicationContext.getResources();
        }
        if (resources == null || (rootWindowInsets = ViewCompat.getRootWindowInsets(view.getRootView())) == null || c(rootWindowInsets, true) < resources.getDimensionPixelSize(R$dimen.min_virtual_key_height)) {
            return false;
        }
        return true;
    }

    public static final int c(WindowInsetsCompat windowInsetsCompat, boolean z) {
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "<this>");
        Insets d = d(windowInsetsCompat, z);
        return ComparisonsKt.maxOf(d.left, d.top, d.right, d.bottom);
    }

    public static final Insets d(WindowInsetsCompat windowInsetsCompat, boolean z) {
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "<this>");
        if (z) {
            Insets insetsIgnoringVisibility = windowInsetsCompat.getInsetsIgnoringVisibility(WindowInsetsCompat.Type.navigationBars());
            Intrinsics.checkNotNull(insetsIgnoringVisibility);
            return insetsIgnoringVisibility;
        }
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.navigationBars());
        Intrinsics.checkNotNull(insets);
        return insets;
    }

    public static final int e(WindowInsetsCompat windowInsetsCompat, boolean z) {
        Insets insets;
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "<this>");
        if (z) {
            insets = windowInsetsCompat.getInsetsIgnoringVisibility(WindowInsetsCompat.Type.statusBars());
            Intrinsics.checkNotNull(insets);
        } else {
            insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.statusBars());
            Intrinsics.checkNotNull(insets);
        }
        return insets.top;
    }

    public static final void f(View view, String str) {
        if (ViewCompat.getRootWindowInsets(view) == null) {
            StringBuilder b = zm7.b(str, ". rootWindowInsets is null, rootViewAttached=");
            b.append(view.getRootView().isAttachedToWindow());
            UILog.f13995a.w("SystemBarController", b.toString(), null);
        }
    }
}
