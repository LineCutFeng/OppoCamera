package com.baidu.mapauto.auth.process;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapauto.auth.AuthCore;
import com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess;
import com.baidu.mapauto.auth.base.d;
import com.baidu.mapauto.auth.proxy.b;
import com.baidu.mapauto.auth.util.AESGCMPKCS5PaddingUtil;
import com.baidu.mapauto.auth.util.RSAUtil;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.security.PublicKey;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class a extends BaseLicenseAuthDataStandardProcess<b, com.baidu.mapauto.auth.proxy.a> {
    public final com.baidu.mapauto.auth.data.license.impl.a b;
    public final com.baidu.mapauto.auth.data.license.impl.b c;

    public a(int i, com.baidu.mapauto.auth.data.license.impl.a aVar, com.baidu.mapauto.auth.data.license.impl.b bVar) {
        super(i);
        this.b = aVar;
        this.c = bVar;
    }

    /* Return type fixed from 'com.baidu.mapauto.auth.base.b' to match base method */
    @Override // com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess
    public final b a(String str) {
        return new b(str);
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
        com.baidu.mapauto.auth.data.license.impl.a aVar = this.b;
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
                hashMap.put("device_id", RSAUtil.encryptToHexStringPub(d, publicKeyFromPemString));
                if (!TextUtils.isEmpty(str2)) {
                    hashMap.put("function_name", str2);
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
                return ((com.baidu.mapauto.auth.net.a) aVar2).a("/license/device/file", hashMap);
            }
        }
        return null;
    }

    @Override // com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess
    public final void a(AuthCore.AuthParam authParam, com.baidu.mapauto.auth.base.b bVar) {
        Integer num;
        String str;
        Integer num2;
        b bVar2 = (b) bVar;
        JSONObject jSONObject = bVar2.b;
        String str2 = null;
        JSONArray optJSONArray = jSONObject == null ? null : jSONObject.optJSONArray(BusinessConstants.AI_RECALL_RESOURCE_FILE);
        if (optJSONArray == null || optJSONArray.length() <= 0) {
            JSONObject jSONObject2 = bVar2.b;
            JSONArray optJSONArray2 = jSONObject2 == null ? null : jSONObject2.optJSONArray("errors");
            if (optJSONArray2 != null) {
                int length = optJSONArray2.length();
                if (length == 1) {
                    JSONObject optJSONObject = optJSONArray2.optJSONObject(0);
                    if (optJSONObject == null) {
                        num = null;
                    } else {
                        num = Integer.valueOf(optJSONObject.optInt(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE));
                    }
                    if (!(num == null || num.intValue() == 0)) {
                        if (optJSONObject != null) {
                            str2 = optJSONObject.optString("error_msg");
                        }
                        if (TextUtils.isEmpty(str2)) {
                            str2 = "没有权限";
                        }
                        throw new BaseLicenseAuthDataStandardProcess.ProcessException(num.intValue(), str2);
                    }
                } else if (length > 1) {
                    Object obj = authParam.get("function_name");
                    if (TextUtils.isEmpty(obj instanceof String ? (String) obj : null)) {
                        HashMap hashMap = new HashMap();
                        for (int i = 0; i < length; i++) {
                            JSONObject optJSONObject2 = optJSONArray2.optJSONObject(i);
                            if (optJSONObject2 == null) {
                                str = null;
                            } else {
                                str = optJSONObject2.optString("function");
                            }
                            if (optJSONObject2 == null) {
                                num2 = null;
                            } else {
                                num2 = Integer.valueOf(optJSONObject2.optInt(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE));
                            }
                            hashMap.put(str, num2);
                        }
                        BaseLicenseAuthDataStandardProcess.ProcessException processException = new BaseLicenseAuthDataStandardProcess.ProcessException(-1007, "所申请一个或多个LICENSE授权错误");
                        processException.setErrors(hashMap);
                        throw processException;
                    }
                }
            }
        }
    }

    @Override // com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess
    public final String b(AuthCore.AuthParam authParam) {
        d dVar;
        com.baidu.mapauto.auth.data.license.impl.b bVar = this.c;
        if (bVar == null) {
            return null;
        }
        String e = authParam.e();
        String str = "";
        if (TextUtils.isEmpty(bVar.b) || (dVar = bVar.f796a) == null) {
            return str;
        }
        StringBuilder sb = new StringBuilder("license_file");
        if (!TextUtils.isEmpty(e)) {
            sb.append("_");
            sb.append(e);
        }
        if (!TextUtils.isEmpty(null)) {
            sb.append(IndexProtocol.DOC_NULL_POSITIONS_SUFFIX);
        }
        String sb2 = sb.toString();
        SharedPreferences sharedPreferences = ((com.baidu.mapauto.auth.store.a) dVar).f866a;
        if (sharedPreferences != null) {
            str = sharedPreferences.getString(sb2, str);
        }
        return AESGCMPKCS5PaddingUtil.decrypt(str, bVar.b);
    }

    @Override // com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess
    public final ArrayList a(int i, AuthCore.AuthParam authParam, com.baidu.mapauto.auth.base.b bVar) {
        JSONObject jSONObject = ((b) bVar).b;
        JSONArray optJSONArray = jSONObject == null ? null : jSONObject.optJSONArray(BusinessConstants.AI_RECALL_RESOURCE_FILE);
        if (optJSONArray == null) {
            return new ArrayList(0);
        }
        int length = optJSONArray.length();
        ArrayList arrayList = new ArrayList((length * 2) + 1);
        for (int i2 = 0; i2 < length; i2++) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(i2);
            if (optJSONObject != null) {
                com.baidu.mapauto.auth.proxy.a aVar = new com.baidu.mapauto.auth.proxy.a(optJSONObject);
                arrayList.add(new com.baidu.mapauto.auth.verification.a(i, authParam, aVar));
                arrayList.add(new com.baidu.mapauto.auth.verification.b(i, authParam, aVar));
            }
        }
        return arrayList;
    }

    @Override // com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess
    public final HashMap a(com.baidu.mapauto.auth.base.b bVar) {
        String str;
        Integer num;
        JSONObject jSONObject = ((b) bVar).b;
        JSONArray optJSONArray = jSONObject == null ? null : jSONObject.optJSONArray(BusinessConstants.AI_RECALL_RESOURCE_FILE);
        if (optJSONArray == null) {
            return new HashMap(0);
        }
        int length = optJSONArray.length();
        HashMap hashMap = new HashMap(length);
        for (int i = 0; i < length; i++) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(i);
            if (optJSONObject == null) {
                str = null;
            } else {
                str = optJSONObject.optString("function");
            }
            if (optJSONObject == null) {
                num = null;
            } else {
                num = Integer.valueOf(optJSONObject.optInt("status"));
            }
            if (!TextUtils.isEmpty(str) && num != null) {
                hashMap.put(str, Integer.valueOf(num.intValue() == 0 ? 0 : 1));
            }
        }
        return hashMap;
    }

    /* renamed from: a */
    public final boolean b(AuthCore.AuthParam authParam, b bVar) {
        JSONObject jSONObject;
        JSONArray optJSONArray;
        JSONArray optJSONArray2;
        JSONObject jSONObject2;
        boolean z;
        d dVar;
        com.baidu.mapauto.auth.data.license.impl.b bVar2 = this.c;
        if (bVar2 == null) {
            return false;
        }
        String e = authParam.e();
        String str = "";
        if (!TextUtils.isEmpty(bVar2.b) && (dVar = bVar2.f796a) != null) {
            StringBuilder sb = new StringBuilder("license_file");
            if (!TextUtils.isEmpty(e)) {
                sb.append("_");
                sb.append(e);
            }
            if (!TextUtils.isEmpty(null)) {
                sb.append(IndexProtocol.DOC_NULL_POSITIONS_SUFFIX);
            }
            String sb2 = sb.toString();
            SharedPreferences sharedPreferences = ((com.baidu.mapauto.auth.store.a) dVar).f866a;
            if (sharedPreferences != null) {
                str = sharedPreferences.getString(sb2, str);
            }
            str = AESGCMPKCS5PaddingUtil.decrypt(str, bVar2.b);
        }
        if (str != null) {
            try {
                jSONObject = new JSONObject(str);
            } catch (JSONException unused) {
                jSONObject = null;
            }
            JSONObject jSONObject3 = bVar.b;
            if (!(jSONObject3 == null || jSONObject == null || (optJSONArray = jSONObject3.optJSONArray(BusinessConstants.AI_RECALL_RESOURCE_FILE)) == null || optJSONArray.length() <= 0 || (optJSONArray2 = jSONObject.optJSONArray(BusinessConstants.AI_RECALL_RESOURCE_FILE)) == null || optJSONArray2.length() <= 0)) {
                try {
                    JSONObject jSONObject4 = bVar.b;
                    try {
                        int length = optJSONArray.length();
                        for (int i = 0; i < optJSONArray2.length(); i++) {
                            String optString = optJSONArray2.getJSONObject(i).optString("function");
                            int i2 = 0;
                            while (true) {
                                if (i2 >= length) {
                                    jSONObject2 = null;
                                    z = false;
                                    break;
                                } else if (!optJSONArray.getJSONObject(i2).optString("function").equals(optString)) {
                                    jSONObject2 = optJSONArray2.getJSONObject(i);
                                    z = true;
                                    break;
                                } else {
                                    i2++;
                                }
                            }
                            if (z && jSONObject2 != null) {
                                optJSONArray.put(jSONObject2);
                            }
                        }
                    } catch (JSONException unused2) {
                    }
                    jSONObject4.put(BusinessConstants.AI_RECALL_RESOURCE_FILE, optJSONArray);
                    bVar.f794a = bVar.b.toString();
                } catch (JSONException unused3) {
                }
            }
        }
        String e2 = authParam.e();
        String str2 = bVar.f794a;
        if (!TextUtils.isEmpty(bVar2.b) && bVar2.f796a != null) {
            if (!TextUtils.isEmpty(str2)) {
                str2 = AESGCMPKCS5PaddingUtil.encrypt(str2, bVar2.b);
            }
            d dVar2 = bVar2.f796a;
            StringBuilder sb3 = new StringBuilder("license_file");
            if (!TextUtils.isEmpty(e2)) {
                sb3.append("_");
                sb3.append(e2);
            }
            if (!TextUtils.isEmpty(null)) {
                sb3.append(IndexProtocol.DOC_NULL_POSITIONS_SUFFIX);
            }
            String sb4 = sb3.toString();
            SharedPreferences.Editor editor = ((com.baidu.mapauto.auth.store.a) dVar2).b;
            if (editor != null) {
                return editor.putString(sb4, str2).commit();
            }
        }
        return false;
    }
}
