package com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing;

import android.graphics.RectF;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.a;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.ui.AiCompositionLineView;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.ui.AiCompositionRatioView;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.ui.CommonRuleLottieView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProcessingUIController.kt */
/* loaded from: classes10.dex */
public final class c extends a.AbstractC0912a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b f14726a;

    public c(b bVar) {
        this.f14726a = bVar;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.a.b
    public final void a(float f, float f2, RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "displayRect");
        b bVar = this.f14726a;
        AiCompositionLineView aiCompositionLineView = bVar.c;
        if (aiCompositionLineView != null) {
            Intrinsics.checkNotNullParameter(rectF, "rect");
            RectF rectF2 = aiCompositionLineView.m;
            boolean z = !Intrinsics.areEqual(rectF2, rectF);
            aiCompositionLineView.s = f2;
            aiCompositionLineView.r = f;
            if (z) {
                rectF2.set(rectF);
                aiCompositionLineView.postInvalidate();
            }
        }
        CommonRuleLottieView commonRuleLottieView = bVar.d;
        if (commonRuleLottieView != null) {
            commonRuleLottieView.f(f, f2, rectF);
        }
        AiCompositionRatioView aiCompositionRatioView = bVar.g;
        if (aiCompositionRatioView != null) {
            aiCompositionRatioView.d(rectF);
        }
    }
}
