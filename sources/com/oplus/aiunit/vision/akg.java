package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.k;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageManagementViewModel.kt */
/* loaded from: classes8.dex */
public final class akg extends Lambda implements Function1<Bundle, Bundle> {
    final /* synthetic */ PhotoPageManagementViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public akg(PhotoPageManagementViewModel photoPageManagementViewModel) {
        super(1);
        this.this$0 = photoPageManagementViewModel;
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    public final Bundle invoke(Bundle bundle) {
        String string = bundle != null ? bundle.getString("transitionStatus") : null;
        if (string != null) {
            switch (string.hashCode()) {
                case -1095272012:
                    if (string.equals("TRANSITION_ENTERING")) {
                        PhotoPageManagementViewModel photoPageManagementViewModel = this.this$0;
                        photoPageManagementViewModel.G = "TRANSITION_ENTERING";
                        photoPageManagementViewModel.L(photoPageManagementViewModel.u(true));
                        qi8.b("notifyEnterPreTransitionStart", new l(photoPageManagementViewModel));
                        break;
                    }
                    break;
                case -1044507761:
                    if (string.equals("TRANSITION_DESTROYED")) {
                        this.this$0.G = "TRANSITION_DESTROYED";
                        break;
                    }
                    break;
                case 341753872:
                    if (string.equals("TRANSITION_PRESENTED")) {
                        if (Intrinsics.areEqual(this.this$0.G, "TRANSITION_NEW")) {
                            PhotoPageManagementViewModel photoPageManagementViewModel2 = this.this$0;
                            photoPageManagementViewModel2.L(photoPageManagementViewModel2.u(true));
                            qi8.b("notifyEnterPreTransitionStart", new l(photoPageManagementViewModel2));
                        }
                        PhotoPageManagementViewModel photoPageManagementViewModel3 = this.this$0;
                        photoPageManagementViewModel3.G = "TRANSITION_PRESENTED";
                        qi8.b("notifyEnterPreTransitionEnd", new k(photoPageManagementViewModel3));
                        photoPageManagementViewModel3.M(photoPageManagementViewModel3.u(true));
                        break;
                    }
                    break;
                case 795429114:
                    if (string.equals("TRANSITION_EXITING")) {
                        this.this$0.G = "TRANSITION_EXITING";
                        break;
                    }
                    break;
            }
            return null;
        }
        kg8.G(3, "PhotoPageManagementViewModel", "[registerModuleCallback] transitionState no matched  for [" + string + "].");
        return null;
    }
}
