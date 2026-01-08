package com.oplus.synergysdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.text.TextUtils;
import android.util.Log;
import com.oplus.aiunit.vision.u4c;
import com.oplus.aiunit.vision.ynl;
import com.oplus.aiunit.vision.yxh;
import com.oplus.aiunit.vision.zr2;
import com.oplus.linker.sdk.SynergyCoreManager;
import com.oplus.os.OplusBuild;
import com.oplus.synergy.ISynergyCoreService;
import com.oplus.synergy.bean.ManagerSessionWrapper;
import com.oplus.synergysdk.ISynergyClient;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class SynergyClientManager {
    public static final /* synthetic */ int n = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Context f16064a;
    public ISynergyCoreService b;
    public ynl c;
    public IBinder d;
    public final int e;
    public boolean j;
    public boolean f = false;
    public boolean g = false;
    public final ArrayList h = new ArrayList();
    public final Object i = new Object();
    public boolean k = false;
    public final ISynergyClient.Stub l = new ISynergyClient.Stub() { // from class: com.oplus.synergysdk.SynergyClientManager.1
        @Override // com.oplus.synergysdk.ISynergyClient
        public boolean removeIManagerSession(String str) {
            int i = SynergyClientManager.n;
            StringBuilder a2 = yxh.a("removeIManagerSession() name: ", str, " mIManagerSessionList: ");
            a2.append(SynergyClientManager.this.h);
            a2.append(" address01: ");
            a2.append(SynergyClientManager.this.h.hashCode());
            Log.d("SynergyClientManager", a2.toString());
            if (!TextUtils.isEmpty(str)) {
                synchronized (SynergyClientManager.this.i) {
                    Iterator it = SynergyClientManager.this.h.iterator();
                    while (it.hasNext()) {
                        ManagerSessionWrapper managerSessionWrapper = (ManagerSessionWrapper) it.next();
                        if (managerSessionWrapper != null && managerSessionWrapper.getEngineName().equals(str)) {
                            it.remove();
                            int i2 = SynergyClientManager.n;
                            Log.d("SynergyClientManager", "removeIManagerSession() Remove already existed item: " + str);
                            Log.d("SynergyClientManager", "removeIManagerSession() mIManagerSessionList: " + SynergyClientManager.this.h + " address01: " + System.identityHashCode(SynergyClientManager.this.h));
                        }
                    }
                }
                return true;
            }
            Log.e("SynergyClientManager", "removeIManagerSession() Error some is null");
            return false;
        }

        @Override // com.oplus.synergysdk.ISynergyClient
        public boolean setIManagerSession(ManagerSessionWrapper managerSessionWrapper) {
            int i = SynergyClientManager.n;
            Log.d("SynergyClientManager", "setIManagerSession(manageSessionWrapper：) " + managerSessionWrapper + " mIManagerSessionList: " + SynergyClientManager.this.h + " address01: " + System.identityHashCode(SynergyClientManager.this.h));
            if (managerSessionWrapper != null) {
                synchronized (SynergyClientManager.this.i) {
                    Iterator it = SynergyClientManager.this.h.iterator();
                    while (it.hasNext()) {
                        ManagerSessionWrapper managerSessionWrapper2 = (ManagerSessionWrapper) it.next();
                        if (managerSessionWrapper2 != null && managerSessionWrapper2.getEngineName().equals(managerSessionWrapper.getEngineName())) {
                            it.remove();
                            int i2 = SynergyClientManager.n;
                            Log.d("SynergyClientManager", "setIManagerSession() Remove already existed item: " + managerSessionWrapper.getEngineName());
                            Log.d("SynergyClientManager", "setIManagerSession() mIManagerSessionList: " + SynergyClientManager.this.h + " address01: " + System.identityHashCode(SynergyClientManager.this.h));
                        }
                    }
                    SynergyClientManager.this.h.add(managerSessionWrapper);
                }
                int i3 = SynergyClientManager.n;
                StringBuilder sb = new StringBuilder("setIManagerSession() exit. mIManagerSessionList size: ");
                u4c.b(SynergyClientManager.this.h, sb, "  mIManagerSessionList： ");
                sb.append(SynergyClientManager.this.h);
                sb.append(" address01: ");
                sb.append(System.identityHashCode(SynergyClientManager.this.h));
                Log.d("SynergyClientManager", sb.toString());
                return true;
            }
            Log.e("SynergyClientManager", "Error some is null: manageSessionWrapper: is null.");
            return false;
        }
    };
    public final a m = new a();

    /* loaded from: classes9.dex */
    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            int i = SynergyClientManager.n;
            Log.d("SynergyClientManager", "onServiceConnected() ");
            SynergyClientManager synergyClientManager = SynergyClientManager.this;
            if (synergyClientManager.e < 24) {
                synergyClientManager.d = iBinder;
                synergyClientManager.j = true;
                synergyClientManager.k = true;
                if (synergyClientManager.c != null) {
                    Log.d("SynergyClientManager", "onServiceConnected() call onOpen()");
                    ((SynergyCoreManager.a) synergyClientManager.c).a();
                } else {
                    Log.e("SynergyClientManager", "onServiceConnected() mSynergyClientManagerDelegate is: null");
                }
                Log.i("SynergyClientManager", "onServiceConnected() older OS: " + synergyClientManager.e + " will return");
                return;
            }
            synergyClientManager.b = ISynergyCoreService.Stub.asInterface(iBinder);
            if (synergyClientManager.b != null) {
                synergyClientManager.j = true;
                synergyClientManager.k = true;
                if (synergyClientManager.c != null) {
                    Log.d("SynergyClientManager", "onServiceConnected() call onOpen()");
                    ((SynergyCoreManager.a) synergyClientManager.c).a();
                    return;
                }
                Log.e("SynergyClientManager", "onServiceConnected() mSynergyClientManagerDelegate is: null");
                return;
            }
            Log.e("SynergyClientManager", "onServiceConnected() iSynergyCoreService == null");
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            int i = SynergyClientManager.n;
            Log.d("SynergyClientManager", "onServiceDisconnected() ");
            SynergyClientManager synergyClientManager = SynergyClientManager.this;
            synergyClientManager.j = false;
            synergyClientManager.k = true;
            synergyClientManager.b = null;
            ynl ynl = synergyClientManager.c;
            if (ynl != null) {
                Log.d("SynergyCoreManager", "registerClientManagerDelegate onClose");
                SynergyCoreManager synergyCoreManager = SynergyCoreManager.this;
                synergyCoreManager.b = false;
                synergyCoreManager.c = false;
                synergyCoreManager.d.clear();
            }
        }
    }

    public SynergyClientManager(Context context) {
        this.e = 0;
        Log.d("SynergyClientManager", "SynergyClientManager()  :" + this);
        this.f16064a = context;
        int oplusOSVERSION = OplusBuild.getOplusOSVERSION();
        this.e = oplusOSVERSION;
        zr2.c("SynergyClientManager()  ColorOSVersion: ", oplusOSVERSION, "SynergyClientManager");
    }

    public static boolean a(Context context, String str) {
        int i;
        try {
            i = context.getPackageManager().getApplicationInfo(str, 128).uid;
        } catch (PackageManager.NameNotFoundException unused) {
            Log.e("SynergyClientManager", String.format("checkPkgInfo() %s not found", str));
            i = 0;
        }
        if (i != 0) {
            return true;
        }
        return false;
    }
}
