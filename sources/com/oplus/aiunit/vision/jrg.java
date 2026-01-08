package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class jrg implements l7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoPlaybackViewModel f6013a;

    public /* synthetic */ jrg(PhotoPlaybackViewModel photoPlaybackViewModel) {
        this.f6013a = photoPlaybackViewModel;
    }

    @Override // com.oplus.aiunit.vision.l7a
    public final void a(String str) {
        PhotoPlaybackViewModel photoPlaybackViewModel = this.f6013a;
        Intrinsics.checkNotNullParameter(photoPlaybackViewModel, "this$0");
        Intrinsics.checkNotNullParameter(str, "it");
        boolean B = photoPlaybackViewModel.B();
        kg8.i("PhotoPlaybackViewModel", new lrg(B), 2);
        photoPlaybackViewModel.k.postValue(Boolean.valueOf(B));
    }
}
