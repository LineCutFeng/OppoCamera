package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.capsuleview.CapsuleStatus;
import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.capsuleview.view.CapsuleProgressView;
import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.capsuleview.view.CapsuleView;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.function.IOIterator;
import org.apache.commons.io.function.IOSupplier;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class b03 implements AsyncLayoutInflater.OnInflateFinishedListener, IOSupplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f2166a;

    public /* synthetic */ b03(Object obj) {
        this.f2166a = obj;
    }

    @Override // org.apache.commons.io.function.IOSupplier
    public final Object get() {
        return Boolean.valueOf(((IOIterator) this.f2166a).hasNext());
    }

    @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
    public final void onInflateFinished(View view, int i, ViewGroup viewGroup) {
        Resources resources;
        c03 c03 = (c03) this.f2166a;
        Intrinsics.checkNotNullParameter(c03, "this$0");
        Intrinsics.checkNotNullParameter(view, "inflatedView");
        CapsuleView capsuleView = (CapsuleView) view;
        c03.e = capsuleView;
        if (capsuleView != null) {
            capsuleView.setIsContainCapsuleBtn(c03.b);
        }
        CapsuleView capsuleView2 = c03.e;
        if (capsuleView2 != null) {
            capsuleView2.setOnCapsuleClickListener(c03.d);
        }
        ala<EditingFragment, EditingVM> ala = c03.f2605a;
        Context context = ala.Y().getContext();
        CapsuleProgressView capsuleProgressView = null;
        if (context != null) {
            resources = context.getResources();
        } else {
            resources = null;
        }
        if (resources != null) {
            Intrinsics.checkNotNull(resources);
            capsuleView.setLayoutParams(new RelativeLayout.LayoutParams(c03.h(), resources.getDimensionPixelSize(R$dimen.picture3d_editor_image_quality_enhance_progress_bar_height)));
            capsuleView.a(capsuleView.b);
            View findViewById = capsuleView.findViewById(R$id.capsule_btn_view);
            if (findViewById != null) {
                findViewById.setOnClickListener(new ss7(capsuleView, 3));
            } else {
                findViewById = null;
            }
            capsuleView.c = findViewById;
            capsuleView.d = (ViewGroup) capsuleView.findViewById(R$id.layout_capsule_progress);
            CapsuleProgressView capsuleProgressView2 = (CapsuleProgressView) capsuleView.findViewById(R$id.capsule_progress);
            if (capsuleProgressView2 != null) {
                capsuleProgressView2.setActionNextClickListener(new ts7(capsuleView, 5));
                capsuleProgressView = capsuleProgressView2;
            }
            capsuleView.e = capsuleProgressView;
            capsuleView.a(CapsuleStatus.STATUS_GONE);
            c03.c.a(capsuleView);
            View e = ala.e();
            d41 d41 = c03.h;
            e.removeCallbacks(d41);
            ala.e().postDelayed(d41, 100);
        }
    }
}
