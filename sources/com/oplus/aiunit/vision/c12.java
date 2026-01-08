package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BeautyVM.kt */
/* loaded from: classes10.dex */
public final class c12 extends Lambda implements Function0<String> {
    final /* synthetic */ rz1 $currentEntry;
    final /* synthetic */ boolean $isMultiBeautyItem;
    final /* synthetic */ p7j $this_apply;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c12(p7j p7j, rz1 rz1, boolean z) {
        super(0);
        this.$this_apply = p7j;
        this.$currentEntry = rz1;
        this.$isMultiBeautyItem = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("notifySelectItem: value = ");
        sb.append(this.$this_apply.b);
        sb.append(", entry = ");
        sb.append(this.$currentEntry);
        sb.append(", isMultiBeautyItem = ");
        return c21.b(sb, this.$isMultiBeautyItem, "  ");
    }
}
