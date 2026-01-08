package com.heytap.cloudkit.libpay.coui.dialog;

import android.app.Dialog;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.appcompat.R;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.view.ViewCompat;
import com.heytap.cloudkit.libpay.R$color;
import com.heytap.cloudkit.libpay.R$id;
import com.heytap.cloudkit.libpay.R$style;
import com.heytap.cloudkit.libpay.R$styleable;
import com.oplus.aiunit.vision.lq3;
import com.oplus.aiunit.vision.nd3;

/* loaded from: classes6.dex */
public class CloudAlertDialogBuilder extends AlertDialog.Builder {

    /* renamed from: a  reason: collision with root package name */
    public AlertDialog f1515a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final a f;
    public int g;
    public int h;
    public int i;

    /* loaded from: classes6.dex */
    public static class b implements View.OnTouchListener {

        /* renamed from: a  reason: collision with root package name */
        public final Dialog f1517a;

        public b(AlertDialog alertDialog) {
            this.f1517a = alertDialog;
            ViewConfiguration.get(alertDialog.getContext()).getScaledWindowTouchSlop();
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            View findViewById = view.findViewById(R$id.parentPanel);
            Dialog dialog = this.f1517a;
            if (findViewById == null) {
                return dialog.onTouchEvent(motionEvent);
            }
            if (new RectF((float) (findViewById.getPaddingLeft() + findViewById.getLeft()), (float) (findViewById.getPaddingTop() + findViewById.getTop()), (float) (findViewById.getRight() - findViewById.getPaddingRight()), (float) (findViewById.getBottom() - findViewById.getPaddingBottom())).contains(motionEvent.getX(), motionEvent.getY())) {
                return false;
            }
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            if (motionEvent.getAction() == 1) {
                obtain.setAction(4);
            }
            view.performClick();
            boolean onTouchEvent = dialog.onTouchEvent(obtain);
            obtain.recycle();
            return onTouchEvent;
        }
    }

    public CloudAlertDialogBuilder(@NonNull Context context) {
        this(context, R$style.CloudAlertDialogBottomWarning);
    }

    public final void a(CharSequence charSequence) {
        super.setMessage(charSequence);
    }

    public final void b(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        super.setNegativeButton(charSequence, onClickListener);
        this.d = !TextUtils.isEmpty(charSequence);
    }

    public final void c(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        super.setPositiveButton(charSequence, onClickListener);
        this.c = !TextUtils.isEmpty(charSequence);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    @NonNull
    public final AlertDialog create() {
        int i = this.i;
        if (i > 0) {
            setView(i);
        }
        AlertDialog create = super.create();
        this.f1515a = create;
        create.setCanceledOnTouchOutside(this.e);
        this.f1515a.setCancelable(this.e);
        Window window = this.f1515a.getWindow();
        if (window != null) {
            e(window);
            window.getDecorView().setOnTouchListener(new b(this.f1515a));
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            window.setAttributes(attributes);
        }
        return this.f1515a;
    }

    public final void d(String str) {
        super.mo85setTitle(str);
    }

    public final void e(Window window) {
        boolean z = true;
        if (!this.b) {
            z = true ^ lq3.b(getContext());
        }
        if (z) {
            window.setGravity(17);
            window.setWindowAnimations(R$style.CloudAlertDialogCenterAnimation);
            return;
        }
        window.setGravity(80);
        window.setWindowAnimations(R$style.CloudAlertDialogBottomAnimation);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public final AlertDialog.Builder setMessage(CharSequence charSequence) {
        super.setMessage(charSequence);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public final /* bridge */ /* synthetic */ AlertDialog.Builder setNegativeButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        b(charSequence, onClickListener);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public final /* bridge */ /* synthetic */ AlertDialog.Builder setPositiveButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        c(charSequence, onClickListener);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setTitle */
    public final AlertDialog.Builder mo85setTitle(CharSequence charSequence) {
        super.mo85setTitle(charSequence);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public final AlertDialog show() {
        int i;
        int i2;
        AlertDialog show = super.show();
        AlertDialog alertDialog = this.f1515a;
        if (alertDialog != null) {
            Window window = alertDialog.getWindow();
            if (window != null) {
                window.getDecorView().addOnAttachStateChangeListener(new nd3(this));
            }
            CloudAlertDialogMaxLinearLayout cloudAlertDialogMaxLinearLayout = (CloudAlertDialogMaxLinearLayout) this.f1515a.findViewById(R$id.parentPanel);
            if (cloudAlertDialogMaxLinearLayout != null) {
                int i3 = this.g;
                if (i3 > 0) {
                    cloudAlertDialogMaxLinearLayout.setMaxWidth(i3);
                }
                int i4 = this.h;
                if (i4 > 0) {
                    cloudAlertDialogMaxLinearLayout.setMaxHeight(i4);
                }
            }
            View findViewById = this.f1515a.findViewById(R$id.scrollView);
            int i5 = 0;
            if (findViewById != null) {
                ViewCompat.setScrollIndicators(findViewById, 0, 3);
            }
            AlertDialog alertDialog2 = this.f1515a;
            View findViewById2 = alertDialog2.findViewById(R$id.alert_dialog_button_divider_2);
            if (findViewById2 != null) {
                if (!this.c || !this.d) {
                    i2 = 8;
                } else {
                    i2 = 0;
                }
                findViewById2.setVisibility(i2);
            }
            Button button = (Button) alertDialog2.findViewById(16908313);
            if (button != null) {
                button.setBackground(new RippleDrawable(AppCompatResources.getColorStateList(getContext(), R$color.cloudkit_text_ripple_bg_color), new ColorDrawable(0), new ShapeDrawable()));
                if (this.c) {
                    i = 0;
                } else {
                    i = 8;
                }
                button.setVisibility(i);
                ViewParent parent = button.getParent();
                if (parent instanceof View) {
                    ((View) parent).setVisibility(button.getVisibility());
                }
            }
            Button button2 = (Button) alertDialog2.findViewById(16908314);
            if (button2 != null) {
                button2.setBackground(new RippleDrawable(AppCompatResources.getColorStateList(getContext(), R$color.cloudkit_text_ripple_bg_color), new ColorDrawable(0), new ShapeDrawable()));
                if (!this.d) {
                    i5 = 8;
                }
                button2.setVisibility(i5);
                ViewParent parent2 = button2.getParent();
                if (parent2 instanceof View) {
                    ((View) parent2).setVisibility(button2.getVisibility());
                }
            }
        }
        return show;
    }

    public CloudAlertDialogBuilder(@NonNull Context context, int i) {
        super(new ContextThemeWrapper(context, i));
        this.b = false;
        this.e = true;
        this.f = new a();
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(null, R$styleable.CloudAlertDialogBuilder, R.attr.alertDialogStyle, i);
        this.g = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.CloudAlertDialogBuilder_contentMaxWidth, 0);
        this.h = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.CloudAlertDialogBuilder_contentMaxHeight, 0);
        this.i = obtainStyledAttributes.getResourceId(R$styleable.CloudAlertDialogBuilder_customContentLayout, 0);
        this.b = obtainStyledAttributes.getBoolean(R$styleable.CloudAlertDialogBuilder_isForceCenterStyleInLargeScreen, false);
        obtainStyledAttributes.recycle();
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public final AlertDialog.Builder setMessage(int i) {
        super.setMessage(i);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public final AlertDialog.Builder setNegativeButton(int i, DialogInterface.OnClickListener onClickListener) {
        b(getContext().getString(i), onClickListener);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public final AlertDialog.Builder setPositiveButton(int i, DialogInterface.OnClickListener onClickListener) {
        c(getContext().getString(i), onClickListener);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setTitle */
    public final AlertDialog.Builder mo84setTitle(int i) {
        super.mo84setTitle(i);
        return this;
    }

    /* loaded from: classes6.dex */
    public class a implements ComponentCallbacks {
        public a() {
        }

        @Override // android.content.ComponentCallbacks
        public final void onConfigurationChanged(@NonNull Configuration configuration) {
            CloudAlertDialogBuilder cloudAlertDialogBuilder = CloudAlertDialogBuilder.this;
            cloudAlertDialogBuilder.e(cloudAlertDialogBuilder.f1515a.getWindow());
        }

        @Override // android.content.ComponentCallbacks
        public final void onLowMemory() {
        }
    }
}
