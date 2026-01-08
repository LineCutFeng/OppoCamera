package com.oplus.aiunit.ocr.client.monitor;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.google.gson.Gson;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.ogc;
import com.oplus.aiunit.vision.rd5;
import com.oplus.aiunit.vision.u61;
import com.oplus.aiunit.vision.u8b;
import com.oplus.aiunit.vision.xdo;
import com.oplus.aiunit.vision.ydo;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.httpdns.IpInfo;

/* compiled from: MonitorResult.kt */
/* loaded from: classes7.dex */
public final class MonitorResult {
    private int callCoat;
    private int connectTotalCost;
    private int dnsCost;
    private String dnsResult;
    private String ip;
    private boolean isHttps;
    private boolean isProxy;
    private String netType;
    private String port;
    private String protocol;
    private long requestBodyByteCount;
    private int requestBodyCost;
    private int requestHeaderCost;
    private String requestMethod;
    private int requestTotalCost;
    private long responseBodyByteCount;
    private int responseBodyCost;
    private int responseCode;
    private int responseHeaderCost;
    private int responseTotalCost;
    private int tcpCost;
    private int tlsCost;
    private String tlsHandshakeInfo;
    private String ua;
    private String url;

    public MonitorResult() {
        this(null, null, null, null, false, null, null, false, null, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554431, null);
    }

    public final String component1() {
        return this.netType;
    }

    public final String component10() {
        return this.dnsResult;
    }

    public final String component11() {
        return this.tlsHandshakeInfo;
    }

    public final long component12() {
        return this.requestBodyByteCount;
    }

    public final long component13() {
        return this.responseBodyByteCount;
    }

    public final int component14() {
        return this.responseCode;
    }

    public final int component15() {
        return this.dnsCost;
    }

    public final int component16() {
        return this.tcpCost;
    }

    public final int component17() {
        return this.tlsCost;
    }

    public final int component18() {
        return this.connectTotalCost;
    }

    public final int component19() {
        return this.requestHeaderCost;
    }

    public final String component2() {
        return this.ua;
    }

    public final int component20() {
        return this.requestBodyCost;
    }

    public final int component21() {
        return this.requestTotalCost;
    }

    public final int component22() {
        return this.responseHeaderCost;
    }

    public final int component23() {
        return this.responseBodyCost;
    }

    public final int component24() {
        return this.responseTotalCost;
    }

    public final int component25() {
        return this.callCoat;
    }

    public final String component3() {
        return this.url;
    }

    public final String component4() {
        return this.requestMethod;
    }

    public final boolean component5() {
        return this.isHttps;
    }

    public final String component6() {
        return this.ip;
    }

    public final String component7() {
        return this.port;
    }

    public final boolean component8() {
        return this.isProxy;
    }

    public final String component9() {
        return this.protocol;
    }

    public final MonitorResult copy(String str, String str2, String str3, String str4, boolean z, String str5, String str6, boolean z2, String str7, String str8, String str9, long j, long j2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(str, "netType");
        Intrinsics.checkNotNullParameter(str2, "ua");
        Intrinsics.checkNotNullParameter(str3, MapBundleKey.MapObjKey.OBJ_URL);
        Intrinsics.checkNotNullParameter(str4, "requestMethod");
        Intrinsics.checkNotNullParameter(str5, IpInfo.COLUMN_IP);
        Intrinsics.checkNotNullParameter(str6, "port");
        Intrinsics.checkNotNullParameter(str7, "protocol");
        Intrinsics.checkNotNullParameter(str8, "dnsResult");
        Intrinsics.checkNotNullParameter(str9, "tlsHandshakeInfo");
        return new MonitorResult(str, str2, str3, str4, z, str5, str6, z2, str7, str8, str9, j, j2, i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MonitorResult)) {
            return false;
        }
        MonitorResult monitorResult = (MonitorResult) obj;
        if (Intrinsics.areEqual(this.netType, monitorResult.netType) && Intrinsics.areEqual(this.ua, monitorResult.ua) && Intrinsics.areEqual(this.url, monitorResult.url) && Intrinsics.areEqual(this.requestMethod, monitorResult.requestMethod) && this.isHttps == monitorResult.isHttps && Intrinsics.areEqual(this.ip, monitorResult.ip) && Intrinsics.areEqual(this.port, monitorResult.port) && this.isProxy == monitorResult.isProxy && Intrinsics.areEqual(this.protocol, monitorResult.protocol) && Intrinsics.areEqual(this.dnsResult, monitorResult.dnsResult) && Intrinsics.areEqual(this.tlsHandshakeInfo, monitorResult.tlsHandshakeInfo) && this.requestBodyByteCount == monitorResult.requestBodyByteCount && this.responseBodyByteCount == monitorResult.responseBodyByteCount && this.responseCode == monitorResult.responseCode && this.dnsCost == monitorResult.dnsCost && this.tcpCost == monitorResult.tcpCost && this.tlsCost == monitorResult.tlsCost && this.connectTotalCost == monitorResult.connectTotalCost && this.requestHeaderCost == monitorResult.requestHeaderCost && this.requestBodyCost == monitorResult.requestBodyCost && this.requestTotalCost == monitorResult.requestTotalCost && this.responseHeaderCost == monitorResult.responseHeaderCost && this.responseBodyCost == monitorResult.responseBodyCost && this.responseTotalCost == monitorResult.responseTotalCost && this.callCoat == monitorResult.callCoat) {
            return true;
        }
        return false;
    }

    public final int getCallCoat() {
        return this.callCoat;
    }

    public final int getConnectTotalCost() {
        return this.connectTotalCost;
    }

    public final int getDnsCost() {
        return this.dnsCost;
    }

    public final String getDnsResult() {
        return this.dnsResult;
    }

    public final String getIp() {
        return this.ip;
    }

    public final String getNetType() {
        return this.netType;
    }

    public final String getPort() {
        return this.port;
    }

    public final String getProtocol() {
        return this.protocol;
    }

    public final long getRequestBodyByteCount() {
        return this.requestBodyByteCount;
    }

    public final int getRequestBodyCost() {
        return this.requestBodyCost;
    }

    public final int getRequestHeaderCost() {
        return this.requestHeaderCost;
    }

    public final String getRequestMethod() {
        return this.requestMethod;
    }

    public final int getRequestTotalCost() {
        return this.requestTotalCost;
    }

    public final long getResponseBodyByteCount() {
        return this.responseBodyByteCount;
    }

    public final int getResponseBodyCost() {
        return this.responseBodyCost;
    }

    public final int getResponseCode() {
        return this.responseCode;
    }

    public final int getResponseHeaderCost() {
        return this.responseHeaderCost;
    }

    public final int getResponseTotalCost() {
        return this.responseTotalCost;
    }

    public final int getTcpCost() {
        return this.tcpCost;
    }

    public final int getTlsCost() {
        return this.tlsCost;
    }

    public final String getTlsHandshakeInfo() {
        return this.tlsHandshakeInfo;
    }

    public final String getUa() {
        return this.ua;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return Integer.hashCode(this.callCoat) + l65.a(this.responseTotalCost, l65.a(this.responseBodyCost, l65.a(this.responseHeaderCost, l65.a(this.requestTotalCost, l65.a(this.requestBodyCost, l65.a(this.requestHeaderCost, l65.a(this.connectTotalCost, l65.a(this.tlsCost, l65.a(this.tcpCost, l65.a(this.dnsCost, l65.a(this.responseCode, u8b.a(this.responseBodyByteCount, u8b.a(this.requestBodyByteCount, nl.b(this.tlsHandshakeInfo, nl.b(this.dnsResult, nl.b(this.protocol, rd5.a(this.isProxy, nl.b(this.port, nl.b(this.ip, rd5.a(this.isHttps, nl.b(this.requestMethod, nl.b(this.url, nl.b(this.ua, this.netType.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final boolean isHttps() {
        return this.isHttps;
    }

    public final boolean isProxy() {
        return this.isProxy;
    }

    public final void setCallCoat(int i) {
        this.callCoat = i;
    }

    public final void setConnectTotalCost(int i) {
        this.connectTotalCost = i;
    }

    public final void setDnsCost(int i) {
        this.dnsCost = i;
    }

    public final void setDnsResult(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dnsResult = str;
    }

    public final void setHttps(boolean z) {
        this.isHttps = z;
    }

    public final void setIp(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ip = str;
    }

    public final void setNetType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.netType = str;
    }

    public final void setPort(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.port = str;
    }

    public final void setProtocol(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.protocol = str;
    }

    public final void setProxy(boolean z) {
        this.isProxy = z;
    }

    public final void setRequestBodyByteCount(long j) {
        this.requestBodyByteCount = j;
    }

    public final void setRequestBodyCost(int i) {
        this.requestBodyCost = i;
    }

    public final void setRequestHeaderCost(int i) {
        this.requestHeaderCost = i;
    }

    public final void setRequestMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.requestMethod = str;
    }

    public final void setRequestTotalCost(int i) {
        this.requestTotalCost = i;
    }

    public final void setResponseBodyByteCount(long j) {
        this.responseBodyByteCount = j;
    }

    public final void setResponseBodyCost(int i) {
        this.responseBodyCost = i;
    }

    public final void setResponseCode(int i) {
        this.responseCode = i;
    }

    public final void setResponseHeaderCost(int i) {
        this.responseHeaderCost = i;
    }

    public final void setResponseTotalCost(int i) {
        this.responseTotalCost = i;
    }

    public final void setTcpCost(int i) {
        this.tcpCost = i;
    }

    public final void setTlsCost(int i) {
        this.tlsCost = i;
    }

    public final void setTlsHandshakeInfo(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tlsHandshakeInfo = str;
    }

    public final void setUa(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ua = str;
    }

    public final void setUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.url = str;
    }

    public final Object toJson() {
        return new Gson().toJson(this);
    }

    public String toString() {
        String str = this.netType;
        String str2 = this.ua;
        String str3 = this.url;
        String str4 = this.requestMethod;
        boolean z = this.isHttps;
        String str5 = this.ip;
        String str6 = this.port;
        boolean z2 = this.isProxy;
        String str7 = this.protocol;
        String str8 = this.dnsResult;
        String str9 = this.tlsHandshakeInfo;
        long j = this.requestBodyByteCount;
        long j2 = this.responseBodyByteCount;
        int i = this.responseCode;
        int i2 = this.dnsCost;
        int i3 = this.tcpCost;
        int i4 = this.tlsCost;
        int i5 = this.connectTotalCost;
        int i6 = this.requestHeaderCost;
        int i7 = this.requestBodyCost;
        int i8 = this.requestTotalCost;
        int i9 = this.responseHeaderCost;
        int i10 = this.responseBodyCost;
        int i11 = this.responseTotalCost;
        int i12 = this.callCoat;
        StringBuilder a2 = xdo.a("MonitorResult(netType=", str, ", ua=", str2, ", url=");
        ydo.a(a2, str3, ", requestMethod=", str4, ", isHttps=");
        a2.append(z);
        a2.append(", ip=");
        a2.append(str5);
        a2.append(", port=");
        a2.append(str6);
        a2.append(", isProxy=");
        a2.append(z2);
        a2.append(", protocol=");
        ydo.a(a2, str7, ", dnsResult=", str8, ", tlsHandshakeInfo=");
        a2.append(str9);
        a2.append(", requestBodyByteCount=");
        a2.append(j);
        ogc.b(a2, ", responseBodyByteCount=", j2, ", responseCode=");
        u61.b(a2, i, ", dnsCost=", i2, ", tcpCost=");
        u61.b(a2, i3, ", tlsCost=", i4, ", connectTotalCost=");
        u61.b(a2, i5, ", requestHeaderCost=", i6, ", requestBodyCost=");
        u61.b(a2, i7, ", requestTotalCost=", i8, ", responseHeaderCost=");
        u61.b(a2, i9, ", responseBodyCost=", i10, ", responseTotalCost=");
        a2.append(i11);
        a2.append(", callCoat=");
        a2.append(i12);
        a2.append(")");
        return a2.toString();
    }

    public MonitorResult(String str, String str2, String str3, String str4, boolean z, String str5, String str6, boolean z2, String str7, String str8, String str9, long j, long j2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(str, "netType");
        Intrinsics.checkNotNullParameter(str2, "ua");
        Intrinsics.checkNotNullParameter(str3, MapBundleKey.MapObjKey.OBJ_URL);
        Intrinsics.checkNotNullParameter(str4, "requestMethod");
        Intrinsics.checkNotNullParameter(str5, IpInfo.COLUMN_IP);
        Intrinsics.checkNotNullParameter(str6, "port");
        Intrinsics.checkNotNullParameter(str7, "protocol");
        Intrinsics.checkNotNullParameter(str8, "dnsResult");
        Intrinsics.checkNotNullParameter(str9, "tlsHandshakeInfo");
        this.netType = str;
        this.ua = str2;
        this.url = str3;
        this.requestMethod = str4;
        this.isHttps = z;
        this.ip = str5;
        this.port = str6;
        this.isProxy = z2;
        this.protocol = str7;
        this.dnsResult = str8;
        this.tlsHandshakeInfo = str9;
        this.requestBodyByteCount = j;
        this.responseBodyByteCount = j2;
        this.responseCode = i;
        this.dnsCost = i2;
        this.tcpCost = i3;
        this.tlsCost = i4;
        this.connectTotalCost = i5;
        this.requestHeaderCost = i6;
        this.requestBodyCost = i7;
        this.requestTotalCost = i8;
        this.responseHeaderCost = i9;
        this.responseBodyCost = i10;
        this.responseTotalCost = i11;
        this.callCoat = i12;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ MonitorResult(java.lang.String r29, java.lang.String r30, java.lang.String r31, java.lang.String r32, boolean r33, java.lang.String r34, java.lang.String r35, boolean r36, java.lang.String r37, java.lang.String r38, java.lang.String r39, long r40, long r42, int r44, int r45, int r46, int r47, int r48, int r49, int r50, int r51, int r52, int r53, int r54, int r55, int r56, kotlin.jvm.internal.DefaultConstructorMarker r57) {
        /*
        // Method dump skipped, instructions count: 289
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.ocr.client.monitor.MonitorResult.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, long, long, int, int, int, int, int, int, int, int, int, int, int, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
