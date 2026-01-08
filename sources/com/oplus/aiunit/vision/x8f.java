package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.hardware.IScreen;
import com.oplus.gallery.framework.abilities.hardware.f;
import com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSectionCompatLHDR;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.tblplayer.monitor.ErrorCode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBrightenSectionCompatLHDR.kt */
/* loaded from: classes9.dex */
public final class x8f extends Lambda implements Function0<Unit> {
    final /* synthetic */ PhotoBrightenSectionCompatLHDR this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x8f(PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR) {
        super(0);
        this.this$0 = photoBrightenSectionCompatLHDR;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        jj5 value;
        PhotoItemViewData photoItemViewData;
        jj5 value2;
        PhotoItemViewData photoItemViewData2;
        pba pba;
        f v5;
        PhotoItemViewData photoItemViewData3;
        PhotoItemViewData photoItemViewData4;
        jj5 value3 = PhotoBrightenSectionCompatLHDR.c0(this.this$0).H().f.getValue();
        int i = -1;
        int i2 = (value3 == null || (photoItemViewData4 = value3.f5920a) == null) ? -1 : photoItemViewData4.b;
        if (!(value3 == null || (photoItemViewData3 = value3.b) == null)) {
            i = photoItemViewData3.b;
        }
        PhotoBrightenSectionCompatLHDR.d0(this.this$0, i2, i);
        PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR = this.this$0;
        if (photoBrightenSectionCompatLHDR.n0() && photoBrightenSectionCompatLHDR.D().C().j() && (value = photoBrightenSectionCompatLHDR.D().H().f.getValue()) != null && (photoItemViewData = value.f5920a) != null && (value2 = photoBrightenSectionCompatLHDR.D().H().f.getValue()) != null && (photoItemViewData2 = value2.b) != null && photoItemViewData2.a() == PhotoItemViewData.ContentQuality.MEDIUM && photoItemViewData.a() == PhotoItemViewData.ContentQuality.HIGH && photoBrightenSectionCompatLHDR.n0() && (pba = photoBrightenSectionCompatLHDR.e) != null && (v5 = pba.v5()) != null) {
            v5.c(IScreen.EdrScene.IMAGE_EDR_EXIT, ErrorCode.REASON_TEE, 300);
        }
    }
}
