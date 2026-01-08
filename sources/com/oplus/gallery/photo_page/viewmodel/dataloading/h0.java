package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.aiunit.vision.n55;
import com.oplus.aiunit.vision.qlc;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class h0 extends Lambda implements Function0<String> {
    final /* synthetic */ String $itemPath;
    final /* synthetic */ j.c $key;
    final /* synthetic */ n55<qlc> $session;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h0(j.c cVar, String str, n55<qlc> n55) {
        super(0);
        this.$key = cVar;
        this.$itemPath = str;
        this.$session = n55;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[loadDataFromFocusHint] load failed , cause dataSession is closed , key : " + this.$key + " , itemPath : " + this.$itemPath + " , session : " + this.$session;
    }
}
