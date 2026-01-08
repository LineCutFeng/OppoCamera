package com.baidu.platform.comjni.base.longlink;

import android.util.Log;
import com.baidu.platform.comapi.JNIInitializer;
import com.baidu.platform.comapi.longlink.ELongLinkStatus;
import com.baidu.platform.comapi.longlink.LongLinkDataCallback;
import com.baidu.platform.comapi.longlink.LongLinkFileData;
import com.baidu.platform.comjni.JNIBaseApi;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.bl2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class NALongLink extends JNIBaseApi {

    /* renamed from: a  reason: collision with root package name */
    private static Map<Integer, LinkedList<Object>> f1174a = new ConcurrentHashMap();
    private static ELongLinkStatus[] b = {ELongLinkStatus.OK, ELongLinkStatus.SendFormatError, ELongLinkStatus.SendUnRegistered, ELongLinkStatus.SendLimited, ELongLinkStatus.SendDataLenLimited, ELongLinkStatus.SendInvalidReqID, ELongLinkStatus.ResultConnectError, ELongLinkStatus.ResultSendError, ELongLinkStatus.ResultTimeout, ELongLinkStatus.ResultServerError, ELongLinkStatus.CloudStop, ELongLinkStatus.CloudRestart};

    public static long create() {
        return nativeCreate();
    }

    public static boolean init(long j, String str, String str2) {
        return nativeInit(j, str, str2);
    }

    private static native long nativeCreate();

    private static native boolean nativeInit(long j, String str, String str2);

    private static native boolean nativeRegister(long j, int i);

    private static native int nativeRelease(long j);

    private static native int nativeSendData(long j, int i, int i2, byte[] bArr);

    private static native int nativeSendFileData(long j, int i, int i2, String str, ArrayList<LongLinkFileData> arrayList);

    private static native boolean nativeStart(long j);

    private static native boolean nativeStop(long j);

    private static native boolean nativeUnRegister(long j, int i);

    public static boolean onJNILongLinkDataCallback(int i, int i2, int i3, byte[] bArr, boolean z) {
        LinkedList linkedList;
        StringBuilder a2 = bl2.a("onJNILongLinkDataCallback:", i, " status:", i2, " reqId:");
        a2.append(i3);
        a2.append(" isPush:");
        a2.append(z);
        Log.e("JNILongLink", a2.toString());
        if (i2 < 0 || i2 >= b.length) {
            Log.e("JNILongLink", "invalid status = " + i2);
            if (!JNIInitializer.isDebug()) {
                return false;
            }
            throw new IndexOutOfBoundsException();
        }
        if (bArr == null || bArr.length <= 0) {
            bArr = new byte[0];
        }
        synchronized (NALongLink.class) {
            LinkedList<Object> linkedList2 = f1174a.get(Integer.valueOf(i));
            if (linkedList2 != null) {
                linkedList = new LinkedList(linkedList2);
            } else {
                linkedList = null;
            }
        }
        if (linkedList == null || linkedList.size() <= 0) {
            return true;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next != null) {
                try {
                    if (next instanceof LongLinkDataCallback) {
                        ELongLinkStatus eLongLinkStatus = b[i2];
                        eLongLinkStatus.setRequestId(i3);
                        String name = next.getClass().getName();
                        Log.d("JNILongLink", "className = " + name);
                        ((LongLinkDataCallback) next).onReceiveData(eLongLinkStatus, i3, bArr, z);
                        Log.d("JNILongLink", "className = " + name + "done");
                    }
                } catch (Exception e) {
                    Log.e("JNILongLink", "className = " + next.getClass().getName() + ",exception = " + e.toString());
                    if (JNIInitializer.isDebug()) {
                        throw e;
                    }
                }
            }
        }
        return true;
    }

    public static boolean register(long j, int i, Object obj) {
        boolean z;
        if (obj != null) {
            StringBuilder a2 = be8.a("register moduleId = ", i, ", callback = ");
            a2.append(obj.getClass().getName());
            Log.e("JNILongLink", a2.toString());
        } else {
            Log.e("JNILongLink", "register moduleId = " + i + ", callback = " + obj);
        }
        synchronized (NALongLink.class) {
            LinkedList<Object> linkedList = f1174a.get(Integer.valueOf(i));
            if (linkedList == null) {
                LinkedList<Object> linkedList2 = new LinkedList<>();
                linkedList2.add(obj);
                f1174a.put(Integer.valueOf(i), linkedList2);
                z = true;
            } else {
                z = false;
                if (!linkedList.contains(obj)) {
                    linkedList.add(obj);
                    f1174a.put(Integer.valueOf(i), linkedList);
                }
            }
        }
        if (z) {
            return nativeRegister(j, i);
        }
        return true;
    }

    public static int release(long j) {
        return nativeRelease(j);
    }

    public static int sendData(long j, int i, int i2, byte[] bArr) {
        return nativeSendData(j, i, i2, bArr);
    }

    public static int sendFileData(long j, int i, int i2, String str, ArrayList<LongLinkFileData> arrayList) {
        return nativeSendFileData(j, i, i2, str, arrayList);
    }

    public static boolean start(long j) {
        return nativeStart(j);
    }

    public static boolean stop(long j) {
        return nativeStop(j);
    }

    public static boolean unRegister(long j, int i, Object obj) {
        LinkedList<Object> linkedList;
        if (obj != null) {
            StringBuilder a2 = be8.a("unegister moduleId = ", i, ", callback = ");
            a2.append(obj.getClass().getName());
            Log.e("JNILongLink", a2.toString());
        } else {
            Log.e("JNILongLink", "unregister moduleId = " + i + ", callback = " + obj);
        }
        synchronized (NALongLink.class) {
            linkedList = f1174a.get(Integer.valueOf(i));
            if (linkedList != null) {
                if (obj != null) {
                    linkedList.remove(obj);
                }
                if (linkedList.isEmpty()) {
                    f1174a.remove(Integer.valueOf(i));
                }
            }
        }
        if (linkedList == null) {
            return false;
        }
        if (linkedList.isEmpty()) {
            return nativeUnRegister(j, i);
        }
        return true;
    }
}
