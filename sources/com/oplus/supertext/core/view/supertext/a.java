package com.oplus.supertext.core.view.supertext;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.animation.PathInterpolator;
import androidx.core.view.ViewCompat;
import com.coui.appcompat.theme.COUIThemeUtils;
import com.oplus.aiunit.vision.ejl;
import com.oplus.aiunit.vision.fjl;
import com.oplus.aiunit.vision.jpl;
import com.oplus.aiunit.vision.thl;
import com.oplus.aiunit.vision.xil;
import com.oplus.supertext.core.view.supertext.SuperTextView;
import com.oplus.supertext.core.view.supertext.a;
import com.oplus.supertext.ostatic.R$color;
import com.oplus.supertext.ostatic.R$dimen;
import com.support.appcompat.R$attr;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SuperTextRender.kt */
@SourceDebugExtension({"SMAP\nSuperTextRender.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuperTextRender.kt\ncom/oplus/supertext/core/view/supertext/SuperTextRender\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,163:1\n1855#2:164\n1855#2,2:165\n1856#2:167\n1#3:168\n*S KotlinDebug\n*F\n+ 1 SuperTextRender.kt\ncom/oplus/supertext/core/view/supertext/SuperTextRender\n*L\n74#1:164\n75#1:165,2\n74#1:167\n*E\n"})
/* loaded from: classes5.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final View f16024a;
    public final thl b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public final Lazy g = LazyKt.lazy(ejl.INSTANCE);
    public final Lazy h = LazyKt.lazy(fjl.INSTANCE);
    public boolean i;
    public final int j;
    public final int k;
    public final float l;
    public ValueAnimator m;
    public boolean n;
    public boolean o;
    public long p;

    /* compiled from: SuperTextRender.kt */
    /* renamed from: com.oplus.supertext.core.view.supertext.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public interface AbstractC1058a {
        void a();
    }

    public a(View view, Context context, xil xil) {
        Intrinsics.checkNotNullParameter(view, "mView");
        Intrinsics.checkNotNullParameter(context, "mContext");
        Intrinsics.checkNotNullParameter(xil, "mModel");
        this.f16024a = view;
        this.b = xil;
        Paint paint = new Paint(5);
        this.c = paint;
        Paint paint2 = new Paint(5);
        this.d = paint2;
        Paint paint3 = new Paint(5);
        this.e = paint3;
        Paint paint4 = new Paint(5);
        this.f = paint4;
        int color = context.getColor(R$color.background_color);
        this.j = color;
        Intrinsics.checkNotNullParameter(context, "context");
        int themeAttrColor = COUIThemeUtils.getThemeAttrColor(context, R$attr.couiColorLink) & 16777215;
        int i = (themeAttrColor == 2965737 ? 4680959 : themeAttrColor) | ViewCompat.MEASURED_STATE_MASK;
        this.k = i;
        this.l = context.getResources().getDimension(R$dimen.dp_1_6);
        this.p = 300;
        paint.setColor(i);
        paint.setStyle(Paint.Style.STROKE);
        paint2.setColor(i);
        paint2.setAlpha(0);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(context.getResources().getDimension(R$dimen.stroke_width));
        paint3.setColor(jpl.c(77, context));
        paint4.setStyle(Paint.Style.FILL);
        paint4.setColor(color);
        paint4.setAlpha(0);
    }

    public final void a(boolean z, SuperTextView.e eVar, boolean z2) {
        float f;
        float f2;
        int i = this.k >>> 24;
        int i2 = this.j >>> 24;
        float f3 = 1.0f;
        if (!z2) {
            if (!z) {
                f3 = 0.0f;
            }
            if (this.n) {
                this.f.setAlpha((int) (((float) i2) * f3));
            }
            this.d.setAlpha((int) (((float) i) * f3));
            this.f16024a.invalidate();
            this.m = null;
            if (eVar != null) {
                eVar.a();
                return;
            }
            return;
        }
        ValueAnimator valueAnimator = this.m;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        float[] fArr = new float[2];
        if (z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        fArr[0] = f;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        fArr[1] = f2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.setDuration(this.p);
        ofFloat.setInterpolator(new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f));
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(i2, i) { // from class: com.oplus.aiunit.vision.djl
            public final /* synthetic */ int b;
            public final /* synthetic */ int c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                a aVar = a.this;
                Intrinsics.checkNotNullParameter(aVar, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator2, "it");
                Object animatedValue = valueAnimator2.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float floatValue = ((Float) animatedValue).floatValue();
                if (aVar.n) {
                    aVar.f.setAlpha((int) (((float) this.b) * floatValue));
                }
                aVar.d.setAlpha((int) (((float) this.c) * floatValue));
                aVar.f16024a.invalidate();
            }
        });
        ofFloat.addListener(new b(this, eVar, z));
        ofFloat.start();
        this.m = ofFloat;
    }
}
