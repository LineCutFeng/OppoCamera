package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoThumbLineSection.kt */
/* loaded from: classes9.dex */
public final class pzg extends Lambda implements Function1<PhotoPlaybackViewModel.PlaybackUiStyle, Unit> {
    final /* synthetic */ Function0<Unit> $supportedCallback;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pzg(Function0<Unit> function0) {
        super(1);
        this.$supportedCallback = function0;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PhotoPlaybackViewModel.PlaybackUiStyle playbackUiStyle) {
        invoke(playbackUiStyle);
        return Unit.INSTANCE;
    }

    public final void invoke(PhotoPlaybackViewModel.PlaybackUiStyle playbackUiStyle) {
        if (playbackUiStyle == PhotoPlaybackViewModel.PlaybackUiStyle.THUMB_LINE) {
            this.$supportedCallback.invoke();
        }
    }
}
