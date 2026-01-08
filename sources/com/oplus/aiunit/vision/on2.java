package com.oplus.aiunit.vision;

import androidx.core.graphics.Insets;
import com.oplus.aiunit.vision.mn2;
import com.oplus.aiunit.vision.q91;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CShotContentLoadingViewModel.kt */
/* loaded from: classes8.dex */
public final class on2 extends Lambda implements Function0<hn2> {
    final /* synthetic */ CoroutineScope $workScope;
    final /* synthetic */ iwh $workSession;
    final /* synthetic */ mn2 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public on2(mn2 mn2, iwh iwh, CoroutineScope coroutineScope) {
        super(0);
        this.this$0 = mn2;
        this.$workSession = iwh;
        this.$workScope = coroutineScope;
    }

    @Override // kotlin.jvm.functions.Function0
    public final hn2 invoke() {
        Lazy<Integer> lazy = mn2.l;
        Insets of = Insets.of(mn2.b.a(), mn2.b.a(), mn2.b.a(), mn2.b.a());
        Intrinsics.checkNotNullExpressionValue(of, "of(...)");
        mn2 mn2 = this.this$0;
        return new hn2(this.this$0.c.getContext(), this.this$0.d, this.$workSession, this.$workScope, new q91.g(mn2.g, of, mn2.h, (d9m) mn2.f.getValue()));
    }
}
