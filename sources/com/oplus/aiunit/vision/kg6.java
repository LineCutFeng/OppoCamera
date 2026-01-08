package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.animation.PathInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorAnimViewHolder;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorDrawableAlphaAnimation.kt */
/* loaded from: classes8.dex */
public final class kg6 implements mla {

    /* renamed from: a  reason: collision with root package name */
    public boolean f6297a;
    public h3a b;
    public float c = 1.0f;
    public ValueAnimator d;
    public int e;

    public final void b(float f) {
        h3a h3a = this.b;
        if (h3a != null) {
            h3a.z(Integer.valueOf((int) (f * ((float) 255))));
        }
    }

    public final void d(boolean z) {
        float f;
        boolean z2;
        boolean z3;
        boolean z4;
        long j;
        float f2;
        if (this.b != null) {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ValueAnimator valueAnimator = this.d;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                ValueAnimator valueAnimator2 = this.d;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
            } else {
                if (z) {
                    f2 = 0.0f;
                } else {
                    f2 = 1.0f;
                }
                this.c = f2;
            }
            StringBuilder sb = new StringBuilder("startAlphaAnim:start==end:");
            if (this.c == f) {
                z3 = true;
            } else {
                z3 = false;
            }
            k3c.a(sb, z3, "EditorDrawableAlphaAnimation", null);
            float f3 = this.c;
            if (f3 == f) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (!z4) {
                float abs = Math.abs(f - f3);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f);
                ofFloat.setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f));
                if (z) {
                    j = 280;
                } else {
                    j = 150;
                }
                ofFloat.setDuration(j);
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(abs, f3, f) { // from class: com.oplus.aiunit.vision.jg6
                    public final /* synthetic */ float b;
                    public final /* synthetic */ float c;

                    {
                        this.b = r2;
                        this.c = r3;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        boolean z5;
                        kg6 kg6 = kg6.this;
                        Intrinsics.checkNotNullParameter(kg6, "this$0");
                        Intrinsics.checkNotNullParameter(valueAnimator3, "animator");
                        Object animatedValue = valueAnimator3.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        float floatValue = ((Float) animatedValue).floatValue();
                        kg6.c = floatValue;
                        kg6.b(floatValue);
                        if (this.b == 0.0f) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (!z5) {
                            Math.abs(kg6.c - this.c);
                        }
                    }
                });
                ofFloat.start();
                this.d = ofFloat;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.mla
    public final void i(EditorAnimViewHolder editorAnimViewHolder) {
        this.b = editorAnimViewHolder;
    }

    @Override // com.oplus.aiunit.vision.krj
    public final boolean isSelected() {
        if (this.e == 1) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.qz9
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        setSelectedState(0);
    }

    @Override // com.oplus.aiunit.vision.krj
    public final void setSelectedState(int i) {
        Unit unit;
        boolean z;
        if (this.b != null) {
            boolean z2 = false;
            if (i == 1) {
                z = true;
            } else {
                z = false;
            }
            float f = 1.0f;
            if (!this.f6297a) {
                if (!z) {
                    f = 0.0f;
                }
                b(f);
            } else if (i == 0) {
                b(0.0f);
            } else {
                int i2 = this.e;
                if (i2 == 0) {
                    if (!z) {
                        f = 0.0f;
                    }
                    b(f);
                } else if (i == i2) {
                    ValueAnimator valueAnimator = this.d;
                    if (valueAnimator != null && valueAnimator.isRunning()) {
                        z2 = true;
                    }
                    if (!z2) {
                        if (!z) {
                            f = 0.0f;
                        }
                        b(f);
                    }
                    kg8.e("EditorDrawableAlphaAnimation", "setSelectedState:" + this.e + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + i + ",state no Changed ", null);
                } else if (z) {
                    d(true);
                } else {
                    d(false);
                }
            }
            this.e = i;
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.e("EditorDrawableAlphaAnimation", "setSelectedState:" + this.e + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + i + ",No AnimationView, need to set Animation of View", null);
        }
    }

    @Override // com.oplus.aiunit.vision.mla
    public final void v(boolean z) {
        this.f6297a = z;
    }

    @Override // com.oplus.aiunit.vision.krj
    public final void y(int i, Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
    }
}
