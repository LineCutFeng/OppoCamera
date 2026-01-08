package com.oplus.vfxsdk.common;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.fu;
import com.oplus.aiunit.vision.xdo;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: COEParse.kt */
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B?\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\tJ\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0016\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJP\u0010\u0016\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0006HÖ\u0001R\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0010\u0010\u000bR\u0019\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0011\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/oplus/vfxsdk/common/TransformData;", "", "layout", "", "", "layout_expr", "", "scale", FFmpegMediaMetadataRetriever.METADATA_KEY_VIDEO_ROTATION, "([Ljava/lang/Float;[Ljava/lang/String;[Ljava/lang/Float;[Ljava/lang/Float;)V", "getLayout", "()[Ljava/lang/Float;", "[Ljava/lang/Float;", "getLayout_expr", "()[Ljava/lang/String;", "[Ljava/lang/String;", "getRotate", "getScale", "component1", "component2", "component3", "component4", "copy", "([Ljava/lang/Float;[Ljava/lang/String;[Ljava/lang/Float;[Ljava/lang/Float;)Lcom/oplus/vfxsdk/common/TransformData;", "equals", "", "other", "hashCode", "", "toString", "coecommon.1.2.2_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class TransformData {
    private final Float[] layout;
    private final String[] layout_expr;
    private final Float[] rotate;
    private final Float[] scale;

    public TransformData(Float[] fArr, String[] strArr, Float[] fArr2, Float[] fArr3) {
        Intrinsics.checkNotNullParameter(fArr, "layout");
        Intrinsics.checkNotNullParameter(fArr2, "scale");
        Intrinsics.checkNotNullParameter(fArr3, FFmpegMediaMetadataRetriever.METADATA_KEY_VIDEO_ROTATION);
        this.layout = fArr;
        this.layout_expr = strArr;
        this.scale = fArr2;
        this.rotate = fArr3;
    }

    public static /* synthetic */ TransformData copy$default(TransformData transformData, Float[] fArr, String[] strArr, Float[] fArr2, Float[] fArr3, int i, Object obj) {
        if ((i & 1) != 0) {
            fArr = transformData.layout;
        }
        if ((i & 2) != 0) {
            strArr = transformData.layout_expr;
        }
        if ((i & 4) != 0) {
            fArr2 = transformData.scale;
        }
        if ((i & 8) != 0) {
            fArr3 = transformData.rotate;
        }
        return transformData.copy(fArr, strArr, fArr2, fArr3);
    }

    public final Float[] component1() {
        return this.layout;
    }

    public final String[] component2() {
        return this.layout_expr;
    }

    public final Float[] component3() {
        return this.scale;
    }

    public final Float[] component4() {
        return this.rotate;
    }

    public final TransformData copy(Float[] fArr, String[] strArr, Float[] fArr2, Float[] fArr3) {
        Intrinsics.checkNotNullParameter(fArr, "layout");
        Intrinsics.checkNotNullParameter(fArr2, "scale");
        Intrinsics.checkNotNullParameter(fArr3, FFmpegMediaMetadataRetriever.METADATA_KEY_VIDEO_ROTATION);
        return new TransformData(fArr, strArr, fArr2, fArr3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TransformData)) {
            return false;
        }
        TransformData transformData = (TransformData) obj;
        if (Intrinsics.areEqual(this.layout, transformData.layout) && Intrinsics.areEqual(this.layout_expr, transformData.layout_expr) && Intrinsics.areEqual(this.scale, transformData.scale) && Intrinsics.areEqual(this.rotate, transformData.rotate)) {
            return true;
        }
        return false;
    }

    public final Float[] getLayout() {
        return this.layout;
    }

    public final String[] getLayout_expr() {
        return this.layout_expr;
    }

    public final Float[] getRotate() {
        return this.rotate;
    }

    public final Float[] getScale() {
        return this.scale;
    }

    public int hashCode() {
        int i;
        int hashCode = Arrays.hashCode(this.layout) * 31;
        String[] strArr = this.layout_expr;
        if (strArr == null) {
            i = 0;
        } else {
            i = Arrays.hashCode(strArr);
        }
        return ((((hashCode + i) * 31) + Arrays.hashCode(this.scale)) * 31) + Arrays.hashCode(this.rotate);
    }

    public String toString() {
        String arrays = Arrays.toString(this.layout);
        String arrays2 = Arrays.toString(this.layout_expr);
        return fu.a(xdo.a("TransformData(layout=", arrays, ", layout_expr=", arrays2, ", scale="), Arrays.toString(this.scale), ", rotate=", Arrays.toString(this.rotate), ")");
    }
}
