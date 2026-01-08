package com.oplus.aiunit.vision;

import android.graphics.Point;
import android.os.Bundle;
import android.provider.CloudMediaProvider;
import com.oplus.tblplayer.IMediaPlayer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GalleryPickerSurfaceController.kt */
/* loaded from: classes9.dex */
public final class cm8 implements IMediaPlayer.OnPlayerEventListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ em8 f2895a;

    /* compiled from: GalleryPickerSurfaceController.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $height;
        final /* synthetic */ float $pixelWidthHeightRatio;
        final /* synthetic */ int $rotationDegrees;
        final /* synthetic */ int $width;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, int i2, int i3, float f) {
            super(0);
            this.$width = i;
            this.$height = i2;
            this.$rotationDegrees = i3;
            this.$pixelWidthHeightRatio = f;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onDownstreamSizeChanged: width=" + this.$width + ", height=" + this.$height + ", rotation=" + this.$rotationDegrees + ", ratio=" + this.$pixelWidthHeightRatio;
        }
    }

    /* compiled from: GalleryPickerSurfaceController.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isPlaying;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z) {
            super(0);
            this.$isPlaying = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onIsPlayingChanged] called: " + this.$isPlaying;
        }
    }

    /* compiled from: GalleryPickerSurfaceController.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ int $playbackState;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i) {
            super(0);
            this.$playbackState = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onPlayerStateChanged] Player state changed to: " + this.$playbackState;
        }
    }

    /* compiled from: GalleryPickerSurfaceController.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onPlayerStateChanged]: STATE_PREPARING";
        }
    }

    /* compiled from: GalleryPickerSurfaceController.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onPlayerStateChanged] STATE_PREPARED";
        }
    }

    /* compiled from: GalleryPickerSurfaceController.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onPlayerStateChanged] STATE_STARTED";
        }
    }

    /* compiled from: GalleryPickerSurfaceController.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onPlayerStateChanged] STATE_PAUSED";
        }
    }

    /* compiled from: GalleryPickerSurfaceController.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onPlayerStateChanged] STATE_STOPPED";
        }
    }

    /* compiled from: GalleryPickerSurfaceController.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onPlayerStateChanged]: STATE_END";
        }
    }

    /* compiled from: GalleryPickerSurfaceController.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onPlayerStateChanged]: STATE_ERROR";
        }
    }

    public cm8(em8 em8) {
        this.f2895a = em8;
    }

    @Override // com.oplus.tblplayer.IMediaPlayer.OnPlayerEventListener
    public final void onDownstreamSizeChanged(IMediaPlayer iMediaPlayer, int i2, int i3, int i4, float f2) {
        Intrinsics.checkNotNullParameter(iMediaPlayer, "mp");
        kg8.c("GalleryPickerSurfaceController", 3, new a(i2, i3, i4, f2));
        Point point = new Point(i2, i3);
        long duration = iMediaPlayer.getDuration();
        long currentPosition = iMediaPlayer.getCurrentPosition();
        em8 em8 = this.f2895a;
        em8.getClass();
        Bundle a2 = em8.a(duration, currentPosition);
        a2.putParcelable("android.content.extra.SIZE", point);
        a2.putInt("video_rotation", i4);
        em8.e.setPlaybackState(em8.h, 8, a2);
    }

    @Override // com.oplus.tblplayer.IMediaPlayer.OnPlayerEventListener
    public final void onIsPlayingChanged(IMediaPlayer iMediaPlayer, boolean z) {
        Intrinsics.checkNotNullParameter(iMediaPlayer, "mp");
        int i2 = 3;
        kg8.c("GalleryPickerSurfaceController", 3, new b(z));
        em8 em8 = this.f2895a;
        if (z) {
            em8.b();
        } else {
            em8.c();
        }
        CloudMediaProvider.CloudMediaSurfaceStateChangedCallback cloudMediaSurfaceStateChangedCallback = em8.e;
        int i3 = em8.h;
        if (!z) {
            i2 = 4;
        }
        cloudMediaSurfaceStateChangedCallback.setPlaybackState(i3, i2, em8.a(iMediaPlayer.getDuration(), iMediaPlayer.getCurrentPosition()));
    }

    @Override // com.oplus.tblplayer.IMediaPlayer.OnPlayerEventListener
    public final void onPlayerStateChanged(IMediaPlayer iMediaPlayer, int i2) {
        Intrinsics.checkNotNullParameter(iMediaPlayer, "mp");
        kg8.c("GalleryPickerSurfaceController", 3, new c(i2));
        em8 em8 = this.f2895a;
        if (i2 == 0) {
            kg8.H("GalleryPickerSurfaceController", 3, j.INSTANCE);
            em8.c();
            em8.e.setPlaybackState(em8.h, 7, (Bundle) null);
        } else if (i2 == 4) {
            kg8.c("GalleryPickerSurfaceController", 3, d.INSTANCE);
            em8.e.setPlaybackState(em8.h, 1, (Bundle) null);
        } else if (i2 == 8) {
            kg8.c("GalleryPickerSurfaceController", 3, e.INSTANCE);
            em8.e.setPlaybackState(em8.h, 2, em8.a(iMediaPlayer.getCurrentPosition(), iMediaPlayer.getDuration()));
            IMediaPlayer iMediaPlayer2 = em8.g;
            if (iMediaPlayer2 != null) {
                iMediaPlayer2.start();
            }
        } else if (i2 == 16) {
            em8.b();
            kg8.c("GalleryPickerSurfaceController", 3, f.INSTANCE);
        } else if (i2 == 32) {
            em8.c();
            kg8.c("GalleryPickerSurfaceController", 3, g.INSTANCE);
        } else if (i2 == 64) {
            em8.c();
            kg8.c("GalleryPickerSurfaceController", 3, h.INSTANCE);
        } else if (i2 == 256) {
            kg8.c("GalleryPickerSurfaceController", 3, i.INSTANCE);
            em8.c();
            em8.e.setPlaybackState(em8.h, 5, (Bundle) null);
        }
    }
}
