package com.atlas.statistic.util;

import androidx.annotation.NonNull;
import com.atlas.statistic.StatisticLog;
import java.security.SecureRandom;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SecurityKeysHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u000e\u001a\u00020\u00042\b\b\u0001\u0010\u000f\u001a\u00020\u0004H\u0007J\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u00042\b\b\u0001\u0010\u0011\u001a\u00020\u0004H\u0007J\b\u0010\u0012\u001a\u00020\nH\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8BX\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000b\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/atlas/statistic/util/SecurityKeysHelper;", "", "()V", "aes", "", "getAes", "()Ljava/lang/String;", "aes$delegate", "Lkotlin/Lazy;", "iV", "", "getIV", "()[B", "iV$delegate", "decrypt", "encryptText", "encrypt", "content", "generateRandom16byte", "KeKePay_Statistic_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes.dex */
public final class SecurityKeysHelper {
    public static final SecurityKeysHelper INSTANCE = new SecurityKeysHelper();
    private static final Lazy aes$delegate = LazyKt.lazy(SecurityKeysHelper$aes$2.INSTANCE);
    private static final Lazy iV$delegate = LazyKt.lazy(SecurityKeysHelper$iV$2.INSTANCE);

    private SecurityKeysHelper() {
    }

    @JvmStatic
    public static final String decrypt(@NonNull String str) {
        boolean z;
        Intrinsics.checkParameterIsNotNull(str, "encryptText");
        String aes = INSTANCE.getAes();
        boolean z2 = false;
        if (aes == null || aes.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (str.length() == 0) {
                z2 = true;
            }
            if (!z2) {
                try {
                    return AesKeyStoreHelper.INSTANCE.decryptBufferData(str);
                } catch (Exception e) {
                    StatisticLog.ERROR(e.getMessage());
                }
            }
        }
        return "";
    }

    @JvmStatic
    public static final String encrypt(@NonNull String str) {
        boolean z;
        Intrinsics.checkParameterIsNotNull(str, "content");
        String aes = INSTANCE.getAes();
        boolean z2 = false;
        if (aes == null || aes.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (str.length() == 0) {
                z2 = true;
            }
            if (!z2) {
                try {
                    return AesKeyStoreHelper.INSTANCE.encryptBufferData(str);
                } catch (Exception e) {
                    StatisticLog.ERROR(e.getMessage());
                }
            }
        }
        return "";
    }

    /* access modifiers changed from: private */
    public final byte[] generateRandom16byte() {
        byte[] bArr = new byte[16];
        new SecureRandom().nextBytes(bArr);
        return bArr;
    }

    private final String getAes() {
        return (String) aes$delegate.getValue();
    }

    private final byte[] getIV() {
        return (byte[]) iV$delegate.getValue();
    }
}
