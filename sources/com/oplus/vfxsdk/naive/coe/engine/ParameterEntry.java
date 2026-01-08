package com.oplus.vfxsdk.naive.coe.engine;

import androidx.annotation.Keep;
import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.s13;
import com.oplus.aiunit.vision.vdo;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Material.kt */
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0017\b\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B9\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\u000e\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000b¢\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\u0004HÆ\u0003J\u0016\u0010\u001b\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000bHÆ\u0003¢\u0006\u0002\u0010\u0015JN\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00042\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000bHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010 \u001a\u00020\u0004HÖ\u0001J\t\u0010!\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u001b\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000b¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/oplus/vfxsdk/naive/coe/engine/ParameterEntry;", ExifInterface.GPS_DIRECTION_TRUE, "", "passIndex", "", "paraName", "", "fromAnimator", "", "layerIndex", "values", "", "(ILjava/lang/String;ZI[Ljava/lang/Object;)V", "getFromAnimator", "()Z", "getLayerIndex", "()I", "getParaName", "()Ljava/lang/String;", "getPassIndex", "getValues", "()[Ljava/lang/Object;", "[Ljava/lang/Object;", "component1", "component2", "component3", "component4", "component5", "copy", "(ILjava/lang/String;ZI[Ljava/lang/Object;)Lcom/oplus/vfxsdk/naive/coe/engine/ParameterEntry;", "equals", "other", "hashCode", "toString", "naiveEngine.1.2.2_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ParameterEntry<T> {
    private final boolean fromAnimator;
    private final int layerIndex;
    private final String paraName;
    private final int passIndex;
    private final T[] values;

    public ParameterEntry(int i, String str, boolean z, int i2, T[] tArr) {
        Intrinsics.checkNotNullParameter(str, "paraName");
        Intrinsics.checkNotNullParameter(tArr, "values");
        this.passIndex = i;
        this.paraName = str;
        this.fromAnimator = z;
        this.layerIndex = i2;
        this.values = tArr;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: com.oplus.vfxsdk.naive.coe.engine.ParameterEntry */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ParameterEntry copy$default(ParameterEntry parameterEntry, int i, String str, boolean z, int i2, Object[] objArr, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = parameterEntry.passIndex;
        }
        if ((i3 & 2) != 0) {
            str = parameterEntry.paraName;
        }
        if ((i3 & 4) != 0) {
            z = parameterEntry.fromAnimator;
        }
        if ((i3 & 8) != 0) {
            i2 = parameterEntry.layerIndex;
        }
        if ((i3 & 16) != 0) {
            objArr = parameterEntry.values;
        }
        return parameterEntry.copy(i, str, z, i2, objArr);
    }

    public final int component1() {
        return this.passIndex;
    }

    public final String component2() {
        return this.paraName;
    }

    public final boolean component3() {
        return this.fromAnimator;
    }

    public final int component4() {
        return this.layerIndex;
    }

    public final T[] component5() {
        return this.values;
    }

    public final ParameterEntry<T> copy(int i, String str, boolean z, int i2, T[] tArr) {
        Intrinsics.checkNotNullParameter(str, "paraName");
        Intrinsics.checkNotNullParameter(tArr, "values");
        return new ParameterEntry<>(i, str, z, i2, tArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ParameterEntry)) {
            return false;
        }
        ParameterEntry parameterEntry = (ParameterEntry) obj;
        if (this.passIndex == parameterEntry.passIndex && Intrinsics.areEqual(this.paraName, parameterEntry.paraName) && this.fromAnimator == parameterEntry.fromAnimator && this.layerIndex == parameterEntry.layerIndex && Intrinsics.areEqual(this.values, parameterEntry.values)) {
            return true;
        }
        return false;
    }

    public final boolean getFromAnimator() {
        return this.fromAnimator;
    }

    public final int getLayerIndex() {
        return this.layerIndex;
    }

    public final String getParaName() {
        return this.paraName;
    }

    public final int getPassIndex() {
        return this.passIndex;
    }

    public final T[] getValues() {
        return this.values;
    }

    public int hashCode() {
        int b = nl.b(this.paraName, Integer.hashCode(this.passIndex) * 31, 31);
        boolean z = this.fromAnimator;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        int i3 = z ? 1 : 0;
        return Arrays.hashCode(this.values) + l65.a(this.layerIndex, (b + i) * 31, 31);
    }

    public String toString() {
        int i = this.passIndex;
        String str = this.paraName;
        boolean z = this.fromAnimator;
        int i2 = this.layerIndex;
        String arrays = Arrays.toString(this.values);
        StringBuilder b = s13.b("ParameterEntry(passIndex=", i, ", paraName=", str, ", fromAnimator=");
        b.append(z);
        b.append(", layerIndex=");
        b.append(i2);
        b.append(", values=");
        return vdo.a(b, arrays, ")");
    }

    public /* synthetic */ ParameterEntry(int i, String str, boolean z, int i2, Object[] objArr, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, (i3 & 4) != 0 ? false : z, (i3 & 8) != 0 ? 0 : i2, objArr);
    }
}
