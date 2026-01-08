package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.nv1;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedAlbumListViewModel.kt */
/* loaded from: classes10.dex */
public final class afk extends kpi<SharedAlbumResponse> {
    public final mdk b;
    public int c;
    public String d = "";
    public boolean e;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public afk(mdk mdk) {
        super(20);
        Intrinsics.checkNotNullParameter(mdk, "repository");
        this.b = mdk;
    }

    @Override // com.oplus.aiunit.vision.kpi
    public final boolean a() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.kpi
    public final void b(nv1.b bVar, nv1.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "successCallback");
        Intrinsics.checkNotNullParameter(bVar, "errorCallback");
        if (NetworkMonitor.d) {
            kg8.e("SharedAlbumReloadTask", "reload, load data from network", null);
            this.b.f(this.f6420a, this.d, this.c, new yek(aVar, this), new zek(this, aVar, bVar));
            return;
        }
        kg8.e("SharedAlbumReloadTask", "reload, load data from db", null);
        if (d()) {
            this.b.getClass();
            aVar.invoke((nv1.a) mdk.e());
            this.e = true;
            return;
        }
        bVar.invoke((nv1.b) -1, (int) "not network");
    }

    @Override // com.oplus.aiunit.vision.kpi
    public final void c() {
        this.c = 0;
        this.d = "";
        this.e = false;
    }

    public final boolean d() {
        boolean z;
        String str = this.d;
        boolean z2 = false;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (this.c == 0) {
            z2 = true;
        }
        return z & z2;
    }
}
