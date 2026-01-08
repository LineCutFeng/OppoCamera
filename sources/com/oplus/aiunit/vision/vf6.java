package com.oplus.aiunit.vision;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.animation.PathInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorAnimViewHolder;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorColorAnimation.kt */
/* loaded from: classes8.dex */
public final class vf6 implements ola {

    /* renamed from: a  reason: collision with root package name */
    public boolean f11232a;
    public h3a b;
    public AnimatorSet c;
    public int d;
    public float e = 1.0f;
    public int f;
    public int g;
    public int h;
    public int i;

    @Override // com.oplus.aiunit.vision.ola
    public final void B(int i) {
        this.i = i;
    }

    public final int b(int i) {
        if (i == 1) {
            return this.h;
        }
        if (i == 2) {
            return this.i;
        }
        if (i != 3) {
            return 0;
        }
        return this.g;
    }

    public final void d(int i) {
        h3a h3a = this.b;
        if (h3a != null) {
            h3a.z(Integer.valueOf(i));
        }
    }

    @Override // com.oplus.aiunit.vision.ola
    public final void h(int i) {
        this.h = i;
    }

    @Override // com.oplus.aiunit.vision.mla
    public final void i(EditorAnimViewHolder editorAnimViewHolder) {
        this.b = editorAnimViewHolder;
    }

    @Override // com.oplus.aiunit.vision.krj
    public final boolean isSelected() {
        if (this.d == 1) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.qz9
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        AnimatorSet animatorSet = this.c;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        setSelectedState(0);
    }

    @Override // com.oplus.aiunit.vision.krj
    public final void setSelectedState(int i) {
        Unit unit;
        Boolean bool;
        float f;
        boolean z;
        if (this.b != null) {
            StringBuilder sb = new StringBuilder("setSelectedState state:");
            u61.b(sb, this.d, " : ", i, ", animEnable=");
            sb.append(this.f11232a);
            sb.append(' ');
            kg8.e("EditorColorAnimation", sb.toString(), null);
            if (!this.f11232a) {
                d(b(i));
            } else {
                boolean z2 = false;
                if (i == 0) {
                    d(0);
                } else {
                    int i2 = this.d;
                    if (i2 == 0) {
                        d(b(i));
                    } else if (i == i2) {
                        AnimatorSet animatorSet = this.c;
                        if (animatorSet != null && animatorSet.isRunning()) {
                            z2 = true;
                        }
                        if (!z2) {
                            d(b(i));
                        }
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(this.d);
                        sb2.append(COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR);
                        sb2.append(i);
                        sb2.append(", state no Changed ,no need anim: isRunning:");
                        AnimatorSet animatorSet2 = this.c;
                        if (animatorSet2 != null) {
                            bool = Boolean.valueOf(animatorSet2.isRunning());
                        } else {
                            bool = null;
                        }
                        sb2.append(bool);
                        kg8.e("EditorColorAnimation", sb2.toString(), null);
                    } else if (this.b != null) {
                        float f2 = 2.0f;
                        if (i == 1) {
                            f = 2.0f;
                        } else if (i == 2 || i != 3) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        if (i != 1) {
                            if (i == 2 || i != 3) {
                                f2 = 1.0f;
                            } else {
                                f2 = 0.0f;
                            }
                        }
                        int b = b(i);
                        int b2 = b(i2);
                        AnimatorSet animatorSet3 = this.c;
                        if (animatorSet3 == null || !animatorSet3.isRunning()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (z) {
                            AnimatorSet animatorSet4 = this.c;
                            if (animatorSet4 != null) {
                                animatorSet4.cancel();
                            }
                        } else {
                            this.f = b2;
                            this.e = f2;
                        }
                        int i3 = this.f;
                        if (i3 == b) {
                            d3c.a(new StringBuilder("color no changed: currentColor:"), this.f, "EditorColorAnimation", null);
                        } else {
                            kg8.e("EditorColorAnimation", cfi.a("startAnim: startColor:", i3, ",targetColor:", b), null);
                            ValueAnimator ofArgb = ValueAnimator.ofArgb(i3, b);
                            ofArgb.addUpdateListener(new qm2(this, 1));
                            float f3 = this.e;
                            float abs = Math.abs(f - f3);
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f);
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(abs, f3, f) { // from class: com.oplus.aiunit.vision.uf6
                                public final /* synthetic */ float b;
                                public final /* synthetic */ float c;

                                {
                                    this.b = r2;
                                    this.c = r3;
                                }

                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    boolean z3;
                                    vf6 vf6 = vf6.this;
                                    Intrinsics.checkNotNullParameter(vf6, "this$0");
                                    Intrinsics.checkNotNullParameter(valueAnimator, "animator");
                                    Object animatedValue = valueAnimator.getAnimatedValue();
                                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                    float floatValue = ((Float) animatedValue).floatValue();
                                    vf6.e = floatValue;
                                    if (this.b == 0.0f) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (!z3) {
                                        Math.abs(floatValue - this.c);
                                    }
                                }
                            });
                            AnimatorSet animatorSet5 = new AnimatorSet();
                            animatorSet5.setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f));
                            animatorSet5.setDuration(250L);
                            animatorSet5.playTogether(ofArgb, ofFloat);
                            animatorSet5.start();
                            this.c = animatorSet5;
                        }
                    }
                }
            }
            this.d = i;
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.o("EditorColorAnimation", vf6.class.getSimpleName() + ":(" + this.d + " == " + i + ")No AnimationView, need to set Animation of View", null);
        }
    }

    @Override // com.oplus.aiunit.vision.mla
    public final void v(boolean z) {
        this.f11232a = z;
    }

    @Override // com.oplus.aiunit.vision.ola
    public final void w(int i) {
        this.g = i;
    }

    @Override // com.oplus.aiunit.vision.krj
    public final void y(int i, Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
    }
}
