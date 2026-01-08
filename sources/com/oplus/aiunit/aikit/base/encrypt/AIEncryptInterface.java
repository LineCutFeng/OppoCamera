package com.oplus.aiunit.aikit.base.encrypt;

import android.content.Context;
import com.oplus.aiunit.aikit.base.http.HttpConstant.HttpConstant;
import java.io.File;
import java.util.Map;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* loaded from: classes6.dex */
public interface AIEncryptInterface {
    public static final MediaType MEDIA_TYPE_JSON = MediaType.parse(HttpConstant.JSON_MEDIA_TYPE);

    String decryptText(String str);

    String decryptText(ResponseBody responseBody);

    File encryptForFile(File file, Context context);

    RequestBody encryptText(String str, Map<String, String> map);

    void initEncrypt(EncryptConfig encryptConfig);
}
