package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.aiunit.vision.qlc;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class u0 extends Lambda implements Function0<String> {
    final /* synthetic */ j.c $key;
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ qlc $originItem;
    final /* synthetic */ String $originPath;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u0(j.c cVar, String str, qlc qlc, qlc qlc2) {
        super(0);
        this.$key = cVar;
        this.$originPath = str;
        this.$originItem = qlc;
        this.$mediaItem = qlc2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[loadDataFromFocusHintTransform] load failed , cause originItem path not match , key : " + this.$key + " , originPath : " + this.$originPath + " , originItem : " + this.$originItem + " , mediaItem : " + this.$mediaItem;
    }
}
