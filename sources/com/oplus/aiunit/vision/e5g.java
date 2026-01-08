package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: PhotoMenuControlViewModel.kt */
/* loaded from: classes8.dex */
public final class e5g extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ PhotoMenuControlViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e5g(PhotoMenuControlViewModel photoMenuControlViewModel) {
        super(1);
        this.this$0 = photoMenuControlViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        this.this$0.i.remove(Integer.valueOf(i));
        PhotoMenuControlViewModel photoMenuControlViewModel = this.this$0;
        bd2.g(photoMenuControlViewModel.w, Boolean.valueOf(!photoMenuControlViewModel.i.isEmpty()));
        MutableStateFlow<uwc> mutableStateFlow = this.this$0.P;
        mutableStateFlow.tryEmit(uwc.b(mutableStateFlow.getValue(), null, null, null, null, null, null, null, null, null, null, null, null, Integer.valueOf(CollectionsKt.sumOfInt(this.this$0.i)), null, null, null, 0, 126975));
    }
}
