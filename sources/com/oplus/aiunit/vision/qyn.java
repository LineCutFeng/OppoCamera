package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkReadUtil.kt */
/* loaded from: classes10.dex */
public final class qyn extends Lambda implements Function0<String> {
    final /* synthetic */ String $deviceName;
    final /* synthetic */ boolean $isHasselPhoto;
    final /* synthetic */ boolean $isLumoPhoto;
    final /* synthetic */ qlc $item;
    final /* synthetic */ int $subWatermarkType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qyn(String str, boolean z, int i, boolean z2, qlc qlc) {
        super(0);
        this.$deviceName = str;
        this.$isHasselPhoto = z;
        this.$subWatermarkType = i;
        this.$isLumoPhoto = z2;
        this.$item = qlc;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateDeviceInfo] deviceName = " + this.$deviceName + " ,isHasselPhoto = " + this.$isHasselPhoto + " ,subWatermarkType = " + this.$subWatermarkType + " ,isLumoPhoto = " + this.$isLumoPhoto + " ,tagFlags:" + this.$item.Q();
    }
}
