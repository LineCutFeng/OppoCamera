package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.os.Build;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CodecSupportConfig.kt */
/* loaded from: classes9.dex */
public final class a74 {

    /* renamed from: a  reason: collision with root package name */
    public static final Bitmap.Config f1812a = Bitmap.Config.ARGB_8888;
    public static final Bitmap.Config b = Bitmap.Config.ALPHA_8;
    public static final Lazy c = LazyKt.lazy(a.INSTANCE);

    /* compiled from: CodecSupportConfig.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(Pattern.matches("qcom", Build.HARDWARE));
        }
    }

    public static boolean a(String str) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(str, "mimeType");
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z && (t0d.k(str) || t0d.l(str) || t0d.o(str) || t0d.i(str))) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 || !((Boolean) c.getValue()).booleanValue()) {
            return false;
        }
        return true;
    }
}
