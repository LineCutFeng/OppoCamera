package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.entity.CertParameters;
import com.allawn.cryptography.entity.CryptoParameters;
import com.allawn.cryptography.exception.BizDataNotFoundException;
import com.allawn.cryptography.exception.InvalidArgumentException;
import com.oplus.gallery.questionnaire.data.remote.BuildHeader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.KeyPair;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import javax.crypto.SecretKey;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Util.java */
/* loaded from: classes.dex */
public final class o9n {
    public static String a(String str, SecretKey secretKey) {
        mb3 b = pb3.b(str);
        CryptoParameters.b bVar = new CryptoParameters.b();
        bVar.c = CryptoParameters.AlgorithmEnum.AES_GCM_NoPadding;
        bVar.f476a = (byte[]) b.f7102a;
        bVar.b = secretKey;
        bVar.d = (byte[]) b.b;
        return new String(kw.a(bVar.a()), StandardCharsets.UTF_8);
    }

    public static void b(Context context, Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            String b = lda.b("pki_sdk_version_certs_sp_", str);
            if (b != null) {
                context.deleteSharedPreferences(b);
            }
            try {
                e05.d("pki_sdk_version_certs_alias_" + str);
            } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException e) {
                a0c.d("Util", "deleteBizVersionCertificateSP delete key entry error. " + e);
            }
        }
    }

    public static void c(Context context, String str, String str2) {
        String k = k("pki_sdk_key4Encrypt", str, str2);
        String k2 = k("pki_sdk_key4Sign", str, str2);
        try {
            e05.c(context, k);
            e05.c(context, k2);
        } catch (EncryptException e) {
            a0c.d("Util", "deleteLocalBizKeyPairsKeystoreData delete key pair error. " + e);
        }
    }

    public static String d(n6n n6n, SecretKey secretKey) {
        if (n6n == null || n6n.b()) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("bizId", n6n.b);
        jSONObject.put("version", n6n.e);
        jSONObject.put("cert4Sign", Base64.encodeToString(n6n.c.getEncoded(), 2));
        jSONObject.put("cert4Encrypt", Base64.encodeToString(n6n.d.getEncoded(), 2));
        return f(jSONObject.toString(), secretKey);
    }

    public static String e(dvb dvb, String str, String str2, Context context) {
        if (dvb == null) {
            return null;
        }
        SecretKey b = e05.b(context, "pki_sdk_all_localKeys_alias_v2", "pki_sdk_register_local_key_sp");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("bizId", dvb.b);
        jSONObject.put("version", dvb.c);
        jSONObject.put("localKey4Sign", Base64.encodeToString(dvb.e.getPublic().getEncoded(), 2));
        jSONObject.put("localKey4Encrypt", Base64.encodeToString(dvb.d.getPublic().getEncoded(), 2));
        jSONObject.put("sha256_host", tt0.f(str));
        jSONObject.put("deviceId", str2);
        return f(jSONObject.toString(), b);
    }

    public static String f(String str, SecretKey secretKey) {
        CryptoParameters.b bVar = new CryptoParameters.b();
        bVar.c = CryptoParameters.AlgorithmEnum.AES_GCM_NoPadding;
        bVar.b = secretKey;
        bVar.f476a = str.getBytes(StandardCharsets.UTF_8);
        return pb3.c(kw.b(bVar.a()));
    }

    public static String g(HashMap hashMap, SecretKey secretKey) {
        JSONObject jSONObject = new JSONObject();
        for (String str : hashMap.keySet()) {
            try {
                jSONObject.put(str, tt0.f((String) hashMap.get(str)));
            } catch (JSONException e) {
                a0c.d("Util", "encryptHashHost json put error. " + e);
            }
        }
        return f(jSONObject.toString(), secretKey);
    }

    public static dvb h(String str, Context context, HashSet hashSet, HashMap hashMap, String str2) {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("bizId");
        String string2 = jSONObject.getString("version");
        if (hashSet.contains(string)) {
            String optString = jSONObject.optString("deviceId", "");
            if (optString.equals("") || !optString.equals(str2)) {
                a0c.a("Util", "parseLocalKeysRecord device id has changed, biz = " + string);
                c(context, string, string2);
                return null;
            }
            String optString2 = jSONObject.optString("sha256_host", "");
            if (optString2.equals("") || !optString2.equals(tt0.f((String) hashMap.get(string)))) {
                a0c.a("Util", "parseLocalKeysRecord host name has changed, biz = " + string);
                c(context, string, string2);
                return null;
            }
            try {
                String string3 = jSONObject.getString("localKey4Sign");
                String string4 = jSONObject.getString("localKey4Encrypt");
                KeyPair f = e05.f(context, k("pki_sdk_key4Encrypt", string, string2));
                KeyPair f2 = e05.f(context, k("pki_sdk_key4Sign", string, string2));
                if (f == null || f2 == null) {
                    a0c.a("Util", "parseLocalKeysRecord key pair is lost, biz = " + string + ", version = " + string2);
                } else if (!string4.equals(Base64.encodeToString(f.getPublic().getEncoded(), 2))) {
                    a0c.d("Util", "parseLocalKeysRecord public key record for encrypt does not match, biz = " + string);
                    return null;
                } else if (!string3.equals(Base64.encodeToString(f2.getPublic().getEncoded(), 2))) {
                    a0c.d("Util", "parseLocalKeysRecord public key record for sign does not match, biz = " + string);
                    return null;
                } else {
                    dvb dvb = new dvb();
                    synchronized (dvb.f3437a) {
                        dvb.b = string;
                        dvb.e = f2;
                        dvb.d = f;
                        dvb.c = string2;
                    }
                    a0c.a("Util", "parseLocalKeysRecord successfully read a record, biz = " + string + ", version = " + string2);
                    return dvb;
                }
            } catch (EncryptException | JSONException e) {
                c(context, string, string2);
                a0c.d("Util", "parseLocalKeysRecord failed to get key data. " + e);
            }
        } else {
            a0c.a("Util", "parseLocalKeysRecord the record that is no longer used, biz = " + string);
            c(context, string, string2);
        }
        return null;
    }

    public static n6n i(Context context, String str, String str2) {
        JSONObject jSONObject;
        String string;
        try {
            jSONObject = new JSONObject(str);
            string = jSONObject.getString("bizId");
        } catch (EncryptException | InvalidArgumentException | IOException | CertificateException | JSONException e) {
            a0c.d("Util", "restoreBizCertificate error parsing a record. " + e);
        }
        if (!string.equals(str2)) {
            a0c.a("Util", "restoreBizCertificate non-specified biz, get biz id = ".concat(string));
            return null;
        }
        long j = jSONObject.getLong("version");
        X509Certificate d = m93.d(Base64.decode(jSONObject.getString("cert4Sign"), 2));
        X509Certificate d2 = m93.d(Base64.decode(jSONObject.getString("cert4Encrypt"), 2));
        CertParameters.a aVar = new CertParameters.a();
        aVar.f474a = context;
        aVar.b(d);
        CertParameters a2 = aVar.a();
        CertParameters.a aVar2 = new CertParameters.a();
        aVar2.f474a = context;
        aVar2.b(d2);
        CertParameters a3 = aVar2.a();
        if (m93.a(a2) && m93.a(a3)) {
            n6n n6n = new n6n();
            synchronized (n6n.f7466a) {
                n6n.b = str2;
                n6n.c = d;
                n6n.d = d2;
                n6n.e = j;
            }
            a0c.a("Util", "restoreBizCertificate successfully read " + str2 + "(" + j + ") certificate.");
            return n6n;
        }
        return null;
    }

    public static void j(Context context, Set<String> set, y52 y52, long j) {
        SecretKey b = e05.b(context, "pki_sdk_all_bizCerts_alias_v2", "pki_sdk_biz_certs_sp");
        SharedPreferences sharedPreferences = context.getSharedPreferences("pki_sdk_biz_certs_sp", 0);
        if (j == -1 && sharedPreferences.getString("modifiedDate", "").equals("")) {
            j = System.currentTimeMillis();
        }
        SharedPreferences.Editor edit = sharedPreferences.edit();
        ArrayList arrayList = new ArrayList();
        for (String str : set) {
            try {
                String d = d(y52.c(str), b);
                if (d != null) {
                    edit.putString(str, d);
                    arrayList.add(d);
                }
            } catch (EncryptException | BizDataNotFoundException | InvalidArgumentException | CertificateEncodingException | JSONException e) {
                a0c.d("Util", "saveBizCertRecordInSP pack " + str + " record error. " + e);
            }
        }
        if (!arrayList.isEmpty()) {
            if (j != -1) {
                synchronized (y52.f12408a) {
                    y52.h = j;
                }
                try {
                    edit.putString("modifiedDate", f(String.valueOf(j), b));
                } catch (EncryptException | InvalidArgumentException | JSONException e2) {
                    a0c.d("Util", "saveBizCertRecordInSP encrypt upgrade time error. " + e2);
                }
            }
            edit.apply();
        }
    }

    public static String k(String... strArr) {
        StringBuilder sb = new StringBuilder();
        for (String str : strArr) {
            sb.append(str);
            sb.append(BuildHeader.CONNECT_CHAR);
        }
        sb.delete(sb.length() - 1, sb.length());
        return new String(sb);
    }

    public static void l(SharedPreferences sharedPreferences, HashMap hashMap) {
        if (hashMap.isEmpty()) {
            sharedPreferences.edit().clear().apply();
            return;
        }
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.clear();
        for (String str : hashMap.keySet()) {
            edit.putString(str, (String) hashMap.get(str));
        }
        edit.apply();
    }
}
