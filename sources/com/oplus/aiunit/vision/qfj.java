package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Base64;
import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.entity.CryptoParameters;
import com.allawn.cryptography.entity.NegotiationAlgorithmEnum;
import com.allawn.cryptography.exception.BizDataNotFoundException;
import com.allawn.cryptography.exception.InvalidArgumentException;
import com.oplus.aiunit.vision.xkd;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig;
import java.nio.charset.StandardCharsets;
import java.security.KeyPair;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import javax.crypto.SecretKey;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: SceneUtil.java */
/* loaded from: classes.dex */
public final class qfj {

    /* renamed from: a  reason: collision with root package name */
    public static final AtomicLong f8975a = new AtomicLong();
    public static final Pattern b = Pattern.compile("([a-zA-Z0-9]([a-zA-Z0-9\\-]{0,61}[a-zA-Z0-9])?\\.)+[a-zA-Z]{2,6}");

    public static boolean a(JSONObject jSONObject, String str, dfj dfj, y52 y52, boolean z) {
        boolean z2;
        n6n c;
        String string = jSONObject.getString("negotiation_alg");
        NegotiationAlgorithmEnum negotiationAlgorithmEnum = dfj.c;
        if (negotiationAlgorithmEnum == null || !string.equals(negotiationAlgorithmEnum.name())) {
            a0c.a("SceneUtil", "compareCertMemoryData negotiation algorithm change, discard this record.");
            return false;
        }
        if (string.equals(NegotiationAlgorithmEnum.RSA.name()) || string.equals(NegotiationAlgorithmEnum.EC.name()) || xkd.i(NegotiationAlgorithmEnum.getType(string))) {
            if (!z) {
                try {
                    c = y52.c(str);
                } catch (BizDataNotFoundException unused) {
                }
                if (c != null || c.d == null) {
                    y52.a(str);
                    a0c.a("SceneUtil", "compareCertMemoryData the biz public key is missing, discard this record.");
                    return false;
                }
                try {
                    if (!jSONObject.optString("cert_encrypt_sha256").equals(Base64.encodeToString(tt0.g(c.d.getEncoded()), 2))) {
                        a0c.a("SceneUtil", "compareCertMemoryData the biz certificate has been changed, discard this record.");
                        return false;
                    }
                } catch (NoSuchAlgorithmException | CertificateEncodingException e) {
                    a0c.d("SceneUtil", "compareCertMemoryData getCert4Encrypt fail. " + e);
                    return false;
                }
            }
            c = null;
            if (c != null) {
            }
            y52.a(str);
            a0c.a("SceneUtil", "compareCertMemoryData the biz public key is missing, discard this record.");
            return false;
        }
        NegotiationAlgorithmEnum type = NegotiationAlgorithmEnum.getType(string);
        Object obj = xkd.f12159a;
        if (xkd.a.f12160a[type.ordinal()] != 2) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            dvb b2 = y52.b(str);
            if (b2 == null || b2.d == null) {
                a0c.a("SceneUtil", "compareCertMemoryData the application key is missing, discard this record.");
                return false;
            } else if (!jSONObject.getString("local_app_key_encrypt").equals(Base64.encodeToString(b2.d.getPublic().getEncoded(), 2))) {
                a0c.a("SceneUtil", "compareCertMemoryData the application key has been changed, discard this record.");
                return false;
            }
        }
        return true;
    }

    public static String b(String str, SecretKey secretKey) {
        mb3 b2 = pb3.b(str);
        CryptoParameters.b bVar = new CryptoParameters.b();
        bVar.c = CryptoParameters.AlgorithmEnum.AES_GCM_NoPadding;
        bVar.f476a = (byte[]) b2.f7102a;
        bVar.b = secretKey;
        bVar.d = (byte[]) b2.b;
        return new String(kw.a(bVar.a()), StandardCharsets.UTF_8);
    }

    public static String c(String str, SecretKey secretKey) {
        CryptoParameters.b bVar = new CryptoParameters.b();
        bVar.c = CryptoParameters.AlgorithmEnum.AES_GCM_NoPadding;
        bVar.b = secretKey;
        bVar.f476a = str.getBytes(StandardCharsets.UTF_8);
        return pb3.c(kw.b(bVar.a()));
    }

    public static boolean d(JSONObject jSONObject, String str, NegotiationAlgorithmEnum negotiationAlgorithmEnum, y52 y52, boolean z) {
        boolean z2;
        KeyPair keyPair;
        n6n c;
        X509Certificate x509Certificate;
        if (negotiationAlgorithmEnum == NegotiationAlgorithmEnum.NOISE_NN) {
            a0c.a("SceneUtil", "importCertMemoryData long-term reuse of keys is not supported in noise nn");
            return false;
        }
        jSONObject.put("negotiation_alg", negotiationAlgorithmEnum.name());
        if (negotiationAlgorithmEnum == NegotiationAlgorithmEnum.RSA || negotiationAlgorithmEnum == NegotiationAlgorithmEnum.EC || xkd.i(negotiationAlgorithmEnum)) {
            if (!z) {
                try {
                    c = y52.c(str);
                } catch (BizDataNotFoundException unused) {
                }
                if (c != null || (x509Certificate = c.d) == null) {
                    y52.a(str);
                    a0c.d("SceneUtil", "importCertMemoryData biz public key lost(" + str + ")");
                    return false;
                }
                try {
                    jSONObject.put("cert_encrypt_sha256", Base64.encodeToString(tt0.g(x509Certificate.getEncoded()), 2));
                } catch (NoSuchAlgorithmException | CertificateEncodingException e) {
                    a0c.d("SceneUtil", "importCertMemoryData getCert4Encrypt fail " + e);
                    return false;
                }
            }
            c = null;
            if (c != null) {
            }
            y52.a(str);
            a0c.d("SceneUtil", "importCertMemoryData biz public key lost(" + str + ")");
            return false;
        }
        Object obj = xkd.f12159a;
        if (xkd.a.f12160a[negotiationAlgorithmEnum.ordinal()] != 2) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            dvb b2 = y52.b(str);
            if (b2 == null || (keyPair = b2.d) == null) {
                a0c.d("SceneUtil", "importCertMemoryData localBizKeyPairs lost(" + str + ")");
                return false;
            }
            jSONObject.put("local_app_key_encrypt", Base64.encodeToString(keyPair.getPublic().getEncoded(), 2));
        }
        return true;
    }

    public static boolean e(JSONObject jSONObject, ffj ffj, String str, String str2) {
        jSONObject.put("sha256_host", tt0.f(str));
        if (ffj instanceof d7j) {
            jSONObject.put("type", "rsa");
        } else if (ffj instanceof x06) {
            jSONObject.put("type", "ec");
        } else if (ffj instanceof vkd) {
            jSONObject.put("type", "noise");
            jSONObject.put("device_id", str2);
        } else {
            a0c.d("SceneUtil", "importSceneData unexpected sceneData type ".concat(ffj.getClass().getName()));
            return false;
        }
        jSONObject.put("scene_data", ffj.a());
        jSONObject.put("expired_time", ffj.e);
        return true;
    }

    public static ffj f(JSONObject jSONObject, dfj dfj, String str, String str2) {
        ffj ffj;
        String optString = jSONObject.optString("sha256_host");
        if ((!optString.equals("") || str == null) && ((optString.equals("") || str != null) && (optString.equals("") || optString.equals(tt0.f(str))))) {
            long j = jSONObject.getLong("expired_time");
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis > j) {
                a0c.a("SceneUtil", "restoreSceneData the valid time has expired, discard this record.");
                return null;
            }
            String string = jSONObject.getString("type");
            if (string.equals("rsa")) {
                ffj = new d7j();
            } else if (string.equals("ec")) {
                ffj = new x06();
            } else if (!string.equals("noise")) {
                throw new IllegalStateException("Unexpected type: ".concat(string));
            } else if (!jSONObject.getString("device_id").equals(str2)) {
                a0c.a("SceneUtil", "restoreSceneData unique id has changed, discard this record.");
                return null;
            } else {
                ffj = new vkd();
            }
            if (!ffj.c(jSONObject.getJSONObject("scene_data"))) {
                a0c.a("SceneUtil", "restoreSceneData the sceneData restoration failed, discard this record.");
                return null;
            } else if (ffj.b != dfj.b) {
                a0c.a("SceneUtil", "restoreSceneData symmetric algorithm change, discard this record.");
                return null;
            } else {
                ffj.c = j - currentTimeMillis;
                ffj.e = j;
                return ffj;
            }
        } else {
            a0c.a("SceneUtil", "restoreSceneData host name has changed, discard this record.");
            return null;
        }
    }

    public static void g(Context context, String str, String str2, String str3) {
        SecretKey b2 = e05.b(context, "pki_sdk_scene_data_sp_alias", "pki_sdk_crypto_scene_data_sp");
        String i = i(str, str2);
        try {
            context.getSharedPreferences("pki_sdk_crypto_scene_data_sp", 0).edit().putString(i, c(str3, b2)).apply();
            a0c.a("SceneUtil", "saveSceneDataMemoryData sceneData(" + str + ", " + str2 + ") save success");
        } catch (EncryptException | InvalidArgumentException | JSONException e) {
            StringBuilder a2 = xdo.a("saveSceneDataMemoryData sceneData(", str, ", ", str2, ") save error.");
            a2.append(e);
            a0c.d("SceneUtil", a2.toString());
        }
    }

    public static void h(dfj dfj, ffj ffj) {
        ffj.f4115a = dfj.f3249a;
        ffj.b = dfj.b;
        ffj.c = ((long) dfj.d) * 1000;
        long currentTimeMillis = System.currentTimeMillis() + ffj.c;
        if (dfj.e) {
            ffj.d = (SDKConfig.CWR_TIME * currentTimeMillis) + ((long) new SecureRandom().nextInt(10000));
        } else {
            ffj.d = f8975a.getAndIncrement();
        }
        ffj.e = currentTimeMillis;
    }

    public static String i(String... strArr) {
        StringBuilder sb = new StringBuilder();
        for (String str : strArr) {
            sb.append(str);
            sb.append(":s:");
        }
        sb.delete(sb.length() - 3, sb.length());
        return new String(sb);
    }
}
