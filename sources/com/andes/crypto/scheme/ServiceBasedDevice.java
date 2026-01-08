package com.andes.crypto.scheme;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.andes.crypto.api.AndesCryptoKit;
import com.andes.crypto.engine.EngineAesGCMCipher;
import com.andes.crypto.engine.EngineFileCipher;
import com.andes.crypto.entity.ConfigureEntity;
import com.andes.crypto.proto.AndesCryptoKitProto;
import com.google.protobuf.ByteString;
import com.oplus.aiunit.vision.sul;
import com.oplus.aiunit.vision.udl;
import com.oplus.aiunit.vision.w83;
import com.oplus.aiunit.vision.xzb;
import java.io.InputStream;

@Keep
/* loaded from: classes.dex */
public final class ServiceBasedDevice implements AndesCryptoKit {
    public static final int CIPHER_MATERIAL_LENGTH = 82;
    private static final String TAG = "ServiceBasedDevice";

    public ServiceBasedDevice(@NonNull ConfigureEntity configureEntity) {
        int i = sul.b;
        sul sul = sul.a.f10090a;
    }

    private AndesCryptoKitProto.CipherMaterial createCipherMaterial(byte[] bArr, boolean z) {
        int i;
        int i2 = sul.b;
        byte[] b = sul.a.f10090a.b(bArr);
        if (b == null) {
            xzb.a(TAG, "createCipherMaterial", "encrypt key by keystore failed!");
            return null;
        }
        AndesCryptoKitProto.CipherMaterial.b newBuilder = AndesCryptoKitProto.CipherMaterial.newBuilder();
        newBuilder.h(ByteString.copyFrom(w83.d()));
        newBuilder.j(ByteString.copyFrom(b));
        if (z) {
            i = 2;
        } else {
            i = 1;
        }
        newBuilder.g(i);
        return newBuilder.build();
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
            cipherMaterial = createCipherMaterial(b, false);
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
                    bArr = new byte[82];
                    udl.a(inputStream, bArr, 82);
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
        int i3 = sul.b;
        byte[] a2 = sul.a.f10090a.a(cipherMaterial.getTEECipherDEK().toByteArray());
        if (a2 != null) {
            return new EngineFileCipher(i, cipherMaterial.toByteArray(), a2, inputStream, i2);
        }
        xzb.a(TAG, "newEngineFileCipher", "decrypt key failed!");
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0063  */
    @Override // com.andes.crypto.api.AndesCryptoKit
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.andes.crypto.engine.EngineTransCipher newEngineTransCipher(int r10, byte[] r11, java.io.InputStream r12, boolean r13) {
        /*
            r9 = this;
            java.lang.String r0 = "newEngineTransCipher"
            r1 = 0
            r2 = 1
            if (r10 != r2) goto L_0x0039
            if (r11 != 0) goto L_0x001b
            byte[] r11 = com.oplus.aiunit.vision.w83.b()
            if (r11 != 0) goto L_0x0016
            java.lang.String r9 = com.andes.crypto.scheme.ServiceBasedDevice.TAG
            java.lang.String r10 = "create key failed!"
            com.oplus.aiunit.vision.xzb.a(r9, r0, r10)
            return r1
        L_0x0016:
            com.andes.crypto.proto.AndesCryptoKitProto$CipherMaterial r9 = r9.createCipherMaterial(r11, r13)
            goto L_0x0059
        L_0x001b:
            com.andes.crypto.proto.AndesCryptoKitProto$CipherMaterial r9 = com.andes.crypto.proto.AndesCryptoKitProto.CipherMaterial.parseFrom(r11)
            com.andes.crypto.proto.AndesCryptoKitProto$CipherMaterial$b r9 = r9.toBuilder()
            byte[] r11 = com.oplus.aiunit.vision.w83.d()
            com.google.protobuf.ByteString r11 = com.google.protobuf.ByteString.copyFrom(r11)
            r9.h(r11)
            if (r13 == 0) goto L_0x0031
            r2 = 2
        L_0x0031:
            r9.g(r2)
            com.andes.crypto.proto.AndesCryptoKitProto$CipherMaterial r9 = r9.build()
            goto L_0x0058
        L_0x0039:
            if (r11 != 0) goto L_0x0054
            if (r12 == 0) goto L_0x0045
            r9 = 82
            byte[] r11 = new byte[r9]
            com.oplus.aiunit.vision.udl.a(r12, r11, r9)
            goto L_0x0054
        L_0x0045:
            java.lang.String r9 = com.andes.crypto.scheme.ServiceBasedDevice.TAG
            java.lang.String r10 = "inputStream and cipherMaterial are null!"
            com.oplus.aiunit.vision.xzb.a(r9, r0, r10)
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r10 = "at least one of the inputStream and cipherMaterial must not null!"
            r9.<init>(r10)
            throw r9
        L_0x0054:
            com.andes.crypto.proto.AndesCryptoKitProto$CipherMaterial r9 = com.andes.crypto.proto.AndesCryptoKitProto.CipherMaterial.parseFrom(r11)
        L_0x0058:
            r11 = r1
        L_0x0059:
            if (r9 != 0) goto L_0x0063
            java.lang.String r9 = com.andes.crypto.scheme.ServiceBasedDevice.TAG
            java.lang.String r10 = "cipher material is null!"
            com.oplus.aiunit.vision.xzb.a(r9, r0, r10)
            return r1
        L_0x0063:
            if (r11 != 0) goto L_0x0075
            int r11 = com.oplus.aiunit.vision.sul.b
            com.oplus.aiunit.vision.sul r11 = com.oplus.aiunit.vision.sul.a.f10090a
            com.google.protobuf.ByteString r2 = r9.getTEECipherDEK()
            byte[] r2 = r2.toByteArray()
            byte[] r11 = r11.a(r2)
        L_0x0075:
            r5 = r11
            if (r5 != 0) goto L_0x0080
            java.lang.String r9 = com.andes.crypto.scheme.ServiceBasedDevice.TAG
            java.lang.String r10 = "decrypt key failed!"
            com.oplus.aiunit.vision.xzb.a(r9, r0, r10)
            return r1
        L_0x0080:
            com.andes.crypto.engine.EngineTransCipher r11 = new com.andes.crypto.engine.EngineTransCipher     // Catch: UnsupportedOperationException -> 0x00a2, Exception -> 0x0096
            byte[] r4 = r9.toByteArray()     // Catch: UnsupportedOperationException -> 0x00a2, Exception -> 0x0096
            com.google.protobuf.ByteString r9 = r9.getIV()     // Catch: UnsupportedOperationException -> 0x00a2, Exception -> 0x0096
            byte[] r6 = r9.toByteArray()     // Catch: UnsupportedOperationException -> 0x00a2, Exception -> 0x0096
            r2 = r11
            r3 = r10
            r7 = r12
            r8 = r13
            r2.<init>(r3, r4, r5, r6, r7, r8)     // Catch: UnsupportedOperationException -> 0x00a2, Exception -> 0x0096
            return r11
        L_0x0096:
            r9 = move-exception
            r9.printStackTrace()
            java.lang.String r9 = com.andes.crypto.scheme.ServiceBasedDevice.TAG
            java.lang.String r10 = "new Engine failed!"
            com.oplus.aiunit.vision.xzb.a(r9, r0, r10)
            return r1
        L_0x00a2:
            r9 = move-exception
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.andes.crypto.scheme.ServiceBasedDevice.newEngineTransCipher(int, byte[], java.io.InputStream, boolean):com.andes.crypto.engine.EngineTransCipher");
    }
}
