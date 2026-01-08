package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.google.gson.Gson;
import com.oplus.aiunit.vision.ay9;
import com.oplus.cast.service.sdk.IHeyCastService;
import com.oplus.cast.service.sdk.router.OCCastModeFlagListener;
import com.oplus.cast.service.sdk.router.OCContextDataSource;
import com.oplus.cast.service.sdk.router.OCDeviceConnectListener;
import com.oplus.cast.service.sdk.router.OCDeviceControlListener;
import com.oplus.cast.service.sdk.router.OCDeviceSearchListener;
import com.oplus.cast.service.sdk.router.OCPermissionResultListener;
import com.oplus.cast.service.sdk.router.OCPrivacyAndPermissionListener;
import com.oplus.cast.service.sdk.router.OCRemotePlayListener;
import com.oplus.cast.service.sdk.router.OCScreenRecordAuthorizeCallback;
import com.oplus.cast.service.sdk.router.OCSynergyCmdListener;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: HeyCastClientManager.java */
/* loaded from: classes7.dex */
public final class ox9 {
    public final Context k;
    public IHeyCastService l;
    public IBinder m;
    public boolean n;

    /* renamed from: a  reason: collision with root package name */
    public final OCContextDataSource f8263a = new OCContextDataSource();
    public final OCDeviceSearchListener b = new OCDeviceSearchListener();
    public final OCDeviceConnectListener c = new OCDeviceConnectListener();
    public final OCDeviceControlListener d = new OCDeviceControlListener();
    public final OCPermissionResultListener e = new OCPermissionResultListener();
    public final OCCastModeFlagListener f = new OCCastModeFlagListener();
    public final OCPrivacyAndPermissionListener g = new OCPrivacyAndPermissionListener();
    public px9 h = null;
    public final OCRemotePlayListener i = new OCRemotePlayListener();
    public final OCSynergyCmdListener j = new OCSynergyCmdListener();
    public final a o = new a();

    /* compiled from: HeyCastClientManager.java */
    /* loaded from: classes7.dex */
    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Log.d("CastClientManager", "onServiceConnected");
            IHeyCastService asInterface = IHeyCastService.Stub.asInterface(iBinder);
            ox9 ox9 = ox9.this;
            ox9.l = asInterface;
            ox9.m = iBinder;
            ox9.n = true;
            try {
                ox9.l.registerPermissionResultListener(ox9.e);
                ox9.l.registerPrivacyAndPermissionListener(ox9.g);
            } catch (RemoteException e) {
                Log.e("CastClientManager", "e:" + e.getLocalizedMessage());
            }
            px9 px9 = ox9.h;
            if (px9 != null) {
                px9.onOpen();
            } else {
                Log.e("CastClientManager", "CastClientManagerDelegate not register");
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            Log.d("CastClientManager", "onServiceDisconnected");
            ox9 ox9 = ox9.this;
            ox9.l = null;
            ox9.n = false;
            px9 px9 = ox9.h;
            if (px9 != null) {
                px9.onClose();
            } else {
                Log.e("CastClientManager", "CastClientManagerDelegate not register");
            }
        }
    }

    public ox9(Context context) {
        new OCScreenRecordAuthorizeCallback();
        Log.d("CastClientManager", "new CastClientManager");
        this.k = context;
    }

    public final void a(int i, Bundle bundle) {
        Log.d("CastClientManager", "changeCastMode");
        IHeyCastService iHeyCastService = this.l;
        if (iHeyCastService == null) {
            Log.e("CastClientManager", "changeCastMode mService == null");
            return;
        }
        try {
            iHeyCastService.changeCastMode(i, bundle);
        } catch (RemoteException e) {
            Log.e("CastClientManager", "catch changeCastMode exception:" + e.getMessage());
        }
    }

    public final boolean b() {
        Log.d("CastClientManager", "checkHasAgreePrivacy ");
        IHeyCastService iHeyCastService = this.l;
        if (iHeyCastService == null) {
            Log.w("CastClientManager", "checkHasAgreePrivacy service is null");
            return false;
        }
        try {
            return iHeyCastService.checkHasAgreePrivacy();
        } catch (RemoteException e) {
            Log.d("CastClientManager", "e:" + e.getLocalizedMessage());
            return false;
        }
    }

    public final boolean c() {
        Log.d("CastClientManager", "checkHasPermission ");
        IHeyCastService iHeyCastService = this.l;
        if (iHeyCastService == null) {
            return false;
        }
        try {
            return iHeyCastService.checkHasPermission();
        } catch (RemoteException e) {
            Log.e("CastClientManager", "e:" + e.getLocalizedMessage());
            return false;
        }
    }

    public final synchronized void d() {
        Log.d("CastClientManager", "close mIsBind:" + this.n);
        if (this.n) {
            try {
                this.l.unregisterDataSourceListener(this.f8263a);
                this.l.unregisterConnectStateListener(this.c);
                this.l.unregisterDeviceSearchListener(this.b);
                this.l.unregisterControlListener(this.d);
                this.l.unregisterPermissionResultListener(this.e);
                this.l.unregisterCastModeFlagListener(this.f);
                this.l.unregisterPrivacyAndPermissionListener(this.g);
                this.l.unregisterRemotePlayListener(this.i);
                this.l.unregisterSynergyCmdListener(this.j);
            } catch (RemoteException e) {
                Log.e("CastClientManager", "e:" + e.getLocalizedMessage());
            }
            this.n = false;
            this.k.unbindService(this.o);
        } else {
            Log.e("CastClientManager", "is closing");
        }
    }

    public final void e(int i) {
        OCRemotePlayListener oCRemotePlayListener = this.i;
        Log.d("CastClientManager", "initSdk");
        IHeyCastService iHeyCastService = this.l;
        if (iHeyCastService != null) {
            try {
                iHeyCastService.initSdk(i);
                this.l.registerDataSourceListener(this.f8263a);
                this.l.registerConnectStateListener(this.c);
                this.l.registerDeviceSearchListener(this.b);
                this.l.registerControlListener(this.d);
                this.l.registerCastModeFlagListener(this.f);
                if (oCRemotePlayListener.getRemotePlayListener() != null) {
                    this.l.registerRemotePlayListener(oCRemotePlayListener);
                }
                this.j.getSynergyCmdListener();
            } catch (RemoteException e) {
                Log.e("CastClientManager", "e:" + e.getLocalizedMessage());
            }
        }
    }

    public final void f(IBinder.DeathRecipient deathRecipient) {
        Log.d("CastClientManager", "linkToDeath");
        if (this.l != null && this.m != null) {
            try {
                Log.d("CastClientManager", "linkToDeath");
                this.m.linkToDeath(deathRecipient, 0);
            } catch (RemoteException e) {
                Log.e("CastClientManager", "e:" + e.getLocalizedMessage());
            }
        }
    }

    public final void g() {
        Log.d("CastClientManager", "open " + this.l);
        if (this.h == null) {
            Log.d("CastClientManager", "not register HeyCastClientManagerDelegate");
        } else if (!this.n || this.l == null) {
            Log.d("CastClientManager", "open bind");
            Intent intent = new Intent();
            intent.setAction("com.oplus.cast.service.command");
            intent.setPackage("com.oplus.cast");
            this.k.bindService(intent, this.o, 1);
        } else {
            Log.d("CastClientManager", "open callback now");
            this.h.onOpen();
        }
    }

    public final int h() {
        Log.d("CastClientManager", "queryCurrentCastMode");
        IHeyCastService iHeyCastService = this.l;
        if (iHeyCastService == null) {
            Log.e("CastClientManager", "queryCurrentCastMode mService == null");
            return -1;
        }
        try {
            return iHeyCastService.queryCurrentCastMode();
        } catch (RemoteException e) {
            Log.e("CastClientManager", "catch queryCurrentCastMode exception:" + e.getMessage());
            return -1;
        }
    }

    public final void i(ph5 ph5) {
        StringBuilder sb = new StringBuilder("registerConnectStateListener DeviceConnectListener:");
        sb.append(ph5);
        sb.append(" cast listener:");
        OCDeviceConnectListener oCDeviceConnectListener = this.c;
        sb.append(oCDeviceConnectListener);
        Log.d("CastClientManager", sb.toString());
        oCDeviceConnectListener.setDeviceConnectListener(ph5);
    }

    public final void j(ay9.f fVar) {
        StringBuilder sb = new StringBuilder("registerControlListener DeviceControlListener:");
        sb.append(fVar);
        sb.append(" cast listener:");
        OCDeviceControlListener oCDeviceControlListener = this.d;
        sb.append(oCDeviceControlListener);
        Log.d("CastClientManager", sb.toString());
        oCDeviceControlListener.setDeviceControlListener(fVar);
    }

    public final void k(px9 px9) {
        Log.d("CastClientManager", "registerDelegate HeyCastClientManagerDelegate:" + px9 + " cast listener:" + this.h);
        Log.d("CastClientManager", "registerDelegate");
        this.h = px9;
    }

    public final long l(jdl jdl, Bundle bundle) {
        Log.d("CastClientManager", "sendStreamPlay");
        long j = -1;
        if (this.l == null || !this.n) {
            Log.e("CastClientManager", "sendStreamPlay failed: service unbind");
            return -1;
        } else if (this.i.getRemotePlayListener() == null) {
            Log.e("CastClientManager", "sendStreamPlay failed: listener is null");
            return -1;
        } else {
            try {
                String a2 = jdl.a();
                j = this.l.getRequestId(a2);
                Log.d("CastClientManager", "sendStreamPlay cpName:" + a2 + ", requestId:" + j);
                JSONObject jSONObject = new JSONObject(new Gson().toJson(jdl));
                jSONObject.put("requestId", j);
                this.l.sendStreamPlay(jSONObject.toString(), bundle);
                return j;
            } catch (RemoteException | JSONException e) {
                df1.a(e, new StringBuilder("catch sendStreamPlay exception:"), "CastClientManager");
                return j;
            }
        }
    }

    public final void m() {
        Log.d("CastClientManager", "startSearch 1");
        IHeyCastService iHeyCastService = this.l;
        if (iHeyCastService != null) {
            try {
                iHeyCastService.startSearch(1);
            } catch (RemoteException e) {
                Log.e("CastClientManager", "e:" + e.getLocalizedMessage());
            }
        }
    }

    public final void n() {
        Log.d("CastClientManager", "stop ");
        IHeyCastService iHeyCastService = this.l;
        if (iHeyCastService != null) {
            try {
                iHeyCastService.stop();
            } catch (RemoteException e) {
                Log.e("CastClientManager", "e:" + e.getLocalizedMessage());
            }
        }
    }

    public final void o(ph5 ph5) {
        StringBuilder sb = new StringBuilder("unregisterConnectStateListener DeviceConnectListener:");
        sb.append(ph5);
        sb.append(" cast listener:");
        OCDeviceConnectListener oCDeviceConnectListener = this.c;
        sb.append(oCDeviceConnectListener);
        Log.d("CastClientManager", sb.toString());
        oCDeviceConnectListener.setDeviceConnectListener(null);
    }

    public final void p(px9 px9) {
        Log.d("CastClientManager", "unregisterDelegate HeyCastClientManagerDelegate:" + px9 + " cast listener:" + this.h);
        Log.d("CastClientManager", "unregisterDelegate");
        this.h = null;
    }

    public final void q(i4b i4b) {
        StringBuilder sb = new StringBuilder("unregisterDeviceSearchListener DeviceSearchListener:");
        sb.append(i4b);
        sb.append(" cast listener:");
        OCDeviceSearchListener oCDeviceSearchListener = this.b;
        sb.append(oCDeviceSearchListener);
        Log.d("CastClientManager", sb.toString());
        oCDeviceSearchListener.setDeviceSearchListener(null);
    }
}
