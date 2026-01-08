package com.oplus.aiunit.vision;

import okhttp3.Response;
import okhttp3.ResponseBody;

/* compiled from: RestrictWatermarkMetadataRequest.kt */
/* loaded from: classes9.dex */
public final class w2j extends vvd<z2j> {
    @Override // com.oplus.aiunit.vision.fka
    public final Object a(Response response) {
        z2j z2j;
        ResponseBody body;
        String string;
        long currentTimeMillis = System.currentTimeMillis();
        if (response == null || (body = response.body()) == null || (string = body.string()) == null) {
            z2j = null;
        } else {
            z2j = (z2j) ydb.c(string, z2j.class);
        }
        kg8.c("RestrictWatermarkMetadataJsonResponseConvert", 3, new v2j(currentTimeMillis));
        return z2j;
    }
}
