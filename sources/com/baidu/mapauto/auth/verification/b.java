package com.baidu.mapauto.auth.verification;

import android.text.TextUtils;
import com.baidu.mapauto.auth.AuthCore;
import com.baidu.mapauto.auth.base.a;
import com.baidu.mapauto.auth.util.LogUtil;
import com.baidu.mapauto.auth.util.RSAUtil;
import com.oplus.aiunit.vision.yxh;
import com.oplus.gallery.questionnaire.data.remote.BuildHeader;
import java.security.PublicKey;
import java.util.Iterator;
import java.util.TreeSet;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class b extends a<com.baidu.mapauto.auth.proxy.a> {
    public b(int i, AuthCore.AuthParam authParam, com.baidu.mapauto.auth.proxy.a aVar) {
        super(i, authParam, aVar);
    }

    @Override // com.baidu.mapauto.auth.base.c
    public final /* bridge */ /* synthetic */ boolean a(int i, AuthCore.AuthParam authParam, Object obj) {
        return a(authParam, (com.baidu.mapauto.auth.proxy.a) obj);
    }

    public final boolean a(AuthCore.AuthParam authParam, com.baidu.mapauto.auth.proxy.a aVar) {
        Object opt;
        LogUtil.getInstance().i("b", "开始检验 sign");
        JSONObject jSONObject = aVar.f864a;
        boolean z = false;
        if (jSONObject == null) {
            LogUtil.getInstance().e("b", "校验签名失败: 验签结果为空");
            return false;
        }
        Iterator<String> keys = jSONObject.keys();
        TreeSet treeSet = new TreeSet();
        while (keys.hasNext()) {
            treeSet.add(keys.next());
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!("pub_key".equals(str) || BuildHeader.SIGN.equals(str)) && (opt = jSONObject.opt(str)) != null) {
                if (opt instanceof JSONArray) {
                    JSONArray jSONArray = (JSONArray) opt;
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        String optString = jSONArray.optString(i);
                        if (!TextUtils.isEmpty(optString)) {
                            sb.append(optString);
                        }
                    }
                } else {
                    sb.append(opt);
                }
            }
        }
        String sb2 = sb.toString();
        if (TextUtils.isEmpty(sb2)) {
            LogUtil.getInstance().e("b", "校验签名失败: sign 原数据为空");
            return false;
        }
        String str2 = null;
        try {
            JSONObject jSONObject2 = aVar.f864a;
            PublicKey publicKeyFromPemString = RSAUtil.getPublicKeyFromPemString(jSONObject2 == null ? null : jSONObject2.optString("pub_key"), false);
            JSONObject jSONObject3 = aVar.f864a;
            z = RSAUtil.verify(sb2, publicKeyFromPemString, jSONObject3 == null ? null : jSONObject3.optString(BuildHeader.SIGN));
        } catch (Exception e) {
            LogUtil.getInstance().e("b", e.toString());
        }
        LogUtil instance = LogUtil.getInstance();
        StringBuilder a2 = yxh.a("校验签名结束: source: ", sb2, ", pubKey: ");
        JSONObject jSONObject4 = aVar.f864a;
        a2.append(jSONObject4 == null ? null : jSONObject4.optString("pub_key"));
        a2.append(", sign: ");
        JSONObject jSONObject5 = aVar.f864a;
        if (jSONObject5 != null) {
            str2 = jSONObject5.optString(BuildHeader.SIGN);
        }
        a2.append(str2);
        a2.append(" => 校验结果: ");
        a2.append(z);
        instance.i("b", a2.toString());
        return z;
    }
}
