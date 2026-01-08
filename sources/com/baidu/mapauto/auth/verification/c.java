package com.baidu.mapauto.auth.verification;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.baidu.mapauto.auth.AuthCore;
import com.baidu.mapauto.auth.base.a;
import com.baidu.mapauto.auth.util.LogUtil;
import com.baidu.mapauto.auth.util.RSAUtil;
import java.security.PrivateKey;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class c extends a<com.baidu.mapauto.auth.proxy.c> {
    public c(int i, AuthCore.AuthParam authParam, com.baidu.mapauto.auth.proxy.c cVar) {
        super(i, authParam, cVar);
    }

    @Override // com.baidu.mapauto.auth.base.c
    public final boolean a(int i, AuthCore.AuthParam authParam, Object obj) {
        String str;
        String str2;
        String str3;
        LogUtil instance;
        String str4;
        com.baidu.mapauto.auth.proxy.c cVar = (com.baidu.mapauto.auth.proxy.c) obj;
        LogUtil.getInstance().i("c", "开始检验设备");
        String e = authParam.e();
        JSONObject jSONObject = cVar.f865a;
        String str5 = null;
        if (jSONObject == null) {
            str = null;
        } else {
            str = jSONObject.optString(NotificationCompat.CATEGORY_SERVICE);
        }
        if (!TextUtils.equals(e, str)) {
            LogUtil.getInstance().e("c", "校验签名失败: 服务名不一致");
            return false;
        }
        String c = authParam.c();
        JSONObject jSONObject2 = cVar.f865a;
        if (jSONObject2 == null) {
            str2 = null;
        } else {
            str2 = jSONObject2.optString("channel");
        }
        if (!TextUtils.equals(c, str2)) {
            LogUtil.getInstance().e("c", "校验签名失败: 渠道不一致");
            return false;
        }
        if (i == 0) {
            Object obj2 = authParam.get("private_key");
            if (obj2 instanceof String) {
                str3 = (String) obj2;
            } else {
                str3 = null;
            }
            if (TextUtils.isEmpty(str3)) {
                LogUtil.getInstance().e("c", "校验签名失败: 本地私钥为空");
                return false;
            }
            PrivateKey privateKeyFrom16 = RSAUtil.getPrivateKeyFrom16(str3);
            JSONObject jSONObject3 = cVar.f865a;
            if (jSONObject3 != null) {
                str5 = jSONObject3.optString("ak");
            }
            byte[] decryptHexStringBySec = RSAUtil.decryptHexStringBySec(str5, privateKeyFrom16);
            if (decryptHexStringBySec == null) {
                instance = LogUtil.getInstance();
                str4 = "校验签名失败: 解析 ak 失败";
            } else if (!new String(decryptHexStringBySec).equals(authParam.b())) {
                instance = LogUtil.getInstance();
                str4 = "校验签名失败: ak 不一致";
            }
            instance.e("c", str4);
            return false;
        }
        LogUtil.getInstance().i("c", "设备校验通过");
        return true;
    }
}
