package com.oplus.aiunit.eraser.data;

import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.xdo;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AICompositionDataItem {

    /* renamed from: a  reason: collision with root package name */
    public int[] f1665a;
    public String b;
    public double[] c;
    public String d;

    public AICompositionDataItem() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ AICompositionDataItem copy$default(AICompositionDataItem aICompositionDataItem, int[] iArr, String str, double[] dArr, int i, Object obj) {
        if ((i & 1) != 0) {
            iArr = aICompositionDataItem.f1665a;
        }
        if ((i & 2) != 0) {
            str = aICompositionDataItem.b;
        }
        if ((i & 4) != 0) {
            dArr = aICompositionDataItem.c;
        }
        return aICompositionDataItem.copy(iArr, str, dArr);
    }

    public final int[] component1() {
        return this.f1665a;
    }

    public final String component2() {
        return this.b;
    }

    public final double[] component3() {
        return this.c;
    }

    public final AICompositionDataItem copy(int[] iArr, String str, double[] dArr) {
        return new AICompositionDataItem(iArr, str, dArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AICompositionDataItem)) {
            return false;
        }
        AICompositionDataItem aICompositionDataItem = (AICompositionDataItem) obj;
        if (Intrinsics.areEqual(this.f1665a, aICompositionDataItem.f1665a) && Intrinsics.areEqual(this.b, aICompositionDataItem.b) && Intrinsics.areEqual(this.c, aICompositionDataItem.c)) {
            return true;
        }
        return false;
    }

    public final double[] getCoordinates() {
        return this.c;
    }

    public final String getJsonStr() {
        return this.d;
    }

    public final String getRatioType() {
        return this.b;
    }

    public final int[] getType() {
        return this.f1665a;
    }

    public int hashCode() {
        int i;
        int i2;
        int[] iArr = this.f1665a;
        int i3 = 0;
        if (iArr == null) {
            i = 0;
        } else {
            i = Arrays.hashCode(iArr);
        }
        int i4 = i * 31;
        String str = this.b;
        if (str == null) {
            i2 = 0;
        } else {
            i2 = str.hashCode();
        }
        int i5 = (i4 + i2) * 31;
        double[] dArr = this.c;
        if (dArr != null) {
            i3 = Arrays.hashCode(dArr);
        }
        return i5 + i3;
    }

    public final void setCoordinates(double[] dArr) {
        this.c = dArr;
    }

    public final void setJsonStr(String str) {
        this.d = str;
    }

    public final void setRatioType(String str) {
        this.b = str;
    }

    public final void setType(int[] iArr) {
        this.f1665a = iArr;
    }

    public final String toJson() {
        return this.d;
    }

    public String toString() {
        String arrays = Arrays.toString(this.f1665a);
        String str = this.b;
        return vdo.a(xdo.a("AICompositionDataItem(type=", arrays, ", ratioType=", str, ", coordinates="), Arrays.toString(this.c), ")");
    }

    public AICompositionDataItem(int[] iArr, String str, double[] dArr) {
        this.f1665a = iArr;
        this.b = str;
        this.c = dArr;
    }

    public /* synthetic */ AICompositionDataItem(int[] iArr, String str, double[] dArr, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : iArr, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : dArr);
    }
}
