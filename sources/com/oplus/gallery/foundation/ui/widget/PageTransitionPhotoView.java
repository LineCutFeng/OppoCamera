package com.oplus.gallery.foundation.ui.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.annotation.UiThread;
import androidx.appcompat.widget.AppCompatImageView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PageTransitionPhotoView.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004J\b\u0010\t\u001a\u0004\u0018\u00010\bJ\u000e\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nJ\u0010\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0007J\u0010\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u000eH\u0007J\u0010\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u000eH\u0007¨\u0006\u001c"}, d2 = {"Lcom/oplus/gallery/foundation/ui/widget/PageTransitionPhotoView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/view/ViewGroup$LayoutParams;", "getLayoutParams", "Landroid/graphics/Bitmap;", "bm", "", "setSourceImageBitmap", "Landroid/graphics/drawable/BitmapDrawable;", "getSourceDrawable", "", "alpha", "setSourceDrawableAlpha", "setDestinationDrawableAlpha", "Landroid/graphics/Rect;", "dest", "setDestinationDisplayBound", "destCropRect", "setDestinationCropBound", "sourceCropRect", "setSourceCropBound", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPageTransitionPhotoView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageTransitionPhotoView.kt\ncom/oplus/gallery/foundation/ui/widget/PageTransitionPhotoView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,220:1\n1#2:221\n*E\n"})
/* loaded from: classes9.dex */
public final class PageTransitionPhotoView extends AppCompatImageView {

    /* renamed from: a  reason: collision with root package name */
    public final Rect f14043a;
    public final Rect b;
    public final Rect c;
    public BitmapDrawable d;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PageTransitionPhotoView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void c(Canvas canvas, Rect rect, Rect rect2, Drawable drawable) {
        boolean z;
        Drawable drawable2;
        if (drawable != null) {
            int width = rect.width();
            int height = rect.height();
            int width2 = rect2.width();
            int height2 = rect2.height();
            if (width > 0 && height > 0 && width2 > 0 && height2 > 0) {
                if (drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    drawable2 = drawable;
                } else {
                    drawable2 = null;
                }
                if (drawable2 != null) {
                    drawable2.setBounds(rect2);
                }
                canvas.clipRect(rect2);
                canvas.save();
                float f = ((float) width2) / ((float) width);
                float f2 = ((float) height2) / ((float) height);
                canvas.translate(((float) rect2.left) - (((float) rect.left) * f), ((float) rect2.top) - (((float) rect.top) * f2));
                canvas.scale(f, f2);
                drawable.draw(canvas);
                canvas.restore();
            }
        }
    }

    @Override // android.view.View
    public ViewGroup.LayoutParams getLayoutParams() {
        ViewGroup.LayoutParams layoutParams = super.getLayoutParams();
        layoutParams.height = -1;
        layoutParams.width = -1;
        Intrinsics.checkNotNullExpressionValue(layoutParams, "apply(...)");
        return layoutParams;
    }

    public final BitmapDrawable getSourceDrawable() {
        return this.d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        BitmapDrawable bitmapDrawable = this.d;
        Rect rect = this.c;
        Rect rect2 = this.f14043a;
        c(canvas, rect, rect2, bitmapDrawable);
        c(canvas, this.b, rect2, getDrawable());
    }

    @UiThread
    public final void setDestinationCropBound(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "destCropRect");
        Rect rect2 = this.b;
        if (!Intrinsics.areEqual(rect2, rect)) {
            rect2.set(rect);
            invalidate();
        }
    }

    @UiThread
    public final void setDestinationDisplayBound(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "dest");
        Rect rect2 = this.f14043a;
        if (!Intrinsics.areEqual(rect2, rect)) {
            rect2.set(rect);
            invalidate();
        }
    }

    public final void setDestinationDrawableAlpha(int i) {
        setImageAlpha(i);
    }

    @UiThread
    public final void setSourceCropBound(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "sourceCropRect");
        Rect rect2 = this.c;
        if (!Intrinsics.areEqual(rect2, rect)) {
            rect2.set(rect);
            invalidate();
        }
    }

    public final void setSourceDrawableAlpha(int i) {
        BitmapDrawable bitmapDrawable = this.d;
        if (bitmapDrawable != null) {
            bitmapDrawable.setAlpha(i);
        }
        invalidate();
    }

    public final void setSourceImageBitmap(Bitmap bitmap) {
        if (bitmap == null) {
            this.d = null;
            return;
        }
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getResources(), bitmap);
        bitmapDrawable.setBounds(new Rect(0, 0, bitmapDrawable.getIntrinsicWidth(), bitmapDrawable.getIntrinsicHeight()));
        this.d = bitmapDrawable;
        invalidate();
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PageTransitionPhotoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PageTransitionPhotoView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PageTransitionPhotoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f14043a = new Rect();
        this.b = new Rect();
        this.c = new Rect();
    }
}
