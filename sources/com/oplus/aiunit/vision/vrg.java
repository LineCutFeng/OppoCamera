package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel;

/* compiled from: PhotoPlaybackViewModel.kt */
/* loaded from: classes8.dex */
public final class vrg implements tia {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoPlaybackViewModel f11387a;

    public vrg(PhotoPlaybackViewModel photoPlaybackViewModel) {
        this.f11387a = photoPlaybackViewModel;
    }

    @Override // com.oplus.aiunit.vision.tia
    public final void a() {
        this.f11387a.i();
    }

    @Override // com.oplus.aiunit.vision.tia
    public final void b() {
        PhotoPlaybackViewModel photoPlaybackViewModel = this.f11387a;
        photoPlaybackViewModel.z.removeFrameCallback(photoPlaybackViewModel.A);
    }

    @Override // com.oplus.aiunit.vision.tia
    public final void c() {
        this.f11387a.u();
    }
}
