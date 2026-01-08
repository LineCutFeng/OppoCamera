package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.ColorSpace;
import android.os.Handler;
import android.os.Looper;
import android.util.Size;
import androidx.annotation.Nullable;
import com.meicam.sdk.NvsAVFileInfo;
import com.meicam.sdk.NvsAudioResolution;
import com.meicam.sdk.NvsRational;
import com.meicam.sdk.NvsSize;
import com.meicam.sdk.NvsStreamingContext;
import com.meicam.sdk.NvsTimeline;
import com.meicam.sdk.NvsVideoClip;
import com.meicam.sdk.NvsVideoFx;
import com.meicam.sdk.NvsVideoResolution;
import com.meicam.sdk.NvsVideoTrack;
import java.util.Hashtable;
import java.util.Locale;

/* compiled from: HDRVideoTransformEngine.java */
/* loaded from: classes6.dex */
public final class wl9 {

    /* renamed from: a  reason: collision with root package name */
    public final eu9 f11741a;
    public NvsStreamingContext b;
    public NvsTimeline c;
    public NvsVideoTrack d;
    public NvsVideoClip e;
    public ok7 m;
    public long n;
    public int f = 0;
    public int g = 0;
    public int h = 0;
    public int i = 0;
    public ColorSpace j = yk4.j();
    public int k = 0;
    public int l = 0;
    public final a o = new a();

    /* compiled from: HDRVideoTransformEngine.java */
    /* loaded from: classes6.dex */
    public class a implements b.c {
        public a() {
        }
    }

    /* compiled from: HDRVideoTransformEngine.java */
    /* loaded from: classes6.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public final c f11743a;
        public final a b = new a();
        public final C0537b c = new C0537b();

        /* compiled from: HDRVideoTransformEngine.java */
        /* loaded from: classes6.dex */
        public class a implements NvsStreamingContext.CompileCallback {
            public a() {
            }

            @Override // com.meicam.sdk.NvsStreamingContext.CompileCallback
            public final void onCompileFailed(NvsTimeline nvsTimeline) {
                eu9 eu9;
                c cVar = b.this.f11743a;
                if (cVar != null) {
                    wl9 wl9 = wl9.this;
                    if (wl9.c == nvsTimeline && (eu9 = wl9.f11741a) != null) {
                        eu9.b(4);
                    }
                }
            }

            @Override // com.meicam.sdk.NvsStreamingContext.CompileCallback
            public final void onCompileFinished(NvsTimeline nvsTimeline) {
                eu9 eu9;
                c cVar = b.this.f11743a;
                if (cVar != null) {
                    wl9 wl9 = wl9.this;
                    if (wl9.c == nvsTimeline && (eu9 = wl9.f11741a) != null) {
                        eu9.b(1);
                    }
                }
            }

            @Override // com.meicam.sdk.NvsStreamingContext.CompileCallback
            public final void onCompileProgress(NvsTimeline nvsTimeline, int i) {
                eu9 eu9;
                c cVar = b.this.f11743a;
                if (cVar != null) {
                    wl9 wl9 = wl9.this;
                    if (wl9.c == nvsTimeline && (eu9 = wl9.f11741a) != null) {
                        eu9.a(i);
                    }
                }
            }
        }

        /* compiled from: HDRVideoTransformEngine.java */
        /* renamed from: com.oplus.aiunit.vision.wl9$b$b  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public class C0537b implements NvsStreamingContext.CompileCallback2 {
            public C0537b() {
            }

            @Override // com.meicam.sdk.NvsStreamingContext.CompileCallback2
            public final void onCompileCompleted(NvsTimeline nvsTimeline, boolean z) {
                eu9 eu9;
                int i;
                c cVar = b.this.f11743a;
                if (cVar != null) {
                    wl9 wl9 = wl9.this;
                    if (wl9.c == nvsTimeline && (eu9 = wl9.f11741a) != null) {
                        if (z) {
                            i = 3;
                        } else {
                            i = 2;
                        }
                        eu9.b(i);
                    }
                }
            }
        }

        /* compiled from: HDRVideoTransformEngine.java */
        /* loaded from: classes6.dex */
        public interface c {
        }

        public b(a aVar) {
            this.f11743a = aVar;
        }
    }

    public wl9(Context context, eu9 eu9) {
        int i;
        this.f11741a = eu9;
        if (bi8.f2380a) {
            i = 3;
        } else {
            i = 1;
        }
        NvsStreamingContext.setDebugLevel(i);
        NvsStreamingContext a2 = rpc.f9565a.a(context, "HDRVideoTransformEngine");
        this.b = a2;
        if (a2 == null) {
            kg8.o("HDRVideoTransformEngine", "HDRVideoTransformEngine mNvsContext is null.", null);
        }
    }

    public final void a(@Nullable f0e f0e, @Nullable float[] fArr) {
        if (!h01.c() || f0e == null || !com.oplus.gallery.foundation.hdrtransform.a.b()) {
            this.e.disableClipColorPrimariesConvert(true);
            return;
        }
        NvsVideoFx appendCustomFx = this.e.appendCustomFx(f0e);
        if (fArr != null) {
            appendCustomFx.setRegional(true);
            appendCustomFx.setRegion(fArr);
        }
        this.e.disableHDRTonemappingToSDR(true);
    }

    public final boolean b() {
        if (this.b == null) {
            kg8.o("HDRVideoTransformEngine", "initTimeLine error: NvsStreaming context isn't initialized or has been recycled", null);
            return false;
        }
        StringBuilder sb = new StringBuilder("initTimeLine after updateVideoResolution w:");
        sb.append(this.h);
        sb.append(", h:");
        ij8.b(sb, this.i, "HDRVideoTransformEngine", 3);
        NvsStreamingContext nvsStreamingContext = this.b;
        int i = this.h;
        int i2 = this.i;
        NvsVideoResolution nvsVideoResolution = new NvsVideoResolution();
        nvsVideoResolution.imageWidth = i;
        nvsVideoResolution.imageHeight = i2;
        nvsVideoResolution.imagePAR = new NvsRational(1, 1);
        nvsVideoResolution.bitDepth = 0;
        NvsRational nvsRational = new NvsRational(30, 1);
        NvsAudioResolution nvsAudioResolution = new NvsAudioResolution();
        nvsAudioResolution.sampleRate = 44100;
        nvsAudioResolution.channelCount = 2;
        NvsTimeline createTimeline = nvsStreamingContext.createTimeline(nvsVideoResolution, nvsRational, nvsAudioResolution);
        this.c = createTimeline;
        if (createTimeline == null) {
            kg8.o("HDRVideoTransformEngine", "initTimeLine error w:" + this.h + ", h:" + this.i + ", fps:30", null);
            return false;
        }
        this.d = createTimeline.appendVideoTrack();
        b bVar = new b(this.o);
        this.b.setCompileCallback(bVar.b);
        this.b.setCompileCallback2(bVar.c);
        return true;
    }

    public final boolean c(String str, ok7 ok7) {
        int i;
        int i2;
        NvsStreamingContext nvsStreamingContext = this.b;
        if (nvsStreamingContext == null) {
            return false;
        }
        this.m = ok7;
        NvsAVFileInfo aVFileInfo = nvsStreamingContext.getAVFileInfo(str);
        if (aVFileInfo == null) {
            return false;
        }
        int videoStreamColorPrimaries = aVFileInfo.getVideoStreamColorPrimaries(0);
        int videoStreamColorTranfer = aVFileInfo.getVideoStreamColorTranfer(0);
        if (videoStreamColorPrimaries == 2 && videoStreamColorTranfer == 2) {
            this.j = yk4.a();
        } else if (videoStreamColorPrimaries == 2 && videoStreamColorTranfer == 1) {
            this.j = yk4.b();
        } else if (videoStreamColorPrimaries == 3 && videoStreamColorTranfer == 0) {
            this.j = yk4.c();
        }
        this.k = aVFileInfo.getVideoStreamHDRType(0);
        this.l = aVFileInfo.getVideoStreamCodecType(0);
        NvsSize videoStreamDimension = aVFileInfo.getVideoStreamDimension(0);
        if (videoStreamDimension == null) {
            kg8.j(3, "HDRVideoTransformEngine", "initVideoFileInfo, getVideoStreamDimension failed");
            return false;
        }
        int videoStreamRotation = aVFileInfo.getVideoStreamRotation(0);
        if (videoStreamRotation == 1 || videoStreamRotation == 3) {
            this.f = videoStreamDimension.height;
            this.g = videoStreamDimension.width;
        } else {
            this.f = videoStreamDimension.width;
            this.g = videoStreamDimension.height;
        }
        if (ok7 == null || (i = ok7.b) <= 0 || (i2 = ok7.c) <= 0) {
            this.h = this.f;
            this.i = this.g;
        } else {
            this.h = i;
            this.i = i2;
        }
        int i3 = this.h;
        int i4 = this.i;
        int i5 = i3 % 4;
        if (i5 != 0) {
            i3 -= i5;
            hx2.b("updateVideoResolution, need change videoWidth:", i3, "HDRVideoTransformEngine");
        }
        int i6 = i4 % 2;
        if (i6 != 0) {
            i4 -= i6;
            hx2.b("updateVideoResolution, need change mVideoHeight:", i4, "HDRVideoTransformEngine");
        }
        Size size = new Size(i3, i4);
        this.h = size.getWidth();
        this.i = size.getHeight();
        this.n = aVFileInfo.getDataRate();
        StringBuilder sb = new StringBuilder("initVideoFileInfo(), mVideoWidth:");
        sb.append(this.h);
        sb.append(", mVideoHeight:");
        u61.b(sb, this.i, ", rotation:", videoStreamRotation, ", hdrType:");
        sb.append(this.k);
        sb.append("codecType:");
        sb.append(this.l);
        sb.append(", avFileType:");
        sb.append(aVFileInfo.getAVFileType());
        sb.append(", mBitRate:");
        sb.append(this.n);
        kg8.b("HDRVideoTransformEngine", 3, sb.toString());
        return true;
    }

    public final void d() {
        if (this.b != null) {
            im7 im7 = new im7(this, 2);
            if (Looper.myLooper() == Looper.getMainLooper()) {
                im7.run();
            } else {
                new Handler(Looper.getMainLooper()).post(im7);
            }
        }
    }

    public final boolean e(long j, String str) {
        return f(str, j, new Hashtable<>(), this.i, false);
    }

    public final boolean f(String str, long j, Hashtable<String, Object> hashtable, int i, boolean z) {
        NvsStreamingContext nvsStreamingContext = this.b;
        if (nvsStreamingContext == null) {
            kg8.I("HDRVideoTransformEngine", "saveVideo: NvsStreaming context isn't initialized or has been recycled");
            return false;
        }
        Hashtable<String, Object> hashtable2 = new Hashtable<>();
        if (z) {
            hashtable2.put("bitrate", Long.valueOf(yqd.a(new Size(this.h, this.i), (float) this.c.getVideoFps().num, Long.valueOf(this.n))));
        }
        hashtable2.put("creation time", uam.h(j));
        ok7 ok7 = this.m;
        if (ok7 != null) {
            String str2 = ok7.d;
            if (str2 != null) {
                hashtable.put(NvsStreamingContext.COMPILE_OPPO_SPACIAL_DATA, str2);
            }
            Long l = this.m.e;
            if (l != null) {
                hashtable.put("bitrate", l);
            }
            if (Float.compare(this.m.f, 0.0f) != 0) {
                hashtable.put(NvsStreamingContext.COMPILE_FPS, new NvsRational(Math.round(this.m.f), 1));
            }
        }
        if (hashtable != null) {
            hashtable2.putAll(hashtable);
        }
        nvsStreamingContext.setCompileConfigurations(hashtable2);
        StringBuilder sb = new StringBuilder("saveTransformVideo mVideoHeight:");
        sb.append(i);
        sb.append(" mediaPath:");
        que que = que.b;
        sb.append(que.a(str));
        kg8.b("HDRVideoTransformEngine", 3, sb.toString());
        nvsStreamingContext.setCustomCompileVideoHeight(i);
        NvsTimeline nvsTimeline = this.c;
        boolean compileTimeline = nvsStreamingContext.compileTimeline(nvsTimeline, 0, nvsTimeline.getDuration(), str, 256, 2, 2304);
        nvsStreamingContext.setCompileConfigurations(null);
        Locale locale = Locale.ENGLISH;
        kg8.d("HDRVideoTransformEngine", String.format(locale, "saveVideo path:" + que.a(str) + " : success ? %s", Boolean.valueOf(compileTimeline)));
        return compileTimeline;
    }
}
