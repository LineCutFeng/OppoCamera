package com.oplus.gallery.foundation.opengl.transform;

import android.graphics.PointF;
import com.oplus.dmp.sdk.search.SearchProtocol;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Line.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\u0010\u0010\u0019\u001a\u00020\u00152\b\b\u0002\u0010\u001a\u001a\u00020\u0007J\b\u0010\u001b\u001a\u00020\u001cH\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/oplus/gallery/foundation/opengl/transform/Line;", "", "startPoint", "Landroid/graphics/PointF;", "endPoint", "(Landroid/graphics/PointF;Landroid/graphics/PointF;)V", "dx", "", "getDx", "()F", "dy", "getDy", "getEndPoint", "()Landroid/graphics/PointF;", SearchProtocol.QUERY_LENGTH, "getLength", "getStartPoint", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "isApproximatelyPoint", "tolerance", "toString", "", "libopengl_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class Line {
    private final float dx;
    private final float dy;
    private final PointF endPoint;
    private final float length;
    private final PointF startPoint;

    public Line(PointF pointF, PointF pointF2) {
        Intrinsics.checkNotNullParameter(pointF, "startPoint");
        Intrinsics.checkNotNullParameter(pointF2, "endPoint");
        this.startPoint = pointF;
        this.endPoint = pointF2;
        float f = pointF2.x - pointF.x;
        this.dx = f;
        float f2 = pointF2.y - pointF.y;
        this.dy = f2;
        this.length = Math.abs((float) Math.sqrt((double) ((f2 * f2) + (f * f))));
    }

    public static /* synthetic */ Line copy$default(Line line, PointF pointF, PointF pointF2, int i, Object obj) {
        if ((i & 1) != 0) {
            pointF = line.startPoint;
        }
        if ((i & 2) != 0) {
            pointF2 = line.endPoint;
        }
        return line.copy(pointF, pointF2);
    }

    public static /* synthetic */ boolean isApproximatelyPoint$default(Line line, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 1.0E-6f;
        }
        return line.isApproximatelyPoint(f);
    }

    public final PointF component1() {
        return this.startPoint;
    }

    public final PointF component2() {
        return this.endPoint;
    }

    public final Line copy(PointF pointF, PointF pointF2) {
        Intrinsics.checkNotNullParameter(pointF, "startPoint");
        Intrinsics.checkNotNullParameter(pointF2, "endPoint");
        return new Line(pointF, pointF2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Line)) {
            return false;
        }
        Line line = (Line) obj;
        if (Intrinsics.areEqual(this.startPoint, line.startPoint) && Intrinsics.areEqual(this.endPoint, line.endPoint)) {
            return true;
        }
        return false;
    }

    public final float getDx() {
        return this.dx;
    }

    public final float getDy() {
        return this.dy;
    }

    public final PointF getEndPoint() {
        return this.endPoint;
    }

    public final float getLength() {
        return this.length;
    }

    public final PointF getStartPoint() {
        return this.startPoint;
    }

    public int hashCode() {
        return this.endPoint.hashCode() + (this.startPoint.hashCode() * 31);
    }

    public final boolean isApproximatelyPoint(float f) {
        float f2 = this.dx;
        float f3 = this.dy;
        if ((f3 * f3) + (f2 * f2) <= f) {
            return true;
        }
        return false;
    }

    public String toString() {
        return "line: from " + this.startPoint + " to " + this.endPoint;
    }
}
