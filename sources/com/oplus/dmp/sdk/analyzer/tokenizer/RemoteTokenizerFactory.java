package com.oplus.dmp.sdk.analyzer.tokenizer;

import androidx.annotation.Nullable;

/* loaded from: classes5.dex */
public class RemoteTokenizerFactory {
    @Nullable
    public static IRemoteTokenizer create(String str) {
        IRemoteTokenizer fromValue = Normalizer.fromValue(str);
        if (fromValue != null) {
            return fromValue;
        }
        return Segmenter.fromValue(str);
    }
}
