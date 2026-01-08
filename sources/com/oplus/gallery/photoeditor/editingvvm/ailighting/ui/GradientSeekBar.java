package com.oplus.gallery.photoeditor.editingvvm.ailighting.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import androidx.core.content.ContextCompat;
import com.coui.appcompat.seekbar.COUISeekBar;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GradientSeekBar.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/ailighting/ui/GradientSeekBar;", "Lcom/coui/appcompat/seekbar/COUISeekBar;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class GradientSeekBar extends COUISeekBar {

    /* renamed from: a  reason: collision with root package name */
    public int f14751a;
    public int b;
    public LinearGradient c;
    public LinearGradient d;
    public final Paint e;
    public Paint f;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GradientSeekBar(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void c(int i, int i2) {
        this.f14751a = ContextCompat.getColor(getContext(), i);
        this.b = ContextCompat.getColor(getContext(), i2);
        d();
    }

    public final void d() {
        float seekBarWidth = (float) getSeekBarWidth();
        this.c = new LinearGradient(0.0f, 0.0f, seekBarWidth, 0.0f, this.f14751a, this.b, Shader.TileMode.CLAMP);
        this.d = new LinearGradient(0.0f, 0.0f, seekBarWidth, 0.0f, this.b, this.f14751a, Shader.TileMode.CLAMP);
        if (!Intrinsics.areEqual(this.f, this.mPaint)) {
            this.e.set(this.mPaint);
            this.f = this.mPaint;
        }
        invalidate();
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar
    public final void drawActiveTrack(Canvas canvas, float f) {
        LinearGradient linearGradient;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.c == null || this.d == null) {
            super.drawActiveTrack(canvas, f);
            return;
        }
        Paint paint = this.e;
        if (isLayoutRtl()) {
            linearGradient = this.d;
        } else {
            linearGradient = this.c;
        }
        paint.setShader(linearGradient);
        RectF rectF = this.mProgressRect;
        float f2 = this.mCurProgressRadius;
        canvas.drawRoundRect(rectF, f2, f2, paint);
        super.drawGlitterEffect(canvas);
        drawThumb(canvas);
    }

    public final void drawThumb(Canvas canvas) {
        if (this.mShowThumb) {
            int seekBarCenterY = getSeekBarCenterY();
            float f = this.mThumbPosition;
            float f2 = this.mCurThumbRadius;
            float f3 = f - f2;
            float f4 = f + f2;
            if (this.mThumbShadowRadiusSize > 0 && isEnabled()) {
                this.mPaint.setStyle(Paint.Style.FILL);
                this.mPaint.setShadowLayer((float) this.mThumbShadowRadiusSize, 0.0f, this.mThumbShadowOffsetY, this.mThumbShadowColor);
            }
            this.mPaint.setColor(this.mThumbColor);
            float f5 = (float) seekBarCenterY;
            float f6 = this.mCurThumbRadius;
            canvas.drawRoundRect(f3, f5 - f6, f4, f5 + f6, f6, f6, this.mPaint);
            if (this.mThumbShadowRadiusSize > 0 && isEnabled()) {
                this.mPaint.clearShadowLayer();
            }
        }
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.f14751a != 0 && this.b != 0) {
            d();
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GradientSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ GradientSeekBar(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GradientSeekBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = new Paint();
    }
}
