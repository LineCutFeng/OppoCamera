package com.oplus.aiunit.vision;

import com.oplus.gallery.questionnaire.data.remote.BuildHeader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseUploadRequest.kt */
/* loaded from: classes11.dex */
public abstract class by1 {

    /* renamed from: a  reason: collision with root package name */
    public final long f2581a;

    public by1(long j) {
        this.f2581a = j;
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x00cd  */
    /* JADX WARNING: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static kotlin.Pair a(java.lang.String r8, byte[] r9) {
        /*
            java.lang.String r0 = "body"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r9, r0)
            java.lang.String r0 = "aesKey"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r8, r0)
            java.lang.String r0 = "$this$makeSecretKey"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r8, r0)
            int r0 = r8.length()
            r1 = 16
            r2 = 0
            if (r0 > r1) goto L_0x002f
            r0 = r2
        L_0x0019:
            if (r0 >= r1) goto L_0x002f
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r8)
            r8 = 61
            r3.append(r8)
            java.lang.String r8 = r3.toString()
            int r0 = r0 + 1
            goto L_0x0019
        L_0x002f:
            java.lang.String r0 = "$this$getAESWithCBCPKCS5Padding"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r9, r0)
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r8, r0)
            java.lang.String r3 = "$this$getAES"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r9, r3)
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r8, r0)
            java.lang.String r0 = "transformation"
            java.lang.String r3 = "AES/CBC/PKCS5Padding"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r3, r0)
            int r0 = r8.length()
            r4 = 1
            if (r0 != 0) goto L_0x0051
            r0 = r4
            goto L_0x0052
        L_0x0051:
            r0 = r2
        L_0x0052:
            java.lang.String r5 = ""
            if (r0 != 0) goto L_0x00c3
            int r0 = r9.length
            if (r0 != 0) goto L_0x005b
            r0 = r4
            goto L_0x005c
        L_0x005b:
            r0 = r2
        L_0x005c:
            if (r0 == 0) goto L_0x005f
            goto L_0x00c3
        L_0x005f:
            javax.crypto.Cipher r0 = javax.crypto.Cipher.getInstance(r3)     // Catch: Exception -> 0x00a4
            java.nio.charset.Charset r3 = kotlin.text.Charsets.UTF_8     // Catch: Exception -> 0x00a4
            byte[] r8 = r8.getBytes(r3)     // Catch: Exception -> 0x00a4
            java.lang.String r3 = "(this as java.lang.String).getBytes(charset)"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r8, r3)     // Catch: Exception -> 0x00a4
            byte[] r3 = new byte[r1]     // Catch: Exception -> 0x00a4
            r6 = r2
        L_0x0071:
            int r7 = r8.length     // Catch: Exception -> 0x00a4
            if (r6 >= r7) goto L_0x007d
            if (r6 >= r1) goto L_0x007d
            byte r7 = r8[r6]     // Catch: Exception -> 0x00a4
            r3[r6] = r7     // Catch: Exception -> 0x00a4
            int r6 = r6 + 1
            goto L_0x0071
        L_0x007d:
            javax.crypto.spec.SecretKeySpec r8 = new javax.crypto.spec.SecretKeySpec     // Catch: Exception -> 0x00a4
            java.lang.String r6 = "AES"
            r8.<init>(r3, r6)     // Catch: Exception -> 0x00a4
            byte[] r1 = new byte[r1]     // Catch: Exception -> 0x00a4
            java.security.SecureRandom r3 = new java.security.SecureRandom     // Catch: Exception -> 0x00a4
            r3.<init>()     // Catch: Exception -> 0x00a4
            r3.nextBytes(r1)     // Catch: Exception -> 0x00a4
            javax.crypto.spec.IvParameterSpec r3 = new javax.crypto.spec.IvParameterSpec     // Catch: Exception -> 0x00a4
            r3.<init>(r1)     // Catch: Exception -> 0x00a4
            r0.init(r4, r8, r3)     // Catch: Exception -> 0x00a4
            byte[] r8 = r0.doFinal(r9)     // Catch: Exception -> 0x00a4
            kotlin.Pair r9 = new kotlin.Pair     // Catch: Exception -> 0x00a4
            java.lang.String r0 = com.oplus.aiunit.vision.w90.d(r1)     // Catch: Exception -> 0x00a4
            r9.<init>(r8, r0)     // Catch: Exception -> 0x00a4
            goto L_0x00ca
        L_0x00a4:
            r8 = move-exception
            com.oplus.aiunit.vision.i0c r9 = com.oplus.aiunit.vision.tmm.f10424a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "getAES， "
            r0.<init>(r1)
            java.lang.String r8 = com.oplus.aiunit.vision.tmm.b(r8)
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            r0 = 12
            java.lang.String r1 = "TrackExt"
            r3 = 0
            com.oplus.aiunit.vision.i0c.d(r9, r1, r8, r3, r0)
            r9 = r3
            goto L_0x00ca
        L_0x00c3:
            kotlin.Pair r9 = new kotlin.Pair
            byte[] r8 = new byte[r2]
            r9.<init>(r8, r5)
        L_0x00ca:
            if (r9 == 0) goto L_0x00cd
            goto L_0x00d4
        L_0x00cd:
            kotlin.Pair r9 = new kotlin.Pair
            byte[] r8 = new byte[r2]
            r9.<init>(r8, r5)
        L_0x00d4:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.by1.a(java.lang.String, byte[]):kotlin.Pair");
    }

    public static String b(HashMap hashMap) {
        Intrinsics.checkParameterIsNotNull(hashMap, "paramMap");
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList(hashMap.keySet());
        Collections.sort(arrayList);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            sb.append(str);
            sb.append("=");
            sb.append((String) hashMap.get(str));
            sb.append(BuildHeader.CONNECT_CHAR);
        }
        String sb2 = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(sb2, "builder.toString()");
        int length = sb.length() - 1;
        if (sb2 != null) {
            String substring = sb2.substring(0, length);
            Intrinsics.checkExpressionValueIsNotNull(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }
}
