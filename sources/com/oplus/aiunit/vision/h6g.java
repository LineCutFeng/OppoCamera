package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: PhotoMenuControlViewModel.kt */
/* loaded from: classes8.dex */
public final class h6g extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ PhotoMenuControlViewModel this$0;

    /* compiled from: PhotoMenuControlViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Integer $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Integer num) {
            super(0);
            this.$it = num;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[subscribeStatesFromViewModel] selectionCount=" + this.$it;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h6g(PhotoMenuControlViewModel photoMenuControlViewModel) {
        super(1);
        this.this$0 = photoMenuControlViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num);
        return Unit.INSTANCE;
    }

    public final void invoke(Integer num) {
        kg8.c("PhotoMenuControlViewModel", 3, new a(num));
        MutableStateFlow<bim> mutableStateFlow = this.this$0.R;
        Intrinsics.checkNotNull(num);
        mutableStateFlow.tryEmit(bim.a(mutableStateFlow.getValue(), null, null, num.intValue(), null, null, null, null, null, 251));
    }
}
