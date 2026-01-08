package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class t3g implements l7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoMenuControlViewModel f10201a;

    public /* synthetic */ t3g(PhotoMenuControlViewModel photoMenuControlViewModel) {
        this.f10201a = photoMenuControlViewModel;
    }

    @Override // com.oplus.aiunit.vision.l7a
    public final void a(String str) {
        PhotoMenuControlViewModel photoMenuControlViewModel = this.f10201a;
        Intrinsics.checkNotNullParameter(photoMenuControlViewModel, "this$0");
        Intrinsics.checkNotNullParameter(str, "it");
        kg8.c("PhotoMenuControlViewModel", 3, new PhotoMenuControlViewModel.b(str));
        MutableStateFlow<uwc> mutableStateFlow = photoMenuControlViewModel.P;
        mutableStateFlow.tryEmit(mutableStateFlow.getValue().a());
    }
}
