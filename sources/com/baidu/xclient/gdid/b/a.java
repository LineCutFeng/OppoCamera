package com.baidu.xclient.gdid.b;

import android.content.Context;
import android.os.Environment;
import android.os.Process;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.xclient.gdid.e;
import com.baidu.xclient.gdid.j.d;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.UUID;

/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static String f1230a;

    public static String a(Context context) {
        try {
        } catch (Throwable th) {
            d.a(th);
            f1230a = "";
        }
        if (!TextUtils.isEmpty(f1230a)) {
            return f1230a;
        }
        String b = b(context);
        f1230a = b;
        if (TextUtils.isEmpty(b)) {
            String c = c(context);
            f1230a = c;
            if (TextUtils.isEmpty(c)) {
                f1230a = e.e().q();
            }
        }
        if (TextUtils.isEmpty(f1230a)) {
            String a2 = com.baidu.mshield.b.f.e.a(UUID.randomUUID().toString());
            f1230a = a2;
            String str = new String(Base64.encode(com.baidu.xclient.gdid.a.a(a2.getBytes("UTF-8"), com.baidu.mshield.b.f.a.a(16)), 10), "UTF-8");
            e.e().c(str);
            a(context, str);
            b(context, str);
        } else {
            f1230a = new String(com.baidu.xclient.gdid.a.b(Base64.decode(f1230a, 10), com.baidu.mshield.b.f.a.a(16)), "UTF-8");
        }
        return f1230a;
    }

    public static String b(Context context) {
        try {
            return com.baidu.mshield.b.e.a.a(context, "setting_gdidv", false);
        } catch (Throwable th) {
            d.a(th);
            return null;
        }
    }

    public static String c(Context context) {
        try {
            if (context.checkPermission("android.permission.READ_EXTERNAL_STORAGE", Process.myPid(), Process.myUid()) == -1) {
                return "";
            }
            File a2 = com.baidu.mshield.b.e.a.a(context, Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + "backups/.gdidv");
            if (a2 == null) {
                return null;
            }
            FileReader fileReader = new FileReader(a2);
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            StringBuilder sb = new StringBuilder();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    sb.append(readLine);
                } else {
                    bufferedReader.close();
                    fileReader.close();
                    return sb.toString();
                }
            }
        } catch (Throwable th) {
            d.a(th);
            return null;
        }
    }

    public static void a(Context context, String str) {
        try {
            if (!TextUtils.isEmpty(str) && context.checkPermission("android.permission.WRITE_SETTINGS", Process.myPid(), Process.myUid()) == 0) {
                com.baidu.mshield.b.e.a.a(context, "setting_gdidv", str);
            }
        } catch (Throwable th) {
            d.a(th);
        }
    }

    public static void b(Context context, String str) {
        Throwable th;
        FileChannel fileChannel;
        FileOutputStream fileOutputStream;
        try {
            if (!TextUtils.isEmpty(str) && context.checkPermission("android.permission.WRITE_EXTERNAL_STORAGE", Process.myPid(), Process.myUid()) != -1) {
                FileLock fileLock = null;
                try {
                    File a2 = com.baidu.mshield.b.e.a.a(context, Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + "backups/.gdidv");
                    if (a2 != null) {
                        File parentFile = a2.getParentFile();
                        if (!parentFile.exists()) {
                            parentFile.mkdir();
                        }
                        if (!a2.exists()) {
                            a2.createNewFile();
                        }
                        byte[] bytes = str.getBytes();
                        fileOutputStream = new FileOutputStream(a2);
                        try {
                            fileChannel = fileOutputStream.getChannel();
                            try {
                                fileLock = fileChannel.tryLock();
                                if (fileLock != null && fileLock.isValid()) {
                                    fileOutputStream.write(bytes);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                d.a(th);
                                if (fileLock != null) {
                                    fileLock.release();
                                }
                                if (fileChannel != null) {
                                    fileChannel.close();
                                }
                                if (fileOutputStream == null) {
                                    return;
                                }
                                fileOutputStream.close();
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            fileChannel = null;
                        }
                    } else {
                        fileChannel = null;
                        fileOutputStream = null;
                    }
                    if (fileLock != null) {
                        fileLock.release();
                    }
                    if (fileChannel != null) {
                        fileChannel.close();
                    }
                    if (fileOutputStream == null) {
                        return;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    fileChannel = null;
                    fileOutputStream = null;
                }
                fileOutputStream.close();
            }
        } catch (Throwable th5) {
            d.a(th5);
        }
    }
}
