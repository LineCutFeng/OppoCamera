package com.platform.usercenter.tools.log;

import android.util.Log;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.o58;
import com.platform.usercenter.tools.env.EnvConstantManager;
import com.platform.usercenter.tools.os.SystemPropertyUtils;

/* loaded from: classes4.dex */
public class UCLogUtil {
    private static final String COLON = ":";
    private static final String ERROR_OCCURRED_WITH = "Error occurred with ";
    private static final String INFO = "info:";
    private static final String PERSIST_SYS_ASSERT_ENABLE = "persist.sys.assert.enable";
    private static final String PERSIST_SYS_ASSERT_PANIC = "persist.sys.assert.panic";
    private static final String POINT = ".";
    private static String TAG = "UserCenter";
    private static final String VALUE_FALSE = "false";
    private static final String VALUE_TRUE = "true";
    private static final boolean LOGGABLE = Log.isLoggable("UserCenter", 2);
    private static boolean mLogButton = true;
    private static ILog sLogImpl = null;
    private static boolean IS_OPEN_SYS_LOG = isOpenSysLog();

    private UCLogUtil() {
    }

    public static void d(String str, int i) {
        ILog iLog = sLogImpl;
        if (iLog != null) {
            iLog.d(o58.a(new StringBuilder(), TAG, ":", str), String.valueOf(i));
        } else if (getDecideResult()) {
            Log.d(o58.a(new StringBuilder(), TAG, ":", str), String.valueOf(i));
        }
    }

    public static void dAll(String str, String str2) {
        if (sLogImpl != null) {
            if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
                if (((long) str2.length()) <= ((long) ConfigPackage.FRAME_SIZE_4)) {
                    sLogImpl.d(str, str2);
                    return;
                }
                while (str2.length() > 3072) {
                    String substring = str2.substring(0, ConfigPackage.FRAME_SIZE_4);
                    str2 = str2.replace(substring, "");
                    sLogImpl.d(str, substring);
                }
                sLogImpl.d(str, str2);
            }
        } else if (getDecideResult() && str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            if (((long) str2.length()) <= ((long) ConfigPackage.FRAME_SIZE_4)) {
                Log.d(str, str2);
                return;
            }
            while (str2.length() > 3072) {
                String substring2 = str2.substring(0, ConfigPackage.FRAME_SIZE_4);
                str2 = str2.replace(substring2, "");
                Log.d(str, substring2);
            }
            Log.d(str, str2);
        }
    }

    public static void detailE(String str) {
        if (sLogImpl != null) {
            sLogImpl.e(TAG, getDetailString(str).toString());
        } else if (getDecideResult()) {
            Log.e(TAG, getDetailString(str).toString());
        }
    }

    public static void detailI(String str) {
        int i = 0;
        if (sLogImpl != null) {
            while (i <= str.length() / 1000) {
                int i2 = i * 1000;
                i++;
                int i3 = i * 1000;
                if (i3 > str.length()) {
                    i3 = str.length();
                }
                ILog iLog = sLogImpl;
                String str2 = TAG;
                iLog.i(str2, INFO + str.substring(i2, i3));
            }
        } else if (getDecideResult()) {
            while (i <= str.length() / 1000) {
                int i4 = i * 1000;
                i++;
                int i5 = i * 1000;
                if (i5 > str.length()) {
                    i5 = str.length();
                }
                String str3 = TAG;
                Log.i(str3, INFO + str.substring(i4, i5));
            }
        }
    }

    public static boolean devMode() {
        return IS_OPEN_SYS_LOG;
    }

    public static void e(String str, String str2) {
        ILog iLog = sLogImpl;
        if (iLog != null) {
            iLog.e(o58.a(new StringBuilder(), TAG, ":", str), str2);
        } else if (getDecideResult()) {
            Log.e(TAG + ":" + str, str2);
        }
    }

    public static boolean getDecideResult() {
        if (!mLogButton || (!EnvConstantManager.getInstance().DEBUG() && !LOGGABLE && !IS_OPEN_SYS_LOG)) {
            return false;
        }
        return true;
    }

    private static StringBuilder getDetailString(String str) {
        StringBuilder sb = new StringBuilder();
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        sb.append(str);
        sb.append(" --> ");
        sb.append(stackTrace[1].getClassName());
        sb.append(" ( ");
        sb.append(stackTrace[1].getLineNumber());
        sb.append(" )");
        return sb;
    }

    public static ILog getLogImp() {
        return sLogImpl;
    }

    public static void i(String str, String str2) {
        ILog iLog = sLogImpl;
        if (iLog != null) {
            iLog.i(o58.a(new StringBuilder(), TAG, POINT, str), str2);
        } else if (getDecideResult()) {
            Log.i(TAG + POINT + str, str2);
        }
    }

    public static void init(String str) {
        TAG = str;
    }

    private static boolean isOpenSysLog() {
        String str = SystemPropertyUtils.get(PERSIST_SYS_ASSERT_PANIC, "false");
        String str2 = SystemPropertyUtils.get(PERSIST_SYS_ASSERT_ENABLE, "false");
        if ("true".equalsIgnoreCase(str) || "true".equalsIgnoreCase(str2)) {
            return true;
        }
        return false;
    }

    public static void setLogImpl(ILog iLog) {
        sLogImpl = iLog;
    }

    public static void switchLogButton(boolean z) {
        mLogButton = z;
    }

    public static void synSysLogStatus() {
        if (!devMode() && isOpenSysLog()) {
            IS_OPEN_SYS_LOG = true;
        }
    }

    public static void traceE(String str) {
        if (getDecideResult()) {
            Log.e(TAG, str, new Exception(str));
        }
    }

    public static void w(String str, String str2) {
        ILog iLog = sLogImpl;
        if (iLog != null) {
            iLog.w(o58.a(new StringBuilder(), TAG, ":", str), str2);
        } else if (getDecideResult()) {
            Log.w(TAG + ":" + str, str2);
        }
    }

    public static void e(String str) {
        ILog iLog = sLogImpl;
        if (iLog != null) {
            iLog.e(TAG, str);
        } else if (getDecideResult()) {
            Log.e(TAG, str);
        }
    }

    public static void i(String str, int i) {
        ILog iLog = sLogImpl;
        if (iLog != null) {
            iLog.i(o58.a(new StringBuilder(), TAG, ":", str), String.valueOf(i));
        } else if (getDecideResult()) {
            Log.i(o58.a(new StringBuilder(), TAG, ":", str), String.valueOf(i));
        }
    }

    public static void e(String str, Exception exc) {
        ILog iLog = sLogImpl;
        if (iLog != null) {
            String a2 = o58.a(new StringBuilder(), TAG, ":", str);
            iLog.e(a2, ERROR_OCCURRED_WITH + exc.getClass());
        } else if (getDecideResult()) {
            String a3 = o58.a(new StringBuilder(), TAG, ":", str);
            Log.e(a3, ERROR_OCCURRED_WITH + exc.getClass());
        }
    }

    public static void d(String str, String str2) {
        ILog iLog = sLogImpl;
        if (iLog != null) {
            iLog.d(o58.a(new StringBuilder(), TAG, ":", str), str2);
        } else if (getDecideResult()) {
            Log.d(TAG + ":" + str, str2);
        }
    }

    public static void d(String str) {
        ILog iLog = sLogImpl;
        if (iLog != null) {
            iLog.d(TAG, str);
        } else if (getDecideResult()) {
            Log.d(TAG, str);
        }
    }

    public static void i(String str) {
        ILog iLog = sLogImpl;
        if (iLog != null) {
            iLog.i(TAG, str);
        } else if (getDecideResult()) {
            Log.i(TAG, str);
        }
    }

    public static void e(Exception exc) {
        ILog iLog = sLogImpl;
        if (iLog != null) {
            String str = TAG;
            iLog.e(str, ERROR_OCCURRED_WITH + exc.getClass());
        } else if (getDecideResult()) {
            String str2 = TAG;
            Log.e(str2, ERROR_OCCURRED_WITH + exc.getClass());
        }
    }

    public static void i(String str, double d) {
        ILog iLog = sLogImpl;
        if (iLog != null) {
            iLog.i(o58.a(new StringBuilder(), TAG, ":", str), String.valueOf(d));
        } else if (getDecideResult()) {
            Log.i(o58.a(new StringBuilder(), TAG, ":", str), String.valueOf(d));
        }
    }

    public static void i(String str, long j) {
        ILog iLog = sLogImpl;
        if (iLog != null) {
            iLog.i(o58.a(new StringBuilder(), TAG, ":", str), String.valueOf(j));
        } else if (getDecideResult()) {
            Log.i(o58.a(new StringBuilder(), TAG, ":", str), String.valueOf(j));
        }
    }

    public static void i(String str, float f) {
        ILog iLog = sLogImpl;
        if (iLog != null) {
            iLog.i(o58.a(new StringBuilder(), TAG, ":", str), String.valueOf(f));
        } else if (getDecideResult()) {
            Log.i(o58.a(new StringBuilder(), TAG, ":", str), String.valueOf(f));
        }
    }
}
