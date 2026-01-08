package com.oplus.gallery.foundation.codec.extend;

import com.oplus.aiunit.vision.dl2;
import com.oplus.aiunit.vision.kg2;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.rd5;
import com.oplus.aiunit.vision.ym4;
import com.oplus.aiunit.vision.zd8;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HdrTransformDataStruct.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0014\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0002\b$\b\b\u0018\u0000 Q2\u00020\u0001:\u0001RB¹\u0001\u0012\b\b\u0002\u0010\u001d\u001a\u00020\b\u0012\b\b\u0002\u0010\u001e\u001a\u00020\n\u0012\b\b\u0002\u0010\u001f\u001a\u00020\n\u0012\b\b\u0002\u0010 \u001a\u00020\n\u0012\b\b\u0002\u0010!\u001a\u00020\b\u0012\b\b\u0002\u0010\"\u001a\u00020\n\u0012\b\b\u0002\u0010#\u001a\u00020\b\u0012\b\b\u0002\u0010$\u001a\u00020\u0011\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010'\u001a\u00020\u0011\u0012\b\b\u0002\u0010(\u001a\u00020\n\u0012\b\b\u0002\u0010)\u001a\u00020\b\u0012\b\b\u0002\u0010*\u001a\u00020\u0011\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0019\u0012\b\b\u0002\u0010,\u001a\u00020\u0011\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\bO\u0010PJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004J\t\u0010\t\u001a\u00020\bHÆ\u0003J\t\u0010\u000b\u001a\u00020\nHÆ\u0003J\t\u0010\f\u001a\u00020\nHÆ\u0003J\t\u0010\r\u001a\u00020\nHÆ\u0003J\t\u0010\u000e\u001a\u00020\bHÆ\u0003J\t\u0010\u000f\u001a\u00020\nHÆ\u0003J\t\u0010\u0010\u001a\u00020\bHÆ\u0003J\t\u0010\u0012\u001a\u00020\u0011HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0011HÆ\u0003J\t\u0010\u0016\u001a\u00020\nHÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\u0011HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0011HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0019HÆ\u0003J»\u0001\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u001d\u001a\u00020\b2\b\b\u0002\u0010\u001e\u001a\u00020\n2\b\b\u0002\u0010\u001f\u001a\u00020\n2\b\b\u0002\u0010 \u001a\u00020\n2\b\b\u0002\u0010!\u001a\u00020\b2\b\b\u0002\u0010\"\u001a\u00020\n2\b\b\u0002\u0010#\u001a\u00020\b2\b\b\u0002\u0010$\u001a\u00020\u00112\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010'\u001a\u00020\u00112\b\b\u0002\u0010(\u001a\u00020\n2\b\b\u0002\u0010)\u001a\u00020\b2\b\b\u0002\u0010*\u001a\u00020\u00112\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010,\u001a\u00020\u00112\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0019HÆ\u0001J\t\u00100\u001a\u00020/HÖ\u0001J\t\u00101\u001a\u00020\nHÖ\u0001J\u0013\u00103\u001a\u00020\u00112\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u001d\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001d\u00104\u001a\u0004\b5\u00106R\u0017\u0010\u001e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001e\u00107\u001a\u0004\b8\u00109R\u0017\u0010\u001f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001f\u00107\u001a\u0004\b:\u00109R\u0017\u0010 \u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b \u00107\u001a\u0004\b;\u00109R\u0017\u0010!\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b!\u00104\u001a\u0004\b<\u00106R\u0017\u0010\"\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\"\u00107\u001a\u0004\b=\u00109R\u0017\u0010#\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b#\u00104\u001a\u0004\b>\u00106R\u0017\u0010$\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b$\u0010?\u001a\u0004\b@\u0010AR\u0019\u0010%\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b%\u0010B\u001a\u0004\bC\u0010DR\u0019\u0010&\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b&\u0010B\u001a\u0004\bE\u0010DR\u0017\u0010'\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b'\u0010?\u001a\u0004\bF\u0010AR\u0017\u0010(\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b(\u00107\u001a\u0004\bG\u00109R\u0017\u0010)\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b)\u00104\u001a\u0004\bH\u00106R\u0017\u0010*\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b*\u0010?\u001a\u0004\bI\u0010AR\u0019\u0010+\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b+\u0010J\u001a\u0004\bK\u0010LR\u0017\u0010,\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b,\u0010?\u001a\u0004\bM\u0010AR\u0019\u0010-\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b-\u0010J\u001a\u0004\bN\u0010L¨\u0006S"}, d2 = {"Lcom/oplus/gallery/foundation/codec/extend/HdrTransformData;", "", "", "toBytes", "", "hlgGamma", "srgbGamma", "copyWithGamma", "", "component1", "", "component2", "component3", "component4", "component5", "component6", "component7", "", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "", "component15", "component16", "component17", "version", "tmcMode", "cameraMode", "luxIndex", "faceLumaRatio", "faceNum", "zoomFactor", "gammaEnable", "hlgDstGammaTable", "srgbDstGammaTable", "sharpenEnable", "sharpenRadius", "sharpenSigma", "lutEnable", "ccmData", "lightUpEnable", "imageCoeff", "copy", "", "toString", "hashCode", "other", "equals", Const.IPU_FILTER_RANG_TYPE_DEFAULT, "getVersion", "()F", "I", "getTmcMode", "()I", "getCameraMode", "getLuxIndex", "getFaceLumaRatio", "getFaceNum", "getZoomFactor", "Z", "getGammaEnable", "()Z", "[I", "getHlgDstGammaTable", "()[I", "getSrgbDstGammaTable", "getSharpenEnable", "getSharpenRadius", "getSharpenSigma", "getLutEnable", "[F", "getCcmData", "()[F", "getLightUpEnable", "getImageCoeff", "<init>", "(FIIIFIFZ[I[IZIFZ[FZ[F)V", "Companion", com.baidu.mapauto.auth.net.a.b, "libcodec_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class HdrTransformData {
    public static final a Companion = new a();
    public static final int DISABLE_VALUE;
    public static final int ENABLE_VALUE;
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

    /* compiled from: HdrTransformDataStruct.kt */
    /* loaded from: classes9.dex */
    public static final class a {
    }

    public HdrTransformData() {
        this(0.0f, 0, 0, 0, 0.0f, 0, 0.0f, false, null, null, false, 0, 0.0f, false, null, false, null, 131071, null);
    }

    public static /* synthetic */ HdrTransformData copy$default(HdrTransformData hdrTransformData, float f, int i, int i2, int i3, float f2, int i4, float f3, boolean z, int[] iArr, int[] iArr2, boolean z2, int i5, float f4, boolean z3, float[] fArr, boolean z4, float[] fArr2, int i6, Object obj) {
        return hdrTransformData.copy((i6 & 1) != 0 ? hdrTransformData.version : f, (i6 & 2) != 0 ? hdrTransformData.tmcMode : i, (i6 & 4) != 0 ? hdrTransformData.cameraMode : i2, (i6 & 8) != 0 ? hdrTransformData.luxIndex : i3, (i6 & 16) != 0 ? hdrTransformData.faceLumaRatio : f2, (i6 & 32) != 0 ? hdrTransformData.faceNum : i4, (i6 & 64) != 0 ? hdrTransformData.zoomFactor : f3, (i6 & 128) != 0 ? hdrTransformData.gammaEnable : z, (i6 & 256) != 0 ? hdrTransformData.hlgDstGammaTable : iArr, (i6 & 512) != 0 ? hdrTransformData.srgbDstGammaTable : iArr2, (i6 & 1024) != 0 ? hdrTransformData.sharpenEnable : z2, (i6 & 2048) != 0 ? hdrTransformData.sharpenRadius : i5, (i6 & 4096) != 0 ? hdrTransformData.sharpenSigma : f4, (i6 & 8192) != 0 ? hdrTransformData.lutEnable : z3, (i6 & 16384) != 0 ? hdrTransformData.ccmData : fArr, (i6 & 32768) != 0 ? hdrTransformData.lightUpEnable : z4, (i6 & 65536) != 0 ? hdrTransformData.imageCoeff : fArr2);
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

    public final HdrTransformData copyWithGamma(int[] iArr, int[] iArr2) {
        Intrinsics.checkNotNullParameter(iArr, "hlgGamma");
        Intrinsics.checkNotNullParameter(iArr2, "srgbGamma");
        return copy$default(this, 0.0f, 0, 0, 0, 0.0f, 0, 0.0f, true, iArr, iArr2, false, 0, 0.0f, false, null, false, null, 130175, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HdrTransformData)) {
            return false;
        }
        HdrTransformData hdrTransformData = (HdrTransformData) obj;
        if (Float.compare(this.version, hdrTransformData.version) == 0 && this.tmcMode == hdrTransformData.tmcMode && this.cameraMode == hdrTransformData.cameraMode && this.luxIndex == hdrTransformData.luxIndex && Float.compare(this.faceLumaRatio, hdrTransformData.faceLumaRatio) == 0 && this.faceNum == hdrTransformData.faceNum && Float.compare(this.zoomFactor, hdrTransformData.zoomFactor) == 0 && this.gammaEnable == hdrTransformData.gammaEnable && Intrinsics.areEqual(this.hlgDstGammaTable, hdrTransformData.hlgDstGammaTable) && Intrinsics.areEqual(this.srgbDstGammaTable, hdrTransformData.srgbDstGammaTable) && this.sharpenEnable == hdrTransformData.sharpenEnable && this.sharpenRadius == hdrTransformData.sharpenRadius && Float.compare(this.sharpenSigma, hdrTransformData.sharpenSigma) == 0 && this.lutEnable == hdrTransformData.lutEnable && Intrinsics.areEqual(this.ccmData, hdrTransformData.ccmData) && this.lightUpEnable == hdrTransformData.lightUpEnable && Intrinsics.areEqual(this.imageCoeff, hdrTransformData.imageCoeff)) {
            return true;
        }
        return false;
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
        int a2 = rd5.a(this.gammaEnable, ym4.a(this.zoomFactor, l65.a(this.faceNum, ym4.a(this.faceLumaRatio, l65.a(this.luxIndex, l65.a(this.cameraMode, l65.a(this.tmcMode, Float.hashCode(this.version) * 31, 31), 31), 31), 31), 31), 31), 31);
        int[] iArr = this.hlgDstGammaTable;
        int i4 = 0;
        if (iArr == null) {
            i = 0;
        } else {
            i = Arrays.hashCode(iArr);
        }
        int i5 = (a2 + i) * 31;
        int[] iArr2 = this.srgbDstGammaTable;
        if (iArr2 == null) {
            i2 = 0;
        } else {
            i2 = Arrays.hashCode(iArr2);
        }
        int a3 = rd5.a(this.lutEnable, ym4.a(this.sharpenSigma, l65.a(this.sharpenRadius, rd5.a(this.sharpenEnable, (i5 + i2) * 31, 31), 31), 31), 31);
        float[] fArr = this.ccmData;
        if (fArr == null) {
            i3 = 0;
        } else {
            i3 = Arrays.hashCode(fArr);
        }
        int a4 = rd5.a(this.lightUpEnable, (a3 + i3) * 31, 31);
        float[] fArr2 = this.imageCoeff;
        if (fArr2 != null) {
            i4 = Arrays.hashCode(fArr2);
        }
        return a4 + i4;
    }

    public byte[] toBytes() {
        ByteBuffer allocate = ByteBuffer.allocate(3000);
        Intrinsics.checkNotNullExpressionValue(allocate, "allocate(...)");
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        allocate.putFloat(this.version);
        allocate.putInt(this.tmcMode);
        allocate.putInt(this.cameraMode);
        allocate.putInt(this.luxIndex);
        allocate.putFloat(this.faceLumaRatio);
        allocate.putInt(this.faceNum);
        allocate.putFloat(this.zoomFactor);
        allocate.putInt(this.gammaEnable ? 1 : 0);
        int[] iArr = this.hlgDstGammaTable;
        if (iArr == null) {
            Lazy<int[]> lazy = HdrTransformDataStruct.r;
            iArr = HdrTransformDataStruct.t;
        }
        kg2.g(iArr, allocate);
        int[] iArr2 = this.srgbDstGammaTable;
        if (iArr2 == null) {
            Lazy<int[]> lazy2 = HdrTransformDataStruct.r;
            iArr2 = HdrTransformDataStruct.u;
        }
        kg2.g(iArr2, allocate);
        allocate.putInt(this.sharpenEnable ? 1 : 0);
        allocate.putInt(this.sharpenRadius);
        allocate.putFloat(this.sharpenSigma);
        allocate.putInt(this.lutEnable ? 1 : 0);
        if (this.version >= 1.1f) {
            float[] fArr = this.ccmData;
            Intrinsics.checkNotNull(fArr);
            kg2.e(allocate, fArr);
        }
        if (this.version >= 1.2f) {
            allocate.putInt(this.lightUpEnable ? 1 : 0);
            float[] fArr2 = this.imageCoeff;
            Intrinsics.checkNotNull(fArr2);
            kg2.e(allocate, fArr2);
        }
        allocate.limit(allocate.position());
        allocate.rewind();
        byte[] bArr = new byte[allocate.limit()];
        allocate.get(bArr);
        return bArr;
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
