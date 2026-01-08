package com.oplus.support.dmp.aiask.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.state.DrawableStateProxy;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.google.android.material.chip.Chip;
import com.oplus.support.dmp.aiask.R$attr;
import com.oplus.support.dmp.aiask.R$color;
import com.oplus.support.dmp.aiask.R$style;
import com.oplus.support.dmp.aiask.R$styleable;

/* loaded from: classes8.dex */
public class COUIChip extends Chip {

    /* renamed from: a  reason: collision with root package name */
    public int f16053a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public float j;
    public final boolean k;
    public boolean l;
    public final boolean m;
    public final String n;
    public ValueAnimator o;
    public ValueAnimator p;
    public ValueAnimator q;
    public final COUIMoveEaseInterpolator r;
    public final COUIEaseInterpolator s;
    public final int[] t;
    public int[][] u;
    public int[] v;
    public int[][] w;
    public int[] x;
    public static final int[] y = {16842912, DrawableStateProxy.STATE_ENABLED};
    public static final int[] z = {-16842912, DrawableStateProxy.STATE_ENABLED};
    public static final int[] A = {-16842910};

    /* loaded from: classes8.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f16054a;

        public a(boolean z) {
            this.f16054a = z;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            long currentPlayTime = valueAnimator.getCurrentPlayTime();
            if (valueAnimator.getAnimatedValue() != null) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                COUIChip cOUIChip = COUIChip.this;
                cOUIChip.j = floatValue;
                if (!cOUIChip.l || !this.f16054a || ((float) currentPlayTime) <= ((float) valueAnimator.getDuration()) * 0.8f) {
                    cOUIChip.setScale(cOUIChip.j);
                    return;
                }
                valueAnimator.cancel();
                cOUIChip.e(false);
            }
        }
    }

    /* loaded from: classes8.dex */
    public class b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f16055a;

        public b(boolean z) {
            this.f16055a = z;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (valueAnimator.getAnimatedValue() != null) {
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                COUIChip cOUIChip = COUIChip.this;
                cOUIChip.f = intValue;
                cOUIChip.v[!this.f16055a ? 1 : 0] = cOUIChip.f;
                cOUIChip.setChipBackgroundColor(new ColorStateList(cOUIChip.u, cOUIChip.v));
            }
        }
    }

    /* loaded from: classes8.dex */
    public class c extends AnimatorListenerAdapter {
        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            boolean z;
            COUIChip cOUIChip = COUIChip.this;
            int i = cOUIChip.f;
            if (i == cOUIChip.b || i == cOUIChip.f16053a) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                cOUIChip.g();
            }
        }
    }

    /* loaded from: classes8.dex */
    public class d implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f16057a;

        public d(boolean z) {
            this.f16057a = z;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (valueAnimator.getAnimatedValue() != null) {
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                COUIChip cOUIChip = COUIChip.this;
                cOUIChip.h = intValue;
                cOUIChip.x[!this.f16057a ? 1 : 0] = cOUIChip.h;
                cOUIChip.setTextColor(new ColorStateList(cOUIChip.w, cOUIChip.x));
            }
        }
    }

    /* loaded from: classes8.dex */
    public class e extends AnimatorListenerAdapter {
        public e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            boolean z;
            COUIChip cOUIChip = COUIChip.this;
            int i = cOUIChip.h;
            if (i == cOUIChip.d || i == cOUIChip.c) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                cOUIChip.h();
            }
        }
    }

    public COUIChip(Context context) {
        this(context, null);
    }

    /* access modifiers changed from: private */
    public void setScale(float f) {
        float max = Math.max(0.9f, Math.min(1.0f, f));
        setScaleX(max);
        setScaleY(max);
        invalidate();
    }

    public final void d(boolean z2) {
        ValueAnimator valueAnimator = this.p;
        if (valueAnimator == null) {
            this.p = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(this.f), Integer.valueOf(this.g));
        } else {
            valueAnimator.setIntValues(this.f, this.g);
        }
        this.p.setInterpolator(this.s);
        this.p.setDuration(200L);
        this.p.addUpdateListener(new b(z2));
        this.p.addListener(new c());
        this.p.start();
    }

    public final void e(boolean z2) {
        float f;
        long j;
        boolean z3;
        this.l = false;
        ValueAnimator valueAnimator = this.o;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            if (z2 || ((float) this.o.getCurrentPlayTime()) >= ((float) this.o.getDuration()) * 0.8f) {
                z3 = false;
            } else {
                z3 = true;
            }
            this.l = z3;
            if (!z3) {
                this.o.cancel();
            }
        }
        if (isCheckable()) {
            ValueAnimator valueAnimator2 = this.p;
            if (valueAnimator2 != null && valueAnimator2.isRunning() && z2) {
                this.p.cancel();
            }
            ValueAnimator valueAnimator3 = this.q;
            if (valueAnimator3 != null && valueAnimator3.isRunning() && z2) {
                this.q.cancel();
            }
        }
        if (!this.l) {
            float[] fArr = new float[2];
            float f2 = 1.0f;
            if (z2) {
                f = 1.0f;
            } else {
                f = this.j;
            }
            fArr[0] = f;
            if (z2) {
                f2 = 0.9f;
            }
            fArr[1] = f2;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
            this.o = ofFloat;
            ofFloat.setInterpolator(this.r);
            ValueAnimator valueAnimator4 = this.o;
            if (z2) {
                j = 200;
            } else {
                j = 340;
            }
            valueAnimator4.setDuration(j);
            this.o.addUpdateListener(new a(z2));
            this.o.start();
        }
    }

    public final void f(boolean z2) {
        ValueAnimator valueAnimator = this.q;
        if (valueAnimator == null) {
            this.q = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(this.h), Integer.valueOf(this.i));
        } else {
            valueAnimator.setIntValues(this.h, this.i);
        }
        this.q.setInterpolator(this.s);
        this.q.setDuration(200L);
        this.q.addUpdateListener(new d(z2));
        this.q.addListener(new e());
        this.q.start();
    }

    public final void g() {
        if (this.u == null) {
            this.u = new int[2];
        }
        if (this.v == null) {
            this.v = new int[this.u.length];
        }
        int[][] iArr = this.u;
        iArr[0] = z;
        iArr[1] = y;
        int[] iArr2 = this.v;
        iArr2[0] = this.b;
        iArr2[1] = this.f16053a;
        setChipBackgroundColor(new ColorStateList(this.u, this.v));
    }

    public final void h() {
        if (this.w == null) {
            this.w = new int[3];
        }
        if (this.x == null) {
            this.x = new int[this.w.length];
        }
        int[][] iArr = this.w;
        iArr[0] = z;
        iArr[1] = y;
        iArr[2] = A;
        int[] iArr2 = this.x;
        iArr2[0] = this.d;
        iArr2[1] = this.c;
        iArr2[2] = this.e;
        setTextColor(new ColorStateList(this.w, this.x));
    }

    /* JADX WARNING: Removed duplicated region for block: B:35:0x0063  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00bb  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x00f5  */
    @Override // com.google.android.material.chip.Chip, android.widget.TextView, android.view.View
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouchEvent(@androidx.annotation.NonNull android.view.MotionEvent r8) {
        /*
        // Method dump skipped, instructions count: 285
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.support.dmp.aiask.widget.COUIChip.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // com.google.android.material.chip.Chip, android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z2) {
        if (z2 != isChecked() && this.m) {
            if (z2) {
                setTypeface(Typeface.create(this.n, 0));
            } else {
                setTypeface(Typeface.DEFAULT);
            }
        }
        super.setChecked(z2);
    }

    public void setCheckedBackgroundColor(int i) {
        if (i != this.f16053a) {
            this.f16053a = i;
            g();
        }
    }

    public void setCheckedTextColor(int i) {
        if (i != this.c) {
            this.c = i;
            h();
        }
    }

    public void setDisabledTextColor(int i) {
        if (i != this.e) {
            this.e = i;
            h();
        }
    }

    public void setUncheckedBackgroundColor(int i) {
        if (i != this.b) {
            this.b = i;
            g();
        }
    }

    public void setUncheckedTextColor(int i) {
        if (i != this.d) {
            this.d = i;
            h();
        }
    }

    public COUIChip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.AIAskChipStyle);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public COUIChip(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        int i2 = R$style.AIAsk_Widget_Chip;
        this.j = 1.0f;
        this.t = new int[2];
        new RectF();
        if (!(attributeSet == null || attributeSet.getStyleAttribute() == 0)) {
            attributeSet.getStyleAttribute();
        }
        COUIDarkModeUtil.setForceDarkAllow(this, false);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.AIAskChip, i, i2);
        boolean z2 = obtainStyledAttributes.getBoolean(R$styleable.AIAskChip_chipAnimationEnable, true);
        this.k = z2;
        int i3 = R$styleable.AIAskChip_checkedBackgroundColor;
        int i4 = com.support.appcompat.R$attr.couiColorPrimaryNeutral;
        this.f16053a = obtainStyledAttributes.getColor(i3, COUIContextUtil.getAttrColor(context, i4));
        this.b = obtainStyledAttributes.getColor(R$styleable.AIAskChip_uncheckedBackgroundColor, COUIContextUtil.getAttrColor(context, com.support.appcompat.R$attr.couiColorPressBackground));
        this.c = obtainStyledAttributes.getColor(R$styleable.AIAskChip_checkedTextColor, getResources().getColor(R$color.ai_ask_chip_checked_text_color));
        this.d = obtainStyledAttributes.getColor(R$styleable.AIAskChip_uncheckedTextColor, COUIContextUtil.getAttrColor(context, i4));
        this.e = obtainStyledAttributes.getColor(R$styleable.AIAskChip_disabledTextColor, COUIContextUtil.getAttrColor(context, com.support.appcompat.R$attr.couiColorDisabledNeutral));
        boolean z3 = obtainStyledAttributes.getBoolean(R$styleable.AIAskChip_openCheckedTextFontFamily, false);
        this.m = z3;
        String string = obtainStyledAttributes.getString(R$styleable.AIAskChip_checkedFontFamily);
        this.n = string;
        if (z3 && TextUtils.isEmpty(string)) {
            this.n = COUIChangeTextUtil.MEDIUM_FONT;
        }
        boolean isChecked = isChecked();
        if (z3) {
            if (isChecked) {
                setTypeface(Typeface.create(this.n, 0));
            } else {
                setTypeface(Typeface.DEFAULT);
            }
        }
        if (isCheckable()) {
            g();
            h();
        }
        if (z2) {
            this.r = new COUIMoveEaseInterpolator();
            if (isCheckable()) {
                this.f = isChecked() ? this.f16053a : this.b;
                this.h = isChecked() ? this.c : this.d;
                this.s = new COUIEaseInterpolator();
            }
        }
        obtainStyledAttributes.recycle();
    }
}
