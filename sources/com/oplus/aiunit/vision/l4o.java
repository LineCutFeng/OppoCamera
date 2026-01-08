package com.oplus.aiunit.vision;

import android.os.ServiceManager;
import android.util.Log;
import android.view.IWindowManager;
import android.view.OplusBaseLayoutParams;
import android.view.WindowManager;
import androidx.annotation.RequiresApi;
import com.oplus.compat.utils.util.UnSupportedApiVersionException;
import com.oplus.utils.reflect.RefClass;
import com.oplus.utils.reflect.RefMethod;

/* compiled from: WindowManagerNative.java */
/* loaded from: classes7.dex */
public final class l4o {

    /* compiled from: WindowManagerNative.java */
    /* loaded from: classes7.dex */
    public static class a {
        @RequiresApi(api = 24)

        /* renamed from: a  reason: collision with root package name */
        public static final int f6618a;

        static {
            try {
                int i = kbn.f6254a;
                Integer num = 0;
                num.intValue();
                Integer num2 = 1;
                f6618a = num2.intValue();
                Integer num3 = 2;
                num3.intValue();
                Integer num4 = 3;
                num4.intValue();
                Integer num5 = 0;
                num5.intValue();
                Integer num6 = 1;
                num6.intValue();
                Integer num7 = 2;
                num7.intValue();
            } catch (Throwable th) {
                Log.e("WindowManagerNative", th.toString());
            }
        }

        @RequiresApi(api = 24)
        public static void a(WindowManager.LayoutParams layoutParams, int i) {
            int i2 = kbn.f6254a;
            try {
                OplusBaseLayoutParams oplusBaseLayoutParams = (OplusBaseLayoutParams) hel.j(OplusBaseLayoutParams.class, layoutParams);
                if (oplusBaseLayoutParams != null) {
                    oplusBaseLayoutParams.ignoreHomeMenuKey = i;
                }
            } catch (NoSuchFieldError e) {
                Log.e("WindowManagerNative", e.toString());
                throw new UnSupportedApiVersionException("no permission to access the blocked field:" + e.toString());
            }
        }
    }

    /* compiled from: WindowManagerNative.java */
    /* loaded from: classes7.dex */
    public static class b {
        private static RefMethod<Integer> getInitialDisplayDensity;
        private static RefMethod<Void> watchRotation;

        static {
            RefClass.load(b.class, IWindowManager.class);
        }
    }

    @RequiresApi(api = 21)
    public static int a() {
        int i = kbn.f6254a;
        return ((Integer) b.getInitialDisplayDensity.call(IWindowManager.Stub.asInterface(ServiceManager.getService("window")), 0)).intValue();
    }

    @RequiresApi(api = 21)
    public static boolean b(int i) {
        int i2 = kbn.f6254a;
        return IWindowManager.Stub.asInterface(ServiceManager.getService("window")).hasNavigationBar(i);
    }
}
