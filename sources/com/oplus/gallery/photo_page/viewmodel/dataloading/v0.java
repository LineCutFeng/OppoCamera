package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.aiunit.vision.qlc;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class v0 extends Lambda implements Function0<String> {
    final /* synthetic */ String $itemPath;
    final /* synthetic */ j.c $key;
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ qlc $originItem;
    final /* synthetic */ String $originPath;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v0(j.c cVar, String str, String str2, qlc qlc, qlc qlc2) {
        super(0);
        this.$key = cVar;
        this.$itemPath = str;
        this.$originPath = str2;
        this.$mediaItem = qlc;
        this.$originItem = qlc2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[loadDataFromFocusHintTransform] load failed , cause data not valid , key : " + this.$key + " , itemPath : " + this.$itemPath + " , originPath : " + this.$originPath + " , mediaItem : " + this.$mediaItem + " , originItem : " + this.$originItem;
    }
}
