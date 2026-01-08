package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.opengl.EGLContext;
import android.opengl.GLES20;
import android.opengl.GLES30;
import android.util.Size;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.google.android.material.internal.ViewUtils;
import com.oplus.gallery.addon.graphics.UltraHdrInfo;
import com.oplus.gallery.foundation.codec.extend.HdrTransformData;
import com.oplus.gallery.foundation.codec.extend.HdrTransformDataStruct;
import com.oplus.gallery.foundation.hdrtransform.HdrTransformType;
import com.oplus.gallery.foundation.opengl2.GlUtil;
import com.oplus.gallery.foundation.opengl2.texture.TexConfig;
import com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame;
import com.oplus.gallery.standard_lib.codec.drawable.UHdrMetadataPack;
import com.oplus.tbluniformeditor.plugins.portraitblur.data.Constant;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* compiled from: GLEngine.kt */
@SourceDebugExtension({"SMAP\nGLEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GLEngine.kt\ncom/oplus/gallery/framework/editingability/pipeline/gl/GLEngine\n+ 2 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,748:1\n46#2,3:749\n46#2,3:752\n46#2,3:755\n46#2,3:758\n46#2,3:761\n46#2,3:764\n46#2,3:767\n46#2,3:770\n46#2,3:773\n46#2,3:776\n1#3:779\n*S KotlinDebug\n*F\n+ 1 GLEngine.kt\ncom/oplus/gallery/framework/editingability/pipeline/gl/GLEngine\n*L\n358#1:749,3\n368#1:752,3\n385#1:755,3\n418#1:758,3\n432#1:761,3\n456#1:764,3\n459#1:767,3\n463#1:770,3\n481#1:773,3\n534#1:776,3\n*E\n"})
/* loaded from: classes9.dex */
public final class se8 {
    public static final ColorSpace m = yk4.j();
    public static final FloatBuffer n;
    public static final FloatBuffer o;

    /* renamed from: a  reason: collision with root package name */
    public final k89 f9870a;
    public cf8 b;
    public final je8 c;
    public final xh2 d;
    public final x4k e;
    public final zp1 f = com.oplus.gallery.foundation.hdrtransform.a.a(HdrTransformType.GPU);
    public int g = -1;
    public int h = -1;
    public int i = -1;
    public int j;
    public int k;
    public boolean l;

    /* compiled from: GLEngine.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f9871a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[BaseFrame.ColorFormat.values().length];
            try {
                iArr[BaseFrame.ColorFormat.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BaseFrame.ColorFormat.None.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BaseFrame.ColorFormat.ALPHA_8.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[BaseFrame.ColorFormat.ARGB_F16.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[BaseFrame.ColorFormat.RGBA_1010102.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f9871a = iArr;
            int[] iArr2 = new int[BaseFrame.MemoryLocation.values().length];
            try {
                iArr2[BaseFrame.MemoryLocation.CPU.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[BaseFrame.MemoryLocation.GPU.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            b = iArr2;
        }
    }

    /* compiled from: GLEngine.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[allocateGpuFrame], downloadBuffer is fail, isValid = false";
        }
    }

    /* compiled from: GLEngine.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Size $size;
        final /* synthetic */ long $time;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Size size, long j) {
            super(0);
            this.$size = size;
            this.$time = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[allocateGpuFrame], size:");
            sb.append(this.$size);
            sb.append(", cost:");
            return gg8.a(System.currentTimeMillis(), this.$time, sb);
        }
    }

    /* compiled from: GLEngine.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[downloadBuffer], downloadBuffer is fail, isValid = false";
        }
    }

    /* compiled from: GLEngine.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[downloadBuffer], gpuFrame isValid = false";
        }
    }

    /* compiled from: GLEngine.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ ColorSpace $destColorSpace;
        final /* synthetic */ com.oplus.gallery.framework.editingability.pipeline.frame.d $linearHdrGpuFrame;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(com.oplus.gallery.framework.editingability.pipeline.frame.d dVar, ColorSpace colorSpace) {
            super(0);
            this.$linearHdrGpuFrame = dVar;
            this.$destColorSpace = colorSpace;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[hdrLinearTransform], linearHdrGpuFrame textureId = " + this.$linearHdrGpuFrame.b + ", destColorSpace = " + this.$destColorSpace.getName();
        }
    }

    /* compiled from: GLEngine.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[performDownTransformation], transform process fail";
        }
    }

    /* compiled from: GLEngine.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[uploadBuffer], downloadBuffer is fail, isValid = false";
        }
    }

    /* compiled from: GLEngine.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[uploadBuffer], allocateGpuFrame fail, gpuFrame is nul";
        }
    }

    static {
        FloatBuffer asFloatBuffer = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        asFloatBuffer.put(new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, -1.0f, 1.0f, 1.0f});
        asFloatBuffer.position(0);
        n = asFloatBuffer;
        FloatBuffer asFloatBuffer2 = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        asFloatBuffer2.put(new float[]{0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 1.0f, 1.0f});
        asFloatBuffer2.position(0);
        o = asFloatBuffer2;
    }

    public se8(Application application, EGLContext eGLContext, k89 k89) {
        Intrinsics.checkNotNullParameter(application, "context");
        Intrinsics.checkNotNullParameter(k89, "gpuFrameManager");
        this.f9870a = k89;
        this.c = new je8(eGLContext);
        this.d = new xh2(application);
        this.e = new x4k(application);
    }

    public final com.oplus.gallery.framework.editingability.pipeline.frame.d a(Size size, BaseFrame.ColorFormat colorFormat, float f2) {
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(colorFormat, "colorFormat");
        if (!this.l) {
            kg8.s("Editor#GLEngine", 3, null, b.INSTANCE, 4);
            return null;
        }
        long currentTimeMillis = System.currentTimeMillis();
        cf8 cf8 = this.b;
        if (cf8 != null) {
            cf8.a();
        }
        com.oplus.gallery.framework.editingability.pipeline.frame.d a2 = this.f9870a.a(size, colorFormat, f2);
        kg8.c("Editor#GLEngine", 3, new c(size, currentTimeMillis));
        return a2;
    }

    /* JADX INFO: finally extract failed */
    public final void b(com.oplus.gallery.framework.editingability.pipeline.frame.d dVar, com.oplus.gallery.framework.editingability.pipeline.frame.d dVar2) {
        Intrinsics.checkNotNullParameter(dVar, "sourceGpuFrame");
        Intrinsics.checkNotNullParameter(dVar2, "desGpuFrame");
        x4k x4k = this.e;
        x4k.getClass();
        Intrinsics.checkNotNullParameter(dVar, "sourceGpuFrame");
        Intrinsics.checkNotNullParameter(dVar2, "desGpuFrame");
        if (x4k.c == null) {
            x4k.c = new iv4(x4k.f11969a);
        }
        iv4 iv4 = x4k.c;
        if (iv4 != null) {
            oe8 oe8 = iv4.b;
            Intrinsics.checkNotNullParameter(dVar, "sourceGpuFrame");
            Intrinsics.checkNotNullParameter(dVar2, "desGpuFrame");
            if (iv4.d) {
                kg8.H("CopyRender", 3, jv4.INSTANCE);
                return;
            }
            iv4.c.a();
            Size size = dVar2.c;
            cf8.b(dVar2.b, "CopyRender-copyTexture");
            GLES20.glUseProgram(((w4k) iv4.f5644a.getValue()).f11555a);
            try {
                GLES20.glClear(16384);
                GLES20.glViewport(0, 0, size.getWidth(), size.getHeight());
                GLES20.glUniform1i(((Number) iv4.e.getValue()).intValue(), 0);
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, dVar.b);
                GLES30.glBindVertexArray(oe8.f8011a[0]);
                GlUtil.a();
                GLES20.glDrawElements(4, 6, 5125, 0);
                GlUtil.a();
                oe8.b();
                GLES20.glUseProgram(0);
                cf8.d();
            } catch (Throwable th) {
                GLES20.glUseProgram(0);
                throw th;
            }
        }
    }

    @SuppressLint({"NewApi"})
    public final Bitmap c(com.oplus.gallery.framework.editingability.pipeline.frame.d dVar) {
        int i2;
        Intrinsics.checkNotNullParameter(dVar, "gpuFrame");
        int i3 = 4;
        if (!this.l) {
            kg8.s("Editor#GLEngine", 3, null, d.INSTANCE, 4);
            return null;
        } else if (!dVar.isValid()) {
            kg8.s("Editor#GLEngine", 3, null, e.INSTANCE, 4);
            return null;
        } else {
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            h(4);
            int i4 = a.f9871a[dVar.d.ordinal()];
            int i5 = 5121;
            if (i4 != 3) {
                i2 = 6408;
                if (i4 == 4) {
                    i3 = 8;
                    h(8);
                    config = Bitmap.Config.RGBA_F16;
                    i5 = 5131;
                } else if (i4 == 5) {
                    h(4);
                    config = Bitmap.Config.RGBA_1010102;
                    i5 = 33640;
                }
            } else {
                i3 = 1;
                h(1);
                config = Bitmap.Config.ALPHA_8;
                i2 = 6403;
            }
            cf8 cf8 = this.b;
            if (cf8 != null) {
                cf8.a();
            }
            int i6 = dVar.b;
            GLES20.glBindTexture(3553, i6);
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glTexParameteri(3553, BmLocated.HALF_RIGHT_BOTTOM, 9729);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            if (this.b != null) {
                cf8.b(i6, "Editor#GLEngine-downloadBuffer");
            }
            Size size = dVar.c;
            int height = size.getHeight() * size.getWidth() * i3;
            xh2 xh2 = this.d;
            ByteBuffer b2 = xh2.b(height);
            b2.clear();
            GLES20.glReadPixels(0, 0, size.getWidth(), size.getHeight(), i2, i5, b2);
            GlUtil.a();
            if (this.b != null) {
                cf8.d();
            }
            b2.position(0);
            Bitmap createBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), config);
            Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
            createBitmap.copyPixelsFromBuffer(b2);
            w52.I(createBitmap, dVar.e, "downloadBuffer ini colorSpace");
            xh2.d(b2);
            return createBitmap;
        }
    }

    /* JADX INFO: finally extract failed */
    public final com.oplus.gallery.framework.editingability.pipeline.frame.d d(com.oplus.gallery.framework.editingability.pipeline.frame.d dVar, ColorSpace colorSpace, ColorSpace colorSpace2, float f2) {
        Intrinsics.checkNotNullParameter(dVar, "sourceGpuFrame");
        Intrinsics.checkNotNullParameter(colorSpace, "srcColorSpace");
        Intrinsics.checkNotNullParameter(colorSpace2, "destColorSpace");
        com.oplus.gallery.framework.editingability.pipeline.frame.d a2 = a(dVar.c, dVar.d, f2);
        if (a2 == null) {
            kg8.K("Editor#GLEngine", "getOrLog: [performDownTransformation], allocateGpuFrame gamutRendererOutGpuFrame is null.", null);
            a2 = null;
        }
        if (a2 == null) {
            return null;
        }
        x4k x4k = this.e;
        x4k.getClass();
        Intrinsics.checkNotNullParameter(dVar, "sourceGpuFrame");
        Intrinsics.checkNotNullParameter(a2, "outputGupFrame");
        Intrinsics.checkNotNullParameter(colorSpace, "srcColorSpace");
        Intrinsics.checkNotNullParameter(colorSpace2, "destColorSpace");
        if (x4k.d == null) {
            x4k.d = new ru8(x4k.f11969a);
        }
        ru8 ru8 = x4k.d;
        if (ru8 != null) {
            oe8 oe8 = ru8.b;
            Intrinsics.checkNotNullParameter(dVar, "sourceGpuFrame");
            Intrinsics.checkNotNullParameter(a2, "outputGupFrame");
            Intrinsics.checkNotNullParameter(colorSpace, "srcColorSpace");
            Intrinsics.checkNotNullParameter(colorSpace2, "destColorSpace");
            if (ru8.d) {
                kg8.H("GamutRenderer", 3, su8.INSTANCE);
            } else {
                ru8.c.a();
                cf8.b(a2.b, "GamutRenderer-gamutRender");
                w4k a3 = ru8.a();
                GLES20.glUseProgram(a3.f11555a);
                try {
                    ru8.b(a3, dVar, a2, colorSpace, colorSpace2);
                    Size size = dVar.c;
                    GLES20.glClear(16384);
                    GLES20.glViewport(0, 0, size.getWidth(), size.getHeight());
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, dVar.b);
                    GLES30.glBindVertexArray(oe8.f8011a[0]);
                    GlUtil.a();
                    GLES20.glDrawElements(4, 6, 5125, 0);
                    GlUtil.a();
                    oe8.b();
                    GLES20.glUseProgram(0);
                    cf8.d();
                } catch (Throwable th) {
                    GLES20.glUseProgram(0);
                    throw th;
                }
            }
        }
        Intrinsics.checkNotNullParameter(colorSpace2, "<set-?>");
        a2.e = colorSpace2;
        return a2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:53:0x01d4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.gallery.framework.editingability.pipeline.frame.d e(com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame r18) {
        /*
        // Method dump skipped, instructions count: 472
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.se8.e(com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame):com.oplus.gallery.framework.editingability.pipeline.frame.d");
    }

    public final int f(String str, int i2) {
        if (!this.l) {
            return 0;
        }
        int glCreateShader = GLES20.glCreateShader(i2);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return glCreateShader;
        }
        kg8.o("Load Shader Failed", StringsKt.trimIndent("\n     Compilation\n     " + GLES20.glGetShaderInfoLog(glCreateShader) + "\n     "), null);
        return 0;
    }

    public final Pair<Boolean, com.oplus.gallery.framework.editingability.pipeline.frame.d> g(com.oplus.gallery.framework.editingability.pipeline.frame.d dVar) {
        HdrTransformDataStruct hdrTransformDataStruct;
        HdrTransformData hdrTransformData;
        UltraHdrInfo ultraHdrInfo;
        boolean z;
        com.oplus.gallery.framework.editingability.pipeline.frame.d dVar2;
        int i2;
        Intrinsics.checkNotNullParameter(dVar, "sourceFrame");
        Object obj = dVar.m.get(Constant.ULTRA_TRANSFORM_DATA_INFO_KEY);
        if (obj instanceof HdrTransformDataStruct) {
            hdrTransformDataStruct = (HdrTransformDataStruct) obj;
        } else {
            hdrTransformDataStruct = null;
        }
        if (hdrTransformDataStruct == null || (hdrTransformData = hdrTransformDataStruct.a()) == null) {
            float[] fArr = new float[3];
            for (int i3 = 0; i3 < 3; i3++) {
                fArr[i3] = 1.0f;
            }
            float[] fArr2 = new float[3];
            for (int i4 = 0; i4 < 3; i4++) {
                fArr2[i4] = 4.9261084f;
            }
            float[] fArr3 = new float[3];
            for (int i5 = 0; i5 < 3; i5++) {
                fArr3[i5] = 1.0f;
            }
            float[] fArr4 = new float[3];
            for (int i6 = 0; i6 < 3; i6++) {
                fArr4[i6] = 0.0f;
            }
            float[] fArr5 = new float[3];
            for (int i7 = 0; i7 < 3; i7++) {
                fArr5[i7] = 0.0f;
            }
            dVar.o = new UltraHdrInfo(fArr, fArr2, fArr3, fArr4, fArr5, 1.0f, 4.9261084f, -1.0f, 0, 0, ViewUtils.EDGE_TO_EDGE_FLAGS, null).getDisplayRatioHdr();
            Lazy<int[]> lazy = HdrTransformDataStruct.r;
            hdrTransformData = HdrTransformDataStruct.c.a();
        }
        Object obj2 = dVar.m.get("ultra_hdr_metadata_info");
        if (obj2 instanceof UltraHdrInfo) {
            ultraHdrInfo = (UltraHdrInfo) obj2;
        } else {
            ultraHdrInfo = null;
        }
        if (ultraHdrInfo == null) {
            kg8.K("Editor#GLEngine", "getOrLog: [performDownTransformation], get UltraHdrInfo is null.", null);
            ultraHdrInfo = null;
        }
        if (ultraHdrInfo == null) {
            return new Pair<>(Boolean.FALSE, null);
        }
        BaseFrame.ColorFormat colorFormat = BaseFrame.ColorFormat.ARGB_8888;
        Size size = dVar.c;
        com.oplus.gallery.framework.editingability.pipeline.frame.d a2 = a(size, colorFormat, 1.0f);
        if (a2 == null) {
            kg8.K("Editor#GLEngine", "getOrLog: [performDownTransformation], allocateGpuFrame outputGpuFrame is null.", null);
            a2 = null;
        }
        if (a2 == null) {
            return new Pair<>(Boolean.FALSE, null);
        }
        Intrinsics.checkNotNullParameter(size, "<this>");
        com.oplus.gallery.framework.editingability.pipeline.frame.d a3 = a(new Size(size.getWidth() / 2, size.getHeight() / 2), colorFormat, 1.0f);
        if (a3 == null) {
            kg8.K("Editor#GLEngine", "getOrLog: [performDownTransformation], allocateGpuFrame outputGainGpuFrame is null.", null);
            a3 = null;
        }
        if (a3 == null) {
            return new Pair<>(Boolean.FALSE, null);
        }
        l1b l1b = new l1b(hdrTransformData.getTmcMode(), hdrTransformData.getCameraMode(), hdrTransformData.getGammaEnable(), hdrTransformData.getLutEnable(), hdrTransformData.getSharpenEnable(), hdrTransformData.getLightUpEnable());
        zp1 zp1 = this.f;
        zp1.a(l1b);
        ColorSpace colorSpace = dVar.e;
        Intrinsics.checkNotNull(colorSpace, "null cannot be cast to non-null type android.graphics.ColorSpace.Rgb");
        if (!Intrinsics.areEqual((ColorSpace.Rgb) colorSpace, yk4.e())) {
            ColorSpace colorSpace2 = dVar.e;
            ColorSpace.Rgb e2 = yk4.e();
            Intrinsics.checkNotNull(e2, "null cannot be cast to non-null type android.graphics.ColorSpace.Rgb");
            dVar2 = d(dVar, colorSpace2, e2, 1.0f);
            if (dVar2 == null) {
                kg8.K("Editor#GLEngine", "getOrLog: [performDownTransformation], gamutRenderer error, inputFrame is null.", null);
                dVar2 = null;
            }
            if (dVar2 == null) {
                return new Pair<>(Boolean.FALSE, null);
            }
            z = true;
        } else {
            dVar2 = dVar;
            z = false;
        }
        Intrinsics.checkNotNullParameter(a3, "<this>");
        Intrinsics.checkNotNullParameter(ultraHdrInfo, "ultraHdrInfo");
        int i8 = a3.b;
        Size size2 = a3.c;
        int width = size2.getWidth();
        int height = size2.getHeight();
        TexConfig b2 = gzl.b(com.oplus.gallery.framework.editingability.pipeline.frame.a.f(a3.d));
        Intrinsics.checkNotNullParameter(b2, "<this>");
        if (b2 == TexConfig.ALPHA_8) {
            i2 = 33321;
        } else if (b2 == TexConfig.ARGB_8888) {
            i2 = 6408;
        } else if (b2 == TexConfig.RGBA_F16) {
            i2 = 34842;
        } else if (b2 == TexConfig.RGB_32F) {
            i2 = 34837;
        } else if (b2 == TexConfig.RGBA_1010102) {
            i2 = 32857;
        } else {
            i2 = -1;
        }
        ri8 ri8 = new ri8(i8, width, height, i2, a3.k, new UHdrMetadataPack(ultraHdrInfo));
        boolean b3 = zp1.b(new rqm(new hqm(com.oplus.gallery.framework.editingability.pipeline.frame.e.c(dVar2), com.oplus.gallery.framework.editingability.pipeline.frame.e.c(a2), ri8), hdrTransformData.getCameraMode(), hdrTransformData.getLuxIndex(), hdrTransformData.getFaceLumaRatio(), hdrTransformData.getFaceNum(), hdrTransformData.getZoomFactor(), hdrTransformData.getHlgDstGammaTable(), hdrTransformData.getSrgbDstGammaTable(), Integer.valueOf(hdrTransformData.getSharpenRadius()), Float.valueOf(hdrTransformData.getSharpenSigma()), hdrTransformData.getCcmData(), hdrTransformData.getImageCoeff()));
        if (z) {
            dVar2.l();
        }
        if (!b3) {
            a2.l();
            kg8.c("Editor#GLEngine", 3, g.INSTANCE);
            return new Pair<>(Boolean.FALSE, null);
        }
        a2.j = a3;
        com.oplus.gallery.framework.editingability.pipeline.frame.a.c(a2, dVar);
        a2.f(yk4.c());
        Map<String, Object> map = a2.m;
        Object metadata = ri8.f.getMetadata();
        Intrinsics.checkNotNull(metadata, "null cannot be cast to non-null type com.oplus.gallery.addon.graphics.UltraHdrInfo");
        map.put("ultra_hdr_metadata_info", (UltraHdrInfo) metadata);
        return new Pair<>(Boolean.valueOf(b3), a2);
    }

    public final void h(int i2) {
        if (i2 != this.j) {
            GLES20.glPixelStorei(3333, i2);
            GlUtil.a();
            this.j = i2;
        }
    }

    public final void i(int i2) {
        if (i2 != this.k) {
            GLES20.glPixelStorei(3317, i2);
            GlUtil.a();
            this.k = i2;
        }
    }

    /* JADX INFO: finally extract failed */
    public final com.oplus.gallery.framework.editingability.pipeline.frame.d j(com.oplus.gallery.framework.editingability.pipeline.frame.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "gainMapFrame");
        com.oplus.gallery.framework.editingability.pipeline.frame.d a2 = a(dVar.c, BaseFrame.ColorFormat.ALPHA_8, 1.0f);
        if (a2 == null) {
            kg8.K("Editor#GLEngine", "getOrLog: singleGainTexture allocateGpuFrame fail is null.", null);
            a2 = null;
        }
        if (a2 == null) {
            return null;
        }
        x4k x4k = this.e;
        x4k.getClass();
        Intrinsics.checkNotNullParameter(dVar, "inputGainMapGpuFrame");
        Intrinsics.checkNotNullParameter(a2, "outputGupFrame");
        if (x4k.e == null) {
            x4k.e = new ask(x4k.f11969a);
        }
        ask ask = x4k.e;
        if (ask != null) {
            oe8 oe8 = ask.b;
            Intrinsics.checkNotNullParameter(dVar, "inputGainMapGpuFrame");
            Intrinsics.checkNotNullParameter(a2, "outputGupFrame");
            if (ask.d) {
                kg8.H("GrayRender", 3, zrk.INSTANCE);
            } else {
                ask.c.a();
                Size size = a2.c;
                cf8.b(a2.b, "GrayRender-render");
                GLES20.glUseProgram(((w4k) ask.f2063a.getValue()).f11555a);
                try {
                    GLES20.glClear(16384);
                    GLES20.glViewport(0, 0, size.getWidth(), size.getHeight());
                    GLES20.glUniform1i(((Number) ask.e.getValue()).intValue(), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, dVar.b);
                    GLES30.glBindVertexArray(oe8.f8011a[0]);
                    GlUtil.a();
                    GLES20.glDrawElements(4, 6, 5125, 0);
                    GlUtil.a();
                    oe8.b();
                    GLES20.glUseProgram(0);
                    cf8.d();
                } catch (Throwable th) {
                    GLES20.glUseProgram(0);
                    throw th;
                }
            }
        }
        return a2;
    }

    public final com.oplus.gallery.framework.editingability.pipeline.frame.d k(com.oplus.gallery.framework.editingability.pipeline.frame.b bVar) {
        int i2;
        Intrinsics.checkNotNullParameter(bVar, "cpuFrame");
        int i3 = 4;
        if (!this.l) {
            kg8.s("Editor#GLEngine", 3, null, h.INSTANCE, 4);
            return null;
        } else if (!bVar.isValid()) {
            return null;
        } else {
            com.oplus.gallery.framework.editingability.pipeline.frame.d a2 = a(bVar.getSize(), bVar.h, 1.0f);
            if (a2 == null) {
                kg8.s("Editor#GLEngine", 3, null, i.INSTANCE, 4);
                return null;
            }
            i(4);
            int i4 = a.f9871a[a2.d.ordinal()];
            int i5 = 5121;
            if (i4 != 3) {
                i2 = 6408;
                if (i4 == 4) {
                    i3 = 8;
                    i(8);
                    i5 = 5131;
                } else if (i4 == 5) {
                    i(4);
                    i5 = 33640;
                }
            } else {
                i3 = 1;
                i(1);
                i2 = 6403;
            }
            Size size = a2.c;
            int height = size.getHeight() * size.getWidth() * i3;
            xh2 xh2 = this.d;
            ByteBuffer b2 = xh2.b(height);
            b2.clear();
            bVar.f14253a.copyPixelsToBuffer(b2);
            b2.position(0);
            cf8 cf8 = this.b;
            if (cf8 != null) {
                cf8.a();
            }
            GLES20.glBindTexture(3553, a2.b);
            GlUtil.a();
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glTexParameteri(3553, BmLocated.HALF_RIGHT_BOTTOM, 9729);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            GLES20.glTexSubImage2D(3553, 0, 0, 0, size.getWidth(), size.getHeight(), i2, i5, b2);
            GlUtil.a();
            xh2.d(b2);
            if (this.b != null) {
                cf8.d();
            }
            a2.f(bVar.j);
            return a2;
        }
    }
}
