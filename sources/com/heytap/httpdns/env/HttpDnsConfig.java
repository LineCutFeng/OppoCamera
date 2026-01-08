package com.heytap.httpdns.env;

import com.heytap.httpdns.domainUnit.DomainUnitEntity;
import com.oplus.aiunit.eraser.data.RequestParamConstant;
import com.oplus.aiunit.vision.d2a;
import com.oplus.aiunit.vision.irl;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HttpDnsConfig.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0012\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u001d\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0002\u0012\b\b\u0002\u0010!\u001a\u00020\u0002\u0012\b\b\u0002\u0010#\u001a\u00020\u0006\u0012\b\b\u0002\u0010%\u001a\u00020\u0006¢\u0006\u0004\b&\u0010'J\u0006\u0010\u0003\u001a\u00020\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\u0013\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001H\u0002R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R(\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00168\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0017\u0010\u001d\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\t\u001a\u0004\b\u001e\u0010\nR\u0017\u0010\u001f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\f\u001a\u0004\b \u0010\u000eR\u0017\u0010!\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\f\u001a\u0004\b\"\u0010\u000eR\u0017\u0010#\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b#\u0010\t\u001a\u0004\b$\u0010\nR\u0017\u0010%\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b%\u0010\t\u001a\u0004\b%\u0010\n¨\u0006("}, d2 = {"Lcom/heytap/httpdns/env/HttpDnsConfig;", "", "", DomainUnitEntity.COLUMN_AUG, "toString", "other", "", "equals", "isEnableDnUnitSet", "Z", "()Z", "regionUpper", "Ljava/lang/String;", "getRegionUpper", "()Ljava/lang/String;", "Lcom/oplus/aiunit/vision/d2a;", "ssoCallback", "Lcom/oplus/aiunit/vision/d2a;", "getSsoCallback", "()Lcom/oplus/aiunit/vision/d2a;", "setSsoCallback", "(Lcom/oplus/aiunit/vision/d2a;)V", "", "innerWhiteList", "Ljava/util/List;", "getInnerWhiteList", "()Ljava/util/List;", "setInnerWhiteList", "(Ljava/util/List;)V", "enableHttpDns", "getEnableHttpDns", "region", "getRegion", RequestParamConstant.PARAM_KEY_APP_VERSION, "getAppVersion", "enableDnUnit", "getEnableDnUnit", "isSyncUpdateDnsList", "<init>", "(ZLjava/lang/String;Ljava/lang/String;ZZ)V", "com.heytap.nearx.httpdns"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class HttpDnsConfig {
    private final String appVersion;
    private final boolean enableDnUnit;
    private final boolean enableHttpDns;
    private List<String> innerWhiteList;
    private final boolean isEnableDnUnitSet;
    private final boolean isSyncUpdateDnsList;
    private final String region;
    private final String regionUpper;
    private d2a ssoCallback;

    @JvmOverloads
    public HttpDnsConfig(boolean z) {
        this(z, null, null, false, false, 30, null);
    }

    public final String aug() {
        return "";
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof HttpDnsConfig)) {
            return super.equals(obj);
        }
        HttpDnsConfig httpDnsConfig = (HttpDnsConfig) obj;
        if (httpDnsConfig.enableHttpDns != this.enableHttpDns || !Intrinsics.areEqual(httpDnsConfig.region, this.region) || !Intrinsics.areEqual(httpDnsConfig.appVersion, this.appVersion) || httpDnsConfig.enableDnUnit != this.enableDnUnit) {
            return false;
        }
        return true;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final boolean getEnableDnUnit() {
        return this.enableDnUnit;
    }

    public final boolean getEnableHttpDns() {
        return this.enableHttpDns;
    }

    public final List<String> getInnerWhiteList() {
        return this.innerWhiteList;
    }

    public final String getRegion() {
        return this.region;
    }

    public final String getRegionUpper() {
        return this.regionUpper;
    }

    public final d2a getSsoCallback() {
        return null;
    }

    public final boolean isEnableDnUnitSet() {
        return this.isEnableDnUnitSet;
    }

    public final boolean isSyncUpdateDnsList() {
        return this.isSyncUpdateDnsList;
    }

    public final void setInnerWhiteList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.innerWhiteList = list;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("(enable=");
        sb.append(this.enableHttpDns);
        sb.append(",region=");
        sb.append(this.region);
        sb.append(",appVersion=");
        sb.append(this.appVersion);
        sb.append(",enableUnit=");
        sb.append(this.enableDnUnit);
        sb.append(",innerList=");
        return irl.a(sb, this.innerWhiteList, ')');
    }

    @JvmOverloads
    public HttpDnsConfig(boolean z, String str) {
        this(z, str, null, false, false, 28, null);
    }

    @JvmOverloads
    public HttpDnsConfig(boolean z, String str, String str2) {
        this(z, str, str2, false, false, 24, null);
    }

    @JvmOverloads
    public HttpDnsConfig(boolean z, String str, String str2, boolean z2) {
        this(z, str, str2, z2, false, 16, null);
    }

    @JvmOverloads
    public HttpDnsConfig(boolean z, String str, String str2, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(str, "region");
        Intrinsics.checkNotNullParameter(str2, RequestParamConstant.PARAM_KEY_APP_VERSION);
        this.enableHttpDns = z;
        this.region = str;
        this.appVersion = str2;
        this.enableDnUnit = z2;
        this.isSyncUpdateDnsList = z3;
        this.isEnableDnUnitSet = z2;
        if (str != null) {
            String upperCase = str.toUpperCase();
            Intrinsics.checkNotNullExpressionValue(upperCase, "(this as java.lang.String).toUpperCase()");
            this.regionUpper = upperCase;
            this.innerWhiteList = CollectionsKt.emptyList();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    public /* synthetic */ HttpDnsConfig(boolean z, String str, String str2, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? true : z2, (i & 16) != 0 ? false : z3);
    }

    public final void setSsoCallback(d2a d2a) {
    }
}
