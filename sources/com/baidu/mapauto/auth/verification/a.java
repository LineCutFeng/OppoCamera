package com.baidu.mapauto.auth.verification;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.baidu.mapauto.auth.AuthCore;
import com.baidu.mapauto.auth.util.LogUtil;
import com.baidu.mapauto.auth.util.RSAUtil;
import java.security.PrivateKey;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class a extends com.baidu.mapauto.auth.base.a<com.baidu.mapauto.auth.proxy.a> {
    public a(int i, AuthCore.AuthParam authParam, com.baidu.mapauto.auth.proxy.a aVar) {
        super(i, authParam, aVar);
    }

    @Override // com.baidu.mapauto.auth.base.c
    public final boolean a(int i, AuthCore.AuthParam authParam, Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        LogUtil instance;
        String str5;
        com.baidu.mapauto.auth.proxy.a aVar = (com.baidu.mapauto.auth.proxy.a) obj;
        LogUtil.getInstance().i(com.baidu.mapauto.auth.net.a.b, "开始检验设备");
        String e = authParam.e();
        JSONObject jSONObject = aVar.f864a;
        String str6 = null;
        if (jSONObject == null) {
            str = null;
        } else {
            str = jSONObject.optString(NotificationCompat.CATEGORY_SERVICE);
        }
        if (!TextUtils.equals(e, str)) {
            LogUtil.getInstance().e(com.baidu.mapauto.auth.net.a.b, "校验签名失败: 服务名不一致");
            return false;
        }
        String c = authParam.c();
        JSONObject jSONObject2 = aVar.f864a;
        if (jSONObject2 == null) {
            str2 = null;
        } else {
            str2 = jSONObject2.optString("channel");
        }
        if (!TextUtils.equals(c, str2)) {
            LogUtil.getInstance().e(com.baidu.mapauto.auth.net.a.b, "校验签名失败: 渠道不一致");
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
                LogUtil.getInstance().e(com.baidu.mapauto.auth.net.a.b, "校验签名失败: 本地私钥为空");
                return false;
            }
            PrivateKey privateKeyFrom16 = RSAUtil.getPrivateKeyFrom16(str3);
            JSONObject jSONObject3 = aVar.f864a;
            if (jSONObject3 == null) {
                str4 = null;
            } else {
                str4 = jSONObject3.optString("ak");
            }
            byte[] decryptHexStringBySec = RSAUtil.decryptHexStringBySec(str4, privateKeyFrom16);
            JSONObject jSONObject4 = aVar.f864a;
            if (jSONObject4 != null) {
                str6 = jSONObject4.optString("device_id");
            }
            byte[] decryptHexStringBySec2 = RSAUtil.decryptHexStringBySec(str6, privateKeyFrom16);
            if (decryptHexStringBySec == null) {
                instance = LogUtil.getInstance();
                str5 = "校验签名失败: 解析 ak 失败";
            } else if (decryptHexStringBySec2 == null) {
                instance = LogUtil.getInstance();
                str5 = "校验签名失败: 解析 deviceId 失败";
            } else if (!new String(decryptHexStringBySec).equals(authParam.b())) {
                instance = LogUtil.getInstance();
                str5 = "校验签名失败: ak 不一致";
            } else if (!new String(decryptHexStringBySec2).equals(authParam.d())) {
                instance = LogUtil.getInstance();
                str5 = "校验签名失败: deviceId 不一致";
            }
            instance.e(com.baidu.mapauto.auth.net.a.b, str5);
            return false;
        }
        LogUtil.getInstance().i(com.baidu.mapauto.auth.net.a.b, "设备校验通过");
        return true;
    }
}
