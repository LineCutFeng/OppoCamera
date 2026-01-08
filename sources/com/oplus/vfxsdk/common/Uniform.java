package com.oplus.vfxsdk.common;

import androidx.annotation.Keep;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.s13;
import com.oplus.aiunit.vision.u61;
import com.oplus.aiunit.vision.ym4;
import com.oplus.aiunit.vision.zl2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: COEParse.kt */
@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b4\b\b\u0018\u00002\u00020\u0001B\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\n\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0017J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0012HÆ\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\t\u00105\u001a\u00020\u0005HÆ\u0003J\u0010\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\t\u00108\u001a\u00020\u0005HÆ\u0003J\t\u00109\u001a\u00020\u0007HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\t\u0010;\u001a\u00020\nHÆ\u0003J\t\u0010<\u001a\u00020\nHÆ\u0003J\t\u0010=\u001a\u00020\nHÆ\u0003J\t\u0010>\u001a\u00020\nHÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J¶\u0001\u0010@\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010AJ\u0013\u0010B\u001a\u00020\u00122\b\u0010C\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010D\u001a\u00020\u0003HÖ\u0001J\t\u0010E\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u0011\u0010\u0014\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\r\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001fR\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b,\u0010\u0019R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b-\u0010*R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b.\u0010*R\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b/\u0010*¨\u0006F"}, d2 = {"Lcom/oplus/vfxsdk/common/Uniform;", "", "id", "", "name", "", "type", "Lcom/oplus/vfxsdk/common/UniformType;", "value", "x", "", "y", MapBundleKey.MapObjKey.OBJ_SS_ARROW_Z, "w", "width", "height", "format", "flip", "", "wrapMode", "mediaType", "filterMode", "colorMode", "(ILjava/lang/String;Lcom/oplus/vfxsdk/common/UniformType;Ljava/lang/Object;FFFFIIIZLjava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getColorMode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getFilterMode", "getFlip", "()Z", "getFormat", "()I", "getHeight", "getId", "getMediaType", "()Ljava/lang/String;", "getName", "getType", "()Lcom/oplus/vfxsdk/common/UniformType;", "getValue", "()Ljava/lang/Object;", "getW", "()F", "getWidth", "getWrapMode", "getX", "getY", "getZ", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(ILjava/lang/String;Lcom/oplus/vfxsdk/common/UniformType;Ljava/lang/Object;FFFFIIIZLjava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/oplus/vfxsdk/common/Uniform;", "equals", "other", "hashCode", "toString", "coecommon.1.2.2_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class Uniform {
    private final Integer colorMode;
    private final Integer filterMode;
    private final boolean flip;
    private final int format;
    private final int height;
    private final int id;
    private final String mediaType;
    private final String name;
    private final UniformType type;
    private final Object value;
    private final float w;
    private final int width;
    private final Integer wrapMode;
    private final float x;
    private final float y;
    private final float z;

    public Uniform(int i, String str, UniformType uniformType, Object obj, float f, float f2, float f3, float f4, int i2, int i3, int i4, boolean z, Integer num, String str2, Integer num2, Integer num3) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(uniformType, "type");
        Intrinsics.checkNotNullParameter(str2, "mediaType");
        this.id = i;
        this.name = str;
        this.type = uniformType;
        this.value = obj;
        this.x = f;
        this.y = f2;
        this.z = f3;
        this.w = f4;
        this.width = i2;
        this.height = i3;
        this.format = i4;
        this.flip = z;
        this.wrapMode = num;
        this.mediaType = str2;
        this.filterMode = num2;
        this.colorMode = num3;
    }

    public final int component1() {
        return this.id;
    }

    public final int component10() {
        return this.height;
    }

    public final int component11() {
        return this.format;
    }

    public final boolean component12() {
        return this.flip;
    }

    public final Integer component13() {
        return this.wrapMode;
    }

    public final String component14() {
        return this.mediaType;
    }

    public final Integer component15() {
        return this.filterMode;
    }

    public final Integer component16() {
        return this.colorMode;
    }

    public final String component2() {
        return this.name;
    }

    public final UniformType component3() {
        return this.type;
    }

    public final Object component4() {
        return this.value;
    }

    public final float component5() {
        return this.x;
    }

    public final float component6() {
        return this.y;
    }

    public final float component7() {
        return this.z;
    }

    public final float component8() {
        return this.w;
    }

    public final int component9() {
        return this.width;
    }

    public final Uniform copy(int i, String str, UniformType uniformType, Object obj, float f, float f2, float f3, float f4, int i2, int i3, int i4, boolean z, Integer num, String str2, Integer num2, Integer num3) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(uniformType, "type");
        Intrinsics.checkNotNullParameter(str2, "mediaType");
        return new Uniform(i, str, uniformType, obj, f, f2, f3, f4, i2, i3, i4, z, num, str2, num2, num3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Uniform)) {
            return false;
        }
        Uniform uniform = (Uniform) obj;
        if (this.id == uniform.id && Intrinsics.areEqual(this.name, uniform.name) && this.type == uniform.type && Intrinsics.areEqual(this.value, uniform.value) && Float.compare(this.x, uniform.x) == 0 && Float.compare(this.y, uniform.y) == 0 && Float.compare(this.z, uniform.z) == 0 && Float.compare(this.w, uniform.w) == 0 && this.width == uniform.width && this.height == uniform.height && this.format == uniform.format && this.flip == uniform.flip && Intrinsics.areEqual(this.wrapMode, uniform.wrapMode) && Intrinsics.areEqual(this.mediaType, uniform.mediaType) && Intrinsics.areEqual(this.filterMode, uniform.filterMode) && Intrinsics.areEqual(this.colorMode, uniform.colorMode)) {
            return true;
        }
        return false;
    }

    public final Integer getColorMode() {
        return this.colorMode;
    }

    public final Integer getFilterMode() {
        return this.filterMode;
    }

    public final boolean getFlip() {
        return this.flip;
    }

    public final int getFormat() {
        return this.format;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getId() {
        return this.id;
    }

    public final String getMediaType() {
        return this.mediaType;
    }

    public final String getName() {
        return this.name;
    }

    public final UniformType getType() {
        return this.type;
    }

    public final Object getValue() {
        return this.value;
    }

    public final float getW() {
        return this.w;
    }

    public final int getWidth() {
        return this.width;
    }

    public final Integer getWrapMode() {
        return this.wrapMode;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public final float getZ() {
        return this.z;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int hashCode = (this.type.hashCode() + nl.b(this.name, Integer.hashCode(this.id) * 31, 31)) * 31;
        Object obj = this.value;
        int i4 = 0;
        if (obj == null) {
            i = 0;
        } else {
            i = obj.hashCode();
        }
        int a2 = l65.a(this.format, l65.a(this.height, l65.a(this.width, ym4.a(this.w, ym4.a(this.z, ym4.a(this.y, ym4.a(this.x, (hashCode + i) * 31, 31), 31), 31), 31), 31), 31), 31);
        boolean z = this.flip;
        if (z) {
            z = true;
        }
        int i5 = z ? 1 : 0;
        int i6 = z ? 1 : 0;
        int i7 = z ? 1 : 0;
        int i8 = (a2 + i5) * 31;
        Integer num = this.wrapMode;
        if (num == null) {
            i2 = 0;
        } else {
            i2 = num.hashCode();
        }
        int b = nl.b(this.mediaType, (i8 + i2) * 31, 31);
        Integer num2 = this.filterMode;
        if (num2 == null) {
            i3 = 0;
        } else {
            i3 = num2.hashCode();
        }
        int i9 = (b + i3) * 31;
        Integer num3 = this.colorMode;
        if (num3 != null) {
            i4 = num3.hashCode();
        }
        return i9 + i4;
    }

    public String toString() {
        int i = this.id;
        String str = this.name;
        UniformType uniformType = this.type;
        Object obj = this.value;
        float f = this.x;
        float f2 = this.y;
        float f3 = this.z;
        float f4 = this.w;
        int i2 = this.width;
        int i3 = this.height;
        int i4 = this.format;
        boolean z = this.flip;
        Integer num = this.wrapMode;
        String str2 = this.mediaType;
        Integer num2 = this.filterMode;
        Integer num3 = this.colorMode;
        StringBuilder b = s13.b("Uniform(id=", i, ", name=", str, ", type=");
        b.append(uniformType);
        b.append(", value=");
        b.append(obj);
        b.append(", x=");
        zl2.a(b, f, ", y=", f2, ", z=");
        zl2.a(b, f3, ", w=", f4, ", width=");
        u61.b(b, i2, ", height=", i3, ", format=");
        b.append(i4);
        b.append(", flip=");
        b.append(z);
        b.append(", wrapMode=");
        b.append(num);
        b.append(", mediaType=");
        b.append(str2);
        b.append(", filterMode=");
        b.append(num2);
        b.append(", colorMode=");
        b.append(num3);
        b.append(")");
        return b.toString();
    }

    public /* synthetic */ Uniform(int i, String str, UniformType uniformType, Object obj, float f, float f2, float f3, float f4, int i2, int i3, int i4, boolean z, Integer num, String str2, Integer num2, Integer num3, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, uniformType, obj, f, f2, f3, f4, (i5 & 256) != 0 ? 100 : i2, (i5 & 512) != 0 ? 100 : i3, (i5 & 1024) != 0 ? 0 : i4, (i5 & 2048) != 0 ? true : z, (i5 & 4096) != 0 ? 10497 : num, (i5 & 8192) != 0 ? "" : str2, (i5 & 16384) != 0 ? 9729 : num2, (i5 & 32768) != 0 ? 32856 : num3);
    }
}
