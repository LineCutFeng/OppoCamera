package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: PhotoMenuControlViewModel.kt */
/* loaded from: classes8.dex */
public final class f6g extends Lambda implements Function1<PhotoInputArgumentsViewModel.d, Unit> {
    final /* synthetic */ PhotoMenuControlViewModel this$0;

    /* compiled from: PhotoMenuControlViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoInputArgumentsViewModel.d $menu;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoInputArgumentsViewModel.d dVar) {
            super(0);
            this.$menu = dVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[subscribeStatesFromViewModel] menuPresent=" + this.$menu.f14607a;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f6g(PhotoMenuControlViewModel photoMenuControlViewModel) {
        super(1);
        this.this$0 = photoMenuControlViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PhotoInputArgumentsViewModel.d dVar) {
        invoke(dVar);
        return Unit.INSTANCE;
    }

    public final void invoke(PhotoInputArgumentsViewModel.d dVar) {
        kg8.c("PhotoMenuControlViewModel", 3, new a(dVar));
        PhotoMenuControlViewModel photoMenuControlViewModel = this.this$0;
        photoMenuControlViewModel.k = dVar.f14607a;
        MutableStateFlow<uwc> mutableStateFlow = photoMenuControlViewModel.P;
        mutableStateFlow.tryEmit(uwc.b(mutableStateFlow.getValue(), null, this.this$0.k, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 131069));
    }
}
