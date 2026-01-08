package com.atlas.statistic;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.oplus.aiunit.vision.zm7;

/* loaded from: classes.dex */
public class StatisticLog {
    public static boolean DEBUG_VERSION = false;
    static long time;

    public static void ERROR(String str) {
        if (DEBUG_VERSION) {
            StackTraceElement stackTraceElement = new Exception().getStackTrace()[1];
            String fileName = stackTraceElement.getFileName();
            Log.e(fileName, stackTraceElement.getMethodName() + "::" + str);
        }
    }

    public static void Log(String str) {
        if (DEBUG_VERSION) {
            StackTraceElement stackTraceElement = new Exception().getStackTrace()[1];
            String fileName = stackTraceElement.getFileName();
            Log.i(fileName, stackTraceElement.getMethodName() + "::" + str);
        }
    }

    public static void Logd(String str) {
        try {
            if (DEBUG_VERSION) {
                StackTraceElement stackTraceElement = new Exception().getStackTrace()[1];
                String tagByFileName = getTagByFileName(stackTraceElement.getFileName());
                Log.d(tagByFileName, stackTraceElement.getMethodName() + "[" + stackTraceElement.getLineNumber() + "]::" + str);
            }
        } catch (Exception unused) {
        }
    }

    public static void Logw(String str) {
        if (DEBUG_VERSION) {
            StackTraceElement stackTraceElement = new Exception().getStackTrace()[1];
            String fileName = stackTraceElement.getFileName();
            Log.w(fileName, stackTraceElement.getMethodName() + "::" + str);
        }
    }

    private static String getTagByFileName(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return str.replace(".java", "");
    }

    public static void printEnterLog() {
        if (DEBUG_VERSION) {
            Exception exc = new Exception();
            StackTraceElement stackTraceElement = exc.getStackTrace()[1];
            StackTraceElement stackTraceElement2 = exc.getStackTrace()[2];
            String fileName = stackTraceElement.getFileName();
            Log.i(fileName, "enter [" + stackTraceElement.getClassName() + "::" + stackTraceElement.getMethodName() + "] from [" + stackTraceElement2.getClassName() + "::" + stackTraceElement2.getMethodName() + "]");
        }
    }

    public static void printRunTime(String str) {
        if (DEBUG_VERSION) {
            long nanoTime = System.nanoTime() - time;
            time = System.nanoTime();
            StringBuilder b = zm7.b(str, ": cost ");
            b.append((((double) nanoTime) * 1.0d) / 1000000.0d);
            b.append(" ms");
            Log(b.toString());
        }
    }

    public static void startTimer() {
        time = System.nanoTime();
    }

    public static void Log(Object... objArr) {
        if (DEBUG_VERSION && objArr != null) {
            try {
                StringBuffer stringBuffer = new StringBuffer();
                for (int i = 0; i < objArr.length; i++) {
                    stringBuffer.append(objArr[i]);
                    if (i < objArr.length - 1) {
                        stringBuffer.append(" | ");
                    }
                }
                StackTraceElement stackTraceElement = new Exception().getStackTrace()[1];
                String tagByFileName = getTagByFileName(stackTraceElement.getFileName());
                Log.i(tagByFileName, stackTraceElement.getMethodName() + "[" + stackTraceElement.getLineNumber() + "]::" + stringBuffer.toString());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void init(Context context) {
    }
}
