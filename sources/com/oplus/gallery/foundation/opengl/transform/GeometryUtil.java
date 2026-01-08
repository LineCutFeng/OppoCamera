package com.oplus.gallery.foundation.opengl.transform;

import android.graphics.PointF;
import android.graphics.RectF;
import com.baidu.mapauto.auth.net.a;
import com.oplus.aiunit.vision.f8d;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kw5;
import com.oplus.aiunit.vision.mz4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GeometryUtil.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0007J*\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00152\u0006\u0010\u0016\u001a\u00020\u00102\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u0018H\u0003J*\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00152\u0006\u0010\u0016\u001a\u00020\u00102\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u0018H\u0007J \u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0010H\u0003J \u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u001f2\u0006\u0010\u0016\u001a\u00020\u0010H\u0003J&\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00100\u00182\u0006\u0010\u0017\u001a\u00020\u001f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0007J\u001a\u0010!\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0007J\u0018\u0010\"\u001a\u00020#2\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\u0012H\u0003J\u001e\u0010%\u001a\u00020#2\u0006\u0010\u0016\u001a\u00020\u00102\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u0018H\u0003J \u0010&\u001a\u00020#2\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u0010H\u0003J,\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00152\u0006\u0010(\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\u0010H\u0003J \u0010+\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0010H\u0003J\u0012\u0010\"\u001a\u00020#*\b\u0012\u0004\u0012\u00020\u00100\u0018H\u0007J\u001a\u0010,\u001a\u00020#*\u00020-2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u0018H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nXT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/oplus/gallery/foundation/opengl/transform/GeometryUtil;", "", "()V", "EPSILON", "", "HALF", "ONE", "", "QUADRILATERAL_SIZE", "TAG", "", "THREE", "TRIANGLE_SIZE", "TWO", "ZERO", "calculateIntersection", "Landroid/graphics/PointF;", "line1", "Lcom/oplus/gallery/foundation/opengl/transform/Line;", "line2", "calculateMinDistance", "Lkotlin/Pair;", "point", "polygon", "", "correctQuadrilateral", "crossProduct", "p1", "p2", "p3", "findClockwiseEdge", "Lcom/oplus/gallery/foundation/opengl/transform/Polygon;", "getFourIntersections", "getIntersectionPoint", "isClockwise", "", "line", "isPointInPolygon", "isPointOnSegment", "pointToSegmentDistance", "p", a.b, "b", "triangleSignedArea", "isInPolygon", "Landroid/graphics/RectF;", "libopengl_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGeometryUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GeometryUtil.kt\ncom/oplus/gallery/foundation/opengl/transform/GeometryUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,424:1\n1#2:425\n766#3:426\n857#3,2:427\n*S KotlinDebug\n*F\n+ 1 GeometryUtil.kt\ncom/oplus/gallery/foundation/opengl/transform/GeometryUtil\n*L\n200#1:426\n200#1:427,2\n*E\n"})
/* loaded from: classes9.dex */
public final class GeometryUtil {
    private static final float EPSILON = 0.001f;
    private static final float HALF = 0.5f;
    public static final GeometryUtil INSTANCE = new GeometryUtil();
    private static final int ONE = 1;
    private static final int QUADRILATERAL_SIZE = 4;
    private static final String TAG = "GeometryUtil";
    private static final int THREE = 3;
    private static final int TRIANGLE_SIZE = 3;
    private static final int TWO = 2;
    private static final int ZERO = 0;

    private GeometryUtil() {
    }

    @JvmStatic
    public static final PointF calculateIntersection(Line line, Line line2) {
        boolean z;
        Intrinsics.checkNotNullParameter(line, "line1");
        Intrinsics.checkNotNullParameter(line2, "line2");
        float dy = line.getDy();
        float f = -line.getDx();
        float f2 = (line.getStartPoint().y * f) + (line.getStartPoint().x * dy);
        float dy2 = line2.getDy();
        float f3 = -line2.getDx();
        float f4 = (line2.getStartPoint().y * f3) + (line2.getStartPoint().x * dy2);
        float f5 = (dy * f3) - (dy2 * f);
        if (f5 == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return new PointF(mz4.a(f, f4, f3 * f2, f5), mz4.a(dy2, f2, dy * f4, f5));
        }
        kg8.H(TAG, 3, new Function0<String>(line, line2) { // from class: com.oplus.gallery.foundation.opengl.transform.GeometryUtil$calculateIntersection$1
            final /* synthetic */ Line $line1;
            final /* synthetic */ Line $line2;

            {
                this.$line1 = r1;
                this.$line2 = r2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "calculateIntersection:no intersect. " + this.$line1 + " \n " + this.$line2;
            }
        });
        return null;
    }

    @JvmStatic
    private static final Pair<Float, Float> calculateMinDistance(PointF pointF, List<? extends PointF> list) {
        boolean isPointInPolygon = isPointInPolygon(pointF, list);
        float f = 0.0f;
        Float valueOf = Float.valueOf(0.0f);
        if (isPointInPolygon) {
            return new Pair<>(valueOf, valueOf);
        }
        int size = list.size();
        int i = 0;
        float f2 = Float.MAX_VALUE;
        float f3 = 0.0f;
        while (i < size) {
            i++;
            Pair<Float, Float> pointToSegmentDistance = pointToSegmentDistance(pointF, (PointF) list.get(i), (PointF) list.get(i % list.size()));
            float floatValue = pointToSegmentDistance.component1().floatValue();
            float floatValue2 = pointToSegmentDistance.component2().floatValue();
            float f4 = (floatValue2 * floatValue2) + (floatValue * floatValue);
            if (f4 < f2) {
                f3 = floatValue2;
                f = floatValue;
                f2 = f4;
            }
        }
        return new Pair<>(Float.valueOf(f), Float.valueOf(f3));
    }

    @JvmStatic
    public static final Pair<Float, Float> correctQuadrilateral(PointF pointF, List<? extends PointF> list) {
        Intrinsics.checkNotNullParameter(pointF, "point");
        Intrinsics.checkNotNullParameter(list, "polygon");
        if (list.size() == 4) {
            Line line = new Line((PointF) list.get(0), (PointF) list.get(3));
            Line line2 = new Line((PointF) list.get(1), (PointF) list.get(2));
            Line line3 = new Line((PointF) list.get(0), (PointF) list.get(1));
            Line line4 = new Line((PointF) list.get(2), (PointF) list.get(3));
            PointF intersectionPoint = getIntersectionPoint(line, line2);
            if (intersectionPoint == null) {
                intersectionPoint = getIntersectionPoint(line3, line4);
            }
            if (intersectionPoint == null && isPointInPolygon(pointF, list)) {
                return new Pair<>(Float.valueOf(0.0f), Float.valueOf(0.0f));
            }
            kg8.c(TAG, 3, new Function0<String>(intersectionPoint) { // from class: com.oplus.gallery.foundation.opengl.transform.GeometryUtil$correctQuadrilateral$1
                final /* synthetic */ PointF $intersect;

                {
                    this.$intersect = r1;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    StringBuilder sb = new StringBuilder("intersect: ");
                    sb.append(this.$intersect != null);
                    return sb.toString();
                }
            });
            if (intersectionPoint == null) {
                return calculateMinDistance(pointF, list);
            }
            List<PointF> findClockwiseEdge = findClockwiseEdge(new Polygon(list), intersectionPoint);
            if (findClockwiseEdge != null) {
                return calculateMinDistance(pointF, findClockwiseEdge);
            }
        }
        return calculateMinDistance(pointF, list);
    }

    @JvmStatic
    private static final float crossProduct(PointF pointF, PointF pointF2, PointF pointF3) {
        float f = pointF2.x;
        float f2 = pointF.x;
        float f3 = pointF3.y;
        float f4 = pointF.y;
        float f5 = f3 - f4;
        float f6 = pointF2.y - f4;
        return f8d.a(pointF3.x, f2, f6, f5 * (f - f2));
    }

    @JvmStatic
    private static final List<PointF> findClockwiseEdge(Polygon polygon, PointF pointF) {
        Object obj;
        List<Line> edges = polygon.edges();
        Iterator<T> it = edges.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            Line line = (Line) obj;
            if (isPointOnSegment(pointF, line.getStartPoint(), line.getEndPoint())) {
                break;
            }
        }
        Line line2 = (Line) obj;
        for (Line line3 : edges) {
            if (!Intrinsics.areEqual(line3, line2) && isClockwise(pointF, line3)) {
                return CollectionsKt.listOf((Object[]) new PointF[]{line3.getStartPoint(), line3.getEndPoint(), pointF});
            }
        }
        return null;
    }

    @JvmStatic
    public static final List<PointF> getFourIntersections(Polygon polygon, Line line, Line line2) {
        Intrinsics.checkNotNullParameter(polygon, "polygon");
        Intrinsics.checkNotNullParameter(line, "line1");
        Intrinsics.checkNotNullParameter(line2, "line2");
        ArrayList arrayList = new ArrayList();
        for (Line line3 : polygon.edges()) {
            PointF calculateIntersection = calculateIntersection(line, new Line(new PointF(line3.getStartPoint().x, line3.getStartPoint().y), new PointF(line3.getEndPoint().x, line3.getEndPoint().y)));
            if (calculateIntersection != null) {
                arrayList.add(calculateIntersection);
            }
        }
        for (Line line4 : polygon.edges()) {
            PointF calculateIntersection2 = calculateIntersection(line2, new Line(new PointF(line4.getStartPoint().x, line4.getStartPoint().y), new PointF(line4.getEndPoint().x, line4.getEndPoint().y)));
            if (calculateIntersection2 != null) {
                arrayList.add(calculateIntersection2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (isPointInPolygon((PointF) obj, polygon.getVertices())) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    @JvmStatic
    public static final PointF getIntersectionPoint(Line line, Line line2) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(line, "line1");
        Intrinsics.checkNotNullParameter(line2, "line2");
        PointF startPoint = line.getStartPoint();
        PointF endPoint = line.getEndPoint();
        PointF startPoint2 = line2.getStartPoint();
        PointF endPoint2 = line2.getEndPoint();
        float f = (startPoint2.y - endPoint2.y) * (startPoint.x - endPoint.x);
        float a2 = f8d.a(startPoint2.x, endPoint2.x, startPoint.y - endPoint.y, f);
        if (Math.abs(a2) < 0.5f) {
            kg8.c(TAG, 3, new Function0<String>(a2) { // from class: com.oplus.gallery.foundation.opengl.transform.GeometryUtil$getIntersectionPoint$1
                final /* synthetic */ float $denominator;

                {
                    this.$denominator = r1;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "getIntersectionPoint: line1 and line2 is almost parallel, denominator=" + this.$denominator;
                }
            });
            return null;
        } else if (Line.isApproximatelyPoint$default(line, 0.0f, 1, null) || Line.isApproximatelyPoint$default(line2, 0.0f, 1, null)) {
            kg8.c(TAG, 3, GeometryUtil$getIntersectionPoint$2.INSTANCE);
            return null;
        } else {
            float crossProduct = crossProduct(startPoint2, endPoint2, startPoint);
            float crossProduct2 = crossProduct(startPoint2, endPoint2, endPoint);
            float crossProduct3 = crossProduct(startPoint, endPoint, startPoint2);
            float crossProduct4 = crossProduct(startPoint, endPoint, endPoint2);
            if (Math.min(startPoint.x, endPoint.x) > Math.max(startPoint2.x, endPoint2.x) || Math.min(startPoint2.x, endPoint2.x) > Math.max(startPoint.x, endPoint.x) || Math.min(startPoint.y, endPoint.y) > Math.max(startPoint2.y, endPoint2.y) || Math.min(startPoint2.y, endPoint2.y) > Math.max(startPoint.y, endPoint.y)) {
                z = false;
            } else {
                z = true;
            }
            if (crossProduct * crossProduct2 >= 0.0f || crossProduct3 * crossProduct4 >= 0.0f) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z || !z2) {
                kg8.c(TAG, 3, new Function0<String>(z, z2, line, line2) { // from class: com.oplus.gallery.foundation.opengl.transform.GeometryUtil$getIntersectionPoint$3
                    final /* synthetic */ boolean $isRectIntersecting;
                    final /* synthetic */ boolean $isStraddling;
                    final /* synthetic */ Line $line1;
                    final /* synthetic */ Line $line2;

                    {
                        this.$isRectIntersecting = r1;
                        this.$isStraddling = r2;
                        this.$line1 = r3;
                        this.$line2 = r4;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "getIntersectionPoint: return null, since isRectIntersecting=" + this.$isRectIntersecting + " and isStraddling=" + this.$isStraddling + ", line1=" + this.$line1 + ", line2=" + this.$line2;
                    }
                });
                return null;
            }
            float f2 = startPoint.x;
            float f3 = startPoint2.x;
            float f4 = startPoint2.y;
            float f5 = (((f4 - endPoint2.y) * (f2 - f3)) - ((f3 - endPoint2.x) * (startPoint.y - f4))) / a2;
            float f6 = startPoint.x;
            float a3 = kw5.a(endPoint.x, f6, f5, f6);
            float f7 = startPoint.y;
            return new PointF(a3, kw5.a(endPoint.y, f7, f5, f7));
        }
    }

    @JvmStatic
    public static final boolean isClockwise(List<? extends PointF> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.size() < 3) {
            kg8.H(TAG, 3, GeometryUtil$isClockwise$1.INSTANCE);
            return false;
        }
        PointF pointF = (PointF) list.get(0);
        int size = list.size() - 1;
        int i = 1;
        double d = 0.0d;
        while (i < size) {
            i++;
            d += (double) triangleSignedArea(pointF, (PointF) list.get(i), (PointF) list.get(i));
        }
        if (d < 0.0d) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean isInPolygon(RectF rectF, List<? extends PointF> list) {
        Intrinsics.checkNotNullParameter(rectF, "<this>");
        Intrinsics.checkNotNullParameter(list, "polygon");
        PointF pointF = new PointF(rectF.left, rectF.top);
        PointF pointF2 = new PointF(rectF.left, rectF.bottom);
        PointF pointF3 = new PointF(rectF.right, rectF.top);
        PointF pointF4 = new PointF(rectF.right, rectF.bottom);
        if (!isPointInPolygon(pointF, list) || !isPointInPolygon(pointF2, list) || !isPointInPolygon(pointF3, list) || !isPointInPolygon(pointF4, list)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    private static final boolean isPointInPolygon(PointF pointF, List<? extends PointF> list) {
        boolean z;
        int size = list.size();
        int i = 0;
        boolean z2 = false;
        while (i < size) {
            int i2 = i + 1;
            int i3 = i2 % size;
            boolean z3 = true;
            if (isPointOnSegment(pointF, (PointF) list.get(i), (PointF) list.get(i3))) {
                return true;
            }
            if (((PointF) list.get(i)).y > pointF.y) {
                z = true;
            } else {
                z = false;
            }
            if (((PointF) list.get(i3)).y <= pointF.y) {
                z3 = false;
            }
            if (z != z3) {
                if (pointF.x < (((pointF.y - ((PointF) list.get(i)).y) * (((PointF) list.get(i3)).x - ((PointF) list.get(i)).x)) / (((PointF) list.get(i3)).y - ((PointF) list.get(i)).y)) + ((PointF) list.get(i)).x) {
                    z2 = !z2;
                }
            }
            i = i2;
        }
        return z2;
    }

    @JvmStatic
    private static final boolean isPointOnSegment(PointF pointF, PointF pointF2, PointF pointF3) {
        float f = pointF3.x;
        float f2 = pointF2.x;
        float f3 = f - f2;
        float f4 = pointF3.y;
        float f5 = pointF2.y;
        float f6 = f4 - f5;
        float f7 = (f6 * f6) + (f3 * f3);
        if (f7 < 0.001f) {
            float f8 = pointF.x - f2;
            float f9 = pointF.y - f5;
            if ((f9 * f9) + (f8 * f8) <= 1.0000001E-6f) {
                return true;
            }
            return false;
        }
        float f10 = pointF.x;
        float f11 = f10 - f2;
        float f12 = pointF.y;
        float f13 = f12 - f5;
        float f14 = (f13 * f6) + (f11 * f3);
        if (f14 < 0.0f) {
            if ((f13 * f13) + (f11 * f11) <= 1.0000001E-6f) {
                return true;
            }
            return false;
        } else if (f14 > f7) {
            float f15 = f10 - f;
            float f16 = f12 - f4;
            if ((f16 * f16) + (f15 * f15) <= 1.0000001E-6f) {
                return true;
            }
            return false;
        } else {
            float f17 = f14 / f7;
            double d = (double) 2;
            if (((float) Math.pow((double) (f10 - ((f3 * f17) + f2)), d)) + ((float) Math.pow((double) (pointF.y - ((f17 * f6) + f5)), d)) <= 1.0000001E-6f) {
                return true;
            }
            return false;
        }
    }

    @JvmStatic
    private static final Pair<Float, Float> pointToSegmentDistance(PointF pointF, PointF pointF2, PointF pointF3) {
        boolean z;
        Pair<Float, Float> pair;
        PointF pointF4 = new PointF(pointF3.x - pointF2.x, pointF3.y - pointF2.y);
        PointF pointF5 = new PointF(pointF.x - pointF2.x, pointF.y - pointF2.y);
        PointF pointF6 = new PointF(pointF.x - pointF3.x, pointF.y - pointF3.y);
        float f = pointF4.x;
        float f2 = pointF4.y;
        float f3 = (f2 * f2) + (f * f);
        if (f3 == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return new Pair<>(Float.valueOf(pointF5.x), Float.valueOf(pointF5.y));
        }
        float f4 = pointF5.x;
        float f5 = pointF5.y;
        float f6 = ((f2 * f5) + (f * f4)) / f3;
        if (f6 < 0.0f) {
            return new Pair<>(Float.valueOf(f4), Float.valueOf(f5));
        }
        if (f6 > 1.0f) {
            pair = new Pair<>(Float.valueOf(pointF6.x), Float.valueOf(pointF6.y));
        } else {
            PointF pointF7 = new PointF((pointF4.x * f6) + pointF2.x, (f6 * pointF4.y) + pointF2.y);
            pair = new Pair<>(Float.valueOf(pointF.x - pointF7.x), Float.valueOf(pointF.y - pointF7.y));
        }
        return pair;
    }

    @JvmStatic
    private static final float triangleSignedArea(PointF pointF, PointF pointF2, PointF pointF3) {
        float f = pointF.x;
        float f2 = pointF2.y;
        float f3 = pointF3.y;
        float f4 = pointF2.x;
        float f5 = pointF.y;
        return (((f5 - f2) * pointF3.x) + kw5.a(f3, f5, f4, (f2 - f3) * f)) * 0.5f;
    }

    @JvmStatic
    private static final boolean isClockwise(PointF pointF, Line line) {
        return triangleSignedArea(pointF, line.getStartPoint(), line.getEndPoint()) < 0.0f;
    }
}
