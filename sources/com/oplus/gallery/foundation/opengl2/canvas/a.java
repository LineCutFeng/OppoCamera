package com.oplus.gallery.foundation.opengl2.canvas;

import com.oplus.aiunit.vision.fs7;
import com.oplus.aiunit.vision.h61;
import com.oplus.aiunit.vision.hz2;
import com.oplus.aiunit.vision.l61;
import com.oplus.aiunit.vision.p8j;
import com.oplus.gallery.foundation.opengl2.canvas.GlCanvas;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;

/* compiled from: GlCanvas.kt */
/* loaded from: classes9.dex */
public final class a extends Lambda implements Function1<hz2, GlCanvas<?>> {
    public static final a INSTANCE = new a();

    public a() {
        super(1);
    }

    public final GlCanvas<?> invoke(hz2 hz2) {
        Intrinsics.checkNotNullParameter(hz2, "it");
        String str = hz2.d;
        if (Intrinsics.areEqual(str, Reflection.getOrCreateKotlinClass(h61.class).getSimpleName())) {
            return new h61((fs7) hz2);
        }
        if (Intrinsics.areEqual(str, Reflection.getOrCreateKotlinClass(l61.class).getSimpleName())) {
            return new l61((p8j) hz2);
        }
        throw new GlCanvas.GlCanvasException("No corresponding type: " + hz2);
    }
}
