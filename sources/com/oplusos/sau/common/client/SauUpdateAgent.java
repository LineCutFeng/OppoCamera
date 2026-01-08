package com.oplusos.sau.common.client;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.AndroidException;
import android.util.ArrayMap;
import android.util.Log;
import com.baidu.platform.comapi.UIMsg;
import com.oplus.aiunit.vision.caj;
import com.oplus.aiunit.vision.d8b;
import com.oplus.aiunit.vision.de3;
import com.oplus.aiunit.vision.h19;
import com.oplus.aiunit.vision.mz4;
import com.oplus.aiunit.vision.ogc;
import com.oplus.aiunit.vision.xr4;
import com.oplus.aiunit.vision.y7b;
import com.oplus.aiunit.vision.z3l;
import com.oplusos.sau.aidl.AppUpdateInfo;
import com.oplusos.sau.aidl.DataresUpdateInfo;
import com.oplusos.sau.aidl.a;
import com.oplusos.sau.aidl.b;
import java.util.List;

/* loaded from: classes4.dex */
public final class SauUpdateAgent {
    public static volatile SauUpdateAgent r;

    /* renamed from: a  reason: collision with root package name */
    public final Context f16243a;
    public com.oplusos.sau.aidl.a b;
    public boolean c;
    public y7b d;
    public y7b e;
    public d8b f;
    public final c g;
    public final ArrayMap h;
    public final ArrayMap i;
    public long j;
    public final String m;
    public final int n;
    public int k = 0;
    public int l = 0;
    public int o = -1;
    public final a p = new a();
    public final com.oplusos.sau.aidl.b q = new b();

    /* loaded from: classes4.dex */
    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            SauUpdateAgent sauUpdateAgent = SauUpdateAgent.this;
            sauUpdateAgent.k = 0;
            if (sauUpdateAgent.c) {
                z3l.a("SauUpdateAgent", "has bound, only return");
                return;
            }
            sauUpdateAgent.c = true;
            Message obtainMessage = sauUpdateAgent.g.obtainMessage(1005);
            obtainMessage.obj = iBinder;
            obtainMessage.sendToTarget();
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            z3l.a("SauUpdateAgent", "on services disconnected will unbind service");
            SauUpdateAgent sauUpdateAgent = SauUpdateAgent.this;
            sauUpdateAgent.b = null;
            sauUpdateAgent.c = false;
            sauUpdateAgent.g.removeMessages(1002);
        }
    }

    /* loaded from: classes4.dex */
    public class c extends Handler {
        public c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            long j;
            long j2;
            int i;
            int i2;
            int i3;
            if (message == null) {
                z3l.c("SauUpdateAgent", "message is null");
                return;
            }
            StringBuilder d = h19.d("msg=");
            d.append((String) caj.d.get(Integer.valueOf(message.what)));
            z3l.b("SauUpdateAgent", d.toString());
            int i4 = message.what;
            SauUpdateAgent sauUpdateAgent = SauUpdateAgent.this;
            if (i4 != 1002) {
                sauUpdateAgent.d();
            }
            com.oplusos.sau.aidl.a aVar = sauUpdateAgent.b;
            boolean z = true;
            if (aVar == null && 1002 != (i3 = message.what) && 1001 != i3 && 1005 != i3) {
                z3l.b("SauUpdateAgent", "service is null, will binder");
                int i5 = sauUpdateAgent.k;
                if (i5 < 10) {
                    sauUpdateAgent.k = i5 + 1;
                    sendEmptyMessage(1001);
                    Message obtainMessage = obtainMessage();
                    obtainMessage.what = message.what;
                    obtainMessage.obj = message.obj;
                    obtainMessage.arg1 = message.arg1;
                    obtainMessage.arg2 = message.arg2;
                    Bundle data = message.getData();
                    if (data != null) {
                        obtainMessage.setData(data);
                    }
                    sendMessageDelayed(obtainMessage, 500);
                    return;
                }
                z3l.c("SauUpdateAgent", "request time out");
                Object obj = message.obj;
                if (obj instanceof String) {
                    String str = (String) obj;
                    int i6 = message.what;
                    if (i6 != 2006) {
                        if (i6 != 3003) {
                            switch (i6) {
                                case 2001:
                                    y7b y7b = sauUpdateAgent.d;
                                    if (y7b != null) {
                                        y7b.onAppCheckUpdateResult(str, -32764);
                                        break;
                                    }
                                    break;
                                case 2002:
                                case 2003:
                                case 2004:
                                    break;
                                default:
                                    switch (i6) {
                                        case 2011:
                                            d8b d8b = sauUpdateAgent.f;
                                            if (d8b != null) {
                                                d8b.onDataresCheckUpdateResult(str, -32764);
                                                break;
                                            }
                                            break;
                                        case UIMsg.MsgDefine.MSG_ONLINE_UPDATA:
                                        case UIMsg.MsgDefine.MSG_ONLINE_DOWNLOAD:
                                        case 2014:
                                        case 2016:
                                            d8b d8b2 = sauUpdateAgent.f;
                                            if (d8b2 != null) {
                                                d8b2.onDataresUpdateDownloadSize(str, -1, -1, -1, -32764);
                                                break;
                                            }
                                            break;
                                        case 2015:
                                            d8b d8b3 = sauUpdateAgent.f;
                                            if (d8b3 != null) {
                                                d8b3.onDataresInstallResult(str, -32764);
                                                break;
                                            }
                                            break;
                                    }
                            }
                        } else {
                            y7b y7b2 = sauUpdateAgent.d;
                            if (y7b2 != null) {
                                y7b2.onAppInstallResult(str, -32764);
                            }
                        }
                    }
                    y7b y7b3 = sauUpdateAgent.d;
                    if (y7b3 != null) {
                        y7b3.onAppUpdateDownloadSize(str, -1, -1, -1, -32764);
                    }
                }
                sauUpdateAgent.k = 0;
            } else if (aVar != null || 1001 == (i2 = message.what) || 1005 == i2) {
                int i7 = sauUpdateAgent.o;
                if (i7 != -1 || (i = message.what) == 1002 || i == 1001 || i == 1003 || i == 1005 || sauUpdateAgent.l >= 6) {
                    int i8 = message.what;
                    a aVar2 = sauUpdateAgent.p;
                    com.oplusos.sau.aidl.b bVar = sauUpdateAgent.q;
                    Context context = sauUpdateAgent.f16243a;
                    switch (i8) {
                        case 1001:
                            Intent intent = new Intent(caj.f2698a);
                            Intent intent2 = new Intent("com.oplusos.sau.app_update");
                            intent.setPackage(caj.c);
                            intent2.setPackage("com.oplus.sau");
                            List<ResolveInfo> queryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
                            List<ResolveInfo> queryIntentServices2 = context.getPackageManager().queryIntentServices(intent2, 0);
                            if (queryIntentServices != null && queryIntentServices.size() > 0) {
                                Log.w("SauUpdateAgent", "is old sauBinderservice");
                                context.bindService(intent, aVar2, 1);
                                return;
                            } else if (queryIntentServices2 != null && queryIntentServices2.size() > 0) {
                                Log.w("SauUpdateAgent", "is new sauBinderservice ,reset description");
                                a.AbstractBinderC1066a.b();
                                b.a.b();
                                context.bindService(intent2, aVar2, 1);
                                return;
                            } else {
                                return;
                            }
                        case 1002:
                            if (aVar == null) {
                                Log.w("SauUpdateAgent", "service is null, when unbind, only return");
                                return;
                            }
                            try {
                                aVar.a(context.getPackageName(), bVar);
                            } catch (Exception e) {
                                StringBuilder d2 = h19.d("some thing error--");
                                d2.append(e.getMessage());
                                z3l.c("SauUpdateAgent", d2.toString());
                            }
                            try {
                                context.unbindService(aVar2);
                            } catch (Exception e2) {
                                StringBuilder d3 = h19.d("unbind service error--");
                                d3.append(e2.getMessage());
                                z3l.c("SauUpdateAgent", d3.toString());
                            }
                            sauUpdateAgent.b = null;
                            sauUpdateAgent.c = false;
                            return;
                        case 1003:
                            Object obj2 = message.obj;
                            if (obj2 instanceof String) {
                                int i9 = message.arg1;
                                int i10 = message.arg2;
                                if (((String) obj2).equals(context.getPackageName())) {
                                    sauUpdateAgent.o = i9;
                                    if ((i10 & 2) == 0) {
                                        z = false;
                                    }
                                    z3l.f12834a = z;
                                    return;
                                }
                                return;
                            }
                            return;
                        case 1004:
                            if (aVar == null) {
                                z3l.a("SauUpdateAgent", "mSauUpdateService is null");
                                return;
                            }
                            try {
                                aVar.b(context.getPackageName(), bVar);
                                z3l.a("SauUpdateAgent", "resetObserver : " + bVar);
                                return;
                            } catch (Exception e3) {
                                StringBuilder d4 = h19.d("The exception is ");
                                d4.append(e3.getMessage());
                                z3l.a("SauUpdateAgent", d4.toString());
                                return;
                            }
                        case 1005:
                            int i11 = sauUpdateAgent.n;
                            try {
                                sauUpdateAgent.b = a.AbstractBinderC1066a.a((IBinder) message.obj);
                                z3l.a("SauUpdateAgent", context.getPackageName() + " observer stub " + bVar);
                                sauUpdateAgent.b.b(context.getPackageName(), bVar);
                                StringBuilder sb = new StringBuilder("request check permission tid:");
                                sb.append(Thread.currentThread().getId());
                                z3l.a("SauUpdateAgent", sb.toString());
                                Log.i("SauUpdateAgent", context.getPackageName() + ", aarVersion=" + i11);
                                sauUpdateAgent.d();
                                sauUpdateAgent.b.c(context.getPackageName(), sauUpdateAgent.m, i11);
                                return;
                            } catch (Exception e4) {
                                Log.e("SauAar", "SauUpdateAgent: " + mz4.b(e4, h19.d("register observer failed:")));
                                return;
                            }
                        default:
                            switch (i8) {
                                case 2001:
                                    Object obj3 = message.obj;
                                    if (obj3 instanceof String) {
                                        String str2 = (String) obj3;
                                        int i12 = message.arg1;
                                        if (i7 == 0) {
                                            y7b y7b4 = sauUpdateAgent.d;
                                            if (y7b4 != null) {
                                                y7b4.onAppCheckUpdateResult(str2, -32765);
                                                return;
                                            }
                                            return;
                                        }
                                        try {
                                            Log.i("SauUpdateAgent", "request pkg " + str2 + ", flag=" + i12);
                                            com.oplusos.sau.aidl.a aVar3 = sauUpdateAgent.b;
                                            if (aVar3 == null) {
                                                y7b y7b5 = sauUpdateAgent.d;
                                                if (y7b5 != null) {
                                                    y7b5.onAppCheckUpdateResult(str2, -32764);
                                                }
                                                Log.i("SauUpdateAgent", "SauUpdateService is null");
                                                return;
                                            }
                                            aVar3.e(context.getPackageName(), str2, i12);
                                            return;
                                        } catch (RemoteException e5) {
                                            StringBuilder d5 = h19.d("the errorInfo is ");
                                            d5.append(e5.getMessage());
                                            Log.i("SauUpdateAgent", d5.toString());
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                case 2002:
                                    Object obj4 = message.obj;
                                    if (obj4 instanceof String) {
                                        String str3 = (String) obj4;
                                        int i13 = message.arg1 | Integer.MIN_VALUE;
                                        if (i7 == 0) {
                                            y7b y7b6 = sauUpdateAgent.d;
                                            if (y7b6 != null) {
                                                y7b6.onAppUpdateDownloadSize(str3, -1, -1, -1, -32765);
                                                return;
                                            }
                                            return;
                                        }
                                        try {
                                            if (aVar == null) {
                                                y7b y7b7 = sauUpdateAgent.d;
                                                if (y7b7 != null) {
                                                    y7b7.onAppUpdateDownloadSize(str3, -1, -1, -1, -32764);
                                                }
                                                Log.i("SauUpdateAgent", "SauUpdateService is null");
                                                return;
                                            }
                                            aVar.d(context.getPackageName(), str3, i13);
                                            return;
                                        } catch (RemoteException e6) {
                                            SauUpdateAgent.a(e6);
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                case 2003:
                                    Object obj5 = message.obj;
                                    if (obj5 instanceof String) {
                                        String str4 = (String) obj5;
                                        if (i7 == 0) {
                                            y7b y7b8 = sauUpdateAgent.d;
                                            if (y7b8 != null) {
                                                y7b8.onAppUpdateDownloadSize(str4, -1, -1, -1, -32765);
                                                return;
                                            }
                                            return;
                                        }
                                        try {
                                            if (aVar == null) {
                                                y7b y7b9 = sauUpdateAgent.d;
                                                if (y7b9 != null) {
                                                    y7b9.onAppUpdateDownloadSize(str4, -1, -1, -1, -32764);
                                                }
                                                Log.i("SauUpdateAgent", "SauUpdateService is null");
                                                return;
                                            }
                                            aVar.c(context.getPackageName(), str4);
                                            return;
                                        } catch (RemoteException e7) {
                                            SauUpdateAgent.a(e7);
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                case 2004:
                                    Object obj6 = message.obj;
                                    if (obj6 instanceof String) {
                                        String str5 = (String) obj6;
                                        if (i7 == 0) {
                                            y7b y7b10 = sauUpdateAgent.d;
                                            if (y7b10 != null) {
                                                y7b10.onAppUpdateDownloadSize(str5, -1, -1, -1, -32765);
                                                return;
                                            }
                                            return;
                                        }
                                        try {
                                            if (aVar == null) {
                                                y7b y7b11 = sauUpdateAgent.d;
                                                if (y7b11 != null) {
                                                    y7b11.onAppUpdateDownloadSize(str5, -1, -1, -1, -32764);
                                                }
                                                Log.i("SauUpdateAgent", "SauUpdateService is null");
                                                return;
                                            }
                                            aVar.e(context.getPackageName(), str5);
                                            return;
                                        } catch (RemoteException e8) {
                                            SauUpdateAgent.a(e8);
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                case 2005:
                                    Object obj7 = message.obj;
                                    if (obj7 instanceof String) {
                                        String str6 = (String) obj7;
                                        int i14 = message.arg1;
                                        if (i7 == 0) {
                                            y7b y7b12 = sauUpdateAgent.d;
                                            if (y7b12 != null) {
                                                y7b12.onAppInstallResult(str6, -32765);
                                                return;
                                            }
                                            return;
                                        }
                                        try {
                                            if (aVar == null) {
                                                y7b y7b13 = sauUpdateAgent.d;
                                                if (y7b13 != null) {
                                                    y7b13.onAppInstallResult(str6, -32764);
                                                }
                                                Log.i("SauUpdateAgent", "SauUpdateService is null");
                                                return;
                                            }
                                            aVar.f(context.getPackageName(), str6, i14);
                                            return;
                                        } catch (RemoteException e9) {
                                            SauUpdateAgent.a(e9);
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                case 2006:
                                    Object obj8 = message.obj;
                                    if (obj8 instanceof String) {
                                        String str7 = (String) obj8;
                                        if (i7 == 0) {
                                            y7b y7b14 = sauUpdateAgent.d;
                                            if (y7b14 != null) {
                                                y7b14.onAppUpdateDownloadSize(str7, -1, -1, -1, -32765);
                                                return;
                                            }
                                            return;
                                        }
                                        try {
                                            if (aVar == null) {
                                                y7b y7b15 = sauUpdateAgent.d;
                                                if (y7b15 != null) {
                                                    y7b15.onAppUpdateDownloadSize(str7, -1, -1, -1, -32764);
                                                }
                                                Log.i("SauUpdateAgent", "SauUpdateService is null");
                                                return;
                                            }
                                            aVar.f(context.getPackageName(), str7);
                                            return;
                                        } catch (RemoteException e10) {
                                            SauUpdateAgent.a(e10);
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                default:
                                    switch (i8) {
                                        case 2011:
                                            Object obj9 = message.obj;
                                            if (obj9 instanceof String) {
                                                String str8 = (String) obj9;
                                                int i15 = message.arg1;
                                                if (i7 == 0) {
                                                    d8b d8b4 = sauUpdateAgent.f;
                                                    if (d8b4 != null) {
                                                        d8b4.onDataresCheckUpdateResult(str8, -32765);
                                                        return;
                                                    }
                                                    return;
                                                }
                                                try {
                                                    z3l.a("SauUpdateAgent", "request bucode  " + str8 + ", flag=" + i15);
                                                    com.oplusos.sau.aidl.a aVar4 = sauUpdateAgent.b;
                                                    if (aVar4 == null) {
                                                        if (sauUpdateAgent.d != null) {
                                                            sauUpdateAgent.f.onDataresCheckUpdateResult(str8, -32764);
                                                        }
                                                        Log.i("SauUpdateAgent", "SauUpdateService is null");
                                                        return;
                                                    }
                                                    aVar4.a(context.getPackageName(), str8, i15);
                                                    return;
                                                } catch (RemoteException e11) {
                                                    SauUpdateAgent.a(e11);
                                                    return;
                                                }
                                            } else {
                                                return;
                                            }
                                        case UIMsg.MsgDefine.MSG_ONLINE_UPDATA:
                                            Object obj10 = message.obj;
                                            if (obj10 instanceof String) {
                                                String str9 = (String) obj10;
                                                int i16 = message.arg1;
                                                if (i7 == 0) {
                                                    d8b d8b5 = sauUpdateAgent.f;
                                                    if (d8b5 != null) {
                                                        d8b5.onDataresUpdateDownloadSize(str9, -1, -1, -1, -32765);
                                                        return;
                                                    }
                                                    return;
                                                }
                                                try {
                                                    if (aVar == null) {
                                                        if (sauUpdateAgent.d != null) {
                                                            sauUpdateAgent.f.onDataresUpdateDownloadSize(str9, -1, -1, -1, -32764);
                                                        }
                                                        Log.i("SauUpdateAgent", "SauUpdateService is null");
                                                        return;
                                                    }
                                                    aVar.b(context.getPackageName(), str9, i16);
                                                    return;
                                                } catch (RemoteException e12) {
                                                    SauUpdateAgent.a(e12);
                                                    return;
                                                }
                                            } else {
                                                return;
                                            }
                                        case UIMsg.MsgDefine.MSG_ONLINE_DOWNLOAD:
                                            Object obj11 = message.obj;
                                            if (obj11 instanceof String) {
                                                String str10 = (String) obj11;
                                                if (i7 == 0) {
                                                    d8b d8b6 = sauUpdateAgent.f;
                                                    if (d8b6 != null) {
                                                        d8b6.onDataresUpdateDownloadSize(str10, -1, -1, -1, -32765);
                                                        return;
                                                    }
                                                    return;
                                                }
                                                try {
                                                    if (aVar == null) {
                                                        if (sauUpdateAgent.d != null) {
                                                            sauUpdateAgent.f.onDataresUpdateDownloadSize(str10, -1, -1, -1, -32764);
                                                        }
                                                        Log.i("SauUpdateAgent", "SauUpdateService is null");
                                                        return;
                                                    }
                                                    aVar.d(context.getPackageName(), str10);
                                                    return;
                                                } catch (RemoteException e13) {
                                                    SauUpdateAgent.a(e13);
                                                    return;
                                                }
                                            } else {
                                                return;
                                            }
                                        case 2014:
                                            Object obj12 = message.obj;
                                            if (obj12 instanceof String) {
                                                String str11 = (String) obj12;
                                                if (i7 == 0) {
                                                    d8b d8b7 = sauUpdateAgent.f;
                                                    if (d8b7 != null) {
                                                        d8b7.onDataresUpdateDownloadSize(str11, -1, -1, -1, -32765);
                                                        return;
                                                    }
                                                    return;
                                                }
                                                try {
                                                    if (aVar == null) {
                                                        if (sauUpdateAgent.d != null) {
                                                            sauUpdateAgent.f.onDataresUpdateDownloadSize(str11, -1, -1, -1, -32764);
                                                        }
                                                        Log.i("SauUpdateAgent", "SauUpdateService is null");
                                                        return;
                                                    }
                                                    aVar.a(context.getPackageName(), str11);
                                                    return;
                                                } catch (RemoteException e14) {
                                                    SauUpdateAgent.a(e14);
                                                    return;
                                                }
                                            } else {
                                                return;
                                            }
                                        case 2015:
                                            Object obj13 = message.obj;
                                            if (obj13 instanceof String) {
                                                String str12 = (String) obj13;
                                                int i17 = message.arg1;
                                                if (i7 == 0) {
                                                    d8b d8b8 = sauUpdateAgent.f;
                                                    if (d8b8 != null) {
                                                        d8b8.onDataresInstallResult(str12, -32765);
                                                        return;
                                                    }
                                                    return;
                                                }
                                                try {
                                                    if (aVar == null) {
                                                        if (sauUpdateAgent.d != null) {
                                                            sauUpdateAgent.f.onDataresInstallResult(str12, -32764);
                                                        }
                                                        Log.i("SauUpdateAgent", "SauUpdateService is null");
                                                        return;
                                                    }
                                                    aVar.g(context.getPackageName(), str12, i17);
                                                    return;
                                                } catch (RemoteException e15) {
                                                    SauUpdateAgent.a(e15);
                                                    return;
                                                }
                                            } else {
                                                return;
                                            }
                                        case 2016:
                                            Object obj14 = message.obj;
                                            if (obj14 instanceof String) {
                                                String str13 = (String) obj14;
                                                if (i7 == 0) {
                                                    d8b d8b9 = sauUpdateAgent.f;
                                                    if (d8b9 != null) {
                                                        d8b9.onDataresUpdateDownloadSize(str13, -1, -1, -1, -32765);
                                                        return;
                                                    }
                                                    return;
                                                }
                                                try {
                                                    if (aVar == null) {
                                                        if (sauUpdateAgent.d != null) {
                                                            sauUpdateAgent.f.onDataresUpdateDownloadSize(str13, -1, -1, -1, -32764);
                                                        }
                                                        Log.i("SauUpdateAgent", "SauUpdateService is null");
                                                        return;
                                                    }
                                                    aVar.b(context.getPackageName(), str13);
                                                    return;
                                                } catch (RemoteException e16) {
                                                    SauUpdateAgent.a(e16);
                                                    return;
                                                }
                                            } else {
                                                return;
                                            }
                                        default:
                                            ArrayMap arrayMap = sauUpdateAgent.h;
                                            switch (i8) {
                                                case 3001:
                                                    Object obj15 = message.obj;
                                                    if (obj15 instanceof String) {
                                                        String str14 = (String) obj15;
                                                        int i18 = message.arg1;
                                                        y7b y7b16 = sauUpdateAgent.d;
                                                        if (y7b16 != null) {
                                                            y7b16.onAppCheckUpdateResult(str14, i18);
                                                        }
                                                        y7b y7b17 = sauUpdateAgent.e;
                                                        if (y7b17 != null) {
                                                            y7b17.onAppCheckUpdateResult(str14, i18);
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    return;
                                                case 3002:
                                                    Object obj16 = message.obj;
                                                    if (obj16 instanceof String) {
                                                        String str15 = (String) obj16;
                                                        Bundle data2 = message.getData();
                                                        if (data2 != null) {
                                                            long j3 = data2.getLong("currentSize");
                                                            long j4 = data2.getLong("totalSize");
                                                            long j5 = data2.getLong("speed");
                                                            int i19 = data2.getInt("status");
                                                            AppUpdateInfo appUpdateInfo = (AppUpdateInfo) arrayMap.get(str15);
                                                            if (appUpdateInfo != null) {
                                                                appUpdateInfo.h = j3;
                                                                appUpdateInfo.j = j5;
                                                                appUpdateInfo.e = i19;
                                                            }
                                                            y7b y7b18 = sauUpdateAgent.d;
                                                            if (y7b18 != null) {
                                                                j2 = j5;
                                                                j = j3;
                                                                y7b18.onAppUpdateDownloadSize(str15, j3, j4, j2, i19);
                                                            } else {
                                                                j2 = j5;
                                                                j = j3;
                                                            }
                                                            y7b y7b19 = sauUpdateAgent.e;
                                                            if (y7b19 != null) {
                                                                y7b19.onAppUpdateDownloadSize(str15, j, j4, j2, i19);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    return;
                                                case 3003:
                                                    Object obj17 = message.obj;
                                                    if (obj17 instanceof String) {
                                                        String str16 = (String) obj17;
                                                        int i20 = message.arg1;
                                                        arrayMap.remove(str16);
                                                        y7b y7b20 = sauUpdateAgent.d;
                                                        if (y7b20 != null) {
                                                            y7b20.onAppInstallResult(str16, i20);
                                                        }
                                                        y7b y7b21 = sauUpdateAgent.e;
                                                        if (y7b21 != null) {
                                                            y7b21.onAppInstallResult(str16, i20);
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    return;
                                                case 3004:
                                                    Object obj18 = message.obj;
                                                    if (obj18 instanceof AppUpdateInfo) {
                                                        AppUpdateInfo appUpdateInfo2 = new AppUpdateInfo((AppUpdateInfo) obj18);
                                                        arrayMap.put(appUpdateInfo2.k, appUpdateInfo2);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    ArrayMap arrayMap2 = sauUpdateAgent.i;
                                                    switch (i8) {
                                                        case 3011:
                                                            Object obj19 = message.obj;
                                                            if (obj19 instanceof String) {
                                                                String str17 = (String) obj19;
                                                                int i21 = message.arg1;
                                                                d8b d8b10 = sauUpdateAgent.f;
                                                                if (d8b10 != null) {
                                                                    d8b10.onDataresCheckUpdateResult(str17, i21);
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            return;
                                                        case 3012:
                                                            Object obj20 = message.obj;
                                                            if (obj20 instanceof String) {
                                                                String str18 = (String) obj20;
                                                                Bundle data3 = message.getData();
                                                                if (data3 != null) {
                                                                    long j6 = data3.getLong("currentSize");
                                                                    long j7 = data3.getLong("totalSize");
                                                                    long j8 = data3.getLong("speed");
                                                                    int i22 = data3.getInt("status");
                                                                    DataresUpdateInfo dataresUpdateInfo = (DataresUpdateInfo) arrayMap2.get(str18);
                                                                    if (dataresUpdateInfo != null) {
                                                                        dataresUpdateInfo.d = j6;
                                                                        dataresUpdateInfo.f = j8;
                                                                    }
                                                                    d8b d8b11 = sauUpdateAgent.f;
                                                                    if (d8b11 != null) {
                                                                        d8b11.onDataresUpdateDownloadSize(str18, j6, j7, j8, i22);
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            return;
                                                        case 3013:
                                                            Object obj21 = message.obj;
                                                            if (obj21 instanceof String) {
                                                                String str19 = (String) obj21;
                                                                int i23 = message.arg1;
                                                                arrayMap.remove(str19);
                                                                d8b d8b12 = sauUpdateAgent.f;
                                                                if (d8b12 != null) {
                                                                    d8b12.onDataresInstallResult(str19, i23);
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            return;
                                                        case 3014:
                                                            Object obj22 = message.obj;
                                                            if (obj22 instanceof DataresUpdateInfo) {
                                                                DataresUpdateInfo dataresUpdateInfo2 = new DataresUpdateInfo((DataresUpdateInfo) obj22);
                                                                StringBuilder d6 = h19.d("busCod=");
                                                                d6.append(dataresUpdateInfo2.f16238a);
                                                                d6.append(", localInfo=");
                                                                d6.append(dataresUpdateInfo2);
                                                                z3l.a("SauUpdateAgent", d6.toString());
                                                                arrayMap2.put(dataresUpdateInfo2.f16238a, dataresUpdateInfo2);
                                                                return;
                                                            }
                                                            return;
                                                        default:
                                                            return;
                                                    }
                                            }
                                    }
                            }
                    }
                } else {
                    z3l.b("SauUpdateAgent", "permission check has not finish, try latter");
                    sauUpdateAgent.l++;
                    Message obtainMessage2 = obtainMessage();
                    obtainMessage2.what = message.what;
                    obtainMessage2.obj = message.obj;
                    obtainMessage2.arg1 = message.arg1;
                    obtainMessage2.arg2 = message.arg2;
                    Bundle data4 = message.getData();
                    if (data4 != null) {
                        obtainMessage2.setData(data4);
                    }
                    sendMessageDelayed(obtainMessage2, 500);
                }
            } else {
                z3l.c("SauUpdateAgent", "service is null");
            }
        }
    }

    public SauUpdateAgent(Context context, y7b y7b, d8b d8b) {
        int i = 0;
        String str = "";
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            str = applicationInfo.metaData.getString("update_identifier");
            i = applicationInfo.metaData.getInt("sau_aar_version_code");
        } catch (PackageManager.NameNotFoundException e) {
            a(e);
        }
        this.f16243a = context.getApplicationContext();
        this.d = y7b;
        this.f = d8b;
        this.m = str;
        this.n = i;
        HandlerThread a2 = de3.a("sauAar");
        if (a2.getLooper() != null) {
            this.g = new c(a2.getLooper());
        }
        this.h = new ArrayMap();
        this.i = new ArrayMap();
    }

    public static void a(AndroidException androidException) {
        StringBuilder d = h19.d("the errorInfo is ");
        d.append(androidException.getMessage());
        z3l.a("SauUpdateAgent", d.toString());
    }

    public static SauUpdateAgent e(Context context, y7b y7b) {
        if (r == null) {
            synchronized (SauUpdateAgent.class) {
                if (r == null) {
                    r = new SauUpdateAgent(context, y7b, null);
                }
            }
        }
        if (y7b != null) {
            r.d = y7b;
        }
        return r;
    }

    public final boolean b() {
        Context context = this.f16243a;
        try {
            if (context.getPackageManager().getPackageInfo(caj.c, 0).getLongVersionCode() >= 20) {
                return true;
            }
            return false;
        } catch (PackageManager.NameNotFoundException e) {
            z3l.a("SauUpdateAgent", "not support old sau");
            a(e);
            try {
                if (context.getPackageManager().getPackageInfo("com.oplus.sau", 0) != null) {
                    return true;
                }
                return false;
            } catch (PackageManager.NameNotFoundException e2) {
                z3l.c("SauUpdateAgent", " not support oplus sau");
                a(e2);
                return false;
            }
        }
    }

    public final int c(String str) {
        AppUpdateInfo appUpdateInfo = (AppUpdateInfo) this.h.get(str);
        if (appUpdateInfo != null) {
            return appUpdateInfo.f16237a;
        }
        return -1;
    }

    public final void d() {
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.j;
        if (j < 0) {
            this.j = currentTimeMillis;
        } else if (j > 240000) {
            this.j = currentTimeMillis;
            z3l.a("SauUpdateAgent", "next unbind message excute after 300000 ms");
            c cVar = this.g;
            cVar.removeMessages(1002);
            cVar.sendEmptyMessageDelayed(1002, 300000);
        }
    }

    public final boolean f(String str) {
        int i;
        AppUpdateInfo appUpdateInfo = (AppUpdateInfo) this.h.get(str);
        if (appUpdateInfo == null || (((i = appUpdateInfo.e) != 8 && i != 32) || !appUpdateInfo.b())) {
            return false;
        }
        return true;
    }

    /* loaded from: classes4.dex */
    public class b extends b.a {
        public b() {
        }

        @Override // com.oplusos.sau.aidl.b
        public void a(String str, int i, String str2) {
            StringBuilder b = xr4.b("in aar: callerPkgName=", str, ", permission result= ", i, ", controlString=");
            b.append(str2);
            z3l.a("SauUpdateAgent", b.toString());
            Message obtainMessage = SauUpdateAgent.this.g.obtainMessage(1003);
            obtainMessage.obj = str;
            obtainMessage.arg1 = i;
            try {
                obtainMessage.arg2 = Integer.parseInt(str2);
            } catch (Exception e) {
                obtainMessage.arg2 = 0;
                z3l.c("SauUpdateAgent", e.getMessage() + ", " + str2);
            }
            obtainMessage.sendToTarget();
        }

        @Override // com.oplusos.sau.aidl.b
        public void b(String str, long j, long j2, long j3, int i) {
            StringBuilder sb = new StringBuilder("in aar: update download pkg=");
            sb.append(str);
            sb.append(",curentSize=");
            sb.append(j);
            ogc.b(sb, ", totalSize=", j2, ", speed=");
            sb.append(j3);
            sb.append(", status=");
            sb.append(i);
            z3l.a("SauUpdateAgent", sb.toString());
            Message obtainMessage = SauUpdateAgent.this.g.obtainMessage(3002);
            obtainMessage.obj = str;
            Bundle bundle = new Bundle();
            bundle.putLong("currentSize", j);
            bundle.putLong("totalSize", j2);
            bundle.putLong("speed", j3);
            bundle.putInt("status", i);
            obtainMessage.setData(bundle);
            obtainMessage.sendToTarget();
        }

        @Override // com.oplusos.sau.aidl.b
        public void c(String str, int i) {
            z3l.a("SauUpdateAgent", "in aar: busCode=" + str + ", result = " + i);
            Message obtainMessage = SauUpdateAgent.this.g.obtainMessage(3011);
            obtainMessage.obj = str;
            obtainMessage.arg1 = i;
            obtainMessage.sendToTarget();
        }

        @Override // com.oplusos.sau.aidl.b
        public void d(String str, int i) {
            z3l.a("SauUpdateAgent", "in aar: install pkg=" + str + ", result=" + i);
            Message obtainMessage = SauUpdateAgent.this.g.obtainMessage(3003);
            obtainMessage.obj = str;
            obtainMessage.arg1 = i;
            obtainMessage.sendToTarget();
        }

        @Override // com.oplusos.sau.aidl.b
        public void b(String str, int i) {
            z3l.a("SauUpdateAgent", "in aar: install busCode=" + str + ", result=" + i);
            Message obtainMessage = SauUpdateAgent.this.g.obtainMessage(3013);
            obtainMessage.obj = str;
            obtainMessage.arg1 = i;
            obtainMessage.sendToTarget();
        }

        @Override // com.oplusos.sau.aidl.b
        public void a(String str, int i) {
            z3l.a("SauUpdateAgent", "in aar: packageName=" + str + ", result = " + i);
            Message obtainMessage = SauUpdateAgent.this.g.obtainMessage(3001);
            obtainMessage.obj = str;
            obtainMessage.arg1 = i;
            obtainMessage.sendToTarget();
        }

        @Override // com.oplusos.sau.aidl.b
        public void a(String str, AppUpdateInfo appUpdateInfo) {
            Message obtainMessage = SauUpdateAgent.this.g.obtainMessage(3004);
            obtainMessage.obj = appUpdateInfo;
            obtainMessage.sendToTarget();
        }

        @Override // com.oplusos.sau.aidl.b.a, android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // com.oplusos.sau.aidl.b
        public void a(String str, DataresUpdateInfo dataresUpdateInfo) {
            z3l.a("SauUpdateAgent", "in aar: busCode=" + str + ", info=" + dataresUpdateInfo + ", info_flag=" + dataresUpdateInfo.h);
            Message obtainMessage = SauUpdateAgent.this.g.obtainMessage(3014);
            obtainMessage.obj = dataresUpdateInfo;
            obtainMessage.sendToTarget();
        }

        @Override // com.oplusos.sau.aidl.b
        public void a(String str, long j, long j2, long j3, int i) {
            StringBuilder sb = new StringBuilder("in aar: update download busCode=");
            sb.append(str);
            sb.append(",curentSize=");
            sb.append(j);
            ogc.b(sb, ", totalSize=", j2, ", speed=");
            sb.append(j3);
            sb.append(", status=");
            sb.append(i);
            z3l.a("SauUpdateAgent", sb.toString());
            Message obtainMessage = SauUpdateAgent.this.g.obtainMessage(3012);
            obtainMessage.obj = str;
            Bundle bundle = new Bundle();
            bundle.putLong("currentSize", j);
            bundle.putLong("totalSize", j2);
            bundle.putLong("speed", j3);
            bundle.putInt("status", i);
            obtainMessage.setData(bundle);
            obtainMessage.sendToTarget();
        }
    }
}
