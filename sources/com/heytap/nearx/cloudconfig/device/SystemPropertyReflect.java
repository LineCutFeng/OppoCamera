package com.heytap.nearx.cloudconfig.device;

import com.heytap.cloudkit.libcommon.provider.CloudAcrossProcDataProvider;
import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;
import com.heytap.nearx.cloudconfig.util.LogUtils;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: reflectUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0013\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002J\u0019\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0002J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000fJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0011J\u0019\u0010\u0012\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007H\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0004X\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/heytap/nearx/cloudconfig/device/SystemPropertyReflect;", "", "()V", "sClassSystemProperties", "Ljava/lang/Class;", "findClass", "clazz", "", "get", "key", "def", CloudAcrossProcDataProvider.METHOD_GET_BOOLEAN, "", "defValue", CloudAcrossProcDataProvider.METHOD_GET_INT, "", CloudAcrossProcDataProvider.METHOD_GET_LONG, "", "set", "", "value", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class SystemPropertyReflect {
    public static final SystemPropertyReflect INSTANCE;
    private static Class<?> sClassSystemProperties;

    static {
        SystemPropertyReflect systemPropertyReflect = new SystemPropertyReflect();
        INSTANCE = systemPropertyReflect;
        sClassSystemProperties = systemPropertyReflect.findClass(CloudDeviceInfoUtil.PHONE_SYSTEM_PROPERTIES);
    }

    private SystemPropertyReflect() {
    }

    private final Class<?> findClass(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            LogUtils logUtils = LogUtils.INSTANCE;
            String message = e.getMessage();
            if (message == null) {
                message = "findClassError";
            }
            logUtils.w("SystemPropertyReflect", message, e, new Object[0]);
            return null;
        }
    }

    public final String get(String str) {
        Intrinsics.checkParameterIsNotNull(str, "key");
        Class<?> cls = sClassSystemProperties;
        if (cls == null) {
            return null;
        }
        if (cls == null) {
            try {
                Intrinsics.throwNpe();
            } catch (Throwable th) {
                LogUtils logUtils = LogUtils.INSTANCE;
                String message = th.getMessage();
                if (message == null) {
                    message = "getError";
                }
                logUtils.w("SystemPropertyReflect", message, th, new Object[0]);
                return null;
            }
        }
        Object invoke = cls.getMethod("get", String.class).invoke(null, str);
        if (invoke != null) {
            return (String) invoke;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
    }

    public final boolean getBoolean(String str, boolean z) {
        Intrinsics.checkParameterIsNotNull(str, "key");
        Class<?> cls = sClassSystemProperties;
        if (cls == null) {
            return false;
        }
        if (cls == null) {
            try {
                Intrinsics.throwNpe();
            } catch (Throwable th) {
                LogUtils logUtils = LogUtils.INSTANCE;
                String message = th.getMessage();
                if (message == null) {
                    message = "getBooleanError";
                }
                logUtils.w("SystemPropertyReflect", message, th, new Object[0]);
                return false;
            }
        }
        Object invoke = cls.getMethod(CloudAcrossProcDataProvider.METHOD_GET_BOOLEAN, String.class, Boolean.TYPE).invoke(null, str, Boolean.valueOf(z));
        if (invoke != null) {
            return ((Boolean) invoke).booleanValue();
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final int getInt(String str, int i) {
        Intrinsics.checkParameterIsNotNull(str, "key");
        Class<?> cls = sClassSystemProperties;
        if (cls == null) {
            return i;
        }
        if (cls == null) {
            try {
                Intrinsics.throwNpe();
            } catch (Throwable th) {
                LogUtils logUtils = LogUtils.INSTANCE;
                String message = th.getMessage();
                if (message == null) {
                    message = "getIntError";
                }
                logUtils.w("SystemPropertyReflect", message, th, new Object[0]);
                return i;
            }
        }
        Object invoke = cls.getMethod(CloudAcrossProcDataProvider.METHOD_GET_INT, String.class, Integer.TYPE).invoke(null, str, Integer.valueOf(i));
        if (invoke != null) {
            return ((Integer) invoke).intValue();
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
    }

    public final long getLong(String str, long j) {
        Intrinsics.checkParameterIsNotNull(str, "key");
        Class<?> cls = sClassSystemProperties;
        if (cls == null) {
            return j;
        }
        if (cls == null) {
            try {
                Intrinsics.throwNpe();
            } catch (Throwable th) {
                LogUtils logUtils = LogUtils.INSTANCE;
                String message = th.getMessage();
                if (message == null) {
                    message = "getLongError";
                }
                logUtils.w("SystemPropertyReflect", message, th, new Object[0]);
                return j;
            }
        }
        Object invoke = cls.getMethod(CloudAcrossProcDataProvider.METHOD_GET_LONG, String.class, Long.TYPE).invoke(null, str, Long.valueOf(j));
        if (invoke != null) {
            return ((Long) invoke).longValue();
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Long");
    }

    public final void set(String str, String str2) {
        Intrinsics.checkParameterIsNotNull(str, "key");
        Intrinsics.checkParameterIsNotNull(str2, "value");
        Class<?> cls = sClassSystemProperties;
        if (cls != null) {
            if (cls == null) {
                try {
                    Intrinsics.throwNpe();
                } catch (Throwable th) {
                    LogUtils logUtils = LogUtils.INSTANCE;
                    String message = th.getMessage();
                    if (message == null) {
                        message = "setError";
                    }
                    logUtils.w("SystemPropertyReflect", message, th, new Object[0]);
                    return;
                }
            }
            cls.getMethod("set", String.class, String.class).invoke(null, str, str2);
        }
    }

    public final String get(String str, String str2) {
        Intrinsics.checkParameterIsNotNull(str, "key");
        Intrinsics.checkParameterIsNotNull(str2, "def");
        Class<?> cls = sClassSystemProperties;
        if (cls == null) {
            return str2;
        }
        if (cls == null) {
            try {
                Intrinsics.throwNpe();
            } catch (Throwable th) {
                LogUtils logUtils = LogUtils.INSTANCE;
                String message = th.getMessage();
                if (message == null) {
                    message = "getError";
                }
                logUtils.w("SystemPropertyReflect", message, th, new Object[0]);
                return str2;
            }
        }
        Object invoke = cls.getMethod("get", String.class, String.class).invoke(null, str, str2);
        if (invoke != null) {
            return (String) invoke;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
    }
}
