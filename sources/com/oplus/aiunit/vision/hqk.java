package com.oplus.aiunit.vision;

import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.oplus.gallery.foundation.ui.R$attr;
import com.oplus.gallery.foundation.ui.UILog;
import com.oplus.gallery.foundation.ui.systembar.SystemBarController;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$style;

/* compiled from: SimpleEditTextDialog.java */
/* loaded from: classes10.dex */
public final class hqk {

    /* renamed from: a  reason: collision with root package name */
    public final Context f5182a;
    public final a b;
    public Dialog c;
    public TextView d;
    public View e;
    public Button f;
    public EditText g;
    public SystemBarController h;
    public ObjectAnimator i;
    public ObjectAnimator j;

    /* compiled from: SimpleEditTextDialog.java */
    /* loaded from: classes10.dex */
    public interface a {
        void a(String str);

        void e(String str);
    }

    public hqk(Context context, String str, InputFilter inputFilter, a aVar, boolean z) {
        WindowInsetsControllerCompat insetsController;
        this.f5182a = context;
        this.b = aVar;
        Dialog dialog = new Dialog(context, R$style.picture3d_Theme_EditorText_Dialog);
        this.c = dialog;
        Window window = dialog.getWindow();
        if (window != null) {
            View findViewById = this.c.findViewById(context.getResources().getIdentifier("android:id/titleDivider", null, null));
            if (findViewById != null) {
                findViewById.setBackgroundColor(0);
            }
            SystemBarController systemBarController = new SystemBarController(window);
            this.h = systemBarController;
            SystemBarController.Impl impl = systemBarController.b;
            SystemBarController systemBarController2 = SystemBarController.this;
            qol.a(impl, systemBarController2.f14020a, "setNaviBarAppearance");
            Window window2 = systemBarController2.f14020a;
            if (!(window2 == null || (insetsController = WindowCompat.getInsetsController(window2, window2.getDecorView())) == null || !insetsController.isAppearanceLightNavigationBars())) {
                UILog.b(systemBarController2.c, "setNaviBarAppearance: isLight=false");
                insetsController.setAppearanceLightNavigationBars(false);
            }
            this.h.t();
            window.setSoftInputMode(21);
            window.setLayout(-1, -2);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 80;
            attributes.width = -1;
            attributes.height = -1;
            window.setAttributes(attributes);
            this.c.setContentView(LayoutInflater.from(context).inflate(R$layout.picture3d_editor_text_edit_control_bar, (ViewGroup) null));
            this.g = (EditText) this.c.findViewById(R$id.editor_edit_text);
            if (!TextUtils.isEmpty(str)) {
                this.g.setText(str);
            }
            this.g.setFocusable(true);
            this.g.setFocusableInTouchMode(true);
            this.g.requestFocus();
            this.g.selectAll();
            if (inputFilter != null) {
                jyl.a(this.g, inputFilter);
            }
            this.e = this.c.findViewById(R$id.text_preview_container);
            Button button = (Button) this.c.findViewById(R$id.editor_edit_text_submit);
            this.f = button;
            button.setForceDarkAllowed(false);
            this.f.setOnClickListener(new eqk(this));
            this.f.setEnabled(!TextUtils.isEmpty(this.g.getText().toString()));
            this.g.addTextChangedListener(new fqk(this));
            TextView textView = (TextView) this.c.findViewById(R$id.text_preview);
            this.d = textView;
            textView.setOnClickListener(new cql(this, 1));
            this.d.addOnLayoutChangeListener(new cqk());
            if (z) {
                this.g.setTextColor(COUIContextUtil.getAttrColor(context, R$attr.gColorPrimaryNeutral));
                this.g.setHintTextColor(COUIContextUtil.getAttrColor(context, R$attr.gColorSecondNeutral));
                ((RelativeLayout) this.c.findViewById(R$id.edit_text_container)).setBackgroundResource(R$drawable.picture_video_editor_subtile_only_dark_bg);
                this.f.setBackgroundResource(R$drawable.picture3d_ic_input_text_btn_finish_white_only_dark_selector);
            }
            this.c.setOnDismissListener(new dqk(this));
            this.c.setCanceledOnTouchOutside(true);
        }
    }

    public final void a() {
        boolean z;
        Context context;
        InputMethodManager inputMethodManager;
        Dialog dialog = this.c;
        if (dialog != null && dialog.isShowing()) {
            nd6.c(this.i);
            nd6.c(this.j);
            ObjectAnimator a2 = nd6.a(this.e, false, 150, vx0.f11449a, 0);
            this.j = a2;
            if (a2 != null) {
                a2.start();
                this.j.addListener(new gqk(this));
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                this.c.dismiss();
            }
            if (this.g != null && (context = this.f5182a) != null && (inputMethodManager = (InputMethodManager) context.getSystemService("input_method")) != null) {
                inputMethodManager.hideSoftInputFromWindow(this.g.getWindowToken(), 0);
            }
        }
    }
}
