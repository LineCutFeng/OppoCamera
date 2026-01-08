package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.Rational;
import com.meicam.sdk.NvsStreamingContext;
import com.meicam.sdk.NvsTimeline;
import com.meicam.sdk.NvsVideoClip;
import com.meicam.sdk.NvsVideoTrack;
import com.oplus.gallery.business_lib.videoedit.VideoEditSpecHelper;
import com.oplus.gallery.business_lib.videoedit.b;
import com.oplus.gallery.business_lib.videoedit.j;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MeicamVideoClip.java */
/* loaded from: classes11.dex */
public final class arc {

    /* renamed from: a  reason: collision with root package name */
    public final NvsStreamingContext f2043a;
    public final frc b;
    public NvsTimeline c;
    public NvsVideoTrack d;
    public NvsTimeline.PlaybackRateControlRegion[] e;
    public float[] i;
    public float[] j;
    public long l;
    public Rational t;
    public int u;
    public final ArrayList f = new ArrayList();
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public float k = 1.0f;
    public long m = -1;
    public long n = -1;
    public int o = 0;
    public int p = 0;
    public long q = 0;
    public int r = 0;
    public boolean s = false;

    /* compiled from: MeicamVideoClip.java */
    /* loaded from: classes11.dex */
    public class a {

        /* renamed from: a  reason: collision with root package name */
        public final long f2044a;
        public final long b;
        public final boolean c;

        public a(long j, long j2, boolean z) {
            this.f2044a = j;
            this.b = j2;
            this.c = z;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("TrimInfo{trimIn=");
            sb.append(this.f2044a);
            sb.append(", trimOut=");
            sb.append(this.b);
            sb.append(", changeSpeed=");
            return lg2.c(sb, this.c, '}');
        }
    }

    public arc(frc frc, NvsStreamingContext nvsStreamingContext) {
        this.b = frc;
        this.f2043a = nvsStreamingContext;
        VideoEditSpecHelper.EngineType engineType = VideoEditSpecHelper.EngineType.Meicam;
        Intrinsics.checkNotNullParameter(engineType, "engineType");
        if (j.f13724a[engineType.ordinal()] == 1) {
            new b();
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final boolean a(String str, String str2, long j, int i, long[] jArr, boolean z, boolean z2) {
        boolean z3;
        int i2;
        boolean z4;
        long[] jArr2;
        String str3;
        int i3;
        NvsVideoTrack nvsVideoTrack;
        NvsVideoTrack nvsVideoTrack2;
        NvsTimeline.PlaybackRateControlRegion[] playbackRateControlRegionArr;
        int i4;
        int i5;
        int i6;
        int i7;
        NvsStreamingContext nvsStreamingContext = this.f2043a;
        if (z2) {
            nvsStreamingContext.setMediaCodecVideoDecodingOperatingRate(str, i);
            kg8.e("MeicamVideoClip", "addSlowMotionVideoClip.setOperatingRate, operatingRate = " + i + ", uri = " + str, null);
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        frc frc = this.b;
        if (isEmpty || TextUtils.isEmpty(str2)) {
            z3 = false;
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            NvsVideoTrack nvsVideoTrack3 = this.d;
            z3 = (nvsVideoTrack3 == null || nvsVideoTrack3.appendClip(tad.b(str2)) == null) ? false : true;
            if (z3) {
                frc.f();
            }
            this.f.add(str);
            if (!TextUtils.isEmpty(str2)) {
                this.g.add(tad.b(str2));
            }
            if (j >= 0) {
                this.h.add(Long.valueOf(j));
            }
            xn.c(currentTimeMillis, new StringBuilder("addVideoClip() time cost:"), "MeicamVideoClip", null);
        }
        if (!z3) {
            return false;
        }
        long d = frc.d();
        this.l = d;
        this.s = z2;
        if (!z2) {
            jArr2 = jArr;
            i2 = jArr2.length / 2;
            z4 = z;
        } else {
            jArr2 = new long[2];
            z4 = true;
            i2 = 0;
        }
        if (!z4) {
            this.i = new float[jArr2.length];
            this.j = new float[jArr2.length];
            int i8 = 0;
            while (true) {
                float[] fArr = this.i;
                if (i8 >= fArr.length) {
                    break;
                }
                float f = ((float) jArr2[i8]) / ((float) this.l);
                fArr[i8] = f;
                this.j[i8] = f;
                i8++;
            }
        } else {
            jArr2[0] = 0;
            jArr2[1] = d;
            this.i = new float[]{0.0f, 1.0f};
            this.j = new float[]{0.0f, 1.0f};
            i2 = 1;
        }
        NvsTimeline.PlaybackRateControlRegion[] playbackRateControlRegionArr2 = new NvsTimeline.PlaybackRateControlRegion[i2];
        this.e = playbackRateControlRegionArr2;
        if (this.s) {
            this.k = ((float) i) / ((float) 30);
        } else {
            this.k = ((float) 30) / ((float) i);
        }
        if (i2 == 1) {
            playbackRateControlRegionArr2[0] = new NvsTimeline.PlaybackRateControlRegion();
            NvsTimeline.PlaybackRateControlRegion playbackRateControlRegion = this.e[0];
            playbackRateControlRegion.startTime = jArr2[0] * 1000;
            playbackRateControlRegion.endTime = jArr2[1] * 1000;
            playbackRateControlRegion.audioGain = 0.0f;
            playbackRateControlRegion.playbackRate = this.k;
        } else if (i2 == 2) {
            playbackRateControlRegionArr2[0] = new NvsTimeline.PlaybackRateControlRegion();
            NvsTimeline.PlaybackRateControlRegion[] playbackRateControlRegionArr3 = this.e;
            NvsTimeline.PlaybackRateControlRegion playbackRateControlRegion2 = playbackRateControlRegionArr3[0];
            playbackRateControlRegion2.startTime = jArr2[0] * 1000;
            playbackRateControlRegion2.endTime = jArr2[1] * 1000;
            playbackRateControlRegion2.audioGain = 0.0f;
            playbackRateControlRegion2.playbackRate = this.k;
            playbackRateControlRegionArr3[1] = new NvsTimeline.PlaybackRateControlRegion();
            NvsTimeline.PlaybackRateControlRegion playbackRateControlRegion3 = this.e[1];
            playbackRateControlRegion3.startTime = jArr2[2] * 1000;
            playbackRateControlRegion3.endTime = jArr2[3] * 1000;
            playbackRateControlRegion3.audioGain = 0.0f;
            playbackRateControlRegion3.playbackRate = this.k;
        }
        if (this.s) {
            NvsTimeline nvsTimeline = this.c;
            NvsTimeline.PlaybackRateControlRegion[] playbackRateControlRegionArr4 = this.e;
            NvsTimeline.PlaybackRateControlRegion[] playbackRateControlRegionArr5 = new NvsTimeline.PlaybackRateControlRegion[2];
            if (playbackRateControlRegionArr4 != null && playbackRateControlRegionArr4.length == 1) {
                kg8.e("MeicamVideoClip", "getHfrSlowMotionRegion() mSlowSpeed = " + this.k + ", startTime = " + playbackRateControlRegionArr4[0].startTime + ", endTime = " + playbackRateControlRegionArr4[0].endTime, null);
                NvsTimeline.PlaybackRateControlRegion playbackRateControlRegion4 = new NvsTimeline.PlaybackRateControlRegion();
                playbackRateControlRegionArr5[0] = playbackRateControlRegion4;
                playbackRateControlRegion4.startTime = 0;
                playbackRateControlRegion4.endTime = playbackRateControlRegionArr4[0].startTime;
                playbackRateControlRegion4.playbackRate = this.k;
                playbackRateControlRegion4.audioGain = 0.0f;
                NvsTimeline.PlaybackRateControlRegion playbackRateControlRegion5 = new NvsTimeline.PlaybackRateControlRegion();
                playbackRateControlRegionArr5[1] = playbackRateControlRegion5;
                playbackRateControlRegion5.startTime = playbackRateControlRegionArr4[0].endTime;
                playbackRateControlRegion5.endTime = this.l * 1000;
                playbackRateControlRegion5.playbackRate = this.k;
                playbackRateControlRegion5.audioGain = 0.0f;
            }
            nvsTimeline.setPlaybackRateControl(playbackRateControlRegionArr5);
        } else {
            this.c.setPlaybackRateControl(this.e);
        }
        if (!z2) {
            nvsStreamingContext.stop();
            long j2 = this.q / 1000;
            NvsVideoTrack nvsVideoTrack4 = this.d;
            if (nvsVideoTrack4 == null) {
                kg8.e("MeicamVideoClip", "trimVideo, mVideoTrack is null.", null);
            } else {
                NvsVideoClip clipByIndex = nvsVideoTrack4.getClipByIndex(0);
                if (clipByIndex == null) {
                    kg8.e("MeicamVideoClip", "trimVideo, clip is null.", null);
                } else {
                    kg8.e("MeicamVideoClip", "trimVideo(), trimIn:0 trimOut:" + j2, null);
                    long currentTimeMillis2 = System.currentTimeMillis();
                    this.m = -1;
                    this.n = -1;
                    NvsTimeline.PlaybackRateControlRegion[] playbackRateControlRegionArr6 = this.e;
                    if (playbackRateControlRegionArr6 == null || playbackRateControlRegionArr6.length <= 0) {
                        str3 = ", uri = ";
                        i3 = i2;
                        clipByIndex.changeTrimInPoint(0, true);
                        clipByIndex.changeTrimOutPoint(j2 * 1000, true);
                        this.m = clipByIndex.getTrimIn() / 1000;
                        this.n = clipByIndex.getTrimOut() / 1000;
                    } else if (this.c == null) {
                        kg8.e("MeicamVideoClip", "trimVideo, mTimeline is null.", null);
                    } else {
                        String filePath = clipByIndex.getFilePath();
                        if (TextUtils.isEmpty(filePath)) {
                            kg8.e("MeicamVideoClip", "trimVideo, path is null.", null);
                        } else {
                            NvsTimeline.PlaybackRateControlRegion[] playbackRateControlRegionArr7 = this.e;
                            if (playbackRateControlRegionArr7.length == 1) {
                                long j3 = j2 * 1000;
                                NvsTimeline.PlaybackRateControlRegion playbackRateControlRegion6 = playbackRateControlRegionArr7[0];
                                long j4 = playbackRateControlRegion6.startTime;
                                long j5 = playbackRateControlRegion6.endTime;
                                int i9 = (j3 > j4 ? 1 : (j3 == j4 ? 0 : -1));
                                if (i9 <= 0 || 0 >= j5) {
                                    b(new a[]{new a(0, j3, this.s)}, filePath);
                                } else {
                                    int i10 = (0 > j4 ? 1 : (0 == j4 ? 0 : -1));
                                    if (i10 >= 0 && j3 <= j5) {
                                        b(new a[]{new a(0, j3, !this.s)}, filePath);
                                    } else if (i10 <= 0 && i9 >= 0 && j3 <= j5) {
                                        boolean z5 = this.s;
                                        b(new a[]{new a(0, j4, z5), new a(j4, j3, !z5)}, filePath);
                                    } else if (i10 >= 0 && i7 <= 0 && j3 >= j5) {
                                        boolean z6 = this.s;
                                        b(new a[]{new a(0, j5, !z6), new a(j5, j3, z6)}, filePath);
                                    } else if (i10 <= 0 && j3 >= j5) {
                                        boolean z7 = this.s;
                                        b(new a[]{new a(0, j4, z7), new a(j4, j5, !z7), new a(j5, j3, z7)}, filePath);
                                    }
                                }
                            } else if (playbackRateControlRegionArr7.length == 2) {
                                long j6 = j2 * 1000;
                                NvsTimeline.PlaybackRateControlRegion playbackRateControlRegion7 = playbackRateControlRegionArr7[0];
                                long j7 = playbackRateControlRegion7.startTime;
                                long j8 = playbackRateControlRegion7.endTime;
                                NvsTimeline.PlaybackRateControlRegion playbackRateControlRegion8 = playbackRateControlRegionArr7[1];
                                long j9 = playbackRateControlRegion8.startTime;
                                i3 = i2;
                                long j10 = playbackRateControlRegion8.endTime;
                                int i11 = (j6 > j7 ? 1 : (j6 == j7 ? 0 : -1));
                                if (i11 <= 0 || ((0 >= j8 && j6 <= j9) || 0 >= j10)) {
                                    str3 = ", uri = ";
                                    b(new a[]{new a(0, j6, false)}, filePath);
                                } else {
                                    int i12 = (0 > j7 ? 1 : (0 == j7 ? 0 : -1));
                                    if ((i12 >= 0 && j6 <= j8) || (0 >= j9 && j6 <= j10)) {
                                        b(new a[]{new a(0, j6, true)}, filePath);
                                    } else if (i12 <= 0 && i11 >= 0 && j6 <= j8) {
                                        b(new a[]{new a(0, j7, false), new a(j7, j6, true)}, filePath);
                                    } else if (i4 >= 0 && i6 <= 0 && j6 >= j9 && j6 <= j10) {
                                        b(new a[]{new a(0, j9, false), new a(j9, j6, true)}, filePath);
                                    } else if (i12 >= 0 && i4 <= 0 && j6 >= j8 && j6 <= j9) {
                                        b(new a[]{new a(0, j8, true), new a(j8, j6, false)}, filePath);
                                    } else if (i6 >= 0 && i5 <= 0 && j6 >= j10) {
                                        b(new a[]{new a(0, j10, true), new a(j10, j6, false)}, filePath);
                                    } else if (i12 <= 0 && j6 >= j8 && j6 <= j9) {
                                        b(new a[]{new a(0, j7, false), new a(j7, j8, true), new a(j8, j6, false)}, filePath);
                                    } else if (i4 >= 0 && i6 <= 0 && j6 >= j10) {
                                        b(new a[]{new a(0, j9, false), new a(j9, j10, true), new a(j10, j6, false)}, filePath);
                                    } else if (i12 >= 0 && i4 <= 0 && j6 >= j9 && j6 <= j10) {
                                        b(new a[]{new a(0, j8, true), new a(j8, j9, false), new a(j9, j6, true)}, filePath);
                                    } else if (i12 >= 0 && i4 <= 0 && j6 >= j10) {
                                        b(new a[]{new a(0, j8, true), new a(j8, j9, false), new a(j9, j10, true), new a(j10, j6, false)}, filePath);
                                    } else if (i12 > 0 || j6 < j10) {
                                        str3 = ", uri = ";
                                        if (i12 <= 0 && j6 >= j9 && j6 <= j10) {
                                            b(new a[]{new a(0, j7, false), new a(j7, j8, true), new a(j8, j9, false), new a(j9, j6, true)}, filePath);
                                        }
                                    } else {
                                        str3 = ", uri = ";
                                        b(new a[]{new a(0, j7, false), new a(j7, j8, true), new a(j8, j9, false), new a(j9, j10, true), new a(j10, j6, false)}, filePath);
                                    }
                                    str3 = ", uri = ";
                                }
                                nvsVideoTrack = this.d;
                                if (nvsVideoTrack != null || nvsVideoTrack.getClipCount() <= 0) {
                                    kg8.K("MeicamVideoClip", "cleanBuiltinTransition mVideoTrack is null or count is 0.", null);
                                } else {
                                    String str4 = null;
                                    kg8.e("MeicamVideoClip", "cleanBuiltinTransition, getClipCount = " + this.d.getClipCount(), null);
                                    int i13 = 0;
                                    while (i13 < this.d.getClipCount()) {
                                        try {
                                            this.d.setBuiltinTransition(i13, str4);
                                            i13++;
                                            str4 = null;
                                        } catch (Exception e) {
                                            kg8.o("MeicamVideoClip", "cleanBuiltinTransition error:", e);
                                        }
                                    }
                                }
                                nvsVideoTrack2 = this.d;
                                if (nvsVideoTrack2 != null || nvsVideoTrack2.getClipCount() <= 0) {
                                    kg8.K("MeicamVideoClip", "cleanSlowMotionMusic mVideoTrack is null or count is 0.", null);
                                    playbackRateControlRegionArr = null;
                                } else {
                                    kg8.e("MeicamVideoClip", "cleanSlowMotionMusic, getClipCount = " + this.d.getClipCount(), null);
                                    for (int i14 = 0; i14 < this.d.getClipCount(); i14++) {
                                        try {
                                            NvsVideoClip clipByIndex2 = this.d.getClipByIndex(i14);
                                            if (!(clipByIndex2 == null || Float.compare((float) clipByIndex2.getSpeed(), 1.0f) == 0)) {
                                                kg8.e("MeicamVideoClip", "cleanSlowMotionMusic, getSpeed = " + clipByIndex2.getSpeed() + ", getInPoint = " + clipByIndex2.getInPoint() + ", getOutPoint = " + clipByIndex2.getOutPoint(), null);
                                                frc.f4253a.b.removeRange(clipByIndex2.getInPoint(), clipByIndex2.getOutPoint(), true);
                                            }
                                        } catch (Exception e2) {
                                            kg8.o("MeicamVideoClip", "cleanSlowMotionMusic error:", e2);
                                        }
                                    }
                                    playbackRateControlRegionArr = null;
                                }
                                this.c.setPlaybackRateControl(playbackRateControlRegionArr);
                            }
                            str3 = ", uri = ";
                            i3 = i2;
                            nvsVideoTrack = this.d;
                            if (nvsVideoTrack != null) {
                            }
                            kg8.K("MeicamVideoClip", "cleanBuiltinTransition mVideoTrack is null or count is 0.", null);
                            nvsVideoTrack2 = this.d;
                            if (nvsVideoTrack2 != null) {
                            }
                            kg8.K("MeicamVideoClip", "cleanSlowMotionMusic mVideoTrack is null or count is 0.", null);
                            playbackRateControlRegionArr = null;
                            this.c.setPlaybackRateControl(playbackRateControlRegionArr);
                        }
                    }
                    StringBuilder sb = new StringBuilder("trimVideo, cost time = ");
                    edo.a(currentTimeMillis2, sb, ", clipCount = ");
                    sb.append(this.d.getClipCount());
                    sb.append(", getTotalTime = ");
                    sb.append(frc.d());
                    kg8.e("MeicamVideoClip", sb.toString(), null);
                    kg8.e("MeicamVideoClip", "addSlowMotionVideoClip, isHfrSlowMotion = " + this.s + ", slowSpeed = " + this.k + ", regionSize = " + i3 + ", playFps = 30, slowFps = " + i + str3 + str, null);
                    return true;
                }
            }
        }
        str3 = ", uri = ";
        i3 = i2;
        kg8.e("MeicamVideoClip", "addSlowMotionVideoClip, isHfrSlowMotion = " + this.s + ", slowSpeed = " + this.k + ", regionSize = " + i3 + ", playFps = 30, slowFps = " + i + str3 + str, null);
        return true;
    }

    public final void b(a[] aVarArr, String str) {
        this.d.removeAllClips();
        long j = Long.MAX_VALUE;
        long j2 = 0;
        for (int i = 0; i < aVarArr.length; i++) {
            a aVar = aVarArr[i];
            long j3 = aVar.f2044a;
            long j4 = aVar.b;
            if (j3 < j4) {
                NvsVideoClip appendClip = this.d.appendClip(str, j3, j4);
                appendClip.changeTrimInPoint(j3, true);
                appendClip.changeTrimOutPoint(j4, true);
                if (aVar.c) {
                    appendClip.changeSpeed((double) this.k);
                    appendClip.setVolumeGain(0.0f, 0.0f);
                }
                j = Math.min(j, j3);
                j2 = Math.max(j2, j4);
            }
            StringBuilder a2 = be8.a("trimVideoFifthClip, trimInfo[ ", i, " ] = ");
            a2.append(aVarArr[i]);
            kg8.e("MeicamVideoClip", a2.toString(), null);
        }
        this.m = j / 1000;
        this.n = j2 / 1000;
        kg8.e("MeicamVideoClip", "trimVideoFifthClip, slowSpeed = " + this.k + ", trimStartTime = " + this.m + ", trimEndTime = " + this.n + ", clipCount = " + this.d.getClipCount() + ", getTotalTime = " + this.b.d(), null);
    }
}
