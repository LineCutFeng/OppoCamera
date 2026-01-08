package com.oplus.aiunit.vision;

import android.view.View;
import android.view.animation.PathInterpolator;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplus.gallery.photo_page.ui.section.castingsection.PhotoCastingDeviceListDialog;
import com.oplus.gallery.photoeditor.editingvvm.mosaic.MosaicSection;
import com.oplus.gallery.photoeditor.editingvvm.mosaic.data.a;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class e3f implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3526a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e3f(Object obj, int i) {
        this.f3526a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f3526a;
        Object obj = this.b;
        switch (i) {
            case 1:
                PhotoCastingDeviceListDialog photoCastingDeviceListDialog = (PhotoCastingDeviceListDialog) obj;
                PathInterpolator pathInterpolator = PhotoCastingDeviceListDialog.A;
                Intrinsics.checkNotNullParameter(photoCastingDeviceListDialog, "this$0");
                photoCastingDeviceListDialog.j();
                photoCastingDeviceListDialog.dismiss();
                return;
            default:
                MosaicSection mosaicSection = (MosaicSection) obj;
                COUIEaseInterpolator cOUIEaseInterpolator = MosaicSection.m0;
                Intrinsics.checkNotNullParameter(mosaicSection, "this$0");
                mosaicSection.M0(new a.d(!view.isSelected()), false);
                return;
        }
    }
}
