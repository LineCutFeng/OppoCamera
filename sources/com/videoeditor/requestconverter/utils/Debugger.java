package com.videoeditor.requestconverter.utils;

import android.database.Cursor;
import android.graphics.Bitmap;
import android.os.Environment;
import android.util.Log;
import com.oplus.aiunit.vision.eq;
import com.oplus.aiunit.vision.i3c;
import com.oplus.aiunit.vision.zm7;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.Calendar;

/* loaded from: classes4.dex */
public class Debugger {
    public static final boolean DEBUG = true;
    public static final boolean IS_BITMAP_DEBUG = true;
    private static final boolean LOGD = true;
    private static final boolean LOGI = true;
    private static final boolean LOGV = true;
    public static final int QUALITY_MAX = 100;
    public static final int QUALITY_MIDDLE = 80;
    private static final String TAG = "Debugger";
    private static final boolean TRACE_DEBUG = false;
    private static volatile long sCurTime;
    private static volatile long sStartTime;
    public static final String BITMAP_DUMP_FOLDER = "/.DebuggerIssue/";
    public static final String BITMAP_DUMP_PATH = Environment.getExternalStorageDirectory().toString() + BITMAP_DUMP_FOLDER;
    public static final boolean HYPNUS_ON = SystemProperties.getBoolean("videoeditor.hypnus.on", true);
    private static final boolean LOGW = true;
    private static final boolean LOGE = true;
    private static final boolean LOGXML = SystemProperties.getBoolean("debug.videoeditor.log.vdumpxml", false);
    private static final boolean LOGSTATICS = SystemProperties.getBoolean("debug.videoeditor.log.vstatics", false);
    private static final boolean LOGPERF = SystemProperties.getBoolean("debug.videoeditor.log.vperformance", false);
    private static long sTime = System.currentTimeMillis();

    private static String convertToString(String... strArr) {
        StringBuilder sb = new StringBuilder();
        for (String str : strArr) {
            sb.append(str);
        }
        return sb.toString();
    }

    public static void d(String str, String str2) {
        Log.d(str, str2);
    }

    public static void dumpBitmap(Bitmap bitmap, String str) {
        Throwable th;
        FileOutputStream fileOutputStream;
        IOException e;
        String a2 = eq.a(str, ".jpg");
        String str2 = BITMAP_DUMP_PATH;
        File file = new File(str2);
        if (!file.exists()) {
            Log.i(TAG, "<dumpBitmap> create galleryIssueFilePath");
            if (!file.mkdir()) {
                Log.e(TAG, "<dumpBitmap> failed to mkdir!");
            }
        }
        try {
            File file2 = new File(str2, a2);
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    fileOutputStream = new FileOutputStream(file2.getFile());
                } catch (IOException e2) {
                    e = e2;
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = fileOutputStream2;
            }
            try {
                bitmap.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream);
                fileOutputStream.close();
            } catch (IOException e3) {
                e = e3;
                fileOutputStream2 = fileOutputStream;
                e.printStackTrace();
                Log.e(TAG, "<dumpBitmap> IOException", e.getCause());
                if (fileOutputStream2 != null) {
                    fileOutputStream2.close();
                }
            } catch (Throwable th3) {
                th = th3;
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                        Log.e(TAG, "<dumpBitmap> close FileOutputStream", e4.getCause());
                    }
                }
                throw th;
            }
        } catch (IOException e5) {
            while (true) {
                e5.printStackTrace();
                Log.e(TAG, "<dumpBitmap> close FileOutputStream", e5.getCause());
                return;
            }
        }
    }

    public static void dumpCursor(Cursor cursor) {
        dumpCursor("dumpCursor", cursor);
    }

    public static void dumpString(String str, String str2, String str3) {
        Throwable th;
        IOException e;
        BufferedWriter bufferedWriter;
        try {
            BufferedWriter bufferedWriter2 = null;
            try {
                try {
                    File file = new File(str2);
                    if (!file.exists()) {
                        boolean mkdir = file.mkdir();
                        d(TAG, "dumpString, mkdir result: " + mkdir);
                    }
                    File file2 = new File(str2 + File.separator + str3);
                    if (file2.exists()) {
                        file2.delete();
                    }
                    file2.createNewFile();
                    bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file2.getAbsolutePath(), false), StandardCharsets.UTF_8));
                } catch (IOException e2) {
                    e = e2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                bufferedWriter.write(str);
                bufferedWriter.close();
                bufferedWriter.close();
            } catch (IOException e3) {
                e = e3;
                bufferedWriter2 = bufferedWriter;
                e.printStackTrace();
                if (bufferedWriter2 != null) {
                    bufferedWriter2.close();
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedWriter2 = bufferedWriter;
                if (bufferedWriter2 != null) {
                    try {
                        bufferedWriter2.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (IOException e5) {
            while (true) {
                e5.printStackTrace();
                return;
            }
        }
    }

    public static void e(String str, String str2) {
        if (LOGE) {
            Log.e(str, str2);
        }
    }

    public static String formatCalendar(long j) {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(j);
        return "(" + j + " = " + instance.get(1) + "/" + (instance.get(2) + 1) + "/" + instance.get(5) + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + instance.get(11) + EventType.EventAssociationExtra.JOINT + instance.get(12) + EventType.EventAssociationExtra.JOINT + instance.get(13) + ")";
    }

    public static long getTime(long j) {
        return System.currentTimeMillis() - j;
    }

    public static String getTimeStr(long j) {
        return i3c.a(j, new StringBuilder(), "ms");
    }

    public static void i(String str, String str2) {
        Log.i(str, str2);
    }

    public static boolean isDebug() {
        return SystemProperties.getBoolean("persist.sys.assert.panic", false);
    }

    public static void logCalendar(String str, String str2, long j) {
        StringBuilder b = zm7.b(str2, " : ");
        b.append(formatCalendar(j));
        d(str, b.toString());
    }

    public static void outputBitmap(Bitmap bitmap, String str) {
        Throwable th;
        Exception e;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(new File(Environment.getExternalStorageDirectory().getAbsolutePath() + "/test2/" + str + "_" + bitmap + ".png").getFile());
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            Utils.closeSilently(fileOutputStream);
        } catch (Exception e3) {
            e = e3;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            Utils.closeSilently(fileOutputStream2);
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            Utils.closeSilently(fileOutputStream2);
            throw th;
        }
    }

    public static void printStack(Exception exc) {
        if (!SystemUtils.isEuFlavor() && exc != null) {
            exc.printStackTrace();
        }
    }

    public static void removeDumpBitmapCache() {
        FileUtil.deleteFile(new File(BITMAP_DUMP_PATH));
    }

    public static void setTime(long j) {
        sTime = j;
    }

    public static long startTime() {
        sStartTime = System.currentTimeMillis();
        return sStartTime;
    }

    public static long update() {
        sCurTime = System.currentTimeMillis();
        return sCurTime - sStartTime;
    }

    public static void v(String str, String str2) {
        Log.v(str, str2);
    }

    public static void vPerformance(String str, String str2) {
        if (LOGPERF) {
            Log.v(str, str2);
        }
    }

    public static void w(String str, String str2) {
        if (LOGW) {
            Log.w(str, str2);
        }
    }

    public static void d(String str, String str2, Throwable th) {
        Log.d(str, str2, th);
    }

    public static void dumpCursor(String str, Cursor cursor) {
        if (cursor != null) {
            d(str, "start dumpCursor " + cursor);
            int columnCount = cursor.getColumnCount();
            int i = 0;
            if (cursor.getPosition() == -1) {
                while (i < columnCount) {
                    d(str, "key = " + cursor.getColumnName(i));
                    i++;
                }
            } else {
                while (i < columnCount) {
                    d(str, "key = [" + cursor.getColumnName(i) + "], value = [" + cursor.getString(i) + "]");
                    i++;
                }
            }
            d(str, "end dumpCursor " + cursor);
        }
    }

    public static long getTime() {
        return sTime;
    }

    public static void i(String str, String str2, Throwable th) {
        Log.i(str, str2, th);
    }

    public static void v(String str, String str2, Throwable th) {
        Log.v(str, str2, th);
    }

    public static void e(String str, String str2, Throwable th) {
        if (LOGE) {
            Log.e(str, str2, th);
        }
    }

    public static void w(String str, String str2, Throwable th) {
        if (LOGW) {
            Log.w(str, str2, th);
        }
    }

    public static void w(String str, Throwable th) {
        if (LOGW) {
            Log.w(str, th);
        }
    }

    public static void outputBitmap(Bitmap bitmap, int i) {
        outputBitmap(bitmap, "" + i);
    }

    public static void logCalendar(String str, long j) {
        d(str, formatCalendar(j));
    }

    public static void traceEnd() {
    }

    public static void traceBegin(String str) {
    }
}
