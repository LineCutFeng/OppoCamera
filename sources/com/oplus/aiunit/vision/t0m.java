package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThreadUtil.java */
/* loaded from: classes.dex */
public final class t0m implements sba {

    /* renamed from: a  reason: collision with root package name */
    public static volatile Handler f10169a;
    public static volatile ExecutorService b;
    public static final t0m c = new t0m();

    public static Handler b() {
        if (f10169a == null) {
            f10169a = new Handler(Looper.getMainLooper());
        }
        return f10169a;
    }

    public static Future c(Runnable runnable) {
        ExecutorService executorService;
        synchronized (t0m.class) {
            if (b == null) {
                b = Executors.newCachedThreadPool();
            }
            executorService = b;
        }
        return executorService.submit(runnable);
    }

    @Override // com.oplus.aiunit.vision.sba
    public Object a(Map map) {
        Intrinsics.checkNotNullParameter(map, "hdrInfoOutMap");
        Object obj = map.get(Constants.GLOBAL_KEY_LOCAL_HDR_INFO_KEY_BYTE_ARRAY);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.ByteArray");
        return (byte[]) obj;
    }

    @Override // com.oplus.aiunit.vision.sba
    public LinkedHashMap convert(Object obj) {
        byte[] bArr = (byte[]) obj;
        Intrinsics.checkNotNullParameter(bArr, "metaInput");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Constants.GLOBAL_KEY_HDR_TYPE, IPluginMetaDelegate.HdrScheme.SCHEME_LOCAL_HDR);
        linkedHashMap.put(Constants.GLOBAL_KEY_LOCAL_HDR_INFO_KEY_BYTE_ARRAY, bArr);
        return linkedHashMap;
    }
}
