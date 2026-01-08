package com.oplus.camera.groupphoto.aigcface;

import android.graphics.Bitmap;
import android.util.Log;
import com.oplus.aiunit.vision.gq;
import com.oplus.camera.groupphoto.aigcface.a;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes7.dex */
public final class AIGCFaceGalleryJavaAPI {

    /* renamed from: a  reason: collision with root package name */
    public final AIGCFaceJNI f13231a = new AIGCFaceJNI();

    /* loaded from: classes7.dex */
    public enum State {
        IDEL,
        RUNNING,
        FAILED,
        COMPLETE,
        CANCELED
    }

    public AIGCFaceGalleryJavaAPI() {
        State state = State.IDEL;
    }

    public static byte[] a(byte[] bArr) {
        a.b[] bVarArr;
        int i;
        a aVar = new a();
        long currentTimeMillis = System.currentTimeMillis();
        aVar.a(bArr);
        int i2 = aVar.c;
        int i3 = i2 + 120;
        int i4 = 0;
        while (true) {
            int i5 = aVar.d;
            bVarArr = aVar.f;
            if (i4 >= i5) {
                break;
            }
            a.C0616a[] aVarArr = aVar.e;
            a.C0616a aVar2 = aVarArr[i4];
            int i6 = aVar2.i * aVar2.g * aVar2.h;
            byte[] bArr2 = new byte[i6];
            int i7 = 0;
            while (true) {
                i = i6 / 4;
                if (i7 < i) {
                    int i8 = i7 * 4;
                    int i9 = i8 + 2;
                    bArr2[i8] = bArr[i9 + i2];
                    int i10 = i8 + 1;
                    bArr2[i10] = bArr[i10 + i2];
                    bArr2[i9] = bArr[i8 + i2];
                    int i11 = i8 + 3;
                    bArr2[i11] = bArr[i11 + i2];
                    i7++;
                }
            }
            ByteBuffer wrap = ByteBuffer.wrap(bArr2, 0, i6);
            wrap.order(ByteOrder.LITTLE_ENDIAN);
            int[] iArr = new int[i];
            wrap.asIntBuffer().get(iArr);
            a.C0616a aVar3 = aVarArr[i4];
            int i12 = aVar3.g;
            Bitmap createBitmap = Bitmap.createBitmap(iArr, 0, i12, i12, aVar3.h, Bitmap.Config.ARGB_8888);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            createBitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
            bVarArr[i4].f13234a = byteArrayOutputStream.toByteArray();
            int length = i3 + bVarArr[i4].f13234a.length;
            byteArrayOutputStream.close();
            a.C0616a aVar4 = aVarArr[i4];
            int i13 = (aVar4.i * aVar4.g * aVar4.h) + i2;
            a.b bVar = bVarArr[i4];
            byte[] bArr3 = new byte[65536];
            bVar.b = bArr3;
            System.arraycopy(bArr, i13, bArr3, 0, 65536);
            i2 = i13 + 65536;
            i3 = length + 65536;
            i4++;
        }
        byte[] bArr4 = new byte[i3];
        aVar.b(bArr4);
        ByteBuffer wrap2 = ByteBuffer.wrap(bArr4);
        aVar.g = wrap2;
        wrap2.order(ByteOrder.LITTLE_ENDIAN);
        aVar.g.position(aVar.c);
        for (int i14 = 0; i14 < 30; i14++) {
            aVar.g.putInt(bVarArr[i14].f13234a.length);
        }
        int i15 = aVar.c + 120;
        for (int i16 = 0; i16 < aVar.d; i16++) {
            byte[] bArr5 = bVarArr[i16].f13234a;
            System.arraycopy(bArr5, 0, bArr4, i15, bArr5.length);
            a.b bVar2 = bVarArr[i16];
            int length2 = i15 + bVar2.f13234a.length;
            byte[] bArr6 = bVar2.b;
            System.arraycopy(bArr6, 0, bArr4, length2, bArr6.length);
            i15 = length2 + bVarArr[i16].b.length;
        }
        StringBuilder a2 = gq.a("<compressRes> costs: ", System.currentTimeMillis() - currentTimeMillis, " ms, size: ");
        a2.append(bArr4.length);
        a2.append(" byte");
        Log.d("aigcface", a2.toString());
        return bArr4;
    }

    public static String b(String str) {
        int i;
        if (str == null) {
            Log.e("aigcface", "<computeMD5> dstPath is null, return empty string!");
            return "";
        }
        MessageDigest instance = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            byte[] bArr = new byte[8192];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                instance.update(bArr, 0, read);
            }
            byte[] digest = instance.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                sb.append(Integer.toString((b & 255) + 256, 16).substring(1));
            }
            String sb2 = sb.toString();
            fileInputStream.close();
            return sb2;
        } catch (IOException e) {
            Log.e("aigcface", "computeMD5 error e=" + e);
            return "";
        }
    }

    public final byte[] c(byte[] bArr) {
        AIGCFaceJNI aIGCFaceJNI = this.f13231a;
        int resLength = aIGCFaceJNI.getResLength();
        byte[] bArr2 = new byte[resLength];
        aIGCFaceJNI.getRes(bArr2);
        a aVar = new a();
        if (bArr == null || bArr.length == 0) {
            return bArr2;
        }
        a aVar2 = new a();
        aVar2.a(bArr2);
        byte[] bArr3 = new byte[(bArr.length + resLength) - aVar2.c];
        int i = 0;
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        aVar.a(bArr3);
        int i2 = aVar2.c;
        System.arraycopy(bArr2, i2, bArr3, bArr.length, resLength - i2);
        while (true) {
            int i3 = aVar2.d;
            if (i < i3) {
                int i4 = aVar.d;
                a.C0616a[] aVarArr = aVar.e;
                a.C0616a aVar3 = aVarArr[i4 + i];
                a.C0616a aVar4 = aVar2.e[i];
                aVar3.f13233a = aVar4.f13233a;
                aVarArr[i4 + i].b = aVar4.b;
                aVarArr[i4 + i].c = aVar4.c;
                aVarArr[i4 + i].d = aVar4.d;
                aVarArr[i4 + i].e = aVar4.e;
                aVarArr[i4 + i].f = aVar4.f;
                aVarArr[i4 + i].g = aVar4.g;
                aVarArr[i4 + i].h = aVar4.h;
                aVarArr[i4 + i].i = aVar4.i;
                aVarArr[i4 + i].j = aVar4.j;
                aVarArr[i4 + i].k = aVar4.k;
                i++;
            } else {
                aVar.d += i3;
                aVar.b(bArr3);
                return bArr3;
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0071  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00e0 A[LOOP:0: B:22:0x007c->B:38:0x00e0, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00e3  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00c9 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int d(java.lang.String r13) {
        /*
            r12 = this;
            java.io.File r0 = new java.io.File
            java.lang.String r1 = "/odm/etc/camera/aigc/libs"
            r0.<init>(r1)
            boolean r1 = r0.exists()
            r2 = -2
            java.lang.String r3 = "aigcface"
            if (r1 != 0) goto L_0x0016
            java.lang.String r12 = "<openLib> /odm/etc/camera/aigc/libs doesn't exist"
            android.util.Log.e(r3, r12)
            return r2
        L_0x0016:
            java.lang.String r1 = "/odm/etc/camera/aigc/libs/libOPAlgoCamAIGCFace.so"
            java.lang.String r1 = b(r1)     // Catch: IOException | NoSuchAlgorithmException -> 0x00ef
            boolean r4 = com.oplus.aiunit.vision.j5i.a(r13)
            if (r4 != 0) goto L_0x0039
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r0 = "<openLib> "
            r12.<init>(r0)
            r12.append(r13)
            java.lang.String r13 = " doesn't exist"
            r12.append(r13)
            java.lang.String r12 = r12.toString()
            android.util.Log.e(r3, r12)
            return r2
        L_0x0039:
            java.io.File r4 = new java.io.File
            java.lang.String r5 = "/libOPAlgoCamAIGCFace.so"
            java.lang.String r6 = com.oplus.aiunit.vision.eq.a(r13, r5)
            r4.<init>(r6)
            boolean r4 = r4.exists()
            r6 = 1
            r7 = 0
            if (r4 == 0) goto L_0x006e
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: IOException | NoSuchAlgorithmException -> 0x0068
            r4.<init>()     // Catch: IOException | NoSuchAlgorithmException -> 0x0068
            r4.append(r13)     // Catch: IOException | NoSuchAlgorithmException -> 0x0068
            r4.append(r5)     // Catch: IOException | NoSuchAlgorithmException -> 0x0068
            java.lang.String r4 = r4.toString()     // Catch: IOException | NoSuchAlgorithmException -> 0x0068
            java.lang.String r4 = b(r4)     // Catch: IOException | NoSuchAlgorithmException -> 0x0068
            boolean r1 = r1.equals(r4)
            if (r1 != 0) goto L_0x0066
            goto L_0x006e
        L_0x0066:
            r1 = r7
            goto L_0x006f
        L_0x0068:
            java.lang.String r12 = "<openLib> computeMD5 error! return -2"
            android.util.Log.e(r3, r12)
            return r2
        L_0x006e:
            r1 = r6
        L_0x006f:
            if (r1 == 0) goto L_0x00e3
            java.lang.String r1 = "<openLib> copy library"
            android.util.Log.d(r3, r1)
            java.io.File[] r0 = r0.listFiles()
            int r1 = r0.length
            r4 = r7
        L_0x007c:
            if (r4 >= r1) goto L_0x00e4
            r8 = r0[r4]
            java.lang.String r8 = r8.getName()
            java.lang.String r9 = "/odm/etc/camera/aigc/libs/"
            java.lang.String r9 = com.oplus.aiunit.vision.lda.b(r9, r8)
            java.lang.String r10 = "/"
            java.lang.String r8 = com.oplus.aiunit.vision.fq.a(r13, r10, r8)
            if (r9 == 0) goto L_0x00c1
            if (r8 != 0) goto L_0x0095
            goto L_0x00c1
        L_0x0095:
            java.io.File r10 = new java.io.File
            r10.<init>(r8)
            boolean r8 = r10.exists()
            if (r8 == 0) goto L_0x00a3
            r10.delete()
        L_0x00a3:
            java.io.File r8 = new java.io.File
            r8.<init>(r9)
            java.nio.file.Path r8 = r8.toPath()     // Catch: IOException -> 0x00b7
            java.nio.file.Path r10 = r10.toPath()     // Catch: IOException -> 0x00b7
            java.nio.file.CopyOption[] r11 = new java.nio.file.CopyOption[r7]     // Catch: IOException -> 0x00b7
            java.nio.file.Files.copy(r8, r10, r11)     // Catch: IOException -> 0x00b7
            r8 = r7
            goto L_0x00c7
        L_0x00b7:
            java.lang.String r8 = "aigcface copy error: "
            java.lang.String r8 = r8.concat(r9)
            android.util.Log.e(r3, r8)
            goto L_0x00c6
        L_0x00c1:
            java.lang.String r8 = "<copyLib> src or dst is null, return -1"
            android.util.Log.e(r3, r8)
        L_0x00c6:
            r8 = -1
        L_0x00c7:
            if (r8 == 0) goto L_0x00e0
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r0 = "<openLib> copy"
            r12.<init>(r0)
            r12.append(r13)
            java.lang.String r13 = " file failed"
            r12.append(r13)
            java.lang.String r12 = r12.toString()
            android.util.Log.e(r3, r12)
            return r2
        L_0x00e0:
            int r4 = r4 + 1
            goto L_0x007c
        L_0x00e3:
            r6 = r7
        L_0x00e4:
            java.lang.String r13 = com.oplus.aiunit.vision.eq.a(r13, r5)
            com.oplus.camera.groupphoto.aigcface.AIGCFaceJNI r12 = r12.f13231a
            int r12 = r12.openLib(r13, r6)
            return r12
        L_0x00ef:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.camera.groupphoto.aigcface.AIGCFaceGalleryJavaAPI.d(java.lang.String):int");
    }
}
