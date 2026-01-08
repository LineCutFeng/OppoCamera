package com.oplus.gallery.photo_page.ui.section.details.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.coui.appcompat.roundRect.COUIShapePath;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.oplus.aiunit.vision.d0f;
import com.oplus.aiunit.vision.k3c;
import com.oplus.aiunit.vision.tue;
import com.oplus.gallery.photo_page.R$styleable;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.StoryBoardUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MapContainerLayout.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0016¨\u0006\u0013"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/details/widget/MapContainerLayout;", "Landroid/widget/FrameLayout;", "", StoryBoardUtils.VALUE_RADIUS, "", "setCornerRadius", "", "width", "setBorderWidth", "color", "setBorderColor", "setBackgroundColor", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMapContainerLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapContainerLayout.kt\ncom/oplus/gallery/photo_page/ui/section/details/widget/MapContainerLayout\n+ 2 Rect.kt\nandroidx/core/graphics/RectKt\n*L\n1#1,204:1\n358#2:205\n344#2,3:206\n*S KotlinDebug\n*F\n+ 1 MapContainerLayout.kt\ncom/oplus/gallery/photo_page/ui/section/details/widget/MapContainerLayout\n*L\n149#1:205\n149#1:206,3\n*E\n"})
/* loaded from: classes9.dex */
public final class MapContainerLayout extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public float f14364a;
    public float b;
    public int c;
    public int d;
    public final Paint e;
    public final Paint f;
    public final Path g;
    public final Path h;
    public final RectF i;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MapContainerLayout(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        RectF rectF = this.i;
        rectF.set(0.0f, 0.0f, (float) getWidth(), (float) getHeight());
        Path path = this.g;
        path.reset();
        boolean z2 = false;
        if (RoundCornerUtil.getSmoothStyleType() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            COUIShapePath.getSmoothRoundRectPath(path, rectF, this.f14364a, 0.99f);
        } else {
            COUIShapePath.getRoundRectPath(path, rectF, this.f14364a);
        }
        canvas.clipPath(path);
        canvas.drawPath(path, this.f);
        super.dispatchDraw(canvas);
        float f = this.b / 2.0f;
        rectF.set(f, f, ((float) getWidth()) - f, ((float) getHeight()) - f);
        if (RoundCornerUtil.getSmoothStyleType() == 1) {
            z2 = true;
        }
        Path path2 = this.h;
        if (z2) {
            COUIShapePath.getSmoothRoundRectPath(path2, rectF, this.f14364a, 0.99f);
        } else {
            COUIShapePath.getRoundRectPath(path2, rectF, this.f14364a);
        }
        canvas.drawPath(path2, this.e);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "ev");
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        RectF rectF = new RectF();
        Path path = this.g;
        path.computeBounds(rectF, true);
        Region region = new Region();
        region.setPath(path, new Region(new Region(tue.a(rectF))));
        boolean contains = region.contains((int) x, (int) y);
        k3c.a(d0f.a("isPointInsidePath x ", x, ", y ", y, ", result "), contains, "MapContainerLayout", null);
        if (contains) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Integer num;
        if (motionEvent != null) {
            num = Integer.valueOf(motionEvent.getAction());
        } else {
            num = null;
        }
        if (num != null && num.intValue() == 0) {
            setPressed(true);
            return true;
        } else if (num != null && num.intValue() == 1) {
            setPressed(false);
            performClick();
            return true;
        } else if (num == null || num.intValue() != 3) {
            return super.onTouchEvent(motionEvent);
        } else {
            setPressed(false);
            return true;
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.d = i;
        this.f.setColor(i);
        invalidate();
    }

    public final void setBorderColor(int i) {
        this.c = i;
        this.e.setColor(i);
        invalidate();
    }

    public final void setBorderWidth(int i) {
        float f = (float) i;
        this.b = f;
        this.e.setStrokeWidth(f);
        invalidate();
    }

    public final void setCornerRadius(float f) {
        this.f14364a = f;
        invalidate();
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MapContainerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ MapContainerLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MapContainerLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.e = paint;
        Paint paint2 = new Paint();
        this.f = paint2;
        this.g = new Path();
        this.h = new Path();
        this.i = new RectF();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RoundedCornerLayout);
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
        this.f14364a = obtainStyledAttributes.getDimension(R$styleable.RoundedCornerLayout_cornerRadius, 0.0f);
        this.d = obtainStyledAttributes.getColor(R$styleable.RoundedCornerLayout_backgroundColor, 0);
        this.b = obtainStyledAttributes.getDimension(R$styleable.RoundedCornerLayout_strokeWidth, 0.0f);
        this.c = obtainStyledAttributes.getColor(R$styleable.RoundedCornerLayout_strokeColor, 0);
        obtainStyledAttributes.recycle();
        paint.setFlags(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.b);
        paint.setColor(this.c);
        paint2.setFlags(1);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(this.d);
        setClickable(true);
        setFocusable(true);
    }
}
