package com.oplus.aiunit.aikit.base.encrypt;

import android.content.Context;
import android.util.Log;
import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.entity.EncryptAlgorithmEnum;
import com.allawn.cryptography.entity.NegotiationAlgorithmEnum;
import com.oplus.aiunit.aikit.base.utils.GlobalInfoUtils;
import com.oplus.aiunit.aikit.base.utils.LogUtil;
import com.oplus.aiunit.aikit.base.utils.StdidUtil;
import com.oplus.aiunit.vision.c05;
import com.oplus.aiunit.vision.dfj;
import com.oplus.aiunit.vision.mzj;
import com.oplus.aiunit.vision.nz4;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* loaded from: classes6.dex */
public final class AIAllawnEncryptHandler implements AIEncryptInterface {
    private static final String CRYPTO_SCENE = "inference";
    public static final String TAG = "AndesCryptKit-Allawn";
    public static final Companion Companion = new Companion(null);
    private static final String CRYPTO_BIZ = "odin-ai";
    private static String bizKey = CRYPTO_BIZ;

    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final void initCrypto(String str, String str2, Context context) {
        boolean z;
        String str3;
        boolean z2 = false;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (str2.length() == 0) {
                z2 = true;
            }
            if (!z2 && context != null) {
                HashMap hashMap = new HashMap(1);
                hashMap.put(bizKey, str);
                ArrayList arrayList = new ArrayList(1);
                dfj dfj = new dfj();
                dfj.f3249a = CRYPTO_SCENE;
                dfj.c = NegotiationAlgorithmEnum.EC;
                dfj.b = EncryptAlgorithmEnum.AES_GCM_NOPADDING_256;
                dfj.f = true;
                dfj.e = true;
                dfj.d = 86400;
                arrayList.add(dfj);
                c05.a aVar = new c05.a(context);
                aVar.b = str2;
                aVar.c = hashMap;
                aVar.d = arrayList;
                nz4.c(new c05(aVar));
                str3 = "initCrypto end";
                LogUtil.i(TAG, str3);
            }
        }
        str3 = "initCrypto start";
        LogUtil.i(TAG, str3);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:31:0x002b */
    /* JADX DEBUG: Multi-variable search result rejected for r5v3, resolved type: com.oplus.aiunit.vision.mzj */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.oplus.aiunit.vision.mzj] */
    @Override // com.oplus.aiunit.aikit.base.encrypt.AIEncryptInterface
    public String decryptText(String str) {
        boolean z = true;
        if (str == null || str.length() == 0) {
            LogUtil.e(TAG, "response: message is empty");
            Intrinsics.checkNotNull(str);
            return str;
        }
        mzj mzj = StringsKt__StringsKt.contains$default(str, "cipher", false, 2, (Object) null);
        if (mzj != 0) {
            try {
                LogUtil.i(TAG, "response: message encrypted, start decrypt...");
                mzj = 0;
                try {
                    mzj = nz4.a(bizKey);
                    String b = mzj.b(str, CRYPTO_SCENE);
                    Intrinsics.checkNotNullExpressionValue(b, "decrypt(...)");
                    LogUtil.i(TAG, "response: decrypt jsonBody.length:  " + b.length());
                    if (b.length() != 0) {
                        z = false;
                    }
                    if (!z) {
                        nz4.d(mzj);
                        LogUtil.i(TAG, "decrypt crypto release session");
                        return b;
                    }
                    LogUtil.i(TAG, "jsonBody is empty.");
                    throw new RuntimeException("jsonBody is empty.");
                } catch (EncryptException unused) {
                    Log.i(TAG, "jsonBody decrypt error.");
                    throw new RuntimeException("jsonBody decrypt error.");
                }
            } catch (Throwable th) {
                if (mzj != 0) {
                    nz4.d(mzj);
                    LogUtil.i(TAG, "decrypt crypto release session");
                }
                throw th;
            }
        } else {
            LogUtil.e(TAG, "response: message not encrypted, quit decrypt...");
            return str;
        }
    }

    @Override // com.oplus.aiunit.aikit.base.encrypt.AIEncryptInterface
    public File encryptForFile(File file, Context context) {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.oplus.aiunit.aikit.base.encrypt.AIEncryptInterface
    public RequestBody encryptText(String str, Map<String, String> map) {
        boolean z;
        LogUtil.i(TAG, "jsonSource:" + str);
        try {
            mzj a2 = nz4.a(bizKey);
            LogUtil.i(TAG, "encryptJsonBody session");
            String c = a2.c(str, CRYPTO_SCENE);
            Intrinsics.checkNotNullExpressionValue(c, "encrypt(...)");
            LogUtil.i(TAG, "request: encrypt jsonBody.length:  " + c.length());
            boolean z2 = true;
            if (c.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                if (map != null) {
                    map.put("jsonBody", c);
                }
                String e = a2.e(CRYPTO_SCENE);
                Intrinsics.checkNotNullExpressionValue(e, "getHeader(...)");
                if (e.length() != 0) {
                    z2 = false;
                }
                if (!z2) {
                    if (map != null) {
                        map.put("cipherInfo", e);
                    }
                    return RequestBody.Companion.create(c, AIEncryptInterface.MEDIA_TYPE_JSON);
                }
                throw new RuntimeException("cipherInfo is empty.");
            }
            throw new RuntimeException("jsonBody is empty.");
        } catch (EncryptException unused) {
            LogUtil.i(TAG, "jsonBody encrypt error.");
            throw new RuntimeException("jsonBody encrypt error.");
        }
    }

    @Override // com.oplus.aiunit.aikit.base.encrypt.AIEncryptInterface
    public void initEncrypt(EncryptConfig encryptConfig) {
        boolean z;
        if (encryptConfig == null) {
            LogUtil.e(TAG, "config == null");
            return;
        }
        String hostName = encryptConfig.getHostName();
        String biz = encryptConfig.getBiz();
        Intrinsics.checkNotNullExpressionValue(biz, "getBiz(...)");
        if (biz.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            String biz2 = encryptConfig.getBiz();
            Intrinsics.checkNotNullExpressionValue(biz2, "getBiz(...)");
            bizKey = biz2;
        }
        Context appContext = GlobalInfoUtils.getAppContext();
        if (appContext == null) {
            LogUtil.e(TAG, "context == null");
            return;
        }
        String duid = StdidUtil.getDuid(appContext);
        Intrinsics.checkNotNull(hostName);
        initCrypto(hostName, duid, appContext);
    }

    @Override // com.oplus.aiunit.aikit.base.encrypt.AIEncryptInterface
    public String decryptText(ResponseBody responseBody) {
        if (responseBody != null) {
            return decryptText(responseBody.string());
        }
        LogUtil.e(TAG, "response: message is empty");
        return "";
    }
}
