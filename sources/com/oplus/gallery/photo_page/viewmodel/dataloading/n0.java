package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.n55;
import com.oplus.aiunit.vision.qlc;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class n0 extends Lambda implements Function0<Integer> {
    final /* synthetic */ j.c $key;
    final /* synthetic */ fue $path;
    final /* synthetic */ n55<qlc> $session;
    final /* synthetic */ j this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n0(n55<qlc> n55, fue fue, j.c cVar, j jVar) {
        super(0);
        this.$session = n55;
        this.$path = fue;
        this.$key = cVar;
        this.this$0 = jVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        n55<qlc> n55 = this.$session;
        fue fue = this.$path;
        Intrinsics.checkNotNullExpressionValue(fue, "$path");
        return Integer.valueOf(n55.a(fue, this.$key.b, this.this$0.o));
    }
}
