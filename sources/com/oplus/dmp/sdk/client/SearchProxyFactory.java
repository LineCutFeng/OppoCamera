package com.oplus.dmp.sdk.client;

import androidx.annotation.Nullable;
import com.oplus.dmp.sdk.search.engine.SearchProxy;
import com.oplus.dmp.sdk.search.engine.SearchProxyV2;
import com.oplus.dmp.sdk.search.engine.SearchProxyV3;
import com.oplus.dmp.sdk.search.engine.SearchProxyV4;
import com.oplus.dmp.sdk.search.engine.SearchProxyV5;

/* loaded from: classes5.dex */
public class SearchProxyFactory {
    @Nullable
    public SearchProxy create(SearchClient searchClient, String str, int i) {
        if (i == 1) {
            return new SearchProxy(searchClient, str, i);
        }
        if (i == 2) {
            return new SearchProxyV2(searchClient, str, i);
        }
        if (i == 3) {
            return new SearchProxyV3(searchClient, str, i);
        }
        if (i == 4) {
            return new SearchProxyV4(searchClient, str, i);
        }
        if (i != 5) {
            return null;
        }
        return new SearchProxyV5(searchClient, str, i);
    }
}
