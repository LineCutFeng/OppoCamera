package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.AiCompositionCapsuleView;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class f05 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3907a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ f05(int i, Object obj, Object obj2, Object obj3) {
        this.f3907a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        switch (this.f3907a) {
            case 0:
                String str = (String) this.c;
                ffj ffj = (ffj) this.d;
                ki2 ki2 = ((g05) this.b).f4355a;
                synchronized (ki2.f6326a) {
                    if (((Map) ki2.b).containsKey(str + ffj.f4115a)) {
                        if (((Map) ki2.b).get(str + ffj.f4115a) == ffj) {
                            ((Map) ki2.b).remove(str + ffj.f4115a);
                        }
                    }
                }
                return;
            default:
                lz2 lz2 = (lz2) this.b;
                AppUiResponder.b bVar = (AppUiResponder.b) this.c;
                AiCompositionCapsuleView aiCompositionCapsuleView = (AiCompositionCapsuleView) this.d;
                Intrinsics.checkNotNullParameter(lz2, "this$0");
                Intrinsics.checkNotNullParameter(bVar, "$config");
                Intrinsics.checkNotNullParameter(aiCompositionCapsuleView, "$it");
                ala<EditingFragment, EditingVM> ala = lz2.f6977a;
                Resources resources = ala.e().getResources();
                Context requireContext = ala.Y().requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                boolean k = ogj.k(requireContext);
                boolean t = kw6.t(bVar);
                if (k) {
                    i = resources.getDimensionPixelSize(R$dimen.photo_editor_ai_composition_capsule_view_bottom_margin_Large_screen);
                } else if (!t) {
                    i = resources.getDimensionPixelSize(R$dimen.photo_editor_ai_composition_capsule_view_bottom_margin_small_screen);
                } else {
                    i = resources.getDimensionPixelSize(R$dimen.photo_editor_ai_composition_capsule_view_bottom_margin_small_screen_landscape);
                }
                kg8.b("AiComposition.CapsuleStageView", 3, x8b.a("applyBelowImageViewRule,isLargeScreen:", k, " isLandScape:", t));
                if (k || t) {
                    i2 = (((RelativeLayout) ala.e().findViewById(R$id.default_preview_area)).getWidth() - aiCompositionCapsuleView.getWidth()) / 2;
                } else {
                    i2 = resources.getDimensionPixelSize(R$dimen.photo_editor_ai_composition_capsule_view_left_margin_small_screen);
                }
                ViewGroup.LayoutParams layoutParams = aiCompositionCapsuleView.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                } else {
                    marginLayoutParams = null;
                }
                if (marginLayoutParams != null) {
                    marginLayoutParams.bottomMargin = i;
                    marginLayoutParams.leftMargin = i2;
                    aiCompositionCapsuleView.setLayoutParams(marginLayoutParams);
                }
                aiCompositionCapsuleView.bringToFront();
                return;
        }
    }
}
