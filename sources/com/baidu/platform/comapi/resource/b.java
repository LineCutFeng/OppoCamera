package com.baidu.platform.comapi.resource;

import android.content.SharedPreferences;
import android.content.res.AssetManager;
import android.os.Build;
import android.text.TextUtils;
import com.baidu.platform.comapi.JNIInitializer;
import com.baidu.platform.comapi.util.MD5;
import com.baidu.platform.comapi.util.SysOSUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* compiled from: ResourceManager.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static final b f1156a = new b();
    private final SharedPreferences b = JNIInitializer.getCachedContext().getSharedPreferences("engine_resource_sp", 0);

    private b() {
    }

    private boolean b(File file, byte[] bArr) {
        Throwable th;
        if (!(file == null || !file.exists() || bArr == null)) {
            FileInputStream fileInputStream = null;
            try {
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    byte[] bArr2 = new byte[fileInputStream2.available()];
                    fileInputStream2.read(bArr2);
                    if (Arrays.equals(bArr2, bArr)) {
                        a.a(fileInputStream2);
                        return false;
                    }
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = fileInputStream2;
                    a.a(fileInputStream);
                    throw th;
                }
                fileInputStream = fileInputStream2;
            } catch (IOException unused2) {
            } catch (Throwable th3) {
                th = th3;
            }
            a.a(fileInputStream);
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0061 A[Catch: all -> 0x0083, TRY_LEAVE, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0008, B:6:0x0013, B:8:0x001d, B:10:0x002d, B:11:0x004a, B:18:0x0057, B:19:0x005b, B:21:0x0061), top: B:29:0x0001 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void a(com.baidu.platform.comapi.resource.ResourceList r13) {
        /*
            r12 = this;
            monitor-enter(r12)
            android.content.Context r0 = com.baidu.platform.comapi.JNIInitializer.getCachedContext()     // Catch: all -> 0x0083
            r1 = 0
            r2 = 0
            r3 = 1
            java.lang.String r4 = r12.a()     // Catch: RuntimeException | Exception -> 0x0051, all -> 0x0083
            java.io.File r5 = new java.io.File     // Catch: RuntimeException | Exception -> 0x0051, all -> 0x0083
            java.lang.String r6 = "/ver.dat"
            r5.<init>(r4, r6)     // Catch: RuntimeException | Exception -> 0x0051, all -> 0x0083
            byte[] r2 = r13.resVer()     // Catch: RuntimeException | Exception -> 0x0052, all -> 0x0083
            boolean r6 = r12.b(r5, r2)     // Catch: RuntimeException | Exception -> 0x0052, all -> 0x0083
            if (r6 == 0) goto L_0x004a
            android.content.res.AssetManager r0 = r0.getAssets()     // Catch: RuntimeException | Exception -> 0x004f, all -> 0x0083
            java.lang.String[] r13 = r13.resList()     // Catch: RuntimeException | Exception -> 0x004f, all -> 0x0083
            r7 = 65536(0x10000, float:9.1835E-41)
            byte[] r7 = new byte[r7]     // Catch: RuntimeException | Exception -> 0x004f, all -> 0x0083
            int r8 = r13.length     // Catch: RuntimeException | Exception -> 0x004f, all -> 0x0083
            r9 = r1
        L_0x002b:
            if (r9 >= r8) goto L_0x004a
            r3 = r13[r9]     // Catch: RuntimeException | Exception -> 0x004f, all -> 0x0083
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: RuntimeException | Exception -> 0x004f, all -> 0x0083
            r10.<init>()     // Catch: RuntimeException | Exception -> 0x004f, all -> 0x0083
            r10.append(r4)     // Catch: RuntimeException | Exception -> 0x004f, all -> 0x0083
            java.lang.String r11 = "/"
            r10.append(r11)     // Catch: RuntimeException | Exception -> 0x004f, all -> 0x0083
            r10.append(r3)     // Catch: RuntimeException | Exception -> 0x004f, all -> 0x0083
            java.lang.String r10 = r10.toString()     // Catch: RuntimeException | Exception -> 0x004f, all -> 0x0083
            boolean r3 = r12.a(r0, r7, r3, r10)     // Catch: RuntimeException | Exception -> 0x004f, all -> 0x0083
            int r9 = r9 + 1
            goto L_0x002b
        L_0x004a:
            r12.a(r4)     // Catch: RuntimeException | Exception -> 0x004f, all -> 0x0083
            r1 = r3
            goto L_0x0053
        L_0x004f:
            r3 = r6
            goto L_0x0052
        L_0x0051:
            r5 = r2
        L_0x0052:
            r6 = r3
        L_0x0053:
            if (r6 == 0) goto L_0x005b
            if (r1 == 0) goto L_0x005b
            boolean r1 = r12.a(r5, r2)     // Catch: all -> 0x0083
        L_0x005b:
            boolean r13 = com.baidu.mapapi.OpenLogUtil.isMapLogEnable()     // Catch: all -> 0x0083
            if (r13 == 0) goto L_0x0081
            com.baidu.mapsdkplatform.comapi.commonutils.a r13 = com.baidu.mapsdkplatform.comapi.commonutils.a.a()     // Catch: all -> 0x0083
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: all -> 0x0083
            r0.<init>()     // Catch: all -> 0x0083
            java.lang.String r2 = "initEngineRes firstInit = "
            r0.append(r2)     // Catch: all -> 0x0083
            r0.append(r6)     // Catch: all -> 0x0083
            java.lang.String r2 = "; isInitSucceed = "
            r0.append(r2)     // Catch: all -> 0x0083
            r0.append(r1)     // Catch: all -> 0x0083
            java.lang.String r0 = r0.toString()     // Catch: all -> 0x0083
            r13.a(r0)     // Catch: all -> 0x0083
        L_0x0081:
            monitor-exit(r12)
            return
        L_0x0083:
            r13 = move-exception
            monitor-exit(r12)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.platform.comapi.resource.b.a(com.baidu.platform.comapi.resource.ResourceList):void");
    }

    private String a() {
        String outputDirPath = SysOSUtil.getInstance().getOutputDirPath();
        File file = new File(outputDirPath);
        if (!file.exists()) {
            file.mkdirs();
        }
        return outputDirPath;
    }

    private boolean a(AssetManager assetManager, byte[] bArr, String str, String str2) {
        InputStream inputStream = null;
        try {
            if (TextUtils.isEmpty(str) || !str.endsWith(".dir")) {
                inputStream = assetManager.open(str);
                File file = new File(str2);
                File parentFile = file.getParentFile();
                if (parentFile != null && !parentFile.isDirectory()) {
                    parentFile.mkdirs();
                }
                if (file.exists()) {
                    file.delete();
                }
                file.createNewFile();
                a.a(inputStream, new FileOutputStream(file), bArr);
            } else {
                String substring = str.substring(0, str.indexOf(".dir"));
                String substring2 = str2.substring(0, str2.indexOf(".dir"));
                String[] list = assetManager.list(substring);
                if (list != null && list.length > 0) {
                    File file2 = new File(substring2);
                    if (file2.exists()) {
                        file2.delete();
                    }
                    file2.mkdirs();
                    for (String str3 : list) {
                        if (!TextUtils.isEmpty(str3)) {
                            a(assetManager, bArr, substring + "/" + str3, substring2 + "/" + str3);
                        }
                    }
                }
            }
            a.a(inputStream);
            return true;
        } catch (Exception unused) {
            a.a(null);
            return false;
        } catch (Throwable th) {
            a.a(null);
            throw th;
        }
    }

    private boolean a(File file, byte[] bArr) {
        Throwable th;
        if (!(file == null || bArr == null)) {
            FileOutputStream fileOutputStream = null;
            try {
                if (file.exists()) {
                    file.delete();
                }
                file.createNewFile();
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                try {
                    fileOutputStream2.write(bArr);
                    a.a(fileOutputStream2);
                    return true;
                } catch (Exception unused) {
                    fileOutputStream = fileOutputStream2;
                    a.a(fileOutputStream);
                    return false;
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                    a.a(fileOutputStream);
                    throw th;
                }
            } catch (Exception unused2) {
            } catch (Throwable th3) {
                th = th3;
            }
        }
        return false;
    }

    private void a(String str) {
        if (this.b != null) {
            File file = new File(str, "shader/");
            String mD5String = MD5.getMD5String(Build.FINGERPRINT);
            if (!file.exists()) {
                this.b.edit().putString("fingerprint", mD5String).commit();
                return;
            }
            String string = this.b.getString("fingerprint", "");
            if (TextUtils.isEmpty(string) || (!string.equals(mD5String) && !MD5.getMD5String(string).equals(mD5String))) {
                a(file);
                if (!file.exists()) {
                    this.b.edit().putString("fingerprint", mD5String).commit();
                }
            }
        }
    }

    private static void a(File file) {
        if (file != null) {
            if (file.isFile() || (file.exists() && file.list() != null && file.list().length == 0)) {
                file.delete();
                return;
            }
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (int i = 0; i < listFiles.length; i++) {
                    a(listFiles[i]);
                    listFiles[i].delete();
                }
            }
            if (file.exists()) {
                file.delete();
            }
        }
    }
}
