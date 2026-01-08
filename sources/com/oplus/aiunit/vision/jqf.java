package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsPanelSection;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: PhotoDetailsPanelSection.kt */
/* loaded from: classes9.dex */
public final class jqf extends Lambda implements Function0<Flow<? extends jj5>> {
    final /* synthetic */ PhotoDetailsPanelSection this$0;

    /* compiled from: PhotoDetailsPanelSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function2<jj5, jj5, Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(2);
        }

        public final Boolean invoke(jj5 jj5, jj5 jj52) {
            boolean z;
            PhotoItemViewData photoItemViewData;
            PhotoItemViewData photoItemViewData2;
            PhotoItemViewData photoItemViewData3;
            PhotoItemViewData photoItemViewData4;
            String str = null;
            if (Intrinsics.areEqual((jj52 == null || (photoItemViewData4 = jj52.b) == null) ? null : Integer.valueOf(photoItemViewData4.b), (jj52 == null || (photoItemViewData3 = jj52.f5920a) == null) ? null : Integer.valueOf(photoItemViewData3.b))) {
                String str2 = (jj52 == null || (photoItemViewData2 = jj52.b) == null) ? null : photoItemViewData2.c;
                if (!(jj52 == null || (photoItemViewData = jj52.f5920a) == null)) {
                    str = photoItemViewData.c;
                }
                if (Intrinsics.areEqual(str2, str)) {
                    z = true;
                    return Boolean.valueOf(z);
                }
            }
            z = false;
            return Boolean.valueOf(z);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jqf(PhotoDetailsPanelSection photoDetailsPanelSection) {
        super(0);
        this.this$0 = photoDetailsPanelSection;
    }

    /* Return type fixed from 'kotlinx.coroutines.flow.Flow<com.oplus.aiunit.vision.jj5>' to match base method */
    @Override // kotlin.jvm.functions.Function0
    public final Flow<? extends jj5> invoke() {
        return FlowKt.distinctUntilChanged((Flow) PhotoDetailsPanelSection.c0(this.this$0).I().u.getValue(), a.INSTANCE);
    }
}
