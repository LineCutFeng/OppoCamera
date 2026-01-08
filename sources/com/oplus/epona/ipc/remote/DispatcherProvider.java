package com.oplus.epona.ipc.remote;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.IBinder;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.ac5;
import com.oplus.aiunit.vision.o0c;
import com.oplus.aiunit.vision.ql5;
import com.oplus.aiunit.vision.r7i;
import com.oplus.aiunit.vision.ty5;
import com.oplus.aiunit.vision.xb7;
import com.oplus.aiunit.vision.xdo;
import com.oplus.aiunit.vision.zxh;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes5.dex */
public class DispatcherProvider extends ContentProvider {
    private static final String SECURITY_PERMISSION = "com.oplus.permission.safe.SECURITY";
    private static final String TAG = "Epona->DispatcherProvider";

    private Bundle findTransfer(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            bundle2.putBinder("com.oplus.epona.Dispatcher.TRANSFER_VALUE", (IBinder) ql5.b().f9042a.get(bundle.getString("com.oplus.epona.Dispatcher.TRANSFER_KEY")));
        }
        return bundle2;
    }

    private boolean hasPermission() {
        if (getContext().checkCallingPermission(SECURITY_PERMISSION) == 0) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0043, code lost:
        if (r3.containsKey(r0) != false) goto L_0x005d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0045, code lost:
        r3.put(r0, r8);
        r8 = (java.util.List) r4.get(r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x004e, code lost:
        if (r8 != null) goto L_0x0058;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0050, code lost:
        r8 = new java.util.ArrayList();
        r4.put(r9, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0058, code lost:
        r8.add(r0);
        r8 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x005d, code lost:
        r8 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x005e, code lost:
        com.oplus.aiunit.vision.o0c.a("Epona->Dispatcher", com.oplus.aiunit.vision.vm2.b("register RemoteTransfer Success: ", r8), new java.lang.Object[0]);
        r7.putBoolean("REGISTER_TRANSFER_RESULT", r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x002a, code lost:
        if (r3.containsKey(r0) == false) goto L_0x0045;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private android.os.Bundle registerTransfer(android.os.Bundle r8, java.lang.String r9) {
        /*
            r7 = this;
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>()
            if (r8 == 0) goto L_0x008c
            java.lang.String r0 = "com.oplus.epona.Dispatcher.TRANSFER_KEY"
            java.lang.String r0 = r8.getString(r0)
            java.lang.String r1 = "com.oplus.epona.Dispatcher.TRANSFER_VALUE"
            android.os.IBinder r8 = r8.getBinder(r1)
            com.oplus.aiunit.vision.ql5 r1 = com.oplus.aiunit.vision.ql5.b()
            java.lang.String r2 = "Epona->Dispatcher"
            java.util.concurrent.ConcurrentHashMap r3 = r1.f9042a
            java.util.concurrent.ConcurrentHashMap r4 = r1.b
            r5 = 0
            com.oplus.aiunit.vision.ml5 r6 = new com.oplus.aiunit.vision.ml5     // Catch: RemoteException -> 0x002f, all -> 0x002d
            r6.<init>(r0, r9)     // Catch: RemoteException -> 0x002f, all -> 0x002d
            r8.linkToDeath(r6, r5)     // Catch: RemoteException -> 0x002f, all -> 0x002d
            boolean r1 = r3.containsKey(r0)
            if (r1 != 0) goto L_0x005d
            goto L_0x0045
        L_0x002d:
            r7 = move-exception
            goto L_0x006f
        L_0x002f:
            r1 = move-exception
            java.lang.String r1 = r1.toString()     // Catch: all -> 0x002d
            boolean r6 = com.oplus.aiunit.vision.o0c.f7858a     // Catch: all -> 0x002d
            if (r6 == 0) goto L_0x003f
            if (r1 != 0) goto L_0x003c
            java.lang.String r1 = ""
        L_0x003c:
            android.util.Log.w(r2, r1)     // Catch: all -> 0x002d
        L_0x003f:
            boolean r1 = r3.containsKey(r0)
            if (r1 != 0) goto L_0x005d
        L_0x0045:
            r3.put(r0, r8)
            java.lang.Object r8 = r4.get(r9)
            java.util.List r8 = (java.util.List) r8
            if (r8 != 0) goto L_0x0058
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r4.put(r9, r8)
        L_0x0058:
            r8.add(r0)
            r8 = 1
            goto L_0x005e
        L_0x005d:
            r8 = r5
        L_0x005e:
            java.lang.String r9 = "register RemoteTransfer Success: "
            java.lang.String r9 = com.oplus.aiunit.vision.vm2.b(r9, r8)
            java.lang.Object[] r0 = new java.lang.Object[r5]
            com.oplus.aiunit.vision.o0c.a(r2, r9, r0)
            java.lang.String r9 = "REGISTER_TRANSFER_RESULT"
            r7.putBoolean(r9, r8)
            goto L_0x008c
        L_0x006f:
            boolean r1 = r3.containsKey(r0)
            if (r1 != 0) goto L_0x008b
            r3.put(r0, r8)
            java.lang.Object r8 = r4.get(r9)
            java.util.List r8 = (java.util.List) r8
            if (r8 != 0) goto L_0x0088
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r4.put(r9, r8)
        L_0x0088:
            r8.add(r0)
        L_0x008b:
            throw r7
        L_0x008c:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.epona.ipc.remote.DispatcherProvider.registerTransfer(android.os.Bundle, java.lang.String):android.os.Bundle");
    }

    private Bundle unregisterTransfer(Bundle bundle, String str) {
        boolean z;
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            String string = bundle.getString("com.oplus.epona.Dispatcher.TRANSFER_KEY");
            ql5 b = ql5.b();
            ConcurrentHashMap concurrentHashMap = b.f9042a;
            if (concurrentHashMap.containsKey(string)) {
                concurrentHashMap.remove(string);
                List list = (List) b.b.get(str);
                if (list != null) {
                    list.remove(string);
                }
                z = true;
            } else {
                z = false;
            }
            StringBuilder a2 = xdo.a("packageName:", str, "unRegister RemoteTransfer component:", string, "unRegister Success:");
            a2.append(z);
            o0c.a("Epona->Dispatcher", a2.toString(), new Object[0]);
            bundle2.putBoolean("REGISTER_TRANSFER_RESULT", z);
        }
        return bundle2;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Bundle call(@NonNull String str, @Nullable String str2, @Nullable Bundle bundle) {
        if (!hasPermission()) {
            o0c.b(TAG, "<CALL> Calling package : [" + getCallingPackage() + "] have no permission : com.oplus.permission.safe.SECURITY", new Object[0]);
            return null;
        } else if (TextUtils.equals(str, "com.oplus.epona.Dispatcher.FIND_TRANSFER")) {
            return findTransfer(bundle);
        } else {
            if (TextUtils.equals(str, "com.oplus.epona.Dispatcher.REGISTER_TRANSFER")) {
                return registerTransfer(bundle, getCallingPackage());
            }
            if (TextUtils.equals(str, "com.oplus.epona.Dispatcher.UNREGISTER_TRANSFER")) {
                return unregisterTransfer(bundle, getCallingPackage());
            }
            return super.call(str, str2, bundle);
        }
    }

    @Override // android.content.ContentProvider
    public int delete(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        ty5 ty5;
        if (strArr == null || strArr.length <= 0) {
            super.dump(fileDescriptor, printWriter, strArr);
            return;
        }
        String str = strArr[0];
        ac5 ac5 = xb7.k;
        if (str == null || str.length() <= 0) {
            ty5 = null;
        } else {
            ty5 = (ty5) xb7.b().f12040a.get(str);
        }
        if (ty5 != null) {
            ty5.a(printWriter);
        }
    }

    @Override // android.content.ContentProvider
    @Nullable
    public String getType(@NonNull Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Uri insert(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return false;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, Bundle bundle, CancellationSignal cancellationSignal) {
        if (!hasPermission()) {
            o0c.b(TAG, "<QUERY> Calling package : [" + getCallingPackage() + "] have no permission : com.oplus.permission.safe.SECURITY", new Object[0]);
            return null;
        }
        if (bundle != null) {
            Bundle bundle2 = new Bundle();
            String string = bundle.getString("com.oplus.epona.Dispatcher.QUERY_METHOD");
            Bundle bundle3 = bundle.getBundle("com.oplus.epona.Dispatcher.QUERY_EXTRA");
            if (string != null) {
                if (string.equals("com.oplus.epona.Dispatcher.REGISTER_TRANSFER")) {
                    bundle2 = registerTransfer(bundle3, getCallingPackage());
                } else if (string.equals("com.oplus.epona.Dispatcher.UNREGISTER_TRANSFER")) {
                    bundle2 = unregisterTransfer(bundle3, getCallingPackage());
                }
                return new r7i(bundle2, r7i.b);
            }
        }
        return super.query(uri, strArr, bundle, cancellationSignal);
    }

    @Override // android.content.ContentProvider
    public int update(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Cursor query(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        if (!hasPermission()) {
            o0c.b(TAG, "<QUERY> Calling package : [" + getCallingPackage() + "] have no permission : com.oplus.permission.safe.SECURITY", new Object[0]);
            return null;
        }
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments == null || pathSegments.size() <= 0) {
            o0c.b(TAG, zxh.a("Could not find the uri : ", uri), new Object[0]);
        } else if ("find_transfer".equals(pathSegments.get(0))) {
            Bundle bundle = new Bundle();
            if (pathSegments.size() > 1) {
                bundle.putBinder("com.oplus.epona.Dispatcher.TRANSFER_VALUE", (IBinder) ql5.b().f9042a.get(pathSegments.get(1)));
                return new r7i(bundle, r7i.b);
            }
            o0c.b(TAG, zxh.a("Get ComponentName error : ", uri), new Object[0]);
            return null;
        } else {
            o0c.b(TAG, "The path is not /find_transfer : " + pathSegments.get(0), new Object[0]);
        }
        return null;
    }
}
