package com.oplus.aiunit.vision;

import androidx.lifecycle.Observer;
import com.oplus.gallery.addon.oshare.OShareServiceManager;
import com.oplus.gallery.business_lib.onetouchshare.OneTouchShareController;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.PhotoOneTouchShareSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class vhg implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ cla f11266a;
    public final /* synthetic */ PhotoOneTouchShareSection b;

    public /* synthetic */ vhg(aoj aoj, PhotoOneTouchShareSection photoOneTouchShareSection) {
        this.f11266a = aoj;
        this.b = photoOneTouchShareSection;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        cla cla = this.f11266a;
        Intrinsics.checkNotNullParameter(cla, "$sectionPage");
        PhotoOneTouchShareSection photoOneTouchShareSection = this.b;
        Intrinsics.checkNotNullParameter(photoOneTouchShareSection, "this$0");
        kg8.b("PhotoOneTouchShareSection", 3, "[supportedStateObserver] OneTouchShare isSupported = " + booleanValue);
        if (booleanValue) {
            PhotoFragment photoFragment = (PhotoFragment) cla.w1();
            OneTouchShareController oneTouchShareController = new OneTouchShareController(photoFragment.getActivity(), photoFragment, photoFragment.c2(), (OShareServiceManager) null, 24);
            photoOneTouchShareSection.d = oneTouchShareController;
            oneTouchShareController.d();
        }
    }
}
