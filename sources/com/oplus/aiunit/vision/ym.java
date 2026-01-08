package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AbsIntArrayStatusStore.kt */
/* loaded from: classes8.dex */
public final class ym extends Lambda implements Function0<String> {
    final /* synthetic */ int[] $data;
    final /* synthetic */ zm this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ym(zm zmVar, int[] iArr) {
        super(0);
        this.this$0 = zmVar;
        this.$data = iArr;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        zm zmVar = this.this$0;
        String str = zmVar.b;
        int i = zmVar.c;
        int length = this.$data.length;
        StringBuilder b = xr4.b("[onRestore] ignore, invalid data(", str, "), expectSize=", i, ", actualSize=");
        b.append(length);
        return b.toString();
    }
}
