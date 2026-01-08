package com.oplus.gallery.photoeditor.editingvvm.blur;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.kdj;
import com.oplus.aiunit.vision.mth;
import com.oplus.aiunit.vision.n4b;
import com.oplus.aiunit.vision.t72;
import com.oplus.aiunit.vision.w90;
import com.oplus.gallery.foundation.database.provider.GalleryProvider;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.photoeditor.R$array;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.editingvvm.blur.BlurEntry;
import com.oplus.gallery.photoeditor.widget.BaseShapeView;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BlurView.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R$\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068\u0006@BX\u000e¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/blur/BlurView;", "Lcom/oplus/gallery/photoeditor/widget/BaseShapeView;", "Lcom/oplus/gallery/photoeditor/editingvvm/blur/BlurView$a;", "listener", "", "setBlurChangedListener", "", "<set-?>", "w", Const.IPU_FILTER_RANG_TYPE_DEFAULT, "getBlurRadius", "()F", "blurRadius", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", com.baidu.mapauto.auth.net.a.b, "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBlurView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlurView.kt\ncom/oplus/gallery/photoeditor/editingvvm/blur/BlurView\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,277:1\n11065#2:278\n11400#2,3:279\n*S KotlinDebug\n*F\n+ 1 BlurView.kt\ncom/oplus/gallery/photoeditor/editingvvm/blur/BlurView\n*L\n71#1:278\n71#1:279,3\n*E\n"})
/* loaded from: classes10.dex */
public final class BlurView extends BaseShapeView {
    public final DashPathEffect r;
    public final AtomicInteger s = new AtomicInteger(0);
    public BlurEntry.BlurAttr t = BlurEntry.BlurAttr.RADIAL;
    public final Paint u;
    public final Paint v;
    public float w;
    public float x;
    public float y;
    public a z;

    /* compiled from: BlurView.kt */
    /* loaded from: classes10.dex */
    public interface a {
    }

    /* compiled from: BlurView.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14777a;

        static {
            int[] iArr = new int[BlurEntry.BlurAttr.values().length];
            try {
                iArr[BlurEntry.BlurAttr.GRADIENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BlurEntry.BlurAttr.RADIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f14777a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public BlurView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.u = paint;
        Paint paint2 = new Paint();
        this.v = paint2;
        paint.setAntiAlias(true);
        paint.setColor(-1);
        float dimensionPixelSize = (float) getResources().getDimensionPixelSize(R$dimen.picture3d_blur_stroke_width);
        paint.setStrokeWidth(dimensionPixelSize);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint2.setAntiAlias(true);
        paint2.setColor(-1);
        paint2.setStrokeWidth(dimensionPixelSize);
        paint2.setStyle(Paint.Style.STROKE);
        String[] stringArray = getResources().getStringArray(R$array.picture_blur_dash_style);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        ArrayList arrayList = new ArrayList(stringArray.length);
        for (String str : stringArray) {
            Intrinsics.checkNotNull(str);
            arrayList.add(Float.valueOf((float) ResourceUtils.a(context, Float.parseFloat(str))));
        }
        this.r = new DashPathEffect(CollectionsKt.toFloatArray(arrayList), 2.0f);
        setShowDuration(300);
        setHideDuration(GalleryProvider.VERSION_1500);
        setGestureEnable(true);
    }

    @Override // com.oplus.gallery.photoeditor.widget.BaseShapeView, com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2, com.oplus.aiunit.vision.kdj.b
    public final boolean d(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
        Intrinsics.checkNotNullParameter(kdj, "detector");
        if (this.t == BlurEntry.BlurAttr.GRADIENT) {
            setRotatingAngle(f3);
        }
        float f7 = this.w;
        float f8 = kdj.f / kdj.e;
        if (f8 < 0.01f) {
            f8 = 0.01f;
        }
        float f9 = f7 * f8;
        this.w = f9;
        this.w = w90.b(f9, this.x, this.y);
        invalidate();
        return true;
    }

    public final float getBlurRadius() {
        return this.w;
    }

    @Override // com.oplus.gallery.photoeditor.widget.BaseShapeView, com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2, com.oplus.aiunit.vision.kdj.b
    public final boolean i(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
        Intrinsics.checkNotNullParameter(kdj, "detector");
        setRotatingAngle(0.0f);
        return true;
    }

    @Override // com.oplus.gallery.photoeditor.widget.BaseShapeView, com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2, com.oplus.aiunit.vision.kdj.b
    public final boolean j(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
        Intrinsics.checkNotNullParameter(kdj, "detector");
        if (this.t == BlurEntry.BlurAttr.GRADIENT) {
            setRotatedAngle(getRotatingAngle() + getRotatedAngle());
        }
        setRotatingAngle(0.0f);
        return true;
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2, com.oplus.aiunit.vision.t5n.a
    public final boolean n(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        a aVar = this.z;
        if (aVar != null) {
            float f = this.w;
            float centerX = getCenterX();
            float centerY = getCenterY();
            float rotatedAngle = getRotatedAngle();
            RectF imageDrawingBound = getImageDrawingBound();
            BlurSection blurSection = (BlurSection) ((n4b) aVar).f7431a;
            doj doj = BlurSection.B;
            Intrinsics.checkNotNullParameter(blurSection, "this$0");
            Intrinsics.checkNotNullParameter(imageDrawingBound, "imageRect");
            han.e(blurSection.j, "BlurVM/UpdateBlur", new t72(f, centerX, centerY, rotatedAngle, imageDrawingBound));
        }
        super.n(motionEvent);
        invalidate();
        return true;
    }

    @Override // com.oplus.gallery.photoeditor.widget.BaseShapeView, com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        y(true);
        super.onDown(motionEvent);
        return true;
    }

    @Override // com.oplus.gallery.photoeditor.widget.BaseShapeView
    public final void s() {
        super.s();
        this.w = w90.b(this.w, this.x, this.y);
    }

    public final void setBlurChangedListener(a aVar) {
        this.z = aVar;
    }

    @Override // com.oplus.gallery.photoeditor.widget.BaseShapeView
    public final void u(Canvas canvas) {
        int i;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int i2 = b.f14777a[this.t.ordinal()];
        DashPathEffect dashPathEffect = this.r;
        Paint paint = this.u;
        Paint paint2 = this.v;
        if (i2 == 1) {
            int i3 = (int) (this.h * ((float) 255));
            if (i3 != 0) {
                double d = (double) 2.0f;
                float sqrt = (float) Math.sqrt((double) (((float) Math.pow((double) getImageDrawingBound().width(), d)) + ((float) Math.pow((double) getImageDrawingBound().height(), d))));
                float centerX = getCenterX();
                RectF imageDrawingBound = getImageDrawingBound();
                Intrinsics.checkNotNullParameter(imageDrawingBound, "outBound");
                float width = (imageDrawingBound.width() * centerX) + imageDrawingBound.left;
                float centerY = getCenterY();
                RectF imageDrawingBound2 = getImageDrawingBound();
                Intrinsics.checkNotNullParameter(imageDrawingBound2, "outBound");
                float height = (imageDrawingBound2.height() * centerY) + imageDrawingBound2.top;
                float width2 = getImageDrawingBound().width() * this.w;
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.drawARGB((int) Math.min((double) Color.alpha(1526726655), (double) i3), Color.red(1526726655), Color.green(1526726655), Color.blue(1526726655));
                canvas.save();
                canvas.rotate(getRotatingAngle() + getRotatedAngle(), width, height);
                paint2.setAlpha(i3);
                float f = width - sqrt;
                float f2 = width2 / 2.0f;
                float f3 = height - f2;
                float f4 = width + sqrt;
                float f5 = f2 + height;
                canvas.drawRect(f, f3, f4, f5, paint);
                paint2.setPathEffect(dashPathEffect);
                canvas.drawRect(f, f3, f4, f5, paint2);
                canvas.restore();
            }
        } else if (i2 == 2 && (i = (int) (this.h * ((float) 255))) != 0) {
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            canvas.drawARGB((int) Math.min((double) Color.alpha(1526726655), (double) i), Color.red(1526726655), Color.green(1526726655), Color.blue(1526726655));
            paint2.setAlpha(i);
            float centerX2 = getCenterX();
            RectF imageDrawingBound3 = getImageDrawingBound();
            Intrinsics.checkNotNullParameter(imageDrawingBound3, "outBound");
            float width3 = (imageDrawingBound3.width() * centerX2) + imageDrawingBound3.left;
            float centerY2 = getCenterY();
            RectF imageDrawingBound4 = getImageDrawingBound();
            Intrinsics.checkNotNullParameter(imageDrawingBound4, "outBound");
            float height2 = (imageDrawingBound4.height() * centerY2) + imageDrawingBound4.top;
            float width4 = (getImageDrawingBound().width() * this.w) / 2.0f;
            canvas.drawCircle(width3, height2, width4, paint);
            paint2.setPathEffect(dashPathEffect);
            canvas.drawCircle(width3, height2, width4, paint2);
        }
    }

    @Override // com.oplus.gallery.photoeditor.widget.BaseShapeView
    public final void v() {
        AtomicInteger atomicInteger = this.s;
        if (atomicInteger.get() <= 0 || atomicInteger.decrementAndGet() <= 0) {
            super.v();
        }
    }

    @Override // com.oplus.gallery.photoeditor.widget.BaseShapeView
    public final void x(mth mth) {
        Intrinsics.checkNotNullParameter(mth, "properties");
        super.x(mth);
        this.w = 0.6f;
        this.x = 0.1f;
        this.y = 1.0f;
    }

    @Override // com.oplus.gallery.photoeditor.widget.BaseShapeView
    public final void y(boolean z) {
        AtomicInteger atomicInteger = this.s;
        if (atomicInteger.get() < 0) {
            atomicInteger.set(0);
        }
        atomicInteger.getAndIncrement();
        super.y(z);
    }
}
