package com.heytap.cloudkit.libpay.coui.panel;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatDialog;
import com.heytap.cloudkit.libpay.R$id;
import com.heytap.cloudkit.libpay.R$layout;
import com.heytap.cloudkit.libpay.R$style;
import com.oplus.aiunit.vision.cf3;
import com.oplus.aiunit.vision.lq3;
import com.oplus.aiunit.vision.sd3;
import com.oplus.aiunit.vision.td3;

/* loaded from: classes6.dex */
public class CloudBottomSheetDialog extends AppCompatDialog {
    public static final /* synthetic */ int d = 0;

    /* renamed from: a  reason: collision with root package name */
    public boolean f1519a = true;
    public boolean b = true;
    public CloudPanelPercentFrameLayout c;

    public CloudBottomSheetDialog(Context context) {
        super(context, R$style.CloudAlertDialogBuildTheme);
        supportRequestWindowFeature(1);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, androidx.activity.ComponentDialog, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        int i;
        int i2;
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility() | 1024;
            window.setStatusBarColor(0);
            window.addFlags(Integer.MIN_VALUE);
            if (cf3.a(getContext())) {
                i = systemUiVisibility & -8193 & -17;
            } else {
                i = systemUiVisibility | 256;
            }
            decorView.setSystemUiVisibility(i);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                if (!lq3.b(getContext())) {
                    i2 = R$style.CloudAlertDialogCenterAnimation;
                } else {
                    i2 = R$style.CloudAlertDialogBottomAnimation;
                }
                attributes.windowAnimations = i2;
                window.setAttributes(attributes);
            }
            window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() | 512);
            window.setNavigationBarContrastEnforced(false);
            window.setNavigationBarColor(0);
        }
    }

    @Override // android.app.Dialog
    public final void setCancelable(boolean z) {
        this.f1519a = z;
        super.setCancelable(z);
    }

    @Override // android.app.Dialog
    public final void setCanceledOnTouchOutside(boolean z) {
        if (z && !this.f1519a) {
            this.f1519a = true;
        }
        this.b = z;
        super.setCanceledOnTouchOutside(z);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, androidx.activity.ComponentDialog, android.app.Dialog
    public final void setContentView(int i) {
        setContentView(LayoutInflater.from(getContext()).inflate(i, (ViewGroup) null));
    }

    @Override // androidx.appcompat.app.AppCompatDialog, androidx.activity.ComponentDialog, android.app.Dialog
    public final void setContentView(View view) {
        setContentView(view, new ViewGroup.LayoutParams(-1, -2));
    }

    @Override // androidx.appcompat.app.AppCompatDialog, androidx.activity.ComponentDialog, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        View inflate = LayoutInflater.from(getContext()).inflate(R$layout.cloudkit_design_bottom_sheet_dialog, (ViewGroup) null);
        inflate.findViewById(R$id.panel_dialog_outside).setOnClickListener(new sd3(this, 0));
        CloudPanelPercentFrameLayout cloudPanelPercentFrameLayout = (CloudPanelPercentFrameLayout) inflate.findViewById(R$id.panel_dialog_design_bottom_sheet);
        this.c = cloudPanelPercentFrameLayout;
        cloudPanelPercentFrameLayout.setOnTouchListener(new td3(0));
        this.c.addView(view);
        super.setContentView(inflate, layoutParams);
    }
}
