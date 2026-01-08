package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.heytap.usercenter.accountsdk.utils.StatusCodeUtil;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig;
import com.platform.usercenter.tools.device.OpenIDHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: BaseHelper.java */
/* loaded from: classes3.dex */
public class aho {
    public bho f;
    public HandlerThread g;
    public Context h;

    /* renamed from: a  reason: collision with root package name */
    public volatile IInterface f1936a = null;
    public String b = null;
    public String c = null;
    public final Object d = new Object();
    public ServiceConnection e = null;
    public boolean i = false;
    public final a j = new a();

    /* compiled from: BaseHelper.java */
    /* loaded from: classes3.dex */
    public class a implements IBinder.DeathRecipient {
        public a() {
        }

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            Log.e("IDHelper", "1029");
            if (aho.this.f1936a != null) {
                aho.this.f1936a.asBinder().unlinkToDeath(aho.this.j, 0);
                aho.this.f1936a = null;
            }
        }
    }

    public Intent a() {
        throw null;
    }

    public void b(Context context, String str, String str2) {
        throw null;
    }

    public final synchronized void c(Context context, List<String> list, boolean z) {
        int i;
        boolean z2;
        if (this.f == null) {
            HandlerThread handlerThread = new HandlerThread("GetIDWorkThread");
            this.g = handlerThread;
            handlerThread.start();
            this.f = new bho(this, this.g.getLooper());
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (z) {
                z2 = e(str);
            } else {
                z2 = d(str);
            }
            if (!z2) {
                arrayList.add(str);
            }
        }
        if (!arrayList.isEmpty()) {
            if (TextUtils.isEmpty(this.b)) {
                this.b = context.getPackageName();
            }
            if (TextUtils.isEmpty(this.c)) {
                this.c = ugo.a(context, this.b);
            }
            if (this.f1936a == null) {
                try {
                    if (!this.h.bindService(a(), this.e, 1)) {
                        Log.e("IDHelper", "1007");
                    } else if (this.f1936a == null) {
                        synchronized (this.d) {
                            try {
                                try {
                                    if (this.f1936a == null) {
                                        this.d.wait(SDKConfig.CWR_TIME);
                                    }
                                } catch (InterruptedException e) {
                                    d65.d("1006", e);
                                }
                            } catch (Exception e2) {
                                d65.d("1057", e2);
                            }
                        }
                    }
                } catch (Exception e3) {
                    d65.d("1008", e3);
                }
            }
            if (this.f1936a == null) {
                Log.e("IDHelper", StatusCodeUtil.ERROR_CODE_IPC);
            } else {
                bho bho = this.f;
                if (bho != null) {
                    bho.removeMessages(2);
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    synchronized (this.d) {
                        bho bho2 = this.f;
                        if (bho2 != null) {
                            Message obtainMessage = bho2.obtainMessage();
                            if (str2.equals("RESET_OUID")) {
                                obtainMessage.what = 3;
                            } else {
                                obtainMessage.what = 1;
                            }
                            Bundle bundle = new Bundle();
                            bundle.putString("IdType", str2);
                            obtainMessage.setData(bundle);
                            this.f.sendMessage(obtainMessage);
                        }
                        long uptimeMillis = SystemClock.uptimeMillis();
                        if (str2.equals(OpenIDHelper.DUID)) {
                            i = 5000;
                        } else {
                            i = 2000;
                        }
                        try {
                            this.d.wait((long) i);
                        } catch (InterruptedException e4) {
                            d65.d("1022", e4);
                        } catch (Exception e5) {
                            d65.d("1058", e5);
                        }
                        if (SystemClock.uptimeMillis() - uptimeMillis > ((long) i)) {
                            Log.e("IDHelper", "1023");
                        }
                    }
                }
                bho bho3 = this.f;
                if (bho3 != null) {
                    Message obtainMessage2 = bho3.obtainMessage();
                    obtainMessage2.what = 2;
                    this.f.sendMessageDelayed(obtainMessage2, 300000);
                }
            }
        }
    }

    public boolean d(String str) {
        throw null;
    }

    public boolean e(String str) {
        throw null;
    }

    public String f(String str) {
        throw null;
    }
}
