package com.oplus.aiunit.vision;

import com.allawn.cryptography.noiseprotocol.entity.NoiseCipherEnum;
import com.allawn.cryptography.noiseprotocol.entity.NoiseHashEnum;
import com.allawn.cryptography.noiseprotocol.entity.NonceModeEnum;
import com.allawn.cryptography.util.cbor.CborException;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.LinkedList;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* compiled from: SymmetricState.java */
/* loaded from: classes.dex */
public final class wkl {

    /* renamed from: a  reason: collision with root package name */
    public final ob3 f11733a;
    public boolean b;
    public byte[] c;
    public final byte[] d;
    public final MessageDigest e;

    public wkl(String str, NoiseCipherEnum noiseCipherEnum, NoiseHashEnum noiseHashEnum, NonceModeEnum nonceModeEnum) {
        Object obj = xkd.f12159a;
        if (noiseHashEnum == NoiseHashEnum.SHA256) {
            MessageDigest instance = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
            this.e = instance;
            int digestLength = instance.getDigestLength();
            this.c = new byte[digestLength];
            byte[] bArr = new byte[digestLength];
            this.d = bArr;
            this.b = false;
            this.f11733a = new ob3(noiseCipherEnum, nonceModeEnum);
            byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
            if (bytes.length <= digestLength) {
                System.arraycopy(bytes, 0, this.c, 0, bytes.length);
                byte[] bArr2 = this.c;
                Arrays.fill(bArr2, bytes.length, bArr2.length, (byte) 0);
            } else {
                instance.reset();
                instance.update(new byte[][]{bytes}[0]);
                this.c = instance.digest();
            }
            System.arraycopy(this.c, 0, bArr, 0, digestLength);
            return;
        }
        throw new NoSuchAlgorithmException("Unknown Noise hash algorithm name: " + noiseHashEnum.name());
    }

    public final byte[] a(byte[] bArr) {
        byte[] bArr2;
        Throwable th;
        ByteArrayInputStream byteArrayInputStream;
        CborException e;
        if (this.b) {
            byte[] bArr3 = this.c;
            nb3 nb3 = new nb3();
            ByteArrayInputStream byteArrayInputStream2 = null;
            try {
                try {
                    byteArrayInputStream = new ByteArrayInputStream(bArr);
                } catch (CborException e2) {
                    e = e2;
                }
            } catch (Throwable th2) {
                th = th2;
                byteArrayInputStream = byteArrayInputStream2;
            }
            try {
                r83 r83 = new r83(byteArrayInputStream);
                LinkedList linkedList = new LinkedList();
                while (true) {
                    z83 d = r83.d();
                    if (d != null) {
                        linkedList.add(d);
                    } else {
                        try {
                            break;
                        } catch (IOException e3) {
                            a0c.b("CborHelper", "createFromCborByteArray error. " + e3);
                        }
                    }
                }
                byteArrayInputStream.close();
                if (linkedList.size() == 1) {
                    z83 z83 = (z83) linkedList.get(0);
                    if (z83 instanceof x83) {
                        x83 x83 = (x83) z83;
                        if (x83.b("nonce")) {
                            nb3.f7516a = ((Integer) ((g93) x83.c("nonce")).b()).intValue();
                        }
                        if (x83.b("iv")) {
                            nb3.b = ((q83) x83.c("iv")).b();
                        }
                        if (x83.b("time")) {
                            nb3.c = ((Long) ((g93) x83.c("time")).b()).longValue();
                        }
                        if (x83.b("cipher")) {
                            nb3.d = ((q83) x83.c("cipher")).b();
                        }
                        bArr2 = this.f11733a.a(bArr3, nb3);
                    } else {
                        throw new CborException("Invalid major type value " + z83.f12880a);
                    }
                } else {
                    throw new CborException("Contains an inappropriate amount of data items " + linkedList.size());
                }
            } catch (CborException e4) {
                e = e4;
                byteArrayInputStream2 = byteArrayInputStream;
                throw new CborException(e);
            } catch (Throwable th3) {
                th = th3;
                if (byteArrayInputStream != null) {
                    try {
                        byteArrayInputStream.close();
                    } catch (IOException e5) {
                        a0c.b("CborHelper", "createFromCborByteArray error. " + e5);
                    }
                }
                throw th;
            }
        } else {
            bArr2 = bArr;
        }
        e(bArr);
        return bArr2;
    }

    public final byte[] b(byte[] bArr) {
        if (this.b) {
            nb3 c = this.f11733a.c(this.c, bArr);
            x83 x83 = new x83();
            int i = c.f7516a;
            if (i != -1) {
                x83.d("nonce", new g93((long) i));
            }
            byte[] bArr2 = c.b;
            if (bArr2 != null) {
                x83.d("iv", new q83(bArr2));
            }
            long j = c.c;
            if (j != -1) {
                x83.d("time", new g93(j));
            }
            byte[] bArr3 = c.d;
            if (bArr3 != null) {
                x83.d("cipher", new q83(bArr3));
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            new t83(byteArrayOutputStream).a(x83);
            bArr = byteArrayOutputStream.toByteArray();
        }
        e(bArr);
        return bArr;
    }

    public final void c(byte[] bArr, byte[] bArr2, int i, byte[]... bArr3) {
        int length = bArr3.length;
        int digestLength = this.e.getDigestLength();
        int i2 = digestLength + 1;
        byte[] bArr4 = new byte[i2];
        byte[] d = d(bArr, i, bArr2);
        bArr4[0] = 1;
        byte[] d2 = d(d, 1, bArr4);
        byte[] bArr5 = bArr3[0];
        System.arraycopy(d2, 0, bArr5, 0, bArr5.length);
        System.arraycopy(d2, 0, bArr4, 0, digestLength);
        if (length != 1) {
            bArr4[digestLength] = 2;
            byte[] d3 = d(d, i2, bArr4);
            byte[] bArr6 = bArr3[1];
            System.arraycopy(d3, 0, bArr6, 0, bArr6.length);
            System.arraycopy(d3, 0, bArr4, 0, digestLength);
            if (length != 2) {
                bArr4[digestLength] = 3;
                byte[] d4 = d(d, i2, bArr4);
                byte[] bArr7 = bArr3[2];
                System.arraycopy(d4, 0, bArr7, 0, bArr7.length);
                System.arraycopy(d4, 0, bArr4, 0, digestLength);
            }
        }
    }

    public final byte[] d(byte[] bArr, int i, byte[] bArr2) {
        MessageDigest messageDigest = this.e;
        if (messageDigest.getAlgorithm().equals(MessageDigestAlgorithms.SHA_256)) {
            Mac instance = Mac.getInstance("HmacSHA256");
            instance.init(new SecretKeySpec(bArr, "HmacSHA256"));
            instance.update(bArr2, 0, i);
            return instance.doFinal();
        }
        throw new NoSuchAlgorithmException("Hmac " + messageDigest.getAlgorithm() + " not found");
    }

    public final void e(byte[] bArr) {
        byte[][] bArr2 = {this.c, bArr};
        MessageDigest messageDigest = this.e;
        messageDigest.reset();
        for (int i = 0; i < 2; i++) {
            messageDigest.update(bArr2[i]);
        }
        this.c = messageDigest.digest();
    }

    public final void f(byte[] bArr) {
        ob3 ob3 = this.f11733a;
        byte[] bArr2 = new byte[ob3.e];
        byte[] bArr3 = this.d;
        c(bArr3, bArr, bArr.length, bArr3, bArr2);
        ob3.b = bArr2;
        ob3.f7965a = 0;
        this.b = true;
    }

    public final void g(byte[] bArr) {
        int digestLength = this.e.getDigestLength();
        ob3 ob3 = this.f11733a;
        int i = ob3.e;
        byte[] bArr2 = new byte[i];
        byte[] bArr3 = new byte[i];
        byte[] bArr4 = this.d;
        c(bArr4, bArr, bArr.length, bArr4, bArr2, bArr3);
        e(bArr2);
        if (i > digestLength) {
            byte[] bArr5 = new byte[digestLength];
            System.arraycopy(bArr3, 0, bArr5, 0, digestLength);
            bArr3 = bArr5;
        }
        ob3.b = bArr3;
        ob3.f7965a = 0;
        this.b = true;
    }
}
