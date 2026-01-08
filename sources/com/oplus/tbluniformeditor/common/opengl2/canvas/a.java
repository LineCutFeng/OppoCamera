package com.oplus.tbluniformeditor.common.opengl2.canvas;

import com.oplus.aiunit.vision.es7;
import com.oplus.aiunit.vision.gz2;
import com.oplus.aiunit.vision.i61;
import com.oplus.aiunit.vision.m61;
import com.oplus.aiunit.vision.o8j;
import com.oplus.tbluniformeditor.common.opengl2.canvas.GlCanvas;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;

/* compiled from: GlCanvas.kt */
/* loaded from: classes12.dex */
public final class a extends Lambda implements Function1<gz2, GlCanvas<?>> {
    public static final a INSTANCE = new a();

    public a() {
        super(1);
    }

    public final GlCanvas<?> invoke(gz2 gz2) {
        Intrinsics.checkNotNullParameter(gz2, "it");
        String str = gz2.d;
        if (Intrinsics.areEqual(str, Reflection.getOrCreateKotlinClass(i61.class).getSimpleName())) {
            return new i61((es7) gz2);
        }
        if (Intrinsics.areEqual(str, Reflection.getOrCreateKotlinClass(m61.class).getSimpleName())) {
            return new m61((o8j) gz2);
        }
        throw new GlCanvas.GlCanvasException("No corresponding type: " + gz2);
    }
}
