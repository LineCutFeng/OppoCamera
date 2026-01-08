package com.oplus.gallery.photoeditor.common.drawable;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.wk4;
import com.oplus.gallery.photoeditor.base.processor.entry.ColorSizeEntry$ColorEntry;
import com.oplus.gallery.photoeditor.common.drawable.EditableDrawable;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IconDrawable.kt */
/* loaded from: classes10.dex */
public class b extends c {
    public final Drawable z;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, Matrix matrix, Drawable drawable, wk4 wk4) {
        super(context, ColorSizeEntry$ColorEntry.TRANSPARENT, wk4, matrix, EditableDrawable.DrawableType.RECTANGLE);
        Intrinsics.checkNotNullParameter(wk4, "size");
        this.z = drawable;
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.EditableDrawable
    public final void g(Canvas canvas, OperationStep operationStep) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(operationStep, "step");
        Drawable drawable = this.z;
        if (drawable == null) {
            kg8.o("IconDrawable", "drawPath: icon is null.Please check", null);
            return;
        }
        canvas.save();
        canvas.concat(operationStep.d());
        int min = (int) Math.min(operationStep.k().x, operationStep.f().x);
        int min2 = (int) Math.min(operationStep.k().y, operationStep.f().y);
        drawable.setBounds(min, min2, ((int) Math.abs(operationStep.f().x - operationStep.k().x)) + min, ((int) Math.abs(operationStep.f().y - operationStep.k().y)) + min2);
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.c, com.oplus.gallery.photoeditor.common.drawable.EditableDrawable
    public final boolean s(PointF pointF, PointF pointF2, PointF pointF3) {
        Intrinsics.checkNotNullParameter(pointF, "currPoints");
        Intrinsics.checkNotNullParameter(pointF2, "startPoint");
        Intrinsics.checkNotNullParameter(pointF3, "endPoint");
        return o(pointF);
    }
}
