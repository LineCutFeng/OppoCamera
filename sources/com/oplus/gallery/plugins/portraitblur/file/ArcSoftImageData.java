package com.oplus.gallery.plugins.portraitblur.file;

import com.google.gson.annotations.SerializedName;
import com.oplus.dmp.sdk.search.SearchProtocol;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ArcSoftImageData.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010#\u001a\u00020\nH\u0016R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0010\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\"\u0010\u0013\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0015\u0010\u000eR\"\u0010\u0016\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001d\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u001e\u0010\f\"\u0004\b\u001f\u0010\u000e¨\u0006$"}, d2 = {"Lcom/oplus/gallery/plugins/portraitblur/file/ArcSoftImageData;", "", "()V", "data", "", "getData", "()[B", "setData", "([B)V", "height", "", "getHeight", "()Ljava/lang/Integer;", "setHeight", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", SearchProtocol.QUERY_LENGTH, "getLength", "setLength", "offset", "getOffset", "setOffset", "version", "", "getVersion", "()Ljava/lang/Float;", "setVersion", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "width", "getWidth", "setWidth", "equals", "", "other", "hashCode", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ArcSoftImageData {
    @SerializedName("data")
    private byte[] data;
    @SerializedName("width")
    private Integer width = 0;
    @SerializedName("height")
    private Integer height = 0;
    @SerializedName("version")
    private Float version = Float.valueOf(0.0f);
    @SerializedName("offset")
    private Integer offset = 0;
    @SerializedName(SearchProtocol.QUERY_LENGTH)
    private Integer length = 0;

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(ArcSoftImageData.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.plugins.portraitblur.file.ArcSoftImageData");
        ArcSoftImageData arcSoftImageData = (ArcSoftImageData) obj;
        if (!Intrinsics.areEqual(this.width, arcSoftImageData.width) || !Intrinsics.areEqual(this.height, arcSoftImageData.height) || !Intrinsics.areEqual(this.version, arcSoftImageData.version) || !Intrinsics.areEqual(this.offset, arcSoftImageData.offset) || !Intrinsics.areEqual(this.length, arcSoftImageData.length)) {
            return false;
        }
        byte[] bArr = this.data;
        if (bArr != null) {
            byte[] bArr2 = arcSoftImageData.data;
            if (bArr2 == null || !Arrays.equals(bArr, bArr2)) {
                return false;
            }
        } else if (arcSoftImageData.data != null) {
            return false;
        }
        return true;
    }

    public final byte[] getData() {
        return this.data;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final Integer getLength() {
        return this.length;
    }

    public final Integer getOffset() {
        return this.offset;
    }

    public final Float getVersion() {
        return this.version;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        Integer num = this.width;
        int i6 = 0;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        int i7 = i * 31;
        Integer num2 = this.height;
        if (num2 != null) {
            i2 = num2.intValue();
        } else {
            i2 = 0;
        }
        int i8 = (i7 + i2) * 31;
        Float f = this.version;
        if (f != null) {
            i3 = f.hashCode();
        } else {
            i3 = 0;
        }
        int i9 = (i8 + i3) * 31;
        Integer num3 = this.offset;
        if (num3 != null) {
            i4 = num3.intValue();
        } else {
            i4 = 0;
        }
        int i10 = (i9 + i4) * 31;
        Integer num4 = this.length;
        if (num4 != null) {
            i5 = num4.intValue();
        } else {
            i5 = 0;
        }
        int i11 = (i10 + i5) * 31;
        byte[] bArr = this.data;
        if (bArr != null) {
            i6 = Arrays.hashCode(bArr);
        }
        return i11 + i6;
    }

    public final void setData(byte[] bArr) {
        this.data = bArr;
    }

    public final void setHeight(Integer num) {
        this.height = num;
    }

    public final void setLength(Integer num) {
        this.length = num;
    }

    public final void setOffset(Integer num) {
        this.offset = num;
    }

    public final void setVersion(Float f) {
        this.version = f;
    }

    public final void setWidth(Integer num) {
        this.width = num;
    }
}
