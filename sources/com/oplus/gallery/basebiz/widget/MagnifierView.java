package com.oplus.gallery.basebiz.widget;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.PixelCopy;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import androidx.core.view.ViewCompat;
import com.oplus.aiunit.vision.tgc;
import com.oplus.aiunit.vision.x2c;
import com.oplus.aiunit.vision.y2c;
import com.oplus.gallery.basebiz.R$dimen;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MagnifierView.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/basebiz/widget/MagnifierView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMagnifierView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MagnifierView.kt\ncom/oplus/gallery/basebiz/widget/MagnifierView\n+ 2 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,340:1\n95#2:341\n*S KotlinDebug\n*F\n+ 1 MagnifierView.kt\ncom/oplus/gallery/basebiz/widget/MagnifierView\n*L\n188#1:341\n*E\n"})
/* loaded from: classes8.dex */
public final class MagnifierView extends View {
    public static final /* synthetic */ int r = 0;

    /* renamed from: a  reason: collision with root package name */
    public final float f13514a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;
    public final RectF f;
    public final RectF g;
    public final Rect h;
    public final Rect i;
    public final PointF j;
    public boolean k;
    public final Paint l;
    public final PorterDuffXfermode m;
    public Canvas n;
    public final ArrayList<Pair<View, Boolean>> o;
    public Bitmap p;
    public Bitmap q;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MagnifierView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a(View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.o.add(new Pair<>(view, Boolean.valueOf(z)));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Bitmap bitmap;
        View view;
        float f;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float f2 = (float) this.c;
        float f3 = this.f13514a;
        float f4 = (float) 2;
        float f5 = (f2 / f3) / f4;
        float f6 = (float) this.d;
        float f7 = (f6 / f3) / f4;
        PointF pointF = this.j;
        float floatValue = ((Number) tgc.f(Float.valueOf(pointF.x), Float.valueOf(f5), Float.valueOf(((float) getWidth()) - f5))).floatValue();
        float floatValue2 = ((Number) tgc.f(Float.valueOf(pointF.y), Float.valueOf(f7), Float.valueOf(((float) getHeight()) - f7))).floatValue();
        Rect rect = this.h;
        rect.set((int) (floatValue - f5), (int) (floatValue2 - f7), (int) (floatValue + f5), (int) (floatValue2 + f7));
        float f8 = pointF.x;
        float f9 = pointF.y - ((float) this.b);
        float f10 = f6 / 2.0f;
        float f11 = f2 / 2.0f;
        int i = 0;
        if (f9 - f10 < 0.0f) {
            float f12 = f10 - f9;
            if (this.k) {
                f = f8 + f12;
            } else {
                f = f8 - f12;
            }
            if (f - f11 < 0.0f) {
                f8 += f12;
                this.k = true;
            } else if (f + f11 > ((float) getWidth())) {
                f8 = pointF.x - f12;
                this.k = false;
            } else {
                f9 = f10;
                f8 = f;
            }
            f9 = f10;
        }
        float floatValue3 = ((Number) tgc.f(Float.valueOf(f8), Float.valueOf(f11), Float.valueOf(((float) getWidth()) - f11))).floatValue();
        float floatValue4 = ((Number) tgc.f(Float.valueOf(f9), Float.valueOf(f10), Float.valueOf(((float) getHeight()) - f10))).floatValue();
        RectF rectF = this.f;
        rectF.set(floatValue3 - f11, floatValue4 - f10, floatValue3 + f11, floatValue4 + f10);
        RectF rectF2 = this.g;
        float f13 = (float) 1;
        rectF2.set(rectF.left - f13, rectF.top - f13, rectF.right + f13, rectF.bottom + f13);
        Paint paint = this.l;
        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
        paint.setAlpha(32);
        paint.setShadowLayer(10.0f, 0.0f, 0.0f, ViewCompat.MEASURED_STATE_MASK);
        paint.setMaskFilter(new BlurMaskFilter(4.0f, BlurMaskFilter.Blur.NORMAL));
        float f14 = this.e;
        canvas.drawRoundRect(rectF, f14, f14, paint);
        paint.setStyle(Paint.Style.FILL);
        paint.setShadowLayer(0.0f, 0.0f, 0.0f, ViewCompat.MEASURED_STATE_MASK);
        paint.setMaskFilter(null);
        paint.setAlpha(255);
        paint.setMaskFilter(null);
        ArrayList<Pair<View, Boolean>> arrayList = this.o;
        if (arrayList.isEmpty()) {
            ViewParent parent = getParent();
            if (parent instanceof View) {
                view = (View) parent;
            } else {
                view = null;
            }
            if (view != null) {
                a(view, true);
            }
        }
        Iterator<Pair<View, Boolean>> it = arrayList.iterator();
        while (it.hasNext()) {
            Pair<View, Boolean> next = it.next();
            View component1 = next.component1();
            boolean booleanValue = next.component2().booleanValue();
            boolean z = component1 instanceof SurfaceView;
            Rect rect2 = this.i;
            if (z) {
                SurfaceView surfaceView = (SurfaceView) component1;
                bitmap = this.p;
                if (bitmap != null) {
                    bitmap.eraseColor(i);
                } else {
                    bitmap = Bitmap.createBitmap(rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888);
                    this.p = bitmap;
                }
                PixelCopy.request(surfaceView, rect, bitmap, new x2c(), getHandler());
            } else if (booleanValue) {
                Context context = component1.getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                Window window = ((Activity) context).getWindow();
                Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
                Bitmap bitmap2 = this.p;
                if (bitmap2 != null) {
                    bitmap2.eraseColor(i);
                } else {
                    bitmap2 = Bitmap.createBitmap(rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888);
                    this.p = bitmap2;
                }
                PixelCopy.request(window, rect, bitmap2, new y2c(), getHandler());
                bitmap = bitmap2;
            } else {
                Bitmap bitmap3 = this.q;
                if (bitmap3 != null) {
                    bitmap3.eraseColor(i);
                } else {
                    bitmap3 = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
                    this.q = bitmap3;
                    Intrinsics.checkNotNullExpressionValue(bitmap3, "apply(...)");
                }
                Canvas canvas2 = this.n;
                if (canvas2 == null) {
                    canvas2 = new Canvas();
                    this.n = canvas2;
                }
                canvas2.setBitmap(bitmap3);
                component1.draw(canvas2);
                canvas2.setBitmap(null);
                bitmap = Bitmap.createBitmap(bitmap3, rect.left, rect.top, rect.width(), rect.height());
                Intrinsics.checkNotNullExpressionValue(bitmap, "createBitmap(...)");
            }
            if (bitmap != null && !bitmap.isRecycled()) {
                int saveLayer = canvas.saveLayer(rectF, paint);
                canvas.drawRoundRect(rectF, f14, f14, paint);
                paint.setColor(ViewCompat.MEASURED_STATE_MASK);
                paint.setXfermode(this.m);
                canvas.drawBitmap(bitmap, rect2, rectF2, paint);
                paint.setXfermode(null);
                canvas.restoreToCount(saveLayer);
            }
            i = 0;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        super.onMeasure(i, i2);
        Bitmap bitmap = this.q;
        if (bitmap != null) {
            boolean z2 = true;
            if (bitmap == null || getMeasuredWidth() != bitmap.getWidth()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                Bitmap bitmap2 = this.q;
                if (bitmap2 == null || getMeasuredHeight() != bitmap2.getHeight()) {
                    z2 = false;
                }
                if (z2) {
                    return;
                }
            }
            Bitmap bitmap3 = this.q;
            if (bitmap3 != null) {
                bitmap3.recycle();
            }
            this.q = null;
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        Intrinsics.checkNotNullParameter(view, "changedView");
        super.onVisibilityChanged(view, i);
        if (i != 0) {
            Bitmap bitmap = this.p;
            if (bitmap != null) {
                bitmap.recycle();
            }
            this.p = null;
            Bitmap bitmap2 = this.q;
            if (bitmap2 != null) {
                bitmap2.recycle();
            }
            this.q = null;
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MagnifierView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ MagnifierView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MagnifierView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f13514a = 1.25f;
        this.b = getResources().getDimensionPixelSize(R$dimen.base_magnifier_default_vertical_offset);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.base_magnifier_default_width);
        this.c = dimensionPixelSize;
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.base_magnifier_default_height);
        this.d = dimensionPixelSize2;
        this.e = (float) getResources().getDimensionPixelSize(R$dimen.base_magnifier_default_corner);
        this.f = new RectF();
        this.g = new RectF();
        this.h = new Rect();
        this.i = new Rect(0, 0, (int) (((float) dimensionPixelSize) / 1.25f), (int) (((float) dimensionPixelSize2) / 1.25f));
        this.j = new PointF();
        this.k = true;
        this.l = new Paint(5);
        this.m = new PorterDuffXfermode(PorterDuff.Mode.SRC_IN);
        this.o = new ArrayList<>();
    }
}
