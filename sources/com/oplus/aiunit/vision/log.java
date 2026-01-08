package com.oplus.aiunit.vision;

import android.os.IBinder;
import android.view.Display;
import android.view.animation.PathInterpolator;
import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.ui.section.photopagersection.z;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final /* synthetic */ class log extends FunctionReferenceImpl implements Function1<z, Boolean> {
    public log(Object obj) {
        super(1, obj, PhotoPagerSection.class, "handleSlideDownEventForIntegrationUITransition", "handleSlideDownEventForIntegrationUITransition(Lcom/oplus/gallery/photo_page/ui/section/photopagersection/SlideDownEvent;)Z", 0);
    }

    public final Boolean invoke(z zVar) {
        IBinder iBinder;
        Intrinsics.checkNotNullParameter(zVar, "p0");
        PhotoPagerSection photoPagerSection = (PhotoPagerSection) this.receiver;
        PathInterpolator pathInterpolator = PhotoPagerSection.X;
        PhotoInputArgumentsViewModel.c value = photoPagerSection.D().J().n.getValue();
        boolean z = false;
        r1 = 0;
        int i = 0;
        if (value == null || (iBinder = value.m) == null) {
            kg8.u("PhotoPagerSection", null, dog.INSTANCE, 2);
        } else {
            boolean z2 = photoPagerSection.G;
            if (!(zVar instanceof z.c)) {
                if (zVar instanceof z.a) {
                    kg8.z("PhotoPagerSection", null, aog.INSTANCE);
                    photoPagerSection.D().S().E(klg.j);
                    photoPagerSection.p0("SlideDownBegin");
                    FragmentActivity activity = ((PhotoFragment) photoPagerSection.f13946a.w1()).getActivity();
                    if (activity != null) {
                        Intrinsics.checkNotNullParameter(activity, "<this>");
                        Display display = activity.getDisplay();
                        if (display != null) {
                            i = display.getDisplayId();
                        }
                    }
                    photoPagerSection.D().S().getClass();
                    z = PhotoPageManagementViewModel.O(iBinder, i);
                    kg8.i("PhotoPagerSection", new bog(z), 2);
                    photoPagerSection.G = z;
                    if (z) {
                        PhotoPageManagementViewModel.n(photoPagerSection.D().S(), true, null, 6);
                    }
                } else if (zVar instanceof z.b) {
                    kg8.z("PhotoPagerSection", null, cog.INSTANCE);
                    photoPagerSection.G = false;
                }
            }
            z = z2;
        }
        return Boolean.valueOf(z);
    }
}
