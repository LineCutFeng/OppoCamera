package com.oplus.dmp.sdk.client;

import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.oplus.dmp.sdk.GlobalContext;
import com.oplus.dmp.sdk.common.Const;
import com.oplus.dmp.sdk.index.IndexProxy;
import com.oplus.dmp.sdk.search.engine.SearchProxy;
import java.util.Locale;

@Keep
/* loaded from: classes5.dex */
public class SearchClient {
    private static final String INDEX_FULL_NAME_FORMAT = "%s#%s";
    private static final String TAG = Const.getLogTag("DmpClient");
    private final int mApiVersion;
    private final IndexProxyFactory mIndexFactory;
    private final String mIndexFullName;
    private final String mIndexShortenName;
    private final String mPackageName;
    private final SearchProxyFactory mSearchFactory;

    public SearchClient(String str, int i) {
        this(GlobalContext.getPackageName(), str, i);
    }

    private String genRealIndexName(String str) {
        if (TextUtils.isEmpty(this.mPackageName)) {
            return str;
        }
        if (TextUtils.equals("com.oplus.dmp", this.mPackageName)) {
            return str;
        }
        return String.format(Locale.US, INDEX_FULL_NAME_FORMAT, this.mPackageName, str);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public String getIndexFullName() {
        return this.mIndexFullName;
    }

    @Nullable
    public IndexProxy getIndexProxy() {
        return this.mIndexFactory.create(this.mIndexFullName, this.mApiVersion);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public String getIndexShortenName() {
        return this.mIndexShortenName;
    }

    @Nullable
    public SearchProxy getSearchProxy() {
        return this.mSearchFactory.create(this, this.mIndexFullName, this.mApiVersion);
    }

    public SearchClient(String str, String str2, int i) {
        this.mPackageName = str;
        this.mApiVersion = i;
        this.mIndexShortenName = str2;
        this.mIndexFullName = genRealIndexName(str2);
        this.mIndexFactory = new IndexProxyFactory();
        this.mSearchFactory = new SearchProxyFactory();
    }
}
