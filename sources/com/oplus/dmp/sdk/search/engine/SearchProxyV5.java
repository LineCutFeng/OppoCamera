package com.oplus.dmp.sdk.search.engine;

import android.annotation.SuppressLint;
import android.database.Cursor;
import android.os.Bundle;
import com.google.common.net.HttpHeaders;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.dmp.sdk.GlobalContext;
import com.oplus.dmp.sdk.client.SearchClient;
import com.oplus.dmp.sdk.common.log.Logger;
import com.oplus.dmp.sdk.common.utils.GsonHelper;
import com.oplus.dmp.sdk.search.SearchProtocol;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class SearchProxyV5 extends SearchProxyV4 {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SearchProxyV5(SearchClient searchClient, String str, int i) {
        super(searchClient, str, i);
        Intrinsics.checkNotNullParameter(searchClient, "client");
        Intrinsics.checkNotNullParameter(str, "index");
    }

    public final Bundle getSearchBundle(MixSearchRequest mixSearchRequest) {
        Intrinsics.checkNotNullParameter(mixSearchRequest, SearchProtocol.ARG_REQUEST);
        String json = GsonHelper.toJson(mixSearchRequest);
        Bundle bundle = new Bundle();
        bundle.putString("resource", mixSearchRequest.getIndex());
        bundle.putString(SearchProtocol.ARG_REQUEST, json);
        bundle.putInt(BusinessConstants.API_VERSION_KEY, this.mApiVersion);
        bundle.putString("queryType", mixSearchRequest.getType());
        bundle.putString(BusinessConstants.REQUEST_TYPE, "MixSearchRequest");
        bundle.putString(BusinessConstants.CALLING_PACKAGE_KEY, GlobalContext.getPackageName());
        return bundle;
    }

    @SuppressLint({HttpHeaders.RANGE})
    public final Cursor preAIAskSearch(MixSearchRequest mixSearchRequest) {
        Intrinsics.checkNotNullParameter(mixSearchRequest, SearchProtocol.ARG_REQUEST);
        mixSearchRequest.setType("ai");
        Cursor query = this.mConnector.query(BaseSearchProxy.SEARCH_PATH_CUSTOM_QUERY, getSearchBundle(mixSearchRequest));
        if (query != null && query.getColumnCount() > 0) {
            return query;
        }
        Logger.w("SearchProxyV5", "query failed", new Object[0]);
        return null;
    }

    public final CustomCursor search(MixSearchRequest mixSearchRequest) {
        Intrinsics.checkNotNullParameter(mixSearchRequest, SearchProtocol.ARG_REQUEST);
        String str = this.mIndexName;
        Intrinsics.checkNotNullExpressionValue(str, "mIndexName");
        mixSearchRequest.setIndex(str);
        mixSearchRequest.setApiVersion(this.mApiVersion);
        Cursor query = this.mConnector.query(BaseSearchProxy.SEARCH_PATH_CUSTOM_QUERY, getSearchBundle(mixSearchRequest));
        if (query != null && query.getColumnCount() > 0) {
            return new CustomCursor(query);
        }
        Logger.w("SearchProxyV5", "query failed", new Object[0]);
        return null;
    }
}
