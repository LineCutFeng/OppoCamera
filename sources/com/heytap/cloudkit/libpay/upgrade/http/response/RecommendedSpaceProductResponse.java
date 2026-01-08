package com.heytap.cloudkit.libpay.upgrade.http.response;

import androidx.annotation.Keep;

@Keep
/* loaded from: classes6.dex */
public class RecommendedSpaceProductResponse extends SpaceProductBaseInfo {
    private Boolean hasMore;

    public Boolean getHasMore() {
        return this.hasMore;
    }

    public void setHasMore(Boolean bool) {
        this.hasMore = bool;
    }
}
