package com.oplus.gallery.foundation.codec.extend.portraitblur;

import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.l65;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FaceCoordStruct.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0002\b%\b\b\u0018\u0000 12\u00020\u0001:\u00012B=\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0011\u001a\u00020\t\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b/\u00100J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004J\t\u0010\b\u001a\u00020\u0007HÆ\u0003J\t\u0010\n\u001a\u00020\tHÆ\u0003J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\t\u0010\u000f\u001a\u00020\u000eHÆ\u0003JF\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\t2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0014\u001a\u00020\u000eHÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0017\u001a\u00020\tHÖ\u0001J\u0013\u0010\u0019\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0010\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0011\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R$\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010$\u001a\u0004\b%\u0010\f\"\u0004\b&\u0010'R$\u0010\u0013\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010$\u001a\u0004\b(\u0010\f\"\u0004\b)\u0010'R\"\u0010\u0014\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00063"}, d2 = {"Lcom/oplus/gallery/foundation/codec/extend/portraitblur/FaceCoordData;", "", "", "toString", "", "isRear", "isSupportMeshWarp", "", "component1", "", "component2", "component3", "()Ljava/lang/Integer;", "component4", "", "component5", "version", "faceNum", "type", "triangleNum", "facecCoordArray", "copy", "(FILjava/lang/Integer;Ljava/lang/Integer;[F)Lcom/oplus/gallery/foundation/codec/extend/portraitblur/FaceCoordData;", "hashCode", "other", "equals", Const.IPU_FILTER_RANG_TYPE_DEFAULT, "getVersion", "()F", "setVersion", "(F)V", "I", "getFaceNum", "()I", "setFaceNum", "(I)V", "Ljava/lang/Integer;", "getType", "setType", "(Ljava/lang/Integer;)V", "getTriangleNum", "setTriangleNum", "[F", "getFacecCoordArray", "()[F", "setFacecCoordArray", "([F)V", "<init>", "(FILjava/lang/Integer;Ljava/lang/Integer;[F)V", "Companion", com.baidu.mapauto.auth.net.a.b, "libcodec_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FaceCoordData {
    public static final a Companion = new a();
    public static final int TRIANGLE_DEFAULT_NUM = 488;
    public static final float VERSION_SUPPORT_FONT_MESH = 2.0f;
    private int faceNum;
    private float[] facecCoordArray;
    private Integer triangleNum;
    private Integer type;
    private float version;

    /* compiled from: FaceCoordStruct.kt */
    /* loaded from: classes9.dex */
    public static final class a {
    }

    public FaceCoordData() {
        this(0.0f, 0, null, null, null, 31, null);
    }

    public static /* synthetic */ FaceCoordData copy$default(FaceCoordData faceCoordData, float f, int i, Integer num, Integer num2, float[] fArr, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f = faceCoordData.version;
        }
        if ((i2 & 2) != 0) {
            i = faceCoordData.faceNum;
        }
        if ((i2 & 4) != 0) {
            num = faceCoordData.type;
        }
        if ((i2 & 8) != 0) {
            num2 = faceCoordData.triangleNum;
        }
        if ((i2 & 16) != 0) {
            fArr = faceCoordData.facecCoordArray;
        }
        return faceCoordData.copy(f, i, num, num2, fArr);
    }

    public final float component1() {
        return this.version;
    }

    public final int component2() {
        return this.faceNum;
    }

    public final Integer component3() {
        return this.type;
    }

    public final Integer component4() {
        return this.triangleNum;
    }

    public final float[] component5() {
        return this.facecCoordArray;
    }

    public final FaceCoordData copy(float f, int i, Integer num, Integer num2, float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, "facecCoordArray");
        return new FaceCoordData(f, i, num, num2, fArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FaceCoordData)) {
            return false;
        }
        FaceCoordData faceCoordData = (FaceCoordData) obj;
        if (Float.compare(this.version, faceCoordData.version) == 0 && this.faceNum == faceCoordData.faceNum && Intrinsics.areEqual(this.type, faceCoordData.type) && Intrinsics.areEqual(this.triangleNum, faceCoordData.triangleNum) && Intrinsics.areEqual(this.facecCoordArray, faceCoordData.facecCoordArray)) {
            return true;
        }
        return false;
    }

    public final int getFaceNum() {
        return this.faceNum;
    }

    public final float[] getFacecCoordArray() {
        return this.facecCoordArray;
    }

    public final Integer getTriangleNum() {
        return this.triangleNum;
    }

    public final Integer getType() {
        return this.type;
    }

    public final float getVersion() {
        return this.version;
    }

    public int hashCode() {
        int i;
        int a2 = l65.a(this.faceNum, Float.hashCode(this.version) * 31, 31);
        Integer num = this.type;
        int i2 = 0;
        if (num == null) {
            i = 0;
        } else {
            i = num.hashCode();
        }
        int i3 = (a2 + i) * 31;
        Integer num2 = this.triangleNum;
        if (num2 != null) {
            i2 = num2.hashCode();
        }
        return Arrays.hashCode(this.facecCoordArray) + ((i3 + i2) * 31);
    }

    public final boolean isSupportMeshWarp(FaceCoordData faceCoordData, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(faceCoordData, "<this>");
        if ((!z && faceCoordData.version < 2.0f) || faceCoordData.faceNum <= 0) {
            return false;
        }
        if (faceCoordData.facecCoordArray.length == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            return true;
        }
        return false;
    }

    public final void setFaceNum(int i) {
        this.faceNum = i;
    }

    public final void setFacecCoordArray(float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, "<set-?>");
        this.facecCoordArray = fArr;
    }

    public final void setTriangleNum(Integer num) {
        this.triangleNum = num;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public final void setVersion(float f) {
        this.version = f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FaceCoordData{ version: ");
        sb.append(this.version);
        sb.append(", faceNum: ");
        sb.append(this.faceNum);
        sb.append(", type: ");
        sb.append(this.type);
        sb.append(", triangleNum: ");
        sb.append(this.triangleNum);
        sb.append(", facecCoordArray.size: ");
        return cic.a(sb, this.facecCoordArray.length, " }");
    }

    public FaceCoordData(float f, int i, Integer num, Integer num2, float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, "facecCoordArray");
        this.version = f;
        this.faceNum = i;
        this.type = num;
        this.triangleNum = num2;
        this.facecCoordArray = fArr;
    }

    public /* synthetic */ FaceCoordData(float f, int i, Integer num, Integer num2, float[] fArr, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0.0f : f, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? 0 : num, (i2 & 8) != 0 ? 488 : num2, (i2 & 16) != 0 ? new float[0] : fArr);
    }
}
