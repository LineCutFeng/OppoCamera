package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkMasterVM.kt */
/* loaded from: classes10.dex */
public final class evn extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isInStyleList;
    final /* synthetic */ boolean $isIpuSupportFeature;
    final /* synthetic */ boolean $isWithinTheValidTime;
    final /* synthetic */ WatermarkMasterStyle $style;
    final /* synthetic */ boolean $styleCanShow;
    final /* synthetic */ String $styleIds;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public evn(boolean z, boolean z2, boolean z3, boolean z4, WatermarkMasterStyle watermarkMasterStyle, String str) {
        super(0);
        this.$styleCanShow = z;
        this.$isInStyleList = z2;
        this.$isWithinTheValidTime = z3;
        this.$isIpuSupportFeature = z4;
        this.$style = watermarkMasterStyle;
        this.$styleIds = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[loadRestrictStyle] isCanShowStyle: " + this.$styleCanShow + ", isInStyleList: " + this.$isInStyleList + ", isWithinTheValidTime: " + this.$isWithinTheValidTime + ", isIpuSupportFeature: " + this.$isIpuSupportFeature + ", styleId: " + this.$style.getStyleId() + ", styleIds: " + this.$styleIds;
    }
}
