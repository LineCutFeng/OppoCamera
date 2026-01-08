package com.oplus.dmp.sdk.client;

import androidx.annotation.Nullable;

/* loaded from: classes5.dex */
public class SearchClientFactory {
    @Nullable
    public SearchClient create(String str, String str2, int i) {
        if (i == 1 || i == 2 || i == 3 || i == 4 || i == 5) {
            return new SearchClient(str, str2, i);
        }
        return null;
    }
}
