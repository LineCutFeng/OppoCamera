package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.preview.ColorSpec;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: KotlinExt.kt */
/* loaded from: classes8.dex */
public final class zfb {
    public static final yfb a(ColorSpec colorSpec, Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "observer");
        return c(colorSpec, new xfb(function1), false, false);
    }

    public static final yfb b(Object obj, Function2 function2) {
        Intrinsics.checkNotNullParameter(function2, "observer");
        return c(obj, function2, false, false);
    }

    public static final yfb c(Object obj, Function2 function2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(function2, "observer");
        return new yfb(obj, function2, z, z2);
    }
}
