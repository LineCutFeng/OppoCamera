package com.oplus.gallery.photo_page.ui.section.playback;

import com.oplus.gallery.photo_page.ui.section.playback.uicontroller.PlaybackDefaultUIController;
import com.oplus.gallery.photo_page.ui.section.playback.uicontroller.PlaybackThumbnailUIController;
import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPlaybackSection.kt */
/* loaded from: classes9.dex */
public final class h extends Lambda implements Function1<PhotoPlaybackViewModel.PlaybackUiStyle, Unit> {
    final /* synthetic */ PhotoPlaybackSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h(PhotoPlaybackSection photoPlaybackSection) {
        super(1);
        this.this$0 = photoPlaybackSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PhotoPlaybackViewModel.PlaybackUiStyle playbackUiStyle) {
        invoke(playbackUiStyle);
        return Unit.INSTANCE;
    }

    public final void invoke(PhotoPlaybackViewModel.PlaybackUiStyle playbackUiStyle) {
        PhotoPlaybackViewModel.PlaybackUiStyle playbackUiStyle2 = PhotoPlaybackViewModel.PlaybackUiStyle.THUMBNAIL_SEEKBAR;
        if (SetsKt.setOf((Object[]) new PhotoPlaybackViewModel.PlaybackUiStyle[]{playbackUiStyle2, PhotoPlaybackViewModel.PlaybackUiStyle.DEFAULT_SEEKBAR}).contains(playbackUiStyle)) {
            this.this$0.g0(playbackUiStyle == playbackUiStyle2 ? new PlaybackThumbnailUIController() : new PlaybackDefaultUIController());
        }
    }
}
