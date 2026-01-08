package com.oplus.aiunit.vision;

import com.oplus.gallery.common.playbackcontrol.PlaybackRequest;
import com.oplus.gallery.common.playbackcontrol.PlaybackState;
import com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController;
import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.MediaSourceState;
import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLocalPlaybackControl.kt */
/* loaded from: classes8.dex */
public class x2g implements nia {

    /* renamed from: a  reason: collision with root package name */
    public AVController f11945a;
    public final AVController.c b;
    public final Function0<IAudioVolumeController> c;
    public final tia d;
    public final Function0<? extends MediaSourceState> e;
    public final Function0<Boolean> f;
    public final Function0<Boolean> g;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean m;
    public Long n;
    public boolean p;
    public final String h = "PhotoLocalPlaybackControl";
    public long l = -1;
    public final Lazy o = LazyKt.lazy(new y2g(this));
    public boolean q = true;
    public PlaybackRequest r = PlaybackRequest.INITIALIZE;
    public final z2g s = new z2g(this);

    /* compiled from: PhotoLocalPlaybackControl.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f11946a;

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
            f11946a = iArr;
        }
    }

    /* compiled from: PhotoLocalPlaybackControl.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ AVController $avController;
        final /* synthetic */ x2g this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(x2g x2g, AVController aVController) {
            super(0);
            this.this$0 = x2g;
            this.$avController = aVController;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[changeCurrentPlayer] old=" + this.this$0.f11945a + ", new=" + this.$avController;
        }
    }

    /* compiled from: PhotoLocalPlaybackControl.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ x2g this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(x2g x2g) {
            super(0);
            this.this$0 = x2g;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[play] shouldMutePlayer=" + this.this$0.r() + " playerController=" + this.this$0.f11945a;
        }
    }

    /* compiled from: PhotoLocalPlaybackControl.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ x2g this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(x2g x2g) {
            super(0);
            this.this$0 = x2g;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[pause] playerController=" + this.this$0.f11945a;
        }
    }

    /* compiled from: PhotoLocalPlaybackControl.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[stop]";
        }
    }

    /* compiled from: PhotoLocalPlaybackControl.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ PlaybackState $playState;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(PlaybackState playbackState) {
            super(0);
            this.$playState = playbackState;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "changePlayerState, ignore playbackState: " + this.$playState;
        }
    }

    /* compiled from: PhotoLocalPlaybackControl.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ AVController $avController;
        final /* synthetic */ x2g this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(x2g x2g, AVController aVController) {
            super(0);
            this.this$0 = x2g;
            this.$avController = aVController;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[clearCurrentPlayer] current=" + this.this$0.f11945a + ", expect=" + this.$avController;
        }
    }

    /* compiled from: PhotoLocalPlaybackControl.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[exitPreviewSeeking]Playing , schedule refresh PlaybackInfo";
        }
    }

    /* compiled from: PhotoLocalPlaybackControl.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ Long $position;
        final /* synthetic */ x2g this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(x2g x2g, Long l) {
            super(0);
            this.this$0 = x2g;
            this.$position = l;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[recordPosition] current=" + this.this$0.f11945a + ", expect position=" + this.$position;
        }
    }

    /* compiled from: PhotoLocalPlaybackControl.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ AVController.SeekType $actualSeekType;
        final /* synthetic */ long $position;
        final /* synthetic */ AVController.SeekType $seekType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(long j, AVController.SeekType seekType, AVController.SeekType seekType2) {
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

    public x2g(AVController aVController, PhotoPlaybackViewModel.a aVar, urg urg, tia tia, wrg wrg, Function0 function0, Function0 function02) {
        Intrinsics.checkNotNullParameter(aVController, "playerController");
        Intrinsics.checkNotNullParameter(urg, "audioControllerGetter");
        Intrinsics.checkNotNullParameter(tia, "playbackInfoChangedListener");
        Intrinsics.checkNotNullParameter(wrg, "mediaSourceStateGetter");
        Intrinsics.checkNotNullParameter(function02, "isInDetailsModeGetter");
        this.f11945a = aVController;
        this.b = aVar;
        this.c = urg;
        this.d = tia;
        this.e = wrg;
        this.f = function0;
        this.g = function02;
    }

    @Override // com.oplus.aiunit.vision.nia
    public void a(long j2, AVController.SeekType seekType) {
        AVController.SeekType seekType2;
        if (seekType != null) {
            seekType2 = seekType;
        } else if (this.k) {
            seekType2 = AVController.SeekType.ENABLE_PREVIEW;
        } else {
            seekType2 = AVController.SeekType.NORMAL;
        }
        kg8.i(s(), new j(j2, seekType, seekType2), 2);
        if (this.k) {
            this.l = j2;
        }
        this.f11945a.a(j2, seekType2);
        tia q = q();
        if (q != null) {
            q.c();
        }
    }

    @Override // com.oplus.aiunit.vision.nia
    public final void b(boolean z) {
        nl.f("[setMute] isMute: ", z, s(), null);
        this.f11945a.b(z);
        tia q = q();
        if (q != null) {
            q.c();
        }
    }

    @Override // com.oplus.aiunit.vision.nia
    public final AVController.d c() {
        return this.f11945a.c();
    }

    @Override // com.oplus.aiunit.vision.nia
    public final boolean d() {
        return this.f11945a.d();
    }

    @Override // com.oplus.aiunit.vision.nia
    public final void e() {
        if (this.k) {
            k3c.a(new StringBuilder("[exitPreviewSeeking] isPlayingBeforeSeeking="), this.m, s(), null);
            boolean z = false;
            this.k = false;
            this.f11945a.a(this.l, AVController.SeekType.DISABLE_PREVIEW);
            this.l = -1;
            if (this.m) {
                if (!c().h) {
                    AVController.d c2 = this.f11945a.c();
                    if (c2.d >= c2.c) {
                        z = true;
                    }
                    if (z) {
                        if (this.j) {
                            kg8.e(s(), "[exitPreviewSeeking] resetPlayerToStartPosition, because at end position", null);
                            this.f11945a.a(0, AVController.SeekType.NORMAL);
                            tia q = q();
                            if (q != null) {
                                q.b();
                            }
                            j(PlaybackState.PAUSED, null);
                            return;
                        }
                        return;
                    }
                }
                kg8.e(s(), "[exitPreviewSeeking] play, playing before seeking", null);
                j(PlaybackState.PLAYING, null);
            } else if (this.f11945a.c().e) {
                kg8.z("PhotoLocalPlaybackControl", null, h.INSTANCE);
                tia q2 = q();
                if (q2 != null) {
                    q2.a();
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.nia
    public final boolean f() {
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.nia
    public final int g() {
        AVController aVController = this.f11945a;
        Intrinsics.checkNotNullParameter(aVController, "<this>");
        return aVController.hashCode();
    }

    @Override // com.oplus.aiunit.vision.nia
    public final long getCurrentPosition() {
        Long l = this.n;
        if (l != null) {
            return l.longValue();
        }
        return this.f11945a.getCurrentPosition();
    }

    @Override // com.oplus.aiunit.vision.nia
    public final long getDuration() {
        return this.f11945a.getDuration();
    }

    @Override // com.oplus.aiunit.vision.nia
    public final boolean h() {
        return Intrinsics.areEqual(this.f11945a, AVController.a.f15530a);
    }

    @Override // com.oplus.aiunit.vision.nia
    public final void i(AVController aVController) {
        Intrinsics.checkNotNullParameter(aVController, "avController");
        kg8.c(s(), 3, new b(this, aVController));
        if (!Intrinsics.areEqual(this.f11945a, aVController)) {
            k(null);
            this.f11945a = aVController;
            j(PlaybackState.INITIALIZED, null);
            AVController.b.a(this.f11945a, this.s, 6);
            tia q = q();
            if (q != null) {
                q.c();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.nia
    public final boolean isPlaying() {
        return this.f11945a.isPlaying();
    }

    @Override // com.oplus.aiunit.vision.nia
    public final void j(PlaybackState playbackState, PlaybackRequest playbackRequest) {
        Intrinsics.checkNotNullParameter(playbackState, "playState");
        int i2 = a.f11946a[playbackState.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                kg8.c(s(), 3, new d(this));
                this.f11945a.pause();
            } else if (i2 != 3) {
                kg8.c("PhotoLocalPlaybackControl", 3, new f(playbackState));
            } else {
                kg8.c(s(), 3, e.INSTANCE);
                this.f11945a.stop();
            }
        } else if (!this.k) {
            kg8.c(s(), 3, new c(this));
            this.f11945a.b(r());
            this.f11945a.g(null);
        }
        if (playbackRequest != null) {
            this.r = playbackRequest;
        }
    }

    @Override // com.oplus.aiunit.vision.nia
    public final void k(AVController aVController) {
        kg8.c(s(), 3, new g(this, aVController));
        if (h()) {
            tia q = q();
            if (q != null) {
                q.c();
            }
        } else if (aVController == null || Intrinsics.areEqual(aVController, this.f11945a)) {
            j(PlaybackState.PAUSED, null);
            this.k = false;
            this.l = 0;
            this.m = false;
            this.p = false;
            this.f11945a.i(this.s);
            this.f11945a = AVController.a.f15530a;
            tia q2 = q();
            if (q2 != null) {
                q2.b();
            }
            tia q3 = q();
            if (q3 != null) {
                q3.c();
            }
        } else {
            kg8.e(s(), "[clearCurrentPlayer] ignored, current player not equals expect player", null);
        }
    }

    @Override // com.oplus.aiunit.vision.nia
    public final void l(boolean z) {
        this.i = z;
    }

    @Override // com.oplus.aiunit.vision.nia
    public final void m() {
        if (!this.k) {
            kg8.e(s(), "[enterPreviewSeeking]", null);
            this.k = true;
            this.m = this.f11945a.c().e;
            this.l = this.f11945a.getCurrentPosition();
            if (this.m) {
                kg8.e(s(), "[enterPreviewSeeking] pause, playing before seeking", null);
                j(PlaybackState.PAUSED, null);
            }
            this.f11945a.a(this.l, AVController.SeekType.ENABLE_PREVIEW);
        }
    }

    @Override // com.oplus.aiunit.vision.nia
    public void n(Long l) {
        kg8.i(s(), new i(this, l), 2);
        if (l == null) {
            this.f11945a.a(0, AVController.SeekType.NORMAL);
        }
        if (h()) {
            this.n = null;
            tia q = q();
            if (q != null) {
                q.c();
                return;
            }
            return;
        }
        this.n = l;
    }

    @Override // com.oplus.aiunit.vision.nia
    public final boolean o() {
        return this.p;
    }

    @Override // com.oplus.aiunit.vision.nia
    public void p(boolean z, boolean z2) {
        boolean z3;
        String s = s();
        StringBuilder b2 = nx9.b("[notifyWindowFocusChanged] isFocused=", z, " isForceToContinuePlaying=", z2, " shouldPlayAfterGetFocus=");
        b2.append(this.p);
        b2.append(" isInDetailsMode=");
        Function0<Boolean> function0 = this.g;
        b2.append(function0.invoke().booleanValue());
        kg8.e(s, b2.toString(), null);
        this.q = z;
        boolean z4 = true;
        if (!z) {
            if (this.f11945a.c().e || this.f11945a.c().l) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!this.p && !z3) {
                z4 = false;
            }
            this.p = z4;
            if (this.f11945a.c().e && !z2) {
                j(PlaybackState.PAUSED, null);
            }
        } else if (this.p) {
            this.p = false;
            Function0<Boolean> function02 = this.f;
            if (function02 == null || function02.invoke().booleanValue()) {
                z4 = false;
            }
            if (z4) {
                kg8.e(s(), "[notifyWindowFocusChanged] mobileNetwork not allow to play", null);
            } else if (!function0.invoke().booleanValue()) {
                j(PlaybackState.PLAYING, null);
            }
        }
    }

    public final tia q() {
        if (this.i) {
            return this.d;
        }
        return null;
    }

    public final boolean r() {
        IAudioVolumeController.AudioState audioState;
        IAudioVolumeController iAudioVolumeController = (IAudioVolumeController) this.o.getValue();
        if (iAudioVolumeController != null) {
            audioState = iAudioVolumeController.c();
        } else {
            audioState = null;
        }
        if (audioState == IAudioVolumeController.AudioState.AUDIO_STATE_MUTE) {
            return true;
        }
        return false;
    }

    public String s() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.nia
    public final void setLooping(boolean z) {
        this.f11945a.setLooping(z);
    }

    public void t() {
        Long l = this.n;
        if (l != null) {
            a(l.longValue(), null);
            this.n = null;
        }
    }
}
