package com.oplus.gallery.cloudsyncpage;

import com.oplus.aiunit.vision.k1b;
import com.oplus.aiunit.vision.tn4;
import com.oplus.aiunit.vision.u6j;
import com.oplus.aiunit.vision.v6j;
import com.oplus.aiunit.vision.xn4;
import com.oplus.gallery.basebiz.dfm.ICloudSyncRouterRegister;
import kotlin.Metadata;

/* compiled from: CloudSyncRouterRegister.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/cloudsyncpage/CloudSyncRouterRegister;", "Lcom/oplus/gallery/basebiz/dfm/ICloudSyncRouterRegister;", "<init>", "()V", "cloudsyncpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class CloudSyncRouterRegister implements ICloudSyncRouterRegister {
    @Override // com.oplus.aiunit.vision.nka
    public final void a() {
        u6j.f10683a.a(new v6j("router://setting/google_settings_activity", "com.oplus.gallery.cloudsyncpage.gcloud.GCloudSettingsActivity"));
    }

    @Override // com.oplus.aiunit.vision.nka
    public final void b() {
        tn4 tn4 = u6j.b;
        tn4.a(new xn4("com.oplus.gallery.business_lib.api.ICloudSyncPageDM", "com.oplus.gallery.cloudsyncpage.CloudSyncPageDM"));
        tn4.a(new xn4("com.oplus.gallery.business_lib.api.ICloudSyncProxyDM", "com.oplus.gallery.framework.abilities.cloudsync.CloudSyncProxyDM"));
        tn4.a(new xn4("com.oplus.gallery.business_lib.api.ISharedSyncDM", "com.oplus.sharealbum.SharedSyncDM"));
    }

    @Override // com.oplus.aiunit.vision.nka
    public final void c() {
        u6j.c.a(new k1b("com.oplus.gallery.cloudsyncpage.CloudSyncModule", new String[]{"com.coloros.gallery3d", "com.oneplus.gallery"}, 100));
    }
}
