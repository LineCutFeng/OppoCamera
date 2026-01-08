package com.baidu.mapauto.auth.base;

import android.text.TextUtils;
import com.baidu.mapauto.auth.AuthCore;
import com.baidu.mapauto.auth.base.b;
import com.baidu.mapauto.auth.util.LogUtil;
import com.baidu.mapauto.auth.util.RSAUtil;
import java.net.HttpRetryException;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URISyntaxException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.security.KeyPair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class BaseLicenseAuthDataStandardProcess<T extends b, Z> {

    /* renamed from: a  reason: collision with root package name */
    public final int f792a;

    /* loaded from: classes.dex */
    public static class ProcessException extends Exception {
        private Map<String, Integer> errors;
        private final int mCode;

        public ProcessException(int i, String str) {
            super(str);
            this.mCode = i;
        }

        public int getCode() {
            return this.mCode;
        }

        public Map<String, Integer> getErrors() {
            return this.errors;
        }

        public void setErrors(Map<String, Integer> map) {
            this.errors = map;
        }
    }

    public BaseLicenseAuthDataStandardProcess(int i) {
        this.f792a = i;
    }

    public abstract T a(String str);

    public abstract ArrayList a(int i, AuthCore.AuthParam authParam, b bVar);

    public abstract HashMap a(b bVar);

    public void a(AuthCore.AuthParam authParam, b bVar) {
    }

    public abstract String b(AuthCore.AuthParam authParam);

    public abstract boolean b(AuthCore.AuthParam authParam, T t);

    public abstract com.baidu.mapauto.auth.net.b c(AuthCore.AuthParam authParam);

    public final Map<String, Integer> a(AuthCore.AuthParam authParam) {
        com.baidu.mapauto.auth.net.b bVar;
        int i;
        String str;
        boolean z;
        boolean z2;
        Integer num;
        LogUtil instance;
        String str2;
        boolean z3 = true;
        String str3 = null;
        int i2 = -1;
        if ((this.f792a & 1) == 1) {
            LogUtil.getInstance().i("BaseLicenseAuthDataStandardProcess", "开始请求 license  服务 ==>");
            KeyPair generateKeyPair = RSAUtil.generateKeyPair();
            if (generateKeyPair == null) {
                instance = LogUtil.getInstance();
                str2 = "生成公私钥错误";
            } else {
                String publicKeyCS1Pem = RSAUtil.getPublicKeyCS1Pem(generateKeyPair.getPublic());
                if (publicKeyCS1Pem == null) {
                    instance = LogUtil.getInstance();
                    str2 = "生成公钥为空";
                } else {
                    authParam.put("public_key", publicKeyCS1Pem);
                    try {
                        authParam.put("private_key", RSAUtil.getPrivateKeyStr(generateKeyPair.getPrivate()));
                        int i3 = 1;
                        while (true) {
                            try {
                                bVar = c(authParam);
                            } catch (Exception e) {
                                LogUtil.getInstance().e("BaseLicenseAuthDataStandardProcess", e.toString());
                                com.baidu.mapauto.auth.net.b bVar2 = new com.baidu.mapauto.auth.net.b();
                                bVar2.d = e;
                                bVar = bVar2;
                            }
                            if (i3 >= 3) {
                                break;
                            }
                            if (bVar != null && bVar.d == null && (num = bVar.f798a) != null && num.intValue() == 200) {
                                z2 = TextUtils.isEmpty(bVar.c);
                            } else {
                                z2 = true;
                            }
                            if (!z2) {
                                break;
                            }
                            try {
                                Thread.sleep(500);
                            } catch (InterruptedException e2) {
                                LogUtil.getInstance().e("BaseLicenseAuthDataStandardProcess", e2.toString());
                            }
                            i3++;
                        }
                    } catch (Exception e3) {
                        LogUtil.getInstance().e("BaseLicenseAuthDataStandardProcess", e3.toString());
                    }
                    LogUtil.getInstance().i("BaseLicenseAuthDataStandardProcess", "<== license 服务返回结果:" + bVar);
                    i = 0;
                }
            }
            instance.i("BaseLicenseAuthDataStandardProcess", str2);
            bVar = null;
            LogUtil.getInstance().i("BaseLicenseAuthDataStandardProcess", "<== license 服务返回结果:" + bVar);
            i = 0;
        } else {
            bVar = null;
            i = -1;
        }
        if (bVar == null) {
            str = "";
        } else {
            str = bVar.c;
        }
        if (TextUtils.isEmpty(str) && (this.f792a & 2) == 2) {
            LogUtil.getInstance().i("BaseLicenseAuthDataStandardProcess", "尝试从本地缓存获取 ==>");
            str = b(authParam);
            LogUtil.getInstance().i("BaseLicenseAuthDataStandardProcess", "<== 本地缓存服务返回结果:" + str);
            i = 1;
        }
        if (i == -1) {
            return new HashMap(0);
        }
        if (!TextUtils.isEmpty(str)) {
            T a2 = a(str);
            JSONObject jSONObject = a2.b;
            if (!(jSONObject == null)) {
                if (!(jSONObject != null && jSONObject.optInt("status", -1) == 0)) {
                    JSONObject jSONObject2 = a2.b;
                    if (jSONObject2 != null) {
                        i2 = jSONObject2.optInt("status", -1);
                    }
                    JSONObject jSONObject3 = a2.b;
                    if (jSONObject3 != null) {
                        str3 = jSONObject3.optString("message");
                    }
                    if (TextUtils.isEmpty(str3)) {
                        str3 = "license 数据服务错误";
                    }
                    throw new ProcessException(i2, a(bVar, str3));
                }
                LogUtil.getInstance().i("BaseLicenseAuthDataStandardProcess", "开始校验 license 数据");
                ArrayList a3 = a(i, authParam, a2);
                if (a3 != null && !a3.isEmpty()) {
                    Iterator it = a3.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        a aVar = (a) it.next();
                        int i4 = aVar.f793a;
                        AuthCore.AuthParam authParam2 = aVar.b;
                        T t = aVar.c;
                        if ((i4 != 0 && i4 != 1) || authParam2 == null || t == 0) {
                            z = false;
                            continue;
                        } else {
                            z = aVar.a(i4, authParam2, t);
                            continue;
                        }
                        if (!z) {
                            z3 = false;
                            break;
                        }
                    }
                }
                if (z3) {
                    LogUtil.getInstance().i("BaseLicenseAuthDataStandardProcess", "校验 license 数据完成");
                    if (i == 0) {
                        LogUtil.getInstance().i("BaseLicenseAuthDataStandardProcess", "更新本地 license 缓存");
                        b(authParam, a2);
                    }
                    LogUtil.getInstance().i("BaseLicenseAuthDataStandardProcess", "数据通过接入点开始");
                    a(authParam, a2);
                    LogUtil.getInstance().i("BaseLicenseAuthDataStandardProcess", "数据通过接入点结束");
                    return a(a2);
                }
                throw new ProcessException(-1006, a(bVar, "license 校验失败"));
            }
            throw new ProcessException(-1001, a(bVar, "license 数据解析错误"));
        } else if ((this.f792a & 1) != 1) {
            throw new ProcessException(-1007, "获取本地数据异常，本地无License文件");
        } else if (bVar != null) {
            Exception exc = bVar.d;
            if (exc instanceof SocketTimeoutException) {
                throw new ProcessException(-1004, "网络超时");
            } else if ((exc instanceof HttpRetryException) || (exc instanceof MalformedURLException) || (exc instanceof ProtocolException) || (exc instanceof URISyntaxException) || (exc instanceof SocketException)) {
                throw new ProcessException(-1003, "网络链接异常");
            } else if ((exc instanceof UnknownHostException) || (exc instanceof UnknownServiceException)) {
                throw new ProcessException(-1005, "服务异常");
            } else {
                throw new ProcessException(-1000, "网络未知异常");
            }
        } else {
            throw new ProcessException(-1001, "获取数据异常");
        }
    }

    public static String a(com.baidu.mapauto.auth.net.b bVar, String str) {
        Integer num;
        if (bVar == null || (num = bVar.f798a) == null) {
            return str;
        }
        if (num.intValue() == 200) {
            return str;
        }
        return "(" + num + ")" + str;
    }
}
