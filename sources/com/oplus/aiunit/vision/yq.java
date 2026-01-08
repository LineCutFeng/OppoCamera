package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: AcCode222Interceptor.java */
/* loaded from: classes6.dex */
public final class yq extends wq {

    /* renamed from: a  reason: collision with root package name */
    public final Context f12665a;

    public yq(Context context) {
        this.f12665a = context;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        Object obj;
        Request request = chain.request();
        if (isIgnoreIntercept(request)) {
            s58.E("AcIntercept.Code222", "ignore intercept!");
            return chain.proceed(request);
        }
        Response proceed = chain.proceed(request);
        if (proceed == null || 222 != proceed.code()) {
            StringBuilder sb = new StringBuilder("not intercept!, response http code is: ");
            if (proceed != null) {
                obj = Integer.valueOf(proceed.code());
            } else {
                obj = "null";
            }
            sb.append(obj);
            s58.E("AcIntercept.Code222", sb.toString());
            return proceed;
        } else if (proceed.body() == null) {
            s58.E("AcIntercept.Code222", "Server Code 222 but body null return.");
            return proceed;
        } else {
            byte[] decode = Base64.decode(proceed.body().bytes(), 2);
            StringBuilder sb2 = new StringBuilder("");
            for (byte b : decode) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() == 1) {
                    hexString = "0".concat(hexString);
                }
                sb2.append(hexString);
            }
            String sb3 = sb2.toString();
            if (TextUtils.isEmpty(sb3)) {
                s58.E("AcIntercept.Code222", "decode key failed then return");
                return proceed;
            }
            Context context = this.f12665a;
            synchronized (bs.class) {
                if (!TextUtils.isEmpty(sb3)) {
                    s58.E("AcIntercept.Rsa", "setNetRequestRsaPublicKey success:" + Thread.currentThread());
                    SharedPreferences.Editor editor = sr.a(context).b;
                    editor.putString("key_rsa_pubkey", sb3);
                    editor.commit();
                    bs.b = false;
                }
            }
            s58.E("AcIntercept.Code222", "Server Code 222 create newRequest proceed request.");
            return chain.proceed(request.newBuilder().build());
        }
    }
}
