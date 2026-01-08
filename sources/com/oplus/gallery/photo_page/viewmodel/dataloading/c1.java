package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class c1 extends Lambda implements Function0<String> {
    final /* synthetic */ j.c $key;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c1(j.c cVar) {
        super(0);
        this.$key = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[loadDataFromFocusHintRange] load failed , cause dataSession is null , key : " + this.$key;
    }
}
