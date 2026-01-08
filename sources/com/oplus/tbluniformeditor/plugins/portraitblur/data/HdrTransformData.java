package com.oplus.tbluniformeditor.plugins.portraitblur.data;

import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.dl2;
import com.oplus.aiunit.vision.jt9;
import com.oplus.aiunit.vision.rd5;
import com.oplus.aiunit.vision.ym4;
import com.oplus.aiunit.vision.zd8;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HdrTransformData.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0010\u0014\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0002\b\"\b\b\u0018\u0000 P2\u00020\u0001:\u0001PB¹\u0001\u0012\b\b\u0002\u0010\u001d\u001a\u00020\t\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0007\u0012\b\b\u0002\u0010 \u001a\u00020\u0007\u0012\b\b\u0002\u0010!\u001a\u00020\t\u0012\b\b\u0002\u0010\"\u001a\u00020\u0007\u0012\b\b\u0002\u0010#\u001a\u00020\t\u0012\b\b\u0002\u0010$\u001a\u00020\u0005\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010'\u001a\u00020\u0005\u0012\b\b\u0002\u0010(\u001a\u00020\u0007\u0012\b\b\u0002\u0010)\u001a\u00020\t\u0012\b\b\u0002\u0010*\u001a\u00020\u0005\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0019\u0012\b\b\u0002\u0010,\u001a\u00020\u0005\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\bN\u0010OJ\u0006\u0010\u0003\u001a\u00020\u0002J\u0013\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0016J\t\u0010\n\u001a\u00020\tHÆ\u0003J\t\u0010\u000b\u001a\u00020\u0007HÆ\u0003J\t\u0010\f\u001a\u00020\u0007HÆ\u0003J\t\u0010\r\u001a\u00020\u0007HÆ\u0003J\t\u0010\u000e\u001a\u00020\tHÆ\u0003J\t\u0010\u000f\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0010\u001a\u00020\tHÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0019HÆ\u0003J»\u0001\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u001d\u001a\u00020\t2\b\b\u0002\u0010\u001e\u001a\u00020\u00072\b\b\u0002\u0010\u001f\u001a\u00020\u00072\b\b\u0002\u0010 \u001a\u00020\u00072\b\b\u0002\u0010!\u001a\u00020\t2\b\b\u0002\u0010\"\u001a\u00020\u00072\b\b\u0002\u0010#\u001a\u00020\t2\b\b\u0002\u0010$\u001a\u00020\u00052\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010'\u001a\u00020\u00052\b\b\u0002\u0010(\u001a\u00020\u00072\b\b\u0002\u0010)\u001a\u00020\t2\b\b\u0002\u0010*\u001a\u00020\u00052\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010,\u001a\u00020\u00052\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0019HÆ\u0001J\t\u00100\u001a\u00020/HÖ\u0001J\u0015\u00101\u001a\u00020\u0007*\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b1\u00102R\u0017\u0010\u001d\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001d\u00103\u001a\u0004\b4\u00105R\u0017\u0010\u001e\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u00106\u001a\u0004\b7\u00108R\u0017\u0010\u001f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u00106\u001a\u0004\b9\u00108R\u0017\u0010 \u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b \u00106\u001a\u0004\b:\u00108R\u0017\u0010!\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b!\u00103\u001a\u0004\b;\u00105R\u0017\u0010\"\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\"\u00106\u001a\u0004\b<\u00108R\u0017\u0010#\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b#\u00103\u001a\u0004\b=\u00105R\u0017\u0010$\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b$\u0010>\u001a\u0004\b?\u0010@R\u0019\u0010%\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b%\u0010A\u001a\u0004\bB\u0010CR\u0019\u0010&\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b&\u0010A\u001a\u0004\bD\u0010CR\u0017\u0010'\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b'\u0010>\u001a\u0004\bE\u0010@R\u0017\u0010(\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b(\u00106\u001a\u0004\bF\u00108R\u0017\u0010)\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b)\u00103\u001a\u0004\bG\u00105R\u0017\u0010*\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010>\u001a\u0004\bH\u0010@R\u0019\u0010+\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b+\u0010I\u001a\u0004\bJ\u0010KR\u0017\u0010,\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b,\u0010>\u001a\u0004\bL\u0010@R\u0019\u0010-\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b-\u0010I\u001a\u0004\bM\u0010K¨\u0006Q"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/HdrTransformData;", "", "Lcom/oplus/aiunit/vision/jt9;", "toHdrTransformProcessParams", "other", "", "equals", "", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "", "component9", "component10", "component11", "component12", "component13", "component14", "", "component15", "component16", "component17", "version", "tmcMode", "cameraMode", "luxIndex", "faceLumaRatio", "faceNum", "zoomFactor", "gammaEnable", "hlgDstGammaTable", "srgbDstGammaTable", "sharpenEnable", "sharpenRadius", "sharpenSigma", "lutEnable", "ccmData", "lightUpEnable", "imageCoeff", "copy", "", "toString", "toInt", "(Ljava/lang/Boolean;)I", Const.IPU_FILTER_RANG_TYPE_DEFAULT, "getVersion", "()F", "I", "getTmcMode", "()I", "getCameraMode", "getLuxIndex", "getFaceLumaRatio", "getFaceNum", "getZoomFactor", "Z", "getGammaEnable", "()Z", "[I", "getHlgDstGammaTable", "()[I", "getSrgbDstGammaTable", "getSharpenEnable", "getSharpenRadius", "getSharpenSigma", "getLutEnable", "[F", "getCcmData", "()[F", "getLightUpEnable", "getImageCoeff", "<init>", "(FIIIFIFZ[I[IZIFZ[FZ[F)V", "Companion", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class HdrTransformData {
    public static final Companion Companion = new Companion(null);
    public static final int DISABLE_VALUE = 0;
    public static final int ENABLE_VALUE = 1;
    private static final String TAG = "HdrTransformData";
    private final int cameraMode;
    private final float[] ccmData;
    private final float faceLumaRatio;
    private final int faceNum;
    private final boolean gammaEnable;
    private final int[] hlgDstGammaTable;
    private final float[] imageCoeff;
    private final boolean lightUpEnable;
    private final boolean lutEnable;
    private final int luxIndex;
    private final boolean sharpenEnable;
    private final int sharpenRadius;
    private final float sharpenSigma;
    private final int[] srgbDstGammaTable;
    private final int tmcMode;
    private final float version;
    private final float zoomFactor;

    /* compiled from: HdrTransformData.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/HdrTransformData$Companion;", "", "()V", "DISABLE_VALUE", "", "ENABLE_VALUE", "TAG", "", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public HdrTransformData() {
        this(0.0f, 0, 0, 0, 0.0f, 0, 0.0f, false, null, null, false, 0, 0.0f, false, null, false, null, 131071, null);
    }

    private final int toInt(Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return 1;
        }
        return 0;
    }

    public final float component1() {
        return this.version;
    }

    public final int[] component10() {
        return this.srgbDstGammaTable;
    }

    public final boolean component11() {
        return this.sharpenEnable;
    }

    public final int component12() {
        return this.sharpenRadius;
    }

    public final float component13() {
        return this.sharpenSigma;
    }

    public final boolean component14() {
        return this.lutEnable;
    }

    public final float[] component15() {
        return this.ccmData;
    }

    public final boolean component16() {
        return this.lightUpEnable;
    }

    public final float[] component17() {
        return this.imageCoeff;
    }

    public final int component2() {
        return this.tmcMode;
    }

    public final int component3() {
        return this.cameraMode;
    }

    public final int component4() {
        return this.luxIndex;
    }

    public final float component5() {
        return this.faceLumaRatio;
    }

    public final int component6() {
        return this.faceNum;
    }

    public final float component7() {
        return this.zoomFactor;
    }

    public final boolean component8() {
        return this.gammaEnable;
    }

    public final int[] component9() {
        return this.hlgDstGammaTable;
    }

    public final HdrTransformData copy(float f, int i, int i2, int i3, float f2, int i4, float f3, boolean z, int[] iArr, int[] iArr2, boolean z2, int i5, float f4, boolean z3, float[] fArr, boolean z4, float[] fArr2) {
        return new HdrTransformData(f, i, i2, i3, f2, i4, f3, z, iArr, iArr2, z2, i5, f4, z3, fArr, z4, fArr2);
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(HdrTransformData.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.tbluniformeditor.plugins.portraitblur.data.HdrTransformData");
        HdrTransformData hdrTransformData = (HdrTransformData) obj;
        if (this.version == hdrTransformData.version) {
            z = true;
        } else {
            z = false;
        }
        if (!z || this.tmcMode != hdrTransformData.tmcMode || this.cameraMode != hdrTransformData.cameraMode || this.luxIndex != hdrTransformData.luxIndex) {
            return false;
        }
        if (this.faceLumaRatio == hdrTransformData.faceLumaRatio) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 || this.faceNum != hdrTransformData.faceNum) {
            return false;
        }
        if (this.zoomFactor == hdrTransformData.zoomFactor) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3 || this.gammaEnable != hdrTransformData.gammaEnable) {
            return false;
        }
        int[] iArr = this.hlgDstGammaTable;
        if (iArr != null) {
            int[] iArr2 = hdrTransformData.hlgDstGammaTable;
            if (iArr2 == null || !Arrays.equals(iArr, iArr2)) {
                return false;
            }
        } else if (hdrTransformData.hlgDstGammaTable != null) {
            return false;
        }
        int[] iArr3 = this.srgbDstGammaTable;
        if (iArr3 != null) {
            int[] iArr4 = hdrTransformData.srgbDstGammaTable;
            if (iArr4 == null || !Arrays.equals(iArr3, iArr4)) {
                return false;
            }
        } else if (hdrTransformData.srgbDstGammaTable != null) {
            return false;
        }
        if (this.sharpenEnable != hdrTransformData.sharpenEnable || this.sharpenRadius != hdrTransformData.sharpenRadius) {
            return false;
        }
        if (this.sharpenSigma == hdrTransformData.sharpenSigma) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (!z4 || this.lutEnable != hdrTransformData.lutEnable) {
            return false;
        }
        float[] fArr = this.ccmData;
        if (fArr != null) {
            float[] fArr2 = hdrTransformData.ccmData;
            if (fArr2 == null || !Arrays.equals(fArr, fArr2)) {
                return false;
            }
        } else if (hdrTransformData.ccmData != null) {
            return false;
        }
        if (this.lightUpEnable != hdrTransformData.lightUpEnable) {
            return false;
        }
        float[] fArr3 = this.imageCoeff;
        if (fArr3 != null) {
            float[] fArr4 = hdrTransformData.imageCoeff;
            if (fArr4 == null || !Arrays.equals(fArr3, fArr4)) {
                return false;
            }
        } else if (hdrTransformData.imageCoeff != null) {
            return false;
        }
        return true;
    }

    public final int getCameraMode() {
        return this.cameraMode;
    }

    public final float[] getCcmData() {
        return this.ccmData;
    }

    public final float getFaceLumaRatio() {
        return this.faceLumaRatio;
    }

    public final int getFaceNum() {
        return this.faceNum;
    }

    public final boolean getGammaEnable() {
        return this.gammaEnable;
    }

    public final int[] getHlgDstGammaTable() {
        return this.hlgDstGammaTable;
    }

    public final float[] getImageCoeff() {
        return this.imageCoeff;
    }

    public final boolean getLightUpEnable() {
        return this.lightUpEnable;
    }

    public final boolean getLutEnable() {
        return this.lutEnable;
    }

    public final int getLuxIndex() {
        return this.luxIndex;
    }

    public final boolean getSharpenEnable() {
        return this.sharpenEnable;
    }

    public final int getSharpenRadius() {
        return this.sharpenRadius;
    }

    public final float getSharpenSigma() {
        return this.sharpenSigma;
    }

    public final int[] getSrgbDstGammaTable() {
        return this.srgbDstGammaTable;
    }

    public final int getTmcMode() {
        return this.tmcMode;
    }

    public final float getVersion() {
        return this.version;
    }

    public final float getZoomFactor() {
        return this.zoomFactor;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int a2 = rd5.a(this.gammaEnable, ym4.a(this.zoomFactor, (ym4.a(this.faceLumaRatio, ((((((Float.hashCode(this.version) * 31) + this.tmcMode) * 31) + this.cameraMode) * 31) + this.luxIndex) * 31, 31) + this.faceNum) * 31, 31), 31);
        int[] iArr = this.hlgDstGammaTable;
        int i4 = 0;
        if (iArr != null) {
            i = Arrays.hashCode(iArr);
        } else {
            i = 0;
        }
        int i5 = (a2 + i) * 31;
        int[] iArr2 = this.srgbDstGammaTable;
        if (iArr2 != null) {
            i2 = Arrays.hashCode(iArr2);
        } else {
            i2 = 0;
        }
        int a3 = rd5.a(this.lutEnable, ym4.a(this.sharpenSigma, (rd5.a(this.sharpenEnable, (i5 + i2) * 31, 31) + this.sharpenRadius) * 31, 31), 31);
        float[] fArr = this.ccmData;
        if (fArr != null) {
            i3 = Arrays.hashCode(fArr);
        } else {
            i3 = 0;
        }
        int a4 = rd5.a(this.lightUpEnable, (a3 + i3) * 31, 31);
        float[] fArr2 = this.imageCoeff;
        if (fArr2 != null) {
            i4 = Arrays.hashCode(fArr2);
        }
        return a4 + i4;
    }

    public final jt9 toHdrTransformProcessParams() {
        cj0.m(TAG, "[toHdrTransformProcessParams] hdrTransformData:" + this, null);
        jt9 jt9 = new jt9();
        jt9.c = this.version;
        jt9.d = this.tmcMode;
        jt9.e = this.cameraMode;
        jt9.f = this.luxIndex;
        jt9.g = this.faceLumaRatio;
        jt9.h = this.faceNum;
        jt9.i = this.zoomFactor;
        jt9.j = toInt(Boolean.valueOf(this.gammaEnable));
        jt9.k = toInt(Boolean.valueOf(this.sharpenEnable));
        jt9.l = this.sharpenRadius;
        jt9.m = this.sharpenSigma;
        jt9.n = toInt(Boolean.valueOf(this.lutEnable));
        jt9.o = this.hlgDstGammaTable;
        jt9.p = this.srgbDstGammaTable;
        jt9.q = this.ccmData;
        jt9.r = this.lightUpEnable ? 1 : 0;
        jt9.s = this.imageCoeff;
        return jt9;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("HdrTransformData(version=");
        sb.append(this.version);
        sb.append(", tmcMode=");
        sb.append(this.tmcMode);
        sb.append(", cameraMode=");
        sb.append(this.cameraMode);
        sb.append(", luxIndex=");
        sb.append(this.luxIndex);
        sb.append(", faceLumaRatio=");
        sb.append(this.faceLumaRatio);
        sb.append(", faceNum=");
        sb.append(this.faceNum);
        sb.append(", zoomFactor=");
        sb.append(this.zoomFactor);
        sb.append(", gammaEnable=");
        sb.append(this.gammaEnable);
        sb.append(", hlgDstGammaTable=");
        dl2.b(this.hlgDstGammaTable, sb, ", srgbDstGammaTable=");
        dl2.b(this.srgbDstGammaTable, sb, ", sharpenEnable=");
        sb.append(this.sharpenEnable);
        sb.append(", sharpenRadius=");
        sb.append(this.sharpenRadius);
        sb.append(", sharpenSigma=");
        sb.append(this.sharpenSigma);
        sb.append(", lutEnable=");
        sb.append(this.lutEnable);
        sb.append(", ccmData=");
        zd8.a(this.ccmData, sb, ", lightUpEnable=");
        sb.append(this.lightUpEnable);
        sb.append(", imageCoeff=");
        sb.append(Arrays.toString(this.imageCoeff));
        sb.append(')');
        return sb.toString();
    }

    public HdrTransformData(float f, int i, int i2, int i3, float f2, int i4, float f3, boolean z, int[] iArr, int[] iArr2, boolean z2, int i5, float f4, boolean z3, float[] fArr, boolean z4, float[] fArr2) {
        this.version = f;
        this.tmcMode = i;
        this.cameraMode = i2;
        this.luxIndex = i3;
        this.faceLumaRatio = f2;
        this.faceNum = i4;
        this.zoomFactor = f3;
        this.gammaEnable = z;
        this.hlgDstGammaTable = iArr;
        this.srgbDstGammaTable = iArr2;
        this.sharpenEnable = z2;
        this.sharpenRadius = i5;
        this.sharpenSigma = f4;
        this.lutEnable = z3;
        this.ccmData = fArr;
        this.lightUpEnable = z4;
        this.imageCoeff = fArr2;
    }

    public /* synthetic */ HdrTransformData(float f, int i, int i2, int i3, float f2, int i4, float f3, boolean z, int[] iArr, int[] iArr2, boolean z2, int i5, float f4, boolean z3, float[] fArr, boolean z4, float[] fArr2, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? 0.0f : f, (i6 & 2) != 0 ? 0 : i, (i6 & 4) != 0 ? 0 : i2, (i6 & 8) != 0 ? 0 : i3, (i6 & 16) != 0 ? 0.0f : f2, (i6 & 32) != 0 ? 0 : i4, (i6 & 64) != 0 ? 0.0f : f3, (i6 & 128) != 0 ? false : z, (i6 & 256) != 0 ? null : iArr, (i6 & 512) != 0 ? null : iArr2, (i6 & 1024) != 0 ? false : z2, (i6 & 2048) != 0 ? 0 : i5, (i6 & 4096) != 0 ? 0.0f : f4, (i6 & 8192) != 0 ? false : z3, (i6 & 16384) != 0 ? null : fArr, (i6 & 32768) != 0 ? false : z4, (i6 & 65536) != 0 ? null : fArr2);
    }
}
