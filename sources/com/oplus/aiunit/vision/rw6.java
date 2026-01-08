package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.animation.PathInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorAnimViewHolder;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorViewAlphaAnimation.kt */
/* loaded from: classes8.dex */
public final class rw6 implements lla {

    /* renamed from: a  reason: collision with root package name */
    public boolean f9670a;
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
            h3a.z(Float.valueOf(f));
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
        boolean z;
        boolean z2;
        long j;
        if (this.b != null) {
            if (!this.f9670a) {
                d(b(i));
            } else if (i == 0) {
                d(1.0f);
            } else {
                int i2 = this.d;
                if (i2 == 0) {
                    d(b(i));
                } else {
                    boolean z3 = false;
                    if (i != i2) {
                        float b = b(i);
                        float b2 = b(i2);
                        ValueAnimator valueAnimator = this.c;
                        if (valueAnimator == null || !valueAnimator.isRunning()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (z) {
                            ValueAnimator valueAnimator2 = this.c;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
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
                            kg8.o("EditorBgAlphaAnimation", "alpha no changed: currentColor:" + this.e, null);
                        } else {
                            kg8.e("EditorBgAlphaAnimation", "startAnim: startColor:" + f + ",targetColor:" + b, null);
                            float abs = Math.abs(b - f);
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, b);
                            ofFloat.setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f));
                            if (b > f) {
                                j = 280;
                            } else {
                                j = 150;
                            }
                            ofFloat.setDuration(j);
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(abs, f, b) { // from class: com.oplus.aiunit.vision.qw6
                                public final /* synthetic */ float b;
                                public final /* synthetic */ float c;

                                {
                                    this.b = r2;
                                    this.c = r3;
                                }

                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                                    boolean z4;
                                    rw6 rw6 = rw6.this;
                                    Intrinsics.checkNotNullParameter(rw6, "this$0");
                                    Intrinsics.checkNotNullParameter(valueAnimator3, "animator");
                                    Object animatedValue = valueAnimator3.getAnimatedValue();
                                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                    float floatValue = ((Float) animatedValue).floatValue();
                                    rw6.e = floatValue;
                                    rw6.d(floatValue);
                                    if (this.b == 0.0f) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (!z4) {
                                        Math.abs(rw6.e - this.c);
                                    }
                                }
                            });
                            ofFloat.start();
                            this.c = ofFloat;
                        }
                    } else {
                        ValueAnimator valueAnimator3 = this.c;
                        if (valueAnimator3 != null && valueAnimator3.isRunning()) {
                            z3 = true;
                        }
                        if (!z3) {
                            d(b(i));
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
            kg8.o("EditorBgAlphaAnimation", rw6.class.getSimpleName() + ' ' + this.d + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + i + " No AnimationView, need to set Animation of View", null);
        }
    }

    @Override // com.oplus.aiunit.vision.mla
    public final void v(boolean z) {
        this.f9670a = z;
    }

    @Override // com.oplus.aiunit.vision.krj
    public final void y(int i, Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
    }
}
