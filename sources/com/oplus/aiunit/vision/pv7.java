package com.oplus.aiunit.vision;

import android.os.FileUtils;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.rc5;
import com.oplus.gallery.foundation.fileaccess.FileExistsException;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: FileOperationUtils.java */
/* loaded from: classes9.dex */
public final class pv7 {

    /* renamed from: a  reason: collision with root package name */
    public static final char f8702a = tt7.d;

    /* compiled from: FileOperationUtils.java */
    /* loaded from: classes9.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f8703a;
    }

    /* JADX WARNING: Removed duplicated region for block: B:54:0x004f A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x004e A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.ArrayList<com.oplus.aiunit.vision.tt7> A(java.lang.String r11, java.lang.String r12) {
        /*
        // Method dump skipped, instructions count: 334
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pv7.A(java.lang.String, java.lang.String):java.util.ArrayList");
    }

    public static void a(@NonNull String str, @NonNull byte[] bArr) {
        if (str == null) {
            kg8.n("FileOperationUtils", "[byteToFile] filePath is null");
        } else if (bArr == null || bArr.length == 0) {
            kg8.n("FileOperationUtils", "[byteToFile] bytes is null or empty");
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            if (!w(str)) {
                i(str);
            }
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(str);
                fileOutputStream.write(bArr, 0, bArr.length);
                fileOutputStream.flush();
                kg8.d("FileOperationUtils", "[byteToFile] cost time:" + (System.currentTimeMillis() - currentTimeMillis) + "ms");
                fileOutputStream.close();
            } catch (IOException e) {
                kg8.o("FileOperationUtils", "[byteToFile] error", e);
            }
        }
    }

    public static boolean b(String str) {
        if (str == null) {
            return false;
        }
        if (!d61.c(str)) {
            kg8.I("FileOperationUtils", "canReadAndWrite, file not exists, return false");
            return false;
        }
        try {
            yfa.a(new RandomAccessFile(str, "rw"));
            return true;
        } catch (Exception e) {
            kg8.n("FileOperationUtils", "canReadAndWrite: e: " + e.toString());
            return false;
        }
    }

    public static tt7 c(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        tt7 h = h(OplusEnvironment.StorageType.PHONE_STORAGE, str2);
        if (h != null) {
            tt7 tt7 = new tt7(h.b, str);
            if (tt7.e()) {
                return tt7;
            }
        }
        tt7 h2 = h(OplusEnvironment.StorageType.SDCARD_STORAGE, str2);
        if (h2 != null) {
            tt7 tt72 = new tt7(h2.b, str);
            if (tt72.e()) {
                return tt72;
            }
        }
        return null;
    }

    public static tt7 d(tt7 tt7, tt7 tt72) {
        if (tt7 == null) {
            throw new NullPointerException("Source must not be null");
        } else if (tt72 == null) {
            throw new NullPointerException("Destination must not be null");
        } else if (!tt7.e()) {
            throw new FileNotFoundException("Source '" + tt7 + "' does not exist");
        } else if (!tt72.e()) {
            return tt72;
        } else {
            if (tt72.t() != tt7.t() || tt72.j().equalsIgnoreCase(tt7.j())) {
                String l = tt72.l();
                String j = tt72.j();
                String substring = tt72.j().substring(0, j.lastIndexOf("."));
                String substring2 = tt72.j().substring(j.lastIndexOf("."));
                int i = 1;
                while (true) {
                    String str = substring + "(" + i + ")";
                    StringBuilder a2 = wdo.a(l);
                    String str2 = tt7.c;
                    if (!new tt7(o58.a(a2, str2, str, substring2)).e()) {
                        return new tt7(v83.a(l, str2, str, substring2));
                    }
                    i++;
                }
            } else {
                throw new FileExistsException("Destination '" + tt72 + "' already exists");
            }
        }
    }

    public static void e(tt7 tt7) {
        if (!tt7.e()) {
            throw new IllegalArgumentException(tt7 + " does not exist");
        } else if (tt7.p()) {
            tt7[] u = tt7.u();
            if (u != null) {
                IOException e = null;
                for (tt7 tt72 : u) {
                    try {
                        u(tt72);
                    } catch (IOException e2) {
                        e = e2;
                    }
                }
                if (e != null) {
                    throw e;
                }
                return;
            }
            throw new IOException("Failed to list contents of " + tt7);
        } else {
            throw new IllegalArgumentException(tt7 + " is not a directory");
        }
    }

    public static tt7 f(tt7 tt7, tt7 tt72) {
        FileChannel fileChannel;
        FileChannel fileChannel2;
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        Throwable th;
        FileOutputStream fileOutputStream2;
        FileChannel fileChannel3;
        FileChannel fileChannel4;
        long j;
        if (tt7.p()) {
            throw new IOException("Source '" + tt7 + "' exists but is a directory");
        } else if (!tt7.g().equals(tt72.g())) {
            tt7 n = tt72.n();
            if (n != null && !r(n)) {
                throw new IOException("Destination '" + n + "' directory cannot be created");
            } else if (!tt72.e() || !tt72.p()) {
                try {
                    fileInputStream = new FileInputStream(tt7.b);
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = null;
                    fileChannel3 = null;
                }
                try {
                    FileOutputStream fileOutputStream3 = new FileOutputStream(tt72.b);
                    try {
                        fileChannel2 = fileInputStream.getChannel();
                        try {
                            FileChannel channel = fileOutputStream3.getChannel();
                            try {
                                long size = fileChannel2.size();
                                long j2 = 0;
                                while (true) {
                                    if (j2 >= size) {
                                        fileChannel4 = channel;
                                        break;
                                    }
                                    long j3 = size - j2;
                                    if (j3 > 16384) {
                                        j = 16384;
                                    } else {
                                        j = j3;
                                    }
                                    fileChannel4 = channel;
                                    try {
                                        long transferFrom = channel.transferFrom(fileChannel2, j2, j);
                                        if (transferFrom == 0) {
                                            break;
                                        }
                                        j2 += transferFrom;
                                        channel = fileChannel4;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        fileChannel = fileChannel4;
                                        fileOutputStream = fileOutputStream3;
                                        yfa.c(fileChannel, fileOutputStream, fileChannel2, fileInputStream);
                                        throw th;
                                    }
                                }
                                fileChannel4.force(true);
                                yfa.c(fileChannel4, fileOutputStream3, fileChannel2, fileInputStream);
                                long t = tt7.t();
                                long t2 = tt72.t();
                                if (t == t2) {
                                    return tt72;
                                }
                                if (tt72.e()) {
                                    nl.f("doCopyFile: delete file  success: ", tt72.d(), "FileOperationUtils", null);
                                }
                                StringBuilder sb = new StringBuilder("Failed to copy full contents from '");
                                sb.append(tt7);
                                sb.append("' to '");
                                sb.append(tt72);
                                sb.append("' Expected length: ");
                                sb.append(t);
                                throw new IOException(lp6.b(sb, " Actual: ", t2));
                            } catch (Throwable th4) {
                                th = th4;
                                fileChannel4 = channel;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            fileChannel = null;
                            fileOutputStream = fileOutputStream3;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        fileChannel2 = null;
                        fileOutputStream2 = fileOutputStream3;
                        fileChannel = fileChannel2;
                        fileOutputStream = fileOutputStream2;
                        yfa.c(fileChannel, fileOutputStream, fileChannel2, fileInputStream);
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    fileChannel3 = null;
                    fileChannel2 = fileChannel3;
                    fileOutputStream2 = fileChannel3;
                    fileChannel = fileChannel2;
                    fileOutputStream = fileOutputStream2;
                    yfa.c(fileChannel, fileOutputStream, fileChannel2, fileInputStream);
                    throw th;
                }
            } else {
                throw new IOException("Destination '" + tt72 + "' exists but is a directory");
            }
        } else {
            throw new IOException("Source '" + tt7 + "' and destination '" + tt72 + "' are the same");
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:23:0x004a */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:10:0x001f */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.io.OutputStream, java.io.Closeable, java.io.FileOutputStream] */
    public static boolean g(tt7 tt7, tt7 tt72) {
        IOException e;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        Closeable closeable;
        FileInputStream fileInputStream3 = null;
        try {
            fileInputStream2 = new FileInputStream(tt7.b);
            try {
                fileInputStream = new FileOutputStream(tt72.b);
            } catch (IOException e2) {
                e = e2;
                fileInputStream = 0;
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e3) {
            e = e3;
            fileInputStream = 0;
            fileInputStream2 = null;
        } catch (Throwable th2) {
            th = th2;
            closeable = null;
            yfa.a(fileInputStream3);
            yfa.a(closeable);
            throw th;
        }
        try {
            FileUtils.copy(fileInputStream2, (OutputStream) fileInputStream);
            yfa.a(fileInputStream2);
            yfa.a(fileInputStream);
            return true;
        } catch (IOException e4) {
            e = e4;
            try {
                kg8.K("FileOperationUtils", "copyFile, IOException e = " + e, null);
                yfa.a(fileInputStream2);
                yfa.a(fileInputStream);
                return false;
            } catch (Throwable th3) {
                th = th3;
                fileInputStream3 = fileInputStream2;
                closeable = fileInputStream;
                yfa.a(fileInputStream3);
                yfa.a(closeable);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            fileInputStream3 = fileInputStream;
            fileInputStream = fileInputStream3;
            fileInputStream3 = fileInputStream2;
            closeable = fileInputStream;
            yfa.a(fileInputStream3);
            yfa.a(closeable);
            throw th;
        }
    }

    public static tt7 h(OplusEnvironment.StorageType storageType, String str) {
        tt7 tt7;
        String g = OplusEnvironment.g();
        String e = OplusEnvironment.e();
        OplusEnvironment.StorageType storageType2 = OplusEnvironment.StorageType.PHONE_STORAGE;
        if (storageType == storageType2) {
            if (g == null) {
                kg8.n("FileOperationUtils", "createDir Failed, internalPath is null.");
                return null;
            }
        } else if (e == null) {
            kg8.n("FileOperationUtils", "createDir Failed, externalPath is null.");
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            if (storageType != storageType2) {
                g = e;
            }
            tt7 = new tt7(g);
        } else {
            if (storageType != storageType2) {
                g = e;
            }
            tt7 = new tt7(g, str);
        }
        kg8.d("FileOperationUtils", "createDir saveDir = " + tt7);
        if (tt7.e() || tt7.x()) {
            return tt7;
        }
        kg8.n("FileOperationUtils", "createDir Failed to make directory saveDir = " + tt7);
        return null;
    }

    public static tt7 i(String str) {
        try {
            tt7 tt7 = new tt7(str);
            tt7 n = tt7.n();
            if (n != null) {
                if (com.oplus.gallery.standard_lib.file.utils.a.D(n.f())) {
                    zt4.f13129a.getExternalCacheDir();
                }
                if (!r(n)) {
                    return null;
                }
            }
            if (tt7.e() && !tt7.d()) {
                kg8.n("FileOperationUtils", "createNewFile, exists and failed to delete!");
            }
            if (!tt7.b()) {
                kg8.n("FileOperationUtils", "createNewFile, failed to createNewFile!");
            }
            return tt7;
        } catch (Exception e) {
            kg8.o("FileOperationUtils", "createNewFile", e);
            return null;
        }
    }

    public static void j(tt7 tt7) {
        tt7[] u;
        if (tt7 != null) {
            try {
                if (!tt7.q()) {
                    if (!(!tt7.p() || (u = tt7.u()) == null || u.length == 0)) {
                        for (tt7 tt72 : u) {
                            j(tt72);
                        }
                    }
                } else if (!tt7.d()) {
                    kg8.n("FileOperationUtils", "failed to delete file");
                }
            } catch (Exception e) {
                kg8.I("FileOperationUtils", "deleteFile exception:" + e);
            }
        }
    }

    public static void k(tt7 tt7) {
        boolean z;
        tt7 tt72;
        if (tt7.e()) {
            boolean z2 = false;
            if (f8702a == '\\') {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                if (tt7.l() == null) {
                    tt72 = tt7;
                } else {
                    tt72 = new tt7(new tt7(tt7.n().b.getCanonicalFile()).b, tt7.j());
                }
                z2 = !new tt7(tt72.b.getCanonicalFile()).equals(tt7.h(tt72.f10516a.getAbsoluteFile()));
            }
            if (!z2) {
                e(tt7);
            }
            if (!tt7.d()) {
                throw new IOException("Unable to delete directory " + tt7 + ".");
            }
        }
    }

    public static void l(String str) {
        if (!TextUtils.isEmpty(str)) {
            m(new tt7(str));
        }
    }

    public static boolean m(tt7 tt7) {
        if (tt7 == null) {
            throw new IllegalArgumentException("deleteExistFile, file is null!");
        } else if (!tt7.e() || tt7.d()) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean n(String str) {
        if (TextUtils.isEmpty(str)) {
            kg8.G(3, "FileOperationUtils", "[deleteFile] filePath is empty!");
            return false;
        }
        ut7 j = ut7.j();
        rc5.a aVar = new rc5.a();
        aVar.f9367a = new tt7(str);
        if (j.d(zt4.f13129a, new rc5(aVar))) {
            return true;
        }
        kg8.G(3, "FileOperationUtils", "[deleteFile] delete fail path = " + que.b.a(str));
        return false;
    }

    public static ArrayList o(List list) {
        ArrayList arrayList = new ArrayList();
        if (list == null || list.isEmpty()) {
            kg8.e("FileOperationUtils", "deleteFileList, deleteList is empty!", null);
            return arrayList;
        }
        ut7 j = ut7.j();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            rc5.a aVar = new rc5.a();
            aVar.f9367a = new tt7(str);
            if (j.d(zt4.f13129a, new rc5(aVar))) {
                arrayList.add(str);
            } else {
                kg8.K("FileOperationUtils", "deleteFileList, delete fail path = " + que.b.a(str), null);
            }
        }
        return arrayList;
    }

    public static void p(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                tt7 tt7 = new tt7(str);
                if (tt7.p()) {
                    tt7[] u = tt7.u();
                    if (u == null) {
                        kg8.K("FileOperationUtils", "files is null", null);
                        return;
                    }
                    for (tt7 tt72 : u) {
                        p(tt72.f());
                    }
                }
                if (!tt7.p()) {
                    tt7.d();
                    return;
                }
                tt7[] u2 = tt7.u();
                if (u2 == null) {
                    kg8.K("FileOperationUtils", "files is null", null);
                } else if (u2.length == 0) {
                    tt7.d();
                }
            } catch (Exception e) {
                kg8.o("FileOperationUtils", "deleteFolderFile", e);
            }
        }
    }

    public static boolean q(tt7 tt7) {
        try {
            if (tt7.p()) {
                e(tt7);
            }
        } catch (Exception e) {
            kg8.o("FileOperationUtils", "deleteQuietly", e);
        }
        try {
            return tt7.d();
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean r(tt7 tt7) {
        if (!tt7.e()) {
            return tt7.x();
        }
        if (!tt7.q()) {
            return true;
        }
        kg8.B("FileOperationUtils", "directory is a file, we need delete it and recreate the directory:" + tt7);
        boolean d = tt7.d();
        kg8.d("FileOperationUtils", "doCopyFile: delete file  success: " + d);
        return tt7.x();
    }

    public static boolean s(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return r(new tt7(str));
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [boolean] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static byte[] t(com.oplus.aiunit.vision.tt7 r7) {
        /*
            java.lang.String r0 = "FileOperationUtils"
            java.lang.String r1 = "fileToByte realSize error, size:"
            java.lang.String r2 = "fileToByte size error:"
            java.lang.String r3 = "fileToByte Exception = "
            boolean r4 = r7.e()
            r5 = 0
            if (r4 != 0) goto L_0x0010
            return r5
        L_0x0010:
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: FileNotFoundException -> 0x006e, IOException -> 0x005c, all -> 0x005a
            java.lang.String r7 = r7.f()     // Catch: FileNotFoundException -> 0x006e, IOException -> 0x005c, all -> 0x005a
            r4.<init>(r7)     // Catch: FileNotFoundException -> 0x006e, IOException -> 0x005c, all -> 0x005a
            int r7 = r4.available()     // Catch: FileNotFoundException -> 0x0034, IOException -> 0x0032, all -> 0x0083
            if (r7 >= 0) goto L_0x0036
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: FileNotFoundException -> 0x0034, IOException -> 0x0032, all -> 0x0083
            r1.<init>(r2)     // Catch: FileNotFoundException -> 0x0034, IOException -> 0x0032, all -> 0x0083
            r1.append(r7)     // Catch: FileNotFoundException -> 0x0034, IOException -> 0x0032, all -> 0x0083
            java.lang.String r7 = r1.toString()     // Catch: FileNotFoundException -> 0x0034, IOException -> 0x0032, all -> 0x0083
            com.oplus.aiunit.vision.kg8.o(r0, r7, r5)     // Catch: FileNotFoundException -> 0x0034, IOException -> 0x0032, all -> 0x0083
            com.oplus.aiunit.vision.yfa.a(r4)
            return r5
        L_0x0032:
            r7 = move-exception
            goto L_0x005e
        L_0x0034:
            r7 = move-exception
            goto L_0x0070
        L_0x0036:
            byte[] r2 = new byte[r7]     // Catch: FileNotFoundException -> 0x0034, IOException -> 0x0032, all -> 0x0083
            int r6 = r4.read(r2)     // Catch: FileNotFoundException -> 0x0034, IOException -> 0x0032, all -> 0x0083
            if (r6 != r7) goto L_0x0042
            com.oplus.aiunit.vision.yfa.a(r4)
            return r2
        L_0x0042:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: FileNotFoundException -> 0x0034, IOException -> 0x0032, all -> 0x0083
            r2.<init>(r1)     // Catch: FileNotFoundException -> 0x0034, IOException -> 0x0032, all -> 0x0083
            r2.append(r7)     // Catch: FileNotFoundException -> 0x0034, IOException -> 0x0032, all -> 0x0083
            java.lang.String r7 = ", realSize:"
            r2.append(r7)     // Catch: FileNotFoundException -> 0x0034, IOException -> 0x0032, all -> 0x0083
            r2.append(r6)     // Catch: FileNotFoundException -> 0x0034, IOException -> 0x0032, all -> 0x0083
            java.lang.String r7 = r2.toString()     // Catch: FileNotFoundException -> 0x0034, IOException -> 0x0032, all -> 0x0083
            com.oplus.aiunit.vision.kg8.o(r0, r7, r5)     // Catch: FileNotFoundException -> 0x0034, IOException -> 0x0032, all -> 0x0083
            goto L_0x007f
        L_0x005a:
            r7 = move-exception
            goto L_0x0085
        L_0x005c:
            r7 = move-exception
            r4 = r5
        L_0x005e:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: all -> 0x0083
            r1.<init>(r3)     // Catch: all -> 0x0083
            r1.append(r7)     // Catch: all -> 0x0083
            java.lang.String r7 = r1.toString()     // Catch: all -> 0x0083
            com.oplus.aiunit.vision.kg8.o(r0, r7, r5)     // Catch: all -> 0x0083
            goto L_0x007f
        L_0x006e:
            r7 = move-exception
            r4 = r5
        L_0x0070:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: all -> 0x0083
            r1.<init>(r3)     // Catch: all -> 0x0083
            r1.append(r7)     // Catch: all -> 0x0083
            java.lang.String r7 = r1.toString()     // Catch: all -> 0x0083
            com.oplus.aiunit.vision.kg8.o(r0, r7, r5)     // Catch: all -> 0x0083
        L_0x007f:
            com.oplus.aiunit.vision.yfa.a(r4)
            return r5
        L_0x0083:
            r7 = move-exception
            r5 = r4
        L_0x0085:
            com.oplus.aiunit.vision.yfa.a(r5)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pv7.t(com.oplus.aiunit.vision.tt7):byte[]");
    }

    public static void u(tt7 tt7) {
        if (tt7.p()) {
            k(tt7);
            return;
        }
        boolean e = tt7.e();
        if (tt7.d()) {
            return;
        }
        if (!e) {
            throw new FileNotFoundException("File does not exist: " + tt7);
        }
        throw new IOException("Unable to delete file: " + tt7);
    }

    public static a v(String str) {
        tt7 tt7;
        tt7 tt72 = new tt7(str);
        tt7 n = tt72.n();
        r(n);
        if (tt72.e()) {
            String j = tt72.j();
            int lastIndexOf = j.lastIndexOf(".");
            String substring = j.substring(0, lastIndexOf);
            String substring2 = j.substring(lastIndexOf);
            int i = 1;
            while (true) {
                StringBuilder sb = new StringBuilder();
                sb.append(n.f());
                tt7 = new tt7(o58.a(sb, tt7.c, substring + "(" + i + ")", substring2));
                if (!tt7.e()) {
                    break;
                }
                i++;
            }
            tt72 = tt7;
        }
        a aVar = new a();
        aVar.f8703a = tt72.f();
        return aVar;
    }

    public static boolean w(String str) {
        try {
        } catch (Exception e) {
            kg8.I("FileOperationUtils", "isFileEixist, " + e);
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (new tt7(str).e()) {
            return true;
        }
        return false;
    }

    public static void x(long j, String str) {
        if (j > 0 && !TextUtils.isEmpty(str) && d61.c(str)) {
            new tt7(str).y(j * 1000);
        }
    }

    public static boolean y(tt7 tt7, tt7 tt72) {
        boolean z;
        if (!tt7.e()) {
            kg8.K("FileOperationUtils", "renameTo, oldFile is not exists!", null);
            return false;
        } else if (tt7.p()) {
            kg8.K("FileOperationUtils", "renameTo, oldFile is a directory", null);
            return false;
        } else {
            int i = 3;
            while (true) {
                int i2 = i - 1;
                if (i > 0) {
                    try {
                        z = tt7.b.renameTo(tt72.b);
                    } catch (Exception e) {
                        r6o.a("renameTo error!", e, "FileOperationUtils", null);
                        z = false;
                    }
                    if (z) {
                        return true;
                    }
                    try {
                        Thread.sleep(10);
                    } catch (InterruptedException unused) {
                        kg8.o("FileOperationUtils", "renameTo error!", null);
                    }
                    i = i2;
                } else {
                    kg8.K("FileOperationUtils", "renameTo: rename fail! do copy", null);
                    try {
                        f(tt7, tt72);
                        boolean e2 = tt72.e();
                        if (e2 && !tt7.d()) {
                            kg8.e("FileOperationUtils", "renameTo, delete oldFile fail", null);
                        }
                        return e2;
                    } catch (IOException e3) {
                        kg8.o("FileOperationUtils", "renameTo, copyFile Exception:" + e3, null);
                        return false;
                    }
                }
            }
        }
    }

    public static boolean z(InputStream inputStream, String str, boolean z) {
        Throwable th;
        FileNotFoundException e;
        IOException e2;
        if (inputStream != null) {
            try {
                FileOutputStream fileOutputStream = null;
                try {
                    if (!TextUtils.isEmpty(str)) {
                        tt7 tt7 = new tt7(str);
                        if (!tt7.e()) {
                            tt7 n = tt7.n();
                            if (n != null && !n.e() && !n.x()) {
                                kg8.I("FileOperationUtils", "saveInputStream, mkdirs fail!, replace = " + z);
                                return false;
                            } else if (!tt7.b()) {
                                kg8.I("FileOperationUtils", "saveInputStream, createNewFile fail!, replace = " + z);
                            }
                        } else if (!z) {
                            if (bi8.f2380a) {
                                kg8.d("FileOperationUtils", "saveInputStream, file is exist!");
                            }
                            return false;
                        } else if (!tt7.d()) {
                            kg8.I("FileOperationUtils", "saveInputStream, delete exist file fail!");
                            return false;
                        } else if (!tt7.b()) {
                            kg8.I("FileOperationUtils", "saveInputStream, createNewFile fail!");
                            return false;
                        }
                        FileOutputStream fileOutputStream2 = new FileOutputStream(tt7.b);
                        try {
                            byte[] bArr = new byte[1024];
                            while (true) {
                                int read = inputStream.read(bArr, 0, 1024);
                                if (read != -1) {
                                    fileOutputStream2.write(bArr, 0, read);
                                } else {
                                    yfa.a(fileOutputStream2);
                                    return true;
                                }
                            }
                        } catch (FileNotFoundException e3) {
                            e = e3;
                            fileOutputStream = fileOutputStream2;
                            kg8.o("FileOperationUtils", "saveInputStream", e);
                            yfa.a(fileOutputStream);
                            return false;
                        } catch (IOException e4) {
                            e2 = e4;
                            fileOutputStream = fileOutputStream2;
                            kg8.o("FileOperationUtils", "saveInputStream", e2);
                            yfa.a(fileOutputStream);
                            return false;
                        } catch (Throwable th2) {
                            th = th2;
                            yfa.a(fileOutputStream2);
                            throw th;
                        }
                    }
                } catch (FileNotFoundException e5) {
                    e = e5;
                } catch (IOException e6) {
                    e2 = e6;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        return false;
    }
}
