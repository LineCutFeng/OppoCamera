package com.oplus.dmp.sdk.search.engine;

import android.database.Cursor;
import com.oplus.dmp.sdk.client.SearchClient;
import com.oplus.dmp.sdk.common.log.Logger;

/* loaded from: classes5.dex */
public class SearchProxyV2 extends SearchProxy {
    private static final String TAG = "SearchProxyV2";

    public SearchProxyV2(SearchClient searchClient, String str, int i) {
        super(searchClient, str, i);
    }

    public CustomCursor search(StandardSearchRequest standardSearchRequest) {
        standardSearchRequest.mIndex = this.mIndexName;
        standardSearchRequest.mApiVersion = this.mApiVersion;
        Cursor query = this.mConnector.query(BaseSearchProxy.SEARCH_PATH_CUSTOM_QUERY, getSearchBundle(standardSearchRequest));
        if (query != null && query.getColumnCount() > 0) {
            return new CustomCursor(query);
        }
        Logger.w(TAG, "query failed", new Object[0]);
        return null;
    }
}
