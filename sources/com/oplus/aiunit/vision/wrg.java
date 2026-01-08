package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.MediaSourceState;
import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPlaybackViewModel.kt */
/* loaded from: classes8.dex */
public final class wrg extends Lambda implements Function0<MediaSourceState> {
    final /* synthetic */ PhotoPlaybackViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wrg(PhotoPlaybackViewModel photoPlaybackViewModel) {
        super(0);
        this.this$0 = photoPlaybackViewModel;
    }

    @Override // kotlin.jvm.functions.Function0
    public final MediaSourceState invoke() {
        PhotoPlaybackViewModel photoPlaybackViewModel = this.this$0;
        int i = PhotoPlaybackViewModel.F;
        return photoPlaybackViewModel.n();
    }
}
