package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.photo_page.ui.section.playback.overlay.PhotoPlaybackOverlay;
import com.oplus.gallery.photo_page.ui.section.playback.overlay.PhotoPlaybackOverlayLoadingView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPlaybackOverlay.kt */
/* loaded from: classes9.dex */
public final class wpg extends Lambda implements Function0<String> {
    final /* synthetic */ qch $playbackInfo;
    final /* synthetic */ PhotoPlaybackOverlay this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wpg(PhotoPlaybackOverlay photoPlaybackOverlay, qch qch) {
        super(0);
        this.this$0 = photoPlaybackOverlay;
        this.$playbackInfo = qch;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[updatePlayViewForOnlineVideo] loading=");
        PhotoPlaybackOverlayLoadingView photoPlaybackOverlayLoadingView = this.this$0.d;
        sb.append(photoPlaybackOverlayLoadingView != null ? Boolean.valueOf(photoPlaybackOverlayLoadingView.b()) : null);
        sb.append(" autoPlay=");
        sb.append(this.this$0.h.k.getValue());
        sb.append(FileHighlighter.PARAMS_DIVIDER);
        sb.append(this.this$0.hashCode());
        sb.append(FileHighlighter.PARAMS_DIVIDER);
        sb.append(this.$playbackInfo);
        return sb.toString();
    }
}
