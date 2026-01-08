package com.oplus.aiunit.travelalbum.data;

import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.vdo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ClusterResultData {

    /* renamed from: a  reason: collision with root package name */
    public float f1731a;
    public int b;
    public String c;

    public ClusterResultData() {
        this(0.0f, 0, null, 7, null);
    }

    public static /* synthetic */ ClusterResultData copy$default(ClusterResultData clusterResultData, float f, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f = clusterResultData.f1731a;
        }
        if ((i2 & 2) != 0) {
            i = clusterResultData.b;
        }
        if ((i2 & 4) != 0) {
            str = clusterResultData.c;
        }
        return clusterResultData.copy(f, i, str);
    }

    public final float component1() {
        return this.f1731a;
    }

    public final int component2() {
        return this.b;
    }

    public final String component3() {
        return this.c;
    }

    public final ClusterResultData copy(float f, int i, String str) {
        return new ClusterResultData(f, i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClusterResultData)) {
            return false;
        }
        ClusterResultData clusterResultData = (ClusterResultData) obj;
        if (Float.compare(this.f1731a, clusterResultData.f1731a) == 0 && this.b == clusterResultData.b && Intrinsics.areEqual(this.c, clusterResultData.c)) {
            return true;
        }
        return false;
    }

    public final String getExtraInfo() {
        return this.c;
    }

    public final float getScore() {
        return this.f1731a;
    }

    public final int getType() {
        return this.b;
    }

    public int hashCode() {
        int i;
        int a2 = l65.a(this.b, Float.hashCode(this.f1731a) * 31, 31);
        String str = this.c;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        return a2 + i;
    }

    public final void setExtraInfo(String str) {
        this.c = str;
    }

    public final void setScore(float f) {
        this.f1731a = f;
    }

    public final void setType(int i) {
        this.b = i;
    }

    public String toString() {
        float f = this.f1731a;
        int i = this.b;
        String str = this.c;
        StringBuilder sb = new StringBuilder("ClusterResultData(score=");
        sb.append(f);
        sb.append(", type=");
        sb.append(i);
        sb.append(", extraInfo=");
        return vdo.a(sb, str, ")");
    }

    public ClusterResultData(float f, int i, String str) {
        this.f1731a = f;
        this.b = i;
        this.c = str;
    }

    public /* synthetic */ ClusterResultData(float f, int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0.0f : f, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? null : str);
    }
}
