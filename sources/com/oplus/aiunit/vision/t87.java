package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapBundleKey;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EnglishLabelDictionary.kt */
/* loaded from: classes8.dex */
public final class t87 {

    /* renamed from: a  reason: collision with root package name */
    public static final HashMap<Integer, List<String>> f10248a = new HashMap<>();
    public static final HashMap<Integer, List<String>> b = new HashMap<>();
    public static final HashMap<Integer, List<String>> c = new HashMap<>();
    public static int d;

    /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: java.io.Closeable[] */
    /* JADX WARN: Multi-variable type inference failed */
    public static Object a(HashMap hashMap) {
        ByteArrayInputStream byteArrayInputStream;
        ObjectOutputStream objectOutputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        Throwable th;
        ObjectInputStream objectInputStream;
        Exception e;
        Intrinsics.checkNotNullParameter(hashMap, MapBundleKey.MapObjKey.OBJ_SL_OBJ);
        Object obj = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
        } catch (Exception e2) {
            e = e2;
            byteArrayOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            byteArrayInputStream = null;
            byteArrayOutputStream = null;
            objectOutputStream = null;
        }
        try {
            objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                objectOutputStream.writeObject(hashMap);
                byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                try {
                    objectInputStream = new ObjectInputStream(byteArrayInputStream);
                    try {
                        try {
                            obj = objectInputStream.readObject();
                            yfa.c(objectInputStream, byteArrayInputStream, objectOutputStream, byteArrayOutputStream);
                        } catch (Exception e3) {
                            e = e3;
                            kg8.K("ILabelDictionary", "deepClone, Exception = " + e, null);
                            yfa.c(objectInputStream, byteArrayInputStream, objectOutputStream, byteArrayOutputStream);
                            return obj;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        obj = objectInputStream;
                        yfa.c(obj, byteArrayInputStream, objectOutputStream, byteArrayOutputStream);
                        throw th;
                    }
                } catch (Exception e4) {
                    e = e4;
                    objectInputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    yfa.c(obj, byteArrayInputStream, objectOutputStream, byteArrayOutputStream);
                    throw th;
                }
            } catch (Exception e5) {
                e = e5;
                byteArrayInputStream = null;
                objectInputStream = null;
            } catch (Throwable th5) {
                th = th5;
                byteArrayInputStream = null;
            }
        } catch (Exception e6) {
            e = e6;
            byteArrayInputStream = null;
            objectOutputStream = null;
            objectInputStream = null;
            kg8.K("ILabelDictionary", "deepClone, Exception = " + e, null);
            yfa.c(objectInputStream, byteArrayInputStream, objectOutputStream, byteArrayOutputStream);
            return obj;
        } catch (Throwable th6) {
            th = th6;
            byteArrayInputStream = null;
            objectOutputStream = null;
        }
        return obj;
    }
}
