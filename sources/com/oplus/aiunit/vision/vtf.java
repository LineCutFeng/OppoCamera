package com.oplus.aiunit.vision;

import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.oplus.gallery.photo_page.ui.section.photofunctional.PhotoFunctionalSection;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: PhotoFunctionalSection.kt */
/* loaded from: classes9.dex */
public final class vtf extends Lambda implements Function0<Flow<? extends jj5>> {
    final /* synthetic */ PhotoFunctionalSection this$0;

    /* compiled from: PhotoFunctionalSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function2<jj5, jj5, Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(2);
        }

        public final Boolean invoke(jj5 jj5, jj5 jj52) {
            PhotoItemViewData photoItemViewData;
            PhotoItemViewData photoItemViewData2;
            Integer num = null;
            Integer valueOf = (jj52 == null || (photoItemViewData2 = jj52.b) == null) ? null : Integer.valueOf(photoItemViewData2.i);
            if (!(jj52 == null || (photoItemViewData = jj52.f5920a) == null)) {
                num = Integer.valueOf(photoItemViewData.i);
            }
            return Boolean.valueOf(Intrinsics.areEqual(valueOf, num));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vtf(PhotoFunctionalSection photoFunctionalSection) {
        super(0);
        this.this$0 = photoFunctionalSection;
    }

    /* Return type fixed from 'kotlinx.coroutines.flow.Flow<com.oplus.aiunit.vision.jj5>' to match base method */
    @Override // kotlin.jvm.functions.Function0
    public final Flow<? extends jj5> invoke() {
        PhotoFunctionalSection photoFunctionalSection = this.this$0;
        COUIMoveEaseInterpolator cOUIMoveEaseInterpolator = PhotoFunctionalSection.p;
        return FlowKt.distinctUntilChanged(e7j.c(photoFunctionalSection.D().H()), a.INSTANCE);
    }
}
