package com.oplus.gallery.photo_page.ui.section.castingsection;

import android.app.Activity;
import android.view.animation.PathInterpolator;
import com.oplus.aiunit.vision.smb;
import com.oplus.gallery.photo_page.ui.section.castingsection.PhotoCastingDeviceListDialog;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoCastingDeviceListDialog.kt */
/* loaded from: classes9.dex */
public final class a extends smb {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoCastingDeviceListDialog f14349a;

    public a(PhotoCastingDeviceListDialog photoCastingDeviceListDialog) {
        this.f14349a = photoCastingDeviceListDialog;
    }

    @Override // com.oplus.aiunit.vision.smb, com.oplus.aiunit.vision.nt.a
    public final void a(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(activity, "activity");
        PathInterpolator pathInterpolator = PhotoCastingDeviceListDialog.A;
        this.f14349a.j();
    }

    @Override // com.oplus.aiunit.vision.smb, com.oplus.aiunit.vision.nt.a
    public final void c(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(activity, "activity");
        PhotoCastingDeviceListDialog.a aVar = PhotoCastingDeviceListDialog.a.ON_RESUME;
        PathInterpolator pathInterpolator = PhotoCastingDeviceListDialog.A;
        this.f14349a.i(aVar);
    }
}
