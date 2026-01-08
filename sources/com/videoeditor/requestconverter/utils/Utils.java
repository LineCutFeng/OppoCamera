package com.videoeditor.requestconverter.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Log;
import com.oplus.aiunit.vision.kw5;
import java.io.Closeable;
import java.io.InterruptedIOException;
import java.nio.ByteBuffer;

/* loaded from: classes4.dex */
public class Utils {
    private static final String DEBUG_TAG = "VideoEditorDebug";
    private static final long INITIALCRC = -1;
    private static final boolean IS_DEBUG_BUILD;
    private static final String MASK_STRING = "********************************";
    private static final long POLY64REV = -7661587058870466123L;
    public static final float RANGE_180 = 180.0f;
    public static final float RANGE_360 = 360.0f;
    private static final String TAG = "Utils";
    private static long[] sCrcTable = new long[256];

    static {
        boolean z;
        long j;
        String str = Build.TYPE;
        if (str.equals("eng") || str.equals("userdebug")) {
            z = true;
        } else {
            z = false;
        }
        IS_DEBUG_BUILD = z;
        for (int i = 0; i < 256; i++) {
            long j2 = (long) i;
            for (int i2 = 0; i2 < 8; i2++) {
                if ((((int) j2) & 1) != 0) {
                    j = POLY64REV;
                } else {
                    j = 0;
                }
                j2 = (j2 >> 1) ^ j;
            }
            sCrcTable[i] = j2;
        }
    }

    public static void assertTrue(boolean z) {
    }

    public static int bytesToInt(byte[] bArr) {
        return ((bArr[0] & 255) << 24) | (bArr[3] & 255) | ((bArr[2] & 255) << 8) | ((bArr[1] & 255) << 16);
    }

    public static long bytesToLong(byte[] bArr) {
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.put(bArr, 0, bArr.length);
        allocate.flip();
        return allocate.getLong();
    }

    public static int ceilLog2(float f) {
        int i = 0;
        while (i < 31 && ((float) (1 << i)) < f) {
            i++;
        }
        return i;
    }

    public static void changeOrderForWindow(int[] iArr, int i, int i2) {
        if (iArr != null && iArr.length != 0 && i >= 0 && i2 >= 0) {
            int length = iArr.length;
            int i3 = iArr[i % length];
            if (i > i2) {
                while (i > i2) {
                    iArr[i % length] = iArr[(i - 1) % length];
                    i--;
                }
            } else if (i < i2) {
                while (i < i2) {
                    int i4 = i + 1;
                    iArr[i4 % length] = iArr[i % length];
                    i = i4;
                }
            }
            iArr[i2 % length] = i3;
        }
    }

    public static boolean checkoutStoragePermission(Context context) {
        boolean z = false;
        if (context == null) {
            return false;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext.getPackageManager().checkPermission("android.permission.READ_EXTERNAL_STORAGE", applicationContext.getPackageName()) == 0) {
            z = true;
        }
        Debugger.d(TAG, "checkoutStoragePermission, hasPermission: " + z);
        return z;
    }

    public static float clamp(float f, float f2, float f3) {
        if (f > f3) {
            return f3;
        }
        return f < f2 ? f2 : f;
    }

    public static void closeSilently(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                Log.w(TAG, "close fail", th);
            }
        }
    }

    public static int compare(long j, long j2) {
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        if (i > 0) {
            return -1;
        }
        if (i == 0) {
            return 0;
        }
        return 1;
    }

    public static String[] copyOf(String[] strArr, int i) {
        String[] strArr2 = new String[i];
        System.arraycopy(strArr, 0, strArr2, 0, Math.min(strArr.length, i));
        return strArr2;
    }

    public static String covertIntArrayToString(int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < iArr.length; i++) {
            sb.append(iArr[i]);
            if (i != iArr.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public static final long crc64Long(String str) {
        if (str == null || str.length() == 0) {
            return 0;
        }
        return crc64Long(getBytes(str));
    }

    public static void debug(String str, Object... objArr) {
        Log.v(DEBUG_TAG, String.format(str, objArr));
    }

    public static String ensureNotNull(String str) {
        if (str == null) {
            return "";
        }
        return str;
    }

    public static boolean equals(Object obj, Object obj2) {
        if (obj == obj2 || (obj != null && obj.equals(obj2))) {
            return true;
        }
        return false;
    }

    public static String escapeXml(String str) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt == '\"') {
                sb.append("&quot;");
            } else if (charAt == '<') {
                sb.append("&lt;");
            } else if (charAt == '>') {
                sb.append("&gt;");
            } else if (charAt == '&') {
                sb.append("&amp;");
            } else if (charAt != '\'') {
                sb.append(charAt);
            } else {
                sb.append("&#039;");
            }
        }
        return sb.toString();
    }

    public static int floorLog2(float f) {
        int i = 0;
        while (i < 31 && ((float) (1 << i)) <= f) {
            i++;
        }
        return i - 1;
    }

    public static byte[] getBytes(String str) {
        byte[] bArr = new byte[str.length() * 2];
        char[] charArray = str.toCharArray();
        int i = 0;
        for (char c : charArray) {
            int i2 = i + 1;
            bArr[i] = (byte) (c & 255);
            i = i2 + 1;
            bArr[i2] = (byte) (c >> '\b');
        }
        return bArr;
    }

    public static long getStorageAvailableSize(String str) {
        long j;
        long j2;
        try {
            StatFs statFs = new StatFs(str);
            j2 = (long) statFs.getBlockSize();
            j = (long) statFs.getAvailableBlocks();
        } catch (IllegalArgumentException e) {
            Log.e(TAG, "getStorageAvailableSize exception catch");
            e.printStackTrace();
            j2 = 0;
            j = 0;
        }
        return j * j2;
    }

    public static String getUserAgent(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            return String.format("%s/%s; %s/%s/%s/%s; %s/%s/%s", packageInfo.packageName, packageInfo.versionName, Build.BRAND, Build.DEVICE, Build.MODEL, Build.ID, Build.VERSION.SDK, Build.VERSION.RELEASE, Build.VERSION.INCREMENTAL);
        } catch (PackageManager.NameNotFoundException unused) {
            throw new IllegalStateException("getPackageInfo failed");
        }
    }

    public static boolean handleInterrruptedException(Throwable th) {
        if (!(th instanceof InterruptedIOException) && !(th instanceof InterruptedException)) {
            return false;
        }
        Thread.currentThread().interrupt();
        return true;
    }

    public static void initialize(Context context) {
        ContextUtil.setContext(context);
        FileUtil.initialize(context);
        SystemUtils.initialize(context);
    }

    public static byte[] intToBytes(int i) {
        return new byte[]{(byte) ((i >> 24) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 8) & 255), (byte) (i & 255)};
    }

    public static float interpolateAngle(float f, float f2, float f3) {
        float f4 = f2 - f;
        if (f4 < 0.0f) {
            f4 += 360.0f;
        }
        if (f4 > 180.0f) {
            f4 -= 360.0f;
        }
        float f5 = (f4 * f3) + f;
        if (f5 < 0.0f) {
            return f5 + 360.0f;
        }
        return f5;
    }

    public static float interpolateScale(float f, float f2, float f3) {
        return kw5.a(f2, f, f3, f);
    }

    public static boolean isInMainThread() {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return true;
        }
        return false;
    }

    public static boolean isMonkeyRunning() {
        return ActivityManager.isUserAMonkey();
    }

    public static boolean isNullOrEmpty(String str) {
        return TextUtils.isEmpty(str);
    }

    public static boolean isOpaque(int i) {
        if ((i >>> 24) == 255) {
            return true;
        }
        return false;
    }

    public static byte[] longToBytes(long j) {
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putLong(0, j);
        return allocate.array();
    }

    public static String maskDebugInfo(Object obj) {
        if (obj == null) {
            return null;
        }
        String obj2 = obj.toString();
        int min = Math.min(obj2.length(), 32);
        if (IS_DEBUG_BUILD) {
            return obj2;
        }
        return MASK_STRING.substring(0, min);
    }

    public static int nextPowerOf2(int i) {
        if (i <= 0 || i > 1073741824) {
            throw new IllegalArgumentException();
        }
        int i2 = i - 1;
        int i3 = i2 | (i2 >> 16);
        int i4 = i3 | (i3 >> 8);
        int i5 = i4 | (i4 >> 4);
        int i6 = i5 | (i5 >> 2);
        return (i6 | (i6 >> 1)) + 1;
    }

    public static float parseFloatSafely(String str, float f) {
        if (str == null) {
            return f;
        }
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException unused) {
            return f;
        }
    }

    public static int parseIntSafely(String str, int i) {
        if (str == null) {
            return i;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public static int prevPowerOf2(int i) {
        if (i > 0) {
            return Integer.highestOneBit(i);
        }
        throw new IllegalArgumentException();
    }

    public static void swap(int[] iArr, int i, int i2) {
        int i3 = iArr[i];
        iArr[i] = iArr[i2];
        iArr[i2] = i3;
    }

    public static void waitWithoutInterrupt(Object obj) {
        try {
            obj.wait();
        } catch (InterruptedException unused) {
            Log.w(TAG, "unexpected interrupt: " + obj);
        }
    }

    public static void assertTrue(boolean z, String str, Object... objArr) {
    }

    public static int clamp(int i, int i2, int i3) {
        if (i > i3) {
            return i3;
        }
        return i < i2 ? i2 : i;
    }

    public static long clamp(long j, long j2, long j3) {
        if (j > j3) {
            return j3;
        }
        return j < j2 ? j2 : j;
    }

    public static void closeSilently(ParcelFileDescriptor parcelFileDescriptor) {
        if (parcelFileDescriptor != null) {
            try {
                parcelFileDescriptor.close();
            } catch (Throwable th) {
                Log.w(TAG, "fail to close", th);
            }
        }
    }

    public static final long crc64Long(byte[] bArr) {
        long j = -1;
        for (byte b : bArr) {
            j = (j >> 8) ^ sCrcTable[(((int) j) ^ b) & 255];
        }
        return j;
    }

    public static void closeSilently(Cursor cursor) {
        if (cursor != null) {
            try {
                cursor.close();
            } catch (Throwable th) {
                Log.w(TAG, "fail to close", th);
            }
        }
    }

    public static void changeOrderForWindow(long[] jArr, int i, int i2) {
        if (jArr != null && jArr.length != 0 && i >= 0 && i2 >= 0) {
            int length = jArr.length;
            long j = jArr[i % length];
            if (i > i2) {
                while (i > i2) {
                    jArr[i % length] = jArr[(i - 1) % length];
                    i--;
                }
            } else if (i < i2) {
                while (i < i2) {
                    int i3 = i + 1;
                    jArr[i3 % length] = jArr[i % length];
                    i = i3;
                }
            }
            jArr[i2 % length] = j;
        }
    }

    public static void closeSilently(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.close();
            } catch (Throwable th) {
                Log.w(TAG, "fail to close", th);
            }
        }
    }

    public static <T> void changeOrderForWindow(T[] tArr, int i, int i2) {
        if (tArr != null && tArr.length != 0 && i >= 0 && i2 >= 0) {
            int length = tArr.length;
            T t = tArr[i % length];
            if (i > i2) {
                while (i > i2) {
                    tArr[i % length] = tArr[(i - 1) % length];
                    i--;
                }
            } else if (i < i2) {
                while (i < i2) {
                    int i3 = i % length;
                    i++;
                    tArr[i3] = tArr[i % length];
                }
            }
            tArr[i2 % length] = t;
        }
    }

    public static <T> T checkNotNull(T t) {
        return t;
    }

    public static void fail(String str, Object... objArr) {
    }
}
