package com.oplus.aiunit.vision;

import android.view.animation.PathInterpolator;
import androidx.lifecycle.Observer;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class nng implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ cla f7675a;

    public /* synthetic */ nng(aoj aoj) {
        this.f7675a = aoj;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        PathInterpolator pathInterpolator = PhotoPagerSection.X;
        cla cla = this.f7675a;
        Intrinsics.checkNotNullParameter(cla, "$sectionPage");
        Intrinsics.checkNotNullParameter((Unit) obj, "it");
        ((PhotoFragment) cla.w1()).N2();
    }
}
