package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.heytap.cloudkit.libsync.init.CloudInitManager;
import com.oplus.gallery.business_lib.model.data.config.PhotoPresentType;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class zj3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f13021a;

    public /* synthetic */ zj3(int i) {
        this.f13021a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13021a) {
            case 0:
                CloudInitManager.initCheckUpload();
                return;
            default:
                boolean z = false;
                bq4.e("feature_is_support_timeline_page_multi_view_switch", false, 6);
                boolean e = bq4.e("feature_is_support_senior_picked", false, 6);
                if (bq4.f("photo_view_present_type", bq4.f("photo_view_default_present_type", PhotoPresentType.DATE.value())) == PhotoPresentType.IMMERSE.value()) {
                    z = true;
                }
                kg8.c("TimelineModule", 3, new kcm(z));
                rcm.j.set(Boolean.valueOf(z));
                rcm.k.set(bq4.i("default_timeline_day_type", null));
                if (e) {
                    y45.c(new Bundle(), "/Picked/DayAlbum");
                    return;
                }
                return;
        }
    }
}
