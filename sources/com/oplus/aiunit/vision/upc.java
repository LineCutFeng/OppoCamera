package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.PointF;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.meicam.sdk.NvsAVFileInfo;
import com.meicam.sdk.NvsAudioResolution;
import com.meicam.sdk.NvsLiveWindow;
import com.meicam.sdk.NvsRational;
import com.meicam.sdk.NvsSize;
import com.meicam.sdk.NvsStreamingContext;
import com.meicam.sdk.NvsTimeline;
import com.meicam.sdk.NvsTimelineVideoFx;
import com.meicam.sdk.NvsVideoClip;
import com.meicam.sdk.NvsVideoFrameRetriever;
import com.meicam.sdk.NvsVideoResolution;
import com.meicam.sdk.NvsVideoTrack;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.prc;
import com.oplus.aiunit.vision.slot.picture.DupInputSlot;
import com.oplus.gallery.videoeditorpage.R$color;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.IImageGrabListener;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
import com.oplus.gallery.videoeditorpage.video.business.wallpaper.GalleryVideoThumbnailView;
import com.oplus.gallery.videoeditorpage.video.business.wallpaper.MeicamThumbnailView;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;

/* compiled from: MeicamEditorEngine.java */
/* loaded from: classes11.dex */
public final class upc extends ch6 {
    public static int y;
    public irc m;
    public NvsLiveWindow n;
    public NvsTimeline o;
    public MeicamTimeline p;
    public NvsStreamingContext q;
    public Context r;
    public Integer s;
    public prc u;
    public Pair<Long, Long> x;
    public final Handler l = new Handler(Looper.getMainLooper());
    public long t = -1;
    public int v = -1;
    public int w = 0;

    /* compiled from: MeicamEditorEngine.java */
    /* loaded from: classes11.dex */
    public class a implements NvsStreamingContext.HardwareErrorCallback {
        public a() {
        }

        @Override // com.meicam.sdk.NvsStreamingContext.HardwareErrorCallback
        public final void onHardwareError(int i, String str) {
            Iterator it = upc.this.f.iterator();
            while (it.hasNext()) {
                ((qba) it.next()).a();
            }
        }
    }

    /* compiled from: MeicamEditorEngine.java */
    /* loaded from: classes11.dex */
    public class b implements NvsStreamingContext.ImageGrabberCallback {

        /* compiled from: MeicamEditorEngine.java */
        /* loaded from: classes11.dex */
        public class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ IImageGrabListener f10924a;
            public final /* synthetic */ Bitmap b;
            public final /* synthetic */ long c;

            public a(IImageGrabListener iImageGrabListener, Bitmap bitmap, long j) {
                this.f10924a = iImageGrabListener;
                this.b = bitmap;
                this.c = j;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f10924a.onImageGrabbedArrived(this.b, this.c);
            }
        }

        public b() {
        }

        @Override // com.meicam.sdk.NvsStreamingContext.ImageGrabberCallback
        public final void onImageGrabbedArrived(Bitmap bitmap, long j) {
            boolean z;
            upc upc = upc.this;
            Iterator it = upc.g.iterator();
            while (it.hasNext()) {
                IImageGrabListener iImageGrabListener = (IImageGrabListener) it.next();
                long[] jArr = t9n.f10261a;
                if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    upc.l.post(new a(iImageGrabListener, bitmap, j));
                } else {
                    iImageGrabListener.onImageGrabbedArrived(bitmap, j);
                }
            }
        }
    }

    /* compiled from: MeicamEditorEngine.java */
    /* loaded from: classes11.dex */
    public class c implements NvsStreamingContext.PlaybackCallback, NvsStreamingContext.PlaybackCallback2, NvsStreamingContext.PlaybackExceptionCallback, NvsStreamingContext.PlaybackDelayCallback, NvsStreamingContext.HardwareErrorCallback {
        public c() {
        }

        public final void a(Runnable runnable) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                runnable.run();
            } else {
                upc.this.l.post(runnable);
            }
        }

        @Override // com.meicam.sdk.NvsStreamingContext.HardwareErrorCallback
        public final void onHardwareError(int i, String str) {
            kg8.o("MeicamEditorEngine", dl2.a("[onHardwareError] errorType: ", i, ", stringInfo", str), null);
            Iterator it = upc.this.f2793a.iterator();
            while (it.hasNext()) {
                ((rpa) it.next()).onHardwareError(i, str);
            }
        }

        @Override // com.meicam.sdk.NvsStreamingContext.PlaybackDelayCallback
        public final void onPlaybackDelayed(NvsTimeline nvsTimeline, long j, boolean z) {
            kg8.G(3, "MeicamEditorEngine", "[onPlaybackDelayed] delay: " + j + ", isVideo: " + z);
            Iterator it = upc.this.f2793a.iterator();
            while (it.hasNext()) {
                ((rpa) it.next()).L(j, z);
            }
        }

        @Override // com.meicam.sdk.NvsStreamingContext.PlaybackCallback
        public final void onPlaybackEOF(NvsTimeline nvsTimeline) {
            StringBuilder sb = new StringBuilder("[onPlaybackEOF] position: ");
            upc upc = upc.this;
            sb.append(upc.B());
            sb.append(", endPosition: ");
            sb.append(upc.t);
            kg8.b("MeicamEditorEngine", 3, sb.toString());
            a(new vs4(this, 5));
        }

        @Override // com.meicam.sdk.NvsStreamingContext.PlaybackExceptionCallback
        public final void onPlaybackException(NvsTimeline nvsTimeline, int i, String str) {
            kg8.l("MeicamEditorEngine", 3, dl2.a("[onPlaybackException] exceptionType: ", i, ", exceptionString: ", str), null);
            Iterator it = upc.this.f2793a.iterator();
            while (it.hasNext()) {
                ((rpa) it.next()).u1(i, str);
            }
        }

        @Override // com.meicam.sdk.NvsStreamingContext.PlaybackCallback
        public final void onPlaybackPreloadingCompletion(NvsTimeline nvsTimeline) {
            kg8.b("MeicamEditorEngine", 3, "[onPlaybackPreloadingCompletion] position: " + upc.this.B());
            a(new c2b(this, 5));
        }

        @Override // com.meicam.sdk.NvsStreamingContext.PlaybackCallback
        public final void onPlaybackStopped(NvsTimeline nvsTimeline) {
            kg8.b("MeicamEditorEngine", 3, "[onPlaybackStopped] position: " + upc.this.B());
            a(new im7(this, 6));
        }

        @Override // com.meicam.sdk.NvsStreamingContext.PlaybackCallback2
        public final void onPlaybackTimelinePosition(NvsTimeline nvsTimeline, long j) {
            a(new vpc(this, j));
        }
    }

    /* compiled from: MeicamEditorEngine.java */
    /* loaded from: classes11.dex */
    public class d implements NvsStreamingContext.SeekingCallback {
        public d() {
        }

        @Override // com.meicam.sdk.NvsStreamingContext.SeekingCallback
        public final void onSeekingTimelinePosition(NvsTimeline nvsTimeline, long j) {
            boolean z;
            upc upc = upc.this;
            Iterator it = upc.d.iterator();
            while (it.hasNext()) {
                jla jla = (jla) it.next();
                long[] jArr = t9n.f10261a;
                if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    upc.l.post(new wpc(jla, j));
                } else {
                    jla.a(j);
                }
            }
        }
    }

    /* compiled from: MeicamEditorEngine.java */
    /* loaded from: classes11.dex */
    public class e implements NvsStreamingContext.StreamingEngineCallback {
        public e() {
        }

        @Override // com.meicam.sdk.NvsStreamingContext.StreamingEngineCallback
        public final void onFirstVideoFramePresented(NvsTimeline nvsTimeline) {
            Iterator it = upc.this.c.iterator();
            while (it.hasNext()) {
                ((ena) it.next()).C();
            }
        }

        @Override // com.meicam.sdk.NvsStreamingContext.StreamingEngineCallback
        public final void onStreamingEngineStateChanged(int i) {
            Iterator it = upc.this.c.iterator();
            while (it.hasNext()) {
                ((ena) it.next()).onStreamingEngineStateChanged(i);
            }
        }
    }

    /* compiled from: MeicamEditorEngine.java */
    /* loaded from: classes11.dex */
    public class f implements NvsStreamingContext.CompileCallback, NvsStreamingContext.CompileCallback2, NvsStreamingContext.CompileFloatProgressCallback {
        public f() {
        }

        @Override // com.meicam.sdk.NvsStreamingContext.CompileCallback2
        public final void onCompileCompleted(NvsTimeline nvsTimeline, boolean z) {
            Iterator it = upc.this.b.iterator();
            while (it.hasNext()) {
                ((moa) it.next()).b(z);
            }
        }

        @Override // com.meicam.sdk.NvsStreamingContext.CompileCallback
        public final void onCompileFailed(NvsTimeline nvsTimeline) {
            Iterator it = upc.this.b.iterator();
            while (it.hasNext()) {
                ((moa) it.next()).c();
            }
        }

        @Override // com.meicam.sdk.NvsStreamingContext.CompileCallback
        public final void onCompileFinished(NvsTimeline nvsTimeline) {
            Iterator it = upc.this.b.iterator();
            while (it.hasNext()) {
                ((moa) it.next()).e();
            }
        }

        @Override // com.meicam.sdk.NvsStreamingContext.CompileFloatProgressCallback
        public final void onCompileFloatProgress(NvsTimeline nvsTimeline, float f) {
            Iterator it = upc.this.b.iterator();
            while (it.hasNext()) {
                ((moa) it.next()).d(f);
            }
        }

        @Override // com.meicam.sdk.NvsStreamingContext.CompileCallback
        public final void onCompileProgress(NvsTimeline nvsTimeline, int i) {
            Iterator it = upc.this.b.iterator();
            while (it.hasNext()) {
                ((moa) it.next()).a(i);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [int, boolean] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int A0() {
        /*
            com.oplus.aiunit.vision.tgn$a r0 = com.oplus.aiunit.vision.tgn.e
            com.oplus.aiunit.vision.tgn r0 = r0.a()
            boolean r0 = r0.j()
            java.lang.String r1 = "[refreshBitDepth] bitDepth = "
            r2 = 0
            java.lang.String r3 = "MeicamEditorEngine"
            com.oplus.aiunit.vision.sum.a(r1, r0, r3, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.upc.A0():int");
    }

    /* JADX WARNING: Removed duplicated region for block: B:40:0x009b A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int u0() {
        /*
            boolean r0 = com.oplus.aiunit.vision.h01.d()
            r1 = 2304(0x900, float:3.229E-42)
            if (r0 == 0) goto L_0x0009
            return r1
        L_0x0009:
            com.oplus.aiunit.vision.tgn$a r0 = com.oplus.aiunit.vision.tgn.e
            com.oplus.aiunit.vision.tgn r2 = r0.a()
            int r2 = r2.c()
            r3 = 4
            boolean r2 = com.oplus.aiunit.vision.ikn.b(r2, r3)
            if (r2 != 0) goto L_0x00a1
            com.oplus.aiunit.vision.tgn r0 = r0.a()
            java.util.LinkedHashMap r0 = r0.b
            java.util.Collection r0 = r0.values()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r2 = r0 instanceof java.util.Collection
            r3 = 0
            if (r2 == 0) goto L_0x0036
            r2 = r0
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x0036
            goto L_0x009c
        L_0x0036:
            java.util.Iterator r0 = r0.iterator()
        L_0x003a:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x009c
            java.lang.Object r2 = r0.next()
            com.oplus.aiunit.vision.egn r2 = (com.oplus.aiunit.vision.egn) r2
            boolean r4 = r2.k
            r5 = 1
            if (r4 == 0) goto L_0x0098
            kotlin.Lazy r4 = com.oplus.aiunit.vision.efi.f3664a
            r4 = 3
            int r6 = r2.e
            int r7 = r2.f
            if (r6 <= 0) goto L_0x0076
            if (r7 > 0) goto L_0x0057
            goto L_0x0076
        L_0x0057:
            float r6 = (float) r6
            float r7 = (float) r7
            float r6 = r6 / r7
            kotlin.Lazy r7 = com.oplus.aiunit.vision.efi.f3664a
            java.lang.Object r7 = r7.getValue()
            float[] r7 = (float[]) r7
            int r8 = r7.length
            r9 = r3
        L_0x0064:
            if (r9 >= r8) goto L_0x0086
            r10 = r7[r9]
            int r10 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r10 != 0) goto L_0x006e
            r10 = r5
            goto L_0x006f
        L_0x006e:
            r10 = r3
        L_0x006f:
            if (r10 == 0) goto L_0x0073
            r6 = r5
            goto L_0x0087
        L_0x0073:
            int r9 = r9 + 1
            goto L_0x0064
        L_0x0076:
            java.lang.String r8 = "isCommonAspectRatio: width="
            java.lang.String r9 = " or height="
            java.lang.String r10 = " is invalid"
            java.lang.String r6 = com.oplus.aiunit.vision.nx9.a(r8, r6, r9, r7, r10)
            r7 = 0
            java.lang.String r8 = "RatioOptionConfig"
            com.oplus.aiunit.vision.kg8.l(r8, r4, r6, r7)
        L_0x0086:
            r6 = r3
        L_0x0087:
            r6 = r6 ^ r5
            if (r6 == 0) goto L_0x0094
            com.oplus.aiunit.vision.ugn r7 = new com.oplus.aiunit.vision.ugn
            r7.<init>(r2)
            java.lang.String r2 = "VideoParser"
            com.oplus.aiunit.vision.kg8.c(r2, r4, r7)
        L_0x0094:
            if (r6 == 0) goto L_0x0098
            r2 = r5
            goto L_0x0099
        L_0x0098:
            r2 = r3
        L_0x0099:
            if (r2 == 0) goto L_0x003a
            r3 = r5
        L_0x009c:
            if (r3 == 0) goto L_0x009f
            goto L_0x00a1
        L_0x009f:
            r1 = 2048(0x800, float:2.87E-42)
        L_0x00a1:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.upc.u0():int");
    }

    public static int v0(int i) {
        int i2 = i % 2;
        if (i2 == 0) {
            return i;
        }
        int i3 = i - i2;
        kg8.b("MeicamEditorEngine", 3, String.format(Locale.ENGLISH, "correctVideoHeight: need change videoHeight is %d, divCheck is %d", Integer.valueOf(i3), Integer.valueOf(i2)));
        return i3;
    }

    public static Size y0(int i, int i2) {
        int i3 = i % 4;
        if (i3 != 0) {
            i -= i3;
            mq.b("cropSize, need change videoWidth:", i, "MeicamEditorEngine", 3);
        }
        int i4 = i2 % 2;
        if (i4 != 0) {
            i2 -= i4;
            mq.b("cropSize, need change videoHeight:", i2, "MeicamEditorEngine", 3);
        }
        return new Size(i, i2);
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final NvsLiveWindow A() {
        return this.n;
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final long B() {
        NvsStreamingContext nvsStreamingContext = this.q;
        if (nvsStreamingContext == null) {
            kg8.n("MeicamEditorEngine", "getTimelineCurrentPosition mNvsStreamingContext is null!");
            return 0;
        }
        NvsTimeline nvsTimeline = this.o;
        if (nvsTimeline != null) {
            return nvsStreamingContext.getTimelineCurrentPosition(nvsTimeline);
        }
        kg8.n("MeicamEditorEngine", "getTimelineCurrentPosition mNvsTimeline is null!");
        return 0;
    }

    public final void B0() {
        if (this.q != null && this.n != null) {
            boolean j = tgn.e.a().j();
            if (!j) {
                this.w = 0;
            } else {
                this.w = 3;
            }
            this.n.setHDRDisplayMode(this.w);
            kg8.b("MeicamEditorEngine", 3, "refreshHDRDisplayMode mDisplayMode = " + this.w + ", supportsBrightening = " + j);
        }
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final long C() {
        NvsTimeline nvsTimeline = this.o;
        if (nvsTimeline == null) {
            return 0;
        }
        return nvsTimeline.getDuration();
    }

    public final void C0() {
        kg8.b("MeicamEditorEngine", 3, "removeCurrentTimeline");
        NvsStreamingContext nvsStreamingContext = this.q;
        if (nvsStreamingContext != null) {
            nvsStreamingContext.removeTimeline(this.o);
        }
        this.o = null;
        this.p = null;
        this.h = 30;
        this.i = VideoUtils.VIDEO_RESOLUTION_1920;
        this.j = VideoUtils.VIDEO_RESOLUTION_1080;
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final long D() {
        return C() / 1000;
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final ch6.b E(String str) {
        NvsStreamingContext nvsStreamingContext = this.q;
        if (nvsStreamingContext == null) {
            kg8.j(3, "MeicamEditorEngine", "getVideoFileInfo, mNvsStreamingContext == null");
            return null;
        }
        NvsAVFileInfo aVFileInfo = nvsStreamingContext.getAVFileInfo(str, 1);
        if (aVFileInfo == null) {
            kg8.j(3, "MeicamEditorEngine", "getVideoFileInfo, avFileInfo == null");
            return null;
        } else if (aVFileInfo.getVideoStreamCount() <= 0) {
            kg8.j(3, "MeicamEditorEngine", "getVideoFileInfo, video stream count error:" + aVFileInfo.getVideoStreamCount());
            return null;
        } else {
            ch6.b bVar = new ch6.b();
            NvsSize videoStreamDimension = aVFileInfo.getVideoStreamDimension(0);
            int videoStreamRotation = aVFileInfo.getVideoStreamRotation(0);
            if (videoStreamRotation == 1 || videoStreamRotation == 3) {
                bVar.f2794a = new Size(videoStreamDimension.height, videoStreamDimension.width);
            } else {
                bVar.f2794a = new Size(videoStreamDimension.width, videoStreamDimension.height);
            }
            if (aVFileInfo.getAVFileType() == 2) {
                bVar.d = true;
                bVar.b = 30.0f;
            } else {
                bVar.d = false;
                NvsRational videoStreamFrameRate = aVFileInfo.getVideoStreamFrameRate(0);
                bVar.b = ((float) videoStreamFrameRate.num) / ((float) videoStreamFrameRate.den);
            }
            bVar.c = qxi.d(aVFileInfo.getVideoStreamCodecType(0));
            return bVar;
        }
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final irc F() {
        if (this.m == null) {
            this.m = dh6.b().d;
        }
        return this.m;
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final int G(String str) {
        NvsStreamingContext nvsStreamingContext = this.q;
        if (nvsStreamingContext == null) {
            kg8.l("MeicamEditorEngine", 3, "getVideoFrameInterval, mNvsStreamingContext == null", null);
            return 0;
        }
        long currentTimeMillis = System.currentTimeMillis();
        int detectVideoFileKeyframeInterval = nvsStreamingContext.detectVideoFileKeyframeInterval(str);
        xn.c(currentTimeMillis, be8.a("[getVideoFrameInterval] frameInterval: ", detectVideoFileKeyframeInterval, ", timeConsuming = "), "MeicamEditorEngine", null);
        return detectVideoFileKeyframeInterval;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0021  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0027  */
    @Override // com.oplus.aiunit.vision.ch6
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean H(int r6, android.content.Context r7) {
        /*
            r5 = this;
            r0 = 1
            r1 = 3
            r2 = 0
            if (r7 != 0) goto L_0x000d
            java.lang.String r7 = "init context is null!"
            java.lang.String r3 = "MeicamEditorEngine"
            com.oplus.aiunit.vision.kg8.j(r1, r3, r7)
            goto L_0x001b
        L_0x000d:
            r5.r = r7
            com.oplus.aiunit.vision.dh6 r7 = com.oplus.aiunit.vision.dh6.b()
            com.meicam.sdk.NvsStreamingContext r7 = r7.f3268a
            r5.q = r7
            if (r7 == 0) goto L_0x001b
            r7 = r0
            goto L_0x001c
        L_0x001b:
            r7 = r2
        L_0x001c:
            java.lang.String r3 = "MeicamEditorEngine"
            r4 = 0
            if (r7 != 0) goto L_0x0027
            java.lang.String r5 = "init context failed!"
            com.oplus.aiunit.vision.kg8.l(r3, r1, r5, r4)
            return r2
        L_0x0027:
            com.meicam.sdk.NvsStreamingContext r7 = r5.q
            if (r7 != 0) goto L_0x0032
            java.lang.String r5 = "initSetting mNvsStreamingContext is null!"
            com.oplus.aiunit.vision.kg8.l(r3, r1, r5, r4)
            r0 = r2
            goto L_0x0067
        L_0x0032:
            java.lang.Class<com.oplus.aiunit.vision.upc> r1 = com.oplus.aiunit.vision.upc.class
            monitor-enter(r1)
            com.oplus.aiunit.vision.upc.y = r6     // Catch: all -> 0x0068
            monitor-exit(r1)     // Catch: all -> 0x0068
            r7.setDefaultCaptionFade(r2)
            com.meicam.sdk.NvsStreamingContext$SdkVersion r6 = r7.getSdkVersion()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r1 = "meicam version is "
            r7.<init>(r1)
            int r1 = r6.majorVersion
            r7.append(r1)
            java.lang.String r1 = "."
            r7.append(r1)
            int r2 = r6.minorVersion
            r7.append(r2)
            r7.append(r1)
            int r6 = r6.revisionNumber
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            com.oplus.aiunit.vision.kg8.e(r3, r6, r4)
            r5.s0()
        L_0x0067:
            return r0
        L_0x0068:
            r5 = move-exception
            monitor-exit(r1)     // Catch: all -> 0x0068
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.upc.H(int, android.content.Context):boolean");
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final void I() {
        this.m = dh6.b().d;
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final boolean J() {
        NvsStreamingContext nvsStreamingContext = this.q;
        if (nvsStreamingContext == null || nvsStreamingContext.getStreamingEngineState() != 3) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final boolean K() {
        if (this.p == null || this.o == null) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final PointF L(PointF pointF) {
        NvsLiveWindow nvsLiveWindow = this.n;
        if (nvsLiveWindow != null) {
            return nvsLiveWindow.mapCanonicalToView(pointF);
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final PointF M(PointF pointF) {
        NvsLiveWindow nvsLiveWindow = this.n;
        if (nvsLiveWindow != null) {
            return nvsLiveWindow.mapViewToCanonical(pointF);
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final PointF N(PointF pointF) {
        NvsLiveWindow nvsLiveWindow = this.n;
        if (nvsLiveWindow != null) {
            return nvsLiveWindow.mapViewToNormalized(pointF);
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final void P() {
        this.q = null;
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final void Q(BaseCaption baseCaption) {
        MeicamTimeline meicamTimeline = this.p;
        if (meicamTimeline != null) {
            meicamTimeline.removeCaption(baseCaption);
        }
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final void R(ViewGroup viewGroup) {
        NvsLiveWindow nvsLiveWindow;
        if (viewGroup != null && (nvsLiveWindow = this.n) != null && nvsLiveWindow.getParent() != null) {
            viewGroup.removeView(this.n);
        }
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final void U() {
        NvsLiveWindow nvsLiveWindow = this.n;
        if (nvsLiveWindow != null) {
            nvsLiveWindow.repaintVideoFrame();
        }
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final void V(int i) {
        List<? extends spa> videoTrackList;
        MeicamTimeline meicamTimeline = this.p;
        if (!(meicamTimeline == null || (videoTrackList = meicamTimeline.getVideoTrackList()) == null)) {
            int size = videoTrackList.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                spa spa = (spa) videoTrackList.get(size);
                if (spa != null) {
                    for (int i2 = 0; i2 < spa.u2(); i2++) {
                        kac.c(this, (ipa) spa.O3(i2), null);
                    }
                }
            }
            if (!J()) {
                a0(i, B());
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final void W(ITimeline iTimeline, boolean z) {
        if (!(iTimeline instanceof MeicamTimeline)) {
            kg8.o("MeicamEditorEngine", "restoreByTimeline, type error:" + iTimeline, null);
            return;
        }
        MeicamTimeline meicamTimeline = (MeicamTimeline) iTimeline;
        boolean rebuildTimeline = meicamTimeline.rebuildTimeline(this.r, this.o, meicamTimeline.isNeedPicMove(), false);
        nl.f("restoreByTimeline:", rebuildTimeline, "MeicamEditorEngine", null);
        if (rebuildTimeline) {
            this.p = meicamTimeline;
            int fps = meicamTimeline.getFps();
            int width = meicamTimeline.getWidth();
            int height = meicamTimeline.getHeight();
            this.i = width;
            this.j = height;
            this.h = fps;
            O(z);
            return;
        }
        MeicamTimeline t = t();
        if (t != null) {
            t.rebuildTimeline(this.r, this.o, meicamTimeline.isNeedPicMove(), false);
        }
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final void X(Integer num) {
        if (this.q == null) {
            kg8.o("MeicamEditorEngine", "restoreListener mNvsStreamingContext is null!", null);
            return;
        }
        if (num != null) {
            int intValue = num.intValue();
            synchronized (upc.class) {
                y = intValue;
            }
        }
        s0();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0031, code lost:
        if (r4 > r5) goto L_0x0033;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0033, code lost:
        r3 = (int) (((((float) r5) * 1.0f) * ((float) r3)) / ((float) r4));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001a, code lost:
        if (r4 > r5) goto L_0x0033;
     */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x012f  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0143  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x014a  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x016a  */
    @Override // com.oplus.aiunit.vision.ch6
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Y(com.oplus.aiunit.vision.xcj r33) {
        /*
        // Method dump skipped, instructions count: 416
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.upc.Y(com.oplus.aiunit.vision.xcj):void");
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final boolean Z(wcj wcj, String str) {
        kg8.b("MeicamEditorEngine", 3, "[saveVideo] saveVideoData = " + wcj + ", bitDepth = " + z0());
        NvsStreamingContext nvsStreamingContext = this.q;
        if (nvsStreamingContext == null || this.o == null) {
            return false;
        }
        nvsStreamingContext.setCustomCompileVideoHeight(v0(wcj.e.getHeight()));
        Hashtable<String, Object> t0 = t0(wcj);
        t0.put(NvsStreamingContext.COMPILE_FPS, new NvsRational((int) wcj.c, 1));
        Long l = wcj.j;
        if (l != null && l.longValue() > 0) {
            t0.put("bitrate", wcj.j);
        }
        nvsStreamingContext.setCompileConfigurations(t0);
        Size size = wcj.e;
        g(size.getWidth(), size.getHeight());
        O(false);
        boolean compileTimeline = nvsStreamingContext.compileTimeline(this.o, wcj.f11652a, wcj.b, str, 256, wcj.i, u0());
        if (!compileTimeline) {
            kg8.o("MeicamEditorEngine", "[saveVideo] failed", null);
        }
        return compileTimeline;
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final void a0(int i, long j) {
        boolean z;
        NvsStreamingContext nvsStreamingContext = this.q;
        if (nvsStreamingContext == null) {
            kg8.o("MeicamEditorEngine", "seekTo mNvsStreamingContext is null!", null);
            return;
        }
        NvsTimeline nvsTimeline = this.o;
        if (nvsTimeline == null) {
            kg8.o("MeicamEditorEngine", "seekTo mNvsTimeline is null!", null);
            return;
        }
        if (j < 0) {
            j = 0;
        } else if (j > nvsTimeline.getDuration() - 1) {
            j = this.o.getDuration() - 1;
        }
        NvsStreamingContext nvsStreamingContext2 = this.q;
        if (nvsStreamingContext2 == null || nvsStreamingContext2.getStreamingEngineState() != 5) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            kg8.l("MeicamEditorEngine", 3, aw.a("[seekTo] isSaving. progress = ", j), null);
            return;
        }
        kg8.b("MeicamEditorEngine", 3, "[seekTo] progress = " + j);
        long currentTimeMillis = System.currentTimeMillis();
        nvsStreamingContext.seekTimeline(this.o, j, 1, i | 8);
        long currentTimeMillis2 = System.currentTimeMillis();
        kg8.b("MeicamEditorEngine", 3, "[seekTo] cost : " + (currentTimeMillis2 - currentTimeMillis) + "ms, position: " + B());
        MeicamTimeline meicamTimeline = this.p;
        if (meicamTimeline != null) {
            meicamTimeline.seekTo(j);
        }
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final void b0(long j) {
        boolean z;
        NvsStreamingContext nvsStreamingContext = this.q;
        if (nvsStreamingContext == null) {
            kg8.o("MeicamEditorEngine", "seekTo mNvsStreamingContext is null!", null);
            return;
        }
        NvsTimeline nvsTimeline = this.o;
        if (nvsTimeline == null) {
            kg8.o("MeicamEditorEngine", "seekTo mNvsTimeline is null!", null);
            return;
        }
        long j2 = 0;
        if (j >= 0) {
            if (j > nvsTimeline.getDuration() - 1) {
                j2 = this.o.getDuration() - 1;
            } else {
                j2 = j;
            }
        }
        long j3 = 1000 * j2;
        NvsStreamingContext nvsStreamingContext2 = this.q;
        if (nvsStreamingContext2 == null || nvsStreamingContext2.getStreamingEngineState() != 5) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            kg8.l("MeicamEditorEngine", 3, aw.a("[seekTo] isSaving. time = ", j), null);
            return;
        }
        vp1.d("[seekTo] time = ", j, "MeicamEditorEngine", 3);
        nvsStreamingContext.seekTimeline(this.o, j3, 1, 8);
        MeicamTimeline meicamTimeline = this.p;
        if (meicamTimeline != null) {
            meicamTimeline.seekTo(j3);
        }
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final void c0(float[] fArr, boolean z) {
        NvsLiveWindow nvsLiveWindow = this.n;
        if (nvsLiveWindow != null) {
            nvsLiveWindow.setDisplayMatrix(fArr, z);
        }
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final BaseCaption d(@NonNull m13 m13) {
        MeicamTimeline meicamTimeline = this.p;
        if (meicamTimeline != null) {
            return meicamTimeline.appendCaption(m13);
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final void d0(float[] fArr) {
        NvsLiveWindow nvsLiveWindow = this.n;
        if (nvsLiveWindow != null) {
            nvsLiveWindow.setDisplayMatrixForNextFrame(fArr);
        }
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final void e(HashMap hashMap) {
        if (this.o == null) {
            kg8.l("MeicamEditorEngine", 3, "[changeClipFilePath] mNvsTimeline is null", null);
        } else if (hashMap.isEmpty()) {
            kg8.b("MeicamEditorEngine", 3, "[changeClipFilePath] revertPathMap is empty");
        } else {
            NvsVideoTrack videoTrackByIndex = this.o.getVideoTrackByIndex(0);
            if (videoTrackByIndex == null) {
                kg8.l("MeicamEditorEngine", 3, "[changeClipFilePath] mainNvsVideoTrack is null", null);
                return;
            }
            int clipCount = videoTrackByIndex.getClipCount();
            for (int i = 0; i < clipCount; i++) {
                NvsVideoClip clipByIndex = videoTrackByIndex.getClipByIndex(i);
                if (clipByIndex == null) {
                    kg8.l("MeicamEditorEngine", 3, "[changeClipFilePath] currentClip is null", null);
                } else {
                    String filePath = clipByIndex.getFilePath();
                    if (filePath == null) {
                        kg8.l("MeicamEditorEngine", 3, "[changeClipFilePath] filePath is null", null);
                    } else {
                        String str = (String) hashMap.get(filePath);
                        if (TextUtils.isEmpty(str)) {
                            kg8.b("MeicamEditorEngine", 3, "[changeClipFilePath] sourceFilePath is not found for: ".concat(filePath));
                        } else if (!s6o.h(str)) {
                            kg8.b("MeicamEditorEngine", 3, k03.b("[changeClipFilePath] replacedFilePath is not exist for: ", str, ", filePath: ", filePath));
                        } else {
                            try {
                                clipByIndex.changeFilePath(str);
                            } catch (Exception e2) {
                                kg8.l("MeicamEditorEngine", 3, "[changeClipFilePath] changeFilePath failed for: " + str, e2);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final void e0() {
        kg8.e("MeicamEditorEngine", "setFillMode, fillMode:1", null);
        Integer num = 1;
        this.s = num;
        NvsLiveWindow nvsLiveWindow = this.n;
        if (nvsLiveWindow != null) {
            nvsLiveWindow.setFillMode(num.intValue());
        }
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final void f(Boolean bool) {
        NvsStreamingContext nvsStreamingContext = this.q;
        if (nvsStreamingContext == null) {
            return;
        }
        if (bool.booleanValue()) {
            nvsStreamingContext.setColorGainForSDRToHDR(1.0f);
        } else {
            nvsStreamingContext.setColorGainForSDRToHDR(2.0f);
        }
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final void f0() {
        try {
            MeicamTimeline meicamTimeline = this.p;
            if (meicamTimeline == null) {
                kg8.j(3, "MeicamEditorEngine", "mCurrentTimeline is null");
                return;
            }
            float maxFps = meicamTimeline.getMaxFps();
            float d2 = z3l.d(maxFps);
            if (d2 > 0.0f && maxFps > 0.0f) {
                NvsStreamingContext.setMaxHardwareDecoderWorkSpeed(d2);
                this.p.setMaxSpeederValue(d2 / maxFps);
            }
            kg8.b("MeicamEditorEngine", 3, "setMaxHardwareDecoderWorkSpeed maxSupportedDecoderFps:" + d2 + ", mTimelineWidth:" + this.i + ", mTimelineHeight:" + this.j + ", mMaxSpeederValue:" + this.p.getMaxSpeederValue());
        } catch (Exception e2) {
            kg8.j(3, "MeicamEditorEngine", "setMaxDecoderWorkSpeed, failed:" + e2);
        }
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final boolean g(int i, int i2) {
        MeicamTimeline meicamTimeline;
        if (this.o == null || (meicamTimeline = this.p) == null) {
            kg8.l("MeicamEditorEngine", 3, "changeTimelineSize, current timeline is invalid!", null);
            return false;
        }
        int width = meicamTimeline.getWidth();
        int height = this.p.getHeight();
        if (i == width && i2 == height) {
            kg8.w("MeicamEditorEngine", 3, "changeTimelineSize, timeline video size is same");
            return true;
        }
        Size y0 = y0(i, i2);
        if (!this.p.setVideoSize(y0.getWidth(), y0.getHeight())) {
            kg8.l("MeicamEditorEngine", 3, "changeTimelineSize, change timeline video size failed!", null);
            return false;
        }
        this.i = this.p.getWidth();
        this.j = this.p.getHeight();
        StringBuilder sb = new StringBuilder("changeTimelineSize, mTimelineWidth:");
        sb.append(this.i);
        sb.append(", mTimelineHeight:");
        ij8.b(sb, this.j, "MeicamEditorEngine", 3);
        return true;
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final void g0(float f2, float f3) {
        NvsLiveWindow nvsLiveWindow = this.n;
        if (nvsLiveWindow != null) {
            nvsLiveWindow.setOrthoPlanes(f2, f3, false);
        }
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final void h() {
        if (this.o != null) {
            int A0 = A0();
            if (A0 == 1 && this.w == 0) {
                B0();
            }
            boolean changeVideoBitDepth = this.o.changeVideoBitDepth(A0);
            kg8.b("MeicamEditorEngine", 3, "changeVideoBitDepth, bitDepth: " + A0 + ", changeStatus: " + changeVideoBitDepth);
        }
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final void h0(RelativeLayout relativeLayout) {
        if (relativeLayout instanceof ViewGroup) {
            NvsLiveWindow nvsLiveWindow = new NvsLiveWindow(relativeLayout.getContext());
            relativeLayout.addView(nvsLiveWindow, 0, new ViewGroup.LayoutParams(-1, -1));
            this.n = nvsLiveWindow;
            Color valueOf = Color.valueOf(this.r.getColor(R$color.videoeditor_preview_view_back_color));
            this.n.setBackgroundColor(valueOf.red(), valueOf.green(), valueOf.blue());
        } else {
            this.n = (NvsLiveWindow) relativeLayout;
        }
        B0();
        if (this.s != null) {
            yn.c(new StringBuilder("setPreviewWindow, mFillMode:"), this.s, "MeicamEditorEngine", null);
            this.n.setFillMode(this.s.intValue());
        }
        NvsTimeline nvsTimeline = this.o;
        if (nvsTimeline != null) {
            NvsStreamingContext nvsStreamingContext = this.q;
            if (nvsStreamingContext == null) {
                kg8.n("MeicamEditorEngine", "connectWindowAndTimeline, mNvsStreamingContext == null");
            } else if (!nvsStreamingContext.connectTimelineWithLiveWindow(nvsTimeline, this.n)) {
                kg8.n("MeicamEditorEngine", "connectWindowAndTimeline failed");
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final boolean i(String str) {
        NvsStreamingContext nvsStreamingContext = this.q;
        if (nvsStreamingContext == null) {
            kg8.l("MeicamEditorEngine", 3, "checkVideoSoftSupported, mNvsStreamingContext == null", null);
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        boolean canDecodeVideoStreamBySoftware = nvsStreamingContext.canDecodeVideoStreamBySoftware(str);
        xn.c(currentTimeMillis, ddo.a("[checkVideoSoftSupported] canDecodeVideoStreamBySoftware: ", canDecodeVideoStreamBySoftware, ", timeConsuming = "), "MeicamEditorEngine", null);
        return canDecodeVideoStreamBySoftware;
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final MeicamTimeline i0(ITimeline iTimeline) {
        MeicamTimeline meicamTimeline = (MeicamTimeline) iTimeline;
        this.p = meicamTimeline;
        if (meicamTimeline == null) {
            this.p = x0(false);
        }
        MeicamTimeline meicamTimeline2 = this.p;
        if (meicamTimeline2 == null) {
            return null;
        }
        this.h = meicamTimeline2.getFps();
        this.i = this.p.getWidth();
        this.j = this.p.getHeight();
        f0();
        if (!w0(this.h, this.i, this.j)) {
            this.p = null;
            return null;
        }
        this.p.bindNvsObject(this.o);
        W(this.p, true);
        StringBuilder sb = new StringBuilder("setTimeline, mFps:");
        sb.append(this.h);
        sb.append(", mTimelineWidth:");
        sb.append(this.i);
        sb.append(", mTimelineHeight:");
        ij8.b(sb, this.j, "MeicamEditorEngine", 3);
        return this.p;
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final void j(int i) {
        NvsStreamingContext nvsStreamingContext = this.q;
        if (nvsStreamingContext != null) {
            nvsStreamingContext.clearCachedResources(true, i);
        }
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final void j0(vu6 vu6) {
        NvsLiveWindow nvsLiveWindow = this.n;
        if (nvsLiveWindow != null) {
            nvsLiveWindow.setVideoFrameCallback(vu6);
        }
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final MeicamTimeline k() {
        MeicamTimeline meicamTimeline = this.p;
        if (meicamTimeline != null) {
            return meicamTimeline.clone();
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final void k0(GalleryVideoThumbnailView galleryVideoThumbnailView, long j, int i) {
        NvsVideoTrack nvsVideoTrack;
        double d2;
        if (this.u == null) {
            this.u = new prc(this.r, this.o);
        }
        prc prc = this.u;
        MeicamThumbnailView meicamThumbnailView = prc.e;
        if (meicamThumbnailView == null) {
            View inflate = LayoutInflater.from(prc.f8629a).inflate(R$layout.videoeditor_video_editor_meicam_thumbnail_view, (ViewGroup) galleryVideoThumbnailView, false);
            if (inflate != null) {
                MeicamThumbnailView meicamThumbnailView2 = (MeicamThumbnailView) inflate;
                prc.e = meicamThumbnailView2;
                meicamThumbnailView2.setOnWidthChangeListener(new MeicamThumbnailView.e(i) { // from class: com.oplus.aiunit.vision.nrc
                    public final /* synthetic */ int b;

                    {
                        this.b = r2;
                    }

                    @Override // com.oplus.gallery.videoeditorpage.video.business.wallpaper.MeicamThumbnailView.e
                    public final void a(int i2) {
                        prc prc2 = prc.this;
                        MeicamThumbnailView meicamThumbnailView3 = prc2.e;
                        int i3 = this.b;
                        meicamThumbnailView3.setStartPadding(i3);
                        prc2.e.setEndPadding(i3);
                    }
                });
                prc.f = new prc.a(prc.e);
            } else {
                kg8.K("MeicamVideoThumbnail", "checkTrimExportNvsThumbnailView() thumbView is null", null);
            }
        } else {
            ViewGroup viewGroup = (ViewGroup) meicamThumbnailView.getParent();
            if (viewGroup != null) {
                viewGroup.removeAllViews();
            }
        }
        galleryVideoThumbnailView.addView(prc.e);
        galleryVideoThumbnailView.setThumbController(prc.f);
        int width = galleryVideoThumbnailView.getWidth() - (i * 2);
        if (prc.e != null && (nvsVideoTrack = prc.c) != null && nvsVideoTrack.getClipCount() > 0) {
            if (j > 0) {
                d2 = (((double) width) * 1.0d) / ((double) (j * 1000));
            } else {
                d2 = 0.0d;
            }
            prc.a(prc.e, width, d2, "showCustomTrimThumbnail");
        }
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final jrc l(String str) {
        NvsStreamingContext nvsStreamingContext = this.q;
        if (nvsStreamingContext == null) {
            kg8.o("MeicamEditorEngine", "createVideoFrameRetriever, mNvsStreamingContext == null", null);
            return null;
        }
        NvsVideoFrameRetriever createVideoFrameRetriever = nvsStreamingContext.createVideoFrameRetriever(str, 1);
        if (createVideoFrameRetriever == null) {
            kg8.o("MeicamEditorEngine", "createVideoFrameRetriever, nvsVideoFrameRetriever == null", null);
            return null;
        }
        jrc jrc = new jrc();
        jrc.f6012a = createVideoFrameRetriever;
        return jrc;
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final void l0(GalleryVideoThumbnailView galleryVideoThumbnailView) {
        NvsVideoTrack nvsVideoTrack;
        double d2;
        if (this.u == null) {
            this.u = new prc(this.r, this.o);
        }
        prc prc = this.u;
        MeicamThumbnailView meicamThumbnailView = prc.g;
        boolean z = false;
        if (meicamThumbnailView == null) {
            View inflate = LayoutInflater.from(prc.f8629a).inflate(R$layout.videoeditor_video_editor_meicam_thumbnail_view, (ViewGroup) galleryVideoThumbnailView, false);
            if (inflate != null) {
                MeicamThumbnailView meicamThumbnailView2 = (MeicamThumbnailView) inflate;
                prc.g = meicamThumbnailView2;
                meicamThumbnailView2.setOnWidthChangeListener(new orc(prc));
                prc.h = new prc.a(prc.g);
            } else {
                kg8.K("MeicamVideoThumbnail", "checkVideoOliveThumbnailView thumbView is null", null);
            }
        } else {
            ViewGroup viewGroup = (ViewGroup) meicamThumbnailView.getParent();
            if (viewGroup != null) {
                viewGroup.removeAllViews();
            }
        }
        galleryVideoThumbnailView.addView(prc.g);
        galleryVideoThumbnailView.setThumbController(prc.h);
        int width = galleryVideoThumbnailView.getWidth();
        if (prc.g != null && (nvsVideoTrack = prc.c) != null && nvsVideoTrack.getClipCount() > 0) {
            NvsTimeline nvsTimeline = prc.b;
            double duration = (double) nvsTimeline.getDuration();
            double duration2 = (double) nvsTimeline.getDuration();
            if (duration2 <= 3000000.0d && duration2 > 0.0d) {
                z = true;
            }
            int i = prc.d;
            if (z) {
                d2 = ((double) (i * 2)) / duration;
            } else {
                d2 = (double) ((((float) i) * 1.0f) / 1500000.0f);
            }
            prc.a(prc.g, width, d2, "showVideoOliveThumbnail");
            prc.g.setRoundedRadius(galleryVideoThumbnailView.getContext().getResources().getDimension(R$dimen.video_edit_olive_trim_frame_radius));
        }
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final boolean m() {
        NvsStreamingContext nvsStreamingContext = this.q;
        if (this.v == -1 && nvsStreamingContext != null) {
            this.v = nvsStreamingContext.getEngineHDRCaps();
        }
        if ((this.v & 8) == 8) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final void m0(long j, long j2) {
        long j3;
        boolean z;
        int i;
        NvsStreamingContext nvsStreamingContext = this.q;
        if (nvsStreamingContext == null) {
            kg8.o("MeicamEditorEngine", "startPlayer mNvsStreamingContext is null!", null);
        } else if (this.o == null) {
            kg8.o("MeicamEditorEngine", "startPlayer failed, mNvsTimeline == null", null);
        } else if (J()) {
            kg8.b("MeicamEditorEngine", 3, "startPlayer state is playing, return");
        } else {
            if (j2 >= 0) {
                j3 = j2;
            } else {
                j3 = C();
            }
            this.t = j3;
            boolean hasSpeedEffect = this.p.hasSpeedEffect();
            if (!bi8.n || bi8.p) {
                z = true;
            } else {
                z = false;
            }
            if (!z || !hasSpeedEffect) {
                i = 128;
            } else {
                kg8.b("MeicamEditorEngine", 3, "startPlayer speed comp mode is open");
                i = DupInputSlot.DupOptions.DEFAULT_COMPRESS_TARGET_HEIGHT;
            }
            StringBuilder a2 = gq.a("startPlayer startTime = ", j, ",mEndTime = ");
            a2.append(this.t);
            a2.append(" ,hasSpeedEffect = ");
            a2.append(hasSpeedEffect);
            a2.append(" , allowUseSpeedCompMode = ");
            a2.append(z);
            kg8.b("MeicamEditorEngine", 3, a2.toString());
            boolean playbackTimeline = nvsStreamingContext.playbackTimeline(this.o, j, j2, 1, true, i);
            ArrayList arrayList = this.f2793a;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((rpa) it.next()).d1(j, this.t, playbackTimeline);
                }
            }
            if (!playbackTimeline) {
                StringBuilder a3 = gq.a("playbackTimeline failed, startTime = ", j, ",endTime = ");
                a3.append(j2);
                a3.append(",duration = ");
                a3.append(this.o.getDuration());
                kg8.o("MeicamEditorEngine", a3.toString(), null);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final void n() {
        if (this.o == null) {
            kg8.o("MeicamEditorEngine", "enableBlurToTimeLine mNvsTimeline == null", null);
            return;
        }
        kg8.e("MeicamEditorEngine", "enableBlurToTimeLine:false", null);
        NvsTimelineVideoFx firstTimelineVideoFx = this.o.getFirstTimelineVideoFx();
        while (firstTimelineVideoFx != null) {
            String builtinTimelineVideoFxName = firstTimelineVideoFx.getBuiltinTimelineVideoFxName();
            if (builtinTimelineVideoFxName == null || !builtinTimelineVideoFxName.equals("Fast Blur")) {
                firstTimelineVideoFx = this.o.getNextTimelineVideoFx(firstTimelineVideoFx);
            } else {
                this.o.removeTimelineVideoFx(firstTimelineVideoFx);
                return;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ch6
    @MainThread
    public final void n0() {
        boolean z;
        kg8.b("MeicamEditorEngine", 3, "stopPlayer " + this.q);
        NvsStreamingContext nvsStreamingContext = this.q;
        if (nvsStreamingContext != null) {
            if (nvsStreamingContext == null || nvsStreamingContext.getStreamingEngineState() != 5) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                kg8.b("MeicamEditorEngine", 3, "stopPlayer state is saving, return");
            } else if (!J()) {
                kg8.b("MeicamEditorEngine", 3, "stopPlayer state is not playing, return");
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                nvsStreamingContext.stop(4);
                long currentTimeMillis2 = System.currentTimeMillis();
                kg8.b("MeicamEditorEngine", 3, "[stopPlayer] stop cost time: " + (currentTimeMillis2 - currentTimeMillis) + "ms, position: " + B());
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ch6
    @MainThread
    public final void o() {
        kg8.b("MeicamEditorEngine", 3, "forceStopPlayer " + this.q);
        NvsStreamingContext nvsStreamingContext = this.q;
        if (nvsStreamingContext == null) {
            kg8.G(3, "MeicamEditorEngine", "stop: NvsStreaming context isn't initialized or has been recycled, is force stop: true");
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        nvsStreamingContext.stop(5);
        long currentTimeMillis2 = System.currentTimeMillis();
        kg8.b("MeicamEditorEngine", 3, "[forceStopPlayer] stop cost time: " + (currentTimeMillis2 - currentTimeMillis) + "ms");
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final void o0() {
        MeicamTimeline meicamTimeline = this.p;
        if (meicamTimeline != null) {
            meicamTimeline.trimAudioToVideo();
        } else {
            kg8.j(3, "MeicamEditorEngine", "[trimAudioToVideo] mCurrentTimeline is null");
        }
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final gpc p(String str) {
        return new gpc(str);
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final Bitmap q() {
        NvsLiveWindow nvsLiveWindow = this.n;
        if (nvsLiveWindow != null) {
            return nvsLiveWindow.takeScreenshot();
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final void q0(int i) {
        boolean z;
        synchronized (upc.class) {
            if (y == i) {
                z = true;
            } else {
                z = false;
            }
        }
        if (z) {
            C0();
            j(63);
            NvsLiveWindow nvsLiveWindow = this.n;
            if (nvsLiveWindow != null) {
                nvsLiveWindow.clearVideoFrame();
                this.n.clearAnimation();
                this.n.clearViewTranslationCallback();
                this.n.releasePointerCapture();
            }
            NvsStreamingContext nvsStreamingContext = this.q;
            if (nvsStreamingContext != null) {
                nvsStreamingContext.setPlaybackCallback(null);
                nvsStreamingContext.setPlaybackCallback2(null);
                nvsStreamingContext.setPlaybackExceptionCallback(null);
                nvsStreamingContext.setCompileCallback(null);
                nvsStreamingContext.setCompileCallback2(null);
                nvsStreamingContext.setCompileFloatProgressCallback(null);
                nvsStreamingContext.setStreamingEngineCallback(null);
                nvsStreamingContext.setSeekingCallback(null);
                nvsStreamingContext.setHardwareErrorCallback(null);
                nvsStreamingContext.setImageGrabberCallback(null);
            }
        }
        this.x = null;
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final ArrayList r(long j) {
        ArrayList arrayList = new ArrayList();
        MeicamTimeline meicamTimeline = this.p;
        if (meicamTimeline != null) {
            List<BaseCaption> captionList = meicamTimeline.getCaptionList();
            for (int i = 0; i < captionList.size(); i++) {
                BaseCaption baseCaption = captionList.get(i);
                if (baseCaption != null && baseCaption.getInTime() <= j && baseCaption.getOutTime() > j) {
                    arrayList.add(baseCaption);
                }
            }
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final void r0(Pair<Long, Long> pair) {
        this.x = pair;
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final long s() {
        if (this.q == null) {
            kg8.o("MeicamEditorEngine", "getCurrentTime mNvsStreamingContext is null!", null);
            return 0;
        }
        long B = B();
        long C = C();
        if (C != 0 && C - B <= 1) {
            B = C;
        }
        return B / 1000;
    }

    public final void s0() {
        NvsStreamingContext nvsStreamingContext = this.q;
        if (nvsStreamingContext == null) {
            kg8.o("MeicamEditorEngine", "addListeners mNvsStreamingContext is null!", null);
            return;
        }
        c cVar = new c();
        nvsStreamingContext.setPlaybackCallback(cVar);
        nvsStreamingContext.setPlaybackCallback2(cVar);
        nvsStreamingContext.setPlaybackExceptionCallback(cVar);
        f fVar = new f();
        nvsStreamingContext.setCompileCallback(fVar);
        nvsStreamingContext.setCompileCallback2(fVar);
        nvsStreamingContext.setCompileFloatProgressCallback(fVar);
        nvsStreamingContext.setStreamingEngineCallback(new e());
        nvsStreamingContext.setSeekingCallback(new d());
        nvsStreamingContext.setHardwareErrorCallback(new a());
        nvsStreamingContext.setImageGrabberCallback(new b());
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final MeicamTimeline t() {
        if (this.p == null) {
            this.p = x0(true);
        }
        return this.p;
    }

    public final Hashtable<String, Object> t0(wcj wcj) {
        Pair<Integer, String> a2 = ikn.a(wcj.d);
        int intValue = a2.getFirst().intValue();
        String second = a2.getSecond();
        Hashtable<String, Object> hashtable = new Hashtable<>();
        if (z0() == 1) {
            hashtable.put("video encoder name", "hevc");
        }
        if (ikn.c(intValue) && !bq4.c("is_support_dolby_encode_accelerate", true)) {
            hashtable.put(NvsStreamingContext.COMPILE_USE_OPERATING_RATE, Boolean.FALSE);
        } else if (bq4.c("is_support_use_operate_rate", false)) {
            hashtable.put(NvsStreamingContext.COMPILE_USE_OPERATING_RATE, Boolean.TRUE);
            kg8.b("MeicamEditorEngine", 3, "buildCompileConfigurations COMPILE_USE_OPERATING_RATE set true");
        }
        if (!TextUtils.isEmpty(second)) {
            hashtable.put("encorder color transfer", second);
        }
        long j = wcj.f;
        if (j <= 0) {
            j = System.currentTimeMillis();
        }
        if (!TextUtils.isEmpty(wcj.g)) {
            hashtable.put("location", wcj.g);
        }
        if (!TextUtils.isEmpty(wcj.h)) {
            if (!hashtable.containsKey(NvsStreamingContext.COMPILE_OPPO_SPACIAL_DATA)) {
                hashtable.put(NvsStreamingContext.COMPILE_OPPO_SPACIAL_DATA, "setOPlusUserData");
            }
            hashtable.put(NvsStreamingContext.COMPILE_FILE_META_DATA, wcj.h);
        }
        hashtable.put("creation time", uam.h(j));
        if (wcj.c > 110.0f) {
            kg8.b("MeicamEditorEngine", 3, "buildCompileConfigurations highFps video, compile will be delay for each frame.");
            hashtable.put(NvsStreamingContext.COMPILE_DELAY_TIME_IN_MS_PER_FRMAE, 12L);
        }
        return hashtable;
    }

    @Override // com.oplus.aiunit.vision.ch6
    @Nullable
    public final Pair<Long, Long> u() {
        return this.x;
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final NvsLiveWindow v() {
        return this.n;
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final int w() {
        NvsLiveWindow nvsLiveWindow = this.n;
        if (nvsLiveWindow != null) {
            return nvsLiveWindow.getHeight();
        }
        return 0;
    }

    public final boolean w0(int i, int i2, int i3) {
        int i4;
        NvsStreamingContext nvsStreamingContext = this.q;
        if (nvsStreamingContext == null) {
            kg8.o("MeicamEditorEngine", "createNvsTimeline mNvsStreamingContext is null!", null);
            return false;
        }
        if (i < 1) {
            kg8.l("MeicamEditorEngine", 3, "createNvsTimeline fps is too small!", null);
            i4 = 30;
        } else {
            i4 = i;
        }
        Size y0 = y0(i2, i3);
        StringBuilder a2 = bl2.a("createNvsTimeline input fps = ", i, ", width = ", i2, ", height = ");
        a2.append(i3);
        a2.append(",size:");
        a2.append(y0);
        kg8.e("MeicamEditorEngine", a2.toString(), null);
        NvsVideoResolution nvsVideoResolution = new NvsVideoResolution();
        nvsVideoResolution.bitDepth = A0();
        nvsVideoResolution.imageWidth = y0.getWidth();
        nvsVideoResolution.imageHeight = y0.getHeight();
        nvsVideoResolution.imagePAR = new NvsRational(1, 1);
        NvsAudioResolution nvsAudioResolution = new NvsAudioResolution();
        nvsAudioResolution.sampleRate = 44100;
        nvsAudioResolution.channelCount = 2;
        int min = Math.min(i4, 60);
        kg8.b("MeicamEditorEngine", 3, cfi.a("createNvsTimeline newFps", i4, ", rationalFps:", min));
        NvsRational nvsRational = new NvsRational(min, 1);
        NvsTimeline nvsTimeline = this.o;
        if (nvsTimeline != null) {
            nvsStreamingContext.removeTimeline(nvsTimeline);
        }
        NvsTimeline createTimeline = nvsStreamingContext.createTimeline(nvsVideoResolution, nvsRational, nvsAudioResolution, 1);
        this.o = createTimeline;
        if (createTimeline == null) {
            kg8.o("MeicamEditorEngine", "failed to create timeline!", null);
            return false;
        }
        createTimeline.enableRenderOrderByZValue(true);
        this.o.setCaptionBoundingRectInActualMode(true);
        this.o.setAudioFadeOutDuration(1000000);
        NvsLiveWindow nvsLiveWindow = this.n;
        if (nvsLiveWindow != null) {
            NvsStreamingContext nvsStreamingContext2 = this.q;
            if (nvsStreamingContext2 == null) {
                kg8.n("MeicamEditorEngine", "connectWindowAndTimeline, mNvsStreamingContext == null");
            } else if (!nvsStreamingContext2.connectTimelineWithLiveWindow(this.o, nvsLiveWindow)) {
                kg8.n("MeicamEditorEngine", "connectWindowAndTimeline failed");
            }
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final void x(int[] iArr) {
        NvsLiveWindow nvsLiveWindow = this.n;
        if (nvsLiveWindow != null) {
            nvsLiveWindow.getLocationOnScreen(iArr);
        }
    }

    public final MeicamTimeline x0(boolean z) {
        MeicamTimeline meicamTimeline = new MeicamTimeline();
        meicamTimeline.setVideoSize(this.i, this.j);
        meicamTimeline.setFps(this.h);
        if (z) {
            if (this.o == null && !w0(this.h, this.i, this.j)) {
                return null;
            }
            meicamTimeline.bindNvsObject(this.o);
            this.p = meicamTimeline;
        }
        return meicamTimeline;
    }

    @Override // com.oplus.aiunit.vision.ch6
    public final int y() {
        NvsLiveWindow nvsLiveWindow = this.n;
        if (nvsLiveWindow != null) {
            return nvsLiveWindow.getWidth();
        }
        return 0;
    }

    public final int z0() {
        int i;
        NvsTimeline nvsTimeline = this.o;
        if (nvsTimeline == null || nvsTimeline.getVideoRes() == null) {
            i = 0;
        } else {
            i = this.o.getVideoRes().bitDepth;
        }
        hx2.b("[getBitDepth] bitDepth = ", i, "MeicamEditorEngine");
        return i;
    }
}
