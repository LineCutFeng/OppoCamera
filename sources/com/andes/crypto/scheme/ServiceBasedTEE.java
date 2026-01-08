package com.andes.crypto.scheme;

import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.andes.crypto.api.AndesCryptoKit;
import com.andes.crypto.engine.EngineAesGCMCipher;
import com.andes.crypto.engine.EngineFileCipher;
import com.andes.crypto.engine.EngineTransCipher;
import com.andes.crypto.entity.ConfigureEntity;
import com.andes.crypto.exception.AuthException;
import com.andes.crypto.exception.SeException;
import com.andes.crypto.manager.se.a;
import com.andes.crypto.proto.AndesCryptoKitProto;
import com.google.protobuf.ByteString;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.j77;
import com.oplus.aiunit.vision.n8j;
import com.oplus.aiunit.vision.sul;
import com.oplus.aiunit.vision.udl;
import com.oplus.aiunit.vision.w83;
import com.oplus.aiunit.vision.xzb;
import java.io.InputStream;
import java.util.Arrays;

@Keep
/* loaded from: classes.dex */
public final class ServiceBasedTEE implements AndesCryptoKit {
    private static final int CIPHER_MATERIAL_LENGTH = 425;
    private static final String TAG = "ServiceBasedTEE";
    private final String mPublicKey;

    public ServiceBasedTEE(ConfigureEntity configureEntity) {
        if (configureEntity.getEnvironmentType() == null) {
            xzb.a(TAG, "init", "environmentType is null!");
            throw new AuthException("environmentType is null!");
        } else if (!TextUtils.isEmpty(configureEntity.getPublicKey())) {
            this.mPublicKey = configureEntity.getPublicKey();
            int i = sul.b;
            sul sul = sul.a.f10090a;
        } else {
            xzb.a(TAG, "init", "public key is null!");
            throw new AuthException("public key is null!");
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:41:0x0096  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00b0  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00e2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.andes.crypto.proto.AndesCryptoKitProto.CipherMaterial createCipherMaterial(byte[] r14, boolean r15) {
        /*
        // Method dump skipped, instructions count: 260
        */
        throw new UnsupportedOperationException("Method not decompiled: com.andes.crypto.scheme.ServiceBasedTEE.createCipherMaterial(byte[], boolean):com.andes.crypto.proto.AndesCryptoKitProto$CipherMaterial");
    }

    private AndesCryptoKitProto.CipherMaterial createGCMCipherMaterial(byte[] bArr) {
        byte[] h = w83.h(this.mPublicKey, bArr);
        if (h == null) {
            xzb.a(TAG, "createGCMCipherMaterial", "encrypt key by rsa failed!");
            return null;
        }
        int i = sul.b;
        byte[] b = sul.a.f10090a.b(bArr);
        if (b == null) {
            xzb.a(TAG, "createGCMCipherMaterial", "encrypt key by keystore failed!");
            return null;
        }
        AndesCryptoKitProto.CipherMaterial.b newBuilder = AndesCryptoKitProto.CipherMaterial.newBuilder();
        newBuilder.i(ByteString.copyFrom(h));
        newBuilder.j(ByteString.copyFrom(b));
        return newBuilder.build();
    }

    private byte[] decryptKey(@NonNull AndesCryptoKitProto.CipherMaterial cipherMaterial) {
        boolean z;
        byte[] bArr;
        boolean z2;
        if (Arrays.equals(cipherMaterial.getSECipherDEK().toByteArray(), new byte[64])) {
            int i = sul.b;
            return sul.a.f10090a.a(cipherMaterial.getTEECipherDEK().toByteArray());
        }
        byte[] byteArray = cipherMaterial.getSECipherDEK().toByteArray();
        byte[] byteArray2 = cipherMaterial.getSha256DEK().toByteArray();
        byte[] bArr2 = w83.f11598a;
        a aVar = new a();
        int d = aVar.d();
        if (d == -10001) {
            int i2 = 3;
            while (true) {
                int i3 = i2 - 1;
                if (i2 <= 0) {
                    break;
                }
                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                aVar = new a();
                d = aVar.d();
                if (d == 0) {
                    break;
                }
                i2 = i3;
            }
        }
        if (d == 0) {
            byte[] bArr3 = w83.f11598a;
            n8j a2 = aVar.a(byteArray, bArr3);
            int i4 = a2.f7489a;
            if (i4 == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                bArr = a2.b;
                if (!Arrays.equals(byteArray2, j77.a(bArr))) {
                    xzb.a("w83", "decryptKey", "the sha256 of the decrypted data by the se is incorrect!");
                    throw new SeException("the sha256 of the decrypted data by the se is incorrect");
                }
            } else {
                if (i4 == -10001) {
                    int i5 = 3;
                    while (true) {
                        int i6 = i5 - 1;
                        if (i5 <= 0) {
                            break;
                        }
                        try {
                            Thread.sleep(10);
                        } catch (InterruptedException e2) {
                            e2.printStackTrace();
                        }
                        a2 = new a().a(byteArray, bArr3);
                        if (a2.f7489a == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            bArr = a2.b;
                            if (!Arrays.equals(byteArray2, j77.a(bArr))) {
                                xzb.a("w83", "decryptKey", "the sha256 of the decrypted data by the se is incorrect!");
                                throw new SeException("the sha256 of the decrypted data by the se is incorrect");
                            }
                        } else {
                            i5 = i6;
                        }
                    }
                }
                xzb.a("w83", "decryptKey", "se error code is " + a2.f7489a);
                throw new SeException("se decryption error code:" + a2.f7489a);
            }
            return bArr;
        }
        xzb.a("w83", "decryptKey", "se error code is " + d);
        throw new SeException(bic.a("se error code:", d));
    }

    @Override // com.andes.crypto.api.AndesCryptoKit
    public EngineAesGCMCipher newEngineAesGCMCipher(byte[] bArr) {
        AndesCryptoKitProto.CipherMaterial cipherMaterial;
        if (bArr == null) {
            byte[] b = w83.b();
            if (b == null) {
                xzb.a(TAG, "newEngineAesGCMCipher", "create key failed!");
                return null;
            }
            cipherMaterial = createGCMCipherMaterial(b);
        } else {
            cipherMaterial = AndesCryptoKitProto.CipherMaterial.parseFrom(bArr);
        }
        if (cipherMaterial == null) {
            xzb.a(TAG, "newEngineAesGCMCipher", "cipher material is null!");
            return null;
        }
        int i = sul.b;
        byte[] a2 = sul.a.f10090a.a(cipherMaterial.getTEECipherDEK().toByteArray());
        if (a2 != null) {
            return new EngineAesGCMCipher(a2, cipherMaterial.toByteArray());
        }
        xzb.a(TAG, "newEngineAesGCMCipher", "decrypt key failed!");
        return null;
    }

    @Override // com.andes.crypto.api.AndesCryptoKit
    public EngineFileCipher newEngineFileCipher(int i, byte[] bArr, InputStream inputStream, int i2) {
        AndesCryptoKitProto.CipherMaterial cipherMaterial;
        if (i != 1) {
            if (bArr == null) {
                if (inputStream != null) {
                    byte[] bArr2 = new byte[425];
                    udl.a(inputStream, bArr2, 425);
                    bArr = bArr2;
                } else {
                    xzb.a(TAG, "newEngineFileCipher", "inputStream and cipherMaterial are null!");
                    throw new IllegalArgumentException("at least one of the inputStream and cipherMaterial must not be null!");
                }
            }
            cipherMaterial = AndesCryptoKitProto.CipherMaterial.parseFrom(bArr);
        } else if (bArr == null) {
            byte[] b = w83.b();
            if (b == null) {
                xzb.a(TAG, "newEngineFileCipher", "create key failed!");
                return null;
            }
            cipherMaterial = createCipherMaterial(b, false);
        } else {
            AndesCryptoKitProto.CipherMaterial.b builder = AndesCryptoKitProto.CipherMaterial.parseFrom(bArr).toBuilder();
            builder.h(ByteString.copyFrom(w83.d()));
            cipherMaterial = builder.build();
        }
        if (cipherMaterial == null) {
            xzb.a(TAG, "newEngineFileCipher", "cipher material is null!");
            return null;
        }
        byte[] decryptKey = decryptKey(cipherMaterial);
        if (decryptKey != null) {
            return new EngineFileCipher(i, cipherMaterial.toByteArray(), decryptKey, inputStream, i2);
        }
        xzb.a(TAG, "newEngineFileCipher", "decrypt key failed!");
        return null;
    }

    @Override // com.andes.crypto.api.AndesCryptoKit
    public EngineTransCipher newEngineTransCipher(int i, byte[] bArr, InputStream inputStream, boolean z) {
        AndesCryptoKitProto.CipherMaterial cipherMaterial;
        if (i != 1) {
            if (bArr == null) {
                if (inputStream != null) {
                    byte[] bArr2 = new byte[425];
                    udl.a(inputStream, bArr2, 425);
                    bArr = bArr2;
                } else {
                    xzb.a(TAG, "newEngineTransCipher", "inputStream and cipherMaterial are null!");
                    throw new IllegalArgumentException("at least one of the inputStream and cipherMaterial must not null!");
                }
            }
            cipherMaterial = AndesCryptoKitProto.CipherMaterial.parseFrom(bArr);
        } else if (bArr == null) {
            byte[] b = w83.b();
            if (b == null) {
                xzb.a(TAG, "newEngineTransCipher", "create key failed!");
                return null;
            }
            cipherMaterial = createCipherMaterial(b, z);
        } else {
            AndesCryptoKitProto.CipherMaterial.b builder = AndesCryptoKitProto.CipherMaterial.parseFrom(bArr).toBuilder();
            builder.h(ByteString.copyFrom(w83.d()));
            cipherMaterial = builder.build();
        }
        if (cipherMaterial == null) {
            xzb.a(TAG, "newEngineTransCipher", "cipher material is null!");
            return null;
        }
        byte[] decryptKey = decryptKey(cipherMaterial);
        if (decryptKey == null) {
            xzb.a(TAG, "newEngineTransCipher", "decrypt key failed!");
            return null;
        }
        try {
            return new EngineTransCipher(i, cipherMaterial.toByteArray(), decryptKey, cipherMaterial.getIV().toByteArray(), inputStream, z);
        } catch (UnsupportedOperationException e) {
            throw e;
        } catch (Exception e2) {
            e2.printStackTrace();
            xzb.a(TAG, "newEngineTransCipher", "new Engine failed!");
            return null;
        }
    }
}
