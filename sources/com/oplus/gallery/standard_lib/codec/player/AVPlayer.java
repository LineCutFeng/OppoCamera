package com.oplus.gallery.standard_lib.codec.player;

import android.content.Context;
import android.graphics.ColorSpace;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.ArrayMap;
import androidx.annotation.VisibleForTesting;
import androidx.media3.session.SessionToken;
import com.oplus.aiunit.vision.fm2;
import com.oplus.aiunit.vision.ghc;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kj;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.lj;
import com.oplus.aiunit.vision.mu7;
import com.oplus.aiunit.vision.nj;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.que;
import com.oplus.aiunit.vision.rd5;
import com.oplus.aiunit.vision.tyk;
import com.oplus.aiunit.vision.xr4;
import com.oplus.aiunit.vision.yxh;
import com.oplus.channel.client.data.Action;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter;
import com.oplus.log.consts.BusinessType;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.LongRange;

/* compiled from: AVPlayer.kt */
@SourceDebugExtension({"SMAP\nAVPlayer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AVPlayer.kt\ncom/oplus/gallery/standard_lib/codec/player/AVPlayer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1011:1\n864#1,19:1013\n864#1,19:1032\n1#2:1012\n*S KotlinDebug\n*F\n+ 1 AVPlayer.kt\ncom/oplus/gallery/standard_lib/codec/player/AVPlayer\n*L\n845#1:1013,19\n853#1:1032,19\n*E\n"})
/* loaded from: classes10.dex */
public final class AVPlayer implements AVController, PlayerAdapter.b {

    /* renamed from: a  reason: collision with root package name */
    public final Context f15532a;
    public final PlayerAdapter.PlayerVendor b;
    public final a c;
    public final boolean d;
    public e e;
    public final HandlerThread i;
    public final Handler j;
    public boolean k;
    public LongRange l;
    public boolean m;
    public PlayerAdapter f = com.oplus.gallery.standard_lib.codec.player.adapter.a.f15548a;
    public AVController.PlaybackState g = AVController.PlaybackState.IDLE;
    public final ArrayMap<AVController.c, Handler> h = new ArrayMap<>();
    public final AVController.d n = new AVController.d(0);

    /* compiled from: AVPlayer.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/standard_lib/codec/player/AVPlayer$VideoPlayType;", "", "(Ljava/lang/String;I)V", "MAIN", "SUB", "libcodec_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes10.dex */
    public static final class VideoPlayType extends Enum<VideoPlayType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ VideoPlayType[] $VALUES;
        public static final VideoPlayType MAIN = new VideoPlayType("MAIN", 0);
        public static final VideoPlayType SUB = new VideoPlayType("SUB", 1);

        private static final /* synthetic */ VideoPlayType[] $values() {
            return new VideoPlayType[]{MAIN, SUB};
        }

        static {
            VideoPlayType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private VideoPlayType(String str, int i) {
        }

        public static EnumEntries<VideoPlayType> getEntries() {
            return $ENTRIES;
        }

        public static VideoPlayType valueOf(String str) {
            return (VideoPlayType) Enum.valueOf(VideoPlayType.class, str);
        }

        public static VideoPlayType[] values() {
            return (VideoPlayType[]) $VALUES.clone();
        }
    }

    /* compiled from: AVPlayer.kt */
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final ColorSpace f15533a;
        public final List<String> b;
        public final boolean c;
        public final VideoPlayType d;
        public final d e;

        public a() {
            this(false, 31);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f15533a, aVar.f15533a) && Intrinsics.areEqual(this.b, aVar.b) && this.c == aVar.c && this.d == aVar.d && Intrinsics.areEqual(this.e, aVar.e)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2;
            int i3;
            int i4 = 0;
            ColorSpace colorSpace = this.f15533a;
            if (colorSpace == null) {
                i = 0;
            } else {
                i = colorSpace.hashCode();
            }
            int i5 = i * 31;
            List<String> list = this.b;
            if (list == null) {
                i2 = 0;
            } else {
                i2 = list.hashCode();
            }
            int a2 = rd5.a(this.c, (i5 + i2) * 31, 31);
            VideoPlayType videoPlayType = this.d;
            if (videoPlayType == null) {
                i3 = 0;
            } else {
                i3 = videoPlayType.hashCode();
            }
            int i6 = (a2 + i3) * 31;
            d dVar = this.e;
            if (dVar != null) {
                i4 = dVar.hashCode();
            }
            return i6 + i4;
        }

        public final String toString() {
            return "AVPlayerOptions(colorSpace=" + this.f15533a + ", videoEffect=" + this.b + ", shouldPlaybackAt120Fps=" + this.c + ", playType=" + this.d + ", subVideoInfo=" + this.e + ')';
        }

        public a(ColorSpace colorSpace, List<String> list, boolean z, VideoPlayType videoPlayType, d dVar) {
            this.f15533a = colorSpace;
            this.b = list;
            this.c = z;
            this.d = videoPlayType;
            this.e = dVar;
        }

        public /* synthetic */ a(boolean z, int i) {
            this(null, null, (i & 4) != 0 ? false : z, null, null);
        }
    }

    /* compiled from: AVPlayer.kt */
    /* loaded from: classes10.dex */
    public static final class a0 extends Lambda implements Function0<Unit> {
        final /* synthetic */ AVPlayer this$0;

        /* compiled from: AVPlayer.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "unbindVideoSink async.";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a0(AVPlayer aVPlayer) {
            super(0);
            this.this$0 = aVPlayer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.c("AVPlayer", 5, a.INSTANCE);
            this.this$0.f.c();
        }
    }

    /* compiled from: AVPlayer.kt */
    /* loaded from: classes10.dex */
    public static final class b {
        @JvmStatic
        public static String a(int i) {
            if (i == Integer.MIN_VALUE) {
                return "MEDIA_ERROR_SYSTEM";
            }
            if (i == -2097150) {
                return "LOC_MEDIA_SOURCE_EXCEPTION";
            }
            if (i == -2097146) {
                return "ERROR_VIDEO_FRAME";
            }
            if (i == -1010) {
                return "MEDIA_ERROR_UNSUPPORTED";
            }
            if (i == -1007) {
                return "MEDIA_ERROR_MALFORMED";
            }
            if (i == -1004) {
                return "MEDIA_ERROR_IO";
            }
            if (i == -110) {
                return "MEDIA_ERROR_TIMED_OUT";
            }
            if (i == 1) {
                return "MEDIA_ERROR_UNKNOWN";
            }
            if (i == 100) {
                return "MEDIA_ERROR_SERVER_DIED";
            }
            if (i != 200) {
                return ghc.a("MEDIA_ERROR_UNKNOWN(", i, ')');
            }
            return "MEDIA_ERROR_NOT_VALID_FOR_PROGRESSIVE_PLAYBACK";
        }

        /* JADX WARNING: Removed duplicated region for block: B:27:0x0043 A[RETURN, SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:28:0x0046 A[RETURN, SYNTHETIC] */
        @kotlin.jvm.JvmStatic
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static java.lang.String b(int r2) {
            /*
                r0 = 1
                if (r2 == r0) goto L_0x0064
                r0 = 2
                if (r2 == r0) goto L_0x0061
                r0 = 804(0x324, float:1.127E-42)
                if (r2 == r0) goto L_0x005e
                r0 = 805(0x325, float:1.128E-42)
                if (r2 == r0) goto L_0x005b
                r0 = 901(0x385, float:1.263E-42)
                if (r2 == r0) goto L_0x0058
                r0 = 902(0x386, float:1.264E-42)
                if (r2 == r0) goto L_0x0055
                switch(r2) {
                    case -16777215: goto L_0x0031;
                    case -16777214: goto L_0x002e;
                    default: goto L_0x0019;
                }
            L_0x0019:
                switch(r2) {
                    case -16777212: goto L_0x003d;
                    case -16777211: goto L_0x003a;
                    case -16777210: goto L_0x0037;
                    case -16777209: goto L_0x0034;
                    default: goto L_0x001c;
                }
            L_0x001c:
                switch(r2) {
                    case -1048568: goto L_0x0040;
                    case -1048567: goto L_0x0046;
                    case -1048566: goto L_0x0043;
                    default: goto L_0x001f;
                }
            L_0x001f:
                switch(r2) {
                    case 700: goto L_0x0049;
                    case 701: goto L_0x0046;
                    case 702: goto L_0x0043;
                    default: goto L_0x0022;
                }
            L_0x0022:
                switch(r2) {
                    case 800: goto L_0x0052;
                    case 801: goto L_0x004f;
                    case 802: goto L_0x004c;
                    default: goto L_0x0025;
                }
            L_0x0025:
                java.lang.String r0 = "MEDIA_INFO_UNKNOWN("
                r1 = 41
                java.lang.String r2 = com.oplus.aiunit.vision.ghc.a(r0, r2, r1)
                goto L_0x0066
            L_0x002e:
                java.lang.String r2 = "MEDIA_INFO_START_RENDERING"
                goto L_0x0066
            L_0x0031:
                java.lang.String r2 = "MEDIA_INFO_READY_TO_PLAY"
                goto L_0x0066
            L_0x0034:
                java.lang.String r2 = "MEDIA_INFO_SOUND_CHANGED"
                goto L_0x0066
            L_0x0037:
                java.lang.String r2 = "MEDIA_INFO_SEEK_COMPLETE"
                goto L_0x0066
            L_0x003a:
                java.lang.String r2 = "MEDIA_INFO_HDR_VIDEO"
                goto L_0x0066
            L_0x003d:
                java.lang.String r2 = "MEDIA_INFO_PLAY_COMPLETE"
                goto L_0x0066
            L_0x0040:
                java.lang.String r2 = "MEDIA_INFO_PLAYING_INFO_READY"
                goto L_0x0066
            L_0x0043:
                java.lang.String r2 = "MEDIA_INFO_BUFFERING_END"
                goto L_0x0066
            L_0x0046:
                java.lang.String r2 = "MEDIA_INFO_BUFFERING_START"
                goto L_0x0066
            L_0x0049:
                java.lang.String r2 = "MEDIA_INFO_VIDEO_TRACK_LAGGING"
                goto L_0x0066
            L_0x004c:
                java.lang.String r2 = "MEDIA_INFO_METADATA_UPDATE"
                goto L_0x0066
            L_0x004f:
                java.lang.String r2 = "MEDIA_INFO_NOT_SEEKABLE"
                goto L_0x0066
            L_0x0052:
                java.lang.String r2 = "MEDIA_INFO_BAD_INTERLEAVING"
                goto L_0x0066
            L_0x0055:
                java.lang.String r2 = "MEDIA_INFO_SUBTITLE_TIMED_OUT"
                goto L_0x0066
            L_0x0058:
                java.lang.String r2 = "MEDIA_INFO_UNSUPPORTED_SUBTITLE"
                goto L_0x0066
            L_0x005b:
                java.lang.String r2 = "MEDIA_INFO_VIDEO_NOT_PLAYING"
                goto L_0x0066
            L_0x005e:
                java.lang.String r2 = "MEDIA_INFO_AUDIO_NOT_PLAYING"
                goto L_0x0066
            L_0x0061:
                java.lang.String r2 = "MEDIA_INFO_STARTED_AS_NEXT"
                goto L_0x0066
            L_0x0064:
                java.lang.String r2 = "MEDIA_INFO_UNKNOWN"
            L_0x0066:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.standard_lib.codec.player.AVPlayer.b.b(int):java.lang.String");
        }
    }

    /* compiled from: AVPlayer.kt */
    /* loaded from: classes10.dex */
    public static final class b0 extends Lambda implements Function0<String> {
        public static final b0 INSTANCE = new b0();

        public b0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "AVPlayer.unbindVideoSink";
        }
    }

    /* compiled from: AVPlayer.kt */
    /* loaded from: classes10.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final SessionToken f15534a;
        public final int b;
        public final int c;
        public final long d;

        public c() {
            this(null, 0, 0, 0);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (Intrinsics.areEqual(this.f15534a, cVar.f15534a) && this.b == cVar.b && this.c == cVar.c && this.d == cVar.d) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            SessionToken sessionToken = this.f15534a;
            if (sessionToken == null) {
                i = 0;
            } else {
                i = sessionToken.hashCode();
            }
            return Long.hashCode(this.d) + l65.a(this.c, l65.a(this.b, i * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Media3Source(token=");
            sb.append(this.f15534a);
            sb.append(", mediaWidth=");
            sb.append(this.b);
            sb.append(", mediaHeight=");
            sb.append(this.c);
            sb.append(", duration=");
            return mu7.a(sb, this.d, ')');
        }

        public c(SessionToken sessionToken, int i, int i2, long j) {
            this.f15534a = sessionToken;
            this.b = i;
            this.c = i2;
            this.d = j;
        }
    }

    /* compiled from: AVPlayer.kt */
    /* loaded from: classes10.dex */
    public static final class c0 extends Lambda implements Function0<Unit> {
        final /* synthetic */ AVPlayer this$0;

        /* compiled from: AVPlayer.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "unbindVideoSink synchronized.";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c0(AVPlayer aVPlayer) {
            super(0);
            this.this$0 = aVPlayer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.c("AVPlayer", 5, a.INSTANCE);
            this.this$0.f.c();
        }
    }

    /* compiled from: AVPlayer.kt */
    /* loaded from: classes10.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        public final long f15535a;
        public final long b;

        public d(long j, long j2) {
            this.f15535a = j;
            this.b = j2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (this.f15535a == dVar.f15535a && this.b == dVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Long.hashCode(this.b) + (Long.hashCode(this.f15535a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("VideoInfo(offset=");
            sb.append(this.f15535a);
            sb.append(", length=");
            return mu7.a(sb, this.b, ')');
        }
    }

    /* compiled from: AVPlayer.kt */
    /* loaded from: classes10.dex */
    public static final class d0 extends Lambda implements Function0<String> {
        final /* synthetic */ AVController.PlaybackState $state;
        final /* synthetic */ AVPlayer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d0(AVPlayer aVPlayer, AVController.PlaybackState playbackState) {
            super(0);
            this.this$0 = aVPlayer;
            this.$state = playbackState;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<updatePlaybackState> currentState=" + this.this$0.g + " targetState=" + this.$state;
        }
    }

    /* compiled from: AVPlayer.kt */
    /* loaded from: classes10.dex */
    public static final class e0 extends Lambda implements Function1<AVController.c, Unit> {
        final /* synthetic */ AVController.PlaybackState $state;
        final /* synthetic */ AVPlayer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e0(AVPlayer aVPlayer, AVController.PlaybackState playbackState) {
            super(1);
            this.this$0 = aVPlayer;
            this.$state = playbackState;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AVController.c cVar) {
            invoke(cVar);
            return Unit.INSTANCE;
        }

        public final void invoke(AVController.c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "it");
            cVar.b(this.this$0, this.$state);
        }
    }

    /* compiled from: AVPlayer.kt */
    /* loaded from: classes10.dex */
    public static abstract class f {

        /* compiled from: AVPlayer.kt */
        /* loaded from: classes10.dex */
        public static final class a extends f {

            /* renamed from: a  reason: collision with root package name */
            public VideoPlayType f15537a;
            public final long b;
            public final long c;
            public final ColorSpace d;
            public final d e;

            public a(VideoPlayType videoPlayType, long j, long j2, ColorSpace colorSpace, d dVar) {
                this.f15537a = videoPlayType;
                this.b = j;
                this.c = j2;
                this.d = colorSpace;
                this.e = dVar;
            }
        }

        /* compiled from: AVPlayer.kt */
        /* loaded from: classes10.dex */
        public static final class b extends f {

            /* renamed from: a  reason: collision with root package name */
            public static final b f15538a = new b();
        }
    }

    /* compiled from: AVPlayer.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class g {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15539a;

        static {
            int[] iArr = new int[AVController.PlaybackState.values().length];
            try {
                iArr[AVController.PlaybackState.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AVController.PlaybackState.IDLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AVController.PlaybackState.INITIALIZED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AVController.PlaybackState.STOPPED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AVController.PlaybackState.PREPARED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AVController.PlaybackState.PREPARING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AVController.PlaybackState.STARTED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[AVController.PlaybackState.PAUSED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[AVController.PlaybackState.COMPLETED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f15539a = iArr;
        }
    }

    /* compiled from: AVPlayer.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function1<AVController.c, Unit> {
        final /* synthetic */ AVController.c $listener;
        final /* synthetic */ AVPlayer this$0;

        /* compiled from: AVPlayer.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f15540a;

            static {
                int[] iArr = new int[AVController.PlaybackState.values().length];
                try {
                    iArr[AVController.PlaybackState.ERROR.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AVController.PlaybackState.PREPARED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AVController.PlaybackState.COMPLETED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[AVController.PlaybackState.PAUSED.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[AVController.PlaybackState.STOPPED.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[AVController.PlaybackState.STARTED.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                f15540a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(AVController.c cVar, AVPlayer aVPlayer) {
            super(1);
            this.$listener = cVar;
            this.this$0 = aVPlayer;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AVController.c cVar) {
            invoke(cVar);
            return Unit.INSTANCE;
        }

        public final void invoke(AVController.c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "it");
            AVController.c cVar2 = this.$listener;
            AVPlayer aVPlayer = this.this$0;
            cVar2.b(aVPlayer, aVPlayer.g);
            switch (a.f15540a[this.this$0.g.ordinal()]) {
                case 1:
                    this.$listener.a(this.this$0, -2097151, -1, "null");
                    return;
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    this.$listener.c(this.this$0, -1048568, -1, "null");
                    return;
                default:
                    kg8.F("AVPlayer", "addOnEventListener, No information needs to be reported " + this.this$0.o());
                    return;
            }
        }
    }

    /* compiled from: AVPlayer.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function1<AVController.c, Unit> {
        final /* synthetic */ int $extra;
        final /* synthetic */ int $what;
        final /* synthetic */ AVPlayer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(AVPlayer aVPlayer, int i, int i2) {
            super(1);
            this.this$0 = aVPlayer;
            this.$what = i;
            this.$extra = i2;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AVController.c cVar) {
            invoke(cVar);
            return Unit.INSTANCE;
        }

        public final void invoke(AVController.c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "it");
            cVar.a(this.this$0, this.$what, this.$extra, "null");
        }
    }

    /* compiled from: AVPlayer.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function1<AVController.c, Unit> {
        final /* synthetic */ String $details;
        final /* synthetic */ int $extra;
        final /* synthetic */ int $what;
        final /* synthetic */ AVPlayer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(AVPlayer aVPlayer, int i, int i2, String str) {
            super(1);
            this.this$0 = aVPlayer;
            this.$what = i;
            this.$extra = i2;
            this.$details = str;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AVController.c cVar) {
            invoke(cVar);
            return Unit.INSTANCE;
        }

        public final void invoke(AVController.c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "it");
            cVar.c(this.this$0, this.$what, this.$extra, this.$details);
        }
    }

    /* compiled from: AVPlayer.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<Unit> {
        final /* synthetic */ AVPlayer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(AVPlayer aVPlayer) {
            super(0);
            this.this$0 = aVPlayer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.f.pause();
            this.this$0.z(AVController.PlaybackState.PAUSED);
        }
    }

    /* compiled from: AVPlayer.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function0<Unit> {
        final /* synthetic */ LongRange $positionRange;
        final /* synthetic */ AVPlayer this$0;

        /* compiled from: AVPlayer.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f15541a;

            static {
                int[] iArr = new int[AVController.PlaybackState.values().length];
                try {
                    iArr[AVController.PlaybackState.INITIALIZED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AVController.PlaybackState.STOPPED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AVController.PlaybackState.ERROR.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[AVController.PlaybackState.PREPARED.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[AVController.PlaybackState.PAUSED.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[AVController.PlaybackState.COMPLETED.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[AVController.PlaybackState.PREPARING.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                f15541a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(AVPlayer aVPlayer, LongRange longRange) {
            super(0);
            this.this$0 = aVPlayer;
            this.$positionRange = longRange;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            switch (a.f15541a[this.this$0.g.ordinal()]) {
                case 1:
                case 2:
                case 3:
                    AVPlayer aVPlayer = this.this$0;
                    aVPlayer.getClass();
                    aVPlayer.v("prepare", new c(aVPlayer, -1), new b(aVPlayer));
                    AVPlayer aVPlayer2 = this.this$0;
                    aVPlayer2.k = true;
                    aVPlayer2.l = this.$positionRange;
                    return;
                case 4:
                case 5:
                case 6:
                    AVPlayer aVPlayer3 = this.this$0;
                    LongRange longRange = this.$positionRange;
                    aVPlayer3.getClass();
                    aVPlayer3.v("start", new f(aVPlayer3, longRange), null);
                    return;
                case 7:
                    kg8.A("AVPlayer", "<play> request to play , but currentState is PREPARING");
                    AVPlayer aVPlayer4 = this.this$0;
                    aVPlayer4.k = true;
                    aVPlayer4.l = this.$positionRange;
                    return;
                default:
                    kg8.A("AVPlayer", "<play> ignore because " + this.this$0.o());
                    return;
            }
        }
    }

    /* compiled from: AVPlayer.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function0<Unit> {
        final /* synthetic */ AVPlayer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(AVPlayer aVPlayer) {
            super(0);
            this.this$0 = aVPlayer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.f.release();
            this.this$0.getClass();
            this.this$0.z(AVController.PlaybackState.END);
            this.this$0.i.quitSafely();
            this.this$0.j.removeCallbacksAndMessages(null);
        }
    }

    /* compiled from: AVPlayer.kt */
    /* loaded from: classes10.dex */
    public static final class n extends Lambda implements Function0<Unit> {
        final /* synthetic */ AVPlayer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(AVPlayer aVPlayer) {
            super(0);
            this.this$0 = aVPlayer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.f.reset();
            this.this$0.z(AVController.PlaybackState.IDLE);
        }
    }

    /* compiled from: AVPlayer.kt */
    /* loaded from: classes10.dex */
    public static final class o extends Lambda implements Function0<Unit> {
        final /* synthetic */ long $position;
        final /* synthetic */ AVController.SeekType $seekType;
        final /* synthetic */ AVPlayer this$0;

        /* compiled from: AVPlayer.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f15542a;

            static {
                int[] iArr = new int[AVController.SeekType.values().length];
                try {
                    iArr[AVController.SeekType.ENABLE_PREVIEW.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AVController.SeekType.DISABLE_PREVIEW.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AVController.SeekType.NORMAL.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f15542a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(AVPlayer aVPlayer, long j, AVController.SeekType seekType) {
            super(0);
            this.this$0 = aVPlayer;
            this.$position = j;
            this.$seekType = seekType;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.f.a(this.$position, this.$seekType);
            AVController.SeekType seekType = this.$seekType;
            int i = seekType == null ? -1 : a.f15542a[seekType.ordinal()];
            if (i == 1) {
                this.this$0.p().f = true;
            } else if (i == 2 || i == 3) {
                this.this$0.p().f = false;
            } else {
                kg8.e("AVPlayer", "seekTo: none", null);
            }
        }
    }

    /* compiled from: AVPlayer.kt */
    /* loaded from: classes10.dex */
    public static final class p extends Lambda implements Function1<Exception, Unit> {
        final /* synthetic */ AVPlayer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(AVPlayer aVPlayer) {
            super(1);
            this.this$0 = aVPlayer;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
            invoke(exc);
            return Unit.INSTANCE;
        }

        public final void invoke(Exception exc) {
            Intrinsics.checkNotNullParameter(exc, "it");
            kg8.o("AVPlayer", "<setDataSource> error " + exc + ", " + this.this$0.o(), null);
            AVPlayer aVPlayer = this.this$0;
            aVPlayer.k(aVPlayer.f, -2097151, -1, "null");
        }
    }

    /* compiled from: AVPlayer.kt */
    /* loaded from: classes10.dex */
    public static final class q extends Lambda implements Function0<Unit> {
        final /* synthetic */ e $videoSource;
        final /* synthetic */ AVPlayer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(AVPlayer aVPlayer, e eVar) {
            super(0);
            this.this$0 = aVPlayer;
            this.$videoSource = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.f.i(this.$videoSource);
            kg8.A("AVPlayer", "<setDataSource> videoSource = " + this.$videoSource + ", player = " + this.this$0.f);
            this.this$0.z(AVController.PlaybackState.INITIALIZED);
        }
    }

    /* compiled from: AVPlayer.kt */
    /* loaded from: classes10.dex */
    public static final class r extends Lambda implements Function0<Unit> {
        final /* synthetic */ boolean $looping;
        final /* synthetic */ AVPlayer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(AVPlayer aVPlayer, boolean z) {
            super(0);
            this.this$0 = aVPlayer;
            this.$looping = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            boolean z = this.this$0.p().h;
            boolean z2 = this.$looping;
            if (z != z2) {
                this.this$0.f.setLooping(z2);
                this.this$0.p().h = this.$looping;
            }
        }
    }

    /* compiled from: AVPlayer.kt */
    /* loaded from: classes10.dex */
    public static final class s extends Lambda implements Function0<String> {
        public static final s INSTANCE = new s();

        public s() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setPlayVideoType] not a olive video";
        }
    }

    /* compiled from: AVPlayer.kt */
    /* loaded from: classes10.dex */
    public static final class t extends Lambda implements Function0<String> {
        public static final t INSTANCE = new t();

        public t() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setPlayVideoType] set sub video, but sub video info is null";
        }
    }

    /* compiled from: AVPlayer.kt */
    /* loaded from: classes10.dex */
    public static final class u extends Lambda implements Function0<String> {
        final /* synthetic */ VideoPlayType $type;
        final /* synthetic */ f $videoSourceDescriptor;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u(f fVar, VideoPlayType videoPlayType) {
            super(0);
            this.$videoSourceDescriptor = fVar;
            this.$type = videoPlayType;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setPlayVideoType] currentType=" + ((f.a) this.$videoSourceDescriptor).f15537a + ", targetType=" + this.$type;
        }
    }

    /* compiled from: AVPlayer.kt */
    /* loaded from: classes10.dex */
    public static final class v extends Lambda implements Function0<Unit> {
        final /* synthetic */ AVPlayer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v(AVPlayer aVPlayer) {
            super(0);
            this.this$0 = aVPlayer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.s(-1);
        }
    }

    /* compiled from: AVPlayer.kt */
    /* loaded from: classes10.dex */
    public static final class w extends Lambda implements Function0<Unit> {
        final /* synthetic */ List<String> $effectKeys;
        final /* synthetic */ AVPlayer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public w(AVPlayer aVPlayer, List<String> list) {
            super(0);
            this.this$0 = aVPlayer;
            this.$effectKeys = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.f.setVideoEffects(this.$effectKeys);
        }
    }

    /* compiled from: AVPlayer.kt */
    /* loaded from: classes10.dex */
    public static final class x extends Lambda implements Function0<Unit> {
        final /* synthetic */ AVPlayer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public x(AVPlayer aVPlayer) {
            super(0);
            this.this$0 = aVPlayer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.f.stop();
            AVPlayer aVPlayer = this.this$0;
            aVPlayer.m = aVPlayer.g == AVController.PlaybackState.PREPARING;
            aVPlayer.z(AVController.PlaybackState.STOPPED);
        }
    }

    /* compiled from: AVPlayer.kt */
    /* loaded from: classes10.dex */
    public static final class y extends Lambda implements Function0<String> {
        public static final y INSTANCE = new y();

        public y() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "AVPlayer_setSurfaceViewDestroy";
        }
    }

    /* compiled from: AVPlayer.kt */
    /* loaded from: classes10.dex */
    public static final class z extends Lambda implements Function0<Unit> {
        final /* synthetic */ AVPlayer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public z(AVPlayer aVPlayer) {
            super(0);
            this.this$0 = aVPlayer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.f.f();
        }
    }

    public AVPlayer(Context context, PlayerAdapter.PlayerVendor playerVendor, a aVar, boolean z2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(playerVendor, "playerVendor");
        this.f15532a = context;
        this.b = playerVendor;
        this.c = aVar;
        this.d = z2;
        Uri uri = Uri.EMPTY;
        Intrinsics.checkNotNullExpressionValue(uri, "EMPTY");
        this.e = new e(context, uri, "", null, null, 120);
        HandlerThread handlerThread = new HandlerThread(playerVendor.name() + "Player_Thread@" + hashCode());
        handlerThread.start();
        this.i = handlerThread;
        this.j = new Handler(handlerThread.getLooper());
        v(playerVendor.name(), new a(this), null);
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController
    public final void a(long j2, AVController.SeekType seekType) {
        int i2 = g.f15539a[this.g.ordinal()];
        if (i2 == 5 || i2 == 7 || i2 == 8 || i2 == 9) {
            v("seek", new o(this, j2, seekType), null);
            return;
        }
        kg8.F("AVPlayer", "<seekTo> error State " + o());
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController
    public final void b(boolean z2) {
        float f2;
        if (p().g != z2) {
            if (z2) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            p().g = z2;
            v("setVolume", new e(this, f2, f2), new nj(f2, f2, this));
        }
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController
    public final AVController.d c() {
        AVController.d p2 = p();
        int i2 = p2.f15531a;
        int i3 = p2.b;
        long j2 = p2.c;
        long j3 = p2.d;
        boolean z2 = p2.e;
        boolean z3 = p2.f;
        boolean z4 = p2.g;
        boolean z5 = p2.h;
        float f2 = p2.i;
        AVController.LoadingState loadingState = p2.j;
        float f3 = p2.k;
        boolean z6 = p2.l;
        int i4 = p2.m;
        boolean z7 = p2.n;
        boolean z8 = p2.o;
        AVController.PlaybackState playbackState = p2.p;
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
        Intrinsics.checkNotNullParameter(playbackState, "playbackState");
        return new AVController.d(i2, i3, j2, j3, z2, z3, z4, z5, f2, loadingState, f3, z6, i4, z7, z8, playbackState);
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController
    public final boolean d() {
        return p().g;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter.b
    public final void e(PlayerAdapter playerAdapter, int i2, int i3, String str) {
        Intrinsics.checkNotNullParameter(playerAdapter, "player");
        Intrinsics.checkNotNullParameter(str, "details");
        kg8.A("AVPlayer", "<onInfo> player = " + playerAdapter + " what = " + b.b(i2) + " extra = " + b.b(i3) + " details = " + str);
        switch (i2) {
            case -16777211:
                this.e.h = i3;
                kg8.A("AVPlayer", "<onInfo> videoSource = " + this.e + ' ' + o());
                break;
            case -1048567:
                p().a(AVController.LoadingState.LOADING);
                break;
            case -1048566:
                p().a(AVController.LoadingState.LOADED);
                break;
        }
        w(null, new j(this, i2, i3, str));
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter.b
    public final void f(PlayerAdapter playerAdapter) {
        Intrinsics.checkNotNullParameter(playerAdapter, "player");
        e(playerAdapter, -16777212, -1, "null");
        z(AVController.PlaybackState.COMPLETED);
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController
    public final void g(LongRange longRange) {
        this.l = null;
        v(BusinessType.PLAY, new l(this, longRange), null);
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController
    public final long getCurrentPosition() {
        int i2 = g.f15539a[this.g.ordinal()];
        if (i2 == 5 || i2 == 7 || i2 == 8 || i2 == 9) {
            try {
                return this.f.getCurrentPosition();
            } catch (Exception e2) {
                kg8.o("AVPlayer", "<getCurrentPosition> error " + e2 + ' ' + o(), null);
            }
        }
        return 0;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController
    public final long getDuration() {
        return p().c;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController
    public final void h(AVController.c cVar, Handler handler, boolean z2) {
        Intrinsics.checkNotNullParameter(cVar, "listener");
        synchronized (this.h) {
            this.h.put(cVar, handler);
            Unit unit = Unit.INSTANCE;
        }
        if (!z2) {
            kg8.e("AVPlayer", "[addOnEventListener] ignore! isSticky = false, return", null);
        } else {
            w(cVar, new h(cVar, this));
        }
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController
    public final void i(AVController.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "listener");
        synchronized (this.h) {
            this.h.remove(cVar);
        }
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController
    public final boolean isPlaying() {
        if (this.g == AVController.PlaybackState.STARTED) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter.b
    public final void j(PlayerAdapter playerAdapter) {
        boolean z2;
        Intrinsics.checkNotNullParameter(playerAdapter, "player");
        if (this.m) {
            kg8.o("AVPlayer", "<onPrepared> player had stopped; " + o(), null);
            this.m = false;
            return;
        }
        p().a(AVController.LoadingState.LOADED);
        AVController.d p2 = p();
        try {
            p2.b = playerAdapter.getVideoHeight();
            p2.f15531a = playerAdapter.getVideoWidth();
            p2.c = playerAdapter.getDuration();
            p2.k = playerAdapter.g();
            a aVar = this.c;
            if (aVar != null) {
                z2 = aVar.c;
            } else {
                z2 = false;
            }
            p2.o = z2;
            kg8.e("AVPlayer", "<onPrepared>  playingInfo=" + p() + ' ', null);
        } catch (Exception e2) {
            kg8.o("AVPlayer", "<onPrepared> error " + e2 + ' ' + o(), null);
        }
        z(AVController.PlaybackState.PREPARED);
        kg8.A("AVPlayer", "<onPrepared> video is prepared for playback, " + o());
        e(playerAdapter, -1048568, -1, "null");
        e(playerAdapter, -16777215, -1, "null");
        if (this.k) {
            v("start", new f(this, this.l), null);
            this.k = false;
            this.l = null;
        }
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter.b
    public final void k(PlayerAdapter playerAdapter, int i2, int i3, String str) {
        Intrinsics.checkNotNullParameter(playerAdapter, "player");
        Intrinsics.checkNotNullParameter(str, "details");
        p().a(AVController.LoadingState.FAILED);
        z(AVController.PlaybackState.ERROR);
        kg8.o("AVPlayer", "<onError> " + b.a(i2) + ' ' + i2 + ' ' + i3 + ", " + o(), null);
        w(null, new i(this, i2, i3));
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController
    public final void l(VideoPlayType videoPlayType) {
        Intrinsics.checkNotNullParameter(videoPlayType, "type");
        f fVar = this.e.g;
        if (!(fVar instanceof f.a)) {
            kg8.H("AVPlayer", 3, s.INSTANCE);
            return;
        }
        f.a aVar = (f.a) fVar;
        if (aVar.f15537a != videoPlayType) {
            if (videoPlayType == VideoPlayType.SUB && aVar.e == null) {
                kg8.H("AVPlayer", 3, t.INSTANCE);
                return;
            }
            stop();
            u();
            kg8.c("AVPlayer", 3, new u(fVar, videoPlayType));
            aVar.f15537a = videoPlayType;
            x(this.e);
            v(BusinessType.PLAY, new v(this), null);
        }
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter.b
    public final void m(PlayerAdapter playerAdapter) {
        Intrinsics.checkNotNullParameter(playerAdapter, "player");
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter.b
    public final void n(PlayerAdapter playerAdapter) {
        Intrinsics.checkNotNullParameter(playerAdapter, "player");
        e(playerAdapter, -16777210, -1, "null");
    }

    public final String o() {
        return " hash=" + hashCode() + " Uri=" + this.e.b + ", state=" + this.g + " media3Source=" + this.e.f + ' ';
    }

    public final AVController.d p() {
        boolean isPlaying = isPlaying();
        AVController.d dVar = this.n;
        dVar.e = isPlaying;
        dVar.d = getCurrentPosition();
        dVar.l = this.k;
        dVar.m = this.e.h;
        dVar.n = this.f.isValid();
        AVController.PlaybackState playbackState = this.g;
        Intrinsics.checkNotNullParameter(playbackState, "<set-?>");
        dVar.p = playbackState;
        return dVar;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController
    public final void pause() {
        if (isPlaying()) {
            kg8.A("AVPlayer", "<pause> isPlayerPlaying = " + r() + ' ' + o());
            v(Action.LIFE_CIRCLE_VALUE_PAUSE, new k(this), null);
        } else {
            kg8.o("AVPlayer", "<pause> video is not playing", null);
        }
        if (this.k) {
            kg8.A("AVPlayer", "<pause> video is preparing for play " + o());
            this.k = false;
            this.l = null;
        }
    }

    public final int q() {
        return (int) (this.f.b() * ((float) p().f15531a));
    }

    @VisibleForTesting
    public final boolean r() {
        try {
            return this.f.isPlaying();
        } catch (Exception e2) {
            kg8.o("AVPlayer", "<isPlayerPlaying> get playing state error : " + e2 + ' ' + this.o(), null);
            return false;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0025  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0047  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void s(long r6) {
        /*
            r5 = this;
            com.oplus.gallery.standard_lib.codec.player.AVPlayer$e r0 = r5.e
            android.net.Uri r1 = r0.b
            java.lang.String r2 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r2)
            android.net.Uri r2 = android.net.Uri.EMPTY
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L_0x0020
            com.oplus.gallery.standard_lib.codec.player.AVPlayer$c r1 = r0.f
            if (r1 == 0) goto L_0x001b
            androidx.media3.session.SessionToken r1 = r1.f15534a
            goto L_0x001c
        L_0x001b:
            r1 = r3
        L_0x001c:
            if (r1 != 0) goto L_0x0020
            r1 = r2
            goto L_0x0021
        L_0x0020:
            r1 = 0
        L_0x0021:
            java.lang.String r4 = "AVPlayer"
            if (r1 == 0) goto L_0x0047
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "<prepare> can't prepare "
            r6.<init>(r7)
            java.lang.String r5 = r5.o()
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            com.oplus.aiunit.vision.kg8.o(r4, r5, r3)
            boolean r5 = com.oplus.aiunit.vision.bi8.f2380a
            if (r5 != 0) goto L_0x003f
            return
        L_0x003f:
            java.lang.IllegalAccessException r5 = new java.lang.IllegalAccessException
            java.lang.String r6 = "<prepare> source uri is null"
            r5.<init>(r6)
            throw r5
        L_0x0047:
            com.oplus.gallery.standard_lib.codec.player.AVController$PlaybackState r1 = r5.g
            int[] r3 = com.oplus.gallery.standard_lib.codec.player.AVPlayer.g.f15539a
            int r1 = r1.ordinal()
            r1 = r3[r1]
            if (r1 == r2) goto L_0x0076
            r2 = 2
            if (r1 == r2) goto L_0x0072
            r0 = 3
            if (r1 == r0) goto L_0x007c
            r0 = 4
            if (r1 == r0) goto L_0x007c
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "<prepare> no need to prepare again, it can be playback, return true directly,"
            r6.<init>(r7)
            java.lang.String r5 = r5.o()
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            com.oplus.aiunit.vision.kg8.F(r4, r5)
            return
        L_0x0072:
            r5.x(r0)
            goto L_0x007c
        L_0x0076:
            r5.u()
            r5.x(r0)
        L_0x007c:
            com.oplus.gallery.standard_lib.codec.player.b r0 = new com.oplus.gallery.standard_lib.codec.player.b
            r0.<init>(r5)
            com.oplus.gallery.standard_lib.codec.player.c r1 = new com.oplus.gallery.standard_lib.codec.player.c
            r1.<init>(r5, r6)
            java.lang.String r6 = "prepare"
            r5.v(r6, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.standard_lib.codec.player.AVPlayer.s(long):void");
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController
    public final void setLooping(boolean z2) {
        v("setLooping", new r(this, z2), null);
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController
    public final void setVideoEffects(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "effectKeys");
        v("start", new w(this, list), null);
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController
    public final void stop() {
        switch (g.f15539a[this.g.ordinal()]) {
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                v(Action.LIFE_CIRCLE_VALUE_STOP, new x(this), null);
                return;
            default:
                u();
                return;
        }
    }

    public final void t() {
        v("release", new m(this), null);
        synchronized (this.h) {
            this.h.clear();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void u() {
        p().a(AVController.LoadingState.INIT);
        v("reset", new n(this), null);
    }

    @VisibleForTesting
    public final void v(String str, Function0 function0, Function1 function1) {
        Intrinsics.checkNotNullParameter(str, "functionTag");
        Intrinsics.checkNotNullParameter(function0, "runAction");
        if (this.g == AVController.PlaybackState.END) {
            StringBuilder a2 = yxh.a("<", str, "> This player has been released ");
            a2.append(o());
            kg8.o("AVPlayer", a2.toString(), null);
        } else if (Intrinsics.areEqual(Looper.myLooper(), this.i.getLooper())) {
            qi8.c(new kj(str), new lj(function0, str, this, function1));
        } else {
            this.j.post(new fm2(1, str, function1, function0, this));
        }
    }

    @VisibleForTesting
    public final void w(AVController.c cVar, Function1<? super AVController.c, Unit> function1) {
        Unit unit;
        boolean containsKey;
        boolean containsKey2;
        Intrinsics.checkNotNullParameter(function1, "function");
        if (cVar != null) {
            Handler handler = this.h.get(cVar);
            if (handler != null) {
                handler.post(new d(this, function1, cVar));
            } else {
                synchronized (this.h) {
                    containsKey2 = this.h.containsKey(cVar);
                    Unit unit2 = Unit.INSTANCE;
                }
                if (containsKey2) {
                    function1.invoke(cVar);
                }
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            ArrayMap arrayMap = new ArrayMap();
            synchronized (this.h) {
                arrayMap.putAll((ArrayMap) this.h);
                Unit unit3 = Unit.INSTANCE;
            }
            for (Map.Entry entry : arrayMap.entrySet()) {
                Handler handler2 = (Handler) entry.getValue();
                AVController.c cVar2 = (AVController.c) entry.getKey();
                if (cVar2 != null) {
                    if (handler2 != null) {
                        handler2.post(new d(this, function1, cVar2));
                    } else {
                        synchronized (this.h) {
                            containsKey = this.h.containsKey(cVar2);
                            Unit unit4 = Unit.INSTANCE;
                        }
                        if (containsKey) {
                            function1.invoke(cVar2);
                        }
                    }
                }
            }
        }
    }

    public final void x(e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "videoSource");
        if (!Intrinsics.areEqual(this.e, eVar) || p().j != AVController.LoadingState.LOADING) {
            this.e = eVar;
            p().a(AVController.LoadingState.LOADING);
            v("setDataSource", new q(this, eVar), new p(this));
            return;
        }
        kg8.K("AVPlayer", "<setDataSource> setDataSource already running.", null);
    }

    public final void y(boolean z2) {
        qi8.c(y.INSTANCE, new z(this));
        if (z2) {
            v("unbindVideoSink", new a0(this), null);
        } else {
            qi8.c(b0.INSTANCE, new c0(this));
        }
    }

    @VisibleForTesting
    public final void z(AVController.PlaybackState playbackState) {
        boolean z2;
        Intrinsics.checkNotNullParameter(playbackState, "state");
        kg8.x("AVPlayer", 3, new d0(this, playbackState));
        synchronized (this.g) {
            this.g = playbackState;
            Unit unit = Unit.INSTANCE;
        }
        if (playbackState == AVController.PlaybackState.INITIALIZED || playbackState == AVController.PlaybackState.PREPARING || playbackState == AVController.PlaybackState.PREPARED) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.k && !z2) {
            this.k = false;
            this.l = null;
        }
        w(null, new e0(this, playbackState));
    }

    /* compiled from: AVPlayer.kt */
    /* loaded from: classes10.dex */
    public static final class e {

        /* renamed from: a  reason: collision with root package name */
        public final Context f15536a;
        public final Uri b;
        public final String c;
        public final tyk.a d;
        public final LongRange e;
        public final c f;
        public final f g;
        public int h;

        public e(Context context, Uri uri, String str, tyk.a aVar, LongRange longRange, c cVar, f fVar) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(str, "path");
            Intrinsics.checkNotNullParameter(fVar, "videoSourceDescriptor");
            this.f15536a = context;
            this.b = uri;
            this.c = str;
            this.d = aVar;
            this.e = longRange;
            this.f = cVar;
            this.g = fVar;
            this.h = 3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            if (Intrinsics.areEqual(this.f15536a, eVar.f15536a) && Intrinsics.areEqual(this.b, eVar.b) && Intrinsics.areEqual(this.c, eVar.c) && Intrinsics.areEqual(this.d, eVar.d) && Intrinsics.areEqual(this.e, eVar.e) && Intrinsics.areEqual(this.f, eVar.f) && Intrinsics.areEqual(this.g, eVar.g)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2;
            int b = nl.b(this.c, (this.b.hashCode() + (this.f15536a.hashCode() * 31)) * 31, 31);
            int i3 = 0;
            tyk.a aVar = this.d;
            if (aVar == null) {
                i = 0;
            } else {
                i = aVar.hashCode();
            }
            int i4 = (b + i) * 31;
            LongRange longRange = this.e;
            if (longRange == null) {
                i2 = 0;
            } else {
                i2 = longRange.hashCode();
            }
            int i5 = (i4 + i2) * 31;
            c cVar = this.f;
            if (cVar != null) {
                i3 = cVar.hashCode();
            }
            return this.g.hashCode() + ((i5 + i3) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("VideoSource[uri=");
            sb.append(this.b);
            sb.append(", path=");
            xr4.c(que.b, this.c, sb, ", slowMotionInfo=");
            sb.append(this.d);
            sb.append(", colorTransfer=");
            sb.append(this.h);
            sb.append(",media3Source=");
            sb.append(this.f);
            sb.append(']');
            return sb.toString();
        }

        public /* synthetic */ e(Context context, Uri uri, String str, tyk.a aVar, f.a aVar2, int i) {
            this(context, uri, str, (i & 8) != 0 ? null : aVar, null, null, (i & 64) != 0 ? f.b.f15538a : aVar2);
        }
    }
}
