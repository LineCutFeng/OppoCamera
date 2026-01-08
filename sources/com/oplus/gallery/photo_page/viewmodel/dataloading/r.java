package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.aiunit.vision.psb;
import com.oplus.aiunit.vision.z55;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class r extends Lambda implements Function0<String> {
    final /* synthetic */ z55<PhotoItemViewData> $dataFromFocusHintOrigin;
    final /* synthetic */ j.c $key;
    final /* synthetic */ psb $loadConfig;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r(j.c cVar, psb psb, z55<PhotoItemViewData> z55) {
        super(0);
        this.$key = cVar;
        this.$loadConfig = psb;
        this.$dataFromFocusHintOrigin = z55;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[loadData] load from focusHintOrigin , key : " + this.$key + " , loadConfig : " + this.$loadConfig + " , data : " + this.$dataFromFocusHintOrigin;
    }
}
