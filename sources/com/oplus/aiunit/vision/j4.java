package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeProgressBarManager.kt */
/* loaded from: classes10.dex */
public final class j4 extends Lambda implements Function0<String> {
    final /* synthetic */ e4 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j4(e4 e4Var) {
        super(0);
        this.this$0 = e4Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("startLoading[");
        sb.append(this.this$0.f);
        sb.append("]  run >>> [");
        el7 el7 = this.this$0.f3531a;
        Boolean bool = null;
        sb.append(el7 != null ? Boolean.valueOf(el7.c) : null);
        sb.append("] [");
        el7 el72 = this.this$0.f3531a;
        if (el72 != null) {
            bool = Boolean.valueOf(el72.d);
        }
        sb.append(bool);
        sb.append("] [");
        return tue.b(sb, this.this$0.e, ']');
    }
}
