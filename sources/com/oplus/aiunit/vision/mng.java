package com.oplus.aiunit.vision;

import android.view.animation.PathInterpolator;
import androidx.lifecycle.Observer;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class mng implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoPagerSection f7249a;

    public /* synthetic */ mng(PhotoPagerSection photoPagerSection) {
        this.f7249a = photoPagerSection;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        asf asf;
        ij5 ij5 = (ij5) obj;
        PathInterpolator pathInterpolator = PhotoPagerSection.X;
        PhotoPagerSection photoPagerSection = this.f7249a;
        Intrinsics.checkNotNullParameter(photoPagerSection, "this$0");
        if (ij5 != null && (asf = ij5.b) != null) {
            qi8.c(wng.INSTANCE, new xng(photoPagerSection, asf));
        }
    }
}
