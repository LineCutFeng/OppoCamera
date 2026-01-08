package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.RectF;
import android.net.Uri;
import android.opengl.GLES20;
import android.os.Bundle;
import android.os.Process;
import android.os.UserManager;
import android.text.TextUtils;
import android.util.Base64;
import androidx.exifinterface.media.ExifInterface;
import com.google.common.base.Ascii;
import com.oplus.aiunit.vision.tdj;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.photoeditor.editingvvm.beauty.ipu.FaceBeautyBean;
import com.oplus.gallery.photoeditor.editingvvm.beauty.ipu.FaceBeautyBeanKt;
import com.oplus.gallery.pictureeditorpage.base.processor.beauty.BeautyEntry;
import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseInvoker.kt */
/* loaded from: classes11.dex */
public class gq1 {
    public static final sl6 A(FaceBeautyBean faceBeautyBean, Context context) {
        Intrinsics.checkNotNullParameter(faceBeautyBean, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        String c = new wx2(context).c(faceBeautyBean.getTextName());
        Bitmap n = w52.n(new wx2(context).b(faceBeautyBean.getImageName()), null);
        if (Intrinsics.areEqual(c, "") || n == null) {
            return null;
        }
        return new sl6(FaceBeautyBeanKt.getViewId(faceBeautyBean), true, true, false, 0, c, 0, -1, n, "", 0, false, false, !faceBeautyBean.isSingleItem(), false, false, false, 0.0f, null, 0, 0.0f, 0, null, null, 16760912, null);
    }

    public static final BeautyEntry a(FaceBeautyBean faceBeautyBean, int i) {
        int first = ArraysKt.first(faceBeautyBean.getItemValues());
        int last = ArraysKt.last(faceBeautyBean.getItemValues());
        int last2 = (ArraysKt.last(faceBeautyBean.getItemValues()) + ArraysKt.first(faceBeautyBean.getItemValues())) / 2;
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        return new BeautyEntry(i, first, last, last2, new wx2(context).d(faceBeautyBean.getHintTextName()), faceBeautyBean.getType(), faceBeautyBean.isSingleItem());
    }

    public static String b(String str, int[] iArr) {
        int[][] iArr2 = {iArr};
        byte[] bArr = new byte[iArr.length + 0];
        int length = iArr.length;
        byte[] bArr2 = new byte[length];
        for (int i = 0; i < length; i++) {
            bArr2[i] = (byte) (iArr[i] ^ 17);
        }
        System.arraycopy(bArr2, 0, bArr, 0, iArr2[0].length);
        int length2 = iArr2[0].length;
        String str2 = new String(bArr);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(str2.getBytes());
        SecretKeySpec secretKeySpec = new SecretKeySpec(Base64.decode(str2, 2), "AES");
        Cipher instance = Cipher.getInstance("AES/GCM/NoPadding");
        instance.init(1, secretKeySpec, ivParameterSpec);
        byte[] doFinal = instance.doFinal(str.getBytes());
        if (doFinal == null || doFinal.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(doFinal.length * 2);
        for (int i2 = 0; i2 < doFinal.length; i2++) {
            sb.append("0123456789abcdef".charAt((doFinal[i2] >> 4) & 15));
            sb.append("0123456789abcdef".charAt(doFinal[i2] & Ascii.SI));
        }
        return sb.toString();
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0051  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0085  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int c(java.lang.String r4, java.lang.String r5) {
        /*
            r0 = 35633(0x8b31, float:4.9932E-41)
            int r4 = f(r0, r4)
            r0 = 35632(0x8b30, float:4.9931E-41)
            int r5 = f(r0, r5)
            int r0 = android.opengl.GLES20.glCreateProgram()
            r1 = 1
            r2 = 0
            java.lang.String r3 = "ShaderHelper"
            if (r0 != 0) goto L_0x001e
            java.lang.String r4 = "linkProgram,can not create new program !"
            com.oplus.aiunit.vision.kg8.n(r3, r4)
            goto L_0x0048
        L_0x001e:
            android.opengl.GLES20.glAttachShader(r0, r4)
            android.opengl.GLES20.glAttachShader(r0, r5)
            android.opengl.GLES20.glLinkProgram(r0)
            int[] r4 = new int[r1]
            r5 = 35714(0x8b82, float:5.0046E-41)
            android.opengl.GLES20.glGetProgramiv(r0, r5, r4, r2)
            r4 = r4[r2]
            if (r4 != 0) goto L_0x004a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "result of linking program :\n"
            r4.<init>(r5)
            java.lang.String r5 = android.opengl.GLES20.glGetProgramInfoLog(r0)
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            com.oplus.aiunit.vision.kg8.n(r3, r4)
        L_0x0048:
            r0 = r2
            goto L_0x004f
        L_0x004a:
            java.lang.String r4 = "linking of program success !"
            com.oplus.aiunit.vision.kg8.y(r3, r4)
        L_0x004f:
            if (r0 > 0) goto L_0x0085
            java.lang.String r4 = "buildProgram,init filter buildProgram failed"
            com.oplus.aiunit.vision.kg8.n(r3, r4)
            android.opengl.GLES20.glValidateProgram(r0)
            int[] r4 = new int[r1]
            r5 = 35715(0x8b83, float:5.0047E-41)
            android.opengl.GLES20.glGetProgramiv(r0, r5, r4, r2)
            r5 = r4[r2]
            if (r5 != 0) goto L_0x008a
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r1 = "validateProgram,result of validating program :\n"
            r5.<init>(r1)
            r4 = r4[r2]
            r5.append(r4)
            java.lang.String r4 = "\n: log:"
            r5.append(r4)
            java.lang.String r4 = android.opengl.GLES20.glGetProgramInfoLog(r0)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            com.oplus.aiunit.vision.kg8.n(r3, r4)
            goto L_0x008a
        L_0x0085:
            java.lang.String r4 = "build program success !"
            com.oplus.aiunit.vision.hx2.b(r4, r0, r3)
        L_0x008a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gq1.c(java.lang.String, java.lang.String):int");
    }

    public static boolean d(Context context, Bundle bundle) {
        if (context == null) {
            bw4.f(4, "FileProviderUtils", "checkDataMD5 context is null");
            return false;
        } else if (bundle.isEmpty()) {
            bw4.f(4, "FileProviderUtils", "checkDataMD5 bundle is empty");
            return false;
        } else {
            String string = bundle.getString("add_metadata_uri");
            bw4.f(4, "FileProviderUtils", "checkDataMD5 add uriStr = " + string);
            if (!TextUtils.isEmpty(string)) {
                String string2 = bundle.getString("add_metadata_md5");
                if (TextUtils.isEmpty(string2) || !e(context, Uri.parse(string), string2)) {
                    return false;
                }
            }
            String string3 = bundle.getString("update_metadata_uri");
            bw4.f(4, "FileProviderUtils", "checkDataMD5 update uriStr = " + string3);
            if (!TextUtils.isEmpty(string3)) {
                String string4 = bundle.getString("update_metadata_md5");
                if (TextUtils.isEmpty(string4) || !e(context, Uri.parse(string3), string4)) {
                    return false;
                }
            }
            String string5 = bundle.getString("delete_metadata_uri");
            bw4.f(4, "FileProviderUtils", "checkDataMD5 delete uriStr = " + string5);
            if (!TextUtils.isEmpty(string5)) {
                String string6 = bundle.getString("delete_metadata_md5");
                if (TextUtils.isEmpty(string6) || !e(context, Uri.parse(string5), string6)) {
                    return false;
                }
            }
            String string7 = bundle.getString("syncdelete_metadata_uri");
            bw4.f(4, "FileProviderUtils", "checkDataMD5 syncdelete uriStr = " + string7);
            if (!TextUtils.isEmpty(string7)) {
                String string8 = bundle.getString("syncdelete_metadata_md5");
                if (TextUtils.isEmpty(string8) || !e(context, Uri.parse(string7), string8)) {
                    return false;
                }
            }
            String string9 = bundle.getString("overwrite_metadata_uri");
            bw4.f(4, "FileProviderUtils", "checkDataMD5 overwrite uriStr = " + string9);
            if (!TextUtils.isEmpty(string9)) {
                String string10 = bundle.getString("overwrite_metadata_md5");
                if (TextUtils.isEmpty(string10) || !e(context, Uri.parse(string9), string10)) {
                    return false;
                }
            }
            String string11 = bundle.getString("upload_small_binary_file_uri");
            bw4.f(4, "FileProviderUtils", "checkDataMD5 upload uriStr = " + string11);
            if (!TextUtils.isEmpty(string11)) {
                String string12 = bundle.getString("upload_small_binary_file_md5");
                if (TextUtils.isEmpty(string12) || !e(context, Uri.parse(string11), string12)) {
                    return false;
                }
            }
            String string13 = bundle.getString("download_small_binary_file_uri");
            bw4.f(4, "FileProviderUtils", "checkDataMD5 download uriStr = " + string13);
            if (TextUtils.isEmpty(string13)) {
                return true;
            }
            String string14 = bundle.getString("download_small_binary_file_md5");
            if (TextUtils.isEmpty(string14) || !e(context, Uri.parse(string13), string14)) {
                return false;
            }
            return true;
        }
    }

    public static boolean e(Context context, Uri uri, String str) {
        if (context == null) {
            bw4.g("FileProviderUtils", "checkMD5 context is null");
            return false;
        } else if (uri == null) {
            bw4.g("FileProviderUtils", "checkMD5 uri is null");
            return false;
        } else if (TextUtils.isEmpty(str)) {
            bw4.g("FileProviderUtils", "checkMD5 md5 is empty");
            return false;
        } else {
            String c = nj5.c(context, uri);
            if (str.equals(c)) {
                return true;
            }
            bw4.g("FileProviderUtils", "checkMD5 md5 = " + str + ", fileMD5 = " + c);
            return false;
        }
    }

    public static int f(int i, String str) {
        int glCreateShader = GLES20.glCreateShader(i);
        if (glCreateShader == 0) {
            kg8.n("ShaderHelper", "compileShader,create shader failed！");
            return 0;
        }
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] == 0) {
            kg8.n("ShaderHelper", "compileShader,compiling failed, result of compiling source :\n" + str);
            kg8.n("ShaderHelper", "error log:" + GLES20.glGetShaderInfoLog(glCreateShader));
            GLES20.glDeleteShader(glCreateShader);
            return 0;
        }
        kg8.y("ShaderHelper", "compileShader,shader compiling success");
        return glCreateShader;
    }

    public static con g(ix2 ix2) {
        if (ix2 == null) {
            return null;
        }
        return new con(ix2.b, ix2.f5666a, ix2.d, ix2.c, ix2.f, ix2.e, ix2.g, ix2.h, ix2.i);
    }

    public static ix2 h(con con) {
        if (con == null) {
            return null;
        }
        return new ix2(con.b, con.f2932a, con.d, con.c, con.f, con.e, con.g, con.h, con.i);
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(8:(8:15|66|17|(3:64|18|(1:20)(1:68))|21|61|22|25)|66|17|(4:64|18|(0)(0)|20)|21|61|22|25) */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x00b4, code lost:
        r7 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x00b5, code lost:
        com.customer.feedback.sdk.util.LogUtil.e("HttpMultipartRequest", "exceptionInfo：" + r7);
     */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x00a2 A[Catch: Exception -> 0x00c7, all -> 0x00c5, LOOP:0: B:64:0x009b->B:20:0x00a2, LOOP_END, TryCatch #9 {Exception -> 0x00c7, all -> 0x00c5, blocks: (B:18:0x009b, B:20:0x00a2, B:21:0x00a6), top: B:64:0x009b }] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00ef A[Catch: Exception -> 0x00eb, TRY_LEAVE, TryCatch #3 {Exception -> 0x00eb, blocks: (B:37:0x00e7, B:41:0x00ef), top: B:59:0x00e7 }] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0110 A[Catch: Exception -> 0x010c, TRY_LEAVE, TryCatch #2 {Exception -> 0x010c, blocks: (B:48:0x0108, B:52:0x0110), top: B:57:0x0108 }] */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0108 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x00a6 A[EDGE_INSN: B:68:0x00a6->B:21:0x00a6 ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static byte[] i(java.lang.String r6, java.lang.String r7) {
        /*
        // Method dump skipped, instructions count: 292
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gq1.i(java.lang.String, java.lang.String):byte[]");
    }

    public static PointF k(PointF pointF, PointF pointF2) {
        double d = (double) (pointF2.x - pointF.x);
        double d2 = (double) (pointF2.y - pointF.y);
        double hypot = Math.hypot(d, d2);
        if (hypot == 0.0d) {
            return new PointF(0.0f, 0.0f);
        }
        return new PointF((float) (d / hypot), (float) (d2 / hypot));
    }

    public static String m(Context context) {
        boolean z;
        boolean z2 = false;
        if (Process.myUid() / 100000 == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return "P";
        }
        UserManager userManager = (UserManager) context.getSystemService("user");
        if (userManager != null) {
            z2 = userManager.isDemoUser();
        }
        if (z2) {
            return "D";
        }
        return ExifInterface.LATITUDE_SOUTH;
    }

    public static void p(Context context, boolean z, boolean z2) {
        AtomicBoolean atomicBoolean = gzb.f4865a;
        try {
            gzb.g = apl.c();
        } catch (Exception e) {
            m0c.d("LocationUtils", "some thing has error!", e);
        }
        gzb.e = z;
        gzb.e(context);
        gzb.f = z2;
    }

    public static Object q(Object obj, Class[] clsArr, Object[] objArr) {
        try {
            Method declaredMethod = Class.forName(obj.getClass().getName()).getDeclaredMethod("hasFeature", clsArr);
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke(obj, objArr);
        } catch (Exception e) {
            s58.w("AcIntercept.Reflect", "invokeMethod exception " + e.getMessage() + ",obj:" + obj + "methodName:hasFeatureparamTypes:" + clsArr + ", params:" + objArr);
            return null;
        }
    }

    public static Object r(String str, String str2, Class[] clsArr, Object[] objArr) {
        try {
            Method declaredMethod = Class.forName(str).getDeclaredMethod(str2, clsArr);
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke(null, objArr);
        } catch (Exception e) {
            s58.w("AcIntercept.Reflect", "invokeStaticMethod1 exception " + e.getMessage() + ",clzName:" + str + "methodName:" + str2 + "paramTypes:" + clsArr + ", params:" + objArr);
            return null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:73:0x0122 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String u(java.lang.String r14) {
        /*
        // Method dump skipped, instructions count: 315
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gq1.u(java.lang.String):java.lang.String");
    }

    public static String w(Context context, con con) {
        String str;
        ix2 h = h(con);
        if (h == null) {
            AtomicBoolean atomicBoolean = gzb.f4865a;
            m0c.f("LocationUtils", new dzb(0));
        } else if (!gzb.f4865a.get()) {
            m0c.f("LocationUtils", new rj4(1));
        } else {
            boolean z = gzb.f;
            gho gho = gzb.b;
            gho.f4592a = z;
            tdj tdj = new tdj();
            q0c q0c = new q0c();
            ArrayList<w7b<T, R>> arrayList = tdj.f10303a;
            arrayList.add(q0c);
            arrayList.add(new vfb(context));
            arrayList.add(new sz9(context));
            arrayList.add(new n2c(context));
            arrayList.add(new om5(gho));
            arrayList.add(new ksl(context, gho));
            arrayList.add(new tcb());
            tdj.b = new jni(context, gho);
            if (arrayList.size() <= 0) {
                tdj.a<T, R> aVar = tdj.b;
                if (aVar != 0) {
                    str = aVar.a(h);
                } else {
                    str = null;
                }
            } else {
                str = ((w7b) arrayList.get(0)).a(new tdj.b(arrayList, 1, h));
            }
            if (gzb.g) {
                m0c.c("LocationUtils", "getAdressInfoByAddress, currentAdress: " + str);
            }
            if (str != null) {
                return str;
            }
        }
        return "";
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:47:? */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:42:0x0069 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:18:0x0053 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.io.BufferedReader] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x007b A[Catch: IOException -> 0x0077, TryCatch #2 {IOException -> 0x0077, blocks: (B:33:0x0073, B:37:0x007b, B:39:0x0080), top: B:45:0x0073 }] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0080 A[Catch: IOException -> 0x0077, TRY_LEAVE, TryCatch #2 {IOException -> 0x0077, blocks: (B:33:0x0073, B:37:0x007b, B:39:0x0080), top: B:45:0x0073 }] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0073 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String y(android.content.Context r6, java.lang.String r7) {
        /*
            java.lang.String r0 = "readTextFileFromResourceAssets "
            java.lang.String r1 = "ShaderHelper"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r3 = 0
            android.content.res.AssetManager r6 = r6.getAssets()     // Catch: IOException -> 0x0066, all -> 0x0060
            java.io.InputStream r6 = r6.open(r7)     // Catch: IOException -> 0x0066, all -> 0x0060
            java.io.InputStreamReader r7 = new java.io.InputStreamReader     // Catch: IOException -> 0x005e, all -> 0x005a
            java.nio.charset.Charset r4 = java.nio.charset.StandardCharsets.UTF_8     // Catch: IOException -> 0x005e, all -> 0x005a
            r7.<init>(r6, r4)     // Catch: IOException -> 0x005e, all -> 0x005a
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: IOException -> 0x0058, all -> 0x0055
            r4.<init>(r7)     // Catch: IOException -> 0x0058, all -> 0x0055
        L_0x001e:
            java.lang.String r5 = r4.readLine()     // Catch: IOException -> 0x0069, all -> 0x0053
            if (r5 == 0) goto L_0x002d
            r2.append(r5)     // Catch: IOException -> 0x0069, all -> 0x0053
            r5 = 10
            r2.append(r5)     // Catch: IOException -> 0x0069, all -> 0x0053
            goto L_0x001e
        L_0x002d:
            if (r6 == 0) goto L_0x0032
            r6.close()     // Catch: IOException -> 0x0069, all -> 0x0053
        L_0x0032:
            if (r6 == 0) goto L_0x0037
            r6.close()     // Catch: IOException -> 0x003e
        L_0x0037:
            r7.close()     // Catch: IOException -> 0x003e
            r4.close()     // Catch: IOException -> 0x003e
            goto L_0x004e
        L_0x003e:
            r6 = move-exception
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r0)
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            com.oplus.aiunit.vision.kg8.o(r1, r6, r3)
        L_0x004e:
            java.lang.String r6 = r2.toString()
            return r6
        L_0x0053:
            r2 = move-exception
            goto L_0x0071
        L_0x0055:
            r2 = move-exception
            r4 = r3
            goto L_0x0071
        L_0x0058:
            r4 = r3
            goto L_0x0069
        L_0x005a:
            r7 = move-exception
            r2 = r7
            r7 = r3
            goto L_0x0064
        L_0x005e:
            r7 = r3
            goto L_0x0068
        L_0x0060:
            r6 = move-exception
            r2 = r6
            r6 = r3
            r7 = r6
        L_0x0064:
            r4 = r7
            goto L_0x0071
        L_0x0066:
            r6 = r3
            r7 = r6
        L_0x0068:
            r4 = r7
        L_0x0069:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException     // Catch: all -> 0x0053
            java.lang.String r5 = "can't  readTextFileFromResourceAssets "
            r2.<init>(r5)     // Catch: all -> 0x0053
            throw r2     // Catch: all -> 0x0053
        L_0x0071:
            if (r6 == 0) goto L_0x0079
            r6.close()     // Catch: IOException -> 0x0077
            goto L_0x0079
        L_0x0077:
            r6 = move-exception
            goto L_0x0084
        L_0x0079:
            if (r7 == 0) goto L_0x007e
            r7.close()     // Catch: IOException -> 0x0077
        L_0x007e:
            if (r4 == 0) goto L_0x0093
            r4.close()     // Catch: IOException -> 0x0077
            goto L_0x0093
        L_0x0084:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r0)
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            com.oplus.aiunit.vision.kg8.o(r1, r6, r3)
        L_0x0093:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gq1.y(android.content.Context, java.lang.String):java.lang.String");
    }

    public ee6 j() {
        return null;
    }

    public RectF l() {
        return new RectF();
    }

    public boolean n(int i, int i2, Intent intent) {
        return false;
    }

    public void o(EditorActivity editorActivity, Intent intent) {
        Intrinsics.checkNotNullParameter(editorActivity, "activity");
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
    }

    public boolean s() {
        return this instanceof ru7;
    }

    public boolean t() {
        return !(this instanceof e5j);
    }

    public Intent x(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        return intent;
    }

    public void v() {
    }

    public void z() {
    }
}
