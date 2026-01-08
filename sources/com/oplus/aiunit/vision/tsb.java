package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.WorkerThread;
import com.heytap.cloudkit.libcommon.config.CloudConfig;
import com.heytap.cloudkit.libcommon.netrequest.CloudCommonService;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudServerConfig;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LoadLibraryTool.kt */
/* loaded from: classes10.dex */
public final class tsb {

    /* renamed from: a  reason: collision with root package name */
    public static volatile boolean f10492a;
    public static Context b;
    public static CloudConfig c;
    public static String d;
    public static volatile CloudServerConfig e;

    @WorkerThread
    public static CloudServerConfig a() {
        if (e == null) {
            synchronized (CloudServerConfig.class) {
                if (e == null) {
                    el3.d("CloudAppContext", "getCloudServerConfigByRequest requestConfig");
                    ck3.a("CloudAppContext", (CloudCommonService) xf3.c(), "");
                }
            }
        }
        return e;
    }

    @JvmStatic
    public static final synchronized void b(String str) {
        synchronized (tsb.class) {
            Intrinsics.checkNotNullParameter(str, "targetLibrary");
            if (!f10492a) {
                System.loadLibrary(str);
            }
        }
    }
}
