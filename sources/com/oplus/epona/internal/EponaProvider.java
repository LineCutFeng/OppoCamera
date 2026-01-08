package com.oplus.epona.internal;

import android.app.Application;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.e06;
import com.oplus.aiunit.vision.o0c;
import com.oplus.aiunit.vision.ql5;
import com.oplus.aiunit.vision.w41;
import com.oplus.aiunit.vision.w7i;
import com.oplus.aiunit.vision.xb7;
import com.oplus.aiunit.vision.zt;
import com.oplus.epona.ipc.local.RemoteTransfer;
import com.oplus.epona.provider.ProviderInfo;
import com.oplus.epona.provider.ProviderMethodInfo;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Field;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes5.dex */
public class EponaProvider extends ContentProvider {
    public static final String KEY_LAUNCH_SUCCESS = "KEY_LAUNCH_SUCCESS";
    public static final String KEY_REMOTE_TRANSFER = "KEY_REMOTE_TRANSFER";
    public static final String LAUNCH_METHOD = "launchComponent";

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        boolean z;
        Bundle bundle2 = new Bundle();
        w41 w41 = xb7.b().d;
        Context context = getContext();
        w41.getClass();
        if (context == null || context.checkCallingPermission("com.oplus.permission.safe.SECURITY") != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            bundle2.putBinder(KEY_REMOTE_TRANSFER, RemoteTransfer.getInstance());
        }
        if ("launchComponent".equals(str)) {
            bundle2.putBoolean("KEY_LAUNCH_SUCCESS", true);
        }
        return bundle2;
    }

    @Override // android.content.ContentProvider
    public int delete(@NonNull Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        Map map;
        if (strArr == null || strArr.length <= 0 || !"oplus_epona".equals(strArr[0])) {
            super.dump(fileDescriptor, printWriter, strArr);
            return;
        }
        w7i w7i = xb7.b().g;
        w7i.getClass();
        printWriter.println("---------start dump epona register info---------");
        ConcurrentHashMap<String, e06> concurrentHashMap = w7i.f11592a;
        if (concurrentHashMap.isEmpty()) {
            printWriter.println("Dynamic register provider is empty\n");
        } else {
            printWriter.println("dynamic:");
            for (Map.Entry<String, e06> entry : concurrentHashMap.entrySet()) {
                if (entry.getValue().getName() != null) {
                    printWriter.println(entry.getValue().getName());
                }
            }
            printWriter.println("");
        }
        ConcurrentHashMap<String, ProviderInfo> concurrentHashMap2 = w7i.b;
        if (concurrentHashMap2.isEmpty()) {
            printWriter.println("Auto register provider is empty\n");
        } else {
            printWriter.println("static:");
            for (Map.Entry<String, ProviderInfo> entry2 : concurrentHashMap2.entrySet()) {
                ProviderInfo value = entry2.getValue();
                String name = value.getName();
                if (name != null) {
                    printWriter.println(name.concat(" : "));
                }
                try {
                    Field declaredField = value.getClass().getDeclaredField("mMethods");
                    declaredField.setAccessible(true);
                    map = (Map) declaredField.get(value);
                } catch (Exception e) {
                    o0c.b("Epona->ProviderRepo", e.toString(), new Object[0]);
                    map = null;
                }
                if (map != null) {
                    for (Map.Entry entry3 : map.entrySet()) {
                        if (entry3 != null) {
                            printWriter.println("    -> " + ((ProviderMethodInfo) entry3.getValue()).getMethodName());
                        }
                    }
                }
                printWriter.println("");
            }
        }
        printWriter.println("-------------------- end -----------------------");
    }

    @Override // android.content.ContentProvider
    @Nullable
    public String getType(@NonNull Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Uri insert(@NonNull Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        Context context = getContext();
        if (!xb7.o.getAndSet(true)) {
            xb7 b = xb7.b();
            b.j = context;
            if (context instanceof Application) {
                b.h = (Application) context;
            } else {
                b.h = (Application) context.getApplicationContext();
            }
            Application application = b.h;
            zt ztVar = b.i;
            if (application != null) {
                application.registerActivityLifecycleCallbacks(ztVar.b);
            } else {
                ztVar.getClass();
            }
            ql5 b2 = ql5.b();
            ConcurrentHashMap concurrentHashMap = xb7.b().f12040a;
            if (b2 != null && !concurrentHashMap.containsKey("oplus_epona")) {
                concurrentHashMap.put("oplus_epona", b2);
            }
            if (o0c.c == null) {
                synchronized (o0c.class) {
                    if (o0c.c == null) {
                        o0c.c = new o0c();
                    }
                }
            }
            o0c.c.getClass();
            if (!(o0c.b.getAndSet(true) || context == null || context.getContentResolver() == null)) {
                context.getContentResolver().registerContentObserver(Settings.System.getUriFor("log_switch_type"), false, new o0c.a());
            }
        }
        return true;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Cursor query(@NonNull Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(@NonNull Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
