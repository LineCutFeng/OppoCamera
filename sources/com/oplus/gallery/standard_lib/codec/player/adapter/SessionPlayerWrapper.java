package com.oplus.gallery.standard_lib.codec.player.adapter;

import android.content.Context;
import android.view.Surface;
import android.view.SurfaceView;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.Player;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.session.MediaController;
import androidx.media3.session.SessionToken;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import com.oplus.aiunit.vision.jq;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.tue;
import com.oplus.aiunit.vision.u8b;
import com.oplus.aiunit.vision.wr3;
import com.oplus.aiunit.vision.ym4;
import com.oplus.aiunit.vision.yzj;
import com.oplus.aiunit.vision.zzj;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import com.oplus.gallery.standard_lib.codec.player.AVPlayer;
import com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter;
import com.oplus.gallery.standard_lib.codec.player.adapter.SessionPlayerWrapper;
import com.oplus.gallery.standard_lib.codec.player.adapter.SessionPlayerWrapper$listener$2;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.oplus.tblplayer.IMediaPlayer;
import com.oplus.tblplayer.utils.LogUtil;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.LongRange;

/* compiled from: SessionPlayerWrapper.kt */
@SourceDebugExtension({"SMAP\nSessionPlayerWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionPlayerWrapper.kt\ncom/oplus/gallery/standard_lib/codec/player/adapter/SessionPlayerWrapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,630:1\n1#2:631\n*E\n"})
/* loaded from: classes10.dex */
public final class SessionPlayerWrapper implements PlayerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final Context f15544a;
    public boolean d;
    public PlayerAdapter.b e;
    public AVPlayer.c f;
    public Surface g;
    public ListenableFuture<MediaController> h;
    public boolean i;
    public g j;
    public boolean l;
    public MediaController m;
    public final b b = new b(0);
    public final a c = new a(0);
    public c k = c.IDLE;
    public final Lazy n = LazyKt.lazy(new Function0<SessionPlayerWrapper$listener$2.AnonymousClass1>(this) { // from class: com.oplus.gallery.standard_lib.codec.player.adapter.SessionPlayerWrapper$listener$2
        final /* synthetic */ SessionPlayerWrapper this$0;

        {
            this.this$0 = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final AnonymousClass1 invoke() {
            final SessionPlayerWrapper sessionPlayerWrapper = this.this$0;
            return new Player.Listener() { // from class: com.oplus.gallery.standard_lib.codec.player.adapter.SessionPlayerWrapper$listener$2.1

                /* compiled from: SessionPlayerWrapper.kt */
                /* renamed from: com.oplus.gallery.standard_lib.codec.player.adapter.SessionPlayerWrapper$listener$2$1$a */
                /* loaded from: classes10.dex */
                public static final class a extends Lambda implements Function0<String> {
                    final /* synthetic */ int $playbackState;
                    final /* synthetic */ SessionPlayerWrapper this$0;

                    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                    public a(int i, SessionPlayerWrapper sessionPlayerWrapper) {
                        super(0);
                        this.$playbackState = i;
                        this.this$0 = sessionPlayerWrapper;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "[onPlaybackStateChanged] state=" + LogUtil.getExoPlayerStateString(this.$playbackState) + " playerState=" + this.this$0.k;
                    }
                }

                /* compiled from: SessionPlayerWrapper.kt */
                /* renamed from: com.oplus.gallery.standard_lib.codec.player.adapter.SessionPlayerWrapper$listener$2$1$b */
                /* loaded from: classes10.dex */
                public static final class b extends Lambda implements Function0<String> {
                    public static final b INSTANCE = new b();

                    public b() {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "[onPlaybackStateChanged] renderFirstFrame";
                    }
                }

                /* compiled from: SessionPlayerWrapper.kt */
                /* renamed from: com.oplus.gallery.standard_lib.codec.player.adapter.SessionPlayerWrapper$listener$2$1$c */
                /* loaded from: classes10.dex */
                public static final class c extends Lambda implements Function0<String> {
                    public static final c INSTANCE = new c();

                    public c() {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "[onRenderedFirstFrame]";
                    }
                }

                @Override // androidx.media3.common.Player.Listener
                @UnstableApi
                public final void onMetadata(Metadata metadata) {
                    Format wrappedMetadataFormat;
                    ColorInfo colorInfo;
                    Intrinsics.checkNotNullParameter(metadata, TtmlNode.TAG_METADATA);
                    if (metadata.length() > 0 && (wrappedMetadataFormat = metadata.get(0).getWrappedMetadataFormat()) != null && (colorInfo = wrappedMetadataFormat.colorInfo) != null) {
                        int i2 = colorInfo.colorTransfer;
                        if (i2 == 6 || i2 == 7) {
                            SessionPlayerWrapper sessionPlayerWrapper2 = sessionPlayerWrapper;
                            SessionPlayerWrapper.o(sessionPlayerWrapper2, SessionPlayerWrapper.p(IMediaPlayer.MEDIA_INFO_VIDEO_HDR_INFO, sessionPlayerWrapper2), colorInfo.colorTransfer);
                        }
                    }
                }

                @Override // androidx.media3.common.Player.Listener
                public final void onPlaybackStateChanged(int i2) {
                    boolean z;
                    long j2;
                    boolean z2;
                    super.onPlaybackStateChanged(i2);
                    SessionPlayerWrapper sessionPlayerWrapper2 = sessionPlayerWrapper;
                    kg8.i("SessionPlayerWrapper", new a(i2, sessionPlayerWrapper2), 2);
                    MediaController mediaController = sessionPlayerWrapper2.m;
                    if (mediaController != null) {
                        SessionPlayerWrapper.c cVar = sessionPlayerWrapper2.k;
                        if (cVar == SessionPlayerWrapper.c.IDLE && cVar == SessionPlayerWrapper.c.END && cVar == SessionPlayerWrapper.c.ERROR) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (!z2) {
                            mediaController = null;
                        }
                        if (mediaController != null) {
                            kg8.i("SessionPlayerWrapper", new f(sessionPlayerWrapper2, i2, mediaController), 2);
                            boolean z3 = sessionPlayerWrapper2.i;
                            if (!z3 || !(i2 == 3 || i2 == 4)) {
                                SessionPlayerWrapper.c cVar2 = sessionPlayerWrapper2.k;
                                if (cVar2 != SessionPlayerWrapper.c.COMPLETED && cVar2 != SessionPlayerWrapper.c.END && !z3 && i2 == 2) {
                                    sessionPlayerWrapper2.i = true;
                                    SessionPlayerWrapper.o(sessionPlayerWrapper2, SessionPlayerWrapper.p(701, sessionPlayerWrapper2), mediaController.getBufferedPercentage());
                                    PlayerAdapter.b bVar = sessionPlayerWrapper2.e;
                                    if (bVar != null) {
                                        mediaController.getBufferedPercentage();
                                        bVar.m(sessionPlayerWrapper2);
                                    }
                                }
                            } else {
                                sessionPlayerWrapper2.i = false;
                                SessionPlayerWrapper.o(sessionPlayerWrapper2, SessionPlayerWrapper.p(702, sessionPlayerWrapper2), mediaController.getBufferedPercentage());
                                PlayerAdapter.b bVar2 = sessionPlayerWrapper2.e;
                                if (bVar2 != null) {
                                    mediaController.getBufferedPercentage();
                                    bVar2.m(sessionPlayerWrapper2);
                                }
                            }
                        }
                    }
                    if (i2 == 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        g gVar = sessionPlayerWrapper2.j;
                        if (gVar != null) {
                            gVar.removeCallbacksAndMessages(null);
                        }
                        sessionPlayerWrapper2.k = SessionPlayerWrapper.c.COMPLETED;
                        MediaController mediaController2 = sessionPlayerWrapper2.m;
                        if (mediaController2 != null) {
                            mediaController2.setPlayWhenReady(false);
                        }
                        PlayerAdapter.b bVar3 = sessionPlayerWrapper2.e;
                        if (bVar3 != null) {
                            bVar3.f(sessionPlayerWrapper2);
                        }
                    } else if (sessionPlayerWrapper2.q(i2)) {
                        kg8.i("SessionPlayerWrapper", b.INSTANCE, 2);
                        sessionPlayerWrapper2.k = SessionPlayerWrapper.c.PREPARED;
                        sessionPlayerWrapper2.l = true;
                        long duration = sessionPlayerWrapper2.getDuration();
                        SessionPlayerWrapper.b bVar4 = sessionPlayerWrapper2.b;
                        bVar4.b = duration;
                        bVar4.c = sessionPlayerWrapper2.getVideoWidth();
                        bVar4.d = sessionPlayerWrapper2.getVideoHeight();
                        MediaController mediaController3 = sessionPlayerWrapper2.m;
                        if (mediaController3 != null) {
                            j2 = mediaController3.getCurrentPosition();
                        } else {
                            j2 = 0;
                        }
                        bVar4.f15546a = j2;
                        kg8.i("SessionPlayerWrapper", new e(sessionPlayerWrapper2), 2);
                        PlayerAdapter.b bVar5 = sessionPlayerWrapper2.e;
                        if (bVar5 != null) {
                            bVar5.j(sessionPlayerWrapper2);
                        }
                    }
                }

                @Override // androidx.media3.common.Player.Listener
                public final void onPlayerError(PlaybackException playbackException) {
                    Intrinsics.checkNotNullParameter(playbackException, "error");
                    kg8.o("SessionPlayerWrapper", "[onPlayerError] error=" + playbackException.errorCode + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + playbackException.getErrorCodeName(), null);
                    int i2 = playbackException.errorCode;
                    if (i2 != 1000) {
                        SessionPlayerWrapper sessionPlayerWrapper2 = sessionPlayerWrapper;
                        PlayerAdapter.b bVar = sessionPlayerWrapper2.e;
                        if (bVar != null) {
                            String errorCodeName = playbackException.getErrorCodeName();
                            Intrinsics.checkNotNullExpressionValue(errorCodeName, "getErrorCodeName(...)");
                            bVar.k(sessionPlayerWrapper2, i2, i2, errorCodeName);
                        }
                        sessionPlayerWrapper2.k = SessionPlayerWrapper.c.ERROR;
                    }
                }

                @Override // androidx.media3.common.Player.Listener
                public final void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i2) {
                    Intrinsics.checkNotNullParameter(positionInfo, "oldPosition");
                    Intrinsics.checkNotNullParameter(positionInfo2, "newPosition");
                    super.onPositionDiscontinuity(positionInfo, positionInfo2, i2);
                    SessionPlayerWrapper sessionPlayerWrapper2 = sessionPlayerWrapper;
                    PlayerAdapter.b bVar = sessionPlayerWrapper2.e;
                    if (bVar != null) {
                        bVar.n(sessionPlayerWrapper2);
                    }
                }

                @Override // androidx.media3.common.Player.Listener
                public final void onRenderedFirstFrame() {
                    super.onRenderedFirstFrame();
                    kg8.i("SessionPlayerWrapper", c.INSTANCE, 2);
                }
            };
        }
    });

    /* compiled from: SessionPlayerWrapper.kt */
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public boolean f15545a;
        public float b;
        public final float c;

        public a() {
            this(0);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f15545a == aVar.f15545a && Float.compare(this.b, aVar.b) == 0 && Float.compare(this.c, aVar.c) == 0) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Float.hashCode(this.c) + ym4.a(this.b, Boolean.hashCode(this.f15545a) * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Config(isLooping=");
            sb.append(this.f15545a);
            sb.append(", volume=");
            sb.append(this.b);
            sb.append(", speedRate=");
            return tue.b(sb, this.c, ')');
        }

        public a(int i) {
            this.f15545a = false;
            this.b = -1.0f;
            this.c = -1.0f;
        }
    }

    /* compiled from: SessionPlayerWrapper.kt */
    /* loaded from: classes10.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public long f15546a;
        public long b;
        public int c;
        public int d;

        public b() {
            this(0);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f15546a == bVar.f15546a && this.b == bVar.b && this.c == bVar.c && this.d == bVar.d) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.d) + l65.a(this.c, u8b.a(this.b, Long.hashCode(this.f15546a) * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("PlayerInfo(currPosition=");
            sb.append(this.f15546a);
            sb.append(", duration=");
            sb.append(this.b);
            sb.append(", width=");
            sb.append(this.c);
            sb.append(", height=");
            return kj1.a(sb, this.d, ')');
        }

        public b(int i) {
            this.f15546a = 0;
            this.b = 0;
            this.c = -1;
            this.d = -1;
        }
    }

    /* compiled from: SessionPlayerWrapper.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes10.dex */
    public static final class c extends Enum<c> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;
        public static final c IDLE = new c("IDLE", 0);
        public static final c INITIALIZED = new c("INITIALIZED", 1);
        public static final c PREPARING = new c("PREPARING", 2);
        public static final c PREPARED = new c("PREPARED", 3);
        public static final c STARTING = new c("STARTING", 4);
        public static final c PAUSED = new c("PAUSED", 5);
        public static final c STOPPED = new c("STOPPED", 6);
        public static final c COMPLETED = new c("COMPLETED", 7);
        public static final c END = new c("END", 8);
        public static final c ERROR = new c("ERROR", 9);

        private static final /* synthetic */ c[] $values() {
            return new c[]{IDLE, INITIALIZED, PREPARING, PREPARED, STARTING, PAUSED, STOPPED, COMPLETED, END, ERROR};
        }

        static {
            c[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private c(String str, int i) {
        }

        public static EnumEntries<c> getEntries() {
            return $ENTRIES;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }
    }

    /* compiled from: SessionPlayerWrapper.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Surface $surface;
        final /* synthetic */ SessionPlayerWrapper this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(SessionPlayerWrapper sessionPlayerWrapper, Surface surface) {
            super(0);
            this.this$0 = sessionPlayerWrapper;
            this.$surface = surface;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[bindVideoSink] isPlayerCreated=");
            sb.append(this.this$0.m != null);
            sb.append(" isValid=");
            sb.append(this.$surface.isValid());
            sb.append(" isPreparing=");
            sb.append(this.this$0.d);
            return sb.toString();
        }
    }

    /* compiled from: SessionPlayerWrapper.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ SessionPlayerWrapper this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(SessionPlayerWrapper sessionPlayerWrapper) {
            super(0);
            this.this$0 = sessionPlayerWrapper;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getDuration] cache=" + this.this$0.b.b;
        }
    }

    /* compiled from: SessionPlayerWrapper.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ SessionPlayerWrapper this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(SessionPlayerWrapper sessionPlayerWrapper) {
            super(0);
            this.this$0 = sessionPlayerWrapper;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getVideoHeight] height=" + this.this$0.b.d;
        }
    }

    /* compiled from: SessionPlayerWrapper.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ SessionPlayerWrapper this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(SessionPlayerWrapper sessionPlayerWrapper) {
            super(0);
            this.this$0 = sessionPlayerWrapper;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getVideoWidth] height=" + this.this$0.b.c;
        }
    }

    /* compiled from: SessionPlayerWrapper.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ SessionPlayerWrapper this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(SessionPlayerWrapper sessionPlayerWrapper) {
            super(0);
            this.this$0 = sessionPlayerWrapper;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[pause] ");
            MediaController mediaController = this.this$0.m;
            sb.append(mediaController != null ? Integer.valueOf(mediaController.hashCode()) : null);
            return sb.toString();
        }
    }

    /* compiled from: SessionPlayerWrapper.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ SessionPlayerWrapper this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(SessionPlayerWrapper sessionPlayerWrapper) {
            super(0);
            this.this$0 = sessionPlayerWrapper;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[prepare] playbackState=");
            MediaController mediaController = this.this$0.m;
            Integer num = null;
            sb.append(mediaController != null ? Integer.valueOf(mediaController.getPlaybackState()) : null);
            sb.append(' ');
            MediaController mediaController2 = this.this$0.m;
            if (mediaController2 != null) {
                num = Integer.valueOf(mediaController2.hashCode());
            }
            return wr3.b(sb, num, ' ');
        }
    }

    /* compiled from: SessionPlayerWrapper.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ SessionPlayerWrapper this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(SessionPlayerWrapper sessionPlayerWrapper) {
            super(0);
            this.this$0 = sessionPlayerWrapper;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[release] player=");
            MediaController mediaController = this.this$0.m;
            sb.append(mediaController != null ? Integer.valueOf(mediaController.hashCode()) : null);
            return sb.toString();
        }
    }

    /* compiled from: SessionPlayerWrapper.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ SessionPlayerWrapper this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(SessionPlayerWrapper sessionPlayerWrapper) {
            super(0);
            this.this$0 = sessionPlayerWrapper;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[reset] player=");
            MediaController mediaController = this.this$0.m;
            sb.append(mediaController != null ? Integer.valueOf(mediaController.hashCode()) : null);
            return sb.toString();
        }
    }

    /* compiled from: SessionPlayerWrapper.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function0<String> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[seekTo] mediaPlayer ignores the disable preview behavior at the end";
        }
    }

    /* compiled from: SessionPlayerWrapper.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function0<String> {
        public static final m INSTANCE = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setDataSource] avPlayer is released,not should create real player";
        }
    }

    /* compiled from: SessionPlayerWrapper.kt */
    /* loaded from: classes10.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ AVPlayer.e $videoSource;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(AVPlayer.e eVar) {
            super(0);
            this.$videoSource = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setDataSource] token is null " + this.$videoSource;
        }
    }

    /* compiled from: SessionPlayerWrapper.kt */
    /* loaded from: classes10.dex */
    public static final class o extends Lambda implements Function0<String> {
        final /* synthetic */ AVPlayer.e $videoSource;
        final /* synthetic */ SessionPlayerWrapper this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(SessionPlayerWrapper sessionPlayerWrapper, AVPlayer.e eVar) {
            super(0);
            this.this$0 = sessionPlayerWrapper;
            this.$videoSource = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setDataSource] createPlayer player=" + this.this$0.m + " surface=" + this.this$0.g + ' ' + this.$videoSource;
        }
    }

    /* compiled from: SessionPlayerWrapper.kt */
    /* loaded from: classes10.dex */
    public static final class p extends Lambda implements Function0<String> {
        final /* synthetic */ SessionPlayerWrapper this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(SessionPlayerWrapper sessionPlayerWrapper) {
            super(0);
            this.this$0 = sessionPlayerWrapper;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[setLooping] ");
            MediaController mediaController = this.this$0.m;
            sb.append(mediaController != null ? Integer.valueOf(mediaController.hashCode()) : null);
            return sb.toString();
        }
    }

    /* compiled from: SessionPlayerWrapper.kt */
    /* loaded from: classes10.dex */
    public static final class q extends Lambda implements Function0<String> {
        final /* synthetic */ SessionPlayerWrapper this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(SessionPlayerWrapper sessionPlayerWrapper) {
            super(0);
            this.this$0 = sessionPlayerWrapper;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[start] ");
            MediaController mediaController = this.this$0.m;
            sb.append(mediaController != null ? Integer.valueOf(mediaController.hashCode()) : null);
            return sb.toString();
        }
    }

    /* compiled from: SessionPlayerWrapper.kt */
    /* loaded from: classes10.dex */
    public static final class r extends Lambda implements Function0<String> {
        final /* synthetic */ SessionPlayerWrapper this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(SessionPlayerWrapper sessionPlayerWrapper) {
            super(0);
            this.this$0 = sessionPlayerWrapper;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[stop] player=");
            MediaController mediaController = this.this$0.m;
            sb.append(mediaController != null ? Integer.valueOf(mediaController.hashCode()) : null);
            return sb.toString();
        }
    }

    /* compiled from: SessionPlayerWrapper.kt */
    /* loaded from: classes10.dex */
    public static final class s extends Lambda implements Function0<String> {
        public static final s INSTANCE = new s();

        public s() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[unbindVideoSink]";
        }
    }

    /* compiled from: SessionPlayerWrapper.kt */
    /* loaded from: classes10.dex */
    public static final class t extends Lambda implements Function0<String> {
        public static final t INSTANCE = new t();

        public t() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[unbindVideoSink] sink：SurfaceView";
        }
    }

    public SessionPlayerWrapper(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f15544a = context;
    }

    public static final void o(SessionPlayerWrapper sessionPlayerWrapper, int i2, int i3) {
        kg8.i("SessionPlayerWrapper", new yzj(i2, i3), 2);
        PlayerAdapter.b bVar = sessionPlayerWrapper.e;
        if (bVar != null) {
            bVar.e(sessionPlayerWrapper, i2, i3, "null");
        }
    }

    public static final int p(int i2, SessionPlayerWrapper sessionPlayerWrapper) {
        sessionPlayerWrapper.getClass();
        if (i2 == 701) {
            return -1048567;
        }
        if (i2 == 702) {
            return -1048566;
        }
        if (i2 != 20001) {
            return i2;
        }
        return -16777211;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void a(long j2, AVController.SeekType seekType) {
        Object obj;
        long j3;
        if (seekType == AVController.SeekType.DISABLE_PREVIEW) {
            kg8.i("SessionPlayerWrapper", l.INSTANCE, 2);
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            MediaController mediaController = this.m;
            if (mediaController != null) {
                mediaController.seekTo(j2);
            }
            b bVar = this.b;
            MediaController mediaController2 = this.m;
            if (mediaController2 != null) {
                j3 = mediaController2.getCurrentPosition();
            } else {
                j3 = 0;
            }
            bVar.f15546a = j3;
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            jq.a("[seekTo] with SEEK_CLOSEST_SYNC error ", r2, "SessionPlayerWrapper", null);
        }
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final float b() {
        return 1.0f;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void c() {
        kg8.i("SessionPlayerWrapper", s.INSTANCE, 2);
        this.g = null;
        MediaController mediaController = this.m;
        if (mediaController != null) {
            mediaController.setVideoSurface(null);
        }
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void d(SurfaceView surfaceView) {
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        kg8.i("SessionPlayerWrapper", t.INSTANCE, 2);
        c();
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void e(AVPlayer aVPlayer) {
        Intrinsics.checkNotNullParameter(aVPlayer, "listener");
        this.e = aVPlayer;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final float g() {
        return 0.0f;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final long getCurrentPosition() {
        long j2 = this.b.f15546a;
        if (j2 > 0) {
            return j2;
        }
        MediaController mediaController = this.m;
        if (mediaController != null) {
            return mediaController.getCurrentPosition();
        }
        return 0;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0051  */
    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long getDuration() {
        /*
            r7 = this;
            com.oplus.gallery.standard_lib.codec.player.adapter.SessionPlayerWrapper$b r0 = r7.b
            long r1 = r0.b
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            java.lang.String r2 = "SessionPlayerWrapper"
            if (r1 <= 0) goto L_0x0018
            com.oplus.gallery.standard_lib.codec.player.adapter.SessionPlayerWrapper$e r1 = new com.oplus.gallery.standard_lib.codec.player.adapter.SessionPlayerWrapper$e
            r1.<init>(r7)
            r7 = 2
            com.oplus.aiunit.vision.kg8.i(r2, r1, r7)
            long r0 = r0.b
            return r0
        L_0x0018:
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch: all -> 0x002d
            androidx.media3.session.MediaController r0 = r7.m     // Catch: all -> 0x002d
            if (r0 == 0) goto L_0x0023
            long r0 = r0.getDuration()     // Catch: all -> 0x002d
            goto L_0x0024
        L_0x0023:
            r0 = r3
        L_0x0024:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: all -> 0x002b
            java.lang.Object r5 = kotlin.Result.m99constructorimpl(r5)     // Catch: all -> 0x002b
            goto L_0x003a
        L_0x002b:
            r5 = move-exception
            goto L_0x0030
        L_0x002d:
            r0 = move-exception
            r5 = r0
            r0 = r3
        L_0x0030:
            kotlin.Result$Companion r6 = kotlin.Result.Companion
            java.lang.Object r5 = kotlin.ResultKt.createFailure(r5)
            java.lang.Object r5 = kotlin.Result.m99constructorimpl(r5)
        L_0x003a:
            java.lang.Throwable r5 = kotlin.Result.m102exceptionOrNullimpl(r5)
            if (r5 == 0) goto L_0x0046
            r5 = 0
            java.lang.String r6 = "[getDuration] fail"
            com.oplus.aiunit.vision.kg8.e(r2, r6, r5)
        L_0x0046:
            int r2 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r2 > 0) goto L_0x0051
            com.oplus.gallery.standard_lib.codec.player.AVPlayer$c r7 = r7.f
            if (r7 == 0) goto L_0x0052
            long r3 = r7.d
            goto L_0x0052
        L_0x0051:
            r3 = r0
        L_0x0052:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.standard_lib.codec.player.adapter.SessionPlayerWrapper.getDuration():long");
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0050  */
    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int getVideoHeight() {
        /*
            r5 = this;
            com.oplus.gallery.standard_lib.codec.player.adapter.SessionPlayerWrapper$b r0 = r5.b
            int r1 = r0.d
            java.lang.String r2 = "SessionPlayerWrapper"
            if (r1 <= 0) goto L_0x0014
            com.oplus.gallery.standard_lib.codec.player.adapter.SessionPlayerWrapper$f r1 = new com.oplus.gallery.standard_lib.codec.player.adapter.SessionPlayerWrapper$f
            r1.<init>(r5)
            r5 = 2
            com.oplus.aiunit.vision.kg8.i(r2, r1, r5)
            int r5 = r0.d
            return r5
        L_0x0014:
            r0 = 0
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: all -> 0x002e
            androidx.media3.session.MediaController r1 = r5.m     // Catch: all -> 0x002e
            if (r1 == 0) goto L_0x0024
            androidx.media3.common.VideoSize r1 = r1.getVideoSize()     // Catch: all -> 0x002e
            if (r1 == 0) goto L_0x0024
            int r1 = r1.height     // Catch: all -> 0x002e
            goto L_0x0025
        L_0x0024:
            r1 = r0
        L_0x0025:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: all -> 0x002c
            java.lang.Object r3 = kotlin.Result.m99constructorimpl(r3)     // Catch: all -> 0x002c
            goto L_0x003b
        L_0x002c:
            r3 = move-exception
            goto L_0x0031
        L_0x002e:
            r1 = move-exception
            r3 = r1
            r1 = r0
        L_0x0031:
            kotlin.Result$Companion r4 = kotlin.Result.Companion
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r3)
            java.lang.Object r3 = kotlin.Result.m99constructorimpl(r3)
        L_0x003b:
            java.lang.Throwable r3 = kotlin.Result.m102exceptionOrNullimpl(r3)
            if (r3 == 0) goto L_0x0047
            r3 = 0
            java.lang.String r4 = "getVideoHeight fail"
            com.oplus.aiunit.vision.kg8.e(r2, r4, r3)
        L_0x0047:
            if (r1 > 0) goto L_0x0050
            com.oplus.gallery.standard_lib.codec.player.AVPlayer$c r5 = r5.f
            if (r5 == 0) goto L_0x0051
            int r0 = r5.c
            goto L_0x0051
        L_0x0050:
            r0 = r1
        L_0x0051:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.standard_lib.codec.player.adapter.SessionPlayerWrapper.getVideoHeight():int");
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0050  */
    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int getVideoWidth() {
        /*
            r5 = this;
            com.oplus.gallery.standard_lib.codec.player.adapter.SessionPlayerWrapper$b r0 = r5.b
            int r1 = r0.c
            java.lang.String r2 = "SessionPlayerWrapper"
            if (r1 <= 0) goto L_0x0014
            com.oplus.gallery.standard_lib.codec.player.adapter.SessionPlayerWrapper$g r1 = new com.oplus.gallery.standard_lib.codec.player.adapter.SessionPlayerWrapper$g
            r1.<init>(r5)
            r5 = 2
            com.oplus.aiunit.vision.kg8.i(r2, r1, r5)
            int r5 = r0.c
            return r5
        L_0x0014:
            r0 = 0
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: all -> 0x002e
            androidx.media3.session.MediaController r1 = r5.m     // Catch: all -> 0x002e
            if (r1 == 0) goto L_0x0024
            androidx.media3.common.VideoSize r1 = r1.getVideoSize()     // Catch: all -> 0x002e
            if (r1 == 0) goto L_0x0024
            int r1 = r1.width     // Catch: all -> 0x002e
            goto L_0x0025
        L_0x0024:
            r1 = r0
        L_0x0025:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: all -> 0x002c
            java.lang.Object r3 = kotlin.Result.m99constructorimpl(r3)     // Catch: all -> 0x002c
            goto L_0x003b
        L_0x002c:
            r3 = move-exception
            goto L_0x0031
        L_0x002e:
            r1 = move-exception
            r3 = r1
            r1 = r0
        L_0x0031:
            kotlin.Result$Companion r4 = kotlin.Result.Companion
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r3)
            java.lang.Object r3 = kotlin.Result.m99constructorimpl(r3)
        L_0x003b:
            java.lang.Throwable r3 = kotlin.Result.m102exceptionOrNullimpl(r3)
            if (r3 == 0) goto L_0x0047
            r3 = 0
            java.lang.String r4 = "[getVideoWidth] fail"
            com.oplus.aiunit.vision.kg8.e(r2, r4, r3)
        L_0x0047:
            if (r1 > 0) goto L_0x0050
            com.oplus.gallery.standard_lib.codec.player.AVPlayer$c r5 = r5.f
            if (r5 == 0) goto L_0x0051
            int r0 = r5.b
            goto L_0x0051
        L_0x0050:
            r0 = r1
        L_0x0051:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.standard_lib.codec.player.adapter.SessionPlayerWrapper.getVideoWidth():int");
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void h(Surface surface) {
        g gVar;
        Intrinsics.checkNotNullParameter(surface, "surface");
        kg8.i("SessionPlayerWrapper", new d(this, surface), 2);
        MediaController mediaController = this.m;
        if (mediaController != null) {
            mediaController.setVideoSurface(surface);
            if (this.d) {
                k(-1);
            } else if (q(mediaController.getPlaybackState()) && (gVar = this.j) != null) {
                gVar.sendEmptyMessage(12);
            }
        }
        this.g = surface;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void i(AVPlayer.e eVar) {
        SessionToken sessionToken;
        Intrinsics.checkNotNullParameter(eVar, "videoSource");
        if (this.k == c.END) {
            kg8.i("SessionPlayerWrapper", m.INSTANCE, 2);
            return;
        }
        AVPlayer.c cVar = eVar.f;
        SessionToken sessionToken2 = null;
        if (cVar != null) {
            sessionToken = cVar.f15534a;
        } else {
            sessionToken = null;
        }
        if (sessionToken == null) {
            kg8.i("SessionPlayerWrapper", new n(eVar), 2);
            return;
        }
        this.f = cVar;
        this.k = c.INITIALIZED;
        kg8.i("SessionPlayerWrapper", new o(this, eVar), 2);
        if (this.m != null) {
            AVPlayer.c cVar2 = this.f;
            if (cVar2 != null) {
                sessionToken2 = cVar2.f15534a;
            }
            if (Intrinsics.areEqual(sessionToken, sessionToken2)) {
                return;
            }
        }
        ListenableFuture<MediaController> buildAsync = new MediaController.Builder(this.f15544a, sessionToken).buildAsync();
        this.h = buildAsync;
        Intrinsics.checkNotNullExpressionValue(buildAsync, "apply(...)");
        Futures.addCallback(buildAsync, new d(this, buildAsync), MoreExecutors.directExecutor());
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final boolean isPlaying() {
        MediaController mediaController = this.m;
        if (mediaController != null) {
            return mediaController.isPlaying();
        }
        return false;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final boolean isValid() {
        SessionToken sessionToken;
        AVPlayer.c cVar = this.f;
        if (cVar != null) {
            sessionToken = cVar.f15534a;
        } else {
            sessionToken = null;
        }
        if (sessionToken != null) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void j(SurfaceView surfaceView) {
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        Surface surface = surfaceView.getHolder().getSurface();
        Intrinsics.checkNotNullExpressionValue(surface, "getSurface(...)");
        h(surface);
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void k(long j2) {
        Unit unit;
        Boolean bool;
        kg8.i("SessionPlayerWrapper", new i(this), 2);
        this.k = c.PREPARING;
        MediaController mediaController = this.m;
        if (mediaController != null) {
            mediaController.prepare();
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            this.d = true;
        }
        MediaController mediaController2 = this.m;
        if (mediaController2 != null) {
            if (!q(mediaController2.getPlaybackState())) {
                mediaController2 = null;
            }
            if (mediaController2 != null) {
                StringBuilder sb = new StringBuilder("prepare isValid=");
                Surface surface = this.g;
                if (surface != null) {
                    bool = Boolean.valueOf(surface.isValid());
                } else {
                    bool = null;
                }
                sb.append(bool);
                sb.append(" shouldRenderFirstFrame=");
                sb.append(this.m);
                kg8.e("SessionPlayerWrapper", sb.toString(), null);
                g gVar = this.j;
                if (gVar != null) {
                    gVar.sendEmptyMessage(12);
                }
            }
        }
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void l(LongRange longRange) {
        kg8.i("SessionPlayerWrapper", new q(this), 2);
        this.k = c.STARTING;
        MediaController mediaController = this.m;
        if (mediaController != null) {
            mediaController.setPlayWhenReady(true);
        }
        MediaController mediaController2 = this.m;
        if (mediaController2 != null) {
            mediaController2.play();
        }
        g gVar = this.j;
        if (gVar != null) {
            gVar.sendEmptyMessage(10);
        }
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final PlayerAdapter.PlayerVendor m() {
        return PlayerAdapter.PlayerVendor.MEDIA3;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void n(float f2, float f3) {
        float f4 = (f2 + f3) / 2.0f;
        MediaController mediaController = this.m;
        if (mediaController != null) {
            mediaController.setVolume(f4);
        }
        this.c.b = f4;
        MediaController mediaController2 = this.m;
        if (mediaController2 != null) {
            mediaController2.isPlaying();
        }
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void pause() {
        kg8.i("SessionPlayerWrapper", new h(this), 2);
        this.k = c.PAUSED;
        MediaController mediaController = this.m;
        if (mediaController != null) {
            mediaController.pause();
        }
        g gVar = this.j;
        if (gVar != null) {
            gVar.removeMessages(10);
        }
    }

    public final boolean q(int i2) {
        if (this.l || this.g == null || i2 != 3 || this.k != c.PREPARING) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void release() {
        kg8.i("SessionPlayerWrapper", new j(this), 2);
        this.k = c.END;
        kg8.i("SessionPlayerWrapper", new zzj(this), 2);
        g gVar = this.j;
        if (gVar != null) {
            gVar.removeCallbacksAndMessages(null);
        }
        this.i = false;
        ListenableFuture<MediaController> listenableFuture = this.h;
        if (listenableFuture != null) {
            MediaController.releaseFuture(listenableFuture);
        }
        MediaController mediaController = this.m;
        if (mediaController != null) {
            mediaController.removeListener((Player.Listener) this.n.getValue());
        }
        MediaController mediaController2 = this.m;
        if (mediaController2 != null) {
            mediaController2.release();
        }
        b bVar = this.b;
        bVar.f15546a = 0;
        bVar.b = 0;
        bVar.c = -1;
        bVar.d = -1;
        this.f = null;
        this.e = null;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void reset() {
        kg8.i("SessionPlayerWrapper", new k(this), 2);
        this.k = c.IDLE;
        b bVar = this.b;
        bVar.f15546a = 0;
        bVar.b = 0;
        bVar.c = -1;
        bVar.d = -1;
        MediaController mediaController = this.m;
        if (mediaController != null) {
            mediaController.stop();
        }
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void setLooping(boolean z) {
        kg8.i("SessionPlayerWrapper", new p(this), 2);
        MediaController mediaController = this.m;
        if (mediaController != null) {
            mediaController.setRepeatMode(z ? 1 : 0);
        }
        this.c.f15545a = z;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void setVideoEffects(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "effectKeys");
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void stop() {
        kg8.i("SessionPlayerWrapper", new r(this), 2);
        this.k = c.STOPPED;
        MediaController mediaController = this.m;
        if (mediaController != null) {
            mediaController.stop();
        }
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void f() {
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void enableMiniView(boolean z) {
    }
}
