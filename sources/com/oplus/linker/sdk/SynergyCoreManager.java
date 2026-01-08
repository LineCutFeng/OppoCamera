package com.oplus.linker.sdk;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.oplus.aiunit.vision.q73;
import com.oplus.aiunit.vision.r9a;
import com.oplus.aiunit.vision.ynl;
import com.oplus.synergy.ISynergyCoreService;
import com.oplus.synergy.ISynergyRequestCallback;
import com.oplus.synergy.bean.ManagerSessionWrapper;
import com.oplus.synergy.bean.SynergyRequest;
import com.oplus.synergysdk.SynergyClientManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes11.dex */
public final class SynergyCoreManager {
    @SuppressLint({"StaticFieldLeak"})
    public static volatile SynergyCoreManager f;

    /* renamed from: a  reason: collision with root package name */
    public SynergyClientManager f15934a;
    public boolean b = false;
    public boolean c = false;
    public final CopyOnWriteArrayList d = new CopyOnWriteArrayList();
    public final Context e;

    /* loaded from: classes11.dex */
    public class a implements ynl {
        public a() {
        }

        public final void a() {
            Log.d("SynergyCoreManager", "registerClientManagerDelegate onOpen");
            SynergyCoreManager synergyCoreManager = SynergyCoreManager.this;
            synergyCoreManager.b = true;
            synergyCoreManager.c = true;
            CopyOnWriteArrayList copyOnWriteArrayList = synergyCoreManager.d;
            if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    b bVar = (b) it.next();
                    synergyCoreManager.c(bVar.f15936a, bVar.b, bVar.c, bVar.d);
                }
            }
            copyOnWriteArrayList.clear();
        }
    }

    /* loaded from: classes11.dex */
    public class b {

        /* renamed from: a  reason: collision with root package name */
        public final SynergyRequest f15936a;
        public final Bundle b;
        public final String c;
        public final r9a d;

        public b(SynergyRequest synergyRequest, Bundle bundle, String str, q73 q73) {
            this.f15936a = synergyRequest;
            this.b = bundle;
            this.c = str;
            this.d = q73;
        }
    }

    public SynergyCoreManager(Context context) {
        this.e = context;
        b();
    }

    public static SynergyCoreManager a(Context context) {
        if (f == null) {
            synchronized (SynergyCoreManager.class) {
                if (f == null) {
                    f = new SynergyCoreManager(context);
                }
            }
        }
        return f;
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x00a4  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00a8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b() {
        /*
        // Method dump skipped, instructions count: 258
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.linker.sdk.SynergyCoreManager.b():void");
    }

    public final void c(SynergyRequest synergyRequest, Bundle bundle, final String str, final r9a r9a) {
        Log.d("SynergyCoreManager", "startEngine sendRequest bundle: " + bundle + ", engineName: " + str);
        if (r9a != null) {
            r9a.b();
        }
        SynergyClientManager synergyClientManager = this.f15934a;
        if (synergyClientManager != null) {
            AnonymousClass2 r1 = new ISynergyRequestCallback.Stub() { // from class: com.oplus.linker.sdk.SynergyCoreManager.2
                @Override // com.oplus.synergy.ISynergyRequestCallback
                public boolean onEngineDied(String str2) {
                    Log.d("SynergyCoreManager", "onEngineDied");
                    r9a r9a2 = r9a;
                    if (r9a2 == null) {
                        return false;
                    }
                    r9a2.c();
                    return false;
                }

                @Override // com.oplus.synergy.ISynergyRequestCallback
                public boolean onEngineStartFailed(String str2) {
                    Log.d("SynergyCoreManager", "onEngineStartFailed");
                    r9a r9a2 = r9a;
                    if (r9a2 == null) {
                        return false;
                    }
                    r9a2.c();
                    return false;
                }

                @Override // com.oplus.synergy.ISynergyRequestCallback
                public boolean onEngineStartSucceed(List<String> list) {
                    ManagerSessionWrapper managerSessionWrapper;
                    if (!TextUtils.isEmpty(str)) {
                        Log.d("SynergyCoreManager", "onEngineStartSucceed $engineNameList -> " + Thread.currentThread().getName());
                        SynergyClientManager synergyClientManager2 = SynergyCoreManager.this.f15934a;
                        String str2 = str;
                        synergyClientManager2.getClass();
                        Log.d("SynergyClientManager", "getIManagerSession() engineName: " + str2 + " mIManagerSessionList: " + synergyClientManager2.h);
                        StringBuilder sb = new StringBuilder("getIManagerSession()  address01: ");
                        sb.append(System.identityHashCode(synergyClientManager2.h));
                        Log.d("SynergyClientManager", sb.toString());
                        if (synergyClientManager2.e < 24) {
                            Log.d("SynergyClientManager", "getIManagerSession() New SDK Older OS Case mIBinder: " + synergyClientManager2.d + " address01: " + System.identityHashCode(synergyClientManager2.d));
                            managerSessionWrapper = new ManagerSessionWrapper();
                            managerSessionWrapper.setEngineName("com.oplus.linker.synergy.fileshareengine.engine.FileShareEngineService");
                            managerSessionWrapper.setiBinder(synergyClientManager2.d);
                            if (synergyClientManager2.g) {
                                managerSessionWrapper.setBinderType("BinderTypeHeyTapSynergy");
                            } else if (synergyClientManager2.f) {
                                managerSessionWrapper.setBinderType("BinderTypeOplusSynergy");
                            }
                        } else {
                            synchronized (synergyClientManager2.i) {
                                if (!TextUtils.isEmpty(str2)) {
                                    Iterator it = synergyClientManager2.h.iterator();
                                    while (it.hasNext()) {
                                        ManagerSessionWrapper managerSessionWrapper2 = (ManagerSessionWrapper) it.next();
                                        if (managerSessionWrapper2 != null && managerSessionWrapper2.getEngineName().equals(str2)) {
                                            Log.d("SynergyClientManager", "getIManagerSession() Success engineName: " + str2 + " result: " + managerSessionWrapper2);
                                            managerSessionWrapper = managerSessionWrapper2;
                                            break;
                                        }
                                    }
                                    Log.e("SynergyClientManager", "getIManagerSession() error");
                                } else {
                                    Log.e("SynergyClientManager", "getIManagerSession() Error   engineName: " + str2);
                                }
                                managerSessionWrapper = null;
                            }
                        }
                        r9a r9a2 = r9a;
                        if (r9a2 != null) {
                            if (managerSessionWrapper == null) {
                                r9a2.c();
                                Log.d("SynergyCoreManager", "onEngineStartSucceed mBinder -> manager is null");
                                return false;
                            }
                            IBinder iBinder = managerSessionWrapper.getiBinder();
                            Log.d("SynergyCoreManager", "onEngineStartSucceed mBinder -> " + iBinder);
                            r9a.a(iBinder);
                        }
                    }
                    return false;
                }
            };
            ISynergyCoreService iSynergyCoreService = synergyClientManager.b;
            if (iSynergyCoreService == null) {
                Log.e("SynergyClientManager", "setSynergyRequest() error");
                return;
            }
            int i = synergyClientManager.e;
            if (i < 24) {
                Log.d("SynergyClientManager", "setSynergyRequest() New SDK but OS is Older mColorOSVersion: " + i);
                ArrayList arrayList = new ArrayList();
                arrayList.add("com.oplus.linker.synergy.fileshareengine.engine.FileShareEngineService");
                try {
                    r1.onEngineStartSucceed(arrayList);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            } else {
                try {
                    if (synergyClientManager.k && iSynergyCoreService.setSynergyClient(synergyClientManager.l)) {
                        synergyClientManager.k = false;
                    }
                    boolean synergyRequest2 = synergyClientManager.b.setSynergyRequest(synergyRequest, bundle, r1);
                    Log.i("SynergyClientManager", "setSynergyRequest() setResult: " + synergyRequest2 + "  mSetSynergyClientStubFlag: " + synergyClientManager.k);
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                }
            }
        }
    }
}
