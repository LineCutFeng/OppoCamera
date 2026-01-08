package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: PhotoMenuControlViewModel.kt */
/* loaded from: classes8.dex */
public final class a6g extends Lambda implements Function1<com.oplus.gallery.photo_page.viewmodel.pagemanagement.a, Unit> {
    final /* synthetic */ PhotoMenuControlViewModel this$0;

    /* compiled from: PhotoMenuControlViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ com.oplus.gallery.photo_page.viewmodel.pagemanagement.a $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(com.oplus.gallery.photo_page.viewmodel.pagemanagement.a aVar) {
            super(0);
            this.$it = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[subscribeStatesFromViewModel] pageOperationState changed: " + this.$it;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a6g(PhotoMenuControlViewModel photoMenuControlViewModel) {
        super(1);
        this.this$0 = photoMenuControlViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(com.oplus.gallery.photo_page.viewmodel.pagemanagement.a aVar) {
        invoke(aVar);
        return Unit.INSTANCE;
    }

    public final void invoke(com.oplus.gallery.photo_page.viewmodel.pagemanagement.a aVar) {
        kg8.c("PhotoMenuControlViewModel", 3, new a(aVar));
        MutableStateFlow<uwc> mutableStateFlow = this.this$0.P;
        mutableStateFlow.tryEmit(uwc.b(mutableStateFlow.getValue(), null, null, null, null, null, null, null, null, aVar, null, null, null, null, null, null, null, 0, 130815));
    }
}
