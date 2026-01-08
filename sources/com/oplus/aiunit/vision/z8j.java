package com.oplus.aiunit.vision;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.R$raw;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.R$style;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: SafeBoxAlertDialog.kt */
@SourceDebugExtension({"SMAP\nSafeBoxAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeBoxAlertDialog.kt\ncom/oplus/gallery/business_lib/ui/dialog/SafeBoxAlertDialog\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,429:1\n54#2:430\n95#2,14:431\n32#2:445\n95#2,14:446\n32#2:461\n95#2,14:462\n32#2:476\n95#2,14:477\n32#2:491\n95#2,14:492\n1#3:460\n*S KotlinDebug\n*F\n+ 1 SafeBoxAlertDialog.kt\ncom/oplus/gallery/business_lib/ui/dialog/SafeBoxAlertDialog\n*L\n159#1:430\n159#1:431,14\n162#1:445\n162#1:446,14\n303#1:461\n303#1:462,14\n323#1:476\n323#1:477,14\n334#1:491\n334#1:492,14\n*E\n"})
/* loaded from: classes8.dex */
public final class z8j extends tm1<z8j> {
    public final Handler e = new Handler(Looper.getMainLooper());
    public String f;
    public DialogInterface.OnClickListener g;
    public int h;
    public int i;
    public int j;
    public int k;
    public ValueAnimator l;
    public TextView m;
    public EffectiveAnimationView n;
    public TextView o;
    public TextView p;
    public LinearLayout q;
    public LinearLayout r;
    public boolean s;
    public int t;
    public long u;
    public CharSequence v;
    public boolean w;

    /* compiled from: SafeBoxAlertDialog.kt */
    /* loaded from: classes8.dex */
    public static final class a extends pn1<z8j> {
        public String e;
        public final int f = 100;
        public int g;
        public DialogInterface.OnClickListener h;
        public String i;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(BaseActivity baseActivity) {
            super(R$style.SecurityChip_AlertDialog_Progress_Cancelable, baseActivity, null);
            Intrinsics.checkNotNullParameter(baseActivity, "context");
        }

        @Override // com.oplus.aiunit.vision.pn1
        public final z8j a() {
            z8j z8j = new z8j(this);
            z8j.f = this.e;
            z8j.h = this.f;
            z8j.i = this.g;
            z8j.v = this.i;
            z8j.g = this.h;
            return z8j;
        }
    }

    /* compiled from: SafeBoxAlertDialog.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ TextView $it;
        final /* synthetic */ z8j this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(TextView textView, z8j z8j) {
            super(0);
            this.$it = textView;
            this.this$0 = z8j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.$it.setText(this.this$0.m());
            z8j z8j = this.this$0;
            TextView textView = this.$it;
            z8j.getClass();
            z8j.l(textView, 0.0f, 1.0f, null).start();
        }
    }

    /* compiled from: SafeBoxAlertDialog.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ boolean $isPlayLockAnimator;
        final /* synthetic */ z8j this$0;

        /* compiled from: SafeBoxAlertDialog.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ z8j this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(z8j z8j) {
                super(0);
                this.this$0 = z8j;
            }

            public static final void invoke$lambda$0(z8j z8j) {
                Intrinsics.checkNotNullParameter(z8j, "this$0");
                z8j.b();
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                z8j z8j = this.this$0;
                z8j.e.postDelayed(new cz2(z8j, 2), 400);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z, z8j z8j) {
            super(0);
            this.$isPlayLockAnimator = z;
            this.this$0 = z8j;
        }

        public static final void invoke$lambda$2(z8j z8j) {
            Intrinsics.checkNotNullParameter(z8j, "this$0");
            z8j.b();
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Unit unit;
            if (this.$isPlayLockAnimator) {
                z8j z8j = this.this$0;
                EffectiveAnimationView effectiveAnimationView = z8j.n;
                if (effectiveAnimationView != null) {
                    effectiveAnimationView.addAnimatorListener(new d9j(effectiveAnimationView, new a(z8j)));
                    effectiveAnimationView.playAnimation();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    this.this$0.b();
                    return;
                }
                return;
            }
            z8j z8j2 = this.this$0;
            z8j2.e.postDelayed(new w8b(z8j2, 2), 750);
        }
    }

    public z8j(a aVar) {
        super(aVar);
    }

    public static ObjectAnimator l(TextView textView, float f, float f2, Function0 function0) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, "alpha", f, f2);
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(new COUIMoveEaseInterpolator());
        Intrinsics.checkNotNull(ofFloat);
        ofFloat.addListener(new b9j(function0));
        Intrinsics.checkNotNullExpressionValue(ofFloat, "apply(...)");
        return ofFloat;
    }

    @Override // com.oplus.aiunit.vision.tm1
    public final void h(DialogInterface dialogInterface) {
        super.h(dialogInterface);
        this.e.removeCallbacksAndMessages(null);
        this.u = 0;
        this.t = 0;
        this.w = false;
        this.s = false;
        this.g = null;
    }

    public final String m() {
        boolean z;
        if (this.t > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Resources resources = d().getResources();
            int i = R$plurals.base_encrypt_fail;
            int i2 = this.t;
            String quantityString = resources.getQuantityString(i, i2, Integer.valueOf(i2));
            Intrinsics.checkNotNull(quantityString);
            return quantityString;
        }
        String string = d().getString(R$string.base_encrypt_done);
        Intrinsics.checkNotNull(string);
        return string;
    }

    /* renamed from: n */
    public final void k() {
        super.k();
        this.r = (LinearLayout) c(R$id.dialog_body);
        this.q = (LinearLayout) c(R$id.dialog_content);
        this.m = (TextView) c(R$id.dialog_title);
        this.o = (TextView) c(R$id.dialog_sub_title);
        EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) c(R$id.progress_anim);
        this.n = effectiveAnimationView;
        if (effectiveAnimationView != null) {
            effectiveAnimationView.setAnimation(R$raw.safe_chip_encryption_loading);
            effectiveAnimationView.setMinAndMaxFrame(0, 146);
            effectiveAnimationView.setProgress(0.0f);
        }
        TextView textView = (TextView) c(R$id.dialog_cancel);
        this.p = textView;
        if (textView != null) {
            textView.setOnClickListener(new cnj(this, 1));
        }
        TextView textView2 = this.m;
        if (textView2 != null) {
            textView2.setText(this.f);
        }
        TextView textView3 = this.o;
        if (textView3 != null) {
            textView3.setText(d().getString(R$string.base_encrypt_file_process, Integer.valueOf((this.i * this.j) / this.h), Integer.valueOf(this.i)));
        }
        TextView textView4 = this.p;
        if (textView4 != null) {
            textView4.setText(this.v);
        }
        this.u = SystemClock.uptimeMillis();
    }

    public final void o(boolean z) {
        boolean z2;
        int i;
        int i2;
        ViewGroup.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        LinearLayout linearLayout;
        TextView textView;
        ArrayList arrayList = new ArrayList();
        TextView textView2 = this.m;
        if (textView2 != null && !Intrinsics.areEqual(textView2.getText(), m())) {
            arrayList.add(l(textView2, 1.0f, 0.0f, new b(textView2, this)));
        }
        if (this.t > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        ObjectAnimator objectAnimator = null;
        if (z2 && (textView = this.o) != null) {
            arrayList.add(l(textView, 1.0f, 0.0f, null));
        }
        TextView textView3 = this.p;
        if (textView3 != null) {
            arrayList.add(l(textView3, 0.84f, 0.0f, null));
        }
        c cVar = new c(z, this);
        LinearLayout linearLayout2 = this.r;
        int i3 = -1;
        if (linearLayout2 != null) {
            i = linearLayout2.getHeight();
        } else {
            i = -1;
        }
        LinearLayout linearLayout3 = this.q;
        if (linearLayout3 != null) {
            i2 = linearLayout3.getHeight();
        } else {
            i2 = -1;
        }
        LinearLayout linearLayout4 = this.q;
        if (linearLayout4 != null) {
            layoutParams = linearLayout4.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        } else {
            layoutParams2 = null;
        }
        if (layoutParams2 != null) {
            i3 = layoutParams2.topMargin;
        }
        if (i >= 0 && i2 >= 0 && i3 >= 0 && (linearLayout = this.q) != null) {
            objectAnimator = ObjectAnimator.ofFloat(linearLayout, "translationY", 0.0f, (float) (((i - i2) / 2) - i3));
            objectAnimator.setDuration(300L);
            objectAnimator.setInterpolator(new COUIMoveEaseInterpolator());
            Intrinsics.checkNotNull(objectAnimator);
            objectAnimator.addListener(new c9j(cVar));
        }
        if (objectAnimator != null) {
            arrayList.add(objectAnimator);
        } else {
            b();
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setInterpolator(new COUIMoveEaseInterpolator());
        animatorSet.playTogether(arrayList);
        animatorSet.start();
    }

    public final void p(int i) {
        Float f;
        int i2;
        if (this.k < i) {
            this.k = i;
            EffectiveAnimationView effectiveAnimationView = this.n;
            if (effectiveAnimationView != null) {
                f = Float.valueOf(effectiveAnimationView.getMaxFrame());
            } else {
                f = null;
            }
            if (f != null) {
                i2 = RangesKt.coerceAtMost(i, (int) f.floatValue());
            } else {
                i2 = i;
            }
            EffectiveAnimationView effectiveAnimationView2 = this.n;
            if (effectiveAnimationView2 != null) {
                effectiveAnimationView2.setMinFrame(i2);
            }
            TextView textView = this.o;
            if (textView != null) {
                textView.setText(d().getString(R$string.base_encrypt_file_process, Integer.valueOf((this.i * i) / this.h), Integer.valueOf(this.i)));
            }
        }
    }
}
