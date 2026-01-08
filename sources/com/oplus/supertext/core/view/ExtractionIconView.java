package com.oplus.supertext.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.PathInterpolator;
import com.airbnb.lottie.LottieAnimationView;
import com.oplus.aiunit.vision.c0c;
import com.oplus.aiunit.vision.g1c;
import com.oplus.aiunit.vision.hl2;
import com.oplus.aiunit.vision.jpl;
import com.oplus.aiunit.vision.lm7;
import com.oplus.aiunit.vision.mm7;
import com.oplus.aiunit.vision.t82;
import com.oplus.aiunit.vision.y0c;
import com.oplus.supertext.ostatic.R$color;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ExtractionIconView.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002*+B\u0011\b\u0016\u0012\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&B\u0019\b\u0016\u0012\u0006\u0010$\u001a\u00020#\u0012\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b%\u0010)J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017J\u000e\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002J\u000e\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bJ\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bJ\u000e\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fJ\u000e\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0002J\u0010\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\u0010\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0014H\u0016J\b\u0010\u0019\u001a\u00020\u0014H\u0016J\u000e\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0014R$\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006,"}, d2 = {"Lcom/oplus/supertext/core/view/ExtractionIconView;", "Lcom/airbnb/lottie/LottieAnimationView;", "", "selected", "", "setSelected", "setBackgroundSelected", "isLoading", "setIconLoading", "isDisplay", "setIconDisplay", "", "color", "setSelectedColor", "setUnSelectedColor", "", "filePath", "setLottieFile", "enable", "setBorderEnable", "", "rotation", "setRotation", "alpha", "setAlpha", "getAlpha", "maxAlpha", "setMaxAlpha", "Lcom/oplus/supertext/core/view/ExtractionIconView$a;", "rotationCallback", "Lcom/oplus/supertext/core/view/ExtractionIconView$a;", "getRotationCallback", "()Lcom/oplus/supertext/core/view/ExtractionIconView$a;", "setRotationCallback", "(Lcom/oplus/supertext/core/view/ExtractionIconView$a;)V", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attr", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "AnimType", com.baidu.mapauto.auth.net.a.b, "ostatic_release"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nExtractionIconView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtractionIconView.kt\ncom/oplus/supertext/core/view/ExtractionIconView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,311:1\n1#2:312\n*E\n"})
/* loaded from: classes5.dex */
public final class ExtractionIconView extends LottieAnimationView {
    public static final /* synthetic */ int Q = 0;
    public int A;
    public ValueAnimator E;
    public ValueAnimator F;
    public Boolean G;
    public boolean H;
    public int u;
    public int v;
    public final int w;
    public float x;
    public float y;
    public final Paint z = new Paint(5);
    public final PorterDuffXfermode B = new PorterDuffXfermode(PorterDuff.Mode.SRC);
    public final PathInterpolator C = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
    public final PathInterpolator D = new PathInterpolator(0.17f, 0.0f, 0.67f, 1.0f);
    public float O = 1.0f;
    public float P = 1.0f;

    /* compiled from: ExtractionIconView.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/supertext/core/view/ExtractionIconView$AnimType;", "", "(Ljava/lang/String;I)V", "START_LOADING", "LOADING", "END_LOADING", "ostatic_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class AnimType extends Enum<AnimType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AnimType[] $VALUES;
        public static final AnimType START_LOADING = new AnimType("START_LOADING", 0);
        public static final AnimType LOADING = new AnimType("LOADING", 1);
        public static final AnimType END_LOADING = new AnimType("END_LOADING", 2);

        private static final /* synthetic */ AnimType[] $values() {
            return new AnimType[]{START_LOADING, LOADING, END_LOADING};
        }

        static {
            AnimType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private AnimType(String str, int i) {
        }

        public static EnumEntries<AnimType> getEntries() {
            return $ENTRIES;
        }

        public static AnimType valueOf(String str) {
            return (AnimType) Enum.valueOf(AnimType.class, str);
        }

        public static AnimType[] values() {
            return (AnimType[]) $VALUES.clone();
        }
    }

    /* compiled from: ExtractionIconView.kt */
    /* loaded from: classes5.dex */
    public interface a {
    }

    /* compiled from: ExtractionIconView.kt */
    /* loaded from: classes5.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f16005a;

        static {
            int[] iArr = new int[AnimType.values().length];
            try {
                iArr[AnimType.START_LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AnimType.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AnimType.END_LOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f16005a = iArr;
        }
    }

    /* compiled from: ExtractionIconView.kt */
    /* loaded from: classes5.dex */
    public static final class c extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f16006a;
        public final /* synthetic */ ExtractionIconView b;

        public c(boolean z, ExtractionIconView extractionIconView) {
            this.f16006a = z;
            this.b = extractionIconView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            if (this.f16006a) {
                this.b.setClickable(true);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ExtractionIconView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Context context2 = getContext();
        this.u = context2.getResources().getColor(R$color.icon_disable_color);
        Intrinsics.checkNotNullExpressionValue(context2, "mContext");
        this.v = jpl.c(255, context2);
        this.w = context2.getResources().getColor(R$color.icon_border_color);
        this.A = this.u;
        setAnimation("super_text_icon_lottie.json");
        setRepeatMode(1);
        setForceDarkAllowed(false);
    }

    public final void d(int i, int i2) {
        ValueAnimator valueAnimator = this.E;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        ValueAnimator ofObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(i), Integer.valueOf(i2));
        ofObject.setInterpolator(new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f));
        ofObject.setDuration(250L);
        ofObject.addUpdateListener(new t82(this, 1));
        ofObject.start();
        this.E = ofObject;
    }

    @Override // android.view.View
    public float getAlpha() {
        return this.O;
    }

    public final a getRotationCallback() {
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        boolean z = this.H;
        Paint paint = this.z;
        if (z) {
            paint.setXfermode(null);
            paint.setColor(this.w);
            float f = this.x;
            float f2 = (float) 2;
            float f3 = this.y;
            canvas.drawCircle(f / f2, f3 / f2, Float.min(f, f3) / f2, paint);
            paint.setXfermode(this.B);
        }
        paint.setColor(this.A);
        float f4 = this.x;
        float f5 = (float) 2;
        float f6 = this.y;
        canvas.drawCircle(f4 / f5, f6 / f5, Float.min(f4, f6) / f5, paint);
        canvas.scale(0.66f, 0.66f, this.x / f5, this.y / f5);
        super.onDraw(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.x = (float) getMeasuredWidth();
        this.y = (float) getMeasuredHeight();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        boolean z2 = false;
        if (getAlpha() == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z && getVisibility() == 0 && !isAnimating() && (((valueAnimator = this.E) == null || !valueAnimator.isRunning()) && ((valueAnimator2 = this.F) == null || !valueAnimator2.isRunning()))) {
            z2 = true;
        }
        if (!z2) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        this.O = f;
        if (f > 1.0f) {
            this.O = 1.0f;
        }
        if (this.O < 0.0f) {
            this.O = 0.0f;
        }
        super.setAlpha(this.O * this.P);
    }

    public final void setBackgroundSelected(boolean z) {
        int i;
        if (z) {
            i = this.v;
        } else {
            i = this.u;
        }
        this.A = i;
        postInvalidate();
    }

    public final void setBorderEnable(boolean z) {
        this.H = z;
    }

    public final void setIconDisplay(boolean z) {
        PathInterpolator pathInterpolator;
        boolean z2 = false;
        if (!z) {
            setClickable(false);
        }
        if (!Intrinsics.areEqual(this.G, Boolean.valueOf(z))) {
            c0c.a("ExtractionIconView", "setIconDisplay " + z);
        }
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            if (!Intrinsics.areEqual(this.G, Boolean.valueOf(z))) {
                valueAnimator.cancel();
            } else if (valueAnimator.isRunning()) {
                return;
            }
        }
        this.G = Boolean.valueOf(z);
        ValueAnimator valueAnimator2 = null;
        if (z) {
            if (getAlpha() == 1.0f) {
                z2 = true;
            }
            if (!z2) {
                valueAnimator2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            }
        } else {
            if (getAlpha() == 0.0f) {
                z2 = true;
            }
            if (!z2) {
                valueAnimator2 = ValueAnimator.ofFloat(1.0f, 0.0f);
            }
        }
        this.F = valueAnimator2;
        if (valueAnimator2 != null) {
            if (z) {
                pathInterpolator = this.C;
            } else {
                pathInterpolator = this.D;
            }
            valueAnimator2.setInterpolator(pathInterpolator);
            valueAnimator2.setDuration(250L);
            valueAnimator2.addUpdateListener(new hl2(this, 2));
            valueAnimator2.addListener(new c(z, this));
            valueAnimator2.start();
        }
    }

    public final void setIconLoading(boolean z) {
        g1c g1c = this.e;
        if (z) {
            g1c.c.removeAllListeners();
            setMinAndMaxFrame(0, 11);
            setRepeatCount(0);
            g1c.c.addListener(new lm7(this));
            playAnimation();
            return;
        }
        g1c.c.addListener(new mm7(this));
        cancelAnimation();
    }

    public final void setLottieFile(String str) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        setAnimation(str);
    }

    public final void setMaxAlpha(float f) {
        this.P = f;
        if (f > 1.0f) {
            this.P = 1.0f;
        }
        if (this.P < 0.0f) {
            this.P = 0.0f;
        }
        super.setAlpha(this.O * this.P);
    }

    @Override // android.view.View
    public void setRotation(float f) {
        super.setRotation(f);
    }

    @Override // android.widget.ImageView, android.view.View
    @SuppressLint({"RestrictedApi"})
    public void setSelected(boolean z) {
        g1c g1c = this.e;
        if (z) {
            d(this.u, this.v);
            y0c composition = getComposition();
            if (composition != null && ((int) composition.l) >= 78) {
                g1c.c.removeAllListeners();
                setMinAndMaxFrame(70, 78);
                setRepeatCount(0);
                getRepeatMode();
                playAnimation();
            }
        } else {
            d(this.v, this.u);
            y0c composition2 = getComposition();
            if (composition2 != null && ((int) composition2.l) >= 69) {
                g1c.c.removeAllListeners();
                setMinAndMaxFrame(60, 69);
                setRepeatCount(0);
                getRepeatMode();
                playAnimation();
            }
        }
        super.setSelected(z);
    }

    public final void setSelectedColor(int i) {
        this.v = i;
        setBackgroundSelected(isSelected());
    }

    public final void setUnSelectedColor(int i) {
        this.u = i;
        setBackgroundSelected(isSelected());
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ExtractionIconView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attr");
        Context context2 = getContext();
        this.u = context2.getResources().getColor(R$color.icon_disable_color);
        Intrinsics.checkNotNullExpressionValue(context2, "mContext");
        this.v = jpl.c(255, context2);
        this.w = context2.getResources().getColor(R$color.icon_border_color);
        this.A = this.u;
        setAnimation("super_text_icon_lottie.json");
        setRepeatMode(1);
        setForceDarkAllowed(false);
    }

    public final void setRotationCallback(a aVar) {
    }
}
