package com.oplus.aiunit.vision;

import com.oplus.gallery.common.playbackcontrol.PlaybackRequest;
import com.oplus.gallery.common.playbackcontrol.PlaybackState;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OLivePlaybackControl.kt */
/* loaded from: classes8.dex */
public final class ppd implements nia {

    /* renamed from: a  reason: collision with root package name */
    public AVController f8599a;
    public final AVController.c b;
    public boolean d;
    public final String c = "OLivePlaybackControl";
    public final qpd e = new qpd(this);

    /* compiled from: OLivePlaybackControl.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f8600a;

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
            f8600a = iArr;
        }
    }

    /* compiled from: OLivePlaybackControl.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ AVController.SeekType $actualSeekType;
        final /* synthetic */ long $position;
        final /* synthetic */ AVController.SeekType $seekType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j, AVController.SeekType seekType, AVController.SeekType seekType2) {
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

    public ppd(AVController.c cVar) {
        AVController.a.C1016a aVar = AVController.a.f15530a;
        Intrinsics.checkNotNullParameter(aVar, "playerController");
        this.f8599a = aVar;
        this.b = cVar;
        PlaybackRequest playbackRequest = PlaybackRequest.INITIALIZE;
    }

    @Override // com.oplus.aiunit.vision.nia
    public final void a(long j, AVController.SeekType seekType) {
        AVController.SeekType seekType2 = AVController.SeekType.NORMAL;
        kg8.i(this.c, new b(j, seekType, seekType2), 2);
        this.f8599a.a(j, seekType2);
    }

    @Override // com.oplus.aiunit.vision.nia
    public final void b(boolean z) {
        kg8.e(this.c, vm2.b("[setMute] isMute: ", z), null);
        this.f8599a.b(z);
    }

    @Override // com.oplus.aiunit.vision.nia
    public final AVController.d c() {
        return this.f8599a.c();
    }

    @Override // com.oplus.aiunit.vision.nia
    public final boolean d() {
        return this.f8599a.d();
    }

    @Override // com.oplus.aiunit.vision.nia
    public final boolean f() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.nia
    public final int g() {
        AVController aVController = this.f8599a;
        Intrinsics.checkNotNullParameter(aVController, "<this>");
        return aVController.hashCode();
    }

    @Override // com.oplus.aiunit.vision.nia
    public final long getCurrentPosition() {
        return this.f8599a.getCurrentPosition();
    }

    @Override // com.oplus.aiunit.vision.nia
    public final long getDuration() {
        return this.f8599a.getDuration();
    }

    @Override // com.oplus.aiunit.vision.nia
    public final boolean h() {
        return Intrinsics.areEqual(this.f8599a, AVController.a.f15530a);
    }

    @Override // com.oplus.aiunit.vision.nia
    public final void i(AVController aVController) {
        Intrinsics.checkNotNullParameter(aVController, "avController");
        kg8.e(this.c, "[changeCurrentPlayer] old=" + this.f8599a + ", new=" + aVController, null);
        if (!Intrinsics.areEqual(this.f8599a, aVController)) {
            k(null);
            this.f8599a = aVController;
            PlaybackRequest playbackRequest = PlaybackRequest.INITIALIZE;
            AVController.b.a(aVController, this.e, 2);
        }
    }

    @Override // com.oplus.aiunit.vision.nia
    public final boolean isPlaying() {
        return this.f8599a.isPlaying();
    }

    @Override // com.oplus.aiunit.vision.nia
    public final void j(PlaybackState playbackState, PlaybackRequest playbackRequest) {
        Intrinsics.checkNotNullParameter(playbackState, "playState");
        int i = a.f8600a[playbackState.ordinal()];
        String str = this.c;
        if (i == 1) {
            kg8.e(str, "[play] playerController=" + this.f8599a, null);
            this.f8599a.g(null);
        } else if (i == 2) {
            kg8.e(str, "[pause] playerController=" + this.f8599a, null);
            this.f8599a.pause();
        } else if (i != 3) {
            kg8.e("OLivePlaybackControl", "changePlayerState, ignore playbackState: " + playbackState, null);
        } else {
            kg8.e(str, "[stop]", null);
            this.f8599a.stop();
        }
    }

    @Override // com.oplus.aiunit.vision.nia
    public final void k(AVController aVController) {
        String str = this.c;
        kg8.e(str, "[clearCurrentPlayer] current=" + this.f8599a + ", expect=" + aVController, null);
        if (!h()) {
            if (aVController == null || Intrinsics.areEqual(aVController, this.f8599a)) {
                this.f8599a.i(this.e);
                j(PlaybackState.PAUSED, null);
                this.f8599a = AVController.a.f15530a;
                return;
            }
            kg8.e(str, "[clearCurrentPlayer] ignored, current player not equals expect player", null);
        }
    }

    @Override // com.oplus.aiunit.vision.nia
    public final void l(boolean z) {
        this.d = z;
    }

    @Override // com.oplus.aiunit.vision.nia
    public final boolean o() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.nia
    public final void p(boolean z, boolean z2) {
        kg8.e(this.c, vm2.b("[notifyWindowFocusChanged] isFocused=", z), null);
        j(PlaybackState.PAUSED, null);
    }

    @Override // com.oplus.aiunit.vision.nia
    public final void setLooping(boolean z) {
        this.f8599a.setLooping(z);
    }

    @Override // com.oplus.aiunit.vision.nia
    public final void e() {
    }

    @Override // com.oplus.aiunit.vision.nia
    public final void m() {
    }

    @Override // com.oplus.aiunit.vision.nia
    public final void n(Long l) {
    }
}
