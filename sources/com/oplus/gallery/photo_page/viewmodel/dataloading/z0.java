package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.aiunit.vision.qlc;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class z0 extends Lambda implements Function0<String> {
    final /* synthetic */ j.c $key;
    final /* synthetic */ qlc $mediaItem;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z0(j.c cVar, qlc qlc) {
        super(0);
        this.$key = cVar;
        this.$mediaItem = qlc;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[loadDataFromFocusHintTransform] load failed, cause origin item is null, key: " + this.$key + ", mediaItem: " + this.$mediaItem;
    }
}
