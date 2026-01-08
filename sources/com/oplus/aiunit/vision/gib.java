package com.oplus.aiunit.vision;

import okhttp3.Response;
import okhttp3.ResponseBody;

/* compiled from: LabelGraphRequest.kt */
/* loaded from: classes9.dex */
public final class gib extends vvd<hib> {
    @Override // com.oplus.aiunit.vision.fka
    public final Object a(Response response) {
        ResponseBody responseBody;
        hib hib;
        String str;
        long currentTimeMillis = System.currentTimeMillis();
        if (response != null) {
            responseBody = response.body();
        } else {
            responseBody = null;
        }
        if (responseBody != null) {
            ResponseBody body = response.body();
            if (body != null) {
                str = body.string();
            } else {
                str = null;
            }
            hib = (hib) ydb.c(str, hib.class);
        } else {
            hib = null;
        }
        StringBuilder sb = new StringBuilder("parse time :");
        kg8 kg8 = kg8.f6299a;
        xn.c(currentTimeMillis, sb, "LabelGraphKeyResponseConvert", null);
        return hib;
    }
}
