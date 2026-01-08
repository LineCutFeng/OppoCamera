package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.os.SystemClock;
import com.oplus.gallery.foundation.opengl.transform.Matrix;
import com.oplus.gallery.foundation.opengl.transform.Pose;
import com.oplus.gallery.photoeditor.common.drawable.EditableDrawable;
import com.oplus.gallery.photoeditor.common.drawable.OperationStep;
import java.util.Stack;

/* compiled from: DrawableBuffer.java */
/* loaded from: classes10.dex */
public final class rv5 {

    /* renamed from: a  reason: collision with root package name */
    public Bitmap f9644a;
    public int b;
    public final Canvas c;

    public rv5(int i, int i2, Matrix matrix) {
        android.graphics.Matrix matrix2 = new android.graphics.Matrix();
        new android.graphics.Matrix();
        Pose pose = new Pose();
        new Pose();
        Paint paint = new Paint();
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        this.f9644a = createBitmap;
        this.b = createBitmap.getGenerationId();
        pose.apply(matrix);
        Canvas canvas = new Canvas(this.f9644a);
        this.c = canvas;
        canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        canvas.scale(pose.getScale(), pose.getScale(), 0.0f, 0.0f);
        matrix2.postTranslate(pose.getX(), pose.getY());
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
    }

    public final boolean a(EditableDrawable editableDrawable) {
        Path path;
        Path path2;
        Stack<OperationStep> stack = editableDrawable.k;
        if (stack.size() <= 0) {
            path = null;
        } else {
            path = stack.peek().c;
        }
        if (path != null) {
            Stack<OperationStep> stack2 = editableDrawable.k;
            if (stack2.size() <= 0) {
                path2 = null;
            } else {
                path2 = stack2.peek().c;
            }
            if (!path2.isEmpty()) {
                if (editableDrawable.b || editableDrawable.d) {
                    kg8.e("DrawableBuffer", "addDrawableOnBuffer do not need add to buffer!", null);
                    return false;
                }
                Canvas canvas = this.c;
                canvas.save();
                editableDrawable.d(canvas, false);
                editableDrawable.d = true;
                canvas.restore();
                Bitmap bitmap = this.f9644a;
                if (bitmap == null || this.b == bitmap.getGenerationId()) {
                    kg8.e("DrawableBuffer", "addDrawableOnBuffer same id!", null);
                    return false;
                }
                kg8.e("DrawableBuffer", "addDrawableOnBuffer oldId = " + this.b + ", newId = " + this.f9644a.getGenerationId(), null);
                this.b = this.f9644a.getGenerationId();
                return true;
            }
        }
        kg8.e("DrawableBuffer", "addDrawableOnBuffer: can't draw empty path!", null);
        return false;
    }

    public final void b(Stack stack, EditableDrawable editableDrawable) {
        long uptimeMillis = SystemClock.uptimeMillis();
        if (editableDrawable != null) {
            editableDrawable.d = false;
        }
        Canvas canvas = this.c;
        canvas.save();
        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        int size = stack.size();
        sum.a("rebuildBuffer enter. size = ", size, "DrawableBuffer", null);
        for (int i = 0; i < size; i++) {
            EditableDrawable editableDrawable2 = (EditableDrawable) stack.get(i);
            editableDrawable2.d = false;
            if (!editableDrawable2.b) {
                editableDrawable2.d(canvas, false);
                editableDrawable2.d = true;
            }
        }
        canvas.restore();
        Bitmap bitmap = this.f9644a;
        if (bitmap == null || this.b == bitmap.getGenerationId()) {
            kg8.e("DrawableBuffer", "rebuildBuffer same id!", null);
            return;
        }
        kg8.e("DrawableBuffer", "rebuildBuffer oldId = " + this.b + ", newId = " + this.f9644a.getGenerationId(), null);
        this.b = this.f9644a.getGenerationId();
        kg8.e("DrawableBuffer", "rebuildBuffer end. cost time = " + (SystemClock.uptimeMillis() - uptimeMillis) + ", bitmap id = " + this.f9644a.getGenerationId(), null);
    }
}
