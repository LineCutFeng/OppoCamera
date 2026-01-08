package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoStrategyLookup.kt */
/* loaded from: classes9.dex */
public final class cyg extends Lambda implements Function0<String> {
    final /* synthetic */ PhotoItemViewData $slotItemViewData;
    final /* synthetic */ ayg this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cyg(ayg ayg, PhotoItemViewData photoItemViewData) {
        super(0);
        this.this$0 = ayg;
        this.$slotItemViewData = photoItemViewData;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[shouldLimitToThumbState] isSingleCodecDevice:" + ((Boolean) this.this$0.e.getValue()).booleanValue() + " or isSingleSurfaceViewDevice:" + ((Boolean) this.this$0.i.getValue()).booleanValue() + ", itemViewData=" + this.$slotItemViewData;
    }
}
