package com.oplus.aiunit.vision;

import com.oplus.aiunit.aikit.base.http.HttpConstant.HttpConstant;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* compiled from: HttpUtil.java */
/* loaded from: classes.dex */
public final class p1a {

    /* renamed from: a  reason: collision with root package name */
    public static final Pattern f8310a = Pattern.compile("([a-zA-Z0-9]([a-zA-Z0-9\\-]{0,61}[a-zA-Z0-9])?\\.)+[a-zA-Z]{2,6}");
    public static volatile OkHttpClient b;

    static {
        Pattern.compile("(https?|ftp|file)://[-A-Za-z0-9+&@#/%?=~_|!:,.;]+[-A-Za-z0-9+&@#/%=~_|]");
    }

    public static Response a(String str, String str2) {
        Request build = new Request.Builder().url(str).post(RequestBody.create(MediaType.parse(HttpConstant.JSON_MEDIA_TYPE), str2)).build();
        if (b == null) {
            synchronized (OkHttpClient.class) {
                if (b == null) {
                    b = new OkHttpClient();
                }
            }
        }
        return b.newCall(build).execute();
    }

    public static String b(String str, String str2) {
        if (str == null) {
            return null;
        }
        Matcher matcher = f8310a.matcher(str);
        if (matcher.find()) {
            return if3.a("https://", matcher.group(), str2);
        }
        return null;
    }
}
