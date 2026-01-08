package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import com.customer.feedback.sdk.R;
import com.customer.feedback.sdk.feedbacka;
import com.customer.feedback.sdk.util.LogUtil;
import com.videoeditor.requestconverter.BuildConfig;

/* loaded from: classes4.dex */
public final class leo extends Dialog {

    /* renamed from: a  reason: collision with root package name */
    public Bundle f6734a;
    public c b;
    public b c;
    public a d;
    public LinearLayout e;
    public TextView f;
    public TextView g;
    public TextView h;
    public TextView i;
    public View j;
    public final Context k;
    public OnBackInvokedCallback l;

    /* loaded from: classes4.dex */
    public interface a {
        void feedbacka();
    }

    /* loaded from: classes4.dex */
    public interface b {
        void feedbacka();
    }

    /* loaded from: classes4.dex */
    public interface c {
        void feedbacka();
    }

    public leo(@NonNull Context context) {
        super(context);
        this.k = context;
    }

    public final void a() {
        LogUtil.d("FeedbackDialog", "backEvent: listener=" + this.d);
        a aVar = this.d;
        if (aVar != null) {
            aVar.feedbacka();
        }
    }

    public final void b(Activity activity) {
        int i;
        Window window = getWindow();
        if (activity != null && window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            int width = activity.getWindow().getWindowManager().getDefaultDisplay().getWidth();
            if (((int) ((((float) width) / getContext().getResources().getDisplayMetrics().density) + 0.5f)) >= 640) {
                Context context = getContext();
                if (context == null) {
                    i = 0;
                } else {
                    i = (int) ((context.getResources().getDisplayMetrics().density * 392.0f) + 0.5f);
                }
                attributes.width = i;
            } else {
                attributes.width = width;
            }
            attributes.y = (-seo.i(activity)) / 2;
            window.setAttributes(attributes);
            window.setDimAmount(0.2f);
        }
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    public final void c(boolean z) {
        int i;
        Context context = this.k;
        Resources resources = context.getResources();
        int color = resources.getColor(R.color.feedback_text_primary_color_dark);
        int color2 = getContext().getResources().getColor(R.color.feedback_text_primary_color_light);
        Context context2 = feedbacka.f1359feedbackf;
        char c2 = 65535;
        if (!seo.j() || feedbacka.feedbacky == -1) {
            LogUtil.d("FeedbackHelper", "in LightMode, use themeColor: " + feedbacka.feedbackx);
            i = feedbacka.feedbackx;
        } else {
            LogUtil.d("FeedbackHelper", "in NightMode, use DarkThemeColor: " + feedbacka.feedbacky);
            i = feedbacka.feedbacky;
        }
        if (i == -1) {
            Resources resources2 = context.getResources();
            String lowerCase = Build.BRAND.toLowerCase();
            LogUtil.d("FbUtils", "getBrandTextColor band");
            lowerCase.getClass();
            switch (lowerCase.hashCode()) {
                case -1320380160:
                    if (lowerCase.equals("oneplus")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case -934971466:
                    if (lowerCase.equals("realme")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case 3418016:
                    if (lowerCase.equals(BuildConfig.FLAVOR)) {
                        c2 = 2;
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                    i = resources2.getColor(R.color.theme_color_oneplus);
                    break;
                case 1:
                    i = resources2.getColor(R.color.theme_color_realme);
                    break;
                case 2:
                    i = resources2.getColor(R.color.theme_color_oppo);
                    break;
                default:
                    i = ViewCompat.MEASURED_STATE_MASK;
                    break;
            }
        }
        this.i.setTextColor(i);
        this.h.setTextColor(i);
        if (z) {
            LinearLayout linearLayout = this.e;
            Drawable drawable = getContext().getDrawable(R.drawable.fb_dialog_builder_bg_night);
            Drawable background = linearLayout.getBackground();
            if (!(background == null || drawable == background)) {
                try {
                    linearLayout.getBackground().setCallback(null);
                } catch (Exception unused) {
                    LogUtil.e("FbUtils", "FeedbackDialogFragment bg drawable Exception");
                }
            }
            linearLayout.setBackground(drawable);
            this.f.setTextColor(color);
            this.g.setTextColor(color);
            this.j.setBackgroundColor(resources.getColor(R.color.feedback_dialog_separator_line_night));
            return;
        }
        LinearLayout linearLayout2 = this.e;
        Drawable drawable2 = getContext().getDrawable(R.drawable.fb_dialog_builder_bg_light);
        Drawable background2 = linearLayout2.getBackground();
        if (!(background2 == null || drawable2 == background2)) {
            try {
                linearLayout2.getBackground().setCallback(null);
            } catch (Exception unused2) {
                LogUtil.e("FbUtils", "FeedbackDialogFragment bg drawable Exception");
            }
        }
        linearLayout2.setBackground(drawable2);
        this.f.setTextColor(color2);
        this.g.setTextColor(color2);
        this.j.setBackgroundColor(resources.getColor(R.color.feedback_dialog_separator_line_light));
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x007b  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00a1  */
    @Override // android.app.Dialog
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onCreate(android.os.Bundle r8) {
        /*
        // Method dump skipped, instructions count: 437
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.leo.onCreate(android.os.Bundle):void");
    }
}
