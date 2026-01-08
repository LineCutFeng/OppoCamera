package com.oplus.aiunit.vision.result.picture;

import com.oplus.aiunit.vision.tue;
import kotlin.Metadata;

/* compiled from: ObjectInfo.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/result/picture/PointInfo;", "", "x", "", "y", "(FF)V", "getX", "()F", "getY", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class PointInfo {

    /* renamed from: a  reason: collision with root package name */
    public final float f9430a;
    public final float b;

    public PointInfo(float f, float f2) {
        this.f9430a = f;
        this.b = f2;
    }

    public static /* synthetic */ PointInfo copy$default(PointInfo pointInfo, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = pointInfo.f9430a;
        }
        if ((i & 2) != 0) {
            f2 = pointInfo.b;
        }
        return pointInfo.copy(f, f2);
    }

    public final float component1() {
        return this.f9430a;
    }

    public final float component2() {
        return this.b;
    }

    public final PointInfo copy(float f, float f2) {
        return new PointInfo(f, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PointInfo)) {
            return false;
        }
        PointInfo pointInfo = (PointInfo) obj;
        if (Float.compare(this.f9430a, pointInfo.f9430a) == 0 && Float.compare(this.b, pointInfo.b) == 0) {
            return true;
        }
        return false;
    }

    public final float getX() {
        return this.f9430a;
    }

    public final float getY() {
        return this.b;
    }

    public int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.f9430a) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        sb.append(this.f9430a);
        sb.append(", ");
        return tue.b(sb, this.b, ']');
    }
}
