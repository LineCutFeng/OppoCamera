package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class rlf extends Lambda implements Function0<String> {
    final /* synthetic */ PhotoItemViewData $focusViewData;
    final /* synthetic */ j this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rlf(PhotoItemViewData photoItemViewData, j jVar) {
        super(0);
        this.$focusViewData = photoItemViewData;
        this.this$0 = jVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[dispatchFocusViewDataIfNeed] skip update focus view data , cause newItemViewData is null , focusViewData : " + this.$focusViewData + " , photoViewDataSet : " + e7j.i(this.this$0);
    }
}
