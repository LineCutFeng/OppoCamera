package com.oplus.gallery.business_lib.ui.activity;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import androidx.appcompat.R;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.ape;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.p7b;
import com.oplus.aiunit.vision.tim;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.wm4;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.ui.activity.CommonWebActivity;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.supertext.ostatic.R$id;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CommonWebActivity.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/business_lib/ui/activity/CommonWebActivity;", "Lcom/oplus/gallery/basebiz/uikit/activity/BaseActivity;", "<init>", "()V", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class CommonWebActivity extends BaseActivity {
    public static final /* synthetic */ int C = 0;
    public WebView A;
    public tim B;

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        super.a(bVar);
        WebView webView = this.A;
        if (webView != null) {
            webView.loadUrl(p7b.g(getIntent(), "key_url"));
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, com.oplus.gallery.foundation.ui.systembar.ActivitySystemBarController.a
    public final hma i() {
        return new ape(this);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.base_activity_common_webview_layout);
        int d = p7b.d(0, getIntent(), "key_title");
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.toolbar);
        cOUIToolbar.setNavigationContentDescription(R.string.abc_action_bar_up_description);
        cOUIToolbar.setNavigationIcon(R$drawable.common_back_arrow_white_selector);
        cOUIToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.um4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i = CommonWebActivity.C;
                CommonWebActivity commonWebActivity = CommonWebActivity.this;
                Intrinsics.checkNotNullParameter(commonWebActivity, "this$0");
                commonWebActivity.a0();
            }
        });
        if (d > 0) {
            cOUIToolbar.setTitle(d);
        }
        WebView webView = (WebView) findViewById(com.oplus.gallery.basebiz.R$id.webView);
        webView.setBackgroundColor(0);
        webView.loadUrl(p7b.g(getIntent(), "key_url"));
        webView.getSettings().setAllowFileAccess(false);
        webView.getSettings().setAllowContentAccess(false);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.oplus.aiunit.vision.vm4
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
                int i5 = CommonWebActivity.C;
                CommonWebActivity commonWebActivity = CommonWebActivity.this;
                Intrinsics.checkNotNullParameter(commonWebActivity, "this$0");
                tim tim = commonWebActivity.B;
                if (tim != null) {
                    tim.a(i2);
                }
            }
        });
        if (d == 0) {
            webView.setWebChromeClient(new wm4(cOUIToolbar));
        }
        this.A = webView;
        View findViewById = findViewById(com.oplus.gallery.basebiz.R$id.appbar_layout);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.B = new tim(findViewById);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        WebView webView = this.A;
        if (webView != null) {
            webView.clearHistory();
            ViewParent parent = webView.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeView(webView);
            webView.destroy();
        }
        this.A = null;
    }
}
