package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.provider.Settings;
import com.oplus.synergy.sdk.SynergyClientManager;
import java.util.Iterator;

/* compiled from: SynergyHelper.java */
/* loaded from: classes9.dex */
public final class fol extends dn9 {
    public final /* synthetic */ gol b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fol(gol gol) {
        super(null);
        this.b = gol;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z, Uri uri) {
        kg8.d("SynergyHelper", "onChange");
        int i = Settings.Secure.getInt(zt4.f13129a.getContentResolver(), "pc_connect_state", -1);
        if (i == 1 || i == 2) {
            this.b.b();
            return;
        }
        gol gol = this.b;
        hol hol = gol.f4684a;
        hol.getClass();
        try {
            kg8.d("SynergyManagerImpl", "[close]");
            SynergyClientManager synergyClientManager = hol.f5162a;
            if (synergyClientManager != null) {
                synergyClientManager.close();
            }
        } catch (Exception e) {
            kg8.o("SynergyManagerImpl", "[close]  Exception : ", e);
        }
        hol hol2 = gol.f4684a;
        hol2.getClass();
        try {
            kg8.d("SynergyManagerImpl", "[unRegisterClientManagerDelegate]");
            SynergyClientManager synergyClientManager2 = hol2.f5162a;
            if (synergyClientManager2 != null) {
                synergyClientManager2.unRegisterClientManagerDelegate();
            }
        } catch (Exception e2) {
            kg8.o("SynergyManagerImpl", "[unRegisterClientManagerDelegate]  Exception : ", e2);
        }
        hol hol3 = gol.f4684a;
        hol3.getClass();
        try {
            kg8.d("SynergyManagerImpl", "[unRegisterFileTransferCallback]");
            SynergyClientManager synergyClientManager3 = hol3.f5162a;
            if (synergyClientManager3 != null) {
                synergyClientManager3.unregisterFileTransferCallback(null);
            }
        } catch (Exception e3) {
            kg8.o("SynergyManagerImpl", "[unRegisterFileTransferCallback]  Exception : ", e3);
        }
        synchronized (gol.d) {
            kg8.d("SynergyHelper", "recycleUriPermission, recycle permission, size = " + gol.d.size());
            Context context = zt4.f13129a;
            Iterator<Uri> it = gol.d.iterator();
            while (it.hasNext()) {
                context.revokeUriPermission(gol.c, it.next(), 1);
            }
            gol.d.clear();
        }
    }
}
