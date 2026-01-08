package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.kqh;
import com.oplus.gallery.common.playbackcontrol.PlaybackRequest;
import com.oplus.gallery.common.playbackcontrol.PlaybackState;
import com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationPlaybackControl.kt */
/* loaded from: classes8.dex */
public final class gqh implements nia {

    /* renamed from: a  reason: collision with root package name */
    public AVController f4704a;
    public final AVController.c b;
    public final IAudioVolumeController c;
    public final tia d;
    public boolean f;
    public boolean g;
    public boolean i;
    public boolean j;
    public boolean k;
    public Long l;
    public final String e = "PresentationPlaybackControl";
    public long h = -1;
    public final hqh m = new hqh(this);

    /* compiled from: PresentationPlaybackControl.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f4705a;

        static {
            int[] iArr = new int[PlaybackState.values().length];
            try {
                iArr[PlaybackState.PLAYING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlaybackState.PAUSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PlaybackState.STOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f4705a = iArr;
        }
    }

    /* compiled from: PresentationPlaybackControl.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Long $position;
        final /* synthetic */ gqh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(gqh gqh, Long l) {
            super(0);
            this.this$0 = gqh;
            this.$position = l;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[recordPosition] current=" + this.this$0.f4704a + ", expect position=" + this.$position;
        }
    }

    /* compiled from: PresentationPlaybackControl.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ AVController.SeekType $actualSeekType;
        final /* synthetic */ long $position;
        final /* synthetic */ AVController.SeekType $seekType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j, AVController.SeekType seekType, AVController.SeekType seekType2) {
            super(0);
            this.$position = j;
            this.$seekType = seekType;
            this.$actualSeekType = seekType2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[seekTo] position=" + this.$position + ", pendingSeekType=" + this.$seekType + ", actualSeekType=" + this.$actualSeekType;
        }
    }

    public gqh(kqh.a aVar, IAudioVolumeController iAudioVolumeController, lqh lqh) {
        AVController.a.C1016a aVar2 = AVController.a.f15530a;
        Intrinsics.checkNotNullParameter(aVar2, "playerController");
        Intrinsics.checkNotNullParameter(lqh, "playbackInfoChangedListener");
        this.f4704a = aVar2;
        this.b = aVar;
        this.c = iAudioVolumeController;
        this.d = lqh;
        PlaybackRequest playbackRequest = PlaybackRequest.INITIALIZE;
    }

    @Override // com.oplus.aiunit.vision.nia
    public final void a(long j, AVController.SeekType seekType) {
        AVController.SeekType seekType2;
        if (seekType != null) {
            seekType2 = seekType;
        } else if (this.g) {
            seekType2 = AVController.SeekType.ENABLE_PREVIEW;
        } else {
            seekType2 = AVController.SeekType.NORMAL;
        }
        kg8.i(this.e, new c(j, seekType, seekType2), 2);
        if (this.g) {
            this.h = j;
        }
        this.f4704a.a(j, seekType2);
        tia q = q();
        if (q != null) {
            q.c();
        }
    }

    @Override // com.oplus.aiunit.vision.nia
    public final void b(boolean z) {
        kg8.e(this.e, vm2.b("[setMute] isMute: ", z), null);
        this.j = z;
        this.f4704a.b(z);
        tia q = q();
        if (q != null) {
            q.c();
        }
    }

    @Override // com.oplus.aiunit.vision.nia
    public final AVController.d c() {
        return this.f4704a.c();
    }

    @Override // com.oplus.aiunit.vision.nia
    public final boolean d() {
        return this.f4704a.d();
    }

    @Override // com.oplus.aiunit.vision.nia
    public final void e() {
        String str = this.e;
        kg8.e(str, "[exitPreviewSeeking] isPlayingBeforeSeeking=" + this.i, null);
        boolean z = false;
        this.g = false;
        this.f4704a.a(this.h, AVController.SeekType.DISABLE_PREVIEW);
        this.h = -1;
        if (this.i) {
            AVController.d c2 = this.f4704a.c();
            if (c2.d >= c2.c) {
                z = true;
            }
            if (z) {
                kg8.e(str, "[exitPreviewSeeking] resetPlayerToStartPosition, because at end position", null);
                r();
                return;
            }
            kg8.e(str, "[exitPreviewSeeking] play, playing before seeking", null);
            j(PlaybackState.PLAYING, null);
        }
    }

    @Override // com.oplus.aiunit.vision.nia
    public final boolean f() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.nia
    public final int g() {
        AVController aVController = this.f4704a;
        Intrinsics.checkNotNullParameter(aVController, "<this>");
        return aVController.hashCode();
    }

    @Override // com.oplus.aiunit.vision.nia
    public final long getCurrentPosition() {
        Long l = this.l;
        if (l != null) {
            return l.longValue();
        }
        return this.f4704a.getCurrentPosition();
    }

    @Override // com.oplus.aiunit.vision.nia
    public final long getDuration() {
        return this.f4704a.getDuration();
    }

    @Override // com.oplus.aiunit.vision.nia
    public final boolean h() {
        return Intrinsics.areEqual(this.f4704a, AVController.a.f15530a);
    }

    @Override // com.oplus.aiunit.vision.nia
    public final void i(AVController aVController) {
        Intrinsics.checkNotNullParameter(aVController, "avController");
        kg8.e(this.e, "[changeCurrentPlayer] old=" + this.f4704a + ", new=" + aVController, null);
        if (!Intrinsics.areEqual(this.f4704a, aVController)) {
            k(null);
            this.f4704a = aVController;
            AVController.b.a(aVController, this.m, 6);
            tia q = q();
            if (q != null) {
                q.c();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.nia
    public final boolean isPlaying() {
        return this.f4704a.isPlaying();
    }

    @Override // com.oplus.aiunit.vision.nia
    public final void j(PlaybackState playbackState, PlaybackRequest playbackRequest) {
        Intrinsics.checkNotNullParameter(playbackState, "playState");
        int i = a.f4705a[playbackState.ordinal()];
        String str = this.e;
        if (i != 1) {
            if (i == 2) {
                kg8.e(str, "[pause]", null);
                this.f4704a.pause();
            } else if (i != 3) {
                kg8.e("PresentationPlaybackControl", "changePlayerState, ignore playbackState: " + playbackState, null);
            } else {
                kg8.e(str, "[stop]", null);
                this.f4704a.stop();
            }
        } else if (!this.g) {
            kg8.e(str, "[play]", null);
            this.f4704a.b(this.j);
            this.f4704a.g(null);
        }
        if (playbackRequest != null) {
            kg8.e("PresentationPlaybackControl", "changePlayerState, playbackRequest: " + playbackRequest, null);
        }
    }

    @Override // com.oplus.aiunit.vision.nia
    public final void k(AVController aVController) {
        String str = this.e;
        kg8.e(str, "[clearCurrentPlayer] current=" + this.f4704a + ", expect=" + aVController, null);
        if (h()) {
            tia q = q();
            if (q != null) {
                q.c();
            }
        } else if (aVController == null || Intrinsics.areEqual(aVController, this.f4704a)) {
            j(PlaybackState.PAUSED, null);
            this.g = false;
            this.h = 0;
            this.i = false;
            this.f4704a.i(this.m);
            this.f4704a = AVController.a.f15530a;
            tia q2 = q();
            if (q2 != null) {
                q2.b();
            }
            tia q3 = q();
            if (q3 != null) {
                q3.c();
            }
        } else {
            kg8.e(str, "[clearCurrentPlayer] ignored, current player not equals expect player", null);
        }
    }

    @Override // com.oplus.aiunit.vision.nia
    public final void l(boolean z) {
        this.f = z;
    }

    @Override // com.oplus.aiunit.vision.nia
    public final void m() {
        String str = this.e;
        kg8.e(str, "[enterPreviewSeeking]", null);
        this.g = true;
        this.i = this.f4704a.c().e;
        long currentPosition = this.f4704a.getCurrentPosition();
        this.h = currentPosition;
        this.f4704a.a(currentPosition, AVController.SeekType.ENABLE_PREVIEW);
        if (this.i) {
            kg8.e(str, "[enterPreviewSeeking] pause, playing before seeking", null);
            j(PlaybackState.PAUSED, null);
        }
    }

    @Override // com.oplus.aiunit.vision.nia
    public final void n(Long l) {
        kg8.i(this.e, new b(this, l), 2);
        if (h()) {
            this.l = null;
            tia q = q();
            if (q != null) {
                q.c();
                return;
            }
            return;
        }
        this.l = l;
    }

    @Override // com.oplus.aiunit.vision.nia
    public final boolean o() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.nia
    public final void p(boolean z, boolean z2) {
        boolean z3;
        kg8.e(this.e, vm2.b("[notifyWindowFocusChanged] isFocused=", z), null);
        boolean z4 = false;
        if (!z) {
            if (this.f4704a.c().e || this.f4704a.c().l) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (this.k || z3) {
                z4 = true;
            }
            this.k = z4;
            if (this.f4704a.c().e) {
                j(PlaybackState.PAUSED, null);
            }
        } else if (this.k) {
            j(PlaybackState.PLAYING, null);
            this.k = false;
        }
    }

    public final tia q() {
        if (this.f) {
            return this.d;
        }
        return null;
    }

    public final void r() {
        kg8.e("PresentationPlaybackControl", "resetPlayerToStartPosition", null);
        this.f4704a.a(0, AVController.SeekType.NORMAL);
        tia q = q();
        if (q != null) {
            q.b();
        }
        j(PlaybackState.PAUSED, null);
    }

    @Override // com.oplus.aiunit.vision.nia
    public final void setLooping(boolean z) {
        this.f4704a.setLooping(z);
    }
}
