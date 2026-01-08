package com.baidu.mapapi;

import android.app.Application;
import android.content.Context;
import com.baidu.vi.VIContext;

/* loaded from: classes.dex */
public class JNIInitializer {

    /* renamed from: a  reason: collision with root package name */
    private static Context f564a;

    public static Context getCachedContext() {
        return f564a;
    }

    public static void setContext(Application application) {
        if (application != null) {
            if (f564a == null) {
                f564a = application;
            }
            VIContext.init(application);
            return;
        }
        throw new RuntimeException();
    }
}
