package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.google.common.net.HttpHeaders;
import okhttp3.Headers;
import okhttp3.Response;

/* compiled from: FileSizeResponseConvert.java */
/* loaded from: classes9.dex */
public final class fw7 extends vvd<a> {

    /* compiled from: FileSizeResponseConvert.java */
    /* loaded from: classes9.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public boolean f4305a;
        public long b;
    }

    @Override // com.oplus.aiunit.vision.fka
    public final Object a(Response response) {
        Headers headers = response.headers();
        kg8.e("FileSizeResponseConvert", "convert : headers:" + headers.toString(), null);
        if (response.body() == null) {
            return null;
        }
        a aVar = new a();
        aVar.f4305a = !TextUtils.isEmpty(response.header(HttpHeaders.ACCEPT_RANGES));
        aVar.b = response.body().contentLength();
        return aVar;
    }
}
