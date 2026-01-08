package com.oplus.aiunit.vision;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.coui.appcompat.progressbar.COUILoadingView;
import com.oplus.gallery.questionnaire.QuestionnaireActivity;
import com.oplus.gallery.questionnaire.R$id;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QuestionnaireActivity.kt */
/* loaded from: classes10.dex */
public final class wbi extends WebChromeClient {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ QuestionnaireActivity f11636a;

    public wbi(QuestionnaireActivity questionnaireActivity) {
        this.f11636a = questionnaireActivity;
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        super.onProgressChanged(webView, i);
        int i2 = lzb.f6985a;
        lzb.a("QuestionnaireH5Activity", "onProgressChanged " + i);
        if (i == 100) {
            QuestionnaireActivity questionnaireActivity = this.f11636a;
            if (!questionnaireActivity.d) {
                questionnaireActivity.d = true;
                View findViewById = questionnaireActivity.findViewById(R$id.loading_view);
                Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
                COUILoadingView cOUILoadingView = (COUILoadingView) findViewById;
                WebView webView2 = null;
                if (cOUILoadingView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("loadingView");
                    cOUILoadingView = null;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cOUILoadingView, "alpha", 1.0f, 0.0f);
                ofFloat.setDuration(100L);
                ofFloat.setInterpolator(new LinearInterpolator());
                ofFloat.addListener(new ubi(cOUILoadingView));
                ofFloat.start();
                WebView webView3 = questionnaireActivity.f15338a;
                if (webView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("webView");
                } else {
                    webView2 = webView3;
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(webView2, "alpha", 0.0f, 1.0f);
                ofFloat2.setDuration(100L);
                ofFloat2.setInterpolator(new LinearInterpolator());
                ofFloat2.addListener(new vbi(webView2));
                ofFloat2.start();
            }
        }
    }
}
