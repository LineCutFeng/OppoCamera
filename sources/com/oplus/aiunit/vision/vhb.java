package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;

/* compiled from: LabelCloudParser.java */
/* loaded from: classes8.dex */
public class vhb extends en {
    @Override // com.oplus.aiunit.vision.en
    public String b(Context context, String[] strArr) {
        String b = super.b(context, strArr);
        if (!TextUtils.isEmpty(b)) {
            return b;
        }
        for (String str : strArr) {
            if (str.endsWith("en_us.dic")) {
                kg8.e(g(), "getDefaultLabelListDicFileName, find default dict :en_us.dic", null);
                return str;
            }
        }
        for (String str2 : strArr) {
            if (str2.endsWith("zh_cn.dic")) {
                kg8.e(g(), "getDefaultLabelListDicFileName, find default dict :zh_cn.dic", null);
                return str2;
            }
        }
        kg8.e(g(), "getDefaultLabelListDicFileName, not find cloud dict!", null);
        return null;
    }

    @Override // com.oplus.aiunit.vision.en
    @NonNull
    public String g() {
        return "LDic_LabelCloudParser";
    }

    @Override // com.oplus.aiunit.vision.en
    public final boolean h() {
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0082  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.oplus.aiunit.vision.bw8<com.oplus.aiunit.vision.akb> n(@androidx.annotation.NonNull android.content.Context r8) {
        /*
            r7 = this;
            com.oplus.aiunit.vision.bw8 r0 = new com.oplus.aiunit.vision.bw8
            r0.<init>()
            boolean r1 = r7.i()
            if (r1 == 0) goto L_0x0028
            com.oplus.aiunit.vision.gi5 r1 = com.oplus.aiunit.vision.gi5.a()
            r1.getClass()
            com.oplus.aiunit.vision.fi5 r2 = new com.oplus.aiunit.vision.fi5
            r3 = 0
            java.lang.Character r3 = java.lang.Character.valueOf(r3)
            r2.<init>(r3)
            r1.f4593a = r2
            java.util.HashMap r1 = com.oplus.aiunit.vision.zhb.d
            r1.clear()
            java.util.concurrent.ConcurrentHashMap r1 = com.oplus.aiunit.vision.zhb.f
            r1.clear()
        L_0x0028:
            java.lang.String r1 = com.oplus.aiunit.vision.uhb.f(r8)
            com.oplus.aiunit.vision.tt7 r2 = new com.oplus.aiunit.vision.tt7
            r2.<init>(r1)
            boolean r3 = r2.p()
            r4 = 0
            if (r3 != 0) goto L_0x004e
            java.lang.String r2 = r7.g()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "getCloudLabelListDic, dict directory don't exist, cloudDictPath is "
            r3.<init>(r5)
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            com.oplus.aiunit.vision.kg8.K(r2, r1, r4)
            goto L_0x0071
        L_0x004e:
            java.io.File r1 = r2.b
            java.lang.String[] r1 = r1.list()
            if (r1 == 0) goto L_0x0068
            int r2 = r1.length
            if (r2 != 0) goto L_0x005a
            goto L_0x0068
        L_0x005a:
            java.lang.String r2 = r7.g()
            java.lang.String r3 = "getCloudLabelListDic, not find cloud dict!"
            com.oplus.aiunit.vision.kg8.e(r2, r3, r4)
            java.lang.String r1 = r7.b(r8, r1)
            goto L_0x0072
        L_0x0068:
            java.lang.String r1 = r7.g()
            java.lang.String r2 = "getCloudLabelListDic, dictNames is null!"
            com.oplus.aiunit.vision.kg8.e(r1, r2, r4)
        L_0x0071:
            r1 = r4
        L_0x0072:
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 == 0) goto L_0x0082
            java.lang.String r7 = r7.g()
            java.lang.String r8 = "load, failed to load dict, cloudDictName is null!"
            com.oplus.aiunit.vision.kg8.K(r7, r8, r4)
            return r4
        L_0x0082:
            java.lang.String r2 = com.oplus.aiunit.vision.uhb.f(r8)
            java.util.Locale r3 = com.oplus.aiunit.vision.xxb.a(r8)
            java.lang.String r3 = com.oplus.aiunit.vision.en.e(r3)
            java.util.HashMap r3 = r7.c(r8, r3)
            com.oplus.aiunit.vision.tt7 r4 = new com.oplus.aiunit.vision.tt7
            java.lang.String r5 = "label_relationship_map.dic"
            r4.<init>(r2, r5)
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: Exception -> 0x00b1
            java.io.File r4 = r4.b     // Catch: Exception -> 0x00b1
            r5.<init>(r4)     // Catch: Exception -> 0x00b1
            r7.k(r8, r5, r0, r3)     // Catch: all -> 0x00a7
            r5.close()     // Catch: Exception -> 0x00b1
            goto L_0x00bb
        L_0x00a7:
            r4 = move-exception
            r5.close()     // Catch: all -> 0x00ac
            goto L_0x00b0
        L_0x00ac:
            r5 = move-exception
            r4.addSuppressed(r5)     // Catch: Exception -> 0x00b1
        L_0x00b0:
            throw r4     // Catch: Exception -> 0x00b1
        L_0x00b1:
            r4 = move-exception
            java.lang.String r5 = r7.g()
            java.lang.String r6 = "load mapFile err:"
            com.oplus.aiunit.vision.kg8.o(r5, r6, r4)
        L_0x00bb:
            com.oplus.aiunit.vision.tt7 r4 = new com.oplus.aiunit.vision.tt7
            r4.<init>(r2, r1)
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: Exception -> 0x00d8
            java.io.File r2 = r4.b     // Catch: Exception -> 0x00d8
            r1.<init>(r2)     // Catch: Exception -> 0x00d8
            r7.k(r8, r1, r0, r3)     // Catch: all -> 0x00ce
            r1.close()     // Catch: Exception -> 0x00d8
            goto L_0x00e2
        L_0x00ce:
            r8 = move-exception
            r1.close()     // Catch: all -> 0x00d3
            goto L_0x00d7
        L_0x00d3:
            r1 = move-exception
            r8.addSuppressed(r1)     // Catch: Exception -> 0x00d8
        L_0x00d7:
            throw r8     // Catch: Exception -> 0x00d8
        L_0x00d8:
            r8 = move-exception
            java.lang.String r7 = r7.g()
            java.lang.String r1 = "load cloudDictFile err:"
            com.oplus.aiunit.vision.kg8.o(r7, r1, r8)
        L_0x00e2:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vhb.n(android.content.Context):com.oplus.aiunit.vision.bw8");
    }
}
