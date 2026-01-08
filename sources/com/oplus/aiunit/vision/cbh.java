package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import android.graphics.SurfaceTexture;
import com.meicam.sdk.NvsRational;
import com.meicam.sdk.NvsStreamingContext;
import com.meicam.sdk.NvsTimeline;
import com.oplus.channel.client.data.Action;
import com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.timeline.PlayType;
import com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.timeline.track.TrackType;
import java.io.Closeable;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PlayImpl.kt */
@SourceDebugExtension({"SMAP\nPlayImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/engine/impl/PlayImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,267:1\n1#2:268\n1747#3,3:269\n766#3:272\n857#3,2:273\n1747#3,3:275\n1747#3,3:278\n*S KotlinDebug\n*F\n+ 1 PlayImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/engine/impl/PlayImpl\n*L\n171#1:269,3\n174#1:272\n174#1:273,2\n195#1:275,3\n210#1:278,3\n*E\n"})
/* loaded from: classes10.dex */
public final class cbh implements Closeable, CoroutineScope {

    /* renamed from: a  reason: collision with root package name */
    public final NvsStreamingContext f2710a;
    public final mpa b;
    public final wam c;
    public final gh1 d;
    public Function0<Unit> e;
    public Function1<? super Long, Unit> f;
    public sch g;
    public boolean h;

    /* compiled from: PlayImpl.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isSlowMotion;
        final /* synthetic */ long $it;
        final /* synthetic */ long $timeUs;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j, long j2, boolean z) {
            super(0);
            this.$timeUs = j;
            this.$it = j2;
            this.$isSlowMotion = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getSpecificRangeRealTime timeUs=" + this.$timeUs + " resultTimeUs=" + this.$it + " isSlowMotion=" + this.$isSlowMotion;
        }
    }

    public cbh(NvsStreamingContext nvsStreamingContext, ven ven, wam wam, gh1 gh1) {
        Intrinsics.checkNotNullParameter(nvsStreamingContext, "nvsContext");
        Intrinsics.checkNotNullParameter(ven, "engine");
        Intrinsics.checkNotNullParameter(wam, "timeline");
        Intrinsics.checkNotNullParameter(gh1, "avInfo");
        this.f2710a = nvsStreamingContext;
        this.b = ven;
        this.c = wam;
        this.d = gh1;
        ebh ebh = new ebh(this);
        pok pok = new pok(this);
        dbh dbh = new dbh(this);
        qok qok = new qok(this, 4);
        nvsStreamingContext.setSeekingCallback(pok);
        nvsStreamingContext.setStreamingEngineCallback(ebh);
        nvsStreamingContext.setPlaybackCallback(dbh);
        nvsStreamingContext.setPlaybackCallback2(qok);
    }

    public final boolean G0(SurfaceTexture surfaceTexture, int i) {
        boolean z;
        int i2 = 0;
        if (surfaceTexture == null) {
            return false;
        }
        ColorSpace colorSpace = this.d.f4582a.i;
        if (Intrinsics.areEqual(colorSpace, yk4.a())) {
            z = true;
        } else {
            z = Intrinsics.areEqual(colorSpace, yk4.e());
        }
        if (z) {
            i2 = 3;
        } else if (Intrinsics.areEqual(colorSpace, yk4.b())) {
            i2 = 4;
        }
        this.h = this.f2710a.connectTimelineWithSurfaceTexture(this.c.f11623a, surfaceTexture, new NvsRational(1, RangesKt.coerceAtLeast(i, 1)), i2);
        al2.b(new StringBuilder("setPreviewSurfaceTexture hasSetupTexture:"), this.h, "PlayImpl", 3);
        return this.h;
    }

    public final void U0() {
        kg8.b("PlayImpl", 3, Action.LIFE_CIRCLE_VALUE_STOP);
        this.f2710a.stop(2);
    }

    public final boolean X() {
        return this.f2710a.pausePlayback();
    }

    public final long a(long j) {
        win<dcn> win;
        boolean z;
        long j2;
        long j3;
        long j4;
        boolean z2;
        boolean z3;
        clm<?, ?> c = this.c.c(TrackType.VIDEO);
        if (c instanceof win) {
            win = (win) c;
        } else {
            win = null;
        }
        if (win == null) {
            return 0;
        }
        if (!win.isEmpty()) {
            for (dcn dcn : win) {
                if (dcn.b.getPlayType() == PlayType.SLOW) {
                    z3 = true;
                    continue;
                } else {
                    z3 = false;
                    continue;
                }
                if (z3) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (z) {
            ArrayList<dcn> arrayList = new ArrayList();
            for (Object obj : win) {
                if (((dcn) obj).b.getPlayType() == PlayType.SLOW) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    arrayList.add(obj);
                }
            }
            long j5 = j;
            j2 = 0;
            for (dcn dcn2 : arrayList) {
                if (dcn2.b() > j5) {
                    j4 = MathKt.roundToLong(((float) j5) * dcn2.d);
                    j3 = 0;
                } else {
                    long a2 = dcn2.a();
                    long b = j5 - dcn2.b();
                    j4 = a2;
                    j3 = b;
                }
                j2 += j4;
                j5 = j3;
            }
        } else {
            j2 = j;
        }
        kg8.c("PlayImpl", 3, new a(j, j2, z));
        return j2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        NvsStreamingContext nvsStreamingContext = this.f2710a;
        nvsStreamingContext.setSeekingCallback(null);
        nvsStreamingContext.setStreamingEngineCallback(null);
        nvsStreamingContext.setPlaybackCallback(null);
        nvsStreamingContext.setPlaybackCallback2(null);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.b.getCoroutineContext();
    }

    public final long m(long j, PlayType playType) {
        win<dcn> win;
        long j2;
        Intrinsics.checkNotNullParameter(playType, "playType");
        TrackType trackType = TrackType.VIDEO;
        wam wam = this.c;
        clm<?, ?> c = wam.c(trackType);
        if (c instanceof win) {
            win = (win) c;
        } else {
            win = null;
        }
        if (win == null) {
            return 0;
        }
        long j3 = 0;
        for (dcn dcn : win) {
            if (playType.compareTo(dcn.b.getPlayType()) > 0) {
                j2 = dcn.a();
            } else if (dcn.b() > j) {
                j2 = MathKt.roundToLong(((float) j) * dcn.d);
                j = 0;
            } else {
                long a2 = dcn.a();
                j -= dcn.b();
                j2 = a2;
            }
            j3 += j2;
        }
        return RangesKt.coerceIn(j3, 0L, wam.d());
    }

    public final boolean n() {
        if (this.f2710a.getStreamingEngineState() == 3) {
            return true;
        }
        return false;
    }

    public final boolean n0(Function0<Unit> function0) {
        LongRange n;
        PlayType playType;
        m16 s = this.b.s();
        boolean z = false;
        if (s == null || (n = s.n()) == null) {
            return false;
        }
        TrackType trackType = TrackType.VIDEO;
        wam wam = this.c;
        clm<?, ?> c = wam.c(trackType);
        if (c != null && c.b()) {
            z = true;
        }
        if (z) {
            playType = PlayType.SLOW;
        } else {
            playType = PlayType.SOURCE;
        }
        NvsStreamingContext nvsStreamingContext = this.f2710a;
        NvsTimeline nvsTimeline = wam.f11623a;
        long m = m(n.getFirst(), playType);
        vp1.d("[play] start:", m, "PlayImpl", 3);
        Unit unit = Unit.INSTANCE;
        long m2 = m(n.getLast(), playType);
        vp1.d("[play] end:", m2, "PlayImpl", 3);
        boolean playbackTimeline = nvsStreamingContext.playbackTimeline(nvsTimeline, m, m2, 1, true, 0);
        if (!playbackTimeline) {
            function0 = null;
        }
        this.e = function0;
        u4c.a("play isSuccess:", playbackTimeline, "PlayImpl", 3);
        return playbackTimeline;
    }

    public final boolean t0(long j, boolean z) {
        int i;
        vp1.d("seekTo called, time: ", j, "PlayImpl", 3);
        long m = m(j, PlayType.SOURCE);
        wam wam = this.c;
        long coerceIn = RangesKt.coerceIn(m, 0L, wam.d() - 1);
        NvsStreamingContext nvsStreamingContext = this.f2710a;
        NvsTimeline nvsTimeline = wam.f11623a;
        if (z) {
            i = 1024;
        } else {
            i = 0;
        }
        boolean seekTimeline = nvsStreamingContext.seekTimeline(nvsTimeline, coerceIn, 1, i | 8);
        kg8.b("PlayImpl", 3, "seekToTime = " + coerceIn + ", result = " + seekTimeline);
        return seekTimeline;
    }
}
