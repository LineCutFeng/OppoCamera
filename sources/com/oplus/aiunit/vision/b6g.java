package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: PhotoMenuControlViewModel.kt */
/* loaded from: classes8.dex */
public final class b6g extends Lambda implements Function1<qch, Unit> {
    final /* synthetic */ PhotoMenuControlViewModel this$0;

    /* compiled from: PhotoMenuControlViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ qch $playerInfo;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(qch qch) {
            super(0);
            this.$playerInfo = qch;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[subscribeStatesFromViewModel] updateMenu " + this.$playerInfo;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b6g(PhotoMenuControlViewModel photoMenuControlViewModel) {
        super(1);
        this.this$0 = photoMenuControlViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(qch qch) {
        invoke(qch);
        return Unit.INSTANCE;
    }

    public final void invoke(qch qch) {
        PhotoItemViewData f = e7j.f(this.this$0.c.H());
        if (f != null) {
            PhotoMenuControlViewModel photoMenuControlViewModel = this.this$0;
            boolean z = photoMenuControlViewModel.d != (qch != null ? qch.p : null) && f.m();
            photoMenuControlViewModel.d = qch != null ? qch.p : null;
            if (!z) {
                f = null;
            }
            if (f != null) {
                PhotoMenuControlViewModel photoMenuControlViewModel2 = this.this$0;
                kg8.c("PhotoMenuControlViewModel", 3, new a(qch));
                MutableStateFlow<uwc> mutableStateFlow = photoMenuControlViewModel2.P;
                mutableStateFlow.tryEmit(uwc.b(mutableStateFlow.getValue(), null, null, null, null, null, null, null, null, null, photoMenuControlViewModel2.d, null, null, null, null, null, null, 0, 130559));
            }
        }
    }
}
