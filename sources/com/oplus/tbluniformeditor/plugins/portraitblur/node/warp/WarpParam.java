package com.oplus.tbluniformeditor.plugins.portraitblur.node.warp;

import com.oplus.aiunit.vision.cj0;
import com.oplus.tbluniformeditor.plugins.portraitblur.data.MeshType;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: WarpParam.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0015\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\b\b\u0018\u0000 12\u00020\u0001:\u00011B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003J;\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\nH\u0002J\u0010\u0010\"\u001a\u00020 2\u0006\u0010!\u001a\u00020\nH\u0002J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010&\u001a\u00020\u0005H\u0002J\u0006\u0010'\u001a\u00020\nJ\b\u0010(\u001a\u00020\u0005H\u0002J\u0006\u0010)\u001a\u00020\u0005J\b\u0010*\u001a\u00020\u0005H\u0002J\b\u0010+\u001a\u00020\u0005H\u0016J\u0006\u0010,\u001a\u00020$J\u000e\u0010-\u001a\u00020$2\u0006\u0010.\u001a\u00020$J\t\u0010/\u001a\u000200HÖ\u0001R\u001a\u0010\t\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u00062"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/warp/WarpParam;", "", "version", "", "faceNum", "", "type", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/MeshType;", "triangleNum", "faceCoordinateArray", "", "(FILcom/oplus/tbluniformeditor/plugins/portraitblur/data/MeshType;I[F)V", "getFaceCoordinateArray", "()[F", "setFaceCoordinateArray", "([F)V", "getFaceNum", "()I", "getTriangleNum", "getType", "()Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/MeshType;", "getVersion", "()F", "setVersion", "(F)V", "component1", "component2", "component3", "component4", "component5", "copy", "copyFaceCoordinatesFB", "", "allCoordinates", "copyFaceCoordinatesFDC", "equals", "", "other", "getCoordinateMaxLen", "getCoordinatesVertices", "getMeshOneFaceCoordinateVertexNum", "getTrianglesCount", "getVertexNum", "hashCode", "isCoordinateDataValid", "isSupportMeshWarp", "isRear", "toString", "", "Companion", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class WarpParam {
    private static final int BACKGROUND_TRIANGLE = 2;
    private static final int BACKGROUND_VERTEX_NUM = 24;
    public static final Companion Companion = new Companion(null);
    private static final int MAX_FACE_NUM = 3;
    private static final String TAG = "WarpParam";
    private static final float TRANSLATE_VALUE = 1.0f;
    private static final int TRIANGLE_COORD = 4;
    private static final int TRIANGLE_VERTEX = 3;
    private static final float VERSION_SUPPORT_FONT_MESH = 2.0f;
    private float[] faceCoordinateArray;
    private final int faceNum;
    private final int triangleNum;
    private final MeshType type;
    private float version;

    /* compiled from: WarpParam.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nXT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nXT¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/warp/WarpParam$Companion;", "", "()V", "BACKGROUND_TRIANGLE", "", "BACKGROUND_VERTEX_NUM", "MAX_FACE_NUM", "TAG", "", "TRANSLATE_VALUE", "", "TRIANGLE_COORD", "TRIANGLE_VERTEX", "VERSION_SUPPORT_FONT_MESH", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: WarpParam.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MeshType.values().length];
            try {
                iArr[MeshType.FB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MeshType.FDC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public WarpParam(float f, int i, MeshType meshType, int i2, float[] fArr) {
        Intrinsics.checkNotNullParameter(meshType, "type");
        Intrinsics.checkNotNullParameter(fArr, "faceCoordinateArray");
        this.version = f;
        this.faceNum = i;
        this.type = meshType;
        this.triangleNum = i2;
        this.faceCoordinateArray = fArr;
    }

    public static /* synthetic */ WarpParam copy$default(WarpParam warpParam, float f, int i, MeshType meshType, int i2, float[] fArr, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            f = warpParam.version;
        }
        if ((i3 & 2) != 0) {
            i = warpParam.faceNum;
        }
        if ((i3 & 4) != 0) {
            meshType = warpParam.type;
        }
        if ((i3 & 8) != 0) {
            i2 = warpParam.triangleNum;
        }
        if ((i3 & 16) != 0) {
            fArr = warpParam.faceCoordinateArray;
        }
        return warpParam.copy(f, i, meshType, i2, fArr);
    }

    private final void copyFaceCoordinatesFB(float[] fArr) {
        System.arraycopy(this.faceCoordinateArray, 0, fArr, 0, 24);
        int meshOneFaceCoordinateVertexNum = getMeshOneFaceCoordinateVertexNum();
        int i = this.faceNum;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = (i2 * meshOneFaceCoordinateVertexNum) + 24;
            int i4 = ((meshOneFaceCoordinateVertexNum + 24) * i2) + 24;
            for (int i5 = 0; i5 < meshOneFaceCoordinateVertexNum; i5++) {
                fArr[i3 + i5] = this.faceCoordinateArray[i4 + i5];
            }
        }
        cj0.c(TAG, "[copyCoordinatesToBuffer], MeshType.FB oneFaceCoordinateVertexNum = " + meshOneFaceCoordinateVertexNum);
    }

    private final void copyFaceCoordinatesFDC(float[] fArr) {
        int length = fArr.length;
        float[] fArr2 = this.faceCoordinateArray;
        if (length == fArr2.length) {
            System.arraycopy(fArr2, 0, fArr, 0, fArr2.length);
            return;
        }
        cj0.f(TAG, "[copyCoordinatesToBuffer], MeshType.FDC faceCoordinateArray size error ,target: " + fArr.length + ", actually: " + this.faceCoordinateArray.length, null);
    }

    private final int getCoordinateMaxLen() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.type.ordinal()];
        if (i == 1) {
            return (this.triangleNum + 2) * RangesKt.coerceAtMost(this.faceNum, 3) * 3 * 4;
        } else if (i == 2) {
            return this.triangleNum * 12;
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    private final int getMeshOneFaceCoordinateVertexNum() {
        return this.triangleNum * 12;
    }

    private final int getVertexNum() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.type.ordinal()];
        if (i == 1) {
            return (this.triangleNum + 2) * RangesKt.coerceAtMost(this.faceNum, 3) * 3;
        } else if (i == 2) {
            return this.triangleNum * 3;
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    public final float component1() {
        return this.version;
    }

    public final int component2() {
        return this.faceNum;
    }

    public final MeshType component3() {
        return this.type;
    }

    public final int component4() {
        return this.triangleNum;
    }

    public final float[] component5() {
        return this.faceCoordinateArray;
    }

    public final WarpParam copy(float f, int i, MeshType meshType, int i2, float[] fArr) {
        Intrinsics.checkNotNullParameter(meshType, "type");
        Intrinsics.checkNotNullParameter(fArr, "faceCoordinateArray");
        return new WarpParam(f, i, meshType, i2, fArr);
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        boolean z;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(WarpParam.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.tbluniformeditor.plugins.portraitblur.node.warp.WarpParam");
        WarpParam warpParam = (WarpParam) obj;
        if (this.version == warpParam.version) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.faceNum == warpParam.faceNum && this.type == warpParam.type && this.triangleNum == warpParam.triangleNum && Arrays.equals(this.faceCoordinateArray, warpParam.faceCoordinateArray)) {
            return true;
        }
        return false;
    }

    public final float[] getCoordinatesVertices() {
        float f;
        int coordinateMaxLen = getCoordinateMaxLen();
        float[] fArr = new float[coordinateMaxLen];
        int i = WhenMappings.$EnumSwitchMapping$0[this.type.ordinal()];
        if (i == 1) {
            copyFaceCoordinatesFB(fArr);
        } else if (i == 2) {
            copyFaceCoordinatesFDC(fArr);
        }
        int vertexNum = getVertexNum();
        cj0.c(TAG, "[copyCoordinatesToBuffer], vertexNum = " + vertexNum);
        float[] fArr2 = new float[coordinateMaxLen];
        for (int i2 = 0; i2 < vertexNum; i2++) {
            int i3 = i2 * 4;
            for (int i4 = 0; i4 < 2; i4++) {
                if (i4 == 0) {
                    f = (fArr[i3 + i4] + 1.0f) / ((float) 2);
                } else {
                    f = ((float) 1) - ((fArr[i3 + i4] + 1.0f) / ((float) 2));
                }
                fArr2[i3 + i4] = f;
                int i5 = i3 + 2 + i4;
                fArr2[i5] = fArr[i5];
            }
        }
        return fArr2;
    }

    public final float[] getFaceCoordinateArray() {
        return this.faceCoordinateArray;
    }

    public final int getFaceNum() {
        return this.faceNum;
    }

    public final int getTriangleNum() {
        return this.triangleNum;
    }

    public final int getTrianglesCount() {
        int i;
        int i2 = WhenMappings.$EnumSwitchMapping$0[this.type.ordinal()];
        if (i2 == 1) {
            i = (this.triangleNum * this.faceNum) + 2;
        } else if (i2 == 2) {
            i = this.triangleNum;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return i * 3;
    }

    public final MeshType getType() {
        return this.type;
    }

    public final float getVersion() {
        return this.version;
    }

    public int hashCode() {
        int hashCode = this.type.hashCode();
        return Arrays.hashCode(this.faceCoordinateArray) + ((((hashCode + (((Float.hashCode(this.version) * 31) + this.faceNum) * 31)) * 31) + this.triangleNum) * 31);
    }

    public final boolean isCoordinateDataValid() {
        boolean z;
        boolean z2;
        int i = WhenMappings.$EnumSwitchMapping$0[this.type.ordinal()];
        if (i != 1) {
            if (i == 2) {
                if (this.faceCoordinateArray.length == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    return false;
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else if (this.faceNum <= 0) {
            return false;
        } else {
            if (this.faceCoordinateArray.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!(!z)) {
                return false;
            }
        }
        return true;
    }

    public final boolean isSupportMeshWarp(boolean z) {
        boolean z2;
        if ((!z && this.version < 2.0f) || this.faceNum <= 0) {
            return false;
        }
        if (this.faceCoordinateArray.length == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            return true;
        }
        return false;
    }

    public final void setFaceCoordinateArray(float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, "<set-?>");
        this.faceCoordinateArray = fArr;
    }

    public final void setVersion(float f) {
        this.version = f;
    }

    public String toString() {
        return "WarpParam(version=" + this.version + ", faceNum=" + this.faceNum + ", type=" + this.type + ", triangleNum=" + this.triangleNum + ", faceCoordinateArray=" + Arrays.toString(this.faceCoordinateArray) + ')';
    }

    public /* synthetic */ WarpParam(float f, int i, MeshType meshType, int i2, float[] fArr, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, i, meshType, i2, (i3 & 16) != 0 ? new float[0] : fArr);
    }
}
