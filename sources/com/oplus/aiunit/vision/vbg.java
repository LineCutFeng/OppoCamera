package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuMoveToActionRule.kt */
/* loaded from: classes8.dex */
public final class vbg extends Lambda implements Function0<Unit> {
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ Function0<Unit> $onDone;
    final /* synthetic */ PhotoItemViewData $viewData;
    final /* synthetic */ xbg this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vbg(xbg xbg, PhotoItemViewData photoItemViewData, qlc qlc, Function0<Unit> function0) {
        super(0);
        this.this$0 = xbg;
        this.$viewData = photoItemViewData;
        this.$mediaItem = qlc;
        this.$onDone = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.this$0.r(this.$mediaItem, this.$viewData, this.$onDone);
    }
}
