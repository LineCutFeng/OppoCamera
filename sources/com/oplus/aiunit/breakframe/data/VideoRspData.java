package com.oplus.aiunit.breakframe.data;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.xdo;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

@Keep
/* loaded from: classes6.dex */
public final class VideoRspData {
    private final List<List<Integer>> brokenDims;
    private final String dstType;
    private final Map<String, Object> extension;
    private final String maskData;
    private final List<List<List<Integer>>> strokeCoordinates;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.List<? extends java.util.List<java.lang.Integer>> */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: java.util.List<? extends java.util.List<? extends java.util.List<java.lang.Integer>>> */
    /* JADX WARN: Multi-variable type inference failed */
    public VideoRspData(String str, String str2, List<? extends List<Integer>> list, List<? extends List<? extends List<Integer>>> list2, Map<String, ? extends Object> map) {
        this.dstType = str;
        this.maskData = str2;
        this.brokenDims = list;
        this.strokeCoordinates = list2;
        this.extension = map;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: com.oplus.aiunit.breakframe.data.VideoRspData */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VideoRspData copy$default(VideoRspData videoRspData, String str, String str2, List list, List list2, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = videoRspData.dstType;
        }
        if ((i & 2) != 0) {
            str2 = videoRspData.maskData;
        }
        if ((i & 4) != 0) {
            list = videoRspData.brokenDims;
        }
        if ((i & 8) != 0) {
            list2 = videoRspData.strokeCoordinates;
        }
        if ((i & 16) != 0) {
            map = videoRspData.extension;
        }
        return videoRspData.copy(str, str2, list, list2, map);
    }

    public final String component1() {
        return this.dstType;
    }

    public final String component2() {
        return this.maskData;
    }

    public final List<List<Integer>> component3() {
        return this.brokenDims;
    }

    public final List<List<List<Integer>>> component4() {
        return this.strokeCoordinates;
    }

    public final Map<String, Object> component5() {
        return this.extension;
    }

    public final VideoRspData copy(String str, String str2, List<? extends List<Integer>> list, List<? extends List<? extends List<Integer>>> list2, Map<String, ? extends Object> map) {
        return new VideoRspData(str, str2, list, list2, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoRspData)) {
            return false;
        }
        VideoRspData videoRspData = (VideoRspData) obj;
        if (Intrinsics.areEqual(this.dstType, videoRspData.dstType) && Intrinsics.areEqual(this.maskData, videoRspData.maskData) && Intrinsics.areEqual(this.brokenDims, videoRspData.brokenDims) && Intrinsics.areEqual(this.strokeCoordinates, videoRspData.strokeCoordinates) && Intrinsics.areEqual(this.extension, videoRspData.extension)) {
            return true;
        }
        return false;
    }

    public final List<List<Integer>> getBrokenDims() {
        return this.brokenDims;
    }

    public final String getDstType() {
        return this.dstType;
    }

    public final Map<String, Object> getExtension() {
        return this.extension;
    }

    public final String getMaskData() {
        return this.maskData;
    }

    public final List<List<List<Integer>>> getStrokeCoordinates() {
        return this.strokeCoordinates;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        String str = this.dstType;
        int i5 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i6 = i * 31;
        String str2 = this.maskData;
        if (str2 == null) {
            i2 = 0;
        } else {
            i2 = str2.hashCode();
        }
        int i7 = (i6 + i2) * 31;
        List<List<Integer>> list = this.brokenDims;
        if (list == null) {
            i3 = 0;
        } else {
            i3 = list.hashCode();
        }
        int i8 = (i7 + i3) * 31;
        List<List<List<Integer>>> list2 = this.strokeCoordinates;
        if (list2 == null) {
            i4 = 0;
        } else {
            i4 = list2.hashCode();
        }
        int i9 = (i8 + i4) * 31;
        Map<String, Object> map = this.extension;
        if (map != null) {
            i5 = map.hashCode();
        }
        return i9 + i5;
    }

    public String toString() {
        String str = this.dstType;
        String str2 = this.maskData;
        List<List<Integer>> list = this.brokenDims;
        List<List<List<Integer>>> list2 = this.strokeCoordinates;
        Map<String, Object> map = this.extension;
        StringBuilder a2 = xdo.a("VideoRspData(dstType=", str, ", maskData=", str2, ", brokenDims=");
        a2.append(list);
        a2.append(", strokeCoordinates=");
        a2.append(list2);
        a2.append(", extension=");
        a2.append(map);
        a2.append(")");
        return a2.toString();
    }
}
