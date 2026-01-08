package com.oplus.dmp.sdk.client;

import androidx.annotation.NonNull;
import com.oplus.dmp.sdk.analyzer.DefaultAnalyzer;
import com.oplus.dmp.sdk.analyzer.DefaultAnalyzerV2;
import com.oplus.dmp.sdk.analyzer.DefaultAnalyzerV3;
import com.oplus.dmp.sdk.analyzer.IAnalyzer;
import com.oplus.dmp.sdk.analyzer.local.LocalAnalyzer;
import com.oplus.dmp.sdk.analyzer.tokenizer.DefaultAnalyzerV4;
import com.oplus.dmp.sdk.analyzer.tokenizer.DefaultAnalyzerV5;
import com.oplus.dmp.sdk.common.log.Logger;

/* loaded from: classes5.dex */
public class AnalyzerFactory {
    private static final String TAG = "AnalyzerFactory";

    @NonNull
    public IAnalyzer create(int i) {
        if (i == 1) {
            return new DefaultAnalyzer();
        }
        if (i == 2) {
            Logger.i(TAG, "use default analyzer", new Object[0]);
            return new DefaultAnalyzerV2();
        } else if (i == 3) {
            Logger.i(TAG, "use default analyzer", new Object[0]);
            return new DefaultAnalyzerV3();
        } else if (i == 4) {
            Logger.i(TAG, "use default analyzer", new Object[0]);
            return new DefaultAnalyzerV4();
        } else if (i != 5) {
            LocalAnalyzer localAnalyzer = new LocalAnalyzer();
            localAnalyzer.useNormalize(true);
            return localAnalyzer;
        } else {
            Logger.i(TAG, "use default analyzer", new Object[0]);
            return new DefaultAnalyzerV5();
        }
    }
}
