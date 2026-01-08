package com.oplus.aiunit.vision;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorAnimViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorColorAndIconAnimViewHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorColorAndIconAnimation.kt */
/* loaded from: classes8.dex */
public final class rf6 implements nla {

    /* renamed from: a  reason: collision with root package name */
    public boolean f9444a;
    public boolean b;
    public cca c;
    public AnimatorSet d;
    public ValueAnimator e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;

    /* compiled from: EditorColorAndIconAnimation.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ rf6 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(rf6 rf6) {
            super(0);
            this.this$0 = rf6;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "color no changed: onViewRecycled state :" + this.this$0.f;
        }
    }

    /* compiled from: EditorColorAndIconAnimation.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $selectedState;
        final /* synthetic */ rf6 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(rf6 rf6, int i) {
            super(0);
            this.this$0 = rf6;
            this.$selectedState = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("setSelectedState state:");
            sb.append(this.this$0.f);
            sb.append(" : ");
            sb.append(this.$selectedState);
            sb.append(", animEnable=");
            return lg2.c(sb, this.this$0.f9444a, ' ');
        }
    }

    /* compiled from: EditorColorAndIconAnimation.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ int $selectedState;
        final /* synthetic */ rf6 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(rf6 rf6, int i) {
            super(0);
            this.this$0 = rf6;
            this.$selectedState = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.this$0.f);
            sb.append(COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR);
            sb.append(this.$selectedState);
            sb.append(", state no Changed ,no need anim:colorAnimatorSet isRunning:");
            AnimatorSet animatorSet = this.this$0.d;
            Boolean bool = null;
            sb.append(animatorSet != null ? Boolean.valueOf(animatorSet.isRunning()) : null);
            sb.append(",iconAnimator isRunning:");
            ValueAnimator valueAnimator = this.this$0.e;
            if (valueAnimator != null) {
                bool = Boolean.valueOf(valueAnimator.isRunning());
            }
            sb.append(bool);
            return sb.toString();
        }
    }

    @Override // com.oplus.aiunit.vision.ola
    public final void B(int i) {
        this.k = i;
    }

    public final int b(int i) {
        if (i == 1) {
            return this.j;
        }
        if (i == 2) {
            return this.k;
        }
        if (i == 3) {
            return this.h;
        }
        if (i != 4) {
            return 0;
        }
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.nla
    public final void c(int i) {
        this.o = i;
    }

    public final int d(int i) {
        if (i == 1) {
            return this.n;
        }
        if (i != 2) {
            if (i == 3) {
                return this.m;
            }
            if (i != 4) {
                return 0;
            }
        }
        return this.o;
    }

    public final void g(int i) {
        cca cca = this.c;
        if (cca != null) {
            cca.z(Integer.valueOf(i));
        }
    }

    @Override // com.oplus.aiunit.vision.ola
    public final void h(int i) {
        this.j = i;
    }

    @Override // com.oplus.aiunit.vision.krj
    public final boolean isSelected() {
        if (this.f == 1) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.nla
    public final void o(int i) {
        this.n = i;
    }

    @Override // com.oplus.aiunit.vision.qz9
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        kg8.i("EditorColorAndAlphaAnimation", new a(this), 2);
        AnimatorSet animatorSet = this.d;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        setSelectedState(0);
    }

    @Override // com.oplus.aiunit.vision.nla
    public final void p(int i) {
        this.m = i;
    }

    @Override // com.oplus.aiunit.vision.nla
    public final void q(boolean z) {
        this.b = z;
    }

    @Override // com.oplus.aiunit.vision.krj
    public final void setSelectedState(int i) {
        Unit unit;
        boolean z;
        boolean z2;
        boolean z3;
        float f;
        if (this.c != null) {
            kg8.i("EditorColorAndAlphaAnimation", new b(this, i), 2);
            if (!this.f9444a) {
                g(b(i));
            } else {
                boolean z4 = false;
                if (i == 0) {
                    g(0);
                } else {
                    int i2 = this.f;
                    if (i2 == 0) {
                        g(b(i));
                        int d = d(i);
                        cca cca = this.c;
                        if (cca != null) {
                            cca.d(Integer.valueOf(d));
                        }
                    } else if (i == i2) {
                        AnimatorSet animatorSet = this.d;
                        if (animatorSet == null || !animatorSet.isRunning()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (!z) {
                            g(b(i));
                        }
                        ValueAnimator valueAnimator = this.e;
                        if (valueAnimator != null && valueAnimator.isRunning()) {
                            z4 = true;
                        }
                        if (!z4) {
                            int d2 = d(i);
                            cca cca2 = this.c;
                            if (cca2 != null) {
                                cca2.d(Integer.valueOf(d2));
                            }
                        }
                        kg8.i("EditorColorAndAlphaAnimation", new c(this, i), 2);
                    } else if (this.c != null) {
                        int d3 = d(i);
                        int d4 = d(i2);
                        int b2 = b(i);
                        int b3 = b(i2);
                        ValueAnimator valueAnimator2 = this.e;
                        if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (z2) {
                            ValueAnimator valueAnimator3 = this.e;
                            if (valueAnimator3 != null) {
                                valueAnimator3.cancel();
                            }
                        } else {
                            this.l = d4;
                        }
                        AnimatorSet animatorSet2 = this.d;
                        if (animatorSet2 == null || !animatorSet2.isRunning()) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        if (z3) {
                            AnimatorSet animatorSet3 = this.d;
                            if (animatorSet3 != null) {
                                animatorSet3.cancel();
                            }
                        } else {
                            this.g = b3;
                        }
                        int i3 = this.g;
                        if (i3 == b2) {
                            kg8.i("EditorColorAndAlphaAnimation", new sf6(this), 2);
                        } else {
                            ValueAnimator ofArgb = ValueAnimator.ofArgb(i3, b2);
                            ofArgb.addUpdateListener(new qf6(this, 0));
                            float f2 = 0.0f;
                            if (i == 1) {
                                f = 1.0f;
                            } else if (i == 2 || i != 3) {
                                f = 0.12f;
                            } else {
                                f = 0.0f;
                            }
                            if (i2 == 1) {
                                f2 = 1.0f;
                            } else if (i2 == 2 || i2 != 3) {
                                f2 = 0.12f;
                            }
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                            ofFloat.addUpdateListener(new ll2(this, 1));
                            int i4 = this.l;
                            kg8.i("EditorColorAndAlphaAnimation", new tf6(i3, b2, f2, f, d3, i4, this), 2);
                            if (this.b) {
                                ValueAnimator ofArgb2 = ValueAnimator.ofArgb(i4, d3);
                                ofArgb2.addUpdateListener(new ml2(this, 1));
                                ofArgb2.setInterpolator(new COUIMoveEaseInterpolator());
                                ofArgb2.setDuration(300L);
                                ofArgb2.start();
                                this.e = ofArgb2;
                            } else {
                                int d5 = d(i);
                                cca cca3 = this.c;
                                if (cca3 != null) {
                                    cca3.d(Integer.valueOf(d5));
                                }
                            }
                            AnimatorSet animatorSet4 = new AnimatorSet();
                            animatorSet4.setInterpolator(new COUIMoveEaseInterpolator());
                            animatorSet4.setDuration(300L);
                            animatorSet4.playTogether(ofArgb, ofFloat);
                            animatorSet4.start();
                            this.d = animatorSet4;
                        }
                    }
                }
            }
            this.f = i;
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.o("EditorColorAndAlphaAnimation", rf6.class.getSimpleName() + ":(" + this.f + " == " + i + ")No AnimationView, need to set Animation of View", null);
        }
    }

    @Override // com.oplus.aiunit.vision.nla
    public final void t(EditorColorAndIconAnimViewHolder editorColorAndIconAnimViewHolder) {
        this.c = editorColorAndIconAnimViewHolder;
    }

    @Override // com.oplus.aiunit.vision.mla
    public final void v(boolean z) {
        this.f9444a = z;
    }

    @Override // com.oplus.aiunit.vision.ola
    public final void w(int i) {
        this.h = i;
    }

    @Override // com.oplus.aiunit.vision.nla
    public final void x(int i) {
        this.i = i;
    }

    @Override // com.oplus.aiunit.vision.krj
    public final void y(int i, Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        setSelectedState(i);
    }

    @Override // com.oplus.aiunit.vision.mla
    public final void i(EditorAnimViewHolder editorAnimViewHolder) {
    }
}
