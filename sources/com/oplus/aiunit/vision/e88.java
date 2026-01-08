package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineAssemblerUtil.kt */
/* loaded from: classes9.dex */
public final class e88 extends Lambda implements Function1<AvEffect, CharSequence> {
    public static final e88 INSTANCE = new e88();

    public e88() {
        super(1);
    }

    public final CharSequence invoke(AvEffect avEffect) {
        Intrinsics.checkNotNullParameter(avEffect, "it");
        return avEffect.b();
    }
}
