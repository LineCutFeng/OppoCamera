package com.platform.usercenter.tools.io;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Environment;
import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.oplus.aiunit.vision.vdo;
import com.oplus.gallery.questionnaire.data.remote.BuildHeader;
import com.platform.usercenter.tools.log.UCLogUtil;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes4.dex */
public class FileUtils {
    private static final char[] HEX_DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final String TAG = "FileUtils";

    private FileUtils() {
        throw new IllegalArgumentException();
    }

    public static String basename(String str) {
        int i;
        if (str == null) {
            return str;
        }
        int lastIndexOf = str.lastIndexOf(47);
        int length = str.length();
        if (lastIndexOf == -1 || (i = lastIndexOf + 1) >= length) {
            return str;
        }
        return str.substring(i);
    }

    public static byte[] bmpToByteArray(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            try {
                byteArrayOutputStream.close();
            } catch (Exception e) {
                UCLogUtil.e(TAG, e);
            }
            return byteArray;
        } finally {
            bitmap.recycle();
        }
    }

    public static void cleanFilesInDir(File file, String str) {
        if (!(file == null || !file.exists() || file.isFile() || TextUtils.isEmpty(str))) {
            File[] listFiles = file.listFiles();
            for (File file2 : listFiles) {
                if (file2.isFile()) {
                    String name = file2.getName();
                    if (!TextUtils.isEmpty(name) && !str.equals(name)) {
                        file2.delete();
                    }
                }
            }
        }
    }

    public static String convertStreamToString(InputStream inputStream) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                try {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    sb.append(readLine + "\n");
                } catch (IOException e) {
                    UCLogUtil.e(TAG, e);
                }
            } finally {
                Closeables.close(inputStream, false);
            }
        }
        return sb.toString();
    }

    public static boolean copy(String str, String str2, boolean z) {
        File file = new File(str);
        if (!file.isFile()) {
            return false;
        }
        File file2 = new File(str2);
        if (file2.exists()) {
            if (!z) {
                return true;
            }
            file2.delete();
        }
        if (!makeSureFileExist(file2)) {
            return false;
        }
        try {
            copyFile(file, file2);
            return true;
        } catch (IOException e) {
            UCLogUtil.e(TAG, e);
            return false;
        }
    }

    public static void copyFile(File file, File file2) {
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2));
            byte[] bArr = new byte[4096];
            while (true) {
                int read = bufferedInputStream.read(bArr);
                if (read != -1) {
                    bufferedOutputStream.write(bArr, 0, read);
                } else {
                    bufferedOutputStream.flush();
                    bufferedOutputStream.close();
                    bufferedInputStream.close();
                    return;
                }
            }
        } catch (Exception e) {
            UCLogUtil.e(TAG, e);
        }
    }

    public static void copyStream(InputStream inputStream, OutputStream outputStream) {
        if (inputStream != null && outputStream != null) {
            byte[] bArr = new byte[4096];
            while (true) {
                int read = inputStream.read(bArr);
                if (read != -1) {
                    outputStream.write(bArr, 0, read);
                } else {
                    outputStream.flush();
                    return;
                }
            }
        }
    }

    public static void deleteDir(File file) {
        File[] listFiles;
        if (file.isFile()) {
            file.delete();
        } else if (file.isDirectory() && (listFiles = file.listFiles()) != null && listFiles.length != 0) {
            for (File file2 : listFiles) {
                deleteDir(file2);
            }
            file.delete();
        }
    }

    public static boolean fileExists(String str) {
        if (str == null || !new File(str).isFile()) {
            return false;
        }
        return true;
    }

    public static File getExternalCacheDir(Context context) {
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir != null) {
            return externalCacheDir;
        }
        return new File(Environment.getExternalStorageDirectory().getPath() + ("/Android/data/" + context.getPackageName() + "/cache"));
    }

    public static long getFileLength(File file) {
        if (file == null || !file.exists() || !file.isFile()) {
            return 0;
        }
        return file.length();
    }

    public static String getFileMD5(File file) {
        Exception e;
        FileInputStream fileInputStream;
        OutOfMemoryError e2;
        byte[] bArr = new byte[1024];
        try {
            fileInputStream = new FileInputStream(file);
            try {
                MessageDigest instance = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
                while (true) {
                    int read = fileInputStream.read(bArr);
                    if (read > 0) {
                        instance.update(bArr, 0, read);
                    } else {
                        fileInputStream.close();
                        return toHexString(instance.digest());
                    }
                }
            } catch (Exception e3) {
                e = e3;
                UCLogUtil.e(TAG, e);
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e4) {
                        UCLogUtil.e(TAG, e4);
                    }
                }
                return null;
            } catch (OutOfMemoryError e5) {
                e2 = e5;
                UCLogUtil.e(TAG, e2.getMessage());
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e6) {
                        UCLogUtil.e(TAG, e6);
                    }
                }
                return null;
            }
        } catch (Exception e7) {
            e = e7;
            fileInputStream = null;
        } catch (OutOfMemoryError e8) {
            e2 = e8;
            fileInputStream = null;
        }
    }

    public static String getLegalFileName(String str) {
        String replaceAll = str.replaceAll("[?*|<>:\\/\"]+", "_");
        if (replaceAll != null) {
            return replaceAll.replace(BuildHeader.CONNECT_CHAR, "_");
        }
        return replaceAll;
    }

    public static final byte[] input2byte(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            int read = inputStream.read(bArr, 0, 4096);
            if (read <= 0) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
    }

    public static boolean isFileExists(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        File file = new File(str);
        if (!file.exists() || !file.isFile()) {
            return false;
        }
        return true;
    }

    public static boolean makeSureDirectoryExists(String str) {
        if (str == null) {
            return false;
        }
        File file = new File(str);
        if (!file.isDirectory() && !file.mkdirs()) {
            String str2 = TAG;
            UCLogUtil.i(str2, "Failed to make directory:" + file.getAbsolutePath());
        }
        return file.isDirectory();
    }

    public static boolean makeSureFileDelete(String str) {
        return str != null && makeSureFileDelete(new File(str));
    }

    public static boolean makeSureFileExist(String str) {
        return str != null && makeSureFileExist(new File(str));
    }

    public static Bitmap readCompressBitmapIfOversized(String str, int i) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        int i2 = options.outWidth * options.outHeight;
        if (i2 <= i) {
            return null;
        }
        options.inSampleSize = (int) Math.ceil(Math.sqrt(((double) i2) / ((double) i)));
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFile(str, options);
    }

    public static String readStringFromAssert(Context context, String str) {
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getResources().getAssets().open(str), StandardCharsets.UTF_8));
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine != null) {
                sb.append(readLine);
            } else {
                bufferedReader.close();
                return sb.toString();
            }
        }
    }

    public static String readStringFromFile(String str) {
        FileInputStream fileInputStream = new FileInputStream(new File(str));
        String convertStreamToString = convertStreamToString(fileInputStream);
        Closeables.close(fileInputStream, true);
        return convertStreamToString;
    }

    public static boolean saveFile(Bitmap bitmap, String str, int i) {
        boolean z = false;
        if (!(bitmap == null || str == null)) {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
            File parentFile = file.getParentFile();
            if (!parentFile.exists()) {
                parentFile.mkdir();
            }
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                if (i < 0 || i > 100) {
                    i = 80;
                }
                z = bitmap.compress(Bitmap.CompressFormat.PNG, i, bufferedOutputStream);
                bufferedOutputStream.flush();
                bufferedOutputStream.close();
            } catch (Exception e) {
                UCLogUtil.e(TAG, e);
            }
        }
        return z;
    }

    public static void saveToFile(File file, InputStream inputStream) {
        byte[] bArr = new byte[4096];
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            while (true) {
                int read = bufferedInputStream.read(bArr);
                if (read != -1) {
                    fileOutputStream.write(bArr, 0, read);
                } else {
                    fileOutputStream.close();
                    bufferedInputStream.close();
                    return;
                }
            }
        } catch (Exception e) {
            UCLogUtil.e(TAG, e);
        }
    }

    public static String toHexString(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            char[] cArr = HEX_DIGITS;
            sb.append(cArr[(bArr[i] & 240) >>> 4]);
            sb.append(cArr[bArr[i] & Ascii.SI]);
        }
        return sb.toString();
    }

    public static String urlToCacheLocalPath(Context context, String str) {
        String urlToNormalBaseName;
        if (str == null || (urlToNormalBaseName = urlToNormalBaseName(str)) == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(getExternalCacheDir(context));
        return vdo.a(sb, File.separator, urlToNormalBaseName);
    }

    public static String urlToNormalBaseName(String str) {
        return getLegalFileName(basename(str));
    }

    public static void writeFile(InputStream inputStream, File file) {
        if (inputStream != null && file != null) {
            saveToFile(file, inputStream);
        }
    }

    public static boolean writeToFile(InputStream inputStream, String str) {
        if (inputStream == null || str == null) {
            return false;
        }
        try {
            try {
                writeFile(inputStream, str);
                try {
                    Closeables.close(inputStream, false);
                } catch (IOException e) {
                    UCLogUtil.e(TAG, e);
                }
                return true;
            } catch (IOException e2) {
                UCLogUtil.e(TAG, e2);
                try {
                    Closeables.close(inputStream, true);
                } catch (IOException e3) {
                    UCLogUtil.e(TAG, e3);
                }
                return false;
            }
        } catch (Throwable th) {
            try {
                Closeables.close(inputStream, true);
            } catch (IOException e4) {
                UCLogUtil.e(TAG, e4);
            }
            throw th;
        }
    }

    public static boolean makeSureFileDelete(File file) {
        if (file == null) {
            return false;
        }
        if (file.isFile()) {
            file.delete();
        }
        return !file.isFile();
    }

    public static boolean makeSureFileExist(File file) {
        if (file == null) {
            return false;
        }
        if (!file.isFile()) {
            File parentFile = file.getParentFile();
            if (parentFile != null && !parentFile.isDirectory()) {
                parentFile.mkdirs();
            }
            try {
                file.createNewFile();
            } catch (IOException e) {
                UCLogUtil.e(TAG, e);
            }
        }
        return file.isFile();
    }

    public static void writeFile(InputStream inputStream, String str) {
        if (inputStream != null && str != null) {
            writeFile(inputStream, new File(str));
        }
    }

    public static boolean copy(String str, String str2) {
        File file = new File(str);
        if (!file.isFile()) {
            return false;
        }
        File file2 = new File(str2);
        if (file2.exists()) {
            return true;
        }
        if (!makeSureFileExist(file2)) {
            return false;
        }
        try {
            copyFile(file, file2);
            return true;
        } catch (IOException e) {
            UCLogUtil.e(TAG, e);
            return false;
        }
    }
}
