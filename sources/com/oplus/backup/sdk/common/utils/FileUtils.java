package com.oplus.backup.sdk.common.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* loaded from: classes7.dex */
public class FileUtils {
    public static final String TAG = "FileUtils";

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:20:0x003e */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean copyFile(java.io.InputStream r4, java.lang.String r5) {
        /*
            r0 = 0
            if (r4 == 0) goto L_0x0054
            boolean r1 = android.text.TextUtils.isEmpty(r5)
            if (r1 == 0) goto L_0x000a
            goto L_0x0054
        L_0x000a:
            java.io.File r1 = new java.io.File
            r1.<init>(r5)
            java.io.File r1 = r1.getParentFile()
            mkdirs(r1)
            r1 = 0
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: IOException -> 0x0049, Exception -> 0x0040, all -> 0x003e
            r2.<init>(r5)     // Catch: IOException -> 0x0049, Exception -> 0x0040, all -> 0x003e
            r5 = 1024(0x400, float:1.435E-42)
            byte[] r5 = new byte[r5]     // Catch: IOException -> 0x003b, Exception -> 0x0039, all -> 0x0036
        L_0x0020:
            int r1 = r4.read(r5)     // Catch: IOException -> 0x003b, Exception -> 0x0039, all -> 0x0036
            r3 = -1
            if (r1 == r3) goto L_0x002b
            r2.write(r5, r0, r1)     // Catch: IOException -> 0x003b, Exception -> 0x0039, all -> 0x0036
            goto L_0x0020
        L_0x002b:
            r2.flush()     // Catch: IOException -> 0x003b, Exception -> 0x0039, all -> 0x0036
            r2.close()
            r4.close()
            r0 = 1
            goto L_0x0048
        L_0x0036:
            r5 = move-exception
            r1 = r2
            goto L_0x004b
        L_0x0039:
            r1 = r2
            goto L_0x0040
        L_0x003b:
            r5 = move-exception
            r1 = r2
            goto L_0x004a
        L_0x003e:
            r5 = move-exception
            goto L_0x004b
        L_0x0040:
            if (r1 == 0) goto L_0x0045
            r1.close()
        L_0x0045:
            r4.close()
        L_0x0048:
            return r0
        L_0x0049:
            r5 = move-exception
        L_0x004a:
            throw r5     // Catch: all -> 0x003e
        L_0x004b:
            if (r1 == 0) goto L_0x0050
            r1.close()
        L_0x0050:
            r4.close()
            throw r5
        L_0x0054:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.backup.sdk.common.utils.FileUtils.copyFile(java.io.InputStream, java.lang.String):boolean");
    }

    public static boolean copyFolder(String str, String str2) {
        File file;
        try {
            new File(str2).mkdirs();
            String[] list = new File(str).list();
            for (int i = 0; i < list.length; i++) {
                String str3 = File.separator;
                if (str.endsWith(str3)) {
                    file = new File(str + list[i]);
                } else {
                    file = new File(str + str3 + list[i]);
                }
                if (file.isFile()) {
                    nioTransferCopy(file, new File(str2 + "/" + file.getName().toString()));
                }
                if (file.isDirectory()) {
                    copyFolder(str + "/" + list[i], str2 + "/" + list[i]);
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean deleteFileOrFolder(File file) {
        if (file == null) {
            return false;
        }
        try {
            boolean z = true;
            if (!file.exists()) {
                return true;
            }
            if (file.isFile()) {
                return file.delete();
            }
            if (file.isDirectory()) {
                File[] listFiles = file.listFiles();
                if (listFiles != null) {
                    for (File file2 : listFiles) {
                        if (!deleteFileOrFolder(file2)) {
                            z = false;
                        }
                    }
                }
                if (!file.delete()) {
                    return false;
                }
            }
            return z;
        } catch (Exception unused) {
            BRLog.e("FileUtils", "deleteFileOrFolder exception");
            return false;
        }
    }

    public static boolean isEmptyFolder(File file) {
        if (file != null && file.exists()) {
            if (file.isFile()) {
                return false;
            }
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    if (!isEmptyFolder(file2)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static boolean mkdirs(File file) {
        if (file == null) {
            return false;
        }
        if (!file.exists()) {
            return file.mkdirs();
        }
        if (file.isDirectory()) {
            return true;
        }
        if (file.isFile()) {
            long lastModified = file.lastModified();
            File file2 = new File(file.getAbsolutePath() + lastModified);
            if (file.renameTo(file2)) {
                return file.mkdirs();
            }
            BRLog.w("FileUtils", "file.renameTo false, " + BRLog.getModifiedFile(file2));
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x005a  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x005f  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0069  */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean nioTransferCopy(java.io.File r9, java.io.File r10) {
        /*
            r0 = 0
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: IOException -> 0x004d, all -> 0x0048
            r1.<init>(r9)     // Catch: IOException -> 0x004d, all -> 0x0048
            java.io.FileOutputStream r9 = new java.io.FileOutputStream     // Catch: IOException -> 0x0044, all -> 0x003f
            r9.<init>(r10)     // Catch: IOException -> 0x0044, all -> 0x003f
            java.nio.channels.FileChannel r10 = r1.getChannel()     // Catch: IOException -> 0x003b, all -> 0x0038
            java.nio.channels.FileChannel r0 = r9.getChannel()     // Catch: IOException -> 0x0032, all -> 0x002e
            r3 = 0
            long r5 = r10.size()     // Catch: IOException -> 0x0032, all -> 0x002e
            r2 = r10
            r7 = r0
            r2.transferTo(r3, r5, r7)     // Catch: IOException -> 0x0032, all -> 0x002e
            r1.close()
            r10.close()
            r9.close()
            if (r0 == 0) goto L_0x002c
            r0.close()
        L_0x002c:
            r9 = 1
            return r9
        L_0x002e:
            r2 = move-exception
            r8 = r1
            r1 = r0
            goto L_0x0057
        L_0x0032:
            r2 = move-exception
            r8 = r10
            r10 = r9
            r9 = r0
            r0 = r8
            goto L_0x0051
        L_0x0038:
            r2 = move-exception
            r10 = r0
            goto L_0x0042
        L_0x003b:
            r2 = move-exception
            r10 = r9
            r9 = r0
            goto L_0x0051
        L_0x003f:
            r2 = move-exception
            r9 = r0
            r10 = r9
        L_0x0042:
            r0 = r1
            goto L_0x004b
        L_0x0044:
            r2 = move-exception
            r9 = r0
            r10 = r9
            goto L_0x0051
        L_0x0048:
            r2 = move-exception
            r9 = r0
            r10 = r9
        L_0x004b:
            r1 = r10
            goto L_0x0058
        L_0x004d:
            r2 = move-exception
            r9 = r0
            r10 = r9
            r1 = r10
        L_0x0051:
            throw r2     // Catch: all -> 0x0052
        L_0x0052:
            r2 = move-exception
            r8 = r1
            r1 = r9
            r9 = r10
            r10 = r0
        L_0x0057:
            r0 = r8
        L_0x0058:
            if (r0 == 0) goto L_0x005d
            r0.close()
        L_0x005d:
            if (r10 == 0) goto L_0x0062
            r10.close()
        L_0x0062:
            if (r9 == 0) goto L_0x0067
            r9.close()
        L_0x0067:
            if (r1 == 0) goto L_0x006c
            r1.close()
        L_0x006c:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.backup.sdk.common.utils.FileUtils.nioTransferCopy(java.io.File, java.io.File):boolean");
    }

    public static boolean copyFile(String str, String str2) {
        Throwable th;
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream;
        try {
            FileOutputStream fileOutputStream2 = null;
            try {
                File file = new File(str);
                if (!file.exists() || !file.isFile()) {
                    fileInputStream = null;
                } else {
                    fileInputStream = new FileInputStream(str);
                    try {
                        fileOutputStream = new FileOutputStream(str2);
                    } catch (IOException e) {
                        throw e;
                    } catch (Exception unused) {
                    }
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int read = fileInputStream.read(bArr);
                            if (read == -1) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, read);
                        }
                        fileOutputStream.flush();
                        fileOutputStream2 = fileOutputStream;
                    } catch (IOException e2) {
                        throw e2;
                    } catch (Exception unused2) {
                        fileOutputStream2 = fileOutputStream;
                        if (fileOutputStream2 != null) {
                            fileOutputStream2.close();
                        }
                        if (fileInputStream == null) {
                            return false;
                        }
                        fileInputStream.close();
                        return false;
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream2 = fileOutputStream;
                        if (fileOutputStream2 != null) {
                            fileOutputStream2.close();
                        }
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        throw th;
                    }
                }
                if (fileOutputStream2 != null) {
                    fileOutputStream2.close();
                }
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                return true;
            } catch (IOException e3) {
                throw e3;
            } catch (Exception unused3) {
                fileInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileInputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
