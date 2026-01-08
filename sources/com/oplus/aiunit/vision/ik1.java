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
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.Charsets;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* compiled from: BalanceUploadRequest.kt */
/* loaded from: classes11.dex */
public final class ik1 extends by1 {
    public final snm c(String str, String str2) {
        boolean z;
        String str3;
        String str4;
        Object obj;
        Intrinsics.checkParameterIsNotNull(str, "uploadHost");
        Intrinsics.checkParameterIsNotNull(str2, "content");
        byte[] c = w90.c(str2);
        glm.v.getClass();
        long j = this.f2581a;
        Pair a2 = by1.a(glm.b.a(j).l.getFirst(), c);
        String str5 = (String) a2.getSecond();
        Intrinsics.checkParameterIsNotNull(str5, "iv");
        SecureRandom secureRandom = new SecureRandom();
        secureRandom.nextBytes(new byte[20]);
        String valueOf = String.valueOf(secureRandom.nextInt(10000) + 1000);
        String valueOf2 = String.valueOf(System.currentTimeMillis() / ((long) 1000));
        String str6 = j + valueOf + valueOf2 + "elYolMjjQdJY4yld";
        Intrinsics.checkParameterIsNotNull(str6, "$this$md5");
        boolean z2 = true;
        if (str6.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        String str7 = "";
        if (z) {
            str3 = str7;
        } else {
            byte[] bytes = str6.getBytes(Charsets.UTF_8);
            Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
            try {
                Result.Companion companion = Result.Companion;
                MessageDigest instance = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
                instance.update(bytes);
                byte[] digest = instance.digest();
                Intrinsics.checkExpressionValueIsNotNull(digest, "messageDigest.digest()");
                obj = Result.m99constructorimpl(w90.d(digest));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m102exceptionOrNullimpl(obj) != null) {
                obj = String.valueOf(new String(bytes, Charsets.UTF_8).hashCode());
            }
            str3 = (String) obj;
        }
        a6f.o.getClass();
        rc2.e.getClass();
        KProperty kProperty = rc2.f9364a[0];
        int intValue = ((Number) rc2.d.getValue()).intValue();
        if (intValue == 1) {
            str4 = "o";
        } else if (intValue == 2) {
            str4 = "rm";
        } else if (intValue != 3) {
            str4 = "other";
        } else {
            str4 = OpMergeEffect.EFFECT_NAME;
        }
        HashMap hashMapOf = MapsKt.hashMapOf(TuplesKt.to(RequestData.TYPE_BRAND, str4), TuplesKt.to("nonce", valueOf), TuplesKt.to(AddressInfo.COLUMN_TIMESTAMP, valueOf2), TuplesKt.to(BuildHeader.SIGN, str3), TuplesKt.to("sdk_version", String.valueOf(30420)), TuplesKt.to("module_id", String.valueOf(j)));
        if (str5.length() <= 0) {
            z2 = false;
        }
        if (z2) {
            hashMapOf.put("iv", str5);
        }
        String str8 = null;
        i0c.b(tmm.f10424a, "TrackBalance", "BalanceUploadRequest sendRequest appId[" + j + "] newParams=[" + hashMapOf + ']', null, 12);
        rnm.a aVar = new rnm.a();
        aVar.a(HttpHeaders.CONTENT_ENCODING, "gzip");
        aVar.a(HttpHeaders.CONTENT_TYPE, "text/json; charset=UTF-8");
        Intrinsics.checkParameterIsNotNull(hashMapOf, "params");
        aVar.b.putAll(hashMapOf);
        byte[] bArr = (byte[]) a2.getFirst();
        Intrinsics.checkParameterIsNotNull(bArr, "value");
        aVar.d = bArr;
        byte[] bArr2 = (byte[]) a2.getFirst();
        glm.v.getClass();
        String second = glm.b.a(j).l.getSecond();
        Intrinsics.checkParameterIsNotNull(hashMapOf, "paramMap");
        Intrinsics.checkParameterIsNotNull(second, "appSecret");
        String b = by1.b(hashMapOf);
        if (b == null) {
            Intrinsics.throwNpe();
        }
        Charset charset = Charsets.UTF_8;
        if (b != null) {
            byte[] bytes2 = b.getBytes(charset);
            Intrinsics.checkExpressionValueIsNotNull(bytes2, "(this as java.lang.String).getBytes(charset)");
            if (bArr2 == null) {
                bArr2 = new byte[0];
            }
            byte[] c2 = w65.c(bytes2, bArr2);
            Intrinsics.checkParameterIsNotNull(c2, "data");
            Intrinsics.checkParameterIsNotNull(second, "key");
            try {
                Mac instance2 = Mac.getInstance("HmacSHA1");
                Intrinsics.checkExpressionValueIsNotNull(instance2, "Mac.getInstance(\"HmacSHA1\")");
                Charset forName = Charset.forName("UTF-8");
                Intrinsics.checkExpressionValueIsNotNull(forName, "Charset.forName(charsetName)");
                byte[] bytes3 = second.getBytes(forName);
                Intrinsics.checkExpressionValueIsNotNull(bytes3, "(this as java.lang.String).getBytes(charset)");
                instance2.init(new SecretKeySpec(bytes3, instance2.getAlgorithm()));
                byte[] doFinal = instance2.doFinal(c2);
                Intrinsics.checkExpressionValueIsNotNull(doFinal, "mac.doFinal(data)");
                str8 = w90.d(doFinal);
            } catch (Exception e) {
                i0c.d(tmm.f10424a, "TrackExt", sn4.a("HMAC-SHA1 encode error: ", e), null, 12);
            }
            if (str8 != null) {
                str7 = str8;
            }
            Intrinsics.checkParameterIsNotNull(str7, "value");
            aVar.f = str7;
            rnm.a.c(aVar);
            rnm b2 = aVar.b(str + "/v3/balance/" + j);
            Intrinsics.checkParameterIsNotNull(b2, "trackRequest");
            return new qvd(j, b2).c();
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }
}
