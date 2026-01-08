package com.oplus.gallery.foundation.ui.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.annotation.UiThread;
import androidx.appcompat.widget.AppCompatImageView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseClipBoundTransitionView.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010\u0014\u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0013J\b\u0010#\u001a\u00020$H\u0016J\u000e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0013J\b\u0010%\u001a\u00020!H\u0014J\b\u0010&\u001a\u00020!H\u0014J\b\u0010'\u001a\u00020!H\u0014J\b\u0010(\u001a\u00020!H\u0014J\u0010\u0010)\u001a\u00020!2\u0006\u0010*\u001a\u00020\u0007H\u0014J\b\u0010+\u001a\u00020!H\u0014J\u0010\u0010,\u001a\u00020!2\u0006\u0010-\u001a\u00020.H\u0005J\u0010\u0010/\u001a\u00020!2\u0006\u0010-\u001a\u00020.H\u0015J\u000e\u00100\u001a\u00020!2\u0006\u00101\u001a\u00020\u0013J\u0010\u00102\u001a\u00020!2\u0006\u0010*\u001a\u00020\u0007H\u0016J\u000e\u00103\u001a\u00020!2\u0006\u00104\u001a\u00020\u0013R$\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\u00020\u0013X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R$\u0010\u0017\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\u0016@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u001c\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\u0016@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u0013X\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015¨\u00065"}, d2 = {"Lcom/oplus/gallery/foundation/ui/widget/BaseClipBoundTransitionView;", "Landroidx/appcompat/widget/AppCompatImageView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "value", "Lcom/oplus/gallery/foundation/ui/widget/BoundsType;", "boundsType", "getBoundsType", "()Lcom/oplus/gallery/foundation/ui/widget/BoundsType;", "setBoundsType", "(Lcom/oplus/gallery/foundation/ui/widget/BoundsType;)V", "clipPath", "Landroid/graphics/Path;", "destinationBound", "Landroid/graphics/Rect;", "getDestinationBound", "()Landroid/graphics/Rect;", "", "destinationCornerRadiusX", "getDestinationCornerRadiusX", "()F", "setDestinationCornerRadiusX", "(F)V", "destinationCornerRadiusY", "getDestinationCornerRadiusY", "setDestinationCornerRadiusY", "sourceBound", "getSourceBound", "", "rect", "getLayoutParams", "Landroid/view/ViewGroup$LayoutParams;", "onBoundsTypeSet", "onDestCornerRadiusXSet", "onDestCornerRadiusYSet", "onDestinationBoundSet", "onImageAlphaSet", "alpha", "onSourceBoundSet", "redrawByClip", "canvas", "Landroid/graphics/Canvas;", "redrawNotClip", "setDestinationBound", "dest", "setImageAlpha", "setSourceBound", "source", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public class BaseClipBoundTransitionView extends AppCompatImageView {
    private BoundsType boundsType;
    private final Path clipPath;
    private final Rect destinationBound;
    private float destinationCornerRadiusX;
    private float destinationCornerRadiusY;
    private final Rect sourceBound;

    /* compiled from: BaseClipBoundTransitionView.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14025a;

        static {
            int[] iArr = new int[BoundsType.values().length];
            try {
                iArr[BoundsType.SPECIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BoundsType.DEFAULT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f14025a = iArr;
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BaseClipBoundTransitionView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final BoundsType getBoundsType() {
        return this.boundsType;
    }

    public final Rect getDestinationBound() {
        return this.destinationBound;
    }

    public final float getDestinationCornerRadiusX() {
        return this.destinationCornerRadiusX;
    }

    public final float getDestinationCornerRadiusY() {
        return this.destinationCornerRadiusY;
    }

    @Override // android.view.View
    public ViewGroup.LayoutParams getLayoutParams() {
        ViewGroup.LayoutParams layoutParams = super.getLayoutParams();
        layoutParams.height = -1;
        layoutParams.width = -1;
        Intrinsics.checkNotNullExpressionValue(layoutParams, "apply(...)");
        return layoutParams;
    }

    public final Rect getSourceBound() {
        return this.sourceBound;
    }

    public void onBoundsTypeSet() {
        invalidate();
    }

    public void onDestCornerRadiusXSet() {
        invalidate();
    }

    public void onDestCornerRadiusYSet() {
        invalidate();
    }

    public void onDestinationBoundSet() {
        invalidate();
    }

    public void onImageAlphaSet(int i) {
        super.setImageAlpha(i);
    }

    public void onSourceBoundSet() {
        invalidate();
    }

    @UiThread
    public final void redrawByClip(Canvas canvas) {
        Rect rect;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (getDrawable() != null) {
            int width = this.sourceBound.width();
            int height = this.sourceBound.height();
            int width2 = this.destinationBound.width();
            int height2 = this.destinationBound.height();
            if (width <= 0 || height <= 0 || width2 <= 0 || height2 <= 0) {
                int i = a.f14025a[this.boundsType.ordinal()];
                if (i == 1) {
                    Drawable drawable = getDrawable();
                    if (width2 > 0) {
                        rect = this.destinationBound;
                    } else if (width > 0) {
                        rect = this.sourceBound;
                    } else {
                        return;
                    }
                    drawable.setBounds(rect);
                    getDrawable().draw(canvas);
                } else if (!(i != 2 || getWidth() == 0 || getHeight() == 0)) {
                    canvas.save();
                    int intrinsicWidth = getDrawable().getIntrinsicWidth() / getWidth();
                    int intrinsicHeight = getDrawable().getIntrinsicHeight() / getHeight();
                    canvas.translate((float) (getWidth() - (getDrawable().getIntrinsicWidth() * intrinsicWidth)), (float) (getHeight() - (getDrawable().getIntrinsicHeight() * intrinsicHeight)));
                    canvas.scale((float) intrinsicWidth, (float) intrinsicHeight);
                    getDrawable().draw(canvas);
                    canvas.restore();
                    return;
                }
            }
            if (getDrawable().getIntrinsicHeight() * getDrawable().getIntrinsicWidth() <= 0) {
                getDrawable().setBounds(this.destinationBound);
            }
            this.clipPath.rewind();
            Path path = this.clipPath;
            Rect rect2 = this.destinationBound;
            path.addRoundRect((float) rect2.left, (float) rect2.top, (float) rect2.right, (float) rect2.bottom, this.destinationCornerRadiusX, this.destinationCornerRadiusY, Path.Direction.CCW);
            canvas.clipPath(this.clipPath);
            canvas.save();
            float f = ((float) width2) / ((float) width);
            float f2 = ((float) height2) / ((float) height);
            Rect rect3 = this.destinationBound;
            Rect rect4 = this.sourceBound;
            canvas.translate(((float) rect3.left) - (((float) rect4.left) * f), ((float) rect3.top) - (((float) rect4.top) * f2));
            canvas.scale(f, f2);
            getDrawable().draw(canvas);
            canvas.restore();
        }
    }

    @SuppressLint({"WrongCall"})
    @UiThread
    public void redrawNotClip(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
    }

    public final void setBoundsType(BoundsType boundsType) {
        Intrinsics.checkNotNullParameter(boundsType, "value");
        this.boundsType = boundsType;
        onBoundsTypeSet();
    }

    public final void setDestinationBound(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "dest");
        if (!Intrinsics.areEqual(this.destinationBound, rect)) {
            this.destinationBound.set(rect);
            onDestinationBoundSet();
        }
    }

    public final void setDestinationCornerRadiusX(float f) {
        if (!Float.isInfinite(f) && !Float.isNaN(f)) {
            this.destinationCornerRadiusX = f;
            onDestCornerRadiusXSet();
        }
    }

    public final void setDestinationCornerRadiusY(float f) {
        if (!Float.isInfinite(f) && !Float.isNaN(f)) {
            this.destinationCornerRadiusY = f;
            onDestCornerRadiusYSet();
        }
    }

    @Override // android.widget.ImageView
    public void setImageAlpha(int i) {
        onImageAlphaSet(i);
    }

    public final void setSourceBound(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "source");
        if (!Intrinsics.areEqual(this.sourceBound, rect)) {
            this.sourceBound.set(rect);
            onSourceBoundSet();
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BaseClipBoundTransitionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void getDestinationBound(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        rect.set(this.destinationBound);
    }

    public final void getSourceBound(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        rect.set(this.sourceBound);
    }

    public /* synthetic */ BaseClipBoundTransitionView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BaseClipBoundTransitionView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.destinationBound = new Rect();
        this.sourceBound = new Rect();
        this.boundsType = BoundsType.DEFAULT;
        this.clipPath = new Path();
    }
}
