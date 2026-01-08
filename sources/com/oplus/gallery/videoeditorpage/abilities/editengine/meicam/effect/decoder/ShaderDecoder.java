package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.decoder;

import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.t9n;
import com.oplus.decoder.CommonCodec;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

/* loaded from: classes11.dex */
public class ShaderDecoder {
    private static final String TAG = "ShaderDecoder";

    public static String decode(String str) {
        Throwable th;
        FileInputStream fileInputStream;
        FileNotFoundException e;
        try {
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            fileInputStream = new FileInputStream(new File(str));
            try {
                String str2 = new String(CommonCodec.decodeByteArray(readBytes(fileInputStream)), StandardCharsets.UTF_8);
                t9n.c(fileInputStream);
                return str2;
            } catch (FileNotFoundException e2) {
                e = e2;
                kg8.j(3, TAG, "decode, fail:" + e.getMessage());
                t9n.c(fileInputStream);
                kg8.n(TAG, "decode,failed");
                return null;
            }
        } catch (FileNotFoundException e3) {
            e = e3;
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            t9n.c(null);
            throw th;
        }
    }

    public static boolean encode(String str, String str2) {
        boolean z;
        byte[] encodeByteArray = CommonCodec.encodeByteArray(str.getBytes(StandardCharsets.UTF_8));
        File file = new File(str2);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            if (file.getParentFile() != null && file.getParentFile().exists()) {
                file.createNewFile();
            }
            if (!file.exists()) {
                file.createNewFile();
            }
            fileOutputStream.write(encodeByteArray);
            fileOutputStream.flush();
            fileOutputStream.close();
            z = true;
        } catch (Exception e) {
            kg8.j(3, "FileUtils", "saveByteFile, fail:" + e.getMessage());
            z = false;
        }
        if (z) {
            kg8.d(TAG, " encode success");
            return true;
        }
        kg8.n(TAG, "encode, failed");
        return false;
    }

    private static byte[] readBytes(InputStream inputStream) {
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        IOException e;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = inputStream.read(bArr);
                        if (read > 0) {
                            byteArrayOutputStream.write(bArr, 0, read);
                        } else {
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            t9n.c(inputStream);
                            t9n.c(byteArrayOutputStream);
                            return byteArray;
                        }
                    }
                } catch (IOException e2) {
                    e = e2;
                    kg8.j(3, TAG, "readBytes, fail:" + e.getMessage());
                    t9n.c(inputStream);
                    t9n.c(byteArrayOutputStream);
                    return new byte[0];
                }
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream2 = byteArrayOutputStream;
                t9n.c(inputStream);
                t9n.c(byteArrayOutputStream2);
                throw th;
            }
        } catch (IOException e3) {
            byteArrayOutputStream = null;
            e = e3;
        } catch (Throwable th3) {
            th = th3;
            t9n.c(inputStream);
            t9n.c(byteArrayOutputStream2);
            throw th;
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:8:0x0026 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String decode(android.content.Context r4, java.lang.String r5) {
        /*
            java.lang.String r0 = "decode, fail:"
            r1 = 0
            android.content.res.AssetManager r4 = r4.getAssets()     // Catch: IOException -> 0x0028, all -> 0x0026
            r2 = 8
            java.lang.String r5 = r5.substring(r2)     // Catch: IOException -> 0x0028, all -> 0x0026
            java.io.InputStream r4 = r4.open(r5)     // Catch: IOException -> 0x0028, all -> 0x0026
            byte[] r5 = readBytes(r4)     // Catch: IOException -> 0x0024, all -> 0x0044
            byte[] r5 = com.oplus.decoder.CommonCodec.decodeByteArray(r5)     // Catch: IOException -> 0x0024, all -> 0x0044
            java.lang.String r2 = new java.lang.String     // Catch: IOException -> 0x0024, all -> 0x0044
            java.nio.charset.Charset r3 = java.nio.charset.StandardCharsets.UTF_8     // Catch: IOException -> 0x0024, all -> 0x0044
            r2.<init>(r5, r3)     // Catch: IOException -> 0x0024, all -> 0x0044
            com.oplus.aiunit.vision.t9n.c(r4)
            return r2
        L_0x0024:
            r5 = move-exception
            goto L_0x002a
        L_0x0026:
            r5 = move-exception
            goto L_0x0046
        L_0x0028:
            r5 = move-exception
            r4 = r1
        L_0x002a:
            java.lang.String r2 = "ShaderDecoder"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: all -> 0x0044
            r3.<init>(r0)     // Catch: all -> 0x0044
            java.lang.String r5 = r5.getMessage()     // Catch: all -> 0x0044
            r3.append(r5)     // Catch: all -> 0x0044
            java.lang.String r5 = r3.toString()     // Catch: all -> 0x0044
            r0 = 3
            com.oplus.aiunit.vision.kg8.j(r0, r2, r5)     // Catch: all -> 0x0044
            com.oplus.aiunit.vision.t9n.c(r4)
            return r1
        L_0x0044:
            r5 = move-exception
            r1 = r4
        L_0x0046:
            com.oplus.aiunit.vision.t9n.c(r1)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.decoder.ShaderDecoder.decode(android.content.Context, java.lang.String):java.lang.String");
    }
}
