package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.aiunit.vision.z55;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class e1 extends Lambda implements Function0<String> {
    final /* synthetic */ String $itemPath;
    final /* synthetic */ j.c $key;
    final /* synthetic */ z55<PhotoItemViewData> $snapshot;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e1(j.c cVar, String str, z55<PhotoItemViewData> z55) {
        super(0);
        this.$key = cVar;
        this.$itemPath = str;
        this.$snapshot = z55;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[loadDataFromFocusHintRange] load failed , cause data not valid , key : " + this.$key + " , itemPath : " + this.$itemPath + " , snapshot :" + this.$snapshot;
    }
}
