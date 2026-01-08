package com.oplus.aiunit.vision;

import android.content.Context;
import java.util.HashMap;

/* compiled from: UCHeaderHelperV1.java */
/* loaded from: classes4.dex */
public final class p2n {

    /* renamed from: a  reason: collision with root package name */
    public static final String f8325a = bse.d("P%Cmq");

    /* JADX WARNING: Can't wrap try/catch for region: R(24:2|(1:4)(4:96|5|(1:7)(2:8|(1:10)(2:11|(1:13)(2:14|(1:16)(2:17|(1:19)(2:20|(1:22)(2:23|(1:25)(2:26|(1:28)(3:29|(1:31)|34))))))))|35)|36|(1:38)(4:94|39|(2:41|(1:43)(1:44))|48)|49|(2:90|50)|(2:52|(19:54|(1:56)|98|57|63|(1:65)|66|(1:68)(2:69|(1:71)(1:72))|73|92|74|77|100|78|88|79|(2:81|82)|85|86))|62|63|(0)|66|(0)(0)|73|92|74|77|100|78|88|79|(0)|85|86|(1:(1:91))) */
    /* JADX WARNING: Can't wrap try/catch for region: R(25:2|(1:4)(4:96|5|(1:7)(2:8|(1:10)(2:11|(1:13)(2:14|(1:16)(2:17|(1:19)(2:20|(1:22)(2:23|(1:25)(2:26|(1:28)(3:29|(1:31)|34))))))))|35)|36|(1:38)(4:94|39|(2:41|(1:43)(1:44))|48)|49|90|50|(2:52|(19:54|(1:56)|98|57|63|(1:65)|66|(1:68)(2:69|(1:71)(1:72))|73|92|74|77|100|78|88|79|(2:81|82)|85|86))|62|63|(0)|66|(0)(0)|73|92|74|77|100|78|88|79|(0)|85|86|(1:(1:91))) */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00c9, code lost:
        if (r3.equalsIgnoreCase("unknown") == false) goto L_0x00d5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x0235, code lost:
        r13 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x0236, code lost:
        com.oplus.aiunit.vision.jn3.a("UCHeaderHelperV1", r13.toString());
        r13 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x0280, code lost:
        r12 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x0281, code lost:
        com.oplus.aiunit.vision.jn3.a("Base64Helper", r12.toString());
     */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0151  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x01b8  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x01bf  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x026f A[Catch: Exception -> 0x0280, TRY_LEAVE, TryCatch #0 {Exception -> 0x0280, blocks: (B:79:0x0269, B:81:0x026f), top: B:88:0x0269, outer: #6 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.HashMap a(android.content.Context r12, com.oplus.aiunit.vision.q4a r13) {
        /*
        // Method dump skipped, instructions count: 656
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.p2n.a(android.content.Context, com.oplus.aiunit.vision.q4a):java.util.HashMap");
    }

    public static synchronized HashMap b(Context context, q4a q4a) {
        HashMap hashMap;
        synchronized (p2n.class) {
            if (q4a == null) {
                q4a = new yu1();
            }
            hashMap = new HashMap();
            hashMap.putAll(a(context, q4a));
            hashMap.put("X-Client-Device", q4a.userDeviceID());
            hashMap.put("X-Client-Registerid", q4a.pushId());
            hashMap.put("Ext-Instant-Version", String.valueOf(q4a.instantVerson()));
            hashMap.put("Ext-App", q4a.extApp());
        }
        return hashMap;
    }
}
