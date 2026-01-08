package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.IBinder;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.oplus.gallery.basebiz.R$anim;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.basebiz.uikit.fragment.transition.TriggerViewRectGetter;
import com.oplus.gallery.foundation.util.multiprocess.ITransBitmap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;

/* compiled from: SeamlessTransitionAnimation.kt */
/* loaded from: classes8.dex */
public final class thj extends p58 {
    public static final int j;
    public static final int k;
    public static final int l;
    public static final int m;
    public static final int[] n;
    public static final float[] o = {-0.103f, 18.699f, -109.076f, 481.054f, -1535.357f, 3236.664f, -4343.175f, 3563.881f, -1629.837f, 318.24f};
    public static final float[] p = {0.115f, 7.892f, 22.561f, -314.513f, 1215.716f, -2551.907f, 3209.897f, -2413.166f, 1000.502f, -176.095f};
    public final Lazy h;
    public final b41 i = new b41(this, 4);

    /* compiled from: SeamlessTransitionAnimation.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Float> {
        final /* synthetic */ BaseFragment $fragment;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(BaseFragment baseFragment) {
            super(0);
            this.$fragment = baseFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(ogj.e(this.$fragment.h2()));
        }
    }

    static {
        int i = R$anim.fragment_seamless_anim_open_enter;
        j = i;
        int i2 = R$anim.fragment_seamless_anim_open_exit;
        k = i2;
        int i3 = R$anim.fragment_seamless_anim_close_enter;
        l = i3;
        int i4 = R$anim.fragment_seamless_anim_close_exit;
        m = i4;
        n = new int[]{i, i2, i3, i4};
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public thj(BaseFragment baseFragment) {
        super(baseFragment);
        Intrinsics.checkNotNullParameter(baseFragment, "fragment");
        this.h = LazyKt.lazy(new a(baseFragment));
    }

    public static final Rect f(thj thj, Rect rect, Rect rect2, float f) {
        thj.getClass();
        Rect rect3 = new Rect();
        int i = rect.left;
        rect3.left = MathKt.roundToInt((((float) (rect2.left - i)) * f) + ((float) i));
        int i2 = rect.top;
        rect3.top = MathKt.roundToInt((((float) (rect2.top - i2)) * f) + ((float) i2));
        int i3 = rect.right;
        rect3.right = MathKt.roundToInt((((float) (rect2.right - i3)) * f) + ((float) i3));
        int i4 = rect.bottom;
        rect3.bottom = MathKt.roundToInt((f * ((float) (rect2.bottom - i4))) + ((float) i4));
        return rect3;
    }

    @Override // com.oplus.aiunit.vision.p58
    public final void b(AnimationSet animationSet, int i) {
        ViewParent viewParent;
        View view;
        TriggerViewRectGetter triggerViewRectGetter;
        TriggerViewRectGetter triggerViewRectGetter2;
        IBinder iBinder;
        ITransBitmap iTransBitmap;
        Bitmap bitmap;
        float f;
        ViewParent viewParent2;
        View view2;
        IBinder iBinder2;
        ITransBitmap iTransBitmap2;
        Bitmap bitmap2;
        TriggerViewRectGetter triggerViewRectGetter3;
        float f2;
        Intrinsics.checkNotNullParameter(animationSet, "animationSet");
        Lazy lazy = this.h;
        int i2 = j;
        Fragment fragment = this.f8347a;
        View view3 = this.b;
        if (i == i2) {
            View view4 = fragment.getView();
            if (view4 != null) {
                viewParent2 = view4.getParent();
            } else {
                viewParent2 = null;
            }
            if (viewParent2 instanceof View) {
                view2 = (View) viewParent2;
            } else {
                view2 = null;
            }
            if (view2 != null) {
                Rect c = zln.c(view2, false);
                c.left = view2.getPaddingLeft() + c.left;
                Bundle arguments = fragment.getArguments();
                if (arguments != null) {
                    iBinder2 = arguments.getBinder("seamless_trigger_view_drawing_bitmap");
                } else {
                    iBinder2 = null;
                }
                if (iBinder2 instanceof ITransBitmap) {
                    iTransBitmap2 = (ITransBitmap) iBinder2;
                } else {
                    iTransBitmap2 = null;
                }
                if (iTransBitmap2 != null) {
                    bitmap2 = iTransBitmap2.getBitmap();
                } else {
                    bitmap2 = null;
                }
                if (bitmap2 != null) {
                    Bundle arguments2 = fragment.getArguments();
                    if (arguments2 != null) {
                        triggerViewRectGetter3 = (TriggerViewRectGetter) arguments2.getParcelable("seamless_trigger_view_getter");
                    } else {
                        triggerViewRectGetter3 = null;
                    }
                    if (!(triggerViewRectGetter3 instanceof TriggerViewRectGetter)) {
                        triggerViewRectGetter3 = null;
                    }
                    if (triggerViewRectGetter3 != null) {
                        Rect rect = new Rect();
                        triggerViewRectGetter3.getTriggerViewRect(rect);
                        if (rect.left != 0 || rect.right != 0 || rect.top != 0 || rect.bottom != 0) {
                            float width = ((float) rect.width()) / ((float) c.width());
                            Bundle arguments3 = fragment.getArguments();
                            if (arguments3 != null) {
                                f2 = arguments3.getFloat("seamless_trigger_view_radius", 36.0f);
                            } else {
                                f2 = 0.0f;
                            }
                            float floatValue = ((Number) lazy.getValue()).floatValue();
                            if (view3 == null) {
                                kg8.s("SeamlessTransitionAnimation", 3, null, ohj.INSTANCE, 4);
                                return;
                            }
                            view3.setForeground(new b28(bitmap2, MathKt.roundToInt(f2)));
                            phj phj = new phj(width, this, rect, c, f2, floatValue);
                            float[] fArr = o;
                            phj.setInterpolator(new ghh(fArr));
                            phj.setDuration(380);
                            animationSet.addAnimation(phj);
                            qhj qhj = new qhj(this);
                            qhj.setInterpolator(new ghh(fArr));
                            qhj.setDuration(MathKt.roundToLong(114.00001f));
                            animationSet.addAnimation(qhj);
                        }
                    }
                }
            }
        } else if (i == k) {
            if (view3 != null) {
                view3.setForeground(new ColorDrawable(ViewCompat.MEASURED_STATE_MASK));
            }
            rhj rhj = new rhj(this);
            rhj.setInterpolator(new COUIEaseInterpolator());
            rhj.setDuration(200);
            animationSet.addAnimation(rhj);
            shj shj = new shj();
            shj.setDuration(380);
            animationSet.addAnimation(shj);
        } else if (i == l) {
            if (view3 != null) {
                view3.setForeground(new ColorDrawable(ViewCompat.MEASURED_STATE_MASK));
            }
            jhj jhj = new jhj(this);
            jhj.setInterpolator(new COUIEaseInterpolator());
            jhj.setDuration(200);
            animationSet.addAnimation(jhj);
            khj khj = new khj();
            khj.setDuration(320);
            animationSet.addAnimation(khj);
        } else if (i == m) {
            View view5 = fragment.getView();
            if (view5 != null) {
                viewParent = view5.getParent();
            } else {
                viewParent = null;
            }
            if (viewParent instanceof View) {
                view = (View) viewParent;
            } else {
                view = null;
            }
            if (view != null) {
                Rect c2 = zln.c(view, false);
                c2.left = view.getPaddingLeft() + c2.left;
                Bundle arguments4 = fragment.getArguments();
                if (arguments4 != null) {
                    triggerViewRectGetter = (TriggerViewRectGetter) arguments4.getParcelable("seamless_trigger_view_getter");
                } else {
                    triggerViewRectGetter = null;
                }
                if (triggerViewRectGetter instanceof TriggerViewRectGetter) {
                    triggerViewRectGetter2 = triggerViewRectGetter;
                } else {
                    triggerViewRectGetter2 = null;
                }
                if (triggerViewRectGetter2 != null) {
                    Bundle arguments5 = fragment.getArguments();
                    if (arguments5 != null) {
                        iBinder = arguments5.getBinder("seamless_trigger_view_drawing_bitmap");
                    } else {
                        iBinder = null;
                    }
                    if (iBinder instanceof ITransBitmap) {
                        iTransBitmap = (ITransBitmap) iBinder;
                    } else {
                        iTransBitmap = null;
                    }
                    if (iTransBitmap != null) {
                        bitmap = iTransBitmap.getBitmap();
                    } else {
                        bitmap = null;
                    }
                    if (bitmap != null) {
                        Rect rect2 = new Rect();
                        triggerViewRectGetter2.getTriggerViewRect(rect2);
                        if (rect2.left != 0 || rect2.right != 0 || rect2.top != 0 || rect2.bottom != 0) {
                            float width2 = ((float) rect2.width()) / ((float) c2.width());
                            float floatValue2 = ((Number) lazy.getValue()).floatValue();
                            Bundle arguments6 = fragment.getArguments();
                            if (arguments6 != null) {
                                f = arguments6.getFloat("seamless_trigger_view_radius", 36.0f);
                            } else {
                                f = 0.0f;
                            }
                            if (view3 == null) {
                                kg8.s("SeamlessTransitionAnimation", 3, null, lhj.INSTANCE, 4);
                                return;
                            }
                            view3.setForeground(new b28(bitmap, MathKt.roundToInt(f)));
                            mhj mhj = new mhj(width2, this, triggerViewRectGetter2, new Rect(), c2, floatValue2, f);
                            mhj.setInterpolator(new ghh(p));
                            mhj.setDuration(320);
                            animationSet.addAnimation(mhj);
                            nhj nhj = new nhj(this);
                            nhj.setInterpolator(new COUIMoveEaseInterpolator());
                            nhj.setDuration(MathKt.roundToLong(160.0f));
                            nhj.setStartOffset(MathKt.roundToLong(160.0f));
                            animationSet.addAnimation(nhj);
                        }
                    }
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.p58
    public final void c() {
        View view = this.b;
        if (view != null) {
            view.removeCallbacks(this.i);
        }
        if (view != null) {
            view.setForeground(null);
        }
    }

    @Override // com.oplus.aiunit.vision.p58, com.oplus.aiunit.vision.cae
    public final void q0(Animation animation, int i) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        super.q0(animation, i);
        View view = this.b;
        if (view != null) {
            view.post(this.i);
        }
    }
}
