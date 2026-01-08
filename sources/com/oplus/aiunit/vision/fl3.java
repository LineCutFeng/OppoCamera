package com.oplus.aiunit.vision;

import android.util.Base64;
import com.heytap.cloudkit.libcommon.netrequest.annotation.CloudForceAllow;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* compiled from: CloudLimitInterceptor.java */
/* loaded from: classes6.dex */
public class fl3 extends yp3 {
    public final MediaType b = MediaType.parse("application/json; charset=UTF-8");

    public static boolean c(Request request) {
        CloudForceAllow cloudForceAllow = (CloudForceAllow) dk3.a(request, CloudForceAllow.class);
        if (cloudForceAllow != null) {
            return cloudForceAllow.value();
        }
        return false;
    }

    public final Response b(Request request, CloudBaseResponse cloudBaseResponse) {
        String json = this.f12654a.toJson(cloudBaseResponse);
        return new Response.Builder().body(ResponseBody.create(this.b, json)).request(request).header("CLOUD-KIT-OOS-DOWNLOAD", new String(Base64.encode(json.getBytes(), 2))).protocol(Protocol.HTTP_1_1).code(200).message("").build();
    }
}
