package com.oplus.gallery.photopager.animationcontrol.scrollerimpl;

import com.oplus.aiunit.vision.d0f;
import com.oplus.aiunit.vision.kw5;
import com.oplus.aiunit.vision.zl2;
import com.oplus.gallery.photopager.animationcontrol.scrollerimpl.BoundingBox;

/* compiled from: ProjectionBoundBox.kt */
/* loaded from: classes10.dex */
public class b extends BoundingBox {
    public final String toString() {
        BoundingBox.Boundary boundary = BoundingBox.Boundary.LEFT;
        BoundingBox.Boundary boundary2 = BoundingBox.Boundary.TOP;
        BoundingBox.Boundary boundary3 = BoundingBox.Boundary.FRONT;
        BoundingBox.Axis axis = BoundingBox.Axis.X;
        int b = BoundingBox.b(boundary, boundary2, boundary3, axis);
        float[] fArr = this.b;
        float f = fArr[b];
        BoundingBox.Axis axis2 = BoundingBox.Axis.Y;
        float f2 = fArr[BoundingBox.b(boundary, boundary2, boundary3, axis2)];
        BoundingBox.Boundary boundary4 = BoundingBox.Boundary.RIGHT;
        float f3 = fArr[BoundingBox.b(boundary4, boundary2, boundary3, axis)];
        float f4 = fArr[BoundingBox.b(boundary4, boundary2, boundary3, axis2)];
        BoundingBox.Boundary boundary5 = BoundingBox.Boundary.BOTTOM;
        float f5 = fArr[BoundingBox.b(boundary, boundary5, boundary3, axis)];
        float f6 = fArr[BoundingBox.b(boundary, boundary5, boundary3, axis2)];
        float f7 = fArr[BoundingBox.b(boundary4, boundary5, boundary3, axis)];
        float f8 = fArr[BoundingBox.b(boundary4, boundary5, boundary3, axis2)];
        double d = (double) 2;
        float sqrt = (float) Math.sqrt((double) (((float) Math.pow((double) (f - f3), d)) + ((float) Math.pow((double) (f2 - f4), d))));
        float sqrt2 = (float) Math.sqrt((double) (((float) Math.pow((double) (f5 - f7), d)) + ((float) Math.pow((double) (f6 - f8), d))));
        float sqrt3 = (float) Math.sqrt((double) (((float) Math.pow((double) (f - f5), d)) + ((float) Math.pow((double) (f2 - f6), d))));
        float a2 = kw5.a(sqrt2, sqrt, 0.5f, sqrt);
        float a3 = kw5.a((float) Math.sqrt((double) (((float) Math.pow((double) (f3 - f7), d)) + ((float) Math.pow((double) (f4 - f8), d)))), sqrt3, 0.5f, sqrt3);
        StringBuilder a4 = d0f.a("OOBB[box: (LTF(", f, ", ", f2, "), RTF(");
        zl2.a(a4, f3, ", ", f4, "), LBF(");
        zl2.a(a4, f5, ", ", f6, "), RBF(");
        zl2.a(a4, f7, ", ", f8, ")), size: (");
        a4.append(a2);
        a4.append(", ");
        a4.append(a3);
        a4.append(")]");
        return a4.toString();
    }
}
