package com.oplus.aiunit.vision;

import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.entity.NegotiationAlgorithmEnum;
import com.allawn.cryptography.exception.InvalidArgumentException;
import com.allawn.cryptography.noiseprotocol.entity.NoiseCipherEnum;
import com.allawn.cryptography.noiseprotocol.entity.NoiseDHEnum;
import com.allawn.cryptography.noiseprotocol.entity.NoiseHandshakeEnum;
import com.allawn.cryptography.noiseprotocol.entity.NoiseHashEnum;
import com.allawn.cryptography.noiseprotocol.entity.NonceModeEnum;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.PublicKey;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: NoiseUtil.java */
/* loaded from: classes.dex */
public final class xkd {

    /* renamed from: a  reason: collision with root package name */
    public static final Object f12159a = new Object();
    public static final Object b = new Object();

    /* compiled from: NoiseUtil.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f12160a;

        static {
            int[] iArr = new int[NegotiationAlgorithmEnum.values().length];
            f12160a = iArr;
            try {
                iArr[NegotiationAlgorithmEnum.NOISE_NK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12160a[NegotiationAlgorithmEnum.NOISE_KK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12160a[NegotiationAlgorithmEnum.NOISE_IK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12160a[NegotiationAlgorithmEnum.NOISE_IX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12160a[NegotiationAlgorithmEnum.NOISE_NN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static byte[] a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3;
        if (bArr.length > bArr2.length) {
            bArr3 = bArr;
        } else {
            bArr3 = bArr2;
        }
        if (bArr.length > bArr2.length) {
            bArr = bArr2;
        }
        byte[] bArr4 = new byte[bArr3.length];
        System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
        for (int i = 0; i < bArr.length; i++) {
            bArr4[i] = (byte) (bArr3[i] ^ bArr[i]);
        }
        return bArr4;
    }

    public static void b(KeyPair keyPair) {
        if (keyPair == null) {
            throw new InvalidKeyException("Missing application key");
        } else if (!keyPair.getPublic().getAlgorithm().equals("EC")) {
            throw new InvalidKeyException("Current scene only supports EC key, not " + keyPair.getPublic().getAlgorithm());
        }
    }

    public static void c(PublicKey publicKey) {
        if (publicKey == null) {
            throw new InvalidKeyException("Missing biz public key");
        } else if (!publicKey.getAlgorithm().equals("EC")) {
            throw new InvalidKeyException("Current scene only supports EC key, not " + publicKey.getAlgorithm() + ". Please specify the correct biz or biz public key");
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:105:0x01f7  */
    /* JADX WARNING: Removed duplicated region for block: B:164:0x0347  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0063  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0093  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0095  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0098  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x011c  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x018f  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x01c2  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x01d6  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.aiunit.vision.vkd d(com.oplus.aiunit.vision.a05 r22, java.lang.String r23, java.lang.String r24, com.oplus.aiunit.vision.bhd r25) {
        /*
        // Method dump skipped, instructions count: 864
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xkd.d(com.oplus.aiunit.vision.a05, java.lang.String, java.lang.String, com.oplus.aiunit.vision.bhd):com.oplus.aiunit.vision.vkd");
    }

    public static String e(NoiseHandshakeEnum noiseHandshakeEnum, NoiseDHEnum noiseDHEnum, NoiseCipherEnum noiseCipherEnum, NoiseHashEnum noiseHashEnum) {
        return "Noise_" + noiseHandshakeEnum.toString() + "_" + noiseDHEnum.getName() + "_" + noiseCipherEnum.toString() + "_" + noiseHashEnum.toString();
    }

    /* JADX WARNING: Removed duplicated region for block: B:38:0x00f2  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00f8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void f(com.oplus.aiunit.vision.on9 r11, org.json.JSONObject r12, java.lang.String r13) {
        /*
        // Method dump skipped, instructions count: 604
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xkd.f(com.oplus.aiunit.vision.on9, org.json.JSONObject, java.lang.String):void");
    }

    public static void g(on9 on9, JSONObject jSONObject, String str, vkd vkd) {
        Future c = t0m.c(new Runnable(jSONObject, str) { // from class: com.oplus.aiunit.vision.wkd
            public final /* synthetic */ JSONObject b;
            public final /* synthetic */ String c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                on9 on92 = on9.this;
                JSONObject jSONObject2 = this.b;
                try {
                    xkd.f(on92, jSONObject2, this.c);
                } catch (EncryptException | InvalidArgumentException | JSONException e) {
                    a0c.b("NoiseUtil", "handshake0 noise handshake error, biz is " + jSONObject2.optString("biz") + ". " + e);
                }
            }
        });
        boolean z = true;
        try {
            c.get(15, TimeUnit.SECONDS);
            bgo bgo = on9.o;
            if (bgo == null) {
                z = false;
            }
            if (z) {
                NonceModeEnum nonceModeEnum = NonceModeEnum.RANDOM_IV;
                ((ob3) bgo.f2363a).f = nonceModeEnum;
                ((ob3) bgo.b).f = nonceModeEnum;
                vkd.f = bgo;
                return;
            }
            throw new EncryptException("Noise negotiation error");
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            c.cancel(true);
            throw new TimeoutException(sn4.a("noise time out: ", e));
        }
    }

    public static void h(int i, int i2, byte[] bArr) {
        if (bArr.length - i2 >= 4) {
            int i3 = 0;
            while (i3 < 4) {
                int i4 = i3 + 1;
                bArr[i3 + i2] = (byte) ((i >> (32 - (i4 * 8))) & 255);
                i3 = i4;
            }
        }
    }

    public static boolean i(NegotiationAlgorithmEnum negotiationAlgorithmEnum) {
        int i = a.f12160a[negotiationAlgorithmEnum.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            return true;
        }
        return false;
    }

    public static void j(long j, byte[] bArr) {
        int i = 0;
        if (bArr.length - 0 >= 8) {
            while (i < 8) {
                int i2 = i + 1;
                bArr[i + 0] = (byte) ((int) ((j >> (64 - (i2 * 8))) & 255));
                i = i2;
            }
        }
    }
}
