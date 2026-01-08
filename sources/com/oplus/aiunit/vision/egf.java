package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class egf extends Lambda implements Function0<Flow<? extends jj5>> {
    final /* synthetic */ PhotoContainerSection this$0;

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function2<jj5, jj5, Boolean> {
        final /* synthetic */ PhotoContainerSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoContainerSection photoContainerSection) {
            super(2);
            this.this$0 = photoContainerSection;
        }

        public final Boolean invoke(jj5 jj5, jj5 jj52) {
            boolean z;
            boolean z2 = false;
            if (jj52 != null) {
                this.this$0.getClass();
                PhotoItemViewData photoItemViewData = jj52.f5920a;
                PhotoItemViewData photoItemViewData2 = jj52.b;
                if (photoItemViewData == null && photoItemViewData2 == null) {
                    z = false;
                } else {
                    z = (photoItemViewData == null || photoItemViewData2 == null) ? true : !Intrinsics.areEqual(photoItemViewData2.k.get((Object) "isYuvFormat"), photoItemViewData.k.get((Object) "isYuvFormat"));
                }
                if (z) {
                    z2 = true;
                }
            }
            return Boolean.valueOf(!z2);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public egf(PhotoContainerSection photoContainerSection) {
        super(0);
        this.this$0 = photoContainerSection;
    }

    /* Return type fixed from 'kotlinx.coroutines.flow.Flow<com.oplus.aiunit.vision.jj5>' to match base method */
    @Override // kotlin.jvm.functions.Function0
    public final Flow<? extends jj5> invoke() {
        return FlowKt.distinctUntilChanged(PhotoContainerSection.c0(this.this$0).H().f, new a(this.this$0));
    }
}
