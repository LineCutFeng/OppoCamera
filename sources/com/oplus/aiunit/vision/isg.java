package com.oplus.aiunit.vision;

import com.oplus.gallery.common.playbackcontrol.PlaybackState;
import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel;
import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PlaybackControlType;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPlaybackViewModel.kt */
/* loaded from: classes8.dex */
public final class isg extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ PhotoPlaybackViewModel this$0;

    /* compiled from: PhotoPlaybackViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Boolean $isCasting;
        final /* synthetic */ boolean $isCastingPlayback;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Boolean bool, boolean z) {
            super(0);
            this.$isCasting = bool;
            this.$isCastingPlayback = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[subscribeStatesFromViewModel] outputChannels.observeForever isCasting=" + this.$isCasting + " isCastingPlayback=" + this.$isCastingPlayback;
        }
    }

    /* compiled from: PhotoPlaybackViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ PlaybackControlType $playbackControlType;
        final /* synthetic */ long $position;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j, PlaybackControlType playbackControlType) {
            super(0);
            this.$position = j;
            this.$playbackControlType = playbackControlType;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[subscribeStatesFromViewModel] position=" + this.$position + " playbackControlType=" + this.$playbackControlType;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public isg(PhotoPlaybackViewModel photoPlaybackViewModel) {
        super(1);
        this.this$0 = photoPlaybackViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool);
        return Unit.INSTANCE;
    }

    public final void invoke(Boolean bool) {
        PlaybackControlType playbackControlType = this.this$0.D.d;
        PlaybackControlType playbackControlType2 = PlaybackControlType.CASTING_PLAYBACK;
        boolean z = playbackControlType == playbackControlType2;
        kg8.i("PhotoPlaybackViewModel", new a(bool, z), 2);
        Intrinsics.checkNotNull(bool);
        if (bool.booleanValue() && z) {
            return;
        }
        if (bool.booleanValue() || z) {
            long currentPosition = this.this$0.D.e.getCurrentPosition();
            this.this$0.D.e.j(PlaybackState.PAUSED, null);
            if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
                this.this$0.getClass();
                playbackControlType2 = PlaybackControlType.LOCAL_PLAYBACK;
            }
            this.this$0.D.b(playbackControlType2);
            nia nia = this.this$0.D.e;
            kg8.i("PhotoPlaybackViewModel", new b(currentPosition, playbackControlType2), 2);
            if (nia.c().j == AVController.LoadingState.LOADED) {
                nia.a(currentPosition, null);
            } else {
                nia.n(Long.valueOf(currentPosition));
                nia.j(PlaybackState.PLAYING, null);
            }
            this.this$0.D.e.j(PlaybackState.PLAYING, null);
        }
    }
}
