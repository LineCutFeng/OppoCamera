package com.baidu.mshield.key;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.b.f.b;
import com.baidu.mshield.b.f.e;
import com.baidu.mshield.utility.d;
import com.oplus.gallery.questionnaire.data.remote.BuildHeader;
import java.security.PublicKey;
import org.json.JSONObject;

/* compiled from: RedressKeyUtil.java */
/* loaded from: classes.dex */
public class a {
    public static boolean a(Context context) {
        Signature[] signatureArr;
        Signature signature;
        try {
            JSONObject jSONObject = new JSONObject();
            String packageName = context.getPackageName();
            jSONObject.put("pkg", packageName);
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 64);
            if (packageInfo != null) {
                PublicKey a2 = b.a(packageInfo.applicationInfo.sourceDir);
                if (a2 == null && (signatureArr = packageInfo.signatures) != null && signatureArr.length > 0 && (signature = signatureArr[0]) != null) {
                    a2 = b.a(signature);
                }
                if (a2 != null) {
                    byte[] encoded = a2.getEncoded();
                    if (encoded != null) {
                        com.baidu.mshield.utility.a.a(context, encoded);
                        jSONObject.put(BuildHeader.SIGN, e.a(Base64.encodeToString(encoded, 0).replace("\n", "").replace("\r", "")));
                    }
                } else {
                    jSONObject.put(BuildHeader.SIGN, "");
                }
                jSONObject.put("app", packageName);
            } else {
                jSONObject.put(BuildHeader.SIGN, "");
                jSONObject.put("app", "");
            }
            String jSONObject2 = jSONObject.toString();
            String a3 = d.a(context, com.baidu.mshield.utility.a.f(context) + "p/1/auh", jSONObject2, false, true);
            StringBuilder sb = new StringBuilder("auh res:");
            sb.append(a3);
            com.baidu.mshield.b.c.a.b(sb.toString());
            JSONObject jSONObject3 = new JSONObject(a3);
            if (jSONObject3.length() <= 0 || jSONObject3.optInt("code") != 200) {
                return false;
            }
            String optString = jSONObject3.optString("ak");
            String optString2 = jSONObject3.optString("sk");
            if (TextUtils.isEmpty(optString) || TextUtils.isEmpty(optString2)) {
                return false;
            }
            com.baidu.mshield.utility.a.a(optString, optString2);
            com.baidu.mshield.sharedpreferences.a.a(context).d(optString, optString2);
            return true;
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
            return false;
        }
    }
}
