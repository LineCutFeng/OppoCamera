package com.videoeditor.requestconverter.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

/* loaded from: classes4.dex */
public class FileUtil {
    private static final String TAG = "FileUtil";
    private static String sAppCacheDir;
    private static String sAppFilesDir;
    @SuppressLint({"StaticFieldLeak"})
    private static Context sContext;
    private static String sExternalCacheDir;
    private static String sExternalFilesDir;

    public static void deleteFile(File file) {
        File[] listFiles;
        if (file != null) {
            try {
                if (!file.isFile()) {
                    if (!(!file.isDirectory() || (listFiles = file.listFiles()) == null || listFiles.length == 0)) {
                        for (File file2 : listFiles) {
                            deleteFile(file2);
                        }
                    }
                } else if (!file.delete()) {
                    Debugger.e(TAG, "failed to delete file");
                }
            } catch (Exception e) {
                Debugger.w(TAG, "deleteFile exception:" + e);
            }
        }
    }

    public static boolean deleteFolderFile(String str, boolean z) {
        if (!TextUtils.isEmpty(str)) {
            try {
                File file = new File(str);
                if (file.isDirectory()) {
                    File[] listFiles = file.listFiles();
                    if (listFiles == null) {
                        Debugger.w(TAG, "files is null");
                        return false;
                    }
                    for (File file2 : listFiles) {
                        deleteFolderFile(file2.getAbsolutePath(), true);
                    }
                }
                if (z) {
                    if (!file.isDirectory()) {
                        Debugger.d(TAG, "deleteFile " + file.getAbsolutePath());
                        file.delete();
                    } else {
                        File[] listFiles2 = file.listFiles();
                        if (listFiles2 == null) {
                            Debugger.w(TAG, "files is null");
                            return false;
                        } else if (listFiles2.length == 0) {
                            Debugger.d(TAG, "deleteDirectory " + file.getAbsolutePath());
                            file.delete();
                        }
                    }
                }
                return true;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    public static boolean ensureMakeDirectory(File file) {
        if (!file.exists()) {
            return file.mkdirs();
        }
        if (!file.isFile()) {
            return true;
        }
        Debugger.v(TAG, "directory is a file, we need delete it and recreate the directory:" + file);
        boolean delete = file.delete();
        Debugger.d(TAG, "doCopyFile: delete file  success: " + delete);
        return file.mkdirs();
    }

    public static String getCacheDir() {
        if (TextUtils.isEmpty(sAppCacheDir)) {
            try {
                sAppCacheDir = sContext.getCacheDir().getAbsolutePath();
            } catch (Exception e) {
                Debugger.e(TAG, "getCacheDir error:", e);
            }
        }
        return sAppCacheDir;
    }

    public static String getExternalCacheDir() {
        if (TextUtils.isEmpty(sExternalCacheDir)) {
            try {
                sExternalCacheDir = sContext.getExternalCacheDir().getAbsolutePath();
            } catch (Exception e) {
                Debugger.e(TAG, "getExternalCacheDir error:", e);
            }
        }
        return sExternalCacheDir;
    }

    public static String getExternalFilesDir() {
        if (TextUtils.isEmpty(sExternalFilesDir)) {
            try {
                sExternalFilesDir = sContext.getExternalFilesDir(null).getAbsolutePath();
            } catch (Exception e) {
                Debugger.e(TAG, "getExternalFilesDir error:", e);
            }
        }
        return sExternalFilesDir;
    }

    public static String getFilesDir() {
        if (TextUtils.isEmpty(sAppFilesDir)) {
            try {
                sAppFilesDir = sContext.getFilesDir().getAbsolutePath();
            } catch (Exception e) {
                Debugger.e(TAG, "getFilesDir error:", e);
            }
        }
        return sAppFilesDir;
    }

    public static long getFolderSize(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        File file = new File(str);
        if (file.exists()) {
            return getFolderSize(file);
        }
        return 0;
    }

    public static void initialize(Context context) {
        sContext = context;
        getCacheDir();
        getFilesDir();
        getExternalCacheDir();
        getExternalFilesDir();
        Debugger.d(TAG, "initialize sAppCacheDir = " + sAppCacheDir + ", sAppFilesDir = " + sAppFilesDir + ", sExternalCacheDir = " + sExternalCacheDir + ", sExternalFilesDir = " + sExternalFilesDir);
    }

    public static boolean isFileExist(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.startsWith(UriUtils.CONTENT_PREFIX)) {
            return UriUtils.checkUriExist(context, Uri.parse(str));
        }
        return new File(str).exists();
    }

    public static boolean isFolderExist(String str) {
        try {
        } catch (Exception e) {
            Debugger.w(TAG, "isFileEixist, " + e);
        }
        if (TextUtil.isEmpty(str)) {
            return false;
        }
        File file = new File(str);
        if (file.exists()) {
            if (file.isDirectory()) {
                return true;
            }
        }
        return false;
    }

    public static String readFromFile(File file) {
        Exception e;
        BufferedReader bufferedReader;
        if (file == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        FileInputStream fileInputStream = null;
        try {
            if (file.length() != 0) {
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream2, StandardCharsets.UTF_8));
                    while (true) {
                        try {
                            String readLine = bufferedReader.readLine();
                            if (readLine == null) {
                                break;
                            }
                            sb.append(readLine);
                        } catch (Exception e2) {
                            e = e2;
                            fileInputStream = fileInputStream2;
                            try {
                                Debugger.e(TAG, "readFromFile, error : " + e.getMessage());
                                Utils.closeSilently(fileInputStream);
                                Utils.closeSilently(bufferedReader);
                                return sb.toString();
                            } catch (Throwable th) {
                                th = th;
                                Utils.closeSilently(fileInputStream);
                                Utils.closeSilently(bufferedReader);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream = fileInputStream2;
                            Utils.closeSilently(fileInputStream);
                            Utils.closeSilently(bufferedReader);
                            throw th;
                        }
                    }
                    fileInputStream = fileInputStream2;
                } catch (Exception e3) {
                    e = e3;
                    bufferedReader = null;
                } catch (Throwable th3) {
                    th = th3;
                    bufferedReader = null;
                }
            } else {
                bufferedReader = null;
            }
        } catch (Exception e4) {
            e = e4;
            bufferedReader = null;
        } catch (Throwable th4) {
            th = th4;
            bufferedReader = null;
        }
        Utils.closeSilently(fileInputStream);
        Utils.closeSilently(bufferedReader);
        return sb.toString();
    }

    public static long getFolderSize(File file) {
        long j;
        long j2 = 0;
        if (file == null || !file.exists()) {
            Debugger.w(TAG, "files is not exit");
            return 0;
        }
        try {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (int i = 0; i < listFiles.length; i++) {
                    if (listFiles[i].isDirectory()) {
                        j = getFolderSize(listFiles[i]);
                    } else {
                        j = listFiles[i].length();
                    }
                    j2 += j;
                }
            }
        } catch (Exception e) {
            Debugger.w(TAG, "getFolderSize exception:" + e);
        }
        return j2;
    }
}
