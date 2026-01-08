package com.oplus.aiunit.aikit.base.encrypt;

import android.content.Context;
import com.andes.crypto.engine.EngineTransCipher;
import com.andes.crypto.entity.ConfigureEntity;
import com.andes.crypto.enums.EnvironmentType;
import com.andes.crypto.exception.AuthException;
import com.andes.crypto.exception.SeException;
import com.andes.crypto.scheme.ServiceBasedTEE;
import com.oplus.aiunit.aikit.base.utils.LogUtil;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Map;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* loaded from: classes6.dex */
public class AITeeEncryptHandler implements AIEncryptInterface {
    private static final int BLOCK_SIZE = 4096;
    private static final String TAG = "AndesCryptKit-Tee";
    private static byte[] mCipherMaterial;
    private static ServiceBasedTEE mTEEServiceAndesCryptKit;

    @Override // com.oplus.aiunit.aikit.base.encrypt.AIEncryptInterface
    public String decryptText(String str) {
        if (str == null) {
            LogUtil.e(TAG, "AndesCryptKit decryptText failed  responseBody null");
            return "";
        }
        try {
            LogUtil.d(TAG, "osec decrypt start: len(cipher) = " + str.length());
            byte[] decode = Base64.getDecoder().decode(str.getBytes(StandardCharsets.UTF_8));
            long currentTimeMillis = System.currentTimeMillis();
            EngineTransCipher newEngineTransCipher = mTEEServiceAndesCryptKit.newEngineTransCipher(2, null, new ByteArrayInputStream(decode), true);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[4096];
            while (true) {
                int read = newEngineTransCipher.read(bArr);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    byteArrayOutputStream.close();
                    newEngineTransCipher.close();
                    String str2 = new String(byteArrayOutputStream.toByteArray(), StandardCharsets.UTF_8);
                    LogUtil.d(TAG, "osec decrypt success: " + (System.currentTimeMillis() - currentTimeMillis) + "ms, len(result) = " + str2.length());
                    return str2;
                }
            }
        } catch (Exception e) {
            StringBuilder a2 = a.a("osec decrypt get exception = ");
            a2.append(e.getMessage());
            LogUtil.e(TAG, a2.toString());
            e.printStackTrace();
            return "";
        }
    }

    @Override // com.oplus.aiunit.aikit.base.encrypt.AIEncryptInterface
    public File encryptForFile(File file, Context context) {
        File file2 = new File(context.getCacheDir(), "temp");
        try {
            LogUtil.d(TAG, "teeEncryptBase64ForFile 加密, len(text): " + file.length());
            System.currentTimeMillis();
            EngineTransCipher newEngineTransCipher = mTEEServiceAndesCryptKit.newEngineTransCipher(1, mCipherMaterial, new FileInputStream(file), false);
            if (newEngineTransCipher == null) {
                return null;
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file2, false);
            byte[] bArr = new byte[4096];
            while (true) {
                int read = newEngineTransCipher.read(bArr);
                if (read != -1) {
                    fileOutputStream.write(bArr, 0, read);
                } else {
                    fileOutputStream.close();
                    newEngineTransCipher.close();
                    return file2;
                }
            }
        } catch (SeException | IOException e) {
            e.printStackTrace();
            LogUtil.e(TAG, "teeEncryptBase64ForFile encrypt failed " + e.toString());
            return null;
        }
    }

    @Override // com.oplus.aiunit.aikit.base.encrypt.AIEncryptInterface
    public RequestBody encryptText(String str, Map<String, String> map) {
        String str2;
        if (str.isEmpty()) {
            str2 = "encryptText failed text null";
        } else {
            try {
                LogUtil.i(TAG, "osec encrypt start, len(text): " + str.length());
                long currentTimeMillis = System.currentTimeMillis();
                EngineTransCipher newEngineTransCipher = mTEEServiceAndesCryptKit.newEngineTransCipher(1, mCipherMaterial, new ByteArrayInputStream(str.getBytes(StandardCharsets.UTF_8)), false);
                if (newEngineTransCipher == null) {
                    return RequestBody.create("", AIEncryptInterface.MEDIA_TYPE_JSON);
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[4096];
                while (true) {
                    int read = newEngineTransCipher.read(bArr);
                    if (read != -1) {
                        byteArrayOutputStream.write(bArr, 0, read);
                    } else {
                        byteArrayOutputStream.close();
                        newEngineTransCipher.close();
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        LogUtil.i(TAG, "osec encrypt success: " + (System.currentTimeMillis() - currentTimeMillis) + "ms, len(result):" + byteArray.length);
                        return RequestBody.create(new String(Base64.getEncoder().encode(byteArray), StandardCharsets.UTF_8), AIEncryptInterface.MEDIA_TYPE_JSON);
                    }
                }
            } catch (SeException | IOException e) {
                e.printStackTrace();
                str2 = "AndesCryptKit encrypt failed " + e.toString();
            }
        }
        LogUtil.e(TAG, str2);
        return RequestBody.create("", AIEncryptInterface.MEDIA_TYPE_JSON);
    }

    @Override // com.oplus.aiunit.aikit.base.encrypt.AIEncryptInterface
    public void initEncrypt(EncryptConfig encryptConfig) {
        initEncrypt(encryptConfig.getPublickKey());
    }

    private void initEncrypt(String str) {
        Throwable e;
        StringBuilder sb;
        if (str.isEmpty()) {
            LogUtil.i(TAG, "initEncrypt publicKey null");
            return;
        }
        try {
            mCipherMaterial = null;
            mTEEServiceAndesCryptKit = new ServiceBasedTEE(ConfigureEntity.newBuilder().setEnvironment(EnvironmentType.PRODUCT).setPublicKey(str).build());
            LogUtil.d(TAG, "AITool.resultKey() = " + str.length());
            LogUtil.d(TAG, "mTEEServiceAndesCryptKit = " + mTEEServiceAndesCryptKit);
            EngineTransCipher newEngineTransCipher = mTEEServiceAndesCryptKit.newEngineTransCipher(1, mCipherMaterial, new ByteArrayInputStream("".getBytes(StandardCharsets.UTF_8)), false);
            if (newEngineTransCipher == null) {
                LogUtil.e(TAG, "osec newEngineTransCipher null");
                return;
            }
            byte[] cipherMaterial = newEngineTransCipher.getCipherMaterial();
            mCipherMaterial = cipherMaterial;
            if (cipherMaterial == null) {
                LogUtil.d(TAG, "osec getCipherMaterial null");
            }
        } catch (AuthException e2) {
            e = e2;
            e.printStackTrace();
            sb = new StringBuilder("init AndesCryptKit failed ");
            sb.append(e.toString());
            LogUtil.e(TAG, sb.toString());
        } catch (SeException e3) {
            e = e3;
            e.printStackTrace();
            sb = new StringBuilder("init AndesCryptKit failed ");
            sb.append(e.toString());
            LogUtil.e(TAG, sb.toString());
        } catch (IOException e4) {
            e = e4;
            e.printStackTrace();
            sb = new StringBuilder("init AndesCryptKit failed ");
            sb.append(e.toString());
            LogUtil.e(TAG, sb.toString());
        }
    }

    @Override // com.oplus.aiunit.aikit.base.encrypt.AIEncryptInterface
    public String decryptText(ResponseBody responseBody) {
        if (responseBody == null) {
            LogUtil.e(TAG, "AndesCryptKit decryptText failed  responseBody null");
            return "";
        }
        try {
            String string = responseBody.string();
            LogUtil.d(TAG, "osec decrypt start: len(cipher) = " + string);
            byte[] decode = Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8));
            long currentTimeMillis = System.currentTimeMillis();
            EngineTransCipher newEngineTransCipher = mTEEServiceAndesCryptKit.newEngineTransCipher(2, null, new ByteArrayInputStream(decode), true);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[4096];
            while (true) {
                int read = newEngineTransCipher.read(bArr);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    byteArrayOutputStream.close();
                    newEngineTransCipher.close();
                    String str = new String(byteArrayOutputStream.toByteArray(), StandardCharsets.UTF_8);
                    LogUtil.d(TAG, "osec decrypt success: " + (System.currentTimeMillis() - currentTimeMillis) + "ms, len(result) = " + str);
                    return str;
                }
            }
        } catch (Exception e) {
            StringBuilder a2 = a.a("osec decrypt get exception = ");
            a2.append(e.getMessage());
            LogUtil.e(TAG, a2.toString());
            e.printStackTrace();
            return "";
        }
    }
}
