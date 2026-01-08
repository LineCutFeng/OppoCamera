package com.oplus.gallery.photoeditor.common.drawable;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.w90;
import com.oplus.aiunit.vision.wk4;
import com.oplus.gallery.foundation.ui.R$color;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.base.processor.entry.ColorSizeEntry$BoldStateEntry;
import com.oplus.gallery.photoeditor.base.processor.entry.ColorSizeEntry$ColorEntry;
import com.oplus.gallery.photoeditor.common.drawable.OperationStep;
import java.util.Stack;

/* loaded from: classes10.dex */
public abstract class EditableDrawable {
    public static final PointF y = new PointF(-1.0f, -1.0f);

    /* renamed from: a  reason: collision with root package name */
    public final Context f14681a;
    public boolean b;
    public float e;
    public final Paint f;
    public final Paint g;
    public final DrawableType h;
    public final wk4 i;
    public ColorSizeEntry$ColorEntry j;
    public final Stack<OperationStep> l;
    public a m;
    public final PorterDuffColorFilter q;
    public final Resources r;
    public boolean s;
    public Drawable t;
    public Drawable u;
    public Drawable v;
    public String x;
    public boolean c = false;
    public boolean d = false;
    public final Stack<OperationStep> k = new Stack<>();
    public boolean n = true;
    public final Matrix o = new Matrix();
    public final Path p = new Path();
    public final RectF w = new RectF();

    /* loaded from: classes10.dex */
    public enum DrawableType {
        FREE_LINE,
        PENCIL,
        LINE,
        RECTANGLE,
        OVAL,
        ARROW,
        TEXT
    }

    /* loaded from: classes10.dex */
    public interface a {
        RectF f();
    }

    public EditableDrawable(Context context, ColorSizeEntry$ColorEntry colorSizeEntry$ColorEntry, wk4 wk4, Matrix matrix, DrawableType drawableType) {
        int i;
        Stack<OperationStep> stack = new Stack<>();
        this.l = stack;
        this.f14681a = context;
        Resources resources = context.getResources();
        this.r = resources;
        this.h = drawableType;
        wk4 wk42 = new wk4();
        this.i = wk42;
        wk42.f11725a = wk4.f11725a;
        wk42.b = wk4.b;
        wk42.c = wk4.c;
        this.j = colorSizeEntry$ColorEntry;
        DrawableType drawableType2 = DrawableType.TEXT;
        if (drawableType == drawableType2) {
            i = R$dimen.picture3d_doodle_drawable_outer_rect_offset_text;
        } else {
            i = R$dimen.picture3d_doodle_drawable_outer_rect_offset;
        }
        this.e = w90.p((float) context.getResources().getDimensionPixelSize(i), matrix);
        float f = wk4.b;
        float p = w90.p(((wk4.f11725a - f) * wk4.c) + f, matrix);
        Paint paint = new Paint();
        this.g = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(context.getColor(R$color.common_C12));
        paint.setStrokeWidth((float) resources.getDimensionPixelSize(R$dimen.picture3d_doodle_drawable_outer_rect_stroke_width));
        paint.setShadowLayer(resources.getDimension(R$dimen.picture3d_doodle_drawable_outer_rect_shadow_stroke_width), 0.0f, 0.0f, context.getColor(R$color.common_C32));
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setFlags(1);
        paint2.setFilterBitmap(true);
        if (drawableType == drawableType2) {
            TextPaint textPaint = new TextPaint();
            this.f = textPaint;
            textPaint.setAntiAlias(true);
            textPaint.setColor(colorSizeEntry$ColorEntry.getColor());
            textPaint.setStrokeWidth(p);
            e eVar = new e((c) this);
            v(eVar);
            stack.push(eVar);
        } else {
            Paint paint3 = new Paint();
            this.f = paint3;
            paint3.setAntiAlias(true);
            paint3.setStyle(Paint.Style.STROKE);
            paint3.setColor(colorSizeEntry$ColorEntry.getColor());
            paint3.setStrokeWidth(p);
            v(new OperationStep((c) this));
        }
        this.q = new PorterDuffColorFilter(resources.getColor(com.oplus.gallery.photoeditor.R$color.picture3d_doodle_drawable_press_color, null), PorterDuff.Mode.SRC_ATOP);
    }

    public abstract void B(OperationStep.OperateType operateType, Path path, PointF pointF, PointF pointF2);

    public final void b(Canvas canvas, Matrix matrix, OperationStep operationStep) {
        if (this.n) {
            g(canvas, operationStep);
            if (operationStep != null) {
                canvas.save();
                canvas.concat(operationStep.d());
                if (this.b) {
                    Matrix matrix2 = this.o;
                    if (matrix.invert(matrix2)) {
                        canvas.concat(matrix2);
                    }
                    Path h = operationStep.h();
                    Path path = this.p;
                    if (path == null) {
                        kg8.K("EditableDrawable", "mapPath, outPath is null", null);
                    } else {
                        path.reset();
                        h.transform(matrix, path);
                    }
                    canvas.drawPath(path, this.g);
                    Drawable drawable = this.t;
                    PointF pointF = y;
                    PorterDuffColorFilter porterDuffColorFilter = this.q;
                    if (drawable != null) {
                        if (!this.s || operationStep.f14682a != OperationStep.OperateType.DELETE) {
                            drawable.setColorFilter(null);
                        } else {
                            drawable.setColorFilter(porterDuffColorFilter);
                        }
                        if (operationStep.c() != null && !pointF.equals(operationStep.c())) {
                            PointF k = w90.k(matrix, operationStep.c().x, operationStep.c().y);
                            f(k.x, k.y, drawable, canvas);
                        }
                    }
                    Drawable drawable2 = this.u;
                    if (drawable2 != null) {
                        if (!this.s || operationStep.f14682a != OperationStep.OperateType.ROTATE) {
                            drawable2.setColorFilter(null);
                        } else {
                            drawable2.setColorFilter(porterDuffColorFilter);
                        }
                        if (operationStep.j() != null && !pointF.equals(operationStep.j())) {
                            PointF k2 = w90.k(matrix, operationStep.j().x, operationStep.j().y);
                            f(k2.x, k2.y, drawable2, canvas);
                        }
                    }
                    Drawable drawable3 = this.v;
                    if (drawable2 != null) {
                        if (!this.s || operationStep.f14682a != OperationStep.OperateType.STRETCH) {
                            drawable3.setColorFilter(null);
                        } else {
                            drawable3.setColorFilter(porterDuffColorFilter);
                        }
                        if (operationStep.l() != null && !pointF.equals(operationStep.l())) {
                            PointF k3 = w90.k(matrix, operationStep.l().x, operationStep.l().y);
                            f(k3.x, k3.y, drawable3, canvas);
                        }
                    }
                }
                canvas.restore();
            }
        }
    }

    public final void c(Canvas canvas, OperationStep operationStep, boolean z) {
        if (this.n) {
            g(canvas, operationStep);
            if (z && operationStep != null) {
                canvas.save();
                canvas.concat(operationStep.d());
                if (this.b) {
                    Path h = operationStep.h();
                    RectF rectF = this.w;
                    if (h.isRect(rectF)) {
                        Paint paint = this.g;
                        if (paint.getColor() != 0) {
                            float l = l();
                            canvas.drawRoundRect(rectF, l, l, paint);
                        }
                    }
                    Drawable drawable = this.t;
                    PointF pointF = y;
                    PorterDuffColorFilter porterDuffColorFilter = this.q;
                    if (drawable != null) {
                        if (!this.s || operationStep.f14682a != OperationStep.OperateType.DELETE) {
                            drawable.setColorFilter(null);
                        } else {
                            drawable.setColorFilter(porterDuffColorFilter);
                        }
                        if (operationStep.c() != null && !pointF.equals(operationStep.c())) {
                            f(operationStep.c().x, operationStep.c().y, drawable, canvas);
                        }
                    }
                    Drawable drawable2 = this.u;
                    if (drawable2 != null) {
                        if (!this.s || operationStep.f14682a != OperationStep.OperateType.ROTATE) {
                            drawable2.setColorFilter(null);
                        } else {
                            drawable2.setColorFilter(porterDuffColorFilter);
                        }
                        if (operationStep.j() != null && !pointF.equals(operationStep.j())) {
                            f(operationStep.j().x, operationStep.j().y, drawable2, canvas);
                        }
                    }
                    Drawable drawable3 = this.v;
                    if (drawable3 != null) {
                        if (!this.s || operationStep.f14682a != OperationStep.OperateType.STRETCH) {
                            drawable3.setColorFilter(null);
                        } else {
                            drawable3.setColorFilter(porterDuffColorFilter);
                        }
                        if (operationStep.l() != null && !pointF.equals(operationStep.l())) {
                            f(operationStep.l().x, operationStep.l().y, drawable3, canvas);
                        }
                    }
                }
                canvas.restore();
            }
        }
    }

    public final void d(Canvas canvas, boolean z) {
        if (this.n) {
            Stack<OperationStep> stack = this.k;
            if (stack.size() > 0) {
                c(canvas, stack.peek(), z);
            }
        }
    }

    public void f(float f, float f2, Drawable drawable, Canvas canvas) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        int i = (int) (f - (((float) intrinsicWidth) / 2.0f));
        int i2 = (int) (f2 - (((float) intrinsicHeight) / 2.0f));
        drawable.setBounds(i, i2, intrinsicWidth + i, intrinsicHeight + i2);
        drawable.draw(canvas);
    }

    public void g(Canvas canvas, OperationStep operationStep) {
        if (operationStep != null) {
            canvas.save();
            canvas.concat(operationStep.d());
            canvas.drawPath(operationStep.i(), this.f);
            canvas.restore();
        }
    }

    public ColorSizeEntry$ColorEntry h() {
        return null;
    }

    public float i() {
        return (this.g.getStrokeWidth() / 2.0f) + (this.f.getStrokeWidth() / 2.0f) + this.e;
    }

    public final PointF j() {
        Stack<OperationStep> stack = this.k;
        if (stack.size() <= 0) {
            return y;
        }
        return stack.peek().f();
    }

    public final PointF[] k(PointF pointF, PointF pointF2) {
        PointF pointF3 = y;
        if (pointF3.equals(pointF) || pointF3.equals(pointF2)) {
            return null;
        }
        float min = Math.min(pointF.x, pointF2.x);
        float min2 = Math.min(pointF.y, pointF2.y);
        float max = Math.max(pointF.x, pointF2.x);
        float max2 = Math.max(pointF.y, pointF2.y);
        float i = i();
        float n = n();
        float f = min - i;
        float f2 = min2 - n;
        float f3 = max + i;
        float f4 = max2 + n;
        return new PointF[]{new PointF(f, f2), new PointF(f3, f2), new PointF(f3, f4), new PointF(f, f4)};
    }

    public float l() {
        return this.r.getDimension(R$dimen.picture3d_doodle_drawable_outer_rect_round);
    }

    public final PointF m() {
        Stack<OperationStep> stack = this.k;
        if (stack.size() <= 0) {
            return y;
        }
        return stack.peek().k();
    }

    public float n() {
        return (this.g.getStrokeWidth() / 2.0f) + (this.f.getStrokeWidth() / 2.0f) + this.e;
    }

    public final boolean o(PointF pointF) {
        if (pointF == null) {
            return false;
        }
        Stack<OperationStep> stack = this.k;
        if (stack.size() > 0) {
            pointF = stack.peek().G(pointF.x, pointF.y);
        }
        PointF k = stack.peek().k();
        PointF f = stack.peek().f();
        kg8.d("EditableDrawable", "inOutRect, point = " + pointF + ", startPoint = " + k + ", endPoint = " + f);
        PointF pointF2 = y;
        if (!pointF2.equals(k) && !pointF2.equals(f)) {
            float min = Math.min(k.x, f.x);
            float min2 = Math.min(k.y, f.y);
            float max = Math.max(k.x, f.x);
            float max2 = Math.max(k.y, f.y);
            float i = i();
            float n = n();
            float f2 = pointF.x;
            if (f2 >= min - i && f2 <= max + i) {
                float f3 = pointF.y;
                if (f3 >= min2 - n && f3 <= max2 + n) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean p() {
        return this.k.empty();
    }

    public final OperationStep r() {
        Stack<OperationStep> stack = this.k;
        if (stack.size() > 0) {
            return stack.peek();
        }
        return null;
    }

    public abstract boolean s(PointF pointF, PointF pointF2, PointF pointF3);

    public final OperationStep t() {
        Stack<OperationStep> stack = this.k;
        if (stack.size() <= 0) {
            return null;
        }
        OperationStep pop = stack.pop();
        q();
        return pop;
    }

    public final OperationStep u() {
        Stack<OperationStep> stack = this.l;
        if (stack.size() > 0) {
            return stack.pop();
        }
        return null;
    }

    public final void v(OperationStep operationStep) {
        this.k.push(operationStep);
        q();
    }

    public void x(boolean z) {
        this.b = z;
    }

    public void y(wk4 wk4, Matrix matrix) {
        if (wk4 != null) {
            this.i.c = wk4.c;
            float f = wk4.b;
            this.f.setStrokeWidth(w90.p(((wk4.f11725a - f) * wk4.c) + f, matrix));
        }
    }

    public void q() {
    }

    public void w(ColorSizeEntry$BoldStateEntry colorSizeEntry$BoldStateEntry) {
    }

    public void z(ColorSizeEntry$ColorEntry colorSizeEntry$ColorEntry) {
    }

    public void A(PointF[] pointFArr, PointF pointF, PointF pointF2, PointF pointF3) {
    }
}
