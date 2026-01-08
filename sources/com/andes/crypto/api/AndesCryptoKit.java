package com.andes.crypto.api;

import androidx.annotation.Keep;
import com.andes.crypto.engine.EngineAesGCMCipher;
import com.andes.crypto.engine.EngineFileCipher;
import com.andes.crypto.engine.EngineTransCipher;
import java.io.InputStream;

@Keep
/* loaded from: classes.dex */
public interface AndesCryptoKit {
    EngineAesGCMCipher newEngineAesGCMCipher(byte[] bArr);

    EngineFileCipher newEngineFileCipher(int i, byte[] bArr, InputStream inputStream, int i2);

    EngineTransCipher newEngineTransCipher(int i, byte[] bArr, InputStream inputStream, boolean z);
}
