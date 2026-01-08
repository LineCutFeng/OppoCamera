package com.oplus.gallery.standard_lib.codec.player.adapter;

import android.content.Context;
import android.util.Size;
import android.view.Surface;
import android.view.SurfaceView;
import androidx.annotation.MainThread;
import androidx.annotation.OptIn;
import com.oplus.aiunit.vision.gq;
import com.oplus.aiunit.vision.hb5;
import com.oplus.aiunit.vision.jy6;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ppl;
import com.oplus.aiunit.vision.qpl;
import com.oplus.aiunit.vision.rte;
import com.oplus.aiunit.vision.x63;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import com.oplus.gallery.standard_lib.codec.player.AVPlayer;
import com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter;
import com.oplus.tbl.exoplayer2.Effect;
import com.oplus.tbl.exoplayer2.util.UnstableApi;
import com.oplus.tblplayer.IMediaPlayer;
import com.oplus.tblplayer.TBLPlayerManager;
import com.oplus.tblplayer.config.PlayerConfiguration;
import com.oplus.tblplayer.monitor.Report;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.LongRange;

/* compiled from: TBLPlayerWrapper.kt */
@SourceDebugExtension({"SMAP\nTBLPlayerWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TBLPlayerWrapper.kt\ncom/oplus/gallery/standard_lib/codec/player/adapter/TBLPlayerWrapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,718:1\n1#2:719\n1855#3,2:720\n1855#3,2:722\n*S KotlinDebug\n*F\n+ 1 TBLPlayerWrapper.kt\ncom/oplus/gallery/standard_lib/codec/player/adapter/TBLPlayerWrapper\n*L\n485#1:720,2\n505#1:722,2\n*E\n"})
/* loaded from: classes10.dex */
public final class i implements PlayerAdapter, IMediaPlayer.OnInfoListener, IMediaPlayer.OnErrorListener, IMediaPlayer.OnPreparedListener, IMediaPlayer.OnCompletionListener, IMediaPlayer.OnBufferingUpdateListener, IMediaPlayer.OnSeekCompleteListener, IMediaPlayer.OnPlaybackResultListener, IMediaPlayer.OnVideoSizeChangedListener {
    public static final a n = new a();
    public static boolean o;

    /* renamed from: a  reason: collision with root package name */
    public final AVPlayer.a f15552a;
    public final boolean b;
    public final Context c;
    public final jy6 d;
    public final boolean e;
    public AVPlayer.VideoPlayType f;
    public List<String> g;
    public final AtomicBoolean h;
    public final Lazy i;
    public PlayerAdapter.b j;
    public boolean k;
    public float l;
    public Size m;

    /* compiled from: TBLPlayerWrapper.kt */
    /* loaded from: classes10.dex */
    public static final class a {
    }

    /* compiled from: TBLPlayerWrapper.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $height;
        final /* synthetic */ float $pixelWidthHeightRatio;
        final /* synthetic */ int $width;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, int i2, float f) {
            super(0);
            this.$width = i;
            this.$height = i2;
            this.$pixelWidthHeightRatio = f;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onVideoSizeChanged] width: " + this.$width + ", height: " + this.$height + ", pixelWidthHeightRatio: " + this.$pixelWidthHeightRatio;
        }
    }

    /* compiled from: TBLPlayerWrapper.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ i this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(i iVar) {
            super(0);
            this.this$0 = iVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[prepare] current option : " + this.this$0.f15552a + " , videoPlayEffect : " + this.this$0.d;
        }
    }

    /* compiled from: TBLPlayerWrapper.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setDataSourceForMix] targetColorSpace = SRGB, disableVideoCodecWCG";
        }
    }

    /* compiled from: TBLPlayerWrapper.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ AVPlayer.f $videoDescriptor;
        final /* synthetic */ i this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(i iVar, AVPlayer.f fVar) {
            super(0);
            this.this$0 = iVar;
            this.$videoDescriptor = fVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setDataSourceForMix] playType=" + this.this$0.f + " offset:" + ((AVPlayer.f.a) this.$videoDescriptor).b + ", length:" + ((AVPlayer.f.a) this.$videoDescriptor).c + ", subVideoInfo= " + ((AVPlayer.f.a) this.$videoDescriptor).e + '}';
        }
    }

    /* compiled from: TBLPlayerWrapper.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0 {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Void invoke() {
            throw new IllegalArgumentException("Invalid resource, ParcelFileDescriptor is null");
        }
    }

    /* compiled from: TBLPlayerWrapper.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ LongRange $trimRange;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(LongRange longRange) {
            super(0);
            this.$trimRange = longRange;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<setDataSource> setClipStartPositionMs:" + this.$trimRange.getFirst() + ", setClipEndPositionMs:" + this.$trimRange.getLast();
        }
    }

    /* compiled from: TBLPlayerWrapper.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;
        final /* synthetic */ AVPlayer.e $videoSource;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(AVPlayer.e eVar, Throwable th) {
            super(0);
            this.$videoSource = eVar;
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[setDataSource] videoSourceDescriptor ");
            sb.append(this.$videoSource.g);
            sb.append(" err: ");
            return hb5.b(this.$it, sb);
        }
    }

    /* compiled from: TBLPlayerWrapper.kt */
    /* renamed from: com.oplus.gallery.standard_lib.codec.player.adapter.i$i  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public static final class C1019i extends Lambda implements Function0<String> {
        public static final C1019i INSTANCE = new C1019i();

        public C1019i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setVideoEffects] same effects, no need to set.";
        }
    }

    /* compiled from: TBLPlayerWrapper.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<IMediaPlayer> {
        final /* synthetic */ i this$0;

        /* compiled from: TBLPlayerWrapper.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ i this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(i iVar) {
                super(0);
                this.this$0 = iVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[tblPlayer] olive videoEffectEnable=" + this.this$0.e + " shouldUseSmallBuffer=" + this.this$0.b;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(i iVar) {
            super(0);
            this.this$0 = iVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final IMediaPlayer invoke() {
            PlayerConfiguration playerConfiguration;
            kg8.c("TBLPlayerWrapper", 3, new a(this.this$0));
            if (this.this$0.b) {
                playerConfiguration = new PlayerConfiguration.Builder().setLowMemoryModeEnabled(true).setHighPerformanceEnabled(true).setExtractorMode(this.this$0.e ? 1 : 0).setVideoEffectModeEnabled(this.this$0.e).setLoadBufferConfigEnable(true).setMaxBufferMs(1000).setMinBufferMs(1000).setBufferForPlaybackMs(300).setBufferForPlaybackAfterRebufferMs(300).build();
            } else {
                playerConfiguration = new PlayerConfiguration.Builder().setLowMemoryModeEnabled(true).setHighPerformanceEnabled(true).setExtractorMode(this.this$0.e ? 1 : 0).setVideoEffectModeEnabled(this.this$0.e).build();
            }
            return TBLPlayerManager.createPlayer(this.this$0.c, playerConfiguration);
        }
    }

    /* compiled from: TBLPlayerWrapper.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<String> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[unbindVideoSink] surface has arleady been set null";
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x0060 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public i(android.content.Context r3, com.oplus.gallery.standard_lib.codec.player.AVPlayer.a r4, boolean r5) {
        /*
            r2 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r2.<init>()
            r2.f15552a = r4
            r2.b = r5
            android.content.Context r3 = r3.getApplicationContext()
            java.lang.String r5 = "getApplicationContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r5)
            r2.c = r3
            r5 = 0
            if (r4 == 0) goto L_0x001d
            java.util.List<java.lang.String> r4 = r4.b
            goto L_0x001e
        L_0x001d:
            r4 = r5
        L_0x001e:
            boolean r0 = r4 instanceof com.oplus.aiunit.vision.jy6
            if (r0 == 0) goto L_0x0025
            r5 = r4
            com.oplus.aiunit.vision.jy6 r5 = (com.oplus.aiunit.vision.jy6) r5
        L_0x0025:
            r2.d = r5
            r4 = 1
            r0 = 0
            if (r5 == 0) goto L_0x003d
            boolean r1 = r5.f
            if (r1 != 0) goto L_0x0038
            int r5 = r5.size()
            if (r5 <= 0) goto L_0x0036
            goto L_0x0038
        L_0x0036:
            r5 = r0
            goto L_0x0039
        L_0x0038:
            r5 = r4
        L_0x0039:
            if (r5 != r4) goto L_0x003d
            r5 = r4
            goto L_0x003e
        L_0x003d:
            r5 = r0
        L_0x003e:
            r2.e = r5
            java.util.concurrent.atomic.AtomicBoolean r5 = new java.util.concurrent.atomic.AtomicBoolean
            r5.<init>(r0)
            r2.h = r5
            com.oplus.gallery.standard_lib.codec.player.adapter.i$j r5 = new com.oplus.gallery.standard_lib.codec.player.adapter.i$j
            r5.<init>(r2)
            kotlin.Lazy r5 = kotlin.LazyKt.lazy(r5)
            r2.i = r5
            r5 = 1065353216(0x3f800000, float:1.0)
            r2.l = r5
            com.oplus.gallery.standard_lib.codec.player.adapter.i$a r5 = com.oplus.gallery.standard_lib.codec.player.adapter.i.n
            r5.getClass()
            boolean r5 = com.oplus.gallery.standard_lib.codec.player.adapter.i.o
            if (r5 == 0) goto L_0x0060
            goto L_0x00ad
        L_0x0060:
            kotlin.Result$Companion r5 = kotlin.Result.Companion     // Catch: all -> 0x0095
            com.oplus.tblplayer.config.GlobalsConfig$Builder r5 = new com.oplus.tblplayer.config.GlobalsConfig$Builder     // Catch: all -> 0x0095
            r5.<init>(r3)     // Catch: all -> 0x0095
            boolean r1 = com.oplus.aiunit.vision.bi8.f2380a     // Catch: all -> 0x0095
            if (r1 == 0) goto L_0x0078
            kotlin.Lazy r1 = com.oplus.aiunit.vision.ci8.j0     // Catch: all -> 0x0095
            java.lang.Object r1 = r1.getValue()     // Catch: all -> 0x0095
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: all -> 0x0095
            boolean r1 = r1.booleanValue()     // Catch: all -> 0x0095
            goto L_0x0079
        L_0x0078:
            r1 = r0
        L_0x0079:
            r5.setDebug(r1)     // Catch: all -> 0x0095
            r5.setOkhttpEnable(r0)     // Catch: all -> 0x0095
            r5.setPreCacheEnable(r0)     // Catch: all -> 0x0095
            r5.setBinauralCaptureVideoEnable(r4)     // Catch: all -> 0x0095
            com.oplus.tblplayer.config.GlobalsConfig r5 = r5.build()     // Catch: all -> 0x0095
            com.oplus.tblplayer.TBLPlayerManager.initGlobals(r3, r5)     // Catch: all -> 0x0095
            com.oplus.gallery.standard_lib.codec.player.adapter.i.o = r4     // Catch: all -> 0x0095
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0095
            java.lang.Object r3 = kotlin.Result.m99constructorimpl(r3)     // Catch: all -> 0x0095
            goto L_0x00a0
        L_0x0095:
            r3 = move-exception
            kotlin.Result$Companion r4 = kotlin.Result.Companion
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r3)
            java.lang.Object r3 = kotlin.Result.m99constructorimpl(r3)
        L_0x00a0:
            java.lang.Throwable r3 = kotlin.Result.m102exceptionOrNullimpl(r3)
            if (r3 == 0) goto L_0x00ad
            java.lang.String r4 = "TBLPlayerWrapper"
            com.oplus.gallery.standard_lib.codec.player.adapter.h r5 = com.oplus.gallery.standard_lib.codec.player.adapter.h.INSTANCE
            com.oplus.aiunit.vision.kg8.q(r4, r3, r5)
        L_0x00ad:
            r2.p(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.standard_lib.codec.player.adapter.i.<init>(android.content.Context, com.oplus.gallery.standard_lib.codec.player.AVPlayer$a, boolean):void");
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void a(long j2, AVController.SeekType seekType) {
        boolean z;
        IMediaPlayer o2 = o();
        if (seekType == AVController.SeekType.ENABLE_PREVIEW) {
            z = true;
        } else {
            z = false;
        }
        o2.fastSeekTo(j2, z);
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final float b() {
        return this.l;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void c() {
        if (this.h.compareAndSet(true, false)) {
            o().setSurface(null);
            o().setDisplay(null);
            return;
        }
        kg8.c("TBLPlayerWrapper", 3, k.INSTANCE);
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void d(SurfaceView surfaceView) {
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        o().clearVideoSurfaceView(surfaceView);
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void e(AVPlayer aVPlayer) {
        Intrinsics.checkNotNullParameter(aVPlayer, "listener");
        this.j = aVPlayer;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void enableMiniView(boolean z) {
        o().enableMiniView(z);
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    @MainThread
    public final void f() {
        o().setSurfaceViewDestroy(true);
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final float g() {
        return o().getMediaInfo().videoFps;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final long getCurrentPosition() {
        return o().getCurrentPosition();
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final long getDuration() {
        return o().getDuration();
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final int getVideoHeight() {
        return o().getVideoHeight();
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final int getVideoWidth() {
        return o().getVideoWidth();
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void h(Surface surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        o().setSurface(surface);
        q();
        this.h.set(true);
    }

    /* JADX WARN: Type inference failed for: r3v6, types: [com.oplus.tblplayer.retriever.TBLMediaMetadataRetriever, boolean] */
    /* JADX WARNING: Removed duplicated region for block: B:146:0x0345  */
    /* JADX WARNING: Removed duplicated region for block: B:164:? A[RETURN, SYNTHETIC] */
    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void i(com.oplus.gallery.standard_lib.codec.player.AVPlayer.e r19) {
        /*
        // Method dump skipped, instructions count: 895
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.standard_lib.codec.player.adapter.i.i(com.oplus.gallery.standard_lib.codec.player.AVPlayer$e):void");
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final boolean isPlaying() {
        return o().isPlaying();
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final boolean isValid() {
        return this.k;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void j(SurfaceView surfaceView) {
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        o().setVideoSurfaceView(surfaceView);
        q();
        this.h.set(true);
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void k(long j2) {
        boolean z;
        ArrayList arrayList;
        kg8.c("TBLPlayerWrapper", 3, new c(this));
        jy6 jy6 = this.d;
        if (!(jy6 == null || (arrayList = jy6.b) == null)) {
            r(arrayList);
        }
        if (j2 <= 0) {
            o().prepareAsync();
        } else {
            a(j2, AVController.SeekType.NORMAL);
            o().prepareAsync();
        }
        AVPlayer.a aVar = this.f15552a;
        if (aVar == null || !aVar.c) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            o().enableDropFramePolicy(true, 6);
        }
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void l(LongRange longRange) {
        boolean z;
        if (longRange != null) {
            Intrinsics.checkNotNullParameter(longRange, "<this>");
            if (longRange.getFirst() < 0 || longRange.getFirst() >= longRange.getLast()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                long first = longRange.getFirst();
                long last = longRange.getLast();
                x63.b(gq.a("start. startPosition=", first, ", endPosition="), last, "TBLPlayerWrapper", null);
                a(first, AVController.SeekType.NORMAL);
                o().setEndPositionUs(last * 1000);
                o().start();
                return;
            }
        }
        o().start();
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final PlayerAdapter.PlayerVendor m() {
        return PlayerAdapter.PlayerVendor.TBL;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void n(float f2, float f3) {
        o().setVolume((f2 + f3) / 2.0f);
    }

    public final IMediaPlayer o() {
        Object value = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IMediaPlayer) value;
    }

    @Override // com.oplus.tblplayer.IMediaPlayer.OnBufferingUpdateListener
    public final void onBufferingUpdate(IMediaPlayer iMediaPlayer, int i) {
        PlayerAdapter.b bVar = this.j;
        if (bVar != null) {
            bVar.m(this);
        }
    }

    @Override // com.oplus.tblplayer.IMediaPlayer.OnCompletionListener
    public final void onCompletion(IMediaPlayer iMediaPlayer) {
        PlayerAdapter.b bVar = this.j;
        if (bVar != null) {
            bVar.f(this);
        }
    }

    @Override // com.oplus.tblplayer.IMediaPlayer.OnErrorListener
    public final boolean onError(IMediaPlayer iMediaPlayer, int i, int i2, String str) {
        PlayerAdapter.b bVar = this.j;
        if (bVar == null) {
            return true;
        }
        if (i == 4000 || i == 6000 || i == 800000) {
            i = -2097150;
        }
        if (i2 == 4000 || i2 == 6000 || i2 == 800000) {
            i2 = -2097150;
        }
        if (str == null) {
            str = "null";
        }
        bVar.k(this, i, i2, str);
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x001e  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0032  */
    @Override // com.oplus.tblplayer.IMediaPlayer.OnInfoListener
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onInfo(com.oplus.tblplayer.IMediaPlayer r3, int r4, java.lang.Object[] r5) {
        /*
            r2 = this;
            r3 = 20003(0x4e23, float:2.803E-41)
            r0 = 1
            if (r4 != r3) goto L_0x000d
            com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter$b r3 = r2.j
            if (r3 == 0) goto L_0x000c
            r3.j(r2)
        L_0x000c:
            return r0
        L_0x000d:
            r3 = 0
            if (r5 == 0) goto L_0x001b
            int r1 = r5.length
            if (r1 != 0) goto L_0x0015
            r1 = r0
            goto L_0x0016
        L_0x0015:
            r1 = r3
        L_0x0016:
            r1 = r1 ^ r0
            if (r1 != r0) goto L_0x001b
            r1 = r0
            goto L_0x001c
        L_0x001b:
            r1 = r3
        L_0x001c:
            if (r1 == 0) goto L_0x002e
            r5 = r5[r3]
            boolean r1 = r5 instanceof java.lang.Integer
            if (r1 == 0) goto L_0x0027
            java.lang.Integer r5 = (java.lang.Integer) r5
            goto L_0x0028
        L_0x0027:
            r5 = 0
        L_0x0028:
            if (r5 == 0) goto L_0x002e
            int r3 = r5.intValue()
        L_0x002e:
            com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter$b r5 = r2.j
            if (r5 == 0) goto L_0x003e
            r1 = 20001(0x4e21, float:2.8027E-41)
            if (r4 != r1) goto L_0x0039
            r4 = -16777211(0xffffffffff000005, float:-1.7014128E38)
        L_0x0039:
            java.lang.String r1 = "null"
            r5.e(r2, r4, r3, r1)
        L_0x003e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.standard_lib.codec.player.adapter.i.onInfo(com.oplus.tblplayer.IMediaPlayer, int, java.lang.Object[]):boolean");
    }

    @Override // com.oplus.tblplayer.IMediaPlayer.OnPlaybackResultListener
    public final boolean onPlaybackResult(IMediaPlayer iMediaPlayer, Report report) {
        kg8.F("TBLPlayerWrapper", "onPlaybackResult " + iMediaPlayer + ' ' + report);
        return true;
    }

    @Override // com.oplus.tblplayer.IMediaPlayer.OnSeekCompleteListener
    public final void onSeekComplete(IMediaPlayer iMediaPlayer) {
        PlayerAdapter.b bVar = this.j;
        if (bVar != null) {
            bVar.n(this);
        }
    }

    @Override // com.oplus.tblplayer.IMediaPlayer.OnVideoSizeChangedListener
    public final void onVideoSizeChanged(IMediaPlayer iMediaPlayer, int i, int i2, int i3, float f2) {
        boolean z;
        if (f2 == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            kg8.P("TBLPlayerWrapper", null, new b(i, i2, f2), 2);
        }
        this.l = f2;
    }

    public final void p(i iVar) {
        IMediaPlayer o2 = o();
        o2.setOnBufferingUpdateListener(iVar);
        o2.setOnErrorListener(iVar);
        o2.setOnInfoListener(iVar);
        o2.setOnPreparedListener(iVar);
        o2.setOnCompletionListener(iVar);
        o2.setOnPlaybackResultListener(iVar);
        o2.setOnSeekCompleteListener(iVar);
        o2.setOnVideoSizeChangedListener(iVar);
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void pause() {
        o().pause();
    }

    public final void q() {
        Size size = this.m;
        if (size != null) {
            if (!this.e) {
                size = null;
            }
            if (size != null) {
                o().setVideoOutputResolution(size.getWidth(), size.getHeight());
            }
        }
    }

    @OptIn(markerClass = {UnstableApi.class})
    public final void r(ArrayList arrayList) {
        ArrayList<Effect> arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            Effect effect = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof Effect) {
                effect = (Effect) next;
            }
            if (effect != null) {
                arrayList2.add(effect);
            }
        }
        if (arrayList2.isEmpty() && this.e) {
            kg8.H("TBLPlayerWrapper", 3, ppl.INSTANCE);
            arrayList2.add(new rte());
        }
        if (!(!arrayList2.isEmpty())) {
            arrayList2 = null;
        }
        if (arrayList2 != null) {
            for (Effect effect2 : arrayList2) {
                kg8.x("TBLPlayerWrapper", 3, new qpl(effect2));
            }
            o().setVideoEffects(arrayList2);
        }
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void release() {
        p(null);
        this.j = null;
        o().release();
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void reset() {
        o().reset();
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void setLooping(boolean z) {
        o().setLooping(z);
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void setVideoEffects(List<String> list) {
        Set set;
        Intrinsics.checkNotNullParameter(list, "effectKeys");
        Set set2 = CollectionsKt.toSet(list);
        List<String> list2 = this.g;
        if (list2 != null) {
            set = CollectionsKt.toSet(list2);
        } else {
            set = null;
        }
        if (Intrinsics.areEqual(set2, set)) {
            kg8.H("TBLPlayerWrapper", 3, C1019i.INSTANCE);
            return;
        }
        jy6 jy6 = this.d;
        if (jy6 != null) {
            List<String> list3 = list;
            jy6.addAll(0, list3);
            jy6.retainAll(list3);
            r(jy6.b);
        }
        this.g = list;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter
    public final void stop() {
        o().stop();
    }

    @Override // com.oplus.tblplayer.IMediaPlayer.OnPreparedListener
    public final void onPrepared(IMediaPlayer iMediaPlayer) {
    }

    @Override // com.oplus.tblplayer.IMediaPlayer.OnBufferingUpdateListener
    public final void onBufferedUpdate(IMediaPlayer iMediaPlayer, int i) {
    }
}
