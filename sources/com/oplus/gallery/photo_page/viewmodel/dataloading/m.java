package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class m extends Lambda implements Function0<String> {
    final /* synthetic */ int $indexInKey;
    final /* synthetic */ j.c $key;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m(int i, j.c cVar) {
        super(0);
        this.$indexInKey = i;
        this.$key = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[findIndex] cannot find index in model ! use index in key instead , index : " + this.$indexInKey + " , key : " + this.$key;
    }
}
