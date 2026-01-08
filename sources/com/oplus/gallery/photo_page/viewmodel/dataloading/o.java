package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class o extends Lambda implements Function0<String> {
    final /* synthetic */ int $indexInKey;
    final /* synthetic */ j.c $key;
    final /* synthetic */ j.e this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o(int i, j.e eVar, j.c cVar) {
        super(0);
        this.$indexInKey = i;
        this.this$0 = eVar;
        this.$key = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[findIndex] cannot find index in model && index in key not valid , use default (total count -1) instead , index : " + this.$indexInKey + " , total count : " + this.this$0.a() + " , key : " + this.$key;
    }
}
