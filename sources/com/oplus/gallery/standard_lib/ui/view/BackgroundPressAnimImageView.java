package com.oplus.gallery.standard_lib.ui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.app.NotificationCompat;
import androidx.core.graphics.ColorUtils;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.oplus.aiunit.vision.bt7;
import com.oplus.aiunit.vision.xs7;
import com.oplus.gallery.foundation.ui.R$dimen;
import com.oplus.gallery.foundation.ui.R$style;
import com.oplus.gallery.foundation.ui.R$styleable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: BackgroundPressAnimImageView.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/standard_lib/ui/view/BackgroundPressAnimImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class BackgroundPressAnimImageView extends AppCompatImageView {

    /* renamed from: a  reason: collision with root package name */
    public final Paint f15573a;
    public final float b;
    public final int c;
    public final RectF d;
    public final RectF e;
    public final float[] f;
    public final boolean g;
    public final boolean h;
    public final int i;
    public final int j;
    public final int k;
    public final xs7 l;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BackgroundPressAnimImageView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        int i;
        float f2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.g) {
            int save = canvas.save();
            canvas.translate((float) getScrollX(), (float) getScrollY());
            Paint paint = this.f15573a;
            paint.setStyle(Paint.Style.FILL);
            int i2 = this.i;
            int i3 = this.k;
            xs7 xs7 = this.l;
            int i4 = this.j;
            if (i2 == 1) {
                if (!isEnabled()) {
                    i = i3;
                } else {
                    float[] fArr = this.f;
                    ColorUtils.colorToHSL(i4, fArr);
                    float f3 = fArr[2];
                    if (xs7 != null) {
                        f2 = xs7.d;
                    } else {
                        f2 = 1.0f;
                    }
                    fArr[2] = f3 * f2;
                    int HSLToColor = ColorUtils.HSLToColor(fArr);
                    i = Color.argb(Color.alpha(i4), RangesKt.coerceAtMost(255, Color.red(HSLToColor)), RangesKt.coerceAtMost(255, Color.green(HSLToColor)), RangesKt.coerceAtMost(255, Color.blue(HSLToColor)));
                }
                paint.setColor(i);
            } else {
                if (isEnabled()) {
                    int coerceAtMost = RangesKt.coerceAtMost(255, Color.red(i4));
                    int coerceAtMost2 = RangesKt.coerceAtMost(255, Color.green(i4));
                    int coerceAtMost3 = RangesKt.coerceAtMost(255, Color.blue(i4));
                    int alpha = Color.alpha(i4);
                    float f4 = (float) alpha;
                    float f5 = (float) (255 - alpha);
                    if (xs7 != null) {
                        f = xs7.f;
                    } else {
                        f = 0.0f;
                    }
                    i4 = Color.argb(RangesKt.coerceAtMost(255, (int) ((f5 * f) + f4)), coerceAtMost, coerceAtMost2, coerceAtMost3);
                }
                paint.setColor(i4);
            }
            RectF rectF = this.d;
            float f6 = (rectF.bottom - rectF.top) / 2.0f;
            canvas.drawRoundRect(rectF, f6, f6, paint);
            if (this.h) {
                if (isEnabled()) {
                    i3 = this.c;
                }
                paint.setColor(i3);
                paint.setStrokeWidth(this.b);
                paint.setStyle(Paint.Style.STROKE);
                RectF rectF2 = this.e;
                float f7 = (rectF2.bottom - rectF2.top) / 2.0f;
                canvas.drawRoundRect(rectF2, f7, f7, paint);
            }
            canvas.restoreToCount(save);
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        RectF rectF = this.d;
        float f = this.b;
        rectF.top = f;
        rectF.left = f;
        rectF.right = ((float) getWidth()) - f;
        rectF.bottom = ((float) getHeight()) - f;
        float f2 = f / ((float) 2);
        RectF rectF2 = this.e;
        rectF2.top = rectF.top - f2;
        rectF2.left = rectF.left - f2;
        rectF2.right = rectF.right + f2;
        rectF2.bottom = rectF.bottom + f2;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xs7 xs7;
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        if (isEnabled() && this.g && (xs7 = this.l) != null) {
            bt7.c(xs7, motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BackgroundPressAnimImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ BackgroundPressAnimImageView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BackgroundPressAnimImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        xs7 xs7;
        Intrinsics.checkNotNullParameter(context, "context");
        this.f15573a = new Paint(1);
        this.d = new RectF();
        this.e = new RectF();
        this.f = new float[3];
        if (!(attributeSet == null || attributeSet.getStyleAttribute() == 0)) {
            attributeSet.getStyleAttribute();
        }
        COUIDarkModeUtil.setForceDarkAllow(this, false);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.PressAnimImageView, i, R$style.BackgroundPressAnimViewStyle);
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
        boolean z = obtainStyledAttributes.getBoolean(R$styleable.PressAnimImageView_bgAnimEnable, false);
        this.g = z;
        this.h = obtainStyledAttributes.getBoolean(R$styleable.PressAnimImageView_bgStrokeEnable, false);
        int integer = obtainStyledAttributes.getInteger(R$styleable.PressAnimImageView_bgAnimType, 1);
        this.i = integer;
        Math.max(-1.0f, Math.min(1.0f, obtainStyledAttributes.getFloat(R$styleable.PressAnimImageView_bgAnimMaxRatio, 1.0f)));
        if (z) {
            this.k = obtainStyledAttributes.getColor(R$styleable.PressAnimImageView_bgDisabledColor, 0);
            this.j = obtainStyledAttributes.getColor(R$styleable.PressAnimImageView_bgDrawableColor, 0);
            this.c = obtainStyledAttributes.getColor(R$styleable.PressAnimImageView_bgStrokeColor, 0);
            if (integer == 1) {
                setBackgroundDrawable(null);
            }
        }
        obtainStyledAttributes.recycle();
        this.b = context.getResources().getDimension(R$dimen.common_round_drawable_frame_stroke_width);
        getResources().getDimension(com.support.appcompat.R$dimen.coui_button_radius_offset);
        if (integer == 1) {
            xs7 = new xs7(this, 2);
        } else {
            xs7 = new xs7(this, 1);
        }
        this.l = xs7;
    }
}
