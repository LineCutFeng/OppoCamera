package com.oplus.gallery.foundation.opengl.transform;

import android.graphics.PointF;
import com.oplus.aiunit.vision.irl;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Polygon.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u0006\u0010\b\u001a\u00020\u0004J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0003J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/oplus/gallery/foundation/opengl/transform/Polygon;", "", "vertices", "", "Landroid/graphics/PointF;", "(Ljava/util/List;)V", "getVertices", "()Ljava/util/List;", "center", "component1", "copy", "edges", "Lcom/oplus/gallery/foundation/opengl/transform/Line;", "equals", "", "other", "hashCode", "", "toString", "", "libopengl_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPolygon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Polygon.kt\ncom/oplus/gallery/foundation/opengl/transform/Polygon\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,38:1\n1855#2,2:39\n*S KotlinDebug\n*F\n+ 1 Polygon.kt\ncom/oplus/gallery/foundation/opengl/transform/Polygon\n*L\n32#1:39,2\n*E\n"})
/* loaded from: classes9.dex */
public final class Polygon {
    private final List<PointF> vertices;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends android.graphics.PointF> */
    /* JADX WARN: Multi-variable type inference failed */
    public Polygon(List<? extends PointF> list) {
        Intrinsics.checkNotNullParameter(list, "vertices");
        this.vertices = list;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.gallery.foundation.opengl.transform.Polygon */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Polygon copy$default(Polygon polygon, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = polygon.vertices;
        }
        return polygon.copy(list);
    }

    public final PointF center() {
        float f = 0.0f;
        float f2 = 0.0f;
        for (PointF pointF : this.vertices) {
            f += pointF.x;
            f2 += pointF.y;
        }
        return new PointF(f / ((float) this.vertices.size()), f2 / ((float) this.vertices.size()));
    }

    public final List<PointF> component1() {
        return this.vertices;
    }

    public final Polygon copy(List<? extends PointF> list) {
        Intrinsics.checkNotNullParameter(list, "vertices");
        return new Polygon(list);
    }

    public final List<Line> edges() {
        ArrayList arrayList = new ArrayList();
        int size = this.vertices.size();
        int i = 0;
        while (i < size) {
            List<PointF> list = this.vertices;
            i++;
            arrayList.add(new Line(this.vertices.get(i), list.get(i % list.size())));
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof Polygon) && Intrinsics.areEqual(this.vertices, ((Polygon) obj).vertices)) {
            return true;
        }
        return false;
    }

    public final List<PointF> getVertices() {
        return this.vertices;
    }

    public int hashCode() {
        return this.vertices.hashCode();
    }

    public String toString() {
        return irl.a(new StringBuilder("Polygon(vertices="), this.vertices, ')');
    }
}
