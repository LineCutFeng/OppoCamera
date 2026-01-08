package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.aiunit.vision.n55;
import com.oplus.aiunit.vision.pzk;
import com.oplus.aiunit.vision.qlc;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class g1 extends Lambda implements Function0<pzk<qlc>> {
    final /* synthetic */ int $count;
    final /* synthetic */ n55<qlc> $session;
    final /* synthetic */ int $start;
    final /* synthetic */ j this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g1(n55<qlc> n55, int i, int i2, j jVar) {
        super(0);
        this.$session = n55;
        this.$start = i;
        this.$count = i2;
        this.this$0 = jVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final pzk<qlc> invoke() {
        return this.$session.b(this.$start, this.$count, this.this$0.o);
    }
}
