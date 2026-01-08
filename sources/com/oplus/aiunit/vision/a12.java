package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BeautyVM.kt */
/* loaded from: classes10.dex */
public final class a12 extends Lambda implements Function0<String> {
    final /* synthetic */ q02 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a12(q02 q02) {
        super(0);
        this.this$0 = q02;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return dic.a(this.this$0.o, new StringBuilder("ipuBeautyList.size = "));
    }
}
