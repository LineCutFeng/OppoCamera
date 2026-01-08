package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.aiunit.vision.pzk;
import com.oplus.aiunit.vision.qlc;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class n1 extends Lambda implements Function0<String> {
    final /* synthetic */ String $itemPath;
    final /* synthetic */ j.c $key;
    final /* synthetic */ pzk<qlc> $snapshot;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n1(j.c cVar, String str, pzk<qlc> pzk) {
        super(0);
        this.$key = cVar;
        this.$itemPath = str;
        this.$snapshot = pzk;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[loadDataFromShare] load failed , cause data not valid , key : " + this.$key + " , itemPath : " + this.$itemPath + " , snapshot : " + this.$snapshot;
    }
}
