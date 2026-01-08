package com.oplus.aiunit.vision;

import com.google.gson.reflect.TypeToken;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* compiled from: IdPhotoDataConvert.kt */
/* loaded from: classes10.dex */
public final class vqa extends vvd<xqa> {
    @Override // com.oplus.aiunit.vision.fka
    public final Object a(Response response) {
        String str;
        ResponseBody body;
        if (response == null || (body = response.body()) == null) {
            str = null;
        } else {
            str = body.string();
        }
        return (xqa) ydb.b(str, new TypeToken<xqa>() { // from class: com.oplus.gallery.pictureeditorpage.app.aiidphoto.net.IdPhotoDataConvert$convert$1
        });
    }
}
