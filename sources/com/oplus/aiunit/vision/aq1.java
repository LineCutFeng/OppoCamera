package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.ColorSpace;
import android.opengl.GLES20;
import androidx.annotation.OptIn;
import androidx.annotation.RequiresApi;
import com.oplus.gallery.foundation.codec.extend.HdrTransformData;
import com.oplus.gallery.foundation.opengl2.GlUtil;
import com.oplus.gallery.foundation.opengl2.texture.TexConfig;
import com.oplus.tbl.exoplayer2.ColorInfo;
import com.oplus.tbl.exoplayer2.util.UnstableApi;
import com.oplus.tblplayer.processor.GlProcessorEffect;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseHdrVideoOliveTransformGLProcessor.kt */
/* loaded from: classes8.dex */
public abstract class aq1 implements GlProcessorEffect.Processor {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f2025a;
    public final HdrTransformData b;
    public final tpm c;
    public final eri d = lri.b();
    public final Lazy e = LazyKt.lazy(a.INSTANCE);

    /* compiled from: BaseHdrVideoOliveTransformGLProcessor.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            if ((bi8.f2380a ? ((Number) ci8.V0.getValue()).intValue() : 0) == 1) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: BaseHdrVideoOliveTransformGLProcessor.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ aq1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(aq1 aq1) {
            super(0);
            this.this$0 = aq1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String str;
            StringBuilder sb = new StringBuilder("<init> isHdrVideo=");
            sb.append(this.this$0.f2025a);
            sb.append(' ');
            if (((Boolean) this.this$0.e.getValue()).booleanValue()) {
                str = "data=" + this.this$0.b;
            } else {
                str = "";
            }
            sb.append(str);
            return sb.toString();
        }
    }

    /* compiled from: BaseHdrVideoOliveTransformGLProcessor.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<init> data is null, image has no tansform data in fileextend. There wont process transform.";
        }
    }

    /* compiled from: BaseHdrVideoOliveTransformGLProcessor.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $useHighPrecisionColorComponents;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z) {
            super(0);
            this.$useHighPrecisionColorComponents = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<isColorComponentsSupported> useHighPrecisionColorComponents=" + this.$useHighPrecisionColorComponents;
        }
    }

    /* compiled from: BaseHdrVideoOliveTransformGLProcessor.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ GlProcessorEffect.GlFrameInfo $inputFrame;
        final /* synthetic */ GlProcessorEffect.GlFrameInfo $outputFrame;
        final /* synthetic */ long $presentationTimeUs;
        final /* synthetic */ aq1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(aq1 aq1, long j, GlProcessorEffect.GlFrameInfo glFrameInfo, GlProcessorEffect.GlFrameInfo glFrameInfo2) {
            super(0);
            this.this$0 = aq1;
            this.$presentationTimeUs = j;
            this.$inputFrame = glFrameInfo;
            this.$outputFrame = glFrameInfo2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<processTexture> " + Integer.toHexString(this.this$0.hashCode()) + " isHdrVideo=" + this.this$0.f2025a + " presentationTimeUs=" + this.$presentationTimeUs + " inputFrame=" + this.$inputFrame + " outputFrame=" + this.$outputFrame + ", hdrSdrRatioFunc:" + this.this$0.c.f10465a.invoke().floatValue();
        }
    }

    /* compiled from: BaseHdrVideoOliveTransformGLProcessor.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<processTexture> inputColorSpace is null, skip process.";
        }
    }

    /* compiled from: BaseHdrVideoOliveTransformGLProcessor.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<processTexture> outputColorSpace is null, skip process.";
        }
    }

    /* compiled from: BaseHdrVideoOliveTransformGLProcessor.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ long $presentationTimeUs;
        final /* synthetic */ aq1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(aq1 aq1, long j) {
            super(0);
            this.this$0 = aq1;
            this.$presentationTimeUs = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.this$0.c());
            sb.append('_');
            sb.append(bi8.f2380a ? ((Boolean) ci8.Y2.getValue()).booleanValue() : false);
            sb.append('_');
            sb.append(bi8.v());
            sb.append('_');
            sb.append(this.$presentationTimeUs);
            return sb.toString();
        }
    }

    /* compiled from: BaseHdrVideoOliveTransformGLProcessor.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(long j) {
            super(0);
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("<processTexture> costTime=");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return i3c.a(j, sb, " ms.");
        }
    }

    /* compiled from: BaseHdrVideoOliveTransformGLProcessor.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ aq1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(aq1 aq1) {
            super(0);
            this.this$0 = aq1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<release> release isHdrVideo=" + this.this$0.f2025a;
        }
    }

    public aq1(boolean z, HdrTransformData hdrTransformData, tpm tpm) {
        Intrinsics.checkNotNullParameter(tpm, "transformConfig");
        this.f2025a = z;
        this.b = hdrTransformData;
        this.c = tpm;
        lri.f6888a.getClass();
    }

    public boolean a() {
        return false;
    }

    public abstract void b(eri eri, hnn hnn, hnn hnn2, ColorSpace colorSpace, HdrTransformData hdrTransformData);

    public abstract String c();

    public abstract void d(HdrTransformData hdrTransformData);

    public final hnn e(GlProcessorEffect.GlFrameInfo glFrameInfo, ColorSpace colorSpace) {
        TexConfig texConfig;
        if (this.f2025a) {
            texConfig = TexConfig.RGBA_1010102;
        } else {
            texConfig = TexConfig.ARGB_8888;
        }
        hnn hnn = new hnn(new ara(glFrameInfo.getTextureId(), glFrameInfo.getTextureWidth(), glFrameInfo.getTextureHeight(), texConfig, colorSpace, 0.0f, 96));
        hnn.load();
        return hnn;
    }

    @Override // com.oplus.tblplayer.processor.GlProcessorEffect.Processor
    public final void init(Context context, boolean z) {
        kg8.c(c(), 3, new b(this));
        HdrTransformData hdrTransformData = this.b;
        if (hdrTransformData == null) {
            kg8.H(c(), 3, c.INSTANCE);
        } else {
            d(hdrTransformData);
        }
    }

    @Override // com.oplus.tblplayer.processor.GlProcessorEffect.Processor
    public final boolean isColorComponentsSupported(boolean z) {
        kg8.c(c(), 3, new d(z));
        return z;
    }

    @Override // com.oplus.tblplayer.processor.GlProcessorEffect.Processor
    @RequiresApi(34)
    public final void processTexture(GlProcessorEffect.GlFrameInfo glFrameInfo, GlProcessorEffect.GlFrameInfo glFrameInfo2, long j2) {
        int i2;
        int i3;
        int i4;
        boolean z;
        if (glFrameInfo2 == null) {
            kg8.l(c(), 3, "[processTexture] error, outputFrame is null", null);
        } else if (glFrameInfo == null) {
            kg8.l(c(), 3, "[processTexture] error, inputFrame is null", null);
        } else {
            lri.f6888a.getClass();
            lri.c(this.d);
            Lazy lazy = this.e;
            if (((Boolean) lazy.getValue()).booleanValue()) {
                kg8.c(c(), 3, new e(this, j2, glFrameInfo, glFrameInfo2));
            }
            ColorInfo colorInfo = glFrameInfo.getColorInfo();
            ColorInfo colorInfo2 = glFrameInfo2.getColorInfo();
            int i5 = -1;
            if (colorInfo != null) {
                i2 = colorInfo.colorSpace;
            } else {
                i2 = -1;
            }
            if (colorInfo != null) {
                i3 = colorInfo.colorTransfer;
            } else {
                i3 = -1;
            }
            if (colorInfo2 != null) {
                i4 = colorInfo2.colorSpace;
            } else {
                i4 = -1;
            }
            if (colorInfo2 != null) {
                i5 = colorInfo2.colorTransfer;
            }
            bq1 bq1 = bq1.INSTANCE;
            Pair pair = new Pair(bq1.invoke((bq1) Integer.valueOf(i2), Integer.valueOf(i3)), bq1.invoke((bq1) Integer.valueOf(i4), Integer.valueOf(i5)));
            ColorSpace colorSpace = (ColorSpace) pair.component1();
            ColorSpace colorSpace2 = (ColorSpace) pair.component2();
            if (colorSpace == null) {
                kg8.s(c(), 3, null, f.INSTANCE, 4);
            } else if (colorSpace2 == null) {
                kg8.s(c(), 3, null, g.INSTANCE, 4);
            } else {
                qi8.e(new h(this, j2));
                boolean z2 = false;
                if (bi8.f2380a) {
                    z = ((Boolean) ci8.Y2.getValue()).booleanValue();
                } else {
                    z = false;
                }
                if (z && bi8.v()) {
                    GLES20.glFinish();
                }
                long currentTimeMillis = System.currentTimeMillis();
                hnn e2 = e(glFrameInfo, colorSpace);
                hnn e3 = e(glFrameInfo2, colorSpace2);
                HdrTransformData hdrTransformData = this.b;
                if (hdrTransformData == null || a()) {
                    z2 = true;
                }
                if (z2) {
                    e3.load();
                    e2.f5151a.f(e3);
                    GlUtil.a();
                } else if (hdrTransformData != null) {
                    b(this.d, e2, e3, colorSpace2, hdrTransformData);
                } else {
                    return;
                }
                if (bi8.v()) {
                    GLES20.glFinish();
                }
                if (((Boolean) lazy.getValue()).booleanValue()) {
                    kg8.c(c(), 3, new i(currentTimeMillis));
                }
                qi8.g();
            }
        }
    }

    @Override // com.oplus.tblplayer.processor.GlProcessorEffect.Processor
    public void release() {
        kg8.c(c(), 3, new j(this));
        lri.f6888a.getClass();
        lri.d(this.d);
    }

    @Override // com.oplus.tblplayer.processor.GlProcessorEffect.Processor
    @OptIn(markerClass = {UnstableApi.class})
    public final void configureWorkingColorInfo(ColorInfo colorInfo, ColorInfo colorInfo2) {
    }
}
