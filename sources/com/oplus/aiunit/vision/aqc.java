package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.ColorSpace;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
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
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* compiled from: MeicamExportVideoEngine.kt */
/* loaded from: classes6.dex */
public final class aqc implements z9a {

    /* renamed from: a  reason: collision with root package name */
    public final z1a f2027a;
    public final boolean b;
    public NvsStreamingContext c;
    public NvsTimeline d;
    public NvsVideoTrack e;
    public NvsVideoClip f;
    public y9a g;
    public final a h = new a(this);
    public final zpc i = new zpc(this);
    public Integer j;
    public Integer k;
    public NvsVideoFx l;
    public NvsAVFileInfo m;
    public Integer n;
    public Integer o;
    public Integer p;

    /* compiled from: MeicamExportVideoEngine.kt */
    /* loaded from: classes6.dex */
    public static final class a implements NvsStreamingContext.CompileCallback {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ aqc f2028a;

        public a(aqc aqc) {
            this.f2028a = aqc;
        }

        @Override // com.meicam.sdk.NvsStreamingContext.CompileCallback
        public final void onCompileFailed(NvsTimeline nvsTimeline) {
            y9a y9a;
            Intrinsics.checkNotNullParameter(nvsTimeline, "timeline");
            aqc aqc = this.f2028a;
            if (aqc.d == nvsTimeline && (y9a = aqc.g) != null) {
                y9a.a();
            }
        }

        @Override // com.meicam.sdk.NvsStreamingContext.CompileCallback
        public final void onCompileFinished(NvsTimeline nvsTimeline) {
            Intrinsics.checkNotNullParameter(nvsTimeline, "timeline");
            NvsTimeline nvsTimeline2 = this.f2028a.d;
        }

        @Override // com.meicam.sdk.NvsStreamingContext.CompileCallback
        public final void onCompileProgress(NvsTimeline nvsTimeline, int i) {
            y9a y9a;
            Intrinsics.checkNotNullParameter(nvsTimeline, "timeline");
            aqc aqc = this.f2028a;
            if (aqc.d == nvsTimeline && (y9a = aqc.g) != null) {
                y9a.onProgress(i);
            }
        }
    }

    /* compiled from: MeicamExportVideoEngine.kt */
    /* loaded from: classes6.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Rect $rect;
        final /* synthetic */ int $targetBottom;
        final /* synthetic */ int $targetLeft;
        final /* synthetic */ int $targetRight;
        final /* synthetic */ int $targetTop;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Rect rect, int i, int i2, int i3, int i4) {
            super(0);
            this.$rect = rect;
            this.$targetLeft = i;
            this.$targetTop = i2;
            this.$targetRight = i3;
            this.$targetBottom = i4;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[cropVideo] " + this.$rect + " -> " + new Rect(this.$targetLeft, this.$targetTop, this.$targetRight, this.$targetBottom);
        }
    }

    /* compiled from: MeicamExportVideoEngine.kt */
    /* loaded from: classes6.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[initEngine] ignore, for nvsTimeLine already exist.";
        }
    }

    /* compiled from: MeicamExportVideoEngine.kt */
    /* loaded from: classes6.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[initEngine] nvsContext create failed.";
        }
    }

    /* compiled from: MeicamExportVideoEngine.kt */
    /* loaded from: classes6.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.ObjectRef<fin> $localSpec;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Ref.ObjectRef<fin> objectRef) {
            super(0);
            this.$localSpec = objectRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "initEngine videoFps=" + this.$localSpec.element.c;
        }
    }

    /* compiled from: MeicamExportVideoEngine.kt */
    /* loaded from: classes6.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ aqc this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(aqc aqc) {
            super(0);
            this.this$0 = aqc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "initEngine colorPrimaries:" + this.this$0.o + " colorTranser:" + this.this$0.p;
        }
    }

    /* compiled from: MeicamExportVideoEngine.kt */
    /* loaded from: classes6.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ ok7 $options;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(ok7 ok7) {
            super(0);
            this.$options = ok7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "saveVideo start options=" + this.$options;
        }
    }

    /* compiled from: MeicamExportVideoEngine.kt */
    /* loaded from: classes6.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[saveVideo] failed, for origin height is smaller than export height.";
        }
    }

    /* compiled from: MeicamExportVideoEngine.kt */
    /* loaded from: classes6.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[saveVideo] videoClip is null!";
        }
    }

    /* compiled from: MeicamExportVideoEngine.kt */
    /* loaded from: classes6.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[saveVideo] failed, for nvsContext is null.";
        }
    }

    /* compiled from: MeicamExportVideoEngine.kt */
    /* loaded from: classes6.dex */
    public static final class k extends Lambda implements Function0<String> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[saveVideo] failed, for timeline is null.";
        }
    }

    public aqc(Context context, z1a z1a, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        this.f2027a = z1a;
        this.b = z;
        rpc rpc = rpc.f9565a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.c = rpc.a(applicationContext, "MeicamExportVideoEngine");
    }

    public static ColorSpace a(Integer num, Integer num2) {
        ColorSpace colorSpace;
        if (num != null && num.intValue() == 2 && num2 != null && num2.intValue() == 2) {
            colorSpace = yk4.a();
        } else if (num != null && num.intValue() == 2 && num2 != null && num2.intValue() == 1) {
            colorSpace = yk4.b();
        } else if (num != null && num.intValue() == 3 && num2 != null && num2.intValue() == 0) {
            colorSpace = yk4.c();
        } else {
            colorSpace = null;
        }
        if (colorSpace == null) {
            return yk4.j();
        }
        return colorSpace;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:102:0x01a8, code lost:
        if (r6 != 3) goto L_0x01c6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x01c1, code lost:
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6, com.oplus.aiunit.vision.yk4.c()) != false) goto L_0x01c3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x01c3, code lost:
        r6 = "display p3";
     */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0105  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x015b  */
    @Override // com.oplus.aiunit.vision.z9a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int M2(java.lang.String r17, com.oplus.aiunit.vision.ok7 r18, boolean r19) {
        /*
        // Method dump skipped, instructions count: 606
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.aqc.M2(java.lang.String, com.oplus.aiunit.vision.ok7, boolean):int");
    }

    /* JADX DEBUG: Multi-variable search result rejected for r14v0, resolved type: com.oplus.aiunit.vision.fin */
    /* JADX DEBUG: Multi-variable search result rejected for r9v11, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r9v18, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r9v19, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v26, types: [T, com.oplus.aiunit.vision.fin] */
    @Override // com.oplus.aiunit.vision.z9a
    public final boolean a2(Context context, Uri uri, long j2, long j3, fin fin) {
        NvsTimeline nvsTimeline;
        NvsVideoTrack nvsVideoTrack;
        Integer num;
        NvsVideoResolution videoRes;
        NvsVideoResolution videoRes2;
        NvsAVFileInfo aVFileInfo;
        NvsSize videoStreamDimension;
        T t;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(fin, "videoSpec");
        int i2 = 0;
        if (this.d != null) {
            kg8.c("MeicamExportVideoEngine", 3, c.INSTANCE);
            return false;
        }
        Integer num2 = null;
        if (this.c == null) {
            kg8.s("MeicamExportVideoEngine", 3, null, d.INSTANCE, 4);
            return false;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = fin;
        NvsStreamingContext nvsStreamingContext = this.c;
        if (!(nvsStreamingContext == null || (aVFileInfo = nvsStreamingContext.getAVFileInfo(xpc.b(uri, j2, j3), 1)) == null)) {
            this.m = aVFileInfo;
            this.o = Integer.valueOf(aVFileInfo.getVideoStreamColorPrimaries(0));
            this.p = Integer.valueOf(aVFileInfo.getVideoStreamColorTranfer(0));
            NvsRational videoStreamFrameRate = aVFileInfo.getVideoStreamFrameRate(0);
            if (videoStreamFrameRate != null) {
                Intrinsics.checkNotNull(videoStreamFrameRate);
                objectRef.element = fin.a((fin) objectRef.element, 0, 0, RangesKt.coerceAtLeast(((float) videoStreamFrameRate.num) / ((float) videoStreamFrameRate.den), 30.0f), 11);
                kg8.c("MeicamExportVideoEngine", 3, new e(objectRef));
            }
            if ((fin.f4158a == -1 || fin.b == -1) && (videoStreamDimension = aVFileInfo.getVideoStreamDimension(0)) != null) {
                Intrinsics.checkNotNull(videoStreamDimension);
                int videoStreamRotation = aVFileInfo.getVideoStreamRotation(0);
                if (videoStreamRotation == 1 || videoStreamRotation == 3) {
                    t = fin.a((fin) objectRef.element, videoStreamDimension.height, videoStreamDimension.width, 0.0f, 12);
                } else {
                    t = fin.a((fin) objectRef.element, videoStreamDimension.width, videoStreamDimension.height, 0.0f, 12);
                }
                objectRef.element = t;
            }
        }
        kg8.c("MeicamExportVideoEngine", 3, new f(this));
        NvsStreamingContext nvsStreamingContext2 = this.c;
        if (nvsStreamingContext2 != null) {
            fin fin2 = (fin) objectRef.element;
            Integer num3 = this.o;
            Integer num4 = this.p;
            NvsVideoResolution nvsVideoResolution = new NvsVideoResolution();
            int i3 = fin2.f4158a;
            int i4 = i3 % 4;
            if (i4 != 0) {
                mq.b("[updateVideoResolution] need change videoWidth:", i3, "MeicamExportVideoEngine", 3);
                i3 -= i4;
            }
            int i5 = fin2.b;
            int i6 = i5 % 2;
            if (i6 != 0) {
                mq.b("[updateVideoResolution] need change mVideoHeight:", i5, "MeicamExportVideoEngine", 3);
                i5 -= i6;
            }
            int[] iArr = {i3, i5};
            int i7 = iArr[0];
            int i8 = iArr[1];
            nvsVideoResolution.imageWidth = i7;
            nvsVideoResolution.imageHeight = i8;
            nvsVideoResolution.imagePAR = new NvsRational(1, 1);
            if (yk4.l(a(num3, num4))) {
                i2 = 2;
            }
            nvsVideoResolution.bitDepth = i2;
            NvsRational nvsRational = new NvsRational(MathKt.roundToInt(((fin) objectRef.element).c), 1);
            NvsAudioResolution nvsAudioResolution = new NvsAudioResolution();
            nvsAudioResolution.sampleRate = 44100;
            nvsAudioResolution.channelCount = 2;
            nvsTimeline = nvsStreamingContext2.createTimeline(nvsVideoResolution, nvsRational, nvsAudioResolution);
        } else {
            nvsTimeline = null;
        }
        if (nvsTimeline != null) {
            nvsVideoTrack = nvsTimeline.appendVideoTrack();
        } else {
            nvsVideoTrack = null;
        }
        this.e = nvsVideoTrack;
        this.d = nvsTimeline;
        NvsStreamingContext nvsStreamingContext3 = this.c;
        if (nvsStreamingContext3 != null) {
            nvsStreamingContext3.setCompileCallback(this.h);
        }
        NvsStreamingContext nvsStreamingContext4 = this.c;
        if (nvsStreamingContext4 != null) {
            nvsStreamingContext4.setCompileCallback2(this.i);
        }
        NvsTimeline nvsTimeline2 = this.d;
        if (nvsTimeline2 == null || (videoRes2 = nvsTimeline2.getVideoRes()) == null) {
            num = null;
        } else {
            num = Integer.valueOf(videoRes2.imageWidth);
        }
        this.j = num;
        NvsTimeline nvsTimeline3 = this.d;
        if (!(nvsTimeline3 == null || (videoRes = nvsTimeline3.getVideoRes()) == null)) {
            num2 = Integer.valueOf(videoRes.imageHeight);
        }
        this.k = num2;
        return true;
    }

    public final boolean c(int i2) {
        String str;
        if (i2 == 1) {
            str = "is_support_hdr10_encode";
        } else if (i2 == 2) {
            str = "is_support_hlg_encode";
        } else if (i2 == 3) {
            str = "is_support_hdr10plus_encode";
        } else if (i2 != 4) {
            return false;
        } else {
            str = "is_support_dolby_encode";
        }
        h7a h7a = (h7a) this.f2027a.c(h7a.class);
        if (h7a == null) {
            return false;
        }
        try {
            Boolean l6 = h7a.l6(str, false);
            th = null;
            if (l6 != null) {
                return l6.booleanValue();
            }
            return false;
        } catch (Throwable th) {
            try {
                throw th;
            } finally {
                AutoCloseableKt.closeFinally(h7a, th);
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        NvsStreamingContext nvsStreamingContext = this.c;
        if (nvsStreamingContext != null) {
            if (nvsStreamingContext != null) {
                nvsStreamingContext.stop(1);
            }
            NvsStreamingContext nvsStreamingContext2 = this.c;
            if (nvsStreamingContext2 != null) {
                nvsStreamingContext2.removeTimeline(this.d);
            }
            NvsStreamingContext nvsStreamingContext3 = this.c;
            if (nvsStreamingContext3 != null) {
                nvsStreamingContext3.clearCachedResources(false);
            }
            this.c = null;
            rpc.f9565a.b("MeicamExportVideoEngine");
        }
        if (this.g != null) {
            this.g = null;
        }
    }

    @Override // com.oplus.aiunit.vision.z9a
    public final void d1(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        if (rect.isEmpty()) {
            kg8.l("MeicamExportVideoEngine", 3, "[cropVideo] given rect is not valid, " + rect, null);
            return;
        }
        NvsTimeline nvsTimeline = this.d;
        if (nvsTimeline == null) {
            kg8.l("MeicamExportVideoEngine", 3, "[cropVideo] nvsTimeLine is not initialized before calling cropVideo()!", null);
            return;
        }
        NvsVideoClip nvsVideoClip = this.f;
        if (nvsVideoClip == null) {
            kg8.l("MeicamExportVideoEngine", 3, "[cropVideo] videoClip is not set (appendVideoClip) before calling cropVideo()!", null);
            return;
        }
        Integer num = this.j;
        if (num != null) {
            int intValue = num.intValue();
            Integer num2 = this.k;
            if (num2 != null) {
                int intValue2 = num2.intValue();
                int coerceAtLeast = RangesKt.coerceAtLeast(rect.left, 0);
                int coerceAtMost = RangesKt.coerceAtMost(rect.right, intValue);
                int coerceAtLeast2 = RangesKt.coerceAtLeast(rect.top, 0);
                int coerceAtMost2 = RangesKt.coerceAtMost(rect.bottom, intValue2);
                int i2 = coerceAtLeast - (intValue / 2);
                int i3 = coerceAtMost - coerceAtLeast;
                int coerceAtLeast3 = RangesKt.coerceAtLeast(tgc.m(i3), 4);
                int i4 = i2 + coerceAtLeast3;
                int i5 = (intValue2 / 2) - coerceAtLeast2;
                int i6 = coerceAtMost2 - coerceAtLeast2;
                int coerceAtLeast4 = RangesKt.coerceAtLeast(tgc.l(Integer.valueOf(i6), 2), 2);
                int i7 = i5 - coerceAtLeast4;
                kg8.c("MeicamExportVideoEngine", 3, new b(rect, i2, i5, i4, i7));
                nvsTimeline.changeVideoSize(coerceAtLeast3, coerceAtLeast4);
                if (this.l == null) {
                    nvsVideoClip.setRawFilterProcessesMode(2);
                    nvsVideoClip.enablePropertyVideoFx(true);
                    this.l = nvsVideoClip.appendRawBuiltinFx("Crop");
                }
                NvsVideoFx nvsVideoFx = this.l;
                if (nvsVideoFx != null) {
                    nvsVideoFx.setFloatVal("Bounding Left", (double) i2);
                }
                NvsVideoFx nvsVideoFx2 = this.l;
                if (nvsVideoFx2 != null) {
                    nvsVideoFx2.setFloatVal("Bounding Top", (double) i5);
                }
                NvsVideoFx nvsVideoFx3 = this.l;
                if (nvsVideoFx3 != null) {
                    nvsVideoFx3.setFloatVal("Bounding Right", (double) i4);
                }
                NvsVideoFx nvsVideoFx4 = this.l;
                if (nvsVideoFx4 != null) {
                    nvsVideoFx4.setFloatVal("Bounding Bottom", (double) i7);
                }
                NvsVideoFx appendRawBuiltinFx = nvsVideoClip.appendRawBuiltinFx("Transform 2D");
                double d2 = ((double) ((intValue - i3) / 2)) - ((double) coerceAtLeast);
                double d3 = -(((double) ((intValue2 - i6) / 2)) - ((double) coerceAtLeast2));
                if (appendRawBuiltinFx != null) {
                    appendRawBuiltinFx.setFloatVal("Trans X", d2);
                }
                if (appendRawBuiltinFx != null) {
                    appendRawBuiltinFx.setFloatVal("Trans Y", d3);
                }
                nvsTimeline.changeVideoSize(coerceAtLeast3, coerceAtLeast4);
                return;
            }
            kg8.l("MeicamExportVideoEngine", 3, "[cropVideo] originalVideoHeight is not set!", null);
            return;
        }
        kg8.l("MeicamExportVideoEngine", 3, "[cropVideo] originalVideoWidth is not set!", null);
    }

    @Override // com.oplus.aiunit.vision.z9a
    public final void d5(ejn ejn) {
        Intrinsics.checkNotNullParameter(ejn, "exportVieoCallback");
        this.g = ejn;
    }

    @Override // com.oplus.aiunit.vision.z9a
    public final void h8() {
        if (this.g != null) {
            this.g = null;
        }
    }

    @Override // com.oplus.aiunit.vision.z9a
    public final void p7(float f2, RectF rectF) {
        Unit unit;
        NvsVideoFx appendBuiltinFx;
        Intrinsics.checkNotNullParameter(rectF, "contentRect");
        Integer num = this.j;
        if (num != null) {
            int intValue = num.intValue();
            Integer num2 = this.k;
            if (num2 != null) {
                int intValue2 = num2.intValue();
                if (intValue == 0 || intValue2 == 0) {
                    kg8.s("MeicamExportVideoEngine", 3, null, bqc.INSTANCE, 4);
                    return;
                }
                float f3 = (float) 4;
                rectF.left = RangesKt.coerceAtLeast(rectF.left - f3, 0.0f);
                rectF.top = RangesKt.coerceAtLeast(rectF.top - f3, 0.0f);
                rectF.right += f3;
                rectF.bottom += f3;
                NvsVideoClip nvsVideoClip = this.f;
                if (nvsVideoClip == null || (appendBuiltinFx = nvsVideoClip.appendBuiltinFx("Transform 2D")) == null) {
                    unit = null;
                } else {
                    appendBuiltinFx.setRegional(true);
                    float f4 = (float) (intValue / 2);
                    float f5 = (rectF.left - f4) / f4;
                    float f6 = (rectF.right - f4) / f4;
                    float f7 = (float) (intValue2 / 2);
                    float f8 = (f7 - rectF.top) / f7;
                    float f9 = (f7 - rectF.bottom) / f7;
                    appendBuiltinFx.setRegion(new float[]{f5, f8, f5, f9, f6, f9, f6, f8});
                    float centerX = rectF.centerX() - f4;
                    float f10 = (float) 2;
                    appendBuiltinFx.setFloatVal("Anchor X", (double) (centerX / f10));
                    appendBuiltinFx.setFloatVal("Anchor Y", (double) ((rectF.centerY() - f7) / f10));
                    double d2 = (double) f2;
                    appendBuiltinFx.setFloatVal("Scale X", d2);
                    appendBuiltinFx.setFloatVal("Scale Y", d2);
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    kg8.s("MeicamExportVideoEngine", 3, null, cqc.INSTANCE, 4);
                    return;
                }
                return;
            }
            kg8.s("MeicamExportVideoEngine", 3, null, dqc.INSTANCE, 4);
            return;
        }
        kg8.s("MeicamExportVideoEngine", 3, null, eqc.INSTANCE, 4);
    }

    @Override // com.oplus.aiunit.vision.z9a
    public final void reset() {
        NvsStreamingContext nvsStreamingContext = this.c;
        if (nvsStreamingContext != null) {
            if (nvsStreamingContext != null) {
                nvsStreamingContext.removeTimeline(this.d);
            }
            NvsStreamingContext nvsStreamingContext2 = this.c;
            if (nvsStreamingContext2 != null) {
                nvsStreamingContext2.clearCachedResources(false);
            }
            this.d = null;
        }
        this.g = null;
        this.e = null;
        this.f = null;
        this.l = null;
    }

    @Override // com.oplus.aiunit.vision.z9a
    public final void x0(Uri uri, long j2, long j3, long j4, long j5) {
        NvsVideoClip nvsVideoClip;
        Intrinsics.checkNotNullParameter(uri, "uri");
        String b2 = xpc.b(uri, j2, j3);
        Intrinsics.checkNotNullParameter(b2, "path");
        NvsVideoClip nvsVideoClip2 = null;
        if (j4 >= j5) {
            NvsVideoTrack nvsVideoTrack = this.e;
            if (nvsVideoTrack != null) {
                nvsVideoClip = nvsVideoTrack.appendClip(b2);
            }
            nvsVideoClip = null;
        } else {
            NvsVideoTrack nvsVideoTrack2 = this.e;
            if (nvsVideoTrack2 != null) {
                nvsVideoClip = nvsVideoTrack2.appendClip(b2, j4, j5);
            }
            nvsVideoClip = null;
        }
        if (nvsVideoClip != null) {
            nvsVideoClip.disableClipColorPrimariesConvert(true);
            nvsVideoClip2 = nvsVideoClip;
        }
        this.f = nvsVideoClip2;
    }
}
