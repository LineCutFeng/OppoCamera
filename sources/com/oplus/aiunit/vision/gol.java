package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import com.oplus.aiunit.vision.y11;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.synergy.sdk.SynergyClientManager;
import com.oplus.synergy.sdk.bean.DisplayState;
import com.oplus.synergy.sdk.bean.SynergyFileInfo;
import com.oplus.synergy.sdk.bean.SynergyFilePosition;
import com.oplus.synergy.sdk.listener.SynergyClientManagerDelegate;
import com.oplus.synergy.sdk.listener.SynergyFileTransferCallback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: SynergyHelper.java */
/* loaded from: classes9.dex */
public final class gol implements SynergyClientManagerDelegate, SynergyFileTransferCallback {
    public static final gol g = new gol();
    public fol f;
    public final Set<eol> b = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
    public final String c = (String) y11.f.u.getValue();
    public final HashSet<Uri> d = new HashSet<>();
    public boolean e = false;

    /* renamed from: a  reason: collision with root package name */
    public final hol f4684a = new hol(zt4.f13129a);

    public final ArrayList a(Set set, uw4 uw4) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        Iterator it = set.iterator();
        Context context = zt4.f13129a;
        int i = 0;
        while (it.hasNext()) {
            MediaObject g2 = j45.g((fue) it.next());
            if (g2 != null) {
                Uri e = g2.e();
                qlc qlc = (qlc) g2;
                if (i == 0) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(uw4.a(qlc, z));
                synchronized (this.d) {
                    context.grantUriPermission(this.c, e, 1);
                    this.d.add(e);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final void b() {
        hol hol = this.f4684a;
        hol.getClass();
        try {
            kg8.d("SynergyManagerImpl", "[registerClientManagerDelegate]");
            SynergyClientManager synergyClientManager = hol.f5162a;
            if (synergyClientManager != null) {
                synergyClientManager.registerClientManagerDelegate(this);
            }
        } catch (Exception e) {
            kg8.o("SynergyManagerImpl", "[registerClientManagerDelegate]  Exception : ", e);
        }
        hol.getClass();
        try {
            kg8.d("SynergyManagerImpl", "[open]");
            SynergyClientManager synergyClientManager2 = hol.f5162a;
            if (synergyClientManager2 != null) {
                synergyClientManager2.open();
            }
        } catch (Exception e2) {
            kg8.o("SynergyManagerImpl", "[open]  Exception : ", e2);
        }
        hol.getClass();
        try {
            kg8.d("SynergyManagerImpl", "[registerFileTransferCallback]");
            SynergyClientManager synergyClientManager3 = hol.f5162a;
            if (synergyClientManager3 != null) {
                synergyClientManager3.registerFileTransferCallback(this);
            }
        } catch (Exception e3) {
            kg8.o("SynergyManagerImpl", "[registerFileTransferCallback]  Exception : ", e3);
        }
    }

    @Override // com.oplus.synergy.sdk.listener.SynergyClientManagerDelegate
    public final void onClose() {
        kg8.d("SynergyHelper", "[onClose]");
        this.e = false;
    }

    @Override // com.oplus.synergy.sdk.listener.SynergyFileTransferCallback
    public final void onDisplayStateChange(DisplayState displayState) {
        kg8.d("SynergyHelper", "[onDisplayStateChange] displayState = " + displayState);
    }

    @Override // com.oplus.synergy.sdk.listener.SynergyFileTransferCallback
    public final void onFileOpen(SynergyFileInfo synergyFileInfo) {
        kg8.d("SynergyHelper", "[onFileOpen] displayState = " + synergyFileInfo);
    }

    @Override // com.oplus.synergy.sdk.listener.SynergyFileTransferCallback
    public final void onFileOpenFail(SynergyFileInfo synergyFileInfo) {
        kg8.d("SynergyHelper", "[onFileOpenFail] displayState = " + synergyFileInfo);
    }

    @Override // com.oplus.synergy.sdk.listener.SynergyFileTransferCallback
    public final boolean onFileOpenSaved(String str, String str2) {
        kg8.d("SynergyHelper", "[onFileOpenSaved] currentPath=" + str + ", targetPath=" + str2);
        return false;
    }

    @Override // com.oplus.synergy.sdk.listener.SynergyFileTransferCallback
    public final void onFileOpenSuccess(SynergyFileInfo synergyFileInfo) {
        kg8.d("SynergyHelper", "[onFileOpenSuccess] displayState = " + synergyFileInfo);
    }

    @Override // com.oplus.synergy.sdk.listener.SynergyFileTransferCallback
    public final List<SynergyFileInfo> onGetFileInfo(SynergyFilePosition synergyFilePosition) {
        eol eol;
        kg8.e("SynergyHelper", "[onGetFileInfo] : " + synergyFilePosition + "; isMainThread == " + s6o.j(), null);
        long currentTimeMillis = System.currentTimeMillis();
        eol[] eolArr = (eol[]) this.b.toArray(new eol[0]);
        int length = eolArr.length;
        if (length > 0) {
            eol = eolArr[length - 1];
        } else {
            eol = null;
        }
        if (synergyFilePosition == null || eol == null) {
            kg8.e("SynergyHelper", "[onGetFileInfo] (position == null) || (mGetFileListener == null) ", null);
            return new ArrayList();
        }
        int positionX = synergyFilePosition.getPositionX();
        int positionY = synergyFilePosition.getPositionY();
        Set a2 = eol.a();
        if (a2 == null) {
            return new ArrayList();
        }
        ArrayList a3 = a(a2, new bol(zt4.f13129a));
        StringBuilder a4 = bl2.a("[onGetFileInfo]  x     = ", positionX, ";y     = ", positionY, ";size  = ");
        a4.append(a3.size());
        a4.append(";spend = ");
        a4.append(System.currentTimeMillis() - currentTimeMillis);
        kg8.e("SynergyHelper", a4.toString(), null);
        return a3;
    }

    @Override // com.oplus.synergy.sdk.listener.SynergyClientManagerDelegate
    public final void onOpen() {
        kg8.d("SynergyHelper", "[onOpen]");
        this.e = true;
    }
}
