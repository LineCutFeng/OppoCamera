package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BeautyVM.kt */
/* loaded from: classes10.dex */
public final class d12 extends Lambda implements Function0<String> {
    final /* synthetic */ rz1 $beautyEntry;
    final /* synthetic */ boolean $fromUser;
    final /* synthetic */ String $selectType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d12(String str, boolean z, rz1 rz1) {
        super(0);
        this.$selectType = str;
        this.$fromUser = z;
        this.$beautyEntry = rz1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "refreshSetDisplayValue selectType: " + this.$selectType + " fromUser = " + this.$fromUser + " beautyEntry = " + this.$beautyEntry;
    }
}
