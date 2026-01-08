package com.oplus.aiunit.vision;

import android.util.Base64;
import java.util.Collection;
import org.json.JSONObject;

/* compiled from: DigitalEnvelopeUtil.java */
/* loaded from: classes.dex */
public final class nj5 {
    public static mb3 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        return new mb3(Base64.decode(jSONObject.getString("cipher"), 2), Base64.decode(jSONObject.getString("iv"), 2));
    }

    public static tnl b(int i, Object obj) {
        m3l m3l;
        if (i == 0) {
            if (obj instanceof Collection) {
                m3l = new m3l((Collection) obj);
            } else if (obj instanceof long[]) {
                m3l = new m3l((long[]) obj);
            } else {
                kg8.o("TaskFactory", "createTask TYPE_MEDIA_STORE_CHANGE error", null);
                return null;
            }
            return m3l;
        } else if (i == 1) {
            return new k0b();
        } else {
            if (i == 2 || i == 3) {
                return new mc8(i);
            }
            return null;
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:98:0x0054 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:18:0x0046 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:45:0x00bb */
    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: java.security.MessageDigest */
    /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: java.security.MessageDigest */
    /* JADX DEBUG: Multi-variable search result rejected for r5v2, resolved type: java.security.MessageDigest */
    /* JADX DEBUG: Multi-variable search result rejected for r5v3, resolved type: java.security.MessageDigest */
    /* JADX DEBUG: Multi-variable search result rejected for r5v4, resolved type: java.security.MessageDigest */
    /* JADX DEBUG: Multi-variable search result rejected for r5v6, resolved type: java.security.MessageDigest */
    /* JADX DEBUG: Multi-variable search result rejected for r5v8, resolved type: java.security.MessageDigest */
    /* JADX DEBUG: Multi-variable search result rejected for r5v10, resolved type: java.security.MessageDigest */
    /* JADX DEBUG: Multi-variable search result rejected for r5v11, resolved type: java.security.MessageDigest */
    /* JADX DEBUG: Multi-variable search result rejected for r5v12, resolved type: java.security.MessageDigest */
    /* JADX DEBUG: Multi-variable search result rejected for r5v13, resolved type: java.security.MessageDigest */
    /* JADX DEBUG: Multi-variable search result rejected for r5v14, resolved type: java.security.MessageDigest */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:102:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00ca  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x00a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x0116 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x0100 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x00bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String c(android.content.Context r10, android.net.Uri r11) {
        /*
        // Method dump skipped, instructions count: 299
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.nj5.c(android.content.Context, android.net.Uri):java.lang.String");
    }

    public static String d(mb3 mb3) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cipher", Base64.encodeToString((byte[]) mb3.f7102a, 2));
        jSONObject.put("iv", Base64.encodeToString((byte[]) mb3.b, 2));
        return jSONObject.toString();
    }
}
