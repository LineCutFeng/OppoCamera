package com.oplus.aiunit.vision;

import com.oplus.gallery.questionnaire.data.remote.BuildHeader;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import feedbackf.feedbackb;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes4.dex */
public final class reo {
    public static HashMap a(String str, String str2) {
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(str, "ts");
        Intrinsics.checkNotNullParameter(str2, TtmlNode.TAG_BODY);
        Intrinsics.checkNotNullParameter("/api-new/feedback/fms/upload-feedback", "path");
        HashMap hashMap = new HashMap();
        hashMap.put("ts", str);
        String str5 = "fbpw2cv3aa8jpyym7y5afawnwanweg1p";
        if (ita.f5629a == 0) {
            str3 = str5;
        } else {
            str3 = "fbtjppmuxp2bkohfiaztm0mv0naefwov";
        }
        hashMap.put("appId", str3);
        TreeMap treeMap = new TreeMap();
        StringBuilder sb = new StringBuilder();
        if (ita.f5629a != 0) {
            str5 = "fbtjppmuxp2bkohfiaztm0mv0naefwov";
        }
        treeMap.put("appId", str5);
        treeMap.put(TtmlNode.TAG_BODY, str2);
        treeMap.put("path", "/api-new/feedback/fms/upload-feedback");
        treeMap.put("ts", str);
        treeMap.put("urlParam", "");
        for (Map.Entry entry : treeMap.entrySet()) {
            sb.append((String) entry.getKey());
            sb.append("=");
            sb.append(StringsKt.trim((CharSequence) ((String) entry.getValue())).toString());
            sb.append(BuildHeader.CONNECT_CHAR);
        }
        sb.append("secret=");
        if (ita.f5629a == 0) {
            str4 = "0mrznnvl4wfpk0oph323crmv4aiega9r";
        } else {
            str4 = "epv8a2oae10h6gp4zdy9eliebn8siv6k";
        }
        sb.append(StringsKt.trim((CharSequence) str4).toString());
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "baseString.toString()");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
        String lowerCase = sb2.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        MessageDigest instance = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
        byte[] bytes = lowerCase.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        byte[] digest = instance.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(digest, "hash");
        hashMap.put(BuildHeader.SIGN, ArraysKt___ArraysKt.joinToString$default(digest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) feedbackb.feedbacka, 30, (Object) null));
        hashMap.put("x-fb-encrypt-algo", "v1");
        return hashMap;
    }
}
