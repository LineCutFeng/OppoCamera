package com.oplus.gallery.photoeditor.editingvvm.repair;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.r0m;

/* compiled from: AiRepairEditor.java */
/* loaded from: classes10.dex */
public final class a implements r0m.b<byte[]> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Bitmap f15006a;
    public final /* synthetic */ c b;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public a(c cVar, Bitmap bitmap) {
        this.b = cVar;
        this.f15006a = bitmap;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:17:0x005a */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARNING: Unknown variable types count: 2 */
    @Override // com.oplus.aiunit.vision.r0m.b
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final byte[] a(com.oplus.aiunit.vision.r0m.c r11) {
        /*
            r10 = this;
            com.oplus.gallery.photoeditor.editingvvm.repair.c r0 = r10.b
            r0.getClass()
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            com.oplus.aiunit.vision.u80 r1 = new com.oplus.aiunit.vision.u80
            r1.<init>(r0)
            r11.a(r1)
            android.graphics.Bitmap r10 = r10.f15006a
            java.lang.String r11 = "SupportUtil"
            r0 = 0
            if (r10 != 0) goto L_0x001e
            java.lang.String r10 = "compressBitmap. bitmap is null."
            com.oplus.aiunit.vision.kg8.o(r11, r10, r0)
            goto L_0x0079
        L_0x001e:
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: Exception -> 0x005c, all -> 0x005a
            r1.<init>()     // Catch: Exception -> 0x005c, all -> 0x005a
            android.graphics.Bitmap$CompressFormat r2 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch: Exception -> 0x0058, all -> 0x0055
            r3 = 100
            r10.compress(r2, r3, r1)     // Catch: Exception -> 0x0058, all -> 0x0055
            byte[] r2 = r1.toByteArray()     // Catch: Exception -> 0x0058, all -> 0x0055
            int r2 = r2.length     // Catch: Exception -> 0x0058, all -> 0x0055
            r4 = -1
        L_0x0030:
            long r5 = (long) r2     // Catch: Exception -> 0x0058, all -> 0x0055
            r7 = 4194304(0x400000, double:2.0722615E-317)
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 <= 0) goto L_0x004f
            if (r2 == r4) goto L_0x004f
            if (r3 <= 0) goto L_0x004f
            r1.reset()     // Catch: Exception -> 0x0058, all -> 0x0055
            int r3 = r3 + -10
            android.graphics.Bitmap$CompressFormat r4 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch: Exception -> 0x0058, all -> 0x0055
            r10.compress(r4, r3, r1)     // Catch: Exception -> 0x0058, all -> 0x0055
            byte[] r4 = r1.toByteArray()     // Catch: Exception -> 0x0058, all -> 0x0055
            int r4 = r4.length     // Catch: Exception -> 0x0058, all -> 0x0055
            r9 = r4
            r4 = r2
            r2 = r9
            goto L_0x0030
        L_0x004f:
            byte[] r11 = r1.toByteArray()     // Catch: Exception -> 0x0058, all -> 0x0055
            r0 = r11
            goto L_0x0073
        L_0x0055:
            r11 = move-exception
            r0 = r1
            goto L_0x007a
        L_0x0058:
            r2 = move-exception
            goto L_0x005f
        L_0x005a:
            r11 = move-exception
            goto L_0x007a
        L_0x005c:
            r1 = move-exception
            r2 = r1
            r1 = r0
        L_0x005f:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: all -> 0x0055
            r3.<init>()     // Catch: all -> 0x0055
            java.lang.String r4 = "compressBitmap Exception = "
            r3.append(r4)     // Catch: all -> 0x0055
            r3.append(r2)     // Catch: all -> 0x0055
            java.lang.String r2 = r3.toString()     // Catch: all -> 0x0055
            com.oplus.aiunit.vision.kg8.o(r11, r2, r0)     // Catch: all -> 0x0055
        L_0x0073:
            r10.recycle()
            com.oplus.aiunit.vision.yfa.a(r1)
        L_0x0079:
            return r0
        L_0x007a:
            r10.recycle()
            com.oplus.aiunit.vision.yfa.a(r0)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.repair.a.a(com.oplus.aiunit.vision.r0m$c):java.lang.Object");
    }
}
