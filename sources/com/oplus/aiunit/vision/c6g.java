package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.funcRecommend.Status;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: PhotoMenuControlViewModel.kt */
/* loaded from: classes8.dex */
public final class c6g extends Lambda implements Function1<rc8, Unit> {
    final /* synthetic */ PhotoMenuControlViewModel this$0;

    /* compiled from: PhotoMenuControlViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[subscribeStatesFromViewModel] funcDetectInfo not Changed or status not End  ";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c6g(PhotoMenuControlViewModel photoMenuControlViewModel) {
        super(1);
        this.this$0 = photoMenuControlViewModel;
    }

    public final void invoke(rc8 rc8) {
        if (rc8.f9368a != Status.END || Intrinsics.areEqual(rc8, this.this$0.U)) {
            kg8.c("PhotoMenuControlViewModel", 3, a.INSTANCE);
            return;
        }
        PhotoMenuControlViewModel photoMenuControlViewModel = this.this$0;
        photoMenuControlViewModel.U = rc8;
        MutableStateFlow<uwc> mutableStateFlow = photoMenuControlViewModel.P;
        mutableStateFlow.tryEmit(mutableStateFlow.getValue().a());
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(rc8 rc8) {
        invoke(rc8);
        return Unit.INSTANCE;
    }
}
