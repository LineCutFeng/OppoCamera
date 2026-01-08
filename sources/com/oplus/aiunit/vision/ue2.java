package com.oplus.aiunit.vision;

import android.util.Size;
import com.oplus.aiunit.vision.je2;
import com.oplus.gallery.basebiz.transition.InvokeFrom;
import com.oplus.gallery.basebiz.transition.PhotoPageTransitionManager;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrFlags;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: BrightenPreviewTransitionCompatLHDR.kt */
/* loaded from: classes9.dex */
public final class ue2 extends Lambda implements Function1<PhotoPageTransitionManager.b, Unit> {
    final /* synthetic */ je2 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ue2(je2 je2) {
        super(1);
        this.this$0 = je2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PhotoPageTransitionManager.b bVar) {
        invoke(bVar);
        return Unit.INSTANCE;
    }

    public final void invoke(PhotoPageTransitionManager.b bVar) {
        EdrFlags edrFlags;
        kg8.b("BrightenPreviewTransitionCompatLHDR", 3, "subscribeLiveDataFromViewModel exitTransition transitionArgument = " + bVar);
        if (bVar != null) {
            je2 je2 = this.this$0;
            je2.getClass();
            boolean z = bVar instanceof PhotoPageTransitionManager.b.C0640b;
            boolean z2 = true;
            if (z) {
                InvokeFrom value = je2.b.J().e.getValue();
                if ((value != null ? value.e : null) != InvokeFrom.EnterPhotoType.FROM_FILE_MANAGER) {
                    Lazy lazy = gbn.f4514a;
                    if (!gbn.e()) {
                        int i = je2.b.f5859a[((PhotoPageTransitionManager.b.C0640b) bVar).e.ordinal()];
                        if (i == 1) {
                            edrFlags = EdrFlags.DISABLE_HDR_IMAGE;
                        } else if (i == 2) {
                            edrFlags = EdrFlags.DISABLE_HDR_IMAGE_ANIMATED;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                }
                edrFlags = EdrFlags.DISABLE_HDR_IMAGE_ANIMATED;
            } else {
                edrFlags = EdrFlags.DISABLE_HDR_IMAGE;
            }
            je2.b(this.this$0, edrFlags);
            if (!z || edrFlags != EdrFlags.DISABLE_HDR_IMAGE_ANIMATED) {
                je2.a(this.this$0);
                return;
            }
            je2 je22 = this.this$0;
            je22.getClass();
            kg8.b("BrightenPreviewTransitionCompatLHDR", 3, "notifyPreviewExitThumbnailTransitionStart");
            PhotoItemViewData f = e7j.f(je22.b.H());
            if (f != null) {
                long j = f.l.getLong("key_tag_flags");
                if (!ehc.i(j, 262144) && !ehc.i(j, 2097152) && !ehc.i(j, 536870912)) {
                    z2 = false;
                }
                if (z2) {
                    ux6 d = je22.d();
                    ExtraMap extraMap = f.k;
                    d.b = ExtraMap.getInt$default(extraMap, "thumbRotation", 0, 2, null);
                    je22.i(new Size(ExtraMap.getInt$default(extraMap, "width", 0, 2, null), ExtraMap.getInt$default(extraMap, "height", 0, 2, null)));
                }
            }
            je22.f();
            je22.e().c(je22.k);
        }
    }
}
