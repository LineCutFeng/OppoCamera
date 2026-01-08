package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.concisephotopage.ui.section.playback.PhotoConcisePlaybackSection;
import com.oplus.gallery.photo_page.ui.section.playback.overlay.PhotoPlaybackOverlayLoadingView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoConcisePlaybackSection.kt */
/* loaded from: classes8.dex */
public final class eff extends Lambda implements Function0<String> {
    final /* synthetic */ qch $playbackInfo;
    final /* synthetic */ PhotoConcisePlaybackSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eff(PhotoConcisePlaybackSection photoConcisePlaybackSection, qch qch) {
        super(0);
        this.this$0 = photoConcisePlaybackSection;
        this.$playbackInfo = qch;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[updatePlayViewForOnlineVideo] loading=");
        PhotoPlaybackOverlayLoadingView photoPlaybackOverlayLoadingView = this.this$0.i;
        sb.append(photoPlaybackOverlayLoadingView != null ? Boolean.valueOf(photoPlaybackOverlayLoadingView.b()) : null);
        sb.append(" autoPlay=");
        sb.append(this.this$0.c0().k.getValue());
        sb.append(FileHighlighter.PARAMS_DIVIDER);
        sb.append(this.$playbackInfo);
        return sb.toString();
    }
}
