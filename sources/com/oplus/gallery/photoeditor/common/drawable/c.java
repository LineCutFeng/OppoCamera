package com.oplus.gallery.photoeditor.common.drawable;

import android.graphics.Path;
import android.graphics.PointF;
import com.oplus.gallery.photoeditor.common.drawable.OperationStep;

/* compiled from: RectangleDrawable.java */
/* loaded from: classes10.dex */
public class c extends EditableDrawable {
    @Override // com.oplus.gallery.photoeditor.common.drawable.EditableDrawable
    public void A(PointF[] pointFArr, PointF pointF, PointF pointF2, PointF pointF3) {
        if (pointFArr == null || pointFArr.length < 4) {
            PointF pointF4 = EditableDrawable.y;
            pointF.set(pointF4);
            pointF2.set(pointF4);
            pointF3.set(pointF4);
            return;
        }
        float f = Float.NEGATIVE_INFINITY;
        float f2 = Float.POSITIVE_INFINITY;
        float f3 = Float.NEGATIVE_INFINITY;
        float f4 = Float.POSITIVE_INFINITY;
        for (int i = 0; i < 4; i++) {
            PointF pointF5 = pointFArr[i];
            float f5 = pointF5.x;
            if (f4 > f5) {
                f4 = f5;
            }
            float f6 = pointF5.y;
            if (f2 > f6) {
                f2 = f6;
            }
            if (f < f5) {
                f = f5;
            }
            if (f3 < f6) {
                f3 = f6;
            }
        }
        pointF.set(f4, f2);
        pointF2.set(f, f2);
        pointF3.set(f, f3);
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.EditableDrawable
    public void B(OperationStep.OperateType operateType, Path path, PointF pointF, PointF pointF2) {
        path.reset();
        path.moveTo(pointF.x, pointF.y);
        path.lineTo(pointF2.x, pointF.y);
        path.lineTo(pointF2.x, pointF2.y);
        path.lineTo(pointF.x, pointF2.y);
        path.close();
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.EditableDrawable
    public boolean s(PointF pointF, PointF pointF2, PointF pointF3) {
        return o(pointF);
    }
}
