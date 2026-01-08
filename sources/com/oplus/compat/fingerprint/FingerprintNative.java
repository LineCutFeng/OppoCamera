package com.oplus.compat.fingerprint;

import android.hardware.fingerprint.Fingerprint;
import androidx.annotation.RequiresApi;
import com.oplus.aiunit.vision.kbn;
import com.oplus.utils.reflect.RefClass;
import com.oplus.utils.reflect.RefMethod;

/* loaded from: classes7.dex */
public class FingerprintNative {
    private static final String COMPONENT_NAME = "android.hardware.fingerprint.Fingerprint";
    private static final String RESULT = "result";
    private static final String TAG = "FingerprintNative";
    private final Fingerprint mFingerprint;

    /* loaded from: classes7.dex */
    public static class a {
        private static RefMethod<Integer> getBiometricId;

        static {
            RefClass.load(a.class, "android.hardware.biometrics.BiometricAuthenticator$Identifier");
        }
    }

    private FingerprintNative(Fingerprint fingerprint) {
        this.mFingerprint = fingerprint;
    }

    private Fingerprint getFingerprint() {
        return this.mFingerprint;
    }

    @RequiresApi(api = 30)
    public int getBiometricId() {
        int i = kbn.f6254a;
        return ((Integer) a.getBiometricId.call(this.mFingerprint, new Object[0])).intValue();
    }
}
