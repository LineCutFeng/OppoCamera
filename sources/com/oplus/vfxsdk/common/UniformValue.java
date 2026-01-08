package com.oplus.vfxsdk.common;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.g5j;
import com.oplus.aiunit.vision.ij8;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.q2o;
import com.oplus.aiunit.vision.u8b;
import com.oplus.aiunit.vision.ydo;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: COEParse.kt */
@Keep
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0002\u0010\u0010J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001eJ\t\u0010%\u001a\u00020\tHÆ\u0003J\t\u0010&\u001a\u00020\u000bHÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u000eHÆ\u0003J\t\u0010)\u001a\u00020\u000eHÆ\u0003Jd\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000eHÆ\u0001¢\u0006\u0002\u0010+J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\tHÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\"\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007X\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u00061"}, d2 = {"Lcom/oplus/vfxsdk/common/UniformValue;", "", "name", "", "type", "Lcom/oplus/vfxsdk/common/UniformType;", "values", "", "delay", "", "duration", "", "ipol", "bezier", "", "spring", "(Ljava/lang/String;Lcom/oplus/vfxsdk/common/UniformType;[Ljava/lang/Object;IJLjava/lang/String;[F[F)V", "getBezier", "()[F", "getDelay", "()I", "getDuration", "()J", "getIpol", "()Ljava/lang/String;", "getName", "getSpring", "getType", "()Lcom/oplus/vfxsdk/common/UniformType;", "getValues", "()[Ljava/lang/Object;", "setValues", "([Ljava/lang/Object;)V", "[Ljava/lang/Object;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Lcom/oplus/vfxsdk/common/UniformType;[Ljava/lang/Object;IJLjava/lang/String;[F[F)Lcom/oplus/vfxsdk/common/UniformValue;", "equals", "", "other", "hashCode", "toString", "coecommon.1.2.2_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class UniformValue {
    private final float[] bezier;
    private final int delay;
    private final long duration;
    private final String ipol;
    private final String name;
    private final float[] spring;
    private final UniformType type;
    private Object[] values;

    public UniformValue(String str, UniformType uniformType, Object[] objArr, int i, long j, String str2, float[] fArr, float[] fArr2) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(uniformType, "type");
        Intrinsics.checkNotNullParameter(objArr, "values");
        Intrinsics.checkNotNullParameter(str2, "ipol");
        Intrinsics.checkNotNullParameter(fArr, "bezier");
        Intrinsics.checkNotNullParameter(fArr2, "spring");
        this.name = str;
        this.type = uniformType;
        this.values = objArr;
        this.delay = i;
        this.duration = j;
        this.ipol = str2;
        this.bezier = fArr;
        this.spring = fArr2;
    }

    public final String component1() {
        return this.name;
    }

    public final UniformType component2() {
        return this.type;
    }

    public final Object[] component3() {
        return this.values;
    }

    public final int component4() {
        return this.delay;
    }

    public final long component5() {
        return this.duration;
    }

    public final String component6() {
        return this.ipol;
    }

    public final float[] component7() {
        return this.bezier;
    }

    public final float[] component8() {
        return this.spring;
    }

    public final UniformValue copy(String str, UniformType uniformType, Object[] objArr, int i, long j, String str2, float[] fArr, float[] fArr2) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(uniformType, "type");
        Intrinsics.checkNotNullParameter(objArr, "values");
        Intrinsics.checkNotNullParameter(str2, "ipol");
        Intrinsics.checkNotNullParameter(fArr, "bezier");
        Intrinsics.checkNotNullParameter(fArr2, "spring");
        return new UniformValue(str, uniformType, objArr, i, j, str2, fArr, fArr2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UniformValue)) {
            return false;
        }
        UniformValue uniformValue = (UniformValue) obj;
        if (Intrinsics.areEqual(this.name, uniformValue.name) && this.type == uniformValue.type && Intrinsics.areEqual(this.values, uniformValue.values) && this.delay == uniformValue.delay && this.duration == uniformValue.duration && Intrinsics.areEqual(this.ipol, uniformValue.ipol) && Intrinsics.areEqual(this.bezier, uniformValue.bezier) && Intrinsics.areEqual(this.spring, uniformValue.spring)) {
            return true;
        }
        return false;
    }

    public final float[] getBezier() {
        return this.bezier;
    }

    public final int getDelay() {
        return this.delay;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final String getIpol() {
        return this.ipol;
    }

    public final String getName() {
        return this.name;
    }

    public final float[] getSpring() {
        return this.spring;
    }

    public final UniformType getType() {
        return this.type;
    }

    public final Object[] getValues() {
        return this.values;
    }

    public int hashCode() {
        int hashCode = this.type.hashCode();
        int hashCode2 = Arrays.hashCode(this.values);
        return Arrays.hashCode(this.spring) + ij8.a(this.bezier, nl.b(this.ipol, u8b.a(this.duration, l65.a(this.delay, (hashCode2 + ((hashCode + (this.name.hashCode() * 31)) * 31)) * 31, 31), 31), 31), 31);
    }

    public final void setValues(Object[] objArr) {
        Intrinsics.checkNotNullParameter(objArr, "<set-?>");
        this.values = objArr;
    }

    public String toString() {
        String str = this.name;
        UniformType uniformType = this.type;
        String arrays = Arrays.toString(this.values);
        int i = this.delay;
        long j = this.duration;
        String str2 = this.ipol;
        String arrays2 = Arrays.toString(this.bezier);
        String arrays3 = Arrays.toString(this.spring);
        StringBuilder sb = new StringBuilder("UniformValue(name=");
        sb.append(str);
        sb.append(", type=");
        sb.append(uniformType);
        sb.append(", values=");
        q2o.a(sb, arrays, ", delay=", i, ", duration=");
        sb.append(j);
        sb.append(", ipol=");
        sb.append(str2);
        ydo.a(sb, ", bezier=", arrays2, ", spring=", arrays3);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ UniformValue(String str, UniformType uniformType, Object[] objArr, int i, long j, String str2, float[] fArr, float[] fArr2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, uniformType, objArr, (i2 & 8) != 0 ? 0 : i, (i2 & 16) != 0 ? 400 : j, str2, (i2 & 64) != 0 ? g5j.h : fArr, (i2 & 128) != 0 ? g5j.g : fArr2);
    }
}
