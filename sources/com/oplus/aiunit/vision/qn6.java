package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.animation.PathInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorAnimViewHolder;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorPhotoBorderAnimation.kt */
/* loaded from: classes8.dex */
public final class qn6 implements lla {

    /* renamed from: a  reason: collision with root package name */
    public boolean f9069a;
    public h3a b;
    public ValueAnimator c;
    public int d;
    public float e = 1.0f;
    public float f = 1.0f;
    public float g = 1.0f;
    public float h = 1.0f;

    @Override // com.oplus.aiunit.vision.lla
    public final void C(float f) {
        this.h = f;
    }

    @Override // com.oplus.aiunit.vision.lla
    public final boolean a() {
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator != null) {
            return valueAnimator.isRunning();
        }
        return false;
    }

    public final float b(int i) {
        if (i == 1) {
            return this.g;
        }
        if (i == 2) {
            return this.h;
        }
        if (i != 3) {
            return 1.0f;
        }
        return this.f;
    }

    public final void d(float f) {
        h3a h3a = this.b;
        if (h3a != null) {
            h3a.z(Integer.valueOf((int) (f * ((float) 255))));
        }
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

    @Override // com.oplus.aiunit.vision.lla
    public final void m(float f) {
        this.f = f;
    }

    @Override // com.oplus.aiunit.vision.qz9
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        setSelectedState(0);
    }

    @Override // com.oplus.aiunit.vision.lla
    public final void s(float f) {
        this.g = f;
    }

    @Override // com.oplus.aiunit.vision.krj
    public final void setSelectedState(int i) {
        Unit unit;
        Boolean bool;
        boolean z;
        boolean z2;
        long j;
        if (this.b != null) {
            StringBuilder sb = new StringBuilder("setSelectedState state:");
            u61.b(sb, this.d, " : ", i, ", animEnable=");
            sb.append(this.f9069a);
            sb.append(' ');
            kg8.e("EditorPhotoBorderAnimation", sb.toString(), null);
            if (!this.f9069a) {
                d(b(i));
            } else if (i == 0) {
                d(1.0f);
            } else {
                int i2 = this.d;
                if (i2 == 0) {
                    d(b(i));
                } else {
                    boolean z3 = false;
                    if (i == i2) {
                        ValueAnimator valueAnimator = this.c;
                        if (valueAnimator != null && valueAnimator.isRunning()) {
                            z3 = true;
                        }
                        if (!z3) {
                            d(b(i));
                        }
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(this.d);
                        sb2.append(COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR);
                        sb2.append(i);
                        sb2.append(" state no Changed isRunning:");
                        ValueAnimator valueAnimator2 = this.c;
                        if (valueAnimator2 != null) {
                            bool = Boolean.valueOf(valueAnimator2.isRunning());
                        } else {
                            bool = null;
                        }
                        sb2.append(bool);
                        kg8.e("EditorPhotoBorderAnimation", sb2.toString(), null);
                    } else if (this.b != null) {
                        float b = b(i);
                        float b2 = b(i2);
                        ValueAnimator valueAnimator3 = this.c;
                        if (valueAnimator3 == null || !valueAnimator3.isRunning()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (z) {
                            ValueAnimator valueAnimator4 = this.c;
                            if (valueAnimator4 != null) {
                                valueAnimator4.cancel();
                            }
                        } else {
                            this.e = b2;
                        }
                        float f = this.e;
                        if (f == b) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            kg8.e("EditorPhotoBorderAnimation", "alpha no changed: currentColor:" + this.e, null);
                        } else {
                            kg8.e("EditorPhotoBorderAnimation", "startAnim: startColor:" + f + ",targetColor:" + b, null);
                            float abs = Math.abs(b - f);
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, b);
                            ofFloat.setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f));
                            if (b > f) {
                                j = 280;
                            } else {
                                j = 150;
                            }
                            ofFloat.setDuration(j);
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(abs, f, b) { // from class: com.oplus.aiunit.vision.pn6
                                public final /* synthetic */ float b;
                                public final /* synthetic */ float c;

                                {
                                    this.b = r2;
                                    this.c = r3;
                                }

                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator5) {
                                    boolean z4;
                                    qn6 qn6 = qn6.this;
                                    Intrinsics.checkNotNullParameter(qn6, "this$0");
                                    Intrinsics.checkNotNullParameter(valueAnimator5, "animator");
                                    Object animatedValue = valueAnimator5.getAnimatedValue();
                                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                    float floatValue = ((Float) animatedValue).floatValue();
                                    qn6.e = floatValue;
                                    qn6.d(floatValue);
                                    if (this.b == 0.0f) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (!z4) {
                                        Math.abs(qn6.e - this.c);
                                    }
                                }
                            });
                            ofFloat.start();
                            this.c = ofFloat;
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
            kg8.e("EditorPhotoBorderAnimation", qn6.class.getSimpleName() + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + this.d + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + i + " ,No AnimationView, need to set Animation of View", null);
        }
    }

    @Override // com.oplus.aiunit.vision.mla
    public final void v(boolean z) {
        this.f9069a = z;
    }

    @Override // com.oplus.aiunit.vision.krj
    public final void y(int i, Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
    }
}
