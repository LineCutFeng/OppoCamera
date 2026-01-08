package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.q91;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ContentFactory.kt */
/* loaded from: classes8.dex */
public final class ba1 extends Lambda implements Function0<String> {
    final /* synthetic */ q91.e $cacheRecord;
    final /* synthetic */ PhotoItemViewData $viewData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ba1(q91.e eVar, PhotoItemViewData photoItemViewData) {
        super(0);
        this.$cacheRecord = eVar;
        this.$viewData = photoItemViewData;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateDrawableRotationIfNeed] drawable=" + this.$cacheRecord.h + ", record rotation=" + this.$cacheRecord.d.e() + ", thumbnailRotation=" + this.$viewData.e();
    }
}
