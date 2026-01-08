package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.animation.PathInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorAnimViewHolder;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: EditorMenuItemBorderAnimation.kt */
/* loaded from: classes8.dex */
public final class rl6 implements lla {

    /* renamed from: a  reason: collision with root package name */
    public boolean f9526a;
    public boolean b;
    public h3a c;
    public ValueAnimator d;
    public int e;
    public float f;
    public float g;
    public float h;
    public float i;
    public int j;

    @Override // com.oplus.aiunit.vision.lla
    public final void C(float f) {
        this.i = f;
    }

    @Override // com.oplus.aiunit.vision.lla
    public final boolean a() {
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            return valueAnimator.isRunning();
        }
        return false;
    }

    public final float b(int i) {
        if (i == 1) {
            return this.h;
        }
        if (i == 2) {
            return this.i;
        }
        if (i != 3) {
            return 0.0f;
        }
        return this.g;
    }

    public final void d(float f) {
        h3a h3a = this.c;
        if (h3a != null) {
            int i = this.j;
            h3a.z(Integer.valueOf(Color.argb((int) (f * ((float) 255)), RangesKt.coerceAtMost(255, Color.red(i)), RangesKt.coerceAtMost(255, Color.green(i)), RangesKt.coerceAtMost(255, Color.blue(i)))));
        }
    }

    @Override // com.oplus.aiunit.vision.mla
    public final void i(EditorAnimViewHolder editorAnimViewHolder) {
        s4a s4a;
        Unit unit;
        this.c = editorAnimViewHolder;
        if (editorAnimViewHolder instanceof s4a) {
            s4a = (s4a) editorAnimViewHolder;
        } else {
            s4a = null;
        }
        if (s4a != null) {
            this.j = s4a.n();
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.o("EditorMenuItemBorderAnimation", "setSelectedAnimView view:" + editorAnimViewHolder.getClass().getSimpleName() + " must be implement IMenuItemBorderColor", null);
        }
    }

    @Override // com.oplus.aiunit.vision.krj
    public final boolean isSelected() {
        if (this.e == 1) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.lla
    public final void m(float f) {
        this.g = f;
    }

    @Override // com.oplus.aiunit.vision.qz9
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        setSelectedState(0);
    }

    @Override // com.oplus.aiunit.vision.lla
    public final void s(float f) {
        this.h = f;
    }

    @Override // com.oplus.aiunit.vision.krj
    public final void setSelectedState(int i) {
        Unit unit;
        Integer num;
        Boolean bool;
        boolean z;
        boolean z2;
        long j;
        if (this.c != null) {
            StringBuilder sb = new StringBuilder("setSelectedState state:");
            u61.b(sb, this.e, " : ", i, ", animEnable=");
            sb.append(this.b);
            sb.append(",hashCode:");
            h3a h3a = this.c;
            if (h3a != null) {
                num = Integer.valueOf(h3a.hashCode());
            } else {
                num = null;
            }
            sb.append(num);
            sb.append(' ');
            kg8.e("EditorMenuItemBorderAnimation", sb.toString(), null);
            if (!this.b) {
                d(b(i));
            } else if (i == 0) {
                d(0.0f);
            } else {
                int i2 = this.e;
                if (i2 != 0 || this.f9526a) {
                    boolean z3 = false;
                    if (i == i2) {
                        ValueAnimator valueAnimator = this.d;
                        if (valueAnimator != null && valueAnimator.isRunning()) {
                            z3 = true;
                        }
                        if (!z3) {
                            d(b(i));
                        }
                        StringBuilder sb2 = new StringBuilder("(");
                        u61.b(sb2, this.e, " == ", i, ") state no Changed isRunning:");
                        ValueAnimator valueAnimator2 = this.d;
                        if (valueAnimator2 != null) {
                            bool = Boolean.valueOf(valueAnimator2.isRunning());
                        } else {
                            bool = null;
                        }
                        sb2.append(bool);
                        kg8.e("EditorMenuItemBorderAnimation", sb2.toString(), null);
                    } else if (this.c != null) {
                        float b = b(i);
                        float b2 = b(i2);
                        ValueAnimator valueAnimator3 = this.d;
                        if (valueAnimator3 == null || !valueAnimator3.isRunning()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (z) {
                            ValueAnimator valueAnimator4 = this.d;
                            if (valueAnimator4 != null) {
                                valueAnimator4.cancel();
                            }
                        } else {
                            this.f = b2;
                        }
                        float f = this.f;
                        if (f == b) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            kg8.e("EditorMenuItemBorderAnimation", "alpha no changed: currentAlpha:" + this.f, null);
                        } else {
                            kg8.e("EditorMenuItemBorderAnimation", "startAnim: startAlpha:" + f + ",targetAlpha:" + b, null);
                            float abs = Math.abs(b - f);
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, b);
                            ofFloat.setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f));
                            if (b > f) {
                                j = 280;
                            } else {
                                j = 150;
                            }
                            ofFloat.setDuration(j);
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(abs, f, b) { // from class: com.oplus.aiunit.vision.ql6
                                public final /* synthetic */ float b;
                                public final /* synthetic */ float c;

                                {
                                    this.b = r2;
                                    this.c = r3;
                                }

                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator5) {
                                    boolean z4;
                                    rl6 rl6 = rl6.this;
                                    Intrinsics.checkNotNullParameter(rl6, "this$0");
                                    Intrinsics.checkNotNullParameter(valueAnimator5, "animator");
                                    Object animatedValue = valueAnimator5.getAnimatedValue();
                                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                    float floatValue = ((Float) animatedValue).floatValue();
                                    rl6.f = floatValue;
                                    rl6.d(floatValue);
                                    if (this.b == 0.0f) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (!z4) {
                                        Math.abs(rl6.f - this.c);
                                    }
                                }
                            });
                            ofFloat.start();
                            this.d = ofFloat;
                        }
                    }
                } else {
                    d(b(i));
                }
            }
            this.e = i;
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.o("EditorMenuItemBorderAnimation", rl6.class.getSimpleName() + ":(" + this.e + " == " + i + ")No AnimationView, need to set Animation of View", null);
        }
    }

    @Override // com.oplus.aiunit.vision.mla
    public final void v(boolean z) {
        this.b = z;
    }

    @Override // com.oplus.aiunit.vision.krj
    public final void y(int i, Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
    }
}
