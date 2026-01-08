package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class l extends Lambda implements Function0<String> {
    final /* synthetic */ Integer $indexInModel;
    final /* synthetic */ j.c $key;
    final /* synthetic */ j this$0;
    final /* synthetic */ j.e this$1;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l(j jVar, j.c cVar, j.e eVar, Integer num) {
        super(0);
        this.this$0 = jVar;
        this.$key = cVar;
        this.this$1 = eVar;
        this.$indexInModel = num;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[findIndex]count not find valid index by data session , session : " + this.this$0.l + " , key : " + this.$key + " , total count : " + this.this$1.a() + " , index in model : " + this.$indexInModel;
    }
}
