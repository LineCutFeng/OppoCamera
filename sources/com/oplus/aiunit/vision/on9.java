package com.oplus.aiunit.vision;

import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.noiseprotocol.entity.NoiseCipherEnum;
import com.allawn.cryptography.noiseprotocol.entity.NoiseDHEnum;
import com.allawn.cryptography.noiseprotocol.entity.NoiseHandshakeEnum;
import com.allawn.cryptography.noiseprotocol.entity.NoiseHashEnum;
import com.allawn.cryptography.noiseprotocol.entity.NonceModeEnum;
import com.oplus.aiunit.vision.nn9;
import java.security.AlgorithmParameters;
import java.security.InvalidKeyException;
import java.security.KeyException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;

/* compiled from: HandshakeState.java */
/* loaded from: classes.dex */
public final class on9 {
    public static final byte[] t = new byte[0];

    /* renamed from: a  reason: collision with root package name */
    public final NoiseHandshakeEnum f8124a;
    public final wkl b;
    public PrivateKey c;
    public PublicKey d;
    public byte[] e;
    public KeyPair f;
    public PublicKey g;
    public PublicKey h;
    public final short[] i;
    public boolean j;
    public final boolean k;
    public int l;
    public byte[] m;
    public final NoiseDHEnum n;
    public bgo o;
    public final int p;
    public final int q;
    public final int r;
    public final a s;

    /* compiled from: HandshakeState.java */
    /* loaded from: classes.dex */
    public static class a extends dei {
    }

    public on9(NoiseHandshakeEnum noiseHandshakeEnum, NoiseDHEnum noiseDHEnum, NoiseCipherEnum noiseCipherEnum, NoiseHashEnum noiseHashEnum, NonceModeEnum nonceModeEnum) {
        short[] sArr;
        try {
            this.f8124a = noiseHandshakeEnum;
            this.n = noiseDHEnum;
            switch (nn9.a.f7668a[noiseHandshakeEnum.ordinal()]) {
                case 1:
                    sArr = nn9.f7667a;
                    break;
                case 2:
                    sArr = nn9.b;
                    break;
                case 3:
                    sArr = nn9.c;
                    break;
                case 4:
                    sArr = nn9.d;
                    break;
                case 5:
                    sArr = nn9.e;
                    break;
                case 6:
                    sArr = nn9.f;
                    break;
                default:
                    sArr = null;
                    break;
            }
            this.i = sArr;
            if (sArr != null) {
                this.b = new wkl(xkd.e(noiseHandshakeEnum, noiseDHEnum, noiseCipherEnum, noiseHashEnum), noiseCipherEnum, noiseHashEnum, nonceModeEnum);
                this.k = true;
                this.j = true;
                this.l = 2;
                this.p = 1;
                this.q = 1;
                this.r = 1;
                this.s = new a();
                return;
            }
            throw new IllegalArgumentException("Handshake pattern is not recognized");
        } catch (NoSuchAlgorithmException e) {
            throw new EncryptException(e);
        }
    }

    public final byte[] a(PublicKey publicKey) {
        boolean z;
        if (publicKey != null) {
            int i = this.p;
            if (i != 5 && i != 6) {
                return publicKey.getEncoded();
            }
            if (publicKey instanceof ECPublicKey) {
                ECPublicKey eCPublicKey = (ECPublicKey) publicKey;
                EllipticCurve curve = eCPublicKey.getParams().getCurve();
                ECPoint w = eCPublicKey.getW();
                if (i == 5) {
                    z = true;
                } else {
                    z = false;
                }
                return c95.b(curve, w, z);
            }
            throw new InvalidKeyException("Only ec public key is supported");
        }
        throw new InvalidKeyException("Missing public key");
    }

    public final byte[] b(PrivateKey privateKey, PublicKey publicKey) {
        NoiseDHEnum noiseDHEnum = NoiseDHEnum.SECP256R1;
        NoiseDHEnum noiseDHEnum2 = this.n;
        if (noiseDHEnum2 == noiseDHEnum) {
            return r06.a(privateKey, publicKey);
        }
        throw new NoSuchAlgorithmException(noiseDHEnum2 + " not found");
    }

    public final KeyPair c() {
        String name = this.n.getName();
        KeyPairGenerator instance = KeyPairGenerator.getInstance("EC");
        instance.initialize(new ECGenParameterSpec(name), new SecureRandom());
        return instance.generateKeyPair();
    }

    public final byte[] d(PublicKey publicKey) {
        boolean z;
        int i = this.r;
        if (i != 5 && i != 6) {
            return publicKey.getEncoded();
        }
        if (publicKey instanceof ECPublicKey) {
            ECPublicKey eCPublicKey = (ECPublicKey) publicKey;
            EllipticCurve curve = eCPublicKey.getParams().getCurve();
            ECPoint w = eCPublicKey.getW();
            if (i == 5) {
                z = true;
            } else {
                z = false;
            }
            return c95.b(curve, w, z);
        }
        throw new InvalidKeyException("Only ec public key is supported");
    }

    public final byte[] e() {
        boolean z = false;
        int i = this.q;
        if (i == 2) {
            byte[] bArr = this.e;
            if (bArr != null) {
                return bArr;
            }
            PublicKey publicKey = this.d;
            if (publicKey != null) {
                return tt0.g(publicKey.getEncoded());
            }
            throw new InvalidKeyException("Missing local static public key");
        } else if (i == 3) {
            throw new InvalidKeyException("Missing local static certificate");
        } else if (i == 4) {
            throw new InvalidKeyException("Missing local static certificate");
        } else if (i == 5 || i == 6) {
            PublicKey publicKey2 = this.d;
            if (publicKey2 == null) {
                throw new InvalidKeyException("Missing local static public key");
            } else if (publicKey2 instanceof ECPublicKey) {
                if (i == 5) {
                    z = true;
                }
                ECPublicKey eCPublicKey = (ECPublicKey) publicKey2;
                return c95.b(eCPublicKey.getParams().getCurve(), eCPublicKey.getW(), z);
            } else {
                throw new InvalidKeyException("Only ec public key is supported");
            }
        } else {
            PublicKey publicKey3 = this.d;
            if (publicKey3 != null) {
                return publicKey3.getEncoded();
            }
            throw new InvalidKeyException("Missing local static public key");
        }
    }

    public final PublicKey f(int i, byte[] bArr) {
        if (i != 5 && i != 6) {
            return tr4.c("EC", bArr);
        }
        AlgorithmParameters instance = AlgorithmParameters.getInstance("EC");
        instance.init(new ECGenParameterSpec(this.n.getName()));
        return y57.a((ECParameterSpec) instance.getParameterSpec(ECParameterSpec.class), bArr).b();
    }

    public final PublicKey g(int i, byte[] bArr) {
        PublicKey publicKey;
        a aVar = this.s;
        if (i == 3) {
            X509Certificate d = m93.d(bArr);
            aVar.getClass();
            return d.getPublicKey();
        } else if (i == 4) {
            aVar.getClass();
            throw new CertificateException("Please set the check of certificate sn correctly");
        } else if (i != 2) {
            if (i == 5 || i == 6) {
                AlgorithmParameters instance = AlgorithmParameters.getInstance("EC");
                instance.init(new ECGenParameterSpec(this.n.getName()));
                publicKey = y57.a((ECParameterSpec) instance.getParameterSpec(ECParameterSpec.class), bArr).b();
            } else {
                publicKey = tr4.c("EC", bArr);
            }
            aVar.getClass();
            return publicKey;
        } else {
            aVar.getClass();
            throw new KeyException("Please set the check of public key id correctly");
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00d8, code lost:
        r5.j = true;
        r6 = r6.c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00dc, code lost:
        if (r6 == null) goto L_0x00e1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00de, code lost:
        r4.a(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00e4, code lost:
        if (r5.l < r0.length) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00e6, code lost:
        r5.o = i();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00ec, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x000d, code lost:
        continue;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h(com.oplus.aiunit.vision.myc r6) {
        /*
        // Method dump skipped, instructions count: 260
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.on9.h(com.oplus.aiunit.vision.myc):void");
    }

    public final bgo i() {
        wkl wkl = this.b;
        ob3 ob3 = wkl.f11733a;
        int i = ob3.e;
        byte[] bArr = new byte[i];
        byte[] bArr2 = new byte[i];
        wkl.c(wkl.d, new byte[0], 0, bArr, bArr2);
        NonceModeEnum nonceModeEnum = ob3.f;
        NoiseCipherEnum noiseCipherEnum = ob3.c;
        ob3 ob32 = new ob3(noiseCipherEnum, nonceModeEnum);
        ob32.b = bArr;
        ob32.f7965a = 0;
        ob3 ob33 = new ob3(noiseCipherEnum, ob3.f);
        ob33.b = bArr2;
        ob33.f7965a = 0;
        bgo bgo = new bgo(ob32, ob33);
        if (!this.k) {
            bgo.f2363a = (ob3) bgo.b;
            bgo.b = (ob3) bgo.f2363a;
        }
        return bgo;
    }
}
