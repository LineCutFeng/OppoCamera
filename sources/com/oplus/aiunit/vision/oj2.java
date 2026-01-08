package com.oplus.aiunit.vision;

import android.view.ViewGroup;
import android.widget.TextView;
import com.coui.appcompat.button.COUIButton;
import com.oplus.aiunit.vision.fm1;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.ui.AiCompositionRatioView;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.ui.CommonRuleLottieView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class oj2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8080a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ oj2(int i, Object obj, Object obj2, Object obj3) {
        this.f8080a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f8080a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i) {
            case 0:
                COUIButton.a((COUIButton) obj3, (CharSequence) obj2, (TextView.BufferType) obj);
                return;
            case 1:
                fm1 fm1 = (fm1) obj3;
                int i2 = fm1.w;
                Intrinsics.checkNotNullParameter(fm1, "this$0");
                jm1.a(fm1.d(), new fm1.h((List) obj2, fm1, (List) obj));
                return;
            default:
                dz4 dz4 = (dz4) obj3;
                ViewGroup viewGroup = (ViewGroup) obj2;
                AppUiResponder.b bVar = (AppUiResponder.b) obj;
                Intrinsics.checkNotNullParameter(dz4, "this$0");
                Intrinsics.checkNotNullParameter(viewGroup, "$container");
                Intrinsics.checkNotNullParameter(bVar, "$appUiConfig");
                dz4.j(viewGroup, bVar);
                dz4.c(false);
                CommonRuleLottieView commonRuleLottieView = dz4.j;
                if (commonRuleLottieView != null) {
                    commonRuleLottieView.d();
                }
                AiCompositionRatioView aiCompositionRatioView = dz4.l;
                if (aiCompositionRatioView != null) {
                    aiCompositionRatioView.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
