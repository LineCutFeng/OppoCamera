package com.oplus.aiunit.eraser.data;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.ByteArrayOutputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class RequestParamConstant {
    public static final String CALLBACK_METHOD_ONDATA = "callback_method_ondataavailable";
    public static final String CALLBACK_METHOD_ONERROR = "callback_method_onerror";
    public static final String CALLBACK_METHOD_ONFINISH = "callback_method_onfinish";
    public static final String CALLBACK_METHOD_ONSTART = "callback_method_onstart";
    public static final String CALLBACK_METHOD_ONSTOP = "callback_method_onstop";
    public static final String CALLBACK_METHOD_ONSUCCESS = "callback_method_onsuccess";
    public static final RequestParamConstant INSTANCE = new RequestParamConstant();
    public static final String KEY_LIVEPHOTO_ELIMINATION_CALLBACK_TYPE = "custom::livephoto_callback_type";
    public static final String KEY_LIVEPHOTO_ELIMINATION_METHOD = "custom::livephoto_method";
    public static final String METHOD_CANCEL_LIVEPHOTO_ELIMINATION = "method_cancel_livephoto_elimination";
    public static final String METHOD_INIT_LIVEPHOTO_ELIMINATION = "method_init_livephoto_elimination";
    public static final String METHOD_LIVEPHOTO_ELIMINATION = "method_livephoto_elimination";
    public static final String METHOD_RELEASE_LIVEPHOTO_ELIMINATION = "method_release_livephoto_elimination";
    public static final String PARAM_KEY_APP_PKG = "pkg";
    public static final String PARAM_KEY_APP_VERSION = "appVersion";
    public static final String PARAM_KEY_ERROR_CODE = "errorCode";
    public static final String PARAM_KEY_ERROR_REASON = "errorReason";
    public static final String PARAM_KEY_IMAGE = "image";
    public static final String PARAM_KEY_IMAGE_RESULT_URI = "imageResultUri";
    public static final String PARAM_KEY_IMAGE_URI = "imageUri";
    public static final String PARAM_KEY_JSON_SOURCE = "package::json_source";
    public static final String PARAM_KEY_LIVEPHOTO_STATUS = "livephoto_status";
    public static final String PARAM_KEY_PARCEL_FILE_DESCRIPTOR = "parcel_file_descriptor";
    public static final String PARAM_KEY_REQUEST_ID = "requestId";
    public static final String PARAM_KEY_TIMEOUT_VALUE = "timeoutValue";
    public static final String PARAM_KEY_VIDEO_BACK_URI = "videoBackUri";
    public static final String PARAM_KEY_VIDEO_URI = "videoUri";
    public static final int PROCESS_RESULT_CODE_SUCCESS = 0;

    public final Bitmap base64ToBitmap(String str) {
        boolean z;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        try {
            byte[] decode = Base64.getDecoder().decode(str);
            Intrinsics.checkNotNullExpressionValue(decode, "decode(...)");
            return BitmapFactory.decodeByteArray(decode, 0, decode.length);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
            return null;
        }
    }

    public final String bitmap2base64(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (bitmap != null) {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        }
        byte[] encode = Base64.getEncoder().encode(byteArrayOutputStream.toByteArray());
        Intrinsics.checkNotNullExpressionValue(encode, "encode(...)");
        Charset charset = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
        return new String(encode, charset);
    }
}
