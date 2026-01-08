package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: PhotoMenuControlViewModel.kt */
/* loaded from: classes8.dex */
public final class w5g extends Lambda implements Function0<Unit> {
    final /* synthetic */ PhotoMenuControlViewModel this$0;

    /* compiled from: PhotoMenuControlViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoItemViewData $photoItemViewData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoItemViewData photoItemViewData) {
            super(0);
            this.$photoItemViewData = photoItemViewData;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[subscribeStatesFromViewModel] focus viewData: " + this.$photoItemViewData;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w5g(PhotoMenuControlViewModel photoMenuControlViewModel) {
        super(0);
        this.this$0 = photoMenuControlViewModel;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        PhotoItemViewData photoItemViewData;
        jj5 value = this.this$0.c.H().f.getValue();
        if (value != null && (photoItemViewData = value.b) != null) {
            kg8.c("PhotoMenuControlViewModel", 3, new a(photoItemViewData));
            MutableStateFlow<uwc> mutableStateFlow = this.this$0.P;
            mutableStateFlow.tryEmit(uwc.b(mutableStateFlow.getValue(), photoItemViewData, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 131070));
        }
    }
}
