package com.oplus.aiunit.vision.result.picture;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ObjectInfo.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\b\u0010\u0016\u001a\u00020\u0017H\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/result/picture/BoxInfo;", "", "p1", "Lcom/oplus/aiunit/vision/result/picture/PointInfo;", "p2", "conf", "", "(Lcom/oplus/aiunit/vision/result/picture/PointInfo;Lcom/oplus/aiunit/vision/result/picture/PointInfo;F)V", "getConf", "()F", "getP1", "()Lcom/oplus/aiunit/vision/result/picture/PointInfo;", "getP2", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class BoxInfo {

    /* renamed from: a  reason: collision with root package name */
    public final PointInfo f9418a;
    public final PointInfo b;
    public final float c;

    public BoxInfo(PointInfo pointInfo, PointInfo pointInfo2, float f) {
        Intrinsics.checkNotNullParameter(pointInfo, "p1");
        Intrinsics.checkNotNullParameter(pointInfo2, "p2");
        this.f9418a = pointInfo;
        this.b = pointInfo2;
        this.c = f;
    }

    public static /* synthetic */ BoxInfo copy$default(BoxInfo boxInfo, PointInfo pointInfo, PointInfo pointInfo2, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            pointInfo = boxInfo.f9418a;
        }
        if ((i & 2) != 0) {
            pointInfo2 = boxInfo.b;
        }
        if ((i & 4) != 0) {
            f = boxInfo.c;
        }
        return boxInfo.copy(pointInfo, pointInfo2, f);
    }

    public final PointInfo component1() {
        return this.f9418a;
    }

    public final PointInfo component2() {
        return this.b;
    }

    public final float component3() {
        return this.c;
    }

    public final BoxInfo copy(PointInfo pointInfo, PointInfo pointInfo2, float f) {
        Intrinsics.checkNotNullParameter(pointInfo, "p1");
        Intrinsics.checkNotNullParameter(pointInfo2, "p2");
        return new BoxInfo(pointInfo, pointInfo2, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BoxInfo)) {
            return false;
        }
        BoxInfo boxInfo = (BoxInfo) obj;
        if (Intrinsics.areEqual(this.f9418a, boxInfo.f9418a) && Intrinsics.areEqual(this.b, boxInfo.b) && Float.compare(this.c, boxInfo.c) == 0) {
            return true;
        }
        return false;
    }

    public final float getConf() {
        return this.c;
    }

    public final PointInfo getP1() {
        return this.f9418a;
    }

    public final PointInfo getP2() {
        return this.b;
    }

    public int hashCode() {
        int hashCode = this.b.hashCode();
        return Float.hashCode(this.c) + ((hashCode + (this.f9418a.hashCode() * 31)) * 31);
    }

    public String toString() {
        return this.f9418a + ", " + this.b + ", " + this.c;
    }
}
