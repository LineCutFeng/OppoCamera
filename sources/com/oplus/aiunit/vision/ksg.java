package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel;
import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PlaybackControlType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPlaybackViewModel.kt */
/* loaded from: classes8.dex */
public final class ksg extends Lambda implements Function1<PhotoInputArgumentsViewModel.DataSource, Unit> {
    final /* synthetic */ PhotoPlaybackViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ksg(PhotoPlaybackViewModel photoPlaybackViewModel) {
        super(1);
        this.this$0 = photoPlaybackViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PhotoInputArgumentsViewModel.DataSource dataSource) {
        invoke(dataSource);
        return Unit.INSTANCE;
    }

    public final void invoke(PhotoInputArgumentsViewModel.DataSource dataSource) {
        PhotoPlaybackViewModel photoPlaybackViewModel = this.this$0;
        photoPlaybackViewModel.y = dataSource != null ? dataSource.f : -1;
        photoPlaybackViewModel.D.b(PlaybackControlType.LOCAL_PLAYBACK);
    }
}
