package com.oplus.tbluniformeditor.plugins.portraitblur.data;

import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.l65;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: FaceCoordData.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u0006\u0010\u0013\u001a\u00020\u0014J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/FaceCoordData;", "", "version", "", "faceNum", "", "type", "triangleNum", "(FIII)V", "getFaceNum", "()I", "getTriangleNum", "getType", "getVersion", "()F", "component1", "component2", "component3", "component4", "convertCoordinateType", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/MeshType;", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class FaceCoordData {
    public static final Companion Companion = new Companion(null);
    public static final int TRIANGLE_DEFAULT_NUM = 488;
    private static final int TYPE_MESH_FB = 0;
    private static final int TYPE_MESH_FDC = 1;
    private final int faceNum;
    private final int triangleNum;
    private final int type;
    private final float version;

    /* compiled from: FaceCoordData.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/FaceCoordData$Companion;", "", "()V", "TRIANGLE_DEFAULT_NUM", "", "TYPE_MESH_FB", "TYPE_MESH_FDC", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public FaceCoordData() {
        this(0.0f, 0, 0, 0, 15, null);
    }

    public static /* synthetic */ FaceCoordData copy$default(FaceCoordData faceCoordData, float f, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            f = faceCoordData.version;
        }
        if ((i4 & 2) != 0) {
            i = faceCoordData.faceNum;
        }
        if ((i4 & 4) != 0) {
            i2 = faceCoordData.type;
        }
        if ((i4 & 8) != 0) {
            i3 = faceCoordData.triangleNum;
        }
        return faceCoordData.copy(f, i, i2, i3);
    }

    public final float component1() {
        return this.version;
    }

    public final int component2() {
        return this.faceNum;
    }

    public final int component3() {
        return this.type;
    }

    public final int component4() {
        return this.triangleNum;
    }

    public final MeshType convertCoordinateType() {
        int i = this.type;
        if (i == 0) {
            return MeshType.FB;
        }
        if (i != 1) {
            return MeshType.FB;
        }
        return MeshType.FDC;
    }

    public final FaceCoordData copy(float f, int i, int i2, int i3) {
        return new FaceCoordData(f, i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FaceCoordData)) {
            return false;
        }
        FaceCoordData faceCoordData = (FaceCoordData) obj;
        if (Float.compare(this.version, faceCoordData.version) == 0 && this.faceNum == faceCoordData.faceNum && this.type == faceCoordData.type && this.triangleNum == faceCoordData.triangleNum) {
            return true;
        }
        return false;
    }

    public final int getFaceNum() {
        return this.faceNum;
    }

    public final int getTriangleNum() {
        return this.triangleNum;
    }

    public final int getType() {
        return this.type;
    }

    public final float getVersion() {
        return this.version;
    }

    public int hashCode() {
        return Integer.hashCode(this.triangleNum) + l65.a(this.type, l65.a(this.faceNum, Float.hashCode(this.version) * 31, 31), 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FaceCoordData(version=");
        sb.append(this.version);
        sb.append(", faceNum=");
        sb.append(this.faceNum);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", triangleNum=");
        return kj1.a(sb, this.triangleNum, ')');
    }

    public FaceCoordData(float f, int i, int i2, int i3) {
        this.version = f;
        this.faceNum = i;
        this.type = i2;
        this.triangleNum = i3;
    }

    public /* synthetic */ FaceCoordData(float f, int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0.0f : f, (i4 & 2) != 0 ? 0 : i, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? 488 : i3);
    }
}
