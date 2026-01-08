package com.heytap.epona.ipc.local;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.heytap.epona.IRemoteTransfer;
import com.heytap.epona.ITransferCallback;
import com.heytap.epona.Request;
import com.heytap.epona.Response;
import com.oplus.aiunit.vision.i85;
import com.oplus.aiunit.vision.k0c;
import com.oplus.aiunit.vision.pl5;
import com.oplus.aiunit.vision.r6j;
import com.oplus.aiunit.vision.rg0;
import com.oplus.aiunit.vision.rve;
import com.oplus.aiunit.vision.sfi;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.xdo;
import com.oplus.aiunit.vision.yb7;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public class RemoteTransfer extends IRemoteTransfer.Stub {
    public static final String APP_PLATFORM_PACKAGE_NAME = "com.heytap.appplatform";
    private static final String TAG = "RemoteTransfer";
    private static volatile RemoteTransfer sInstance;
    private Map<String, IRemoteTransfer> mTransferCache = new HashMap();

    private RemoteTransfer() {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:135:0x0438, code lost:
        r5 = r12[1];
        r9 = r12[2];
        r12 = (r9[0] << com.google.common.base.Ascii.CAN) & androidx.core.view.ViewCompat.MEASURED_STATE_MASK;
        r12 = new java.util.GregorianCalendar();
        r12.setTimeInMillis(((long) (((((r9[1] << com.google.common.base.Ascii.DLE) & 16711680) | r12) | ((r9[2] << 8) & androidx.core.view.MotionEventCompat.ACTION_POINTER_INDEX_MASK)) | (r9[3] & 255))) * 1000);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:136:0x0478, code lost:
        if (((android.os.UserManager) r11.getSystemService(r19)).isUserUnlocked() != false) goto L_0x0480;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:137:0x047a, code lost:
        com.oplus.aiunit.vision.qoe.b("Not save to db cause user is locked.");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x0480, code lost:
        if (r0 != null) goto L_0x0491;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:139:0x0482, code lost:
        r18 = 1002;
        r43 = r22;
        r44 = r23;
        r46 = r24;
        r45 = r8;
        r42 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:141:0x0497, code lost:
        r18 = 1002;
        r42 = r5;
        r43 = r22;
        r44 = r23;
        r45 = r8;
        r46 = r24;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x04ae, code lost:
        java.util.concurrent.Executors.newSingleThreadExecutor().execute(new com.oplus.aiunit.vision.vd1(r0, r11, r0, r0, r12, r5));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x04ba, code lost:
        if (com.oplus.aiunit.vision.qoe.f9086a == false) goto L_0x04c1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:145:0x04bc, code lost:
        android.util.Log.i("AppPlatform.Shield", "Auth code check ok");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:146:0x04c1, code lost:
        r0 = new com.oplus.aiunit.vision.sd1(r0, 1001, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:0x04ca, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x04e8, code lost:
        r42 = r5;
        r45 = r8;
        r43 = r22;
        r44 = r23;
        r46 = r24;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:155:0x04f4, code lost:
        com.oplus.aiunit.vision.qoe.c("Signature verify failed, package : " + r0);
        r0 = new com.oplus.aiunit.vision.sd1(r0, 1002, new byte[0]);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:156:0x0511, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:157:0x0512, code lost:
        r18 = 1002;
     */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x034b  */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x034d  */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x0366  */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x039e  */
    /* JADX WARNING: Removed duplicated region for block: B:164:0x0547  */
    /* JADX WARNING: Removed duplicated region for block: B:178:0x058a  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x0272  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0277  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x0283  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x0288  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x02e3 A[Catch: all -> 0x063e, TryCatch #7 {all -> 0x063e, blocks: (B:83:0x0297, B:85:0x02e3, B:89:0x02f0), top: B:218:0x0297 }] */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x031c  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x0325  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x033a A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean checkEponaPermission(com.heytap.epona.Request r48) {
        /*
        // Method dump skipped, instructions count: 1702
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.epona.ipc.local.RemoteTransfer.checkEponaPermission(com.heytap.epona.Request):boolean");
    }

    private boolean dispatcherProviderExist() {
        Context a2 = yb7.a();
        if (a2 == null || a2.getPackageManager().resolveContentProvider("com.heytap.appplatform.dispatcher", 131072) == null) {
            return false;
        }
        return true;
    }

    public static RemoteTransfer getInstance() {
        if (sInstance == null) {
            synchronized (RemoteTransfer.class) {
                if (sInstance == null) {
                    sInstance = new RemoteTransfer();
                }
            }
        }
        return sInstance;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$asyncCall$0(ITransferCallback iTransferCallback, Response response) {
        try {
            iTransferCallback.onReceive(response);
        } catch (RemoteException e) {
            k0c.c(TAG, "failed to asyncCall and exception is %s", e.toString());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$findRemoteTransfer$1(String str) {
        this.mTransferCache.remove(str);
    }

    @Override // com.heytap.epona.IRemoteTransfer
    public void asyncCall(Request request, ITransferCallback iTransferCallback) {
        boolean z;
        rve.a().getClass();
        i85.a().getClass();
        if (i85.d || !i85.e) {
            z = false;
        } else {
            z = true;
        }
        if (!(!z) || checkEponaPermission(request)) {
            r6j r6j = yb7.b().b;
            r6j.getClass();
            sfi sfi = new sfi(r6j, request);
            rg0 rg0 = new rg0(iTransferCallback, 0);
            sfi.a aVar = new sfi.a(rg0);
            if (sfi.c.getAndSet(true)) {
                k0c.d("RealCall", "asyncExecute has been executed", new Object[0]);
                rg0.onReceive(Response.defaultErrorResponse());
            }
            r6j r6j2 = sfi.f9906a;
            synchronized (r6j2) {
                if (r6j2.c.size() < 64) {
                    r6j2.c.add(aVar);
                    r6j2.f9306a.execute(aVar);
                } else {
                    r6j2.b.add(aVar);
                }
            }
            return;
        }
        k0c.c(TAG, "Epona Authentication failed, request : " + request.toString(), new Object[0]);
        iTransferCallback.onReceive(Response.errorResponse("Epona Authentication failed, request : " + request.toString()));
    }

    /* JADX INFO: finally extract failed */
    @Override // com.heytap.epona.IRemoteTransfer
    public Response call(Request request) {
        boolean z;
        rve.a().getClass();
        i85.a().getClass();
        if (i85.d || !i85.e) {
            z = false;
        } else {
            z = true;
        }
        if (!(!z) || checkEponaPermission(request)) {
            r6j r6j = yb7.b().b;
            r6j.getClass();
            sfi sfi = new sfi(r6j, request);
            r6j r6j2 = sfi.f9906a;
            if (sfi.c.getAndSet(true)) {
                k0c.d("RealCall", "execute has been executed", new Object[0]);
                return Response.defaultErrorResponse();
            }
            try {
                r6j2.getClass();
                sfi.b bVar = new sfi.b();
                sfi.a(bVar, false);
                return bVar.f9908a;
            } catch (Throwable th) {
                r6j2.getClass();
                throw th;
            }
        } else {
            k0c.c(TAG, "Epona Authentication failed, request : " + request.toString(), new Object[0]);
            return Response.errorResponse("Epona Authentication failed, request : " + request.toString());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0099  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00ab  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00b2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.heytap.epona.IRemoteTransfer findRemoteTransfer(java.lang.String r11) {
        /*
            r10 = this;
            boolean r0 = r10.dispatcherProviderExist()
            r1 = 0
            java.lang.String r2 = "RemoteTransfer"
            r3 = 0
            if (r0 != 0) goto L_0x0012
            java.lang.String r10 = "DispatcherProvider is not exist"
            java.lang.Object[] r11 = new java.lang.Object[r3]
            com.oplus.aiunit.vision.k0c.b(r2, r10, r11)
            return r1
        L_0x0012:
            java.util.Map<java.lang.String, com.heytap.epona.IRemoteTransfer> r0 = r10.mTransferCache
            java.lang.Object r0 = r0.get(r11)
            com.heytap.epona.IRemoteTransfer r0 = (com.heytap.epona.IRemoteTransfer) r0
            if (r0 != 0) goto L_0x00e1
            android.content.Context r4 = com.oplus.aiunit.vision.yb7.a()
            java.lang.String r5 = r4.getPackageName()
            java.lang.String r6 = "com.heytap.appplatform"
            boolean r5 = r6.equals(r5)
            if (r5 == 0) goto L_0x003a
            com.oplus.aiunit.vision.pl5 r1 = com.oplus.aiunit.vision.pl5.a()
            java.util.concurrent.ConcurrentHashMap r1 = r1.f8550a
            java.lang.Object r1 = r1.get(r11)
            android.os.IBinder r1 = (android.os.IBinder) r1
            goto L_0x00b9
        L_0x003a:
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            java.lang.String r6 = "com.heytap.epona.Dispatcher.TRANSFER_KEY"
            r5.putString(r6, r11)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "content://com.heytap.appplatform.dispatcher/find_transfer/"
            r5.<init>(r7)
            r5.append(r11)
            java.lang.String r5 = r5.toString()
            android.net.Uri r5 = android.net.Uri.parse(r5)
            java.lang.String r7 = "ProviderUtils"
            android.content.ContentResolver r8 = r4.getContentResolver()     // Catch: Exception -> 0x0087
            android.database.Cursor r5 = r8.query(r5, r1, r1, r1)     // Catch: Exception -> 0x0087
            if (r5 != 0) goto L_0x006f
            java.lang.String r8 = "Get cursor null."
            java.lang.Object[] r9 = new java.lang.Object[r3]     // Catch: all -> 0x0079
            com.oplus.aiunit.vision.k0c.c(r7, r8, r9)     // Catch: all -> 0x0079
            if (r5 == 0) goto L_0x0096
            r5.close()     // Catch: Exception -> 0x0087
            goto L_0x0096
        L_0x006f:
            java.lang.String[] r8 = com.oplus.aiunit.vision.t7i.b     // Catch: all -> 0x0079
            android.os.Bundle r8 = r5.getExtras()     // Catch: all -> 0x0079
            r5.close()     // Catch: Exception -> 0x0087
            goto L_0x0097
        L_0x0079:
            r8 = move-exception
            throw r8     // Catch: all -> 0x007b
        L_0x007b:
            r9 = move-exception
            if (r5 == 0) goto L_0x0086
            r5.close()     // Catch: all -> 0x0082
            goto L_0x0086
        L_0x0082:
            r5 = move-exception
            r8.addSuppressed(r5)     // Catch: Exception -> 0x0087
        L_0x0086:
            throw r9     // Catch: Exception -> 0x0087
        L_0x0087:
            r5 = move-exception
            java.lang.String r8 = "Get cursor Exception : "
            java.lang.String r8 = com.oplus.aiunit.vision.sn4.a(r8, r5)
            java.lang.Object[] r9 = new java.lang.Object[r3]
            com.oplus.aiunit.vision.k0c.c(r7, r8, r9)
            r5.printStackTrace()
        L_0x0096:
            r8 = r1
        L_0x0097:
            if (r8 != 0) goto L_0x00a9
            android.os.Bundle r5 = com.oplus.aiunit.vision.yn.a(r6, r11)
            android.content.ContentResolver r4 = r4.getContentResolver()
            java.lang.String r6 = "com.heytap.epona.Dispatcher.FIND_TRANSFER"
            java.lang.String r7 = "com.heytap.appplatform.dispatcher"
            android.os.Bundle r8 = r4.call(r7, r6, r1, r5)
        L_0x00a9:
            if (r8 == 0) goto L_0x00b2
            java.lang.String r1 = "com.heytap.epona.Dispatcher.TRANSFER_VALUE"
            android.os.IBinder r1 = r8.getBinder(r1)
            goto L_0x00b9
        L_0x00b2:
            java.lang.String r4 = "Find remote transfer bundle null."
            java.lang.Object[] r5 = new java.lang.Object[r3]
            com.oplus.aiunit.vision.k0c.c(r2, r4, r5)
        L_0x00b9:
            if (r1 == 0) goto L_0x00d8
            com.heytap.epona.IRemoteTransfer r0 = com.heytap.epona.IRemoteTransfer.Stub.asInterface(r1)
            java.util.Map<java.lang.String, com.heytap.epona.IRemoteTransfer> r4 = r10.mTransferCache
            r4.put(r11, r0)
            com.oplus.aiunit.vision.zpi r4 = new com.oplus.aiunit.vision.zpi     // Catch: RemoteException -> 0x00cd
            r4.<init>(r11)     // Catch: RemoteException -> 0x00cd
            r1.linkToDeath(r4, r3)     // Catch: RemoteException -> 0x00cd
            goto L_0x00e1
        L_0x00cd:
            r10 = move-exception
            java.lang.String r10 = r10.toString()
            java.lang.Object[] r11 = new java.lang.Object[r3]
            com.oplus.aiunit.vision.k0c.d(r2, r10, r11)
            goto L_0x00e1
        L_0x00d8:
            java.lang.String r10 = "Get remote binder null. ComponentName : %s"
            java.lang.Object[] r11 = new java.lang.Object[]{r11}
            com.oplus.aiunit.vision.k0c.c(r2, r10, r11)
        L_0x00e1:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.epona.ipc.local.RemoteTransfer.findRemoteTransfer(java.lang.String):com.heytap.epona.IRemoteTransfer");
    }

    @Override // com.heytap.epona.IRemoteTransfer.Stub, android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        try {
            return super.onTransact(i, parcel, parcel2, i2);
        } catch (RuntimeException e) {
            k0c.c(TAG, "onTransact Exception: " + e.toString(), new Object[0]);
            throw e;
        }
    }

    public void registerToRemote(String str, String str2) {
        boolean z;
        if (!dispatcherProviderExist()) {
            k0c.b(TAG, "DispatcherProvider is not exist", new Object[0]);
            return;
        }
        Context a2 = yb7.a();
        if (APP_PLATFORM_PACKAGE_NAME.equals(a2.getPackageName())) {
            z = pl5.a().b(str, APP_PLATFORM_PACKAGE_NAME, this);
        } else {
            Bundle bundle = new Bundle();
            bundle.putString("com.heytap.epona.Dispatcher.TRANSFER_KEY", str);
            bundle.putBinder("com.heytap.epona.Dispatcher.TRANSFER_VALUE", this);
            z = a2.getContentResolver().call("com.heytap.appplatform.dispatcher", "com.heytap.epona.Dispatcher.REGISTER_TRANSFER", (String) null, bundle).getBoolean("REGISTER_TRANSFER_RESULT");
        }
        if (!z) {
            k0c.d(TAG, vdo.a(xdo.a("Register ", str, "==>", str2, " failed for \""), str, "\" is already registered"), new Object[0]);
        }
    }

    public String remoteSnapshot() {
        Bundle call;
        if (dispatcherProviderExist() && (call = yb7.a().getContentResolver().call("com.heytap.appplatform.dispatcher", "com.heytap.epona.Dispatcher.REMOTE_SNAPSHOT", (String) null, (Bundle) null)) != null) {
            return call.getString("REMOTE_SNAPSHOT");
        }
        return null;
    }
}
