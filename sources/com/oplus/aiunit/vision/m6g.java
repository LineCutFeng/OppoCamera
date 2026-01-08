package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: PhotoMenuControlViewModel.kt */
/* loaded from: classes8.dex */
public final class m6g extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ PhotoMenuControlViewModel this$0;

    /* compiled from: PhotoMenuControlViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoMenuControlViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoMenuControlViewModel photoMenuControlViewModel) {
            super(0);
            this.this$0 = photoMenuControlViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[subscribeStatesFromViewModel] isLensEnabled=");
            PhotoViewModel photoViewModel = this.this$0.c;
            sb.append(Boolean.valueOf(photoViewModel.P().i().a() && Intrinsics.areEqual(photoViewModel.P().i().c.getValue(), Boolean.TRUE)));
            return sb.toString();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m6g(PhotoMenuControlViewModel photoMenuControlViewModel) {
        super(1);
        this.this$0 = photoMenuControlViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool);
        return Unit.INSTANCE;
    }

    public final void invoke(Boolean bool) {
        if (this.this$0.c.P().i().a()) {
            kg8.c("PhotoMenuControlViewModel", 3, new a(this.this$0));
            MutableStateFlow<uwc> mutableStateFlow = this.this$0.P;
            mutableStateFlow.tryEmit(uwc.b(mutableStateFlow.getValue(), null, null, null, null, null, bool, null, null, null, null, null, null, null, null, null, null, 0, 131039));
        }
    }
}
