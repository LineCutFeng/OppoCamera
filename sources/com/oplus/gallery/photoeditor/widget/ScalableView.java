package com.oplus.gallery.photoeditor.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.md5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ScalableView.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001d\b\u0007\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0014\u0010\t\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006J\u0006\u0010\u000b\u001a\u00020\nR\u0014\u0010\u000f\u001a\u00020\f8BX\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00048BX\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0019"}, d2 = {"Lcom/oplus/gallery/photoeditor/widget/ScalableView;", "Landroid/widget/ImageView;", "Landroid/view/ScaleGestureDetector$OnScaleGestureListener;", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Landroid/graphics/RectF;", "getMatrixRectF", "Lkotlin/Function0;", "", "clickCallback", "setClickCallback", "Landroid/graphics/Matrix;", "getWallpaperMatrix", "", "getWallpaperScale", "()F", "wallpaperScale", "getWallpaperRectF", "()Landroid/graphics/RectF;", "wallpaperRectF", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SuppressLint({"AppCompatCustomView"})
/* loaded from: classes10.dex */
public final class ScalableView extends ImageView implements ScaleGestureDetector.OnScaleGestureListener, ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a  reason: collision with root package name */
    public final float f15161a;
    public final Matrix b;
    public final ScaleGestureDetector c;
    public final float[] d;
    public int e;
    public float f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public boolean m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public boolean u;
    public boolean v;
    public Function0<Unit> w;

    /* compiled from: ScalableView.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ScalableView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final RectF getMatrixRectF() {
        Matrix matrix = this.b;
        RectF rectF = new RectF();
        Drawable drawable = getDrawable();
        if (drawable != null) {
            rectF.set(0.0f, 0.0f, (float) drawable.getIntrinsicWidth(), (float) drawable.getIntrinsicHeight());
            matrix.mapRect(rectF);
        }
        return rectF;
    }

    private final RectF getWallpaperRectF() {
        RectF rectF = new RectF();
        Drawable drawable = getDrawable();
        if (drawable != null) {
            rectF.set(0.0f, 0.0f, (float) drawable.getIntrinsicWidth(), (float) drawable.getIntrinsicHeight());
            this.b.mapRect(rectF);
        }
        return rectF;
    }

    private final float getWallpaperScale() {
        Matrix matrix = this.b;
        float[] fArr = this.d;
        matrix.getValues(fArr);
        return fArr[0];
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0034, code lost:
        if ((r1 + r7) > ((float) r2)) goto L_0x0036;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0036, code lost:
        r7 = ((float) r2) - r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0053, code lost:
        if ((r0 + r8) < ((float) r6)) goto L_0x0069;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0067, code lost:
        if ((r0 + r8) > ((float) r6)) goto L_0x0069;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0069, code lost:
        r8 = ((float) r6) - r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0020, code lost:
        if ((r1 + r7) < ((float) r2)) goto L_0x0036;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.PointF a(float r7, float r8) {
        /*
            r6 = this;
            android.graphics.RectF r0 = r6.getWallpaperRectF()
            float r1 = r0.width()
            int r2 = r6.g
            float r3 = (float) r2
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r3 = 0
            if (r1 <= 0) goto L_0x0023
            float r1 = r0.left
            float r4 = r1 + r7
            int r4 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r4 <= 0) goto L_0x0019
            goto L_0x002b
        L_0x0019:
            float r1 = r0.right
            float r4 = r1 + r7
            float r5 = (float) r2
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 >= 0) goto L_0x0038
            goto L_0x0036
        L_0x0023:
            float r1 = r0.left
            float r4 = r1 + r7
            int r4 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r4 >= 0) goto L_0x002d
        L_0x002b:
            float r7 = -r1
            goto L_0x0038
        L_0x002d:
            float r1 = r0.right
            float r4 = r1 + r7
            float r5 = (float) r2
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L_0x0038
        L_0x0036:
            float r7 = (float) r2
            float r7 = r7 - r1
        L_0x0038:
            float r1 = r0.height()
            int r6 = r6.h
            float r2 = (float) r6
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 <= 0) goto L_0x0056
            float r1 = r0.top
            float r2 = r1 + r8
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 <= 0) goto L_0x004c
            goto L_0x005e
        L_0x004c:
            float r0 = r0.bottom
            float r1 = r0 + r8
            float r2 = (float) r6
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 >= 0) goto L_0x006c
            goto L_0x0069
        L_0x0056:
            float r1 = r0.top
            float r2 = r1 + r8
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 >= 0) goto L_0x0060
        L_0x005e:
            float r8 = -r1
            goto L_0x006c
        L_0x0060:
            float r0 = r0.bottom
            float r1 = r0 + r8
            float r2 = (float) r6
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 <= 0) goto L_0x006c
        L_0x0069:
            float r6 = (float) r6
            float r8 = r6 - r0
        L_0x006c:
            android.graphics.PointF r6 = new android.graphics.PointF
            r6.<init>(r7, r8)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.widget.ScalableView.a(float, float):android.graphics.PointF");
    }

    public final Matrix getWallpaperMatrix() {
        return this.b;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        float f;
        float f2;
        Drawable drawable = getDrawable();
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (this.k != intrinsicWidth || this.l != intrinsicHeight) {
                this.k = intrinsicWidth;
                this.l = intrinsicHeight;
                this.g = getWidth();
                int height = getHeight();
                this.h = height;
                float f3 = ((float) this.i) / ((float) this.j);
                int i = this.k;
                int i2 = this.l;
                if (((float) i) / ((float) i2) > f3) {
                    f2 = ((float) height) * 1.0f;
                    f = (float) i2;
                } else {
                    f2 = ((float) this.g) * 1.0f;
                    f = (float) i;
                }
                this.f = f2 / f;
                float wallpaperScale = getWallpaperScale();
                float[] fArr = new float[9];
                Matrix matrix = this.b;
                matrix.getValues(fArr);
                matrix.reset();
                matrix.postTranslate(((float) (this.g - this.k)) / 2.0f, ((float) (this.h - this.l)) / 2.0f);
                float f4 = this.f;
                float f5 = this.n;
                matrix.postScale((wallpaperScale / f5) * f4, (wallpaperScale / f5) * f4, ((float) this.g) / 2.0f, ((float) this.h) / 2.0f);
                if (!this.m) {
                    float[] fArr2 = new float[9];
                    matrix.getValues(fArr2);
                    fArr2[2] = fArr[2];
                    fArr2[5] = fArr[5];
                    matrix.setValues(fArr2);
                }
                this.n = this.f;
                this.m = false;
                setImageMatrix(matrix);
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        getViewTreeObserver().addOnGlobalLayoutListener(this);
        super.onMeasure(i, i2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0038, code lost:
        if (r3 < r2) goto L_0x0031;
     */
    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onScale(android.view.ScaleGestureDetector r8) {
        /*
            r7 = this;
            java.lang.String r0 = "scaleGestureDetector"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            float r0 = r7.getWallpaperScale()
            float r1 = r8.getScaleFactor()
            boolean r2 = r7.u
            r3 = 1065353216(0x3f800000, float:1.0)
            if (r2 == 0) goto L_0x0017
            r1 = 0
            r7.u = r1
            r1 = r3
        L_0x0017:
            r2 = 1077936128(0x40400000, float:3.0)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 >= 0) goto L_0x0021
            int r4 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r4 >= 0) goto L_0x002b
        L_0x0021:
            float r4 = r7.f
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 <= 0) goto L_0x00b6
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 > 0) goto L_0x00b6
        L_0x002b:
            float r3 = r0 * r1
            int r4 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r4 <= 0) goto L_0x0034
        L_0x0031:
            float r1 = r2 / r0
            goto L_0x003b
        L_0x0034:
            float r2 = r7.f
            int r3 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r3 >= 0) goto L_0x003b
            goto L_0x0031
        L_0x003b:
            android.graphics.Matrix r0 = r7.b
            float r2 = r8.getFocusX()
            float r8 = r8.getFocusY()
            r0.postScale(r1, r1, r2, r8)
            android.graphics.RectF r8 = r7.getMatrixRectF()
            int r1 = r7.getWidth()
            int r2 = r7.getHeight()
            float r3 = r8.width()
            float r1 = (float) r1
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            r4 = 0
            if (r3 < 0) goto L_0x0070
            float r3 = r8.left
            int r5 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r5 <= 0) goto L_0x0066
            float r3 = -r3
            goto L_0x0067
        L_0x0066:
            r3 = r4
        L_0x0067:
            float r5 = r8.right
            int r6 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r6 >= 0) goto L_0x0071
            float r3 = r1 - r5
            goto L_0x0071
        L_0x0070:
            r3 = r4
        L_0x0071:
            float r5 = r8.height()
            float r2 = (float) r2
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 < 0) goto L_0x0089
            float r5 = r8.top
            int r6 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r6 <= 0) goto L_0x0081
            float r4 = -r5
        L_0x0081:
            float r5 = r8.bottom
            int r6 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r6 >= 0) goto L_0x0089
            float r4 = r2 - r5
        L_0x0089:
            float r5 = r8.width()
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            float r6 = r7.f15161a
            if (r5 >= 0) goto L_0x009d
            float r1 = r1 * r6
            float r3 = r8.right
            float r1 = r1 - r3
            float r3 = r8.width()
            float r3 = r3 * r6
            float r3 = r3 + r1
        L_0x009d:
            float r1 = r8.height()
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 >= 0) goto L_0x00b0
            float r2 = r2 * r6
            float r1 = r8.bottom
            float r2 = r2 - r1
            float r8 = r8.height()
            float r8 = r8 * r6
            float r4 = r8 + r2
        L_0x00b0:
            r0.postTranslate(r3, r4)
            r7.setImageMatrix(r0)
        L_0x00b6:
            r7 = 1
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.widget.ScalableView.onScale(android.view.ScaleGestureDetector):boolean");
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        Intrinsics.checkNotNullParameter(scaleGestureDetector, "scaleGestureDetector");
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        Intrinsics.checkNotNullParameter(scaleGestureDetector, "scaleGestureDetector");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            Matrix matrix = this.b;
            if (actionMasked == 1) {
                if (this.q < 20.0f && this.r < 20.0f) {
                    this.w.invoke();
                }
                PointF a2 = a(0.0f, 0.0f);
                matrix.postTranslate(a2.x, a2.y);
                setImageMatrix(matrix);
            } else if (actionMasked == 2) {
                this.q = Math.abs(motionEvent.getX() - this.o) + this.q;
                this.r = Math.abs(motionEvent.getY() - this.p) + this.r;
                int i = this.e;
                if (i != 1) {
                    if (i == 2) {
                        this.c.onTouchEvent(motionEvent);
                    }
                } else if (this.v) {
                    this.v = false;
                } else {
                    int i2 = (int) (x - this.s);
                    PointF a3 = a((float) i2, (float) ((int) (y - this.t)));
                    matrix.postTranslate(a3.x, a3.y);
                    setImageMatrix(matrix);
                    if (getWallpaperRectF().width() > ((float) getWidth()) || getWallpaperRectF().height() > ((float) getHeight())) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    if (getMatrixRectF().left == 0.0f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z && i2 > 0) {
                        getParent().requestDisallowInterceptTouchEvent(false);
                    }
                    if (getMatrixRectF().right == ((float) getWidth())) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2 && i2 < 0) {
                        getParent().requestDisallowInterceptTouchEvent(false);
                    }
                }
            } else if (actionMasked == 5) {
                this.e = 2;
                this.u = true;
            } else if (actionMasked == 6) {
                this.e = 1;
                this.v = true;
            }
        } else {
            this.e = 1;
            this.o = motionEvent.getX();
            this.p = motionEvent.getY();
            this.q = 0.0f;
            this.r = 0.0f;
            if (getWallpaperRectF().width() > ((float) getWidth()) || getWallpaperRectF().height() > ((float) getHeight())) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
        }
        this.s = x;
        this.t = y;
        return true;
    }

    public final void setClickCallback(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "clickCallback");
        this.w = function0;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ScalableView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f15161a = 0.5f;
        this.b = new Matrix();
        this.d = new float[9];
        this.f = 1.0f;
        this.m = true;
        this.n = 1.0f;
        this.w = a.INSTANCE;
        setScaleType(ImageView.ScaleType.MATRIX);
        this.c = new ScaleGestureDetector(context, this);
        int[] b = md5.b();
        if (b != null) {
            this.j = Math.max(b[0], b[1]);
            this.i = Math.min(b[0], b[1]);
        }
    }
}
