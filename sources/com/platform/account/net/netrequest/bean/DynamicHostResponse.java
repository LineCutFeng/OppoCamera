package com.platform.account.net.netrequest.bean;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.mu7;

@Keep
/* loaded from: classes4.dex */
public class DynamicHostResponse {
    private String countryDomainMapping;
    private long refreshInterval;

    public String getCountryDomainMapping() {
        return this.countryDomainMapping;
    }

    public long getRefreshInterval() {
        return this.refreshInterval;
    }

    public void setCountryDomainMapping(String str) {
        this.countryDomainMapping = str;
    }

    public void setRefreshInterval(long j) {
        this.refreshInterval = j;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DynamicHostResponse{countryDomainMapping='");
        sb.append(this.countryDomainMapping);
        sb.append("', refreshInterval=");
        return mu7.a(sb, this.refreshInterval, '}');
    }
}
