package com.oplus.aiunit.vision;

import android.os.Handler;
import kotlin.jvm.functions.Function0;

/* compiled from: CloudSyncStatusManager.java */
/* loaded from: classes9.dex */
public final class bu3 extends dn9 {
    public final /* synthetic */ au3 b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bu3(au3 au3, Handler handler) {
        super(handler);
        this.b = au3;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        boolean z2;
        au3 au3 = this.b;
        au3.getClass();
        boolean i = au3.i();
        boolean m = au3.m();
        boolean l = au3.l("authorization_reconfirmed");
        kg8.c("CloudSyncStatusManager", 3, new Function0(i, m, l) { // from class: com.oplus.aiunit.vision.yt3

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ boolean f12706a;
            public final /* synthetic */ boolean b;
            public final /* synthetic */ boolean c;

            {
                this.f12706a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return "onAuthorizationChanged, isCloudSyncAuthorized:" + this.f12706a + " , isShareAlbumAuthorized:" + this.b + " , isConfirmedAuthorize:" + this.c;
            }
        });
        if (l != au3.m) {
            z2 = true;
        } else {
            z2 = false;
        }
        au3.m = l;
        if (au3.k != i || z2) {
            au3.k = i;
            au3.u();
        }
        if (au3.l != m) {
            au3.l = m;
            au3.v();
        }
    }
}
