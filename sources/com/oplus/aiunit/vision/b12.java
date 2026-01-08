package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BeautyVM.kt */
/* loaded from: classes10.dex */
public final class b12 extends Lambda implements Function0<String> {
    final /* synthetic */ rz1 $entry;
    final /* synthetic */ boolean $selectByScroll;
    final /* synthetic */ q02 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b12(boolean z, rz1 rz1, q02 q02) {
        super(0);
        this.$selectByScroll = z;
        this.$entry = rz1;
        this.this$0 = q02;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "notifySelectItem: selectByScroll = " + this.$selectByScroll + ", entry = " + this.$entry + ", currentEntry = " + this.this$0.h;
    }
}
