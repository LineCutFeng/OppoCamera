package com.oplus.aiunit.vision;

import android.os.Bundle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIEliminateEntranceHelper.kt */
/* loaded from: classes10.dex */
public final class na extends Lambda implements Function0<Unit> {
    final /* synthetic */ wn0<Bundle> $this_apply;
    final /* synthetic */ la this$0;

    /* compiled from: AIEliminateEntranceHelper.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ wn0<Bundle> $this_apply;
        final /* synthetic */ la this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(wn0<Bundle> wn0, la laVar) {
            super(0);
            this.$this_apply = wn0;
            this.this$0 = laVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.$this_apply.b(this.this$0.f10100a);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public na(wn0<Bundle> wn0, la laVar) {
        super(0);
        this.$this_apply = wn0;
        this.this$0 = laVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        fw4.b(y41.f12395a, new a(this.$this_apply, this.this$0));
    }
}
