package com.oplus.aiunit.vision;

import androidx.lifecycle.MutableLiveData;
import com.oplus.gallery.photo_page.viewmodel.details.PhotoInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDetailsViewModel.kt */
/* loaded from: classes7.dex */
public final class erf extends Lambda implements Function1<PhotoInfo, Unit> {
    final /* synthetic */ brf this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public erf(brf brf) {
        super(1);
        this.this$0 = brf;
    }

    public final void invoke(PhotoInfo photoInfo) {
        Intrinsics.checkNotNullParameter(photoInfo, "photoInfo");
        if (photoInfo.f14597a == e7j.g(this.this$0.c.H())) {
            this.this$0.f.tryEmit(photoInfo);
            brf brf = this.this$0;
            brf.getClass();
            boolean z = false;
            int i = photoInfo.c.getInt("format_type", 0);
            MutableLiveData<Boolean> mutableLiveData = brf.g;
            if (i != 5) {
                bd2.g(mutableLiveData, Boolean.FALSE);
                return;
            }
            if (bq4.e("is_support_dolby_decode", false, 6) && bq4.e("is_support_dolby_encode", false, 6)) {
                z = true;
            }
            if (!z) {
                bd2.g(mutableLiveData, Boolean.FALSE);
                return;
            }
            kg8.e("PhotoDetailsViewModel", "[updateDolbyTipsLiveData], update dolby tips liveData:true, show dolby vision tips", null);
            bd2.g(mutableLiveData, Boolean.TRUE);
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PhotoInfo photoInfo) {
        invoke(photoInfo);
        return Unit.INSTANCE;
    }
}
