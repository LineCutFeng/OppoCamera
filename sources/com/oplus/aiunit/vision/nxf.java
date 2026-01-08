package com.oplus.aiunit.vision;

import android.view.View;
import androidx.core.os.BundleKt;
import com.coui.appcompat.snackbar.COUISnackBar;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.ui.section.liftandshift.PhotoLnSSection;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class nxf implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ cla f7826a;
    public final /* synthetic */ PhotoLnSSection b;

    public /* synthetic */ nxf(aoj aoj, PhotoLnSSection photoLnSSection) {
        this.f7826a = aoj;
        this.b = photoLnSSection;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = PhotoLnSSection.F;
        cla cla = this.f7826a;
        Intrinsics.checkNotNullParameter(cla, "$sectionPage");
        PhotoLnSSection photoLnSSection = this.b;
        Intrinsics.checkNotNullParameter(photoLnSSection, "this$0");
        PhotoMenuControlViewModel.v(((PhotoViewModel) cla.B0()).L(), R$id.action_lns_result_menu, false, BundleKt.bundleOf(TuplesKt.to("key_menu_unlock_screen", Boolean.TRUE)), 2);
        COUISnackBar cOUISnackBar = photoLnSSection.f;
        if (cOUISnackBar != null) {
            cOUISnackBar.dismiss();
        }
    }
}
