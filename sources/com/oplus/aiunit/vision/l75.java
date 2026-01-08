package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.animation.ScaleAnimation;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import androidx.core.text.TextUtilsCompat;
import com.oplusos.vfxsdk.doodleengine.PaintView;
import com.oplusos.vfxsdk.doodleengine.R$anim;
import com.oplusos.vfxsdk.doodleengine.R$dimen;
import com.oplusos.vfxsdk.doodleengine.R$id;
import com.oplusos.vfxsdk.doodleengine.R$layout;
import com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DeToolKitPopupWindow.kt */
@SuppressLint({"InflateParams"})
/* loaded from: classes4.dex */
public final class l75 extends PopupWindow {
    public static final /* synthetic */ int y = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Context f6648a;
    public int b;
    public final PaintView c;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final float j;
    public final float k;
    public final float l;
    public final float m;
    public final float n;
    public final float o;
    public final Interpolator p;
    public boolean q;
    public float r;
    public float s;
    public final PaintView t;
    public final boolean u;
    public int v;
    public int w;
    public final String d = "PAINT:DeToolKitPopupWindow";
    public final long e = 300;
    public final a x = new a(this);

    /* compiled from: DeToolKitPopupWindow.kt */
    /* loaded from: classes4.dex */
    public static final class a implements Animation.AnimationListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ l75 f6649a;

        public a(l75 l75) {
            this.f6649a = l75;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            l75 l75 = this.f6649a;
            l75.a();
            l75.q = false;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            this.f6649a.q = true;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l75(Context context, int i, boolean z, PaintView paintView) {
        super(context, (AttributeSet) null, 0);
        int i2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(paintView, "paintView");
        boolean z2 = false;
        this.f6648a = context;
        this.b = i;
        this.c = paintView;
        this.f = context.getResources().getDimension(R$dimen.de_toolkit_color_picker_max_height);
        this.g = context.getResources().getDimension(R$dimen.de_toolkit_breakpoint_y);
        Resources resources = context.getResources();
        int i3 = R$dimen.de_toolkit_breakpoint_x;
        this.h = resources.getDimension(i3);
        this.i = context.getResources().getDimension(R$dimen.de_toolkit_popup_window_offset);
        this.j = context.getResources().getDimension(R$dimen.de_toolkit_shadow_padding);
        this.k = context.getResources().getDimension(R$dimen.de_toolkit_margin_to_border);
        this.l = context.getResources().getDimension(R$dimen.de_toolkit_height_scale);
        this.m = context.getResources().getDimension(R$dimen.de_toolkit_popup_window_offset_fold);
        this.n = context.getResources().getDimension(R$dimen.de_toolkit_popup_window_shadow_padding);
        this.o = context.getResources().getDimension(R$dimen.de_toolkit_popup_window_offset_fold_thre);
        Interpolator loadInterpolator = AnimationUtils.loadInterpolator(context, R$anim.curve_opacity_inout);
        Intrinsics.checkNotNullExpressionValue(loadInterpolator, "loadInterpolator(context…anim.curve_opacity_inout)");
        this.p = loadInterpolator;
        this.r = 0.5f;
        this.s = 1.0f;
        this.t = paintView;
        this.u = z;
        setContentView(LayoutInflater.from(context).inflate(R$layout.de_toolkit_popup_window_content, (ViewGroup) null));
        setBackgroundDrawable(new ColorDrawable(0));
        setOutsideTouchable(true);
        setTouchable(true);
        if (TextUtils.isEmpty("com.oplus.ipemanager.action.pencil_setting_from_notes")) {
            Log.e(Toolkit.TAG, "checkActionIsSupport input param error!");
        } else {
            try {
                if (new Intent("com.oplus.ipemanager.action.pencil_setting_from_notes").resolveActivity(context.getApplicationContext().getPackageManager()) != null) {
                    z2 = true;
                }
            } catch (Exception e) {
                df1.a(e, new StringBuilder("checkActionIsSupport failed: "), Toolkit.TAG);
            }
        }
        setFocusable(true ^ z2);
        if (cu.a(context) == null) {
            i2 = 2038;
        } else {
            i2 = getWindowLayoutType();
        }
        setWindowLayoutType(i2);
        setExitTransition(null);
        setEnterTransition(null);
        if (this.b == 0) {
            this.r = ((float) getContentView().getMeasuredWidth()) / 2.0f;
            this.s = (float) getContentView().getMeasuredHeight();
        } else {
            this.r = (float) getContentView().getMeasuredWidth();
            this.s = ((float) getContentView().getMeasuredHeight()) / 2.0f;
        }
        context.getResources().getDimensionPixelSize(i3);
    }

    public final void a() {
        super.dismiss();
        this.q = false;
    }

    public final void b(boolean z, boolean z2) {
        int i;
        int i2;
        getContentView().measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        Context context = this.f6648a;
        int i3 = context.getResources().getDisplayMetrics().widthPixels;
        int measuredWidth = getContentView().getMeasuredWidth();
        if (!z || measuredWidth <= i3) {
            i3 = measuredWidth;
        }
        Activity a2 = cu.a(context);
        if (a2 != null) {
            i = cu.b(a2);
        } else {
            i = ((WindowManager) context.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getBounds().height();
        }
        setWidth(i3);
        if (z && !z2) {
            int measuredHeight = getContentView().getMeasuredHeight();
            float f = this.f;
            if (measuredHeight > i - ((int) f)) {
                i2 = i - ((int) f);
                setHeight(i2);
                String str = this.d;
                Log.d(str, "measurePopupwindow: popWindowHeight:" + getHeight() + ", popWindowWidth:" + getWidth());
                Log.d(str, "measurePopupwindow: windowHeight:" + i + ", windowWidth:" + i);
                StringBuilder sb = new StringBuilder("measurePopupwindow: 80dp: ");
                PaintView paintView = this.c;
                sb.append(TypedValue.applyDimension(1, 80.0f, paintView.getContext().getResources().getDisplayMetrics()));
                Log.d(str, sb.toString());
                Log.d(str, "measurePopupwindow: 732dp: " + TypedValue.applyDimension(1, 732.0f, paintView.getContext().getResources().getDisplayMetrics()));
            }
        }
        i2 = getContentView().getMeasuredHeight();
        setHeight(i2);
        String str = this.d;
        Log.d(str, "measurePopupwindow: popWindowHeight:" + getHeight() + ", popWindowWidth:" + getWidth());
        Log.d(str, "measurePopupwindow: windowHeight:" + i + ", windowWidth:" + i);
        StringBuilder sb = new StringBuilder("measurePopupwindow: 80dp: ");
        PaintView paintView = this.c;
        sb.append(TypedValue.applyDimension(1, 80.0f, paintView.getContext().getResources().getDisplayMetrics()));
        Log.d(str, sb.toString());
        Log.d(str, "measurePopupwindow: 732dp: " + TypedValue.applyDimension(1, 732.0f, paintView.getContext().getResources().getDisplayMetrics()));
    }

    public final void c(View view) {
        Intrinsics.checkNotNullParameter(view, "content");
        View contentView = getContentView();
        Intrinsics.checkNotNull(contentView, "null cannot be cast to non-null type android.widget.FrameLayout");
        ((FrameLayout) contentView).addView(view);
    }

    public final void d(View view, View view2, int i, boolean z, boolean z2, boolean z3) {
        int i2;
        int i3;
        float f;
        int i4;
        View view3;
        int i5;
        float f2;
        int i6;
        int i7;
        float f3;
        Intrinsics.checkNotNullParameter(view, "anchor");
        Intrinsics.checkNotNullParameter(view2, "toolkit");
        b(z, z2);
        if (z) {
            view.measure(0, 0);
            getContentView().measure(0, 0);
            int[] iArr = new int[2];
            view.getLocationInWindow(iArr);
            int[] iArr2 = new int[2];
            view2.getLocationInWindow(iArr2);
            Context context = this.f6648a;
            Activity a2 = cu.a(context);
            if (a2 != null) {
                i2 = cu.b(a2);
            } else {
                i2 = ((WindowManager) context.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getBounds().height();
            }
            if (a2 != null) {
                i3 = cu.c(a2);
            } else {
                i3 = ((WindowManager) context.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getBounds().width();
            }
            boolean z4 = TextUtilsCompat.getLayoutDirectionFromLocale(Locale.getDefault()) == 0;
            if (i3 < getContentView().getMeasuredWidth()) {
                float f4 = (float) i3;
                getContentView().setScaleX(f4 / ((float) getContentView().getMeasuredWidth()));
                getContentView().setScaleY(f4 / ((float) getContentView().getMeasuredWidth()));
            }
            float f5 = this.i;
            float f6 = this.n;
            int i8 = (int) (f5 - f6);
            float f7 = this.m;
            int i9 = (int) (f7 - f6);
            float f8 = this.k;
            int i10 = (int) (f8 - f6);
            StringBuilder sb = new StringBuilder("window size: ");
            sb.append(i3);
            sb.append(' ');
            sb.append(i2);
            sb.append(", limit: ");
            float f9 = this.h;
            sb.append(f9);
            sb.append(", ");
            float f10 = this.g;
            sb.append(f10);
            Log.d(this.d, sb.toString());
            if (this.u) {
                View findViewById = view2.findViewById(R$id.main_view);
                Intrinsics.checkNotNullExpressionValue(findViewById, "mainView");
                int[] iArr3 = new int[2];
                findViewById.getLocationInWindow(iArr3);
                float f11 = this.j;
                float f12 = this.o;
                float f13 = this.l;
                switch (i) {
                    case 0:
                        int measuredHeight = (((int) f13) / 2) + (((findViewById.getMeasuredHeight() / 2) + iArr3[1]) - iArr2[1]) + i9;
                        if (((float) (getContentView().getMeasuredHeight() + measuredHeight)) > ((float) view2.getMeasuredHeight()) - f12) {
                            i10 = (int) (f8 + f13 + ((float) i9));
                            measuredHeight = (((findViewById.getMeasuredHeight() / 2) + iArr3[1]) - iArr2[1]) - ((int) ((f13 / ((float) 2)) + f6));
                        }
                        if (z4) {
                            f2 = 0.0f;
                            this.r = 0.0f;
                        } else {
                            f2 = 0.0f;
                            i10 += getContentView().getMeasuredWidth() + (-view2.getMeasuredWidth());
                            this.r = 0.0f;
                        }
                        this.s = f2;
                        i5 = (-view2.getMeasuredHeight()) + measuredHeight;
                        view3 = view2;
                        i4 = i10;
                        break;
                    case 1:
                        int i11 = iArr[0] - iArr2[0];
                        if (z4) {
                            this.r = 0.0f;
                            i4 = i11;
                        } else {
                            i4 = view.getMeasuredWidth() + (-view2.getMeasuredWidth()) + i11;
                            this.r = (float) getContentView().getMeasuredWidth();
                        }
                        i5 = (-view2.getMeasuredHeight()) + (((findViewById.getMeasuredHeight() + iArr3[1]) - ((int) f11)) - iArr2[1]) + i8;
                        this.s = 0.0f;
                        view3 = view2;
                        break;
                    case 2:
                        int i12 = i3 - i10;
                        i6 = (i12 - iArr2[0]) - getContentView().getMeasuredWidth();
                        int measuredHeight2 = (((int) f13) / 2) + (((findViewById.getMeasuredHeight() / 2) + iArr3[1]) - iArr2[1]) + i9;
                        if (((float) (getContentView().getMeasuredHeight() + measuredHeight2)) > ((float) view2.getMeasuredHeight()) - f12) {
                            i6 = ((i12 - iArr2[0]) - ((int) (f7 + f13))) - getContentView().getMeasuredWidth();
                            measuredHeight2 = (((findViewById.getMeasuredHeight() / 2) + iArr3[1]) - iArr2[1]) - ((int) ((f13 / ((float) 2)) + f6));
                        }
                        if (z4) {
                            this.r = (float) getContentView().getMeasuredWidth();
                        } else {
                            int measuredWidth = getContentView().getMeasuredWidth();
                            this.r = (float) getContentView().getMeasuredWidth();
                            i6 = measuredWidth + (-view2.getMeasuredWidth()) + i6;
                        }
                        i5 = (-view2.getMeasuredHeight()) + measuredHeight2;
                        this.s = 0.0f;
                        i10 = i6;
                        view3 = view2;
                        i4 = i10;
                        break;
                    case 3:
                        int i13 = (iArr3[0] - ((int) f11)) - iArr2[0];
                        int i14 = iArr[1] - iArr2[1];
                        if (z4) {
                            i7 = i13 + i8;
                            i5 = (-view2.getMeasuredHeight()) + i14;
                            f3 = 0.0f;
                            this.s = 0.0f;
                        } else {
                            i7 = getContentView().getMeasuredWidth() + (-view2.getMeasuredWidth()) + i13 + i8;
                            int measuredWidth2 = (view.getMeasuredWidth() + ((-view2.getMeasuredHeight()) + i14)) - getContentView().getMeasuredHeight();
                            this.s = (float) getContentView().getMeasuredHeight();
                            i5 = measuredWidth2;
                            f3 = 0.0f;
                        }
                        this.r = f3;
                        i10 = i7;
                        view3 = view2;
                        i4 = i10;
                        break;
                    case 4:
                    default:
                        view3 = view2;
                        i5 = 0;
                        i4 = 0;
                        break;
                    case 5:
                        int i15 = (iArr3[0] + ((int) f11)) - iArr2[0];
                        int i16 = iArr[1] - iArr2[1];
                        if (z4) {
                            i7 = (i15 - getContentView().getMeasuredWidth()) - i8;
                            i5 = ((-view2.getMeasuredHeight()) + i16) - getContentView().getMeasuredHeight();
                            this.s = (float) getContentView().getMeasuredHeight();
                        } else {
                            int measuredHeight3 = ((-view2.getMeasuredHeight()) + i16) - view.getMeasuredHeight();
                            this.s = 0.0f;
                            i7 = ((-view2.getMeasuredWidth()) + i15) - i8;
                            i5 = measuredHeight3;
                        }
                        this.r = (float) getContentView().getMeasuredWidth();
                        i10 = i7;
                        view3 = view2;
                        i4 = i10;
                        break;
                    case 6:
                        int measuredHeight4 = (((((findViewById.getMeasuredHeight() / 2) + iArr3[1]) - iArr2[1]) - (((int) f13) / 2)) - i9) - getContentView().getMeasuredHeight();
                        if (((float) measuredHeight4) < f12) {
                            i10 = (int) (f8 + f13 + ((float) i9));
                            measuredHeight4 = ((((findViewById.getMeasuredHeight() / 2) + iArr3[1]) - iArr2[1]) + ((int) ((f13 / ((float) 2)) + f6))) - getContentView().getMeasuredHeight();
                        }
                        if (z4) {
                            this.r = 0.0f;
                        } else {
                            i10 += getContentView().getMeasuredWidth() + (-view2.getMeasuredWidth());
                            this.r = 0.0f;
                        }
                        i5 = (-view2.getMeasuredHeight()) + measuredHeight4;
                        this.s = (float) getContentView().getMeasuredHeight();
                        view3 = view2;
                        i4 = i10;
                        break;
                    case 7:
                        i7 = iArr[0] - iArr2[0];
                        if (z4) {
                            this.r = 0.0f;
                        } else {
                            i7 = view.getMeasuredWidth() + (-view2.getMeasuredWidth()) + i7;
                            this.r = (float) getContentView().getMeasuredWidth();
                        }
                        i5 = (((-view2.getMeasuredHeight()) + ((iArr3[1] + ((int) f11)) - iArr2[1])) - getContentView().getMeasuredHeight()) - i8;
                        this.s = (float) getContentView().getMeasuredHeight();
                        i10 = i7;
                        view3 = view2;
                        i4 = i10;
                        break;
                    case 8:
                        int i17 = i3 - i10;
                        i6 = (i17 - iArr2[0]) - getContentView().getMeasuredWidth();
                        int measuredHeight5 = (((((findViewById.getMeasuredHeight() / 2) + iArr3[1]) - iArr2[1]) - (((int) f13) / 2)) - i9) - getContentView().getMeasuredHeight();
                        if (((float) measuredHeight5) < f12) {
                            i6 = ((i17 - iArr2[0]) - ((int) (f7 + f13))) - getContentView().getMeasuredWidth();
                            measuredHeight5 = ((((findViewById.getMeasuredHeight() / 2) + iArr3[1]) - iArr2[1]) + ((int) ((f13 / ((float) 2)) + f6))) - getContentView().getMeasuredHeight();
                        }
                        if (z4) {
                            this.r = (float) getContentView().getMeasuredWidth();
                        } else {
                            i6 += getContentView().getMeasuredWidth() + (-view2.getMeasuredWidth());
                            this.r = (float) getContentView().getMeasuredWidth();
                        }
                        i5 = (-view2.getMeasuredHeight()) + measuredHeight5;
                        this.s = (float) getContentView().getMeasuredHeight();
                        i10 = i6;
                        view3 = view2;
                        i4 = i10;
                        break;
                }
                showAsDropDown(view3, i4, i5);
            } else {
                float f14 = (float) i3;
                int i18 = (f14 > f9 ? 1 : (f14 == f9 ? 0 : -1));
                PaintView paintView = this.t;
                if (i18 <= 0 && ((float) i2) <= f10) {
                    showAtLocation(paintView, 17, 0, 0);
                    if (this.b == 0) {
                        this.r = ((((float) view.getMeasuredWidth()) / 2.0f) + ((float) iArr[0])) - ((f14 / 2.0f) - (((float) getContentView().getMeasuredWidth()) / 2.0f));
                        this.s = (float) getContentView().getMeasuredHeight();
                    } else {
                        this.r = (float) getContentView().getMeasuredWidth();
                        this.s = (float) (iArr[1] - ((i2 / 2) - (getContentView().getMeasuredHeight() / 2)));
                    }
                } else if (i18 <= 0) {
                    if (this.b != 0) {
                        showAtLocation(paintView, 17, 0, 0);
                        this.r = (float) getContentView().getMeasuredWidth();
                        this.s = 0.0f;
                    } else if (z4) {
                        showAsDropDown(view2, (view2.getMeasuredWidth() / 2) - (getContentView().getMeasuredWidth() / 2), -(view2.getMeasuredHeight() + getContentView().getMeasuredHeight()));
                        this.r = 0.0f;
                        this.s = (float) getContentView().getMeasuredHeight();
                    } else {
                        showAsDropDown(view2, (getContentView().getMeasuredWidth() / 2) - (view2.getMeasuredWidth() / 2), -(view2.getMeasuredHeight() + getContentView().getMeasuredHeight()));
                        this.r = (float) getContentView().getMeasuredWidth();
                        this.s = (float) getContentView().getMeasuredHeight();
                    }
                } else if (((float) i2) <= f10) {
                    if (this.b == 0) {
                        showAtLocation(paintView, 17, 0, 0);
                        if (z4) {
                            f = 0.0f;
                        } else {
                            f = (float) getContentView().getMeasuredWidth();
                        }
                        this.r = f;
                        this.s = (float) getContentView().getMeasuredHeight();
                    } else {
                        showAsDropDown(view2, -(z4 ? getContentView().getMeasuredWidth() : view2.getMeasuredWidth()), -((getContentView().getMeasuredHeight() / 2) + (view2.getMeasuredHeight() / 2)));
                        this.r = (float) getContentView().getMeasuredWidth();
                        this.s = 0.0f;
                    }
                } else if (this.b != 0) {
                    showAsDropDown(view2, -(z4 ? getContentView().getMeasuredWidth() : view2.getMeasuredWidth()), -((view2.getMeasuredHeight() + iArr2[1]) - iArr[1]));
                    this.r = (float) getContentView().getMeasuredWidth();
                    this.s = 0.0f;
                } else if (z4) {
                    showAsDropDown(view2, iArr[0] - iArr2[0], -((int) (((float) (view2.getMeasuredHeight() + getContentView().getMeasuredHeight())) + f5)));
                    this.r = 0.0f;
                    this.s = (float) getContentView().getMeasuredHeight();
                } else {
                    showAsDropDown(view2, view.getMeasuredWidth() + ((iArr[0] - iArr2[0]) - view2.getMeasuredWidth()), -((int) (((float) (view2.getMeasuredHeight() + getContentView().getMeasuredHeight())) + f5)));
                    this.r = (float) getContentView().getMeasuredWidth();
                    this.s = (float) getContentView().getMeasuredHeight();
                }
            }
        } else {
            e(z3, view, view2);
        }
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.8f, 1.0f, 0.8f, 1.0f, 0, this.r, 0, this.s);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        long j = this.e;
        scaleAnimation.setDuration(j);
        Interpolator interpolator = this.p;
        scaleAnimation.setInterpolator(interpolator);
        alphaAnimation.setDuration(j);
        alphaAnimation.setInterpolator(interpolator);
        AnimationSet animationSet = new AnimationSet(false);
        animationSet.addAnimation(scaleAnimation);
        animationSet.addAnimation(alphaAnimation);
        getContentView().startAnimation(animationSet);
    }

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        if (!this.q) {
            ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.8f, 1.0f, 0.8f, 0, this.r, 0, this.s);
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            long j = this.e;
            scaleAnimation.setDuration(j);
            Interpolator interpolator = this.p;
            scaleAnimation.setInterpolator(interpolator);
            alphaAnimation.setDuration(j);
            alphaAnimation.setInterpolator(interpolator);
            alphaAnimation.setAnimationListener(this.x);
            AnimationSet animationSet = new AnimationSet(false);
            animationSet.addAnimation(scaleAnimation);
            animationSet.addAnimation(alphaAnimation);
            getContentView().startAnimation(animationSet);
            return;
        }
        a();
    }

    public final void e(boolean z, View view, View view2) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11 = 0;
        view.measure(0, 0);
        getContentView().measure(0, 0);
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int[] iArr2 = new int[2];
        view2.getLocationInWindow(iArr2);
        Context context = this.f6648a;
        Activity a2 = cu.a(context);
        if (a2 != null) {
            i = cu.b(a2);
        } else {
            i = ((WindowManager) context.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getBounds().height();
        }
        if (a2 != null) {
            i2 = cu.c(a2);
        } else {
            i2 = ((WindowManager) context.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getBounds().width();
        }
        boolean z2 = TextUtilsCompat.getLayoutDirectionFromLocale(Locale.getDefault()) == 0;
        if (i2 < getContentView().getMeasuredWidth()) {
            float f = (float) i2;
            getContentView().setScaleX(f / ((float) getContentView().getMeasuredWidth()));
            getContentView().setScaleY(f / ((float) getContentView().getMeasuredWidth()));
        }
        StringBuilder sb = new StringBuilder("window size: ");
        sb.append(i2);
        sb.append(' ');
        sb.append(i);
        sb.append(", limit: ");
        float f2 = this.h;
        sb.append(f2);
        sb.append(", ");
        sb.append(this.g);
        Log.d(this.d, sb.toString());
        int i12 = (int) (this.i - this.n);
        if (this.u) {
            View findViewById = view2.findViewById(R$id.main_view);
            Intrinsics.checkNotNullExpressionValue(findViewById, "mainView");
            int[] iArr3 = new int[2];
            findViewById.getLocationInWindow(iArr3);
            boolean z3 = findViewById.getRotation() == 0.0f;
            float f3 = this.j;
            if (z3) {
                int measuredWidth = (view.getMeasuredWidth() / 2) + (iArr[0] - iArr2[0]);
                if (z2) {
                    int measuredWidth2 = measuredWidth - (getContentView().getMeasuredWidth() / 2);
                    int i13 = iArr2[0];
                    int i14 = i13 + measuredWidth2;
                    if (i14 < 0) {
                        measuredWidth2 = -i13;
                    } else if (getContentView().getMeasuredWidth() + i14 > i2) {
                        measuredWidth2 = (i2 - getContentView().getMeasuredWidth()) - iArr2[0];
                    }
                    this.r = (float) (measuredWidth - measuredWidth2);
                    i11 = measuredWidth2;
                } else {
                    int measuredWidth3 = (getContentView().getMeasuredWidth() / 2) + (-view2.getMeasuredWidth()) + measuredWidth;
                    if (((view2.getMeasuredWidth() + iArr2[0]) + measuredWidth3) - getContentView().getMeasuredWidth() < 0) {
                        measuredWidth3 = (getContentView().getMeasuredWidth() - iArr2[0]) - view2.getMeasuredWidth();
                    } else {
                        if (view2.getMeasuredWidth() + iArr2[0] + measuredWidth3 > i2) {
                            measuredWidth3 = (i2 - iArr2[0]) - view2.getMeasuredWidth();
                        }
                    }
                    this.r = (float) ((view2.getMeasuredWidth() - measuredWidth) + measuredWidth3);
                    i11 = measuredWidth3;
                }
                if (findViewById.getY() > ((float) (view2.getMeasuredHeight() / 2))) {
                    int i15 = (iArr3[1] + ((int) f3)) - iArr2[1];
                    this.s = (float) getContentView().getMeasuredHeight();
                    i9 = (((-view2.getMeasuredHeight()) + i15) - getContentView().getMeasuredHeight()) - i12;
                } else {
                    i9 = (-view2.getMeasuredHeight()) + (((findViewById.getMeasuredHeight() + iArr3[1]) - ((int) f3)) - iArr2[1]) + i12;
                    this.s = 0.0f;
                }
                showAsDropDown(view2, i11, i9);
            } else {
                if (findViewById.getRotation() == 90.0f) {
                    int measuredWidth4 = (view.getMeasuredWidth() / 2) + (iArr[1] - iArr2[1]);
                    int measuredHeight = ((-view2.getMeasuredHeight()) + measuredWidth4) - (getContentView().getMeasuredHeight() / 2);
                    if (view2.getMeasuredHeight() + iArr2[1] + measuredHeight < 0) {
                        measuredHeight = (-iArr2[1]) - view2.getMeasuredHeight();
                    } else {
                        if (getContentView().getMeasuredHeight() + view2.getMeasuredHeight() + iArr2[1] + measuredHeight > i) {
                            measuredHeight = ((i - getContentView().getMeasuredWidth()) - iArr2[1]) - view2.getMeasuredHeight();
                        }
                    }
                    this.s = (float) ((measuredWidth4 - view2.getMeasuredHeight()) - measuredHeight);
                    int i16 = (iArr3[0] - ((int) f3)) - iArr2[0];
                    if (z2) {
                        i10 = i16 + i12;
                    } else {
                        i10 = getContentView().getMeasuredWidth() + (-view2.getMeasuredWidth()) + i16 + i12;
                    }
                    i11 = i10;
                    this.r = 0.0f;
                    showAsDropDown(view2, i11, measuredHeight);
                    i9 = measuredHeight;
                } else {
                    if (findViewById.getRotation() == -90.0f) {
                        int measuredWidth5 = (iArr[1] - iArr2[1]) - (view.getMeasuredWidth() / 2);
                        i9 = ((-view2.getMeasuredHeight()) + measuredWidth5) - (getContentView().getMeasuredHeight() / 2);
                        if (view2.getMeasuredHeight() + iArr2[1] + i9 < 0) {
                            i9 = (-iArr2[1]) - view2.getMeasuredHeight();
                        } else {
                            if (getContentView().getMeasuredHeight() + view2.getMeasuredHeight() + iArr2[1] + i9 > i) {
                                i9 = ((i - getContentView().getMeasuredWidth()) - iArr2[1]) - view2.getMeasuredHeight();
                            }
                        }
                        this.s = (float) ((measuredWidth5 - view2.getMeasuredHeight()) - i9);
                        int i17 = (iArr3[0] + ((int) f3)) - iArr2[0];
                        if (z2) {
                            i11 = (i17 - getContentView().getMeasuredWidth()) - i12;
                        } else {
                            i11 = ((-view2.getMeasuredWidth()) + i17) - i12;
                        }
                        this.r = (float) getContentView().getMeasuredWidth();
                        showAsDropDown(view2, i11, i9);
                    } else {
                        i9 = 0;
                    }
                }
            }
            this.v = i11;
            this.w = i9;
        } else if (this.b == 0) {
            if (((float) i2) > f2 || z) {
                if (z2) {
                    int measuredWidth6 = ((view.getMeasuredWidth() / 2) + (iArr[0] - iArr2[0])) - (getContentView().getMeasuredWidth() / 2);
                    int i18 = iArr2[0];
                    int i19 = i18 + measuredWidth6;
                    if (i19 < 0) {
                        measuredWidth6 = -i18;
                    } else if (getContentView().getMeasuredWidth() + i19 > i2) {
                        measuredWidth6 = (i2 - getContentView().getMeasuredWidth()) - iArr2[0];
                    }
                    this.r = (float) (((view.getMeasuredWidth() / 2) + (iArr[0] - iArr2[0])) - measuredWidth6);
                    i7 = measuredWidth6;
                } else {
                    i7 = (getContentView().getMeasuredWidth() / 2) + (((view.getMeasuredWidth() / 2) + (iArr[0] - iArr2[0])) - view2.getMeasuredWidth());
                    this.r = (float) (view2.getMeasuredWidth() - (((view.getMeasuredWidth() / 2) + (iArr[0] - iArr2[0])) - i7));
                }
                i6 = -(view2.getMeasuredHeight() + getContentView().getMeasuredHeight() + i12);
                showAsDropDown(view2, i7, i6);
                this.s = (float) getContentView().getMeasuredHeight();
            } else {
                i7 = (view2.getMeasuredWidth() / 2) - (getContentView().getMeasuredWidth() / 2);
                if (!z2) {
                    i7 = -i7;
                }
                i6 = -(view2.getMeasuredHeight() + getContentView().getMeasuredHeight() + i12);
                showAsDropDown(view2, i7, i6);
                if (z2) {
                    i8 = ((view.getMeasuredWidth() / 2) + (iArr[0] - iArr2[0])) - i7;
                } else {
                    i8 = getContentView().getMeasuredWidth();
                }
                this.r = (float) i8;
                this.s = (float) getContentView().getMeasuredHeight();
            }
            this.v = i7;
            this.w = i6;
        } else {
            if (z2) {
                i3 = getContentView().getMeasuredWidth();
            } else {
                i3 = view2.getMeasuredWidth();
            }
            int i20 = -i3;
            int measuredHeight2 = ((((view.getMeasuredHeight() / 2) + iArr[1]) - (getContentView().getMeasuredHeight() / 2)) - iArr2[1]) - view2.getMeasuredHeight();
            if (getContentView().getMeasuredHeight() + iArr2[1] + measuredHeight2 > 0) {
                i5 = -iArr2[1];
                i4 = getContentView().getMeasuredHeight();
            } else {
                if (iArr2[1] + measuredHeight2 < (-view2.getMeasuredHeight())) {
                    i5 = -iArr2[1];
                    i4 = view2.getMeasuredHeight();
                }
                showAsDropDown(view2, i20, measuredHeight2);
                this.r = (float) getContentView().getMeasuredWidth();
                this.s = (float) (((view.getMeasuredHeight() / 2) + iArr[1]) - (view2.getMeasuredHeight() + (iArr2[1] + measuredHeight2)));
                this.v = i20;
                this.w = measuredHeight2;
            }
            measuredHeight2 = i5 - i4;
            showAsDropDown(view2, i20, measuredHeight2);
            this.r = (float) getContentView().getMeasuredWidth();
            this.s = (float) (((view.getMeasuredHeight() / 2) + iArr[1]) - (view2.getMeasuredHeight() + (iArr2[1] + measuredHeight2)));
            this.v = i20;
            this.w = measuredHeight2;
        }
    }
}
