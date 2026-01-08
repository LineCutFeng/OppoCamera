package com.oplus.vfxsdk.common;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.tmc;
import com.oplus.aiunit.vision.xdo;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: COEParse.kt */
@Keep
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\u0001\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0001HÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003JF\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0019\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/oplus/vfxsdk/common/Anim;", "", "uniformName", "", "type", "bezier", "", "", "value", "duration", "", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Float;Ljava/lang/Object;J)V", "getBezier", "()[Ljava/lang/Float;", "[Ljava/lang/Float;", "getDuration", "()J", "getType", "()Ljava/lang/String;", "getUniformName", "getValue", "()Ljava/lang/Object;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Float;Ljava/lang/Object;J)Lcom/oplus/vfxsdk/common/Anim;", "equals", "", "other", "hashCode", "", "toString", "coecommon.1.2.2_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class Anim {
    private final Float[] bezier;
    private final long duration;
    private final String type;
    private final String uniformName;
    private final Object value;

    public Anim(String str, String str2, Float[] fArr, Object obj, long j) {
        Intrinsics.checkNotNullParameter(str, "uniformName");
        Intrinsics.checkNotNullParameter(str2, "type");
        Intrinsics.checkNotNullParameter(fArr, "bezier");
        Intrinsics.checkNotNullParameter(obj, "value");
        this.uniformName = str;
        this.type = str2;
        this.bezier = fArr;
        this.value = obj;
        this.duration = j;
    }

    public static /* synthetic */ Anim copy$default(Anim anim, String str, String str2, Float[] fArr, Object obj, long j, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = anim.uniformName;
        }
        if ((i & 2) != 0) {
            str2 = anim.type;
        }
        if ((i & 4) != 0) {
            fArr = anim.bezier;
        }
        if ((i & 8) != 0) {
            obj = anim.value;
        }
        if ((i & 16) != 0) {
            j = anim.duration;
        }
        return anim.copy(str, str2, fArr, obj, j);
    }

    public final String component1() {
        return this.uniformName;
    }

    public final String component2() {
        return this.type;
    }

    public final Float[] component3() {
        return this.bezier;
    }

    public final Object component4() {
        return this.value;
    }

    public final long component5() {
        return this.duration;
    }

    public final Anim copy(String str, String str2, Float[] fArr, Object obj, long j) {
        Intrinsics.checkNotNullParameter(str, "uniformName");
        Intrinsics.checkNotNullParameter(str2, "type");
        Intrinsics.checkNotNullParameter(fArr, "bezier");
        Intrinsics.checkNotNullParameter(obj, "value");
        return new Anim(str, str2, fArr, obj, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Anim)) {
            return false;
        }
        Anim anim = (Anim) obj;
        if (Intrinsics.areEqual(this.uniformName, anim.uniformName) && Intrinsics.areEqual(this.type, anim.type) && Intrinsics.areEqual(this.bezier, anim.bezier) && Intrinsics.areEqual(this.value, anim.value) && this.duration == anim.duration) {
            return true;
        }
        return false;
    }

    public final Float[] getBezier() {
        return this.bezier;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUniformName() {
        return this.uniformName;
    }

    public final Object getValue() {
        return this.value;
    }

    public int hashCode() {
        String str = this.type;
        int hashCode = this.value.hashCode();
        return Long.hashCode(this.duration) + ((hashCode + ((nl.b(str, this.uniformName.hashCode() * 31, 31) + Arrays.hashCode(this.bezier)) * 31)) * 31);
    }

    public String toString() {
        String str = this.uniformName;
        String str2 = this.type;
        String arrays = Arrays.toString(this.bezier);
        Object obj = this.value;
        long j = this.duration;
        StringBuilder a2 = xdo.a("Anim(uniformName=", str, ", type=", str2, ", bezier=");
        a2.append(arrays);
        a2.append(", value=");
        a2.append(obj);
        a2.append(", duration=");
        return tmc.a(a2, j, ")");
    }
}
