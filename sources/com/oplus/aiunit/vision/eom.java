package com.oplus.aiunit.vision;

import com.customer.feedback.sdk.model.RequestData;
import com.google.common.net.HttpHeaders;
import com.heytap.httpdns.dnsList.AddressInfo;
import com.oplus.aiunit.vision.glm;
import com.oplus.aiunit.vision.rnm;
import com.oplus.gallery.questionnaire.data.remote.BuildHeader;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.opmerge.OpMergeEffect;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Locale;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.Charsets;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* compiled from: TrackUploadRequest.kt */
/* loaded from: classes11.dex */
public final class eom extends by1 {
    public final snm c(String str, String str2) {
        boolean z;
        String str3;
        boolean z2;
        boolean z3;
        String str4;
        String d;
        Locale locale;
        Intrinsics.checkParameterIsNotNull(str, "uploadHost");
        Intrinsics.checkParameterIsNotNull(str2, "content");
        byte[] c = w90.c(str2);
        glm.b bVar = glm.v;
        bVar.getClass();
        long j = this.f2581a;
        Pair a2 = by1.a(glm.b.a(j).l.getSecond(), c);
        String str5 = (String) a2.getSecond();
        Intrinsics.checkParameterIsNotNull(str5, "iv");
        SecureRandom secureRandom = new SecureRandom();
        secureRandom.nextBytes(new byte[20]);
        bVar.getClass();
        String first = glm.b.a(j).l.getFirst();
        String valueOf = String.valueOf(secureRandom.nextInt(10000) + 1000);
        String valueOf2 = String.valueOf(System.currentTimeMillis() / ((long) 1000));
        HashMap hashMap = new HashMap();
        boolean z4 = true;
        if (first.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            hashMap.put("app_key", first);
        }
        a6f.o.getClass();
        rc2.e.getClass();
        KProperty kProperty = rc2.f9364a[0];
        int intValue = ((Number) rc2.d.getValue()).intValue();
        if (intValue == 1) {
            str3 = "o";
        } else if (intValue == 2) {
            str3 = "rm";
        } else if (intValue != 3) {
            str3 = "other";
        } else {
            str3 = OpMergeEffect.EFFECT_NAME;
        }
        if (str3.length() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            hashMap.put(RequestData.TYPE_BRAND, str3);
        }
        if (str5.length() > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            hashMap.put("iv", str5);
        }
        if (valueOf.length() <= 0) {
            z4 = false;
        }
        if (z4) {
            hashMap.put("nonce", valueOf);
        }
        hashMap.put(AddressInfo.COLUMN_TIMESTAMP, valueOf2);
        hashMap.put("sdk_version", String.valueOf(30420));
        byte[] bArr = (byte[]) a2.getFirst();
        bVar.getClass();
        String second = glm.b.a(j).l.getSecond();
        Intrinsics.checkParameterIsNotNull(hashMap, "paramMap");
        Intrinsics.checkParameterIsNotNull(second, "appSecret");
        String b = by1.b(hashMap);
        if (b == null) {
            Intrinsics.throwNpe();
        }
        Charset charset = Charsets.UTF_8;
        if (b != null) {
            byte[] bytes = b.getBytes(charset);
            Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
            if (bArr == null) {
                bArr = new byte[0];
            }
            byte[] c2 = w65.c(bytes, bArr);
            byte[] bytes2 = second.getBytes(charset);
            Intrinsics.checkExpressionValueIsNotNull(bytes2, "(this as java.lang.String).getBytes(charset)");
            byte[] c3 = w65.c(c2, bytes2);
            Intrinsics.checkParameterIsNotNull(c3, "bytes");
            try {
                MessageDigest instance = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
                instance.update(c3);
                byte[] digest = instance.digest();
                Intrinsics.checkExpressionValueIsNotNull(digest, "md.digest()");
                d = w90.d(digest);
                locale = Locale.getDefault();
                Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.getDefault()");
            } catch (Exception e) {
                i0c.d(tmm.f10424a, "TrackExt", sn4.a("SHA encode error: ", e), null, 12);
                str4 = null;
            }
            if (d != null) {
                str4 = d.toLowerCase(locale);
                Intrinsics.checkExpressionValueIsNotNull(str4, "(this as java.lang.String).toLowerCase(locale)");
                if (str4 == null) {
                    str4 = "";
                }
                HashMap hashMap2 = new HashMap();
                hashMap2.putAll(hashMap);
                hashMap2.put(BuildHeader.SIGN, str4);
                i0c.b(tmm.f10424a, "TrackUpload", "TrackUploadRequest sendRequest appId[" + j + "] sign[" + str4 + "] newParams=[" + hashMap2 + ']', null, 12);
                rnm.a aVar = new rnm.a();
                aVar.a(HttpHeaders.CONTENT_ENCODING, "gzip");
                aVar.a(HttpHeaders.CONTENT_TYPE, "text/json; charset=UTF-8");
                Intrinsics.checkParameterIsNotNull(hashMap2, "params");
                aVar.b.putAll(hashMap2);
                byte[] bArr2 = (byte[]) a2.getFirst();
                Intrinsics.checkParameterIsNotNull(bArr2, "value");
                aVar.d = bArr2;
                Intrinsics.checkParameterIsNotNull(str4, "value");
                aVar.f = str4;
                rnm.a.c(aVar);
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append("/v3_1/track/");
                boolean z5 = h79.f4943a;
                sb.append(j);
                rnm b2 = aVar.b(sb.toString());
                Intrinsics.checkParameterIsNotNull(b2, "trackRequest");
                return new qvd(j, b2).c();
            }
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        } else {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
    }
}
