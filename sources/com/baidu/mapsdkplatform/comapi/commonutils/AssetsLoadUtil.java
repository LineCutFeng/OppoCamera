package com.baidu.mapsdkplatform.comapi.commonutils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;
import com.oplus.aiunit.vision.lda;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes.dex */
public class AssetsLoadUtil {

    /* renamed from: a  reason: collision with root package name */
    private static final boolean f895a = true;

    private static String a(String str, String str2, Context context) {
        ZipFile zipFile;
        Throwable th;
        Exception e;
        ZipFile zipFile2;
        File file;
        File file2;
        ZipEntry entry;
        StringBuilder sb = new StringBuilder(context.getFilesDir().getAbsolutePath());
        try {
            zipFile = null;
            try {
                try {
                    zipFile2 = new ZipFile(f895a ? context.getPackageCodePath() : "");
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException unused) {
        }
        try {
            int lastIndexOf = str2.lastIndexOf("/");
            if (lastIndexOf > 0) {
                file = new File(context.getFilesDir().getAbsolutePath());
                String substring = str2.substring(0, lastIndexOf);
                String substring2 = str2.substring(lastIndexOf + 1, str2.length());
                file2 = new File(file.getAbsolutePath() + "/" + substring, substring2);
            } else {
                file = new File(context.getFilesDir(), "assets");
                file2 = new File(file.getAbsolutePath(), str2);
            }
            file.mkdirs();
            entry = zipFile2.getEntry(str);
        } catch (Exception e3) {
            e = e3;
            zipFile = zipFile2;
            Log.e("AssetsLoadUtil", "copyAssetsError", e);
            if (zipFile != null) {
                zipFile.close();
            }
            return sb.toString();
        } catch (Throwable th3) {
            th = th3;
            zipFile = zipFile2;
            if (zipFile != null) {
                try {
                    zipFile.close();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
        if (entry == null) {
            try {
                zipFile2.close();
            } catch (IOException unused3) {
            }
            return null;
        }
        a(zipFile2.getInputStream(entry), new FileOutputStream(file2));
        sb.append("/");
        sb.append(str);
        zipFile2.close();
        return sb.toString();
    }

    public static void copyFileFromAsset(String str, String str2, Context context) {
        Throwable th;
        InputStream inputStream;
        byte[] bArr;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            inputStream = context.getAssets().open(str);
            if (inputStream != null) {
                try {
                    try {
                        bArr = new byte[inputStream.available()];
                        inputStream.read(bArr);
                        File file = new File(context.getFilesDir().getAbsolutePath() + "/" + str2);
                        if (file.exists()) {
                            file.delete();
                        }
                        file.createNewFile();
                        fileOutputStream = new FileOutputStream(file);
                    } catch (Exception unused) {
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    fileOutputStream.write(bArr);
                    fileOutputStream.close();
                    fileOutputStream2 = fileOutputStream;
                } catch (Exception unused2) {
                    fileOutputStream2 = fileOutputStream;
                    a("assets/" + str, str2, context);
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                            return;
                        }
                    }
                    if (fileOutputStream2 != null) {
                        fileOutputStream2.close();
                        return;
                    }
                    return;
                } catch (Throwable th3) {
                    th = th3;
                    fileOutputStream2 = fileOutputStream;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                            throw th;
                        }
                    }
                    if (fileOutputStream2 != null) {
                        fileOutputStream2.close();
                    }
                    throw th;
                }
            }
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                    return;
                }
            }
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
            }
        } catch (Exception unused3) {
            inputStream = null;
        } catch (Throwable th4) {
            th = th4;
            inputStream = null;
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:13:0x0053 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:29:0x0073 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.io.FileOutputStream] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0075 A[Catch: IOException -> 0x0071, TRY_LEAVE, TryCatch #5 {IOException -> 0x0071, blocks: (B:26:0x006d, B:30:0x0075), top: B:53:0x006d }] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x008e A[Catch: IOException -> 0x008a, TRY_LEAVE, TryCatch #0 {IOException -> 0x008a, blocks: (B:37:0x0086, B:41:0x008e), top: B:44:0x0086 }] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0086 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x006d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String getAssetsFilePath(android.content.Context r6, java.lang.String r7) {
        /*
            java.lang.String r0 = "/"
            r1 = 0
            android.content.res.AssetManager r2 = r6.getAssets()     // Catch: IOException -> 0x0062, all -> 0x005f
            java.io.InputStream r2 = r2.open(r7)     // Catch: IOException -> 0x0062, all -> 0x005f
            int r3 = r2.available()     // Catch: IOException -> 0x005b, all -> 0x0057
            byte[] r3 = new byte[r3]     // Catch: IOException -> 0x005b, all -> 0x0057
            r2.read(r3)     // Catch: IOException -> 0x005b, all -> 0x0057
            java.io.File r6 = r6.getFilesDir()     // Catch: IOException -> 0x005b, all -> 0x0057
            java.lang.String r6 = r6.getAbsolutePath()     // Catch: IOException -> 0x005b, all -> 0x0057
            java.io.File r4 = new java.io.File     // Catch: IOException -> 0x0055, all -> 0x0057
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: IOException -> 0x0055, all -> 0x0057
            r5.<init>()     // Catch: IOException -> 0x0055, all -> 0x0057
            r5.append(r6)     // Catch: IOException -> 0x0055, all -> 0x0057
            r5.append(r0)     // Catch: IOException -> 0x0055, all -> 0x0057
            r5.append(r7)     // Catch: IOException -> 0x0055, all -> 0x0057
            java.lang.String r5 = r5.toString()     // Catch: IOException -> 0x0055, all -> 0x0057
            r4.<init>(r5)     // Catch: IOException -> 0x0055, all -> 0x0057
            boolean r5 = r4.exists()     // Catch: IOException -> 0x0055, all -> 0x0057
            if (r5 == 0) goto L_0x003c
            r4.delete()     // Catch: IOException -> 0x0055, all -> 0x0057
        L_0x003c:
            r4.createNewFile()     // Catch: IOException -> 0x0055, all -> 0x0057
            java.io.FileOutputStream r5 = new java.io.FileOutputStream     // Catch: IOException -> 0x0055, all -> 0x0057
            r5.<init>(r4)     // Catch: IOException -> 0x0055, all -> 0x0057
            r5.write(r3)     // Catch: IOException -> 0x0053, all -> 0x0081
            r2.close()     // Catch: IOException -> 0x004e
            r5.close()     // Catch: IOException -> 0x004e
            goto L_0x007c
        L_0x004e:
            r1 = move-exception
            r1.printStackTrace()
            goto L_0x007c
        L_0x0053:
            r1 = move-exception
            goto L_0x0068
        L_0x0055:
            r3 = move-exception
            goto L_0x0066
        L_0x0057:
            r6 = move-exception
        L_0x0058:
            r7 = r1
            r1 = r2
            goto L_0x0084
        L_0x005b:
            r6 = move-exception
            r3 = r6
            r6 = r1
            goto L_0x0066
        L_0x005f:
            r6 = move-exception
            r7 = r1
            goto L_0x0084
        L_0x0062:
            r6 = move-exception
            r3 = r6
            r6 = r1
            r2 = r6
        L_0x0066:
            r5 = r1
            r1 = r3
        L_0x0068:
            r1.printStackTrace()     // Catch: all -> 0x0081
            if (r2 == 0) goto L_0x0073
            r2.close()     // Catch: IOException -> 0x0071
            goto L_0x0073
        L_0x0071:
            r1 = move-exception
            goto L_0x0079
        L_0x0073:
            if (r5 == 0) goto L_0x007c
            r5.close()     // Catch: IOException -> 0x0071
            goto L_0x007c
        L_0x0079:
            r1.printStackTrace()
        L_0x007c:
            java.lang.String r6 = com.oplus.aiunit.vision.fq.a(r6, r0, r7)
            return r6
        L_0x0081:
            r6 = move-exception
            r1 = r5
            goto L_0x0058
        L_0x0084:
            if (r1 == 0) goto L_0x008c
            r1.close()     // Catch: IOException -> 0x008a
            goto L_0x008c
        L_0x008a:
            r7 = move-exception
            goto L_0x0092
        L_0x008c:
            if (r7 == 0) goto L_0x0095
            r7.close()     // Catch: IOException -> 0x008a
            goto L_0x0095
        L_0x0092:
            r7.printStackTrace()
        L_0x0095:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mapsdkplatform.comapi.commonutils.AssetsLoadUtil.getAssetsFilePath(android.content.Context, java.lang.String):java.lang.String");
    }

    public static Bitmap loadAssetsFile(String str, Context context) {
        try {
            InputStream open = context.getAssets().open(str);
            if (open != null) {
                return BitmapFactory.decodeStream(open);
            }
            return null;
        } catch (Exception unused) {
            return BitmapFactory.decodeFile(a(lda.b("assets/", str), str, context));
        }
    }

    private static void a(InputStream inputStream, FileOutputStream fileOutputStream) {
        byte[] bArr = new byte[4096];
        while (true) {
            try {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                fileOutputStream.write(bArr, 0, read);
            } finally {
                try {
                    inputStream.close();
                } catch (IOException unused) {
                }
                try {
                    fileOutputStream.close();
                } catch (IOException unused2) {
                }
            }
        }
        fileOutputStream.flush();
    }
}
