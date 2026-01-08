package com.oplus.aiunit.vision;

import com.oplus.hardware.cryptoeng.CryptoEngManager;
import com.oplus.os.OplusBuild;
import java.util.ArrayList;

/* compiled from: SystemChannel.java */
/* loaded from: classes.dex */
public final class sol {

    /* renamed from: a  reason: collision with root package name */
    public static volatile sol f10024a;

    public static ArrayList<Byte> a(ArrayList<Byte> arrayList) {
        Object obj;
        try {
            Class<?> cls = Class.forName("vendor.oplus.hardware.cryptoeng.V1_0.ICryptoeng");
            try {
                Class<?> cls2 = Class.forName("vendor.oplus.hardware.cryptoeng.V1_0.ICryptoeng");
                obj = cls2.getMethod("getService", new Class[0]).invoke(cls2, new Object[0]);
            } catch (Exception e) {
                a0c.a("SystemChannel", "getCryptoEngService error. " + e);
                obj = null;
            }
            if (obj != null) {
                return (ArrayList) cls.getMethod("cryptoeng_invoke_command", ArrayList.class).invoke(obj, arrayList);
            }
        } catch (Exception e2) {
            a0c.d("SystemChannel", "cryptoengInvokeCommand error. " + e2);
        }
        return null;
    }

    public static sol b() {
        if (f10024a == null) {
            synchronized (sol.class) {
                if (f10024a == null) {
                    f10024a = new sol();
                }
            }
        }
        return f10024a;
    }

    public static boolean c() {
        if (OplusBuild.VERSION.SDK_VERSION > 29) {
            return true;
        }
        if (OplusBuild.VERSION.SDK_VERSION != 29 || OplusBuild.VERSION.SDK_SUB_VERSION < 31) {
            return false;
        }
        return true;
    }

    public static byte[] d(byte[] bArr) {
        try {
            if (OplusBuild.getOplusOSVERSION() < 26 || !c()) {
                return e(bArr);
            }
            return CryptoEngManager.getInstance().cryptoEngCommand(bArr);
        } catch (NoClassDefFoundError e) {
            a0c.b("SystemChannel", "processCmdV2 error. " + e);
            return e(bArr);
        }
    }

    public static byte[] e(byte[] bArr) {
        ArrayList<Byte> arrayList;
        int size;
        ArrayList arrayList2 = new ArrayList();
        for (byte b : bArr) {
            arrayList2.add(Byte.valueOf(b));
        }
        byte[] bArr2 = null;
        try {
            arrayList = a(arrayList2);
        } catch (Exception e) {
            a0c.d("SystemChannel", "processCmdV2HIDL failed, try again. " + e);
            try {
                arrayList = a(arrayList2);
            } catch (Exception e2) {
                a0c.b("SystemChannel", "processCmdV2HIDL failed again. " + e2);
                arrayList = null;
            }
        }
        if (arrayList != null && (size = arrayList.size()) > 0) {
            bArr2 = new byte[size];
            for (int i = 0; i < size; i++) {
                bArr2[i] = arrayList.get(i).byteValue();
            }
        }
        return bArr2;
    }
}
