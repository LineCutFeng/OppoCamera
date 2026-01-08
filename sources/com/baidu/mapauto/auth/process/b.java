package com.baidu.mapauto.auth.process;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.baidu.mapauto.auth.AuthCore;
import com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess;
import com.baidu.mapauto.auth.data.license.impl.a;
import com.baidu.mapauto.auth.proxy.c;
import com.baidu.mapauto.auth.proxy.d;
import com.baidu.mapauto.auth.util.AESGCMPKCS5PaddingUtil;
import com.baidu.mapauto.auth.util.RSAUtil;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.security.PublicKey;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class b extends BaseLicenseAuthDataStandardProcess<d, c> {
    public final a b;
    public final com.baidu.mapauto.auth.data.license.impl.b c;

    public b(int i, a aVar, com.baidu.mapauto.auth.data.license.impl.b bVar) {
        super(i);
        this.b = aVar;
        this.c = bVar;
    }

    /* Return type fixed from 'com.baidu.mapauto.auth.base.b' to match base method */
    @Override // com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess
    public final d a(String str) {
        return new d(str);
    }

    @Override // com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess
    public final com.baidu.mapauto.auth.net.b c(AuthCore.AuthParam authParam) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        int i;
        a aVar = this.b;
        if (aVar == null) {
            return null;
        }
        String b = authParam.b();
        String c = authParam.c();
        String e = authParam.e();
        Object obj = authParam.get("public_key");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        Object obj2 = authParam.get("function_name");
        if (obj2 instanceof String) {
            str2 = (String) obj2;
        } else {
            str2 = null;
        }
        String d = authParam.d();
        Object obj3 = authParam.get(AuthCore.AuthParam.KEY_EXTRA_OS_VERSION);
        if (obj3 instanceof String) {
            str3 = (String) obj3;
        } else {
            str3 = null;
        }
        Object obj4 = authParam.get(AuthCore.AuthParam.KEY_EXTRA_MODEL);
        if (obj4 instanceof String) {
            str4 = (String) obj4;
        } else {
            str4 = null;
        }
        Object obj5 = authParam.get(AuthCore.AuthParam.KEY_EXTRA_MODE);
        if (obj5 instanceof String) {
            str5 = (String) obj5;
        } else {
            str5 = null;
        }
        Object obj6 = authParam.get(AuthCore.AuthParam.KEY_EXTRA_APP_VERSION);
        if (obj6 instanceof String) {
            str6 = (String) obj6;
        } else {
            str6 = null;
        }
        Object obj7 = authParam.get(AuthCore.AuthParam.KEY_EXTRA_CUID);
        if (obj7 instanceof String) {
            str7 = (String) obj7;
        } else {
            str7 = null;
        }
        Object obj8 = authParam.get("sdk_version_name");
        if (obj8 instanceof String) {
            str8 = (String) obj8;
        } else {
            str8 = null;
        }
        if (authParam.get("need_active") == null) {
            i = 1;
        } else {
            i = ((Integer) authParam.get("need_active")).intValue();
        }
        Object obj9 = authParam.get("sdk_version_code");
        if (obj9 instanceof Integer) {
            ((Integer) obj9).intValue();
        }
        com.baidu.mapauto.auth.net.base.a aVar2 = aVar.f795a;
        if (aVar2 != null) {
            HashMap hashMap = new HashMap(13);
            PublicKey publicKeyFromPemString = RSAUtil.getPublicKeyFromPemString("MIIBCgKCAQEAz4ZBbWFih8n59i6cwKDW9aBQqMstCa0LgmkArRZ2WZgDLXFo9BBZAmcLqdgDUzm8yV7fB8isBDruyC3ADKSvWyJt5xQBGFiMkuEKvvnmbT4WEotwUu9Id3Xt0tPzefSixulhQ4UcaBNzPs2bU+1pphbsr2Rv4PdpMs66jZ8r5UF4H6fwAQwqRmhTKhSvkLvkhQ1nyxel/98nszHZRgKXTLv1EPafr290WJo24G+f6kEvGfK+gN87WCat8ftRZL7zeZSNLMDA5oqfjRKMZYg9eg6k0JWnAqUcY1MsLrQw7tFPkLlEVpd8rigfq0zPNZRrf1xdTCcnofpGD+WAH2nTIwIDAQAB", false);
            if (publicKeyFromPemString != null) {
                hashMap.put("ak", RSAUtil.encryptToHexStringPub(b, publicKeyFromPemString));
                hashMap.put("channel", c);
                hashMap.put(FFmpegMediaMetadataRetriever.METADATA_KEY_SERVICE_NAME, e);
                hashMap.put("pk", str);
                if (!TextUtils.isEmpty(str2)) {
                    hashMap.put("function_name", str2);
                }
                if (!TextUtils.isEmpty(d)) {
                    hashMap.put("device_id", RSAUtil.encryptToHexStringPub(d, publicKeyFromPemString));
                }
                if (!TextUtils.isEmpty(str3)) {
                    hashMap.put("os_version", str3);
                }
                if (!TextUtils.isEmpty(str5)) {
                    hashMap.put(RequestParamConstant.RSP_KEY_MODE, str5);
                }
                if (!TextUtils.isEmpty(str4)) {
                    hashMap.put(RequestData.TYPE_MODEL, str4);
                }
                if (!TextUtils.isEmpty(str6)) {
                    hashMap.put("app_version", str6);
                }
                if (!TextUtils.isEmpty(str7)) {
                    hashMap.put("cuid", str7);
                }
                if (!TextUtils.isEmpty(str8)) {
                    hashMap.put("sdk_version", str8);
                }
                hashMap.put("need_active", Integer.valueOf(i));
                return ((com.baidu.mapauto.auth.net.a) aVar2).a("/license/permission/verify", hashMap);
            }
        }
        return null;
    }

    @Override // com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess
    public final ArrayList a(int i, AuthCore.AuthParam authParam, com.baidu.mapauto.auth.base.b bVar) {
        ArrayList arrayList = new ArrayList(2);
        JSONObject jSONObject = ((d) bVar).b;
        c cVar = new c(jSONObject == null ? null : jSONObject.optJSONObject(BusinessConstants.AI_RECALL_RESOURCE_FILE));
        arrayList.add(new com.baidu.mapauto.auth.verification.d(i, authParam, cVar));
        arrayList.add(new com.baidu.mapauto.auth.verification.c(i, authParam, cVar));
        return arrayList;
    }

    @Override // com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess
    public final String b(AuthCore.AuthParam authParam) {
        com.baidu.mapauto.auth.base.d dVar;
        com.baidu.mapauto.auth.data.license.impl.b bVar = this.c;
        if (bVar == null) {
            return null;
        }
        String e = authParam.e();
        String str = "";
        if (TextUtils.isEmpty(bVar.b) || (dVar = bVar.f796a) == null) {
            return str;
        }
        StringBuilder sb = new StringBuilder("license_function");
        if (!TextUtils.isEmpty(e)) {
            sb.append("_");
            sb.append(e);
        }
        String sb2 = sb.toString();
        SharedPreferences sharedPreferences = ((com.baidu.mapauto.auth.store.a) dVar).f866a;
        if (sharedPreferences != null) {
            str = sharedPreferences.getString(sb2, str);
        }
        return AESGCMPKCS5PaddingUtil.decrypt(str, bVar.b);
    }

    @Override // com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess
    public final HashMap a(com.baidu.mapauto.auth.base.b bVar) {
        JSONObject jSONObject = ((d) bVar).b;
        JSONObject optJSONObject = jSONObject == null ? null : jSONObject.optJSONObject(BusinessConstants.AI_RECALL_RESOURCE_FILE);
        if (optJSONObject == null) {
            return new HashMap(0);
        }
        JSONArray optJSONArray = optJSONObject.optJSONArray("functions");
        if (optJSONArray == null) {
            return new HashMap(0);
        }
        int length = optJSONArray.length();
        HashMap hashMap = new HashMap(length);
        for (int i = 0; i < length; i++) {
            String optString = optJSONArray.optString(i);
            if (!TextUtils.isEmpty(optString)) {
                hashMap.put(optString, 0);
            }
        }
        return hashMap;
    }

    /* renamed from: a */
    public final boolean b(AuthCore.AuthParam authParam, d dVar) {
        com.baidu.mapauto.auth.data.license.impl.b bVar = this.c;
        if (bVar == null) {
            return false;
        }
        String e = authParam.e();
        String str = dVar.f794a;
        if (TextUtils.isEmpty(bVar.b) || bVar.f796a == null) {
            return false;
        }
        if (!TextUtils.isEmpty(str)) {
            str = AESGCMPKCS5PaddingUtil.encrypt(str, bVar.b);
        }
        com.baidu.mapauto.auth.base.d dVar2 = bVar.f796a;
        StringBuilder sb = new StringBuilder("license_function");
        if (!TextUtils.isEmpty(e)) {
            sb.append("_");
            sb.append(e);
        }
        String sb2 = sb.toString();
        SharedPreferences.Editor editor = ((com.baidu.mapauto.auth.store.a) dVar2).b;
        if (editor == null) {
            return false;
        }
        return editor.putString(sb2, str).commit();
    }
}
