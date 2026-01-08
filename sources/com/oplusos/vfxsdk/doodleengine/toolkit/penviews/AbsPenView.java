package com.oplusos.vfxsdk.doodleengine.toolkit.penviews;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PaintFlagsDrawFilter;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.ImageView;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.baidu.mapauto.auth.net.a;
import com.oplus.aiunit.vision.ho;
import com.oplus.aiunit.vision.ynb;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import com.oplusos.vfxsdk.doodleengine.Paint;
import com.oplusos.vfxsdk.doodleengine.R$dimen;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbsPenView.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J)\u0010\u000b\u001a\u00020\u00042\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\r\u001a\u00020\fJ\u000e\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0007R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0010@\u0010X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001c"}, d2 = {"Lcom/oplusos/vfxsdk/doodleengine/toolkit/penviews/AbsPenView;", "Landroid/widget/ImageView;", "Lcom/oplusos/vfxsdk/doodleengine/Paint;", MasterWatermarkJsonReader.ElementChild.PAINT, "", "setPaint", "Lkotlin/Function2;", "", "listener", "setOnCheckedChangeListener$paint_release", "(Lkotlin/jvm/functions/Function2;)V", "setOnCheckedChangeListener", "", "getDirection", "checkValue", "setChecked", a.b, "Lcom/oplusos/vfxsdk/doodleengine/Paint;", "getPaint$paint_release", "()Lcom/oplusos/vfxsdk/doodleengine/Paint;", "setPaint$paint_release", "(Lcom/oplusos/vfxsdk/doodleengine/Paint;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "paint_release"}, k = 1, mv = {1, 8, 0})
@SuppressLint({"AppCompatCustomView"})
/* loaded from: classes4.dex */
public abstract class AbsPenView extends ImageView {
    public static final /* synthetic */ int h = 0;

    /* renamed from: a  reason: collision with root package name */
    public Paint f16292a;
    public final float b;
    public boolean c;
    public final float d;
    public Function2<? super AbsPenView, ? super Boolean, Unit> e;
    public int f;
    public SpringAnimation g;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AbsPenView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public boolean a() {
        return this instanceof BallPenView;
    }

    public void b(Paint paint) {
        Intrinsics.checkNotNullParameter(paint, MasterWatermarkJsonReader.ElementChild.PAINT);
        Log.d("PAINT:AbsPenView", "onAttachPaint: " + paint);
    }

    public final void d(boolean z, boolean z2) {
        DynamicAnimation.ViewProperty viewProperty;
        if (this.c != z) {
            this.c = z;
            Function2<? super AbsPenView, ? super Boolean, Unit> function2 = this.e;
            if (function2 != null) {
                function2.invoke(this, Boolean.valueOf(z));
            }
            float f = this.b;
            float f2 = this.d;
            if (z2) {
                if (this.f == 1) {
                    viewProperty = DynamicAnimation.TRANSLATION_Y;
                } else {
                    viewProperty = DynamicAnimation.TRANSLATION_X;
                }
                if (!z) {
                    f = f2;
                }
                SpringAnimation springAnimation = this.g;
                if (springAnimation != null) {
                    springAnimation.cancel();
                }
                SpringAnimation springAnimation2 = new SpringAnimation(this, viewProperty, f);
                SpringForce spring = springAnimation2.getSpring();
                if (spring != null) {
                    Intrinsics.checkNotNullExpressionValue(spring, "spring");
                    spring.setStiffness(380.0f);
                    spring.setDampingRatio(0.64f);
                    springAnimation2.setStartVelocity(0.0f);
                }
                this.g = springAnimation2;
                springAnimation2.addEndListener(new ho());
                SpringAnimation springAnimation3 = this.g;
                if (springAnimation3 != null) {
                    springAnimation3.start();
                    return;
                }
                return;
            }
            if (!z) {
                f = f2;
            }
            if (this.f == 1) {
                setY(f);
            } else {
                setX(f);
            }
            invalidate();
        }
    }

    public final int getDirection() {
        return this.f;
    }

    public Paint getPaint$paint_release() {
        return this.f16292a;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f == -1) {
            ynb.a(new StringBuilder("direction: "), this.f, "PAINT:AbsPenView");
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 0));
        super.onDraw(canvas);
    }

    public final void setChecked(boolean z) {
        this.c = z;
    }

    public final void setOnCheckedChangeListener$paint_release(Function2<? super AbsPenView, ? super Boolean, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "listener");
        this.e = function2;
    }

    public final void setPaint(Paint paint) {
        Intrinsics.checkNotNullParameter(paint, MasterWatermarkJsonReader.ElementChild.PAINT);
        setPaint$paint_release(paint);
        b(paint);
    }

    public void setPaint$paint_release(Paint paint) {
        this.f16292a = paint;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AbsPenView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context.getResources().getDimension(R$dimen.de_toolkit_penview_animation_offset);
        this.d = context.getResources().getDimension(R$dimen.de_toolkit_pen_view_translation_offset);
        context.getResources().getDimension(R$dimen.de_toolkit_pen_view_disappear_offset);
        this.f = -1;
    }

    public void c(boolean z) {
    }
}
