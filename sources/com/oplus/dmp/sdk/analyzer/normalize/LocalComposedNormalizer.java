package com.oplus.dmp.sdk.analyzer.normalize;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.List;

/* loaded from: classes5.dex */
public class LocalComposedNormalizer implements INormalize {
    @NonNull
    private final List<INormalize> delegatedNormalizers;

    public LocalComposedNormalizer(int i) {
        this.delegatedNormalizers = NormalizeCreator.create(i);
    }

    @Override // com.oplus.dmp.sdk.analyzer.normalize.INormalize
    public String normalize(@NonNull String str) {
        for (INormalize iNormalize : this.delegatedNormalizers) {
            str = iNormalize.normalize(str);
            if (TextUtils.isEmpty(str)) {
                break;
            }
        }
        return str;
    }
}
