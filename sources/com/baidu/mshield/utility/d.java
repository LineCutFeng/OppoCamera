package com.baidu.mshield.utility;

import android.accounts.NetworkErrorException;
import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.ac.F;
import com.baidu.mshield.b.a.c;
import com.baidu.mshield.b.e.a;
import com.baidu.mshield.b.f.e;
import com.baidu.mshield.core.b;
import com.oplus.aiunit.vision.ydo;
import com.platform.usercenter.network.header.UCHeaderHelperV2;
import com.videoeditor.requestconverter.utils.TextUtil;
import java.net.URLEncoder;
import java.util.Date;
import java.util.HashMap;
import org.json.JSONObject;

/* compiled from: EncryptConnUtil.java */
/* loaded from: classes.dex */
public class d {
    public static String a(Context context, String str, boolean z, boolean z2) {
        return a(context, str, "", z, z2, true, null);
    }

    public static byte[] b(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null) {
            return null;
        }
        return c(bArr, bArr2);
    }

    public static byte[] c(byte[] bArr, byte[] bArr2) {
        byte[] a2 = a(bArr2);
        byte[] bArr3 = new byte[bArr.length];
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < bArr.length; i3++) {
            i = (i + 1) & 255;
            byte b = a2[i];
            i2 = ((b & 255) + i2) & 255;
            a2[i] = a2[i2];
            a2[i2] = b;
            byte b2 = (byte) (a2[((a2[i] & 255) + (b & 255)) & 255] ^ bArr[i3]);
            bArr3[i3] = b2;
            bArr3[i3] = (byte) (b2 ^ 42);
        }
        return bArr3;
    }

    public static String a(Context context, String str, String str2, boolean z, boolean z2) {
        return a(context, str, str2, z, z2, false, "");
    }

    public static String a(Context context, String str, String str2, boolean z, boolean z2, String str3) {
        return a(context, str, str2, z, z2, false, str3);
    }

    public static String a(Context context, String str, String str2, boolean z, boolean z2, boolean z3, String str3) {
        byte[] bArr;
        String a2;
        String str4 = "";
        if (!a.d(context)) {
            return str4;
        }
        String[] i = a.i(context);
        String str5 = i[0];
        String str6 = i[1];
        String valueOf = String.valueOf(new Date().getTime() / 1000);
        String a3 = e.a(str5 + valueOf + str6);
        byte[] a4 = b.a();
        com.baidu.mshield.b.c.a.b("after get aesKey:".concat(new String(a4)));
        com.baidu.mshield.b.c.a.b("after get aesKey:base64:" + Base64.encode(a4, 0));
        if (!TextUtils.isEmpty(str2)) {
            byte[] a5 = c.a(str2.getBytes());
            com.baidu.mshield.b.c.a.b("afterGzipPostBody,length=" + a5.length);
            bArr = F.getInstance().ae(a5, a4);
        } else {
            bArr = str4.getBytes();
        }
        com.baidu.mshield.b.c.a.b("afterEncryptPostBody length=" + bArr.length + "," + new String(bArr));
        byte[] bytes = e.a(c.b(context)).getBytes();
        com.baidu.mshield.b.c.a.b("afterLoadRc4Key:".concat(new String(bytes)));
        byte[] re = F.getInstance().re(a4, bytes);
        com.baidu.mshield.b.c.a.b("after ar:sKey length=" + re.length);
        String encodeToString = Base64.encodeToString(re, 0);
        com.baidu.mshield.b.c.a.b("after Base64:sKey=" + encodeToString);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("/250/");
        sb.append(str5);
        ydo.a(sb, "/", valueOf, "/", a3);
        if (!TextUtils.isEmpty(encodeToString)) {
            sb.append("?skey=");
            sb.append(URLEncoder.encode(encodeToString, UCHeaderHelperV2.UTF_8));
        }
        com.baidu.mshield.b.c.a.b(sb.toString());
        try {
            if (z3) {
                a2 = new com.baidu.mshield.b.d.b(context, null).a(sb.toString());
            } else {
                a2 = new com.baidu.mshield.b.d.b(context, null).a(sb.toString(), bArr);
            }
            str4 = a2;
        } catch (Throwable th) {
            a.a(th);
        }
        com.baidu.mshield.b.c.a.b("r:" + str4);
        if (z && TextUtils.isEmpty(str4)) {
            a(context);
            throw new NetworkErrorException("response is empty");
        } else if (!z2) {
            return str4;
        } else {
            JSONObject jSONObject = new JSONObject(str4);
            String optString = jSONObject.optString("skey");
            com.baidu.mshield.b.c.a.b("base sKey from server:" + optString);
            byte[] decode = Base64.decode(optString, 0);
            com.baidu.mshield.b.c.a.b("after Base64 decode:server aeskey size=" + decode.length);
            byte[] rd = F.getInstance().rd(decode, bytes);
            com.baidu.mshield.b.c.a.b("after dr aes key:size=".concat(new String(rd)));
            String optString2 = jSONObject.optString("response");
            String optString3 = jSONObject.optString("request_id");
            com.baidu.mshield.b.c.a.b("plugins:requestId:" + optString3);
            com.baidu.mshield.b.c.a.b("plugins:response Base64:" + optString2);
            byte[] decode2 = Base64.decode(optString2, 0);
            com.baidu.mshield.b.c.a.b("after Base64 decode:server aeskey size=" + decode2.length);
            byte[] ad = F.getInstance().ad(decode2, rd);
            if (decode2.length <= 0 || !(ad == null || ad.length == 0)) {
                String str7 = new String(ad);
                com.baidu.mshield.b.c.a.b("sdk res:".concat(str7));
                return str7;
            }
            a.g(context);
            throw new NetworkErrorException("aes is fail");
        }
    }

    public static void a(Context context) {
        try {
            com.baidu.mshield.sharedpreferences.a a2 = com.baidu.mshield.sharedpreferences.a.a(context);
            if (System.currentTimeMillis() - a2.y() > TextUtil.ONE_DAY) {
                HashMap hashMap = new HashMap();
                if (com.baidu.mshield.b.a.d.c(context)) {
                    hashMap.put("0", Integer.valueOf(a2.A() + 1));
                    hashMap.put("1", Integer.valueOf(a2.z()));
                } else {
                    hashMap.put("0", Integer.valueOf(a2.A()));
                    hashMap.put("1", Integer.valueOf(a2.z() + 1));
                }
                a2.d(0);
                a2.e(0);
                a2.j();
                a.a(context, "1067112", hashMap);
            } else if (com.baidu.mshield.b.a.d.c(context)) {
                a2.c(a2.A() + 1);
            } else {
                a2.b(a2.z() + 1);
            }
        } catch (Throwable th) {
            a.a(th);
        }
    }

    public static byte[] a(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null) {
            return null;
        }
        return c(bArr, bArr2);
    }

    public static byte[] a(byte[] bArr) {
        byte[] bArr2 = new byte[256];
        for (int i = 0; i < 256; i++) {
            bArr2[i] = (byte) i;
        }
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < 256; i4++) {
            byte b = bArr2[i4];
            i3 = ((bArr[i2] & 255) + (b & 255) + i3) & 255;
            bArr2[i4] = bArr2[i3];
            bArr2[i3] = b;
            i2 = (i2 + 1) % bArr.length;
        }
        return bArr2;
    }
}
