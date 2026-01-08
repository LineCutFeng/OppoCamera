package com.oplus.gallery.framework.mapability.network;

import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.irl;
import com.oplus.aiunit.vision.nl;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseResponseVO.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J/\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/oplus/gallery/framework/mapability/network/BaseResponseVO;", "", "code", "", "message", "", "data", "", "Lcom/oplus/gallery/framework/mapability/network/MapConfigVO;", "(ILjava/lang/String;Ljava/util/List;)V", "getCode", "()I", "getData", "()Ljava/util/List;", "getMessage", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "mapability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class BaseResponseVO {
    @SerializedName("code")
    private final int code;
    @SerializedName("data")
    private final List<MapConfigVO> data;
    @SerializedName("message")
    private final String message;

    public BaseResponseVO() {
        this(0, null, null, 7, null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.gallery.framework.mapability.network.BaseResponseVO */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BaseResponseVO copy$default(BaseResponseVO baseResponseVO, int i, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = baseResponseVO.code;
        }
        if ((i2 & 2) != 0) {
            str = baseResponseVO.message;
        }
        if ((i2 & 4) != 0) {
            list = baseResponseVO.data;
        }
        return baseResponseVO.copy(i, str, list);
    }

    public final int component1() {
        return this.code;
    }

    public final String component2() {
        return this.message;
    }

    public final List<MapConfigVO> component3() {
        return this.data;
    }

    public final BaseResponseVO copy(int i, String str, List<MapConfigVO> list) {
        Intrinsics.checkNotNullParameter(str, "message");
        return new BaseResponseVO(i, str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BaseResponseVO)) {
            return false;
        }
        BaseResponseVO baseResponseVO = (BaseResponseVO) obj;
        if (this.code == baseResponseVO.code && Intrinsics.areEqual(this.message, baseResponseVO.message) && Intrinsics.areEqual(this.data, baseResponseVO.data)) {
            return true;
        }
        return false;
    }

    public final int getCode() {
        return this.code;
    }

    public final List<MapConfigVO> getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        int i;
        int b = nl.b(this.message, Integer.hashCode(this.code) * 31, 31);
        List<MapConfigVO> list = this.data;
        if (list == null) {
            i = 0;
        } else {
            i = list.hashCode();
        }
        return b + i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BaseResponseVO(code=");
        sb.append(this.code);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(", data=");
        return irl.a(sb, this.data, ')');
    }

    public BaseResponseVO(int i, String str, List<MapConfigVO> list) {
        Intrinsics.checkNotNullParameter(str, "message");
        this.code = i;
        this.message = str;
        this.data = list;
    }

    public /* synthetic */ BaseResponseVO(int i, String str, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? -1 : i, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? null : list);
    }
}
