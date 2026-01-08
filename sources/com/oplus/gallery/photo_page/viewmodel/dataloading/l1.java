package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.aiunit.vision.o8k;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class l1 extends Lambda implements Function0<String> {
    final /* synthetic */ j.c $key;
    final /* synthetic */ o8k $session;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l1(j.c cVar, o8k o8k) {
        super(0);
        this.$key = cVar;
        this.$session = o8k;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[loadDataFromShare] load failed , cause shareSession is closed , key : " + this.$key + " , session : " + this.$session;
    }
}
