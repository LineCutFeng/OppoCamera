package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.gallery.business.renderer.olive.OLiveState;
import com.oplus.gallery.framework.abilities.hardware.IScreen;
import com.oplus.gallery.framework.abilities.hardware.f;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.olive.OliveScrollPlayableState;
import com.oplus.gallery.photo_page.viewmodel.olive.PhotoOliveViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import com.oplus.tblplayer.monitor.ErrorCode;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoOliveViewModel.kt */
/* loaded from: classes8.dex */
public final class khg extends Lambda implements Function0<Unit> {
    final /* synthetic */ PhotoOliveViewModel this$0;

    /* compiled from: PhotoOliveViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isSupportOlive;
        final /* synthetic */ PhotoOliveViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoOliveViewModel photoOliveViewModel, boolean z) {
            super(0);
            this.this$0 = photoOliveViewModel;
            this.$isSupportOlive = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("focusSlotViewDataDiffObserver, index:");
            PhotoOliveViewModel photoOliveViewModel = this.this$0;
            List<String> list = PhotoOliveViewModel.A;
            sb.append(photoOliveViewModel.j());
            sb.append(", isSupportOlive:");
            sb.append(this.$isSupportOlive);
            return sb.toString();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public khg(PhotoOliveViewModel photoOliveViewModel) {
        super(0);
        this.this$0 = photoOliveViewModel;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        pba pba;
        f v5;
        Boolean bool = null;
        if (!this.this$0.q(this.this$0.c.H().f.getValue())) {
            kg8.o("PhotoOliveViewModel", "<focusSlotViewDataDiffObserver> item is not changed", null);
            return;
        }
        bd2.g(this.this$0.h, null);
        bd2.g(this.this$0.p, OliveScrollPlayableState.NONE);
        boolean h = this.this$0.h();
        boolean z = false;
        if (!h) {
            this.this$0.u = false;
        }
        PhotoPageManagementViewModel S = this.this$0.c.S();
        boolean z2 = !h;
        String str = "PhotoOliveViewModel.SupportOlive." + h;
        S.getClass();
        Intrinsics.checkNotNullParameter(str, "reason");
        kg8.c("PhotoPageManagementViewModel", 3, new mkg(str, z2));
        bd2.g(S.X, Boolean.valueOf(z2));
        kg8.c("PhotoOliveViewModel", 3, new a(this.this$0, h));
        this.this$0.c.T().q("olive", z2);
        bd2.g(this.this$0.e, Boolean.valueOf(h));
        PhotoOliveViewModel photoOliveViewModel = this.this$0;
        if (!((Boolean) photoOliveViewModel.s.getValue()).booleanValue()) {
            kg8.c("PhotoOliveViewModel", 3, chg.INSTANCE);
        } else if (!photoOliveViewModel.r()) {
            kg8.c("PhotoOliveViewModel", 3, dhg.INSTANCE);
        } else if (photoOliveViewModel.h.getValue() == OLiveState.VIDEO) {
            kg8.c("PhotoOliveViewModel", 3, ehg.INSTANCE);
        } else {
            PhotoViewModel photoViewModel = photoOliveViewModel.c;
            jj5 value = photoViewModel.H().f.getValue();
            PhotoItemViewData photoItemViewData = value != null ? value.b : null;
            if (photoItemViewData == null) {
                kg8.K("adjustEdrRateIfNeed.newItem", "getOrLog:  is null.", null);
                photoItemViewData = null;
            }
            if (photoItemViewData != null) {
                boolean o = PhotoOliveViewModel.o(photoItemViewData);
                jj5 value2 = photoViewModel.H().f.getValue();
                PhotoItemViewData photoItemViewData2 = value2 != null ? value2.f5920a : null;
                if (photoItemViewData2 == null) {
                    kg8.K("adjustEdrRateIfNeed.oldItem", "getOrLog:  is null.", null);
                    photoItemViewData2 = null;
                }
                if (photoItemViewData2 != null && PhotoOliveViewModel.o(photoItemViewData2) && photoItemViewData.l()) {
                    Bundle bundle = photoItemViewData.l;
                    if (bundle != null) {
                        bundle.getLong("key_tag_flags");
                        bool = Boolean.valueOf(ehc.i(photoItemViewData.f(), 2097152) || ehc.i(photoItemViewData.f(), 536870912));
                    }
                    if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                        z = true;
                    }
                }
                kg8.c("PhotoOliveViewModel", 3, new fhg(o, z));
                if ((o || z) && (pba = (pba) photoOliveViewModel.t.getValue()) != null && (v5 = pba.v5()) != null) {
                    v5.c(IScreen.EdrScene.IMAGE_EDR_EXIT, ErrorCode.REASON_TEE, 500);
                }
            }
        }
    }
}
