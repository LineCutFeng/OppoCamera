package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: IntelliFuncSwitchHelper.kt */
/* loaded from: classes10.dex */
public final class e5b extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ q5b this$0;

    /* compiled from: IntelliFuncSwitchHelper.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ q5b this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(q5b q5b) {
            super(0);
            this.this$0 = q5b;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            ogc.a((zfi) this.this$0.c.getValue());
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e5b(q5b q5b) {
        super(1);
        this.this$0 = q5b;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        if (!this.this$0.d && bq4.e("intelligent_editing_recommendation", false, 6) && !z && t28.a(this.this$0.a())) {
            fw4.b(y41.f12395a, new a(this.this$0));
        }
    }
}
