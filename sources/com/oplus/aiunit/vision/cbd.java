package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.hardware.hdr.MaskAnimationManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MultiBrightenAreaScheduler.kt */
/* loaded from: classes9.dex */
public final class cbd extends Lambda implements Function0<MaskAnimationManager> {
    public static final cbd INSTANCE = new cbd();

    public cbd() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final MaskAnimationManager invoke() {
        return new MaskAnimationManager();
    }
}
