package com.oplus.aiunit.vision;

import com.oplus.gallery.common.playbackcontrol.PlaybackRequest;
import com.oplus.gallery.common.playbackcontrol.PlaybackState;
import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPlaybackViewModel.kt */
/* loaded from: classes8.dex */
public final class nsg extends Lambda implements Function0<Unit> {
    final /* synthetic */ PhotoPlaybackViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nsg(PhotoPlaybackViewModel photoPlaybackViewModel) {
        super(0);
        this.this$0 = photoPlaybackViewModel;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        PhotoPlaybackViewModel photoPlaybackViewModel = this.this$0;
        photoPlaybackViewModel.p = 0;
        if (photoPlaybackViewModel.o()) {
            this.this$0.w = true;
            this.this$0.w();
            this.this$0.A(0.0d);
            this.this$0.u();
        } else {
            this.this$0.z(null);
        }
        PhotoPlaybackViewModel photoPlaybackViewModel2 = this.this$0;
        photoPlaybackViewModel2.r = false;
        photoPlaybackViewModel2.D.e.j(PlaybackState.INITIALIZED, PlaybackRequest.INITIALIZE);
    }
}
