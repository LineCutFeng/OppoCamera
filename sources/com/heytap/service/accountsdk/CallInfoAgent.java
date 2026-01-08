package com.heytap.service.accountsdk;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.util.Log;
import com.google.protobuf.DescriptorProtos;
import com.nearme.aidl.IAskToken;
import com.nearme.aidl.IAskTokenByAppCode;
import com.nearme.aidl.ICallBack;
import com.nearme.aidl.UserEntity;
import com.platform.usercenter.basic.provider.UCCommonXor8Provider;

/* loaded from: classes6.dex */
public final class CallInfoAgent {
    public static Handler h;
    public static IAskToken i;
    public static IAskTokenByAppCode j;

    /* renamed from: a  reason: collision with root package name */
    public final Context f1557a;
    public d d;
    public c f;
    public final Integer b = Integer.valueOf((int) DescriptorProtos.Edition.EDITION_99999_TEST_ONLY_VALUE);
    public final ICallBack.Stub c = new ICallBack.Stub() { // from class: com.heytap.service.accountsdk.CallInfoAgent.1
        @Override // com.nearme.aidl.ICallBack
        public void myStartActivity(String str, String str2) {
            Intent intent = new Intent(str2);
            intent.setPackage(str);
            intent.setFlags(536870912);
            if (!(CallInfoAgent.this.f1557a instanceof Activity)) {
                intent.addFlags(268435456);
            }
            CallInfoAgent.this.f1557a.startActivity(intent);
        }
    };
    public final a e = new a();
    public final b g = new b();

    /* loaded from: classes6.dex */
    public class c extends Thread {

        /* renamed from: a  reason: collision with root package name */
        public final int f1560a;
        public final String b;

        public c(int i, String str) {
            this.f1560a = 0;
            this.f1560a = i;
            this.b = str;
        }

        /* JADX WARNING: Removed duplicated region for block: B:31:0x0091  */
        /* JADX WARNING: Removed duplicated region for block: B:35:0x00a0  */
        @Override // java.lang.Thread, java.lang.Runnable
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void run() {
            /*
                r5 = this;
                com.heytap.service.accountsdk.CallInfoAgent r0 = com.heytap.service.accountsdk.CallInfoAgent.this
                java.lang.Integer r0 = r0.b
                monitor-enter(r0)
                com.nearme.aidl.IAskTokenByAppCode r1 = com.heytap.service.accountsdk.CallInfoAgent.j     // Catch: all -> 0x00a8
                if (r1 != 0) goto L_0x0015
                com.heytap.service.accountsdk.CallInfoAgent r1 = com.heytap.service.accountsdk.CallInfoAgent.this     // Catch: InterruptedException -> 0x0011, all -> 0x00a8
                java.lang.Integer r1 = r1.b     // Catch: InterruptedException -> 0x0011, all -> 0x00a8
                r1.wait()     // Catch: InterruptedException -> 0x0011, all -> 0x00a8
                goto L_0x0015
            L_0x0011:
                r1 = move-exception
                r1.printStackTrace()     // Catch: all -> 0x00a8
            L_0x0015:
                monitor-exit(r0)     // Catch: all -> 0x00a8
                com.nearme.aidl.UserEntity r0 = new com.nearme.aidl.UserEntity
                r0.<init>()
                int r1 = r5.f1560a
                r2 = 1
                r3 = 0
                if (r1 == r2) goto L_0x0066
                r2 = 2
                if (r1 == r2) goto L_0x0047
                r2 = 3
                if (r1 == r2) goto L_0x0028
                goto L_0x008a
            L_0x0028:
                com.heytap.service.accountsdk.CallInfoAgent r0 = com.heytap.service.accountsdk.CallInfoAgent.this
                java.lang.String r1 = r5.b
                r0.getClass()
                com.nearme.aidl.IAskTokenByAppCode r2 = com.heytap.service.accountsdk.CallInfoAgent.j     // Catch: Exception -> 0x0043
                com.nearme.aidl.ICallBack$Stub r4 = r0.c     // Catch: Exception -> 0x0043
                r2.registerCallback(r4)     // Catch: Exception -> 0x0043
                com.nearme.aidl.IAskTokenByAppCode r2 = com.heytap.service.accountsdk.CallInfoAgent.j     // Catch: Exception -> 0x0043
                android.content.Context r0 = r0.f1557a     // Catch: Exception -> 0x0043
                java.lang.String r0 = com.heytap.service.accountsdk.CallInfoAgent.b(r0)     // Catch: Exception -> 0x0043
                com.nearme.aidl.UserEntity r0 = r2.reqSwitchAccount(r0, r1)     // Catch: Exception -> 0x0043
                goto L_0x008a
            L_0x0043:
                com.heytap.service.accountsdk.CallInfoAgent.g()
                goto L_0x0089
            L_0x0047:
                com.heytap.service.accountsdk.CallInfoAgent r0 = com.heytap.service.accountsdk.CallInfoAgent.this
                java.lang.String r1 = r5.b
                r0.getClass()
                com.nearme.aidl.IAskTokenByAppCode r2 = com.heytap.service.accountsdk.CallInfoAgent.j     // Catch: Exception -> 0x0062
                com.nearme.aidl.ICallBack$Stub r4 = r0.c     // Catch: Exception -> 0x0062
                r2.registerCallback(r4)     // Catch: Exception -> 0x0062
                com.nearme.aidl.IAskTokenByAppCode r2 = com.heytap.service.accountsdk.CallInfoAgent.j     // Catch: Exception -> 0x0062
                android.content.Context r0 = r0.f1557a     // Catch: Exception -> 0x0062
                java.lang.String r0 = com.heytap.service.accountsdk.CallInfoAgent.b(r0)     // Catch: Exception -> 0x0062
                com.nearme.aidl.UserEntity r0 = r2.reqReSignin(r0, r1)     // Catch: Exception -> 0x0062
                goto L_0x008a
            L_0x0062:
                com.heytap.service.accountsdk.CallInfoAgent.g()
                goto L_0x0089
            L_0x0066:
                com.heytap.service.accountsdk.CallInfoAgent r0 = com.heytap.service.accountsdk.CallInfoAgent.this
                java.lang.String r1 = r5.b
                r0.getClass()
                com.nearme.aidl.IAskTokenByAppCode r2 = com.heytap.service.accountsdk.CallInfoAgent.j     // Catch: Exception -> 0x0075
                com.nearme.aidl.ICallBack$Stub r4 = r0.c     // Catch: Exception -> 0x0075
                r2.registerCallback(r4)     // Catch: Exception -> 0x0075
                goto L_0x0079
            L_0x0075:
                r2 = move-exception
                r2.printStackTrace()     // Catch: Exception -> 0x0086
            L_0x0079:
                com.nearme.aidl.IAskTokenByAppCode r2 = com.heytap.service.accountsdk.CallInfoAgent.j     // Catch: Exception -> 0x0086
                android.content.Context r0 = r0.f1557a     // Catch: Exception -> 0x0086
                java.lang.String r0 = com.heytap.service.accountsdk.CallInfoAgent.b(r0)     // Catch: Exception -> 0x0086
                com.nearme.aidl.UserEntity r0 = r2.reqToken(r0, r1)     // Catch: Exception -> 0x0086
                goto L_0x008a
            L_0x0086:
                com.heytap.service.accountsdk.CallInfoAgent.g()
            L_0x0089:
                r0 = r3
            L_0x008a:
                com.heytap.service.accountsdk.CallInfoAgent r5 = com.heytap.service.accountsdk.CallInfoAgent.this
                r5.e()
                if (r0 == 0) goto L_0x00a3
                android.os.Handler r5 = com.heytap.service.accountsdk.CallInfoAgent.h
                if (r5 == 0) goto L_0x00a3
                android.os.Message r5 = new android.os.Message
                r5.<init>()
                r5.obj = r0
                android.os.Handler r0 = com.heytap.service.accountsdk.CallInfoAgent.h
                if (r0 == 0) goto L_0x00a3
                r0.sendMessage(r5)
            L_0x00a3:
                com.heytap.service.accountsdk.CallInfoAgent.j = r3
                com.heytap.service.accountsdk.CallInfoAgent.h = r3
                return
            L_0x00a8:
                r5 = move-exception
                monitor-exit(r0)     // Catch: all -> 0x00a8
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.heytap.service.accountsdk.CallInfoAgent.c.run():void");
        }
    }

    /* loaded from: classes6.dex */
    public class d extends Thread {

        /* renamed from: a  reason: collision with root package name */
        public final int f1561a;

        public d(int i) {
            this.f1561a = 0;
            this.f1561a = i;
        }

        /* JADX WARNING: Removed duplicated region for block: B:28:0x0086  */
        /* JADX WARNING: Removed duplicated region for block: B:32:0x0095  */
        @Override // java.lang.Thread, java.lang.Runnable
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void run() {
            /*
                r4 = this;
                com.heytap.service.accountsdk.CallInfoAgent r0 = com.heytap.service.accountsdk.CallInfoAgent.this
                java.lang.Integer r0 = r0.b
                monitor-enter(r0)
                com.nearme.aidl.IAskToken r1 = com.heytap.service.accountsdk.CallInfoAgent.i     // Catch: all -> 0x009d
                if (r1 != 0) goto L_0x0015
                com.heytap.service.accountsdk.CallInfoAgent r1 = com.heytap.service.accountsdk.CallInfoAgent.this     // Catch: InterruptedException -> 0x0011, all -> 0x009d
                java.lang.Integer r1 = r1.b     // Catch: InterruptedException -> 0x0011, all -> 0x009d
                r1.wait()     // Catch: InterruptedException -> 0x0011, all -> 0x009d
                goto L_0x0015
            L_0x0011:
                r1 = move-exception
                r1.printStackTrace()     // Catch: all -> 0x009d
            L_0x0015:
                monitor-exit(r0)     // Catch: all -> 0x009d
                com.nearme.aidl.UserEntity r0 = new com.nearme.aidl.UserEntity
                r0.<init>()
                int r1 = r4.f1561a
                r2 = 1
                r3 = 0
                if (r1 == r2) goto L_0x0062
                r2 = 2
                if (r1 == r2) goto L_0x0045
                r2 = 3
                if (r1 == r2) goto L_0x0028
                goto L_0x007f
            L_0x0028:
                com.heytap.service.accountsdk.CallInfoAgent r0 = com.heytap.service.accountsdk.CallInfoAgent.this
                r0.getClass()
                com.nearme.aidl.IAskToken r1 = com.heytap.service.accountsdk.CallInfoAgent.i     // Catch: Exception -> 0x0041
                com.nearme.aidl.ICallBack$Stub r2 = r0.c     // Catch: Exception -> 0x0041
                r1.registerCallback(r2)     // Catch: Exception -> 0x0041
                com.nearme.aidl.IAskToken r1 = com.heytap.service.accountsdk.CallInfoAgent.i     // Catch: Exception -> 0x0041
                android.content.Context r0 = r0.f1557a     // Catch: Exception -> 0x0041
                java.lang.String r0 = com.heytap.service.accountsdk.CallInfoAgent.b(r0)     // Catch: Exception -> 0x0041
                com.nearme.aidl.UserEntity r0 = r1.reqCheckPwd(r0)     // Catch: Exception -> 0x0041
                goto L_0x007f
            L_0x0041:
                com.heytap.service.accountsdk.CallInfoAgent.g()
                goto L_0x007e
            L_0x0045:
                com.heytap.service.accountsdk.CallInfoAgent r0 = com.heytap.service.accountsdk.CallInfoAgent.this
                r0.getClass()
                com.nearme.aidl.IAskToken r1 = com.heytap.service.accountsdk.CallInfoAgent.i     // Catch: Exception -> 0x005e
                com.nearme.aidl.ICallBack$Stub r2 = r0.c     // Catch: Exception -> 0x005e
                r1.registerCallback(r2)     // Catch: Exception -> 0x005e
                com.nearme.aidl.IAskToken r1 = com.heytap.service.accountsdk.CallInfoAgent.i     // Catch: Exception -> 0x005e
                android.content.Context r0 = r0.f1557a     // Catch: Exception -> 0x005e
                java.lang.String r0 = com.heytap.service.accountsdk.CallInfoAgent.b(r0)     // Catch: Exception -> 0x005e
                com.nearme.aidl.UserEntity r0 = r1.reqReSignin(r0)     // Catch: Exception -> 0x005e
                goto L_0x007f
            L_0x005e:
                com.heytap.service.accountsdk.CallInfoAgent.g()
                goto L_0x007e
            L_0x0062:
                com.heytap.service.accountsdk.CallInfoAgent r0 = com.heytap.service.accountsdk.CallInfoAgent.this
                r0.getClass()
                com.nearme.aidl.IAskToken r1 = com.heytap.service.accountsdk.CallInfoAgent.i     // Catch: Exception -> 0x007b
                com.nearme.aidl.ICallBack$Stub r2 = r0.c     // Catch: Exception -> 0x007b
                r1.registerCallback(r2)     // Catch: Exception -> 0x007b
                com.nearme.aidl.IAskToken r1 = com.heytap.service.accountsdk.CallInfoAgent.i     // Catch: Exception -> 0x007b
                android.content.Context r0 = r0.f1557a     // Catch: Exception -> 0x007b
                java.lang.String r0 = com.heytap.service.accountsdk.CallInfoAgent.b(r0)     // Catch: Exception -> 0x007b
                com.nearme.aidl.UserEntity r0 = r1.reqToken(r0)     // Catch: Exception -> 0x007b
                goto L_0x007f
            L_0x007b:
                com.heytap.service.accountsdk.CallInfoAgent.g()
            L_0x007e:
                r0 = r3
            L_0x007f:
                com.heytap.service.accountsdk.CallInfoAgent r4 = com.heytap.service.accountsdk.CallInfoAgent.this
                r4.i()
                if (r0 == 0) goto L_0x0098
                android.os.Handler r4 = com.heytap.service.accountsdk.CallInfoAgent.h
                if (r4 == 0) goto L_0x0098
                android.os.Message r4 = new android.os.Message
                r4.<init>()
                r4.obj = r0
                android.os.Handler r0 = com.heytap.service.accountsdk.CallInfoAgent.h
                if (r0 == 0) goto L_0x0098
                r0.sendMessage(r4)
            L_0x0098:
                com.heytap.service.accountsdk.CallInfoAgent.i = r3
                com.heytap.service.accountsdk.CallInfoAgent.h = r3
                return
            L_0x009d:
                r4 = move-exception
                monitor-exit(r0)     // Catch: all -> 0x009d
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.heytap.service.accountsdk.CallInfoAgent.d.run():void");
        }
    }

    public CallInfoAgent(Context context) {
        this.f1557a = null;
        this.f1557a = context;
        c();
    }

    public static String b(Context context) {
        try {
            String packageName = context.getPackageName();
            if (packageName != null) {
                if (!packageName.equals("null")) {
                    return packageName;
                }
            }
        } catch (Exception unused) {
        }
        return "";
    }

    public static void c() {
        Message message = new Message();
        message.obj = new UserEntity(30001004, "Already canceled!", "", "");
        Handler handler = h;
        if (handler != null) {
            handler.sendMessage(message);
        }
        h = null;
    }

    public static void g() {
        Message message = new Message();
        message.obj = new UserEntity(30001006, "Exception error!", "", "");
        Handler handler = h;
        if (handler != null) {
            handler.sendMessage(message);
        }
        h = null;
    }

    public static void h() {
        Message message = new Message();
        message.obj = new UserEntity(30001005, "Occupied error!", "", "");
        Handler handler = h;
        if (handler != null) {
            handler.sendMessage(message);
        }
        h = null;
    }

    public final void a() {
        a aVar = this.e;
        Context context = this.f1557a;
        Intent intent = new Intent(UCCommonXor8Provider.getNormalStrByDecryptXOR8("kge&fmizem&{mz~mz&gxxg{mz~akm"));
        intent.setPackage(UCCommonXor8Provider.getUCServicePackageName());
        try {
            try {
                context.bindService(intent, aVar, 1);
            } catch (Exception unused) {
                i();
                context.bindService(intent, aVar, 1);
            }
        } catch (Exception unused2) {
            i();
            g();
        }
    }

    public final void d() {
        b bVar = this.g;
        Context context = this.f1557a;
        Intent intent = new Intent(UCCommonXor8Provider.getNormalStrByDecryptXOR8("kge&fmizem&{mz~mz&gxxg{mz~akmjqixxkglm"));
        intent.setPackage(UCCommonXor8Provider.getUCServicePackageName());
        try {
            try {
                context.bindService(intent, bVar, 1);
            } catch (Exception unused) {
                e();
                context.bindService(intent, bVar, 1);
            }
        } catch (Exception unused2) {
            e();
            g();
        }
    }

    public final void e() {
        IAskTokenByAppCode iAskTokenByAppCode = j;
        if (iAskTokenByAppCode != null) {
            try {
                iAskTokenByAppCode.unregisterCallback(this.c);
                this.f1557a.unbindService(this.g);
                this.f.interrupt();
                this.f = null;
            } catch (Exception unused) {
                g();
            }
        }
    }

    public final void f(Handler handler) {
        Log.e("reqToken", "currentHandler=" + h);
        if (h == null) {
            h = handler;
            a();
            d dVar = new d(1);
            this.d = dVar;
            dVar.start();
            return;
        }
        h();
    }

    public final void i() {
        IAskToken iAskToken = i;
        if (iAskToken != null) {
            try {
                iAskToken.unregisterCallback(this.c);
                this.f1557a.unbindService(this.e);
                this.d.interrupt();
                this.d = null;
            } catch (Exception unused) {
                g();
            }
        }
    }

    /* loaded from: classes6.dex */
    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            synchronized (CallInfoAgent.this.b) {
                CallInfoAgent.i = IAskToken.Stub.asInterface(iBinder);
                CallInfoAgent.this.b.notify();
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* loaded from: classes6.dex */
    public class b implements ServiceConnection {
        public b() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            synchronized (CallInfoAgent.this.b) {
                CallInfoAgent.j = IAskTokenByAppCode.Stub.asInterface(iBinder);
                CallInfoAgent.this.b.notify();
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }
    }
}
