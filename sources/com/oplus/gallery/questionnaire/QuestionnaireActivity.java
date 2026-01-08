package com.oplus.gallery.questionnaire;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.webkit.WebSettingsCompat;
import androidx.webkit.WebViewFeature;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.panel.COUIPanelMultiWindowUtils;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.coui.appcompat.version.COUIVersionUtil;
import com.google.android.material.appbar.AppBarLayout;
import com.oplus.aiunit.vision.u09;
import com.oplus.aiunit.vision.wbi;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QuestionnaireActivity.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/questionnaire/QuestionnaireActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "questionnaire_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class QuestionnaireActivity extends AppCompatActivity {

    /* renamed from: a  reason: collision with root package name */
    public WebView f15338a;
    public String b;
    public Integer c;
    public boolean d;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String str;
        Integer num;
        int i;
        super.onCreate(bundle);
        setContentView(R$layout.questionnaire_activity);
        Intrinsics.checkNotNullParameter(this, "context");
        ((AppBarLayout) findViewById(R$id.appbar)).setPadding(0, getResources().getDimensionPixelOffset(R$dimen.tab_searchview_margin_top) + COUIPanelMultiWindowUtils.getStatusBarHeight(this), 0, 0);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.toolbar);
        cOUIToolbar.getTitleMarginTop();
        setSupportActionBar(cOUIToolbar);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setDisplayHomeAsUpEnabled(true);
        }
        View findViewById = findViewById(R$id.webView);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.f15338a = (WebView) findViewById;
        Bundle extras = getIntent().getExtras();
        WebView webView = null;
        if (extras != null) {
            str = extras.getString(MapBundleKey.MapObjKey.OBJ_URL);
        } else {
            str = null;
        }
        this.b = str;
        Bundle extras2 = getIntent().getExtras();
        if (extras2 != null) {
            num = Integer.valueOf(extras2.getInt("id"));
        } else {
            num = null;
        }
        this.c = num;
        WebView webView2 = this.f15338a;
        if (webView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
            webView2 = null;
        }
        WebSettings settings = webView2.getSettings();
        Intrinsics.checkNotNullExpressionValue(settings, "getSettings(...)");
        settings.setJavaScriptEnabled(true);
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(true);
        settings.setDomStorageEnabled(true);
        WebView webView3 = this.f15338a;
        if (webView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
            webView3 = null;
        }
        webView3.setWebChromeClient(new wbi(this));
        WebView webView4 = this.f15338a;
        if (webView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
            webView4 = null;
        }
        webView4.addJavascriptInterface(new u09(this, this.c), "nativeApiBridge");
        if ((getResources().getConfiguration().uiMode & 48) == 32) {
            if (WebViewFeature.isFeatureSupported(WebViewFeature.FORCE_DARK)) {
                WebView webView5 = this.f15338a;
                if (webView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("webView");
                    webView5 = null;
                }
                WebSettingsCompat.setForceDark(webView5.getSettings(), 2);
            }
            if (WebViewFeature.isFeatureSupported(WebViewFeature.FORCE_DARK_STRATEGY)) {
                WebView webView6 = this.f15338a;
                if (webView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("webView");
                    webView6 = null;
                }
                WebSettingsCompat.setForceDarkStrategy(webView6.getSettings(), 2);
            }
        }
        String str2 = this.b;
        if (str2 != null) {
            WebView webView7 = this.f15338a;
            if (webView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webView");
            } else {
                webView = webView7;
            }
            webView.loadUrl(str2);
        }
        Intrinsics.checkNotNullParameter(this, "activity");
        Window window = getWindow();
        View decorView = getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        decorView.setSystemUiVisibility(1024);
        window.setStatusBarColor(0);
        int systemUiVisibility = decorView.getSystemUiVisibility();
        int oSVersionCode = COUIVersionUtil.getOSVersionCode();
        boolean z = getResources().getBoolean(R$bool.is_status_white);
        if (oSVersionCode >= 6 || oSVersionCode == 0) {
            window.addFlags(Integer.MIN_VALUE);
            if (COUIDarkModeUtil.isNightMode(this)) {
                i = systemUiVisibility & -8193 & -17;
            } else if (!z) {
                i = systemUiVisibility | 8192;
            } else {
                i = systemUiVisibility | 256;
            }
            decorView.setSystemUiVisibility(i);
        }
        COUIThemeOverlay.getInstance().applyThemeOverlays(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        WebView webView = this.f15338a;
        if (webView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
            webView = null;
        }
        webView.destroy();
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, MapController.ITEM_LAYER_TAG);
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        finish();
        return true;
    }
}
