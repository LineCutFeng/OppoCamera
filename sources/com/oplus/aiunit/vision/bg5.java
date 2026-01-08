package com.oplus.aiunit.vision;

import android.util.Size;
import android.view.View;
import com.oplus.gallery.photo_page.ui.section.details.transition.controller.DetailsTransitionController;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: View.kt */
@SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnNextLayout$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 DetailsTransitionController.kt\ncom/oplus/gallery/photo_page/ui/section/details/transition/controller/DetailsTransitionController\n*L\n1#1,432:1\n72#2:433\n73#2:440\n201#3,6:434\n*E\n"})
/* loaded from: classes9.dex */
public final class bg5 implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DetailsTransitionController f2352a;

    public bg5(DetailsTransitionController detailsTransitionController) {
        this.f2352a = detailsTransitionController;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        view.removeOnLayoutChangeListener(this);
        Size size = new Size(view.getWidth(), view.getHeight());
        DetailsTransitionController detailsTransitionController = this.f2352a;
        DetailsTransitionController.d(detailsTransitionController, size);
        detailsTransitionController.e = true;
        Runnable runnable = detailsTransitionController.f;
        if (runnable != null) {
            runnable.run();
        }
        detailsTransitionController.f = null;
    }
}
