package com.oplus.aiunit.vision;

import android.os.Build;
import androidx.annotation.ChecksSdkIntAtLeast;

/* compiled from: TranslateUtils.kt */
/* loaded from: classes5.dex */
public final class vvm {

    /* renamed from: a  reason: collision with root package name */
    public static Boolean f11441a;
    @ChecksSdkIntAtLeast(api = 34)
    public static final boolean b;

    static {
        boolean z;
        if (Build.VERSION.SDK_INT > 33) {
            z = true;
        } else {
            z = false;
        }
        b = z;
    }
}
