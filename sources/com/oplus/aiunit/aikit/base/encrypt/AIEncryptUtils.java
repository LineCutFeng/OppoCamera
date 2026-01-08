package com.oplus.aiunit.aikit.base.encrypt;

import android.content.Context;
import com.oplus.aiunit.aikit.base.utils.LogUtil;
import java.io.File;
import java.util.Map;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* loaded from: classes6.dex */
public class AIEncryptUtils {
    private static final String TAG = "AIEncryptUtils";
    private static AIEncryptInterface mEncryptHandler;

    public static String decryptText(String str) {
        AIEncryptInterface aIEncryptInterface = mEncryptHandler;
        return aIEncryptInterface == null ? str : aIEncryptInterface.decryptText(str);
    }

    public static File encryptForFile(File file, Context context) {
        AIEncryptInterface aIEncryptInterface = mEncryptHandler;
        if (aIEncryptInterface == null) {
            return file;
        }
        return aIEncryptInterface.encryptForFile(file, context);
    }

    public static RequestBody encryptText(String str, Map<String, String> map) {
        AIEncryptInterface aIEncryptInterface = mEncryptHandler;
        if (aIEncryptInterface == null) {
            return RequestBody.create(str, AIEncryptInterface.MEDIA_TYPE_JSON);
        }
        return aIEncryptInterface.encryptText(str, map);
    }

    public static void initEncrypt(EncryptConfig encryptConfig) {
        AIEncryptInterface aIAllawnEncryptHandler;
        if (encryptConfig != null) {
            String encryptType = encryptConfig.getEncryptType();
            if (EncryptConfig.ENCRYPT_TYPE_KMS.equals(encryptType)) {
                aIAllawnEncryptHandler = new AIKmsEncryptHandler();
            } else if (EncryptConfig.ENCRYPT_TYPE_TEE.equals(encryptType)) {
                aIAllawnEncryptHandler = new AITeeEncryptHandler();
            } else if (EncryptConfig.ENCRYPT_TYPE_ALLAWN.equals(encryptType)) {
                aIAllawnEncryptHandler = new AIAllawnEncryptHandler();
            } else {
                return;
            }
            mEncryptHandler = aIAllawnEncryptHandler;
            aIAllawnEncryptHandler.initEncrypt(encryptConfig);
        }
    }

    public static String decryptText(ResponseBody responseBody) {
        AIEncryptInterface aIEncryptInterface = mEncryptHandler;
        if (aIEncryptInterface != null) {
            return aIEncryptInterface.decryptText(responseBody);
        }
        try {
            return responseBody.string();
        } catch (Exception e) {
            StringBuilder a2 = a.a("decryptText exception = ");
            a2.append(e.getMessage());
            LogUtil.e(TAG, a2.toString());
            e.printStackTrace();
            return "";
        }
    }
}
