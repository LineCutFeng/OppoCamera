package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.videoedit.data.VideoRatio;
import com.oplus.sharealbum.net.ApiResponse;
import java.io.IOException;
import java.net.UnknownHostException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MD5.java */
/* loaded from: classes6.dex */
public final class k2c {
    public k2c() {
        new VideoRatio();
    }

    public static final ApiResponse a(xv2 xv2) {
        ApiResponse apiResponse;
        nyi execute;
        Intrinsics.checkNotNullParameter(xv2, "<this>");
        int i = -1;
        try {
            execute = xv2.execute();
        } catch (IOException e) {
            if (e instanceof UnknownHostException) {
                i = -99999;
            }
            kg8.o("SharedAlbumHttpExt", "execute, Exception:" + e, null);
            apiResponse = new ApiResponse();
            apiResponse.setCode(i);
            String message = e.getMessage();
            if (message == null) {
                message = e.getLocalizedMessage();
            }
            apiResponse.setErrMsg(message);
        }
        if (execute.b()) {
            ApiResponse apiResponse2 = (ApiResponse) execute.b;
            if (apiResponse2 != null) {
                return apiResponse2;
            }
            ApiResponse apiResponse3 = new ApiResponse();
            apiResponse3.setCode(-1);
            apiResponse3.setErrMsg("response body is null");
            return apiResponse3;
        }
        apiResponse = new ApiResponse();
        apiResponse.setCode(execute.a());
        apiResponse.setErrMsg(execute.c());
        return apiResponse;
    }

    public static final void b(xv2 xv2, Function1 function1, Function2 function2) {
        Intrinsics.checkNotNullParameter(xv2, "<this>");
        Intrinsics.checkNotNullParameter(function1, "successCallback");
        Intrinsics.checkNotNullParameter(function2, "errorCallback");
        ApiResponse a2 = a(xv2);
        if (a2.isSuccess()) {
            function1.invoke(a2.getData());
        } else {
            function2.invoke(Integer.valueOf(a2.getCode()), a2.getErrMsg());
        }
    }
}
