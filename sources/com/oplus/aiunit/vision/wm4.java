package com.oplus.aiunit.vision;

import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.coui.appcompat.toolbar.COUIToolbar;

/* compiled from: CommonWebActivity.kt */
/* loaded from: classes8.dex */
public final class wm4 extends WebChromeClient {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ COUIToolbar f11759a;

    public wm4(COUIToolbar cOUIToolbar) {
        this.f11759a = cOUIToolbar;
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTitle(WebView webView, String str) {
        super.onReceivedTitle(webView, str);
        this.f11759a.setTitle(str);
    }
}
