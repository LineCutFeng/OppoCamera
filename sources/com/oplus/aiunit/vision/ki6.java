package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorGroupPhotoState.kt */
/* loaded from: classes10.dex */
public final class ki6 extends Lambda implements Function0<String> {
    final /* synthetic */ long $start;
    final /* synthetic */ ni6 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ki6(ni6 ni6, long j) {
        super(0);
        this.this$0 = ni6;
        this.$start = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("<init> isSupportExpressionOpt=");
        sb.append(this.this$0.z);
        sb.append(", cost time=");
        long j = this.$start;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
