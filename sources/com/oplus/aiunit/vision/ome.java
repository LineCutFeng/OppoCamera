package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OutputVM.kt */
/* loaded from: classes10.dex */
public final class ome extends Lambda implements Function0<String> {
    final /* synthetic */ Float $aperture;
    final /* synthetic */ Float $blurStrength;
    final /* synthetic */ boolean $isFront;
    final /* synthetic */ boolean $isNeedSavePortraitAndFilterInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ome(boolean z, boolean z2, Float f, Float f2) {
        super(0);
        this.$isNeedSavePortraitAndFilterInfo = z;
        this.$isFront = z2;
        this.$aperture = f;
        this.$blurStrength = f2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[collectDataFromPortraitBlur] isNeedSavePortraitAndFilterInfo = " + this.$isNeedSavePortraitAndFilterInfo + " isFront = " + this.$isFront + "  aperture = " + this.$aperture + "  blurStrength = " + this.$blurStrength;
    }
}
