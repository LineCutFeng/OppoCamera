package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.view.Window;
import androidx.core.app.NotificationCompat;
import com.meicam.sdk.NvsRational;
import com.meicam.sdk.NvsStreamingContext;
import com.meicam.sdk.NvsTimeline;
import com.meicam.sdk.NvsVideoResolution;
import com.oplus.aiunit.vision.fhj;
import com.oplus.gallery.videoeditorpage.memories.engine.meicam.MeicamVideoView;
import com.oplus.gallery.videoeditorpage.memories.engine.meicam.c;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MeicamVideoEngine.kt */
@SourceDebugExtension({"SMAP\nMeicamVideoEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeicamVideoEngine.kt\ncom/oplus/gallery/videoeditorpage/memories/engine/meicam/MeicamVideoEngine\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,1748:1\n314#2,11:1749\n314#2,11:1760\n*S KotlinDebug\n*F\n+ 1 MeicamVideoEngine.kt\ncom/oplus/gallery/videoeditorpage/memories/engine/meicam/MeicamVideoEngine\n*L\n1200#1:1749,11\n1271#1:1760,11\n*E\n"})
/* loaded from: classes11.dex */
public final class frc {

    /* renamed from: a  reason: collision with root package name */
    public final lpc f4253a;
    public final arc b;
    public final pqc c;
    public final lrc d;
    public final grc e;
    public final mrc f;
    public final ac5 g;
    public final krc h;
    public final xd1 i;
    public final c j;
    public final k2c k;
    public ku8 l;
    public fhj m;
    public qpc n;
    public NvsRational o;
    public MeicamVideoView p;
    public NvsTimeline q;
    public final Context r;
    public int s;
    public int t;
    public boolean v;
    public int u = 1;
    public final Lazy w = LazyKt.lazy(a.INSTANCE);
    public final b x = new b(this);

    /* compiled from: MeicamVideoEngine.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Activity activity;
            Window window;
            nt ntVar = nt.f7752a;
            WeakReference weakReference = (WeakReference) CollectionsKt.lastOrNull((List<? extends Object>) nt.b());
            return Boolean.valueOf((weakReference == null || (activity = (Activity) weakReference.get()) == null || (window = activity.getWindow()) == null) ? false : window.isWideColorGamut());
        }
    }

    /* compiled from: MeicamVideoEngine.kt */
    /* loaded from: classes11.dex */
    public static final class b implements fhj.g {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ frc f4254a;

        public b(frc frc) {
            this.f4254a = frc;
        }

        @Override // com.oplus.aiunit.vision.fhj.g
        public final void onCompileCompleted(NvsTimeline nvsTimeline, boolean z) {
            Intrinsics.checkNotNullParameter(nvsTimeline, "nvsTimeline");
            frc frc = this.f4254a;
            if (frc.q == nvsTimeline) {
                StringBuilder sb = new StringBuilder("customCompileTaskRunning:false, isCompileFailed:");
                frc.getClass();
                cm0.b(sb, frc.v, ", isCanceled:", z, ", onCustomCompileTaskStatusListener:null");
                frc.getClass();
                int i = 3;
                kg8.b("MeicamVideoEngine", 3, sb.toString());
                if (frc.l != null) {
                    frc.getClass();
                    ku8 ku8 = frc.l;
                    if (ku8 != null) {
                        if (z) {
                            i = 4;
                        }
                        ku8.b(i);
                    }
                }
                frc.getClass();
            }
        }

        @Override // com.oplus.aiunit.vision.fhj.g
        public final void onCompileFailed(NvsTimeline nvsTimeline) {
            Intrinsics.checkNotNullParameter(nvsTimeline, "nvsTimeline");
            frc frc = this.f4254a;
            if (frc.q == nvsTimeline) {
                if (frc.l != null) {
                    frc.getClass();
                    ku8 ku8 = frc.l;
                    if (ku8 != null) {
                        ku8.b(5);
                    }
                }
                frc.v = true;
            }
        }

        @Override // com.oplus.aiunit.vision.fhj.g
        public final void onCompileFinished(NvsTimeline nvsTimeline) {
            Intrinsics.checkNotNullParameter(nvsTimeline, "nvsTimeline");
            frc frc = this.f4254a;
            if (frc.q == nvsTimeline && frc.l != null) {
                frc.getClass();
                ku8 ku8 = frc.l;
                if (ku8 != null) {
                    ku8.b(2);
                }
            }
        }

        @Override // com.oplus.aiunit.vision.fhj.g
        public final void onCompileProgress(NvsTimeline nvsTimeline, int i) {
            Intrinsics.checkNotNullParameter(nvsTimeline, "nvsTimeline");
            frc frc = this.f4254a;
            if (frc.q == nvsTimeline) {
                if (frc.l != null) {
                    frc.getClass();
                    ku8 ku8 = frc.l;
                    if (ku8 != null) {
                        ku8.a(i);
                    }
                }
                frc.getClass();
            }
        }

        @Override // com.oplus.aiunit.vision.fhj.g
        public final void onFirstVideoFramePresented(NvsTimeline nvsTimeline) {
            ku8 ku8;
            Intrinsics.checkNotNullParameter(nvsTimeline, "nvsTimeline");
            frc frc = this.f4254a;
            if (frc.q == nvsTimeline && (ku8 = frc.l) != null && ku8 != null) {
                ku8.d();
            }
        }

        @Override // com.oplus.aiunit.vision.fhj.g
        public final void onPlaybackEOF(NvsTimeline nvsTimeline) {
            ku8 ku8;
            Intrinsics.checkNotNullParameter(nvsTimeline, "nvsTimeline");
            frc frc = this.f4254a;
            if (frc.q == nvsTimeline && (ku8 = frc.l) != null && ku8 != null) {
                ku8.f(3);
            }
        }

        @Override // com.oplus.aiunit.vision.fhj.g
        public final void onPlaybackException(NvsTimeline nvsTimeline, int i, String str) {
            ku8 ku8;
            Intrinsics.checkNotNullParameter(nvsTimeline, "nvsTimeline");
            Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
            frc frc = this.f4254a;
            if (frc.q == nvsTimeline && (ku8 = frc.l) != null && ku8 != null) {
                ku8.e(i, str);
            }
        }

        @Override // com.oplus.aiunit.vision.fhj.g
        public final void onPlaybackPreloadingCompletion(NvsTimeline nvsTimeline) {
            ku8 ku8;
            Intrinsics.checkNotNullParameter(nvsTimeline, "nvsTimeline");
            frc frc = this.f4254a;
            if (frc.q == nvsTimeline && (ku8 = frc.l) != null && ku8 != null) {
                ku8.f(1);
            }
        }

        @Override // com.oplus.aiunit.vision.fhj.g
        public final void onPlaybackStopped(NvsTimeline nvsTimeline) {
            ku8 ku8;
            Intrinsics.checkNotNullParameter(nvsTimeline, "nvsTimeline");
            frc frc = this.f4254a;
            if (frc.q == nvsTimeline && (ku8 = frc.l) != null && ku8 != null) {
                ku8.f(2);
            }
        }

        @Override // com.oplus.aiunit.vision.fhj.g
        public final void onPlaybackTimelinePosition(NvsTimeline nvsTimeline, long j) {
            ku8 ku8;
            Intrinsics.checkNotNullParameter(nvsTimeline, "nvsTimeline");
            frc frc = this.f4254a;
            if (frc.q == nvsTimeline && (ku8 = frc.l) != null) {
                long j2 = j / ((long) 1000);
                ku8.c();
            }
        }
    }

    public frc(Context context, ku8 ku8) {
        int i;
        qpc qpc;
        Intrinsics.checkNotNullParameter(context, "context");
        NvsStreamingContext.setLoadPluginFromAssets(true);
        if (bi8.f2380a) {
            i = 3;
        } else {
            i = 1;
        }
        NvsStreamingContext.setDebugLevel(i);
        List<LinkedList<qpc>> list = qpc.c;
        synchronized (qpc.class) {
            qpc = null;
            if (context != null) {
                List<LinkedList<qpc>> list2 = qpc.c;
                LinkedList<qpc> linkedList = list2.get(0);
                LinkedList<qpc> linkedList2 = list2.get(1);
                if (linkedList.isEmpty()) {
                    NvsStreamingContext a2 = rpc.f9565a.a(context.getApplicationContext(), "MeicamContext");
                    kg8.A("MeicamContext", "[requestContext] create a master streaming context: " + a2);
                    if (a2 != null) {
                        qpc = new qpc(a2);
                        linkedList.add(qpc);
                    } else {
                        kg8.o("MeicamContext", "[requestContext] create context is null! ", null);
                    }
                } else {
                    kg8.A("MeicamContext", "[requestContext] create a slave streaming context");
                    NvsStreamingContext nvsStreamingContext = linkedList.get(0).f9095a;
                    rpc.f9565a.getClass();
                    qpc qpc2 = new qpc(nvsStreamingContext.createAuxiliaryStreamingContext(((Number) rpc.b.getValue()).intValue()));
                    linkedList2.add(qpc2);
                    qpc = qpc2;
                }
            }
        }
        this.n = qpc;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.r = applicationContext;
        this.l = ku8;
        NvsStreamingContext c = c();
        this.f4253a = new lpc();
        this.b = new arc(this, c);
        this.d = new lrc(context);
        this.e = new grc();
        this.c = new pqc(applicationContext, this, this.l);
        this.j = new c(applicationContext, this);
        this.f = new mrc();
        this.i = new xd1();
        this.k = new k2c();
        this.g = new ac5(1);
        this.h = new krc();
    }

    public final long a() {
        NvsStreamingContext c = c();
        if (c == null) {
            kg8.G(3, "MeicamVideoEngine", "getCurrentTime: NvsStreaming context isn't initialized or has been recycled");
            return 0;
        }
        long timelineCurrentPosition = c.getTimelineCurrentPosition(this.q);
        if (b() != 0 && b() - timelineCurrentPosition <= 1) {
            timelineCurrentPosition = b();
        }
        return timelineCurrentPosition / ((long) 1000);
    }

    public final long b() {
        NvsTimeline nvsTimeline = this.q;
        if (nvsTimeline != null) {
            return nvsTimeline.getDuration();
        }
        return 0;
    }

    public final NvsStreamingContext c() {
        qpc qpc = this.n;
        if (qpc == null || qpc.b) {
            return null;
        }
        return qpc.f9095a;
    }

    public final long d() {
        return b() / ((long) 1000);
    }

    public final int e() {
        Integer num;
        NvsVideoResolution videoRes;
        NvsTimeline nvsTimeline = this.q;
        if (nvsTimeline == null || (videoRes = nvsTimeline.getVideoRes()) == null) {
            num = null;
        } else {
            num = Integer.valueOf(videoRes.imageWidth);
        }
        if (num != null) {
            return num.intValue();
        }
        kg8.b("MeicamVideoEngine", 3, "getVideoWidth is null, so return 0");
        return 0;
    }

    public final void f() {
        ku8 ku8;
        boolean g = g(0);
        u4c.a("reset: result = ", g, "MeicamVideoEngine", 3);
        if (g && (ku8 = this.l) != null) {
            ku8.c();
        }
    }

    public final boolean g(long j) {
        boolean z;
        NvsStreamingContext c = c();
        if (c == null) {
            kg8.G(3, "MeicamVideoEngine", "seekTo: NvsStreaming context isn't initialized or has been recycled");
            return false;
        }
        long j2 = ((long) 1000) * j;
        if (j2 > b() - 1) {
            j2 = b() - 1;
        }
        NvsRational nvsRational = this.o;
        if (nvsRational != null) {
            z = c.seekTimeline(this.q, j2, nvsRational, 2);
        } else {
            z = c.seekTimeline(this.q, j2, 0, 2);
        }
        StringBuilder a2 = gq.a("seekTo: time = ", j, " seekTimeline = ");
        a2.append(j2);
        a2.append("  result = ");
        a2.append(z);
        kg8.b("MeicamVideoEngine", 3, a2.toString());
        return z;
    }
}
