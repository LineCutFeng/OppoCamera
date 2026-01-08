package com.oplus.gallery.standard_lib.codec.player;

import android.os.Handler;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.rd5;
import com.oplus.aiunit.vision.u8b;
import com.oplus.aiunit.vision.ym4;
import com.oplus.gallery.standard_lib.codec.player.AVPlayer;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;

/* compiled from: AVController.kt */
/* loaded from: classes10.dex */
public interface AVController {

    /* compiled from: AVController.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/standard_lib/codec/player/AVController$LoadingState;", "", "(Ljava/lang/String;I)V", "INIT", "LOADING", "LOADED", "FAILED", "libcodec_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes10.dex */
    public static final class LoadingState extends Enum<LoadingState> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ LoadingState[] $VALUES;
        public static final LoadingState INIT = new LoadingState("INIT", 0);
        public static final LoadingState LOADING = new LoadingState("LOADING", 1);
        public static final LoadingState LOADED = new LoadingState("LOADED", 2);
        public static final LoadingState FAILED = new LoadingState("FAILED", 3);

        private static final /* synthetic */ LoadingState[] $values() {
            return new LoadingState[]{INIT, LOADING, LOADED, FAILED};
        }

        static {
            LoadingState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private LoadingState(String str, int i) {
            super(str, i);
        }

        public static EnumEntries<LoadingState> getEntries() {
            return $ENTRIES;
        }

        public static LoadingState valueOf(String str) {
            return (LoadingState) Enum.valueOf(LoadingState.class, str);
        }

        public static LoadingState[] values() {
            return (LoadingState[]) $VALUES.clone();
        }
    }

    /* compiled from: AVController.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/oplus/gallery/standard_lib/codec/player/AVController$PlaybackState;", "", "(Ljava/lang/String;I)V", "IDLE", "INITIALIZED", "PREPARING", "PREPARED", "STARTED", "PAUSED", "STOPPED", "COMPLETED", "END", "ERROR", "libcodec_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes10.dex */
    public static final class PlaybackState extends Enum<PlaybackState> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ PlaybackState[] $VALUES;
        public static final PlaybackState IDLE = new PlaybackState("IDLE", 0);
        public static final PlaybackState INITIALIZED = new PlaybackState("INITIALIZED", 1);
        public static final PlaybackState PREPARING = new PlaybackState("PREPARING", 2);
        public static final PlaybackState PREPARED = new PlaybackState("PREPARED", 3);
        public static final PlaybackState STARTED = new PlaybackState("STARTED", 4);
        public static final PlaybackState PAUSED = new PlaybackState("PAUSED", 5);
        public static final PlaybackState STOPPED = new PlaybackState("STOPPED", 6);
        public static final PlaybackState COMPLETED = new PlaybackState("COMPLETED", 7);
        public static final PlaybackState END = new PlaybackState("END", 8);
        public static final PlaybackState ERROR = new PlaybackState("ERROR", 9);

        private static final /* synthetic */ PlaybackState[] $values() {
            return new PlaybackState[]{IDLE, INITIALIZED, PREPARING, PREPARED, STARTED, PAUSED, STOPPED, COMPLETED, END, ERROR};
        }

        static {
            PlaybackState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private PlaybackState(String str, int i) {
            super(str, i);
        }

        public static EnumEntries<PlaybackState> getEntries() {
            return $ENTRIES;
        }

        public static PlaybackState valueOf(String str) {
            return (PlaybackState) Enum.valueOf(PlaybackState.class, str);
        }

        public static PlaybackState[] values() {
            return (PlaybackState[]) $VALUES.clone();
        }
    }

    /* compiled from: AVController.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/standard_lib/codec/player/AVController$SeekType;", "", "(Ljava/lang/String;I)V", "NORMAL", "ENABLE_PREVIEW", "DISABLE_PREVIEW", "libcodec_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes10.dex */
    public static final class SeekType extends Enum<SeekType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ SeekType[] $VALUES;
        public static final SeekType NORMAL = new SeekType("NORMAL", 0);
        public static final SeekType ENABLE_PREVIEW = new SeekType("ENABLE_PREVIEW", 1);
        public static final SeekType DISABLE_PREVIEW = new SeekType("DISABLE_PREVIEW", 2);

        private static final /* synthetic */ SeekType[] $values() {
            return new SeekType[]{NORMAL, ENABLE_PREVIEW, DISABLE_PREVIEW};
        }

        static {
            SeekType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private SeekType(String str, int i) {
            super(str, i);
        }

        public static EnumEntries<SeekType> getEntries() {
            return $ENTRIES;
        }

        public static SeekType valueOf(String str) {
            return (SeekType) Enum.valueOf(SeekType.class, str);
        }

        public static SeekType[] values() {
            return (SeekType[]) $VALUES.clone();
        }
    }

    /* compiled from: AVController.kt */
    /* loaded from: classes10.dex */
    public static final class b {
        public static /* synthetic */ void a(AVController aVController, c cVar, int i) {
            boolean z;
            if ((i & 4) != 0) {
                z = true;
            } else {
                z = false;
            }
            aVController.h(cVar, null, z);
        }
    }

    /* compiled from: AVController.kt */
    /* loaded from: classes10.dex */
    public interface c {
        void a(AVController aVController, int i, int i2, String str);

        void b(AVController aVController, PlaybackState playbackState);

        void c(AVController aVController, int i, int i2, String str);
    }

    /* compiled from: AVController.kt */
    /* loaded from: classes10.dex */
    public static final class d {

        /* renamed from: a */
        public int f15531a;
        public int b;
        public long c;
        public long d;
        public boolean e;
        public boolean f;
        public boolean g;
        public boolean h;
        public final float i;
        public LoadingState j;
        public float k;
        public boolean l;
        public int m;
        public boolean n;
        public boolean o;
        public PlaybackState p;

        public d() {
            this(0);
        }

        public final void a(LoadingState loadingState) {
            Intrinsics.checkNotNullParameter(loadingState, "<set-?>");
            this.j = loadingState;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (this.f15531a == dVar.f15531a && this.b == dVar.b && this.c == dVar.c && this.d == dVar.d && this.e == dVar.e && this.f == dVar.f && this.g == dVar.g && this.h == dVar.h && Float.compare(this.i, dVar.i) == 0 && this.j == dVar.j && Float.compare(this.k, dVar.k) == 0 && this.l == dVar.l && this.m == dVar.m && this.n == dVar.n && this.o == dVar.o && this.p == dVar.p) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int a2 = ym4.a(this.i, rd5.a(this.h, rd5.a(this.g, rd5.a(this.f, rd5.a(this.e, u8b.a(this.d, u8b.a(this.c, l65.a(this.b, Integer.hashCode(this.f15531a) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
            return this.p.hashCode() + rd5.a(this.o, rd5.a(this.n, l65.a(this.m, rd5.a(this.l, ym4.a(this.k, (this.j.hashCode() + a2) * 31, 31), 31), 31), 31), 31);
        }

        public final String toString() {
            return "PlayingInfo(videoWidth=" + this.f15531a + ", videoHeight=" + this.b + ", duration=" + this.c + ", currentPosition=" + this.d + ", isPlaying=" + this.e + ", isSeeking=" + this.f + ", isMute=" + this.g + ", isLooping=" + this.h + ", playSpeed=" + this.i + ", loadingState=" + this.j + ", videoFrameRate=" + this.k + ", shouldPlayAfterPrepared=" + this.l + ", colorTransfer=" + this.m + ", isValidPlayer=" + this.n + ", isPlaybackAt120Fps=" + this.o + ", playbackState=" + this.p + ')';
        }

        public d(int i, int i2, long j, long j2, boolean z, boolean z2, boolean z3, boolean z4, float f, LoadingState loadingState, float f2, boolean z5, int i3, boolean z6, boolean z7, PlaybackState playbackState) {
            Intrinsics.checkNotNullParameter(loadingState, "loadingState");
            Intrinsics.checkNotNullParameter(playbackState, "playbackState");
            this.f15531a = i;
            this.b = i2;
            this.c = j;
            this.d = j2;
            this.e = z;
            this.f = z2;
            this.g = z3;
            this.h = z4;
            this.i = f;
            this.j = loadingState;
            this.k = f2;
            this.l = z5;
            this.m = i3;
            this.n = z6;
            this.o = z7;
            this.p = playbackState;
        }

        public /* synthetic */ d(int i) {
            this(0, 0, 0, 0, false, false, false, false, 1.0f, LoadingState.INIT, 0.0f, false, 3, true, false, PlaybackState.IDLE);
        }
    }

    void a(long j, SeekType seekType);

    void b(boolean z);

    d c();

    boolean d();

    void g(LongRange longRange);

    long getCurrentPosition();

    long getDuration();

    void h(c cVar, Handler handler, boolean z);

    void i(c cVar);

    boolean isPlaying();

    void l(AVPlayer.VideoPlayType videoPlayType);

    void pause();

    void setLooping(boolean z);

    void setVideoEffects(List<String> list);

    void stop();

    /* compiled from: AVController.kt */
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a */
        public static final C1016a f15530a = new C1016a();

        /* compiled from: AVController.kt */
        /* renamed from: com.oplus.gallery.standard_lib.codec.player.AVController$a$a */
        /* loaded from: classes10.dex */
        public static final class C1016a implements AVController {
            @Override // com.oplus.gallery.standard_lib.codec.player.AVController
            public final d c() {
                return new d(0);
            }

            @Override // com.oplus.gallery.standard_lib.codec.player.AVController
            public final boolean d() {
                return false;
            }

            @Override // com.oplus.gallery.standard_lib.codec.player.AVController
            public final long getCurrentPosition() {
                return 0;
            }

            @Override // com.oplus.gallery.standard_lib.codec.player.AVController
            public final long getDuration() {
                return 0;
            }

            @Override // com.oplus.gallery.standard_lib.codec.player.AVController
            public final void h(c cVar, Handler handler, boolean z) {
                Intrinsics.checkNotNullParameter(cVar, "listener");
            }

            @Override // com.oplus.gallery.standard_lib.codec.player.AVController
            public final void i(c cVar) {
                Intrinsics.checkNotNullParameter(cVar, "listener");
            }

            @Override // com.oplus.gallery.standard_lib.codec.player.AVController
            public final boolean isPlaying() {
                return false;
            }

            @Override // com.oplus.gallery.standard_lib.codec.player.AVController
            public final void l(AVPlayer.VideoPlayType videoPlayType) {
                Intrinsics.checkNotNullParameter(videoPlayType, "type");
            }

            @Override // com.oplus.gallery.standard_lib.codec.player.AVController
            public final void setVideoEffects(List<String> list) {
                Intrinsics.checkNotNullParameter(list, "effectKeys");
            }

            @Override // com.oplus.gallery.standard_lib.codec.player.AVController
            public final void pause() {
            }

            @Override // com.oplus.gallery.standard_lib.codec.player.AVController
            public final void stop() {
            }

            @Override // com.oplus.gallery.standard_lib.codec.player.AVController
            public final void b(boolean z) {
            }

            @Override // com.oplus.gallery.standard_lib.codec.player.AVController
            public final void g(LongRange longRange) {
            }

            @Override // com.oplus.gallery.standard_lib.codec.player.AVController
            public final void setLooping(boolean z) {
            }

            @Override // com.oplus.gallery.standard_lib.codec.player.AVController
            public final void a(long j, SeekType seekType) {
            }
        }
    }
}
