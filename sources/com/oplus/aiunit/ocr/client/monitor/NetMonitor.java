package com.oplus.aiunit.ocr.client.monitor;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.google.gson.Gson;
import com.oplus.aiunit.vision.aw;
import com.oplus.aiunit.vision.lda;
import com.oplus.dmp.sdk.search.SearchProtocol;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.Connection;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.HttpUrl;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: NetMonitor.kt */
/* loaded from: classes7.dex */
public final class NetMonitor extends EventListener {
    private long callEndTime;
    private long callStartTime;
    private long connectEndTime;
    private long connectStartTime;
    private long dnsEndTime;
    private long dnsStartTime;
    private final MonitorResult mr;
    private final NetMonitorCallback netMonitorCallback;
    private final boolean openLog;
    private long requestBodyEndTime;
    private long requestBodyStartTime;
    private long requestHeadersEndTime;
    private long requestHeadersStartTime;
    private long responseBodyEndTime;
    private long responseBodyStartTime;
    private long responseHeadersEndTime;
    private long responseHeadersStartTime;
    private long secureConnectEndTime;
    private long secureConnectStartTime;

    public /* synthetic */ NetMonitor(NetMonitorCallback netMonitorCallback, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(netMonitorCallback, (i & 2) != 0 ? false : z);
    }

    private final void calculateTime() {
        this.mr.setDnsCost((int) (this.dnsEndTime - this.dnsStartTime));
        this.mr.setTcpCost((int) (this.secureConnectStartTime - this.connectStartTime));
        MonitorResult monitorResult = this.mr;
        long j = this.secureConnectEndTime;
        monitorResult.setTlsCost((int) (j - j));
        MonitorResult monitorResult2 = this.mr;
        monitorResult2.setConnectTotalCost(this.mr.getTlsCost() + monitorResult2.getTcpCost());
        this.mr.setRequestHeaderCost((int) (this.requestHeadersEndTime - this.requestHeadersStartTime));
        this.mr.setRequestBodyCost((int) (this.requestBodyEndTime - this.requestBodyStartTime));
        MonitorResult monitorResult3 = this.mr;
        monitorResult3.setRequestTotalCost(this.mr.getRequestBodyCost() + monitorResult3.getRequestHeaderCost());
        this.mr.setResponseHeaderCost((int) (this.responseHeadersEndTime - this.responseHeadersStartTime));
        this.mr.setResponseBodyCost((int) (this.responseBodyEndTime - this.responseBodyStartTime));
        MonitorResult monitorResult4 = this.mr;
        monitorResult4.setResponseTotalCost(this.mr.getResponseBodyCost() + monitorResult4.getResponseHeaderCost());
        this.mr.setCallCoat((int) (this.callEndTime - this.callStartTime));
    }

    private final void d(String str) {
        if (this.openLog) {
            Log.d("NetMonitor", str);
        }
    }

    private final void onEventError(Call call, IOException iOException) {
        calculateTime();
        this.netMonitorCallback.onError(call, this.mr, iOException);
    }

    @Override // okhttp3.EventListener
    public void callEnd(Call call) {
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        super.callEnd(call);
        this.callEndTime = System.currentTimeMillis();
        HttpUrl url = call.request().url();
        d("callEnd : " + url);
        calculateTime();
        this.netMonitorCallback.onSuccess(call, this.mr);
        String json = new Gson().toJson(this.mr);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        d(json);
    }

    @Override // okhttp3.EventListener
    public void callFailed(Call call, IOException iOException) {
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        Intrinsics.checkNotNullParameter(iOException, "ioe");
        super.callFailed(call, iOException);
        this.callEndTime = System.currentTimeMillis();
        d(lda.b("callFailed : ioe=", iOException.getLocalizedMessage()));
        onEventError(call, iOException);
    }

    @Override // okhttp3.EventListener
    public void callStart(Call call) {
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        super.callStart(call);
        this.callStartTime = System.currentTimeMillis();
        HttpUrl url = call.request().url();
        d("callStart : " + url);
        Request request = call.request();
        this.mr.setUrl(request.url().toString());
        this.mr.setRequestMethod(request.method());
        this.mr.setHttps(request.isHttps());
    }

    @Override // okhttp3.EventListener
    public void connectEnd(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        Intrinsics.checkNotNullParameter(inetSocketAddress, "inetSocketAddress");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        super.connectEnd(call, inetSocketAddress, proxy, protocol);
        this.connectEndTime = System.currentTimeMillis();
        d("connectEnd : inetSocketAddress=" + inetSocketAddress + "  proxy=" + proxy + "  protocol=" + protocol);
        this.mr.setProtocol(String.valueOf(protocol));
    }

    @Override // okhttp3.EventListener
    public void connectFailed(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException iOException) {
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        Intrinsics.checkNotNullParameter(inetSocketAddress, "inetSocketAddress");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        Intrinsics.checkNotNullParameter(iOException, "ioe");
        super.connectFailed(call, inetSocketAddress, proxy, protocol, iOException);
        this.callEndTime = System.currentTimeMillis();
        String localizedMessage = iOException.getLocalizedMessage();
        d("connectFailed : inetSocketAddress=" + inetSocketAddress + "  proxy=" + proxy + "  protocol=" + protocol + "  ioe=" + localizedMessage);
        this.mr.setProtocol(String.valueOf(protocol));
        onEventError(call, iOException);
    }

    @Override // okhttp3.EventListener
    public void connectStart(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
        boolean z;
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        Intrinsics.checkNotNullParameter(inetSocketAddress, "inetSocketAddress");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        super.connectStart(call, inetSocketAddress, proxy);
        this.connectStartTime = System.currentTimeMillis();
        d("connectStart :  inetSocketAddress=" + inetSocketAddress + "  proxy=" + proxy);
        MonitorResult monitorResult = this.mr;
        String hostAddress = inetSocketAddress.getAddress().getHostAddress();
        Intrinsics.checkNotNullExpressionValue(hostAddress, "getHostAddress(...)");
        monitorResult.setIp(hostAddress);
        this.mr.setPort(String.valueOf(inetSocketAddress.getPort()));
        MonitorResult monitorResult2 = this.mr;
        if (proxy.type() != Proxy.Type.DIRECT) {
            z = true;
        } else {
            z = false;
        }
        monitorResult2.setProxy(z);
    }

    @Override // okhttp3.EventListener
    public void connectionAcquired(Call call, Connection connection) {
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        Intrinsics.checkNotNullParameter(connection, "connection");
        super.connectionAcquired(call, connection);
        d("connectionAcquired :  connection=" + connection);
    }

    @Override // okhttp3.EventListener
    public void connectionReleased(Call call, Connection connection) {
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        Intrinsics.checkNotNullParameter(connection, "connection");
        super.connectionReleased(call, connection);
        d("connectionReleased :   connection=" + connection);
    }

    @Override // okhttp3.EventListener
    public void dnsEnd(Call call, String str, List<? extends InetAddress> list) {
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        Intrinsics.checkNotNullParameter(str, "domainName");
        Intrinsics.checkNotNullParameter(list, "inetAddressList");
        super.dnsEnd(call, str, list);
        this.dnsEndTime = System.currentTimeMillis();
        d("dnsEnd :  domainName=" + str + "  inetAddressList=" + list);
        this.mr.setDnsResult(list.toString());
    }

    @Override // okhttp3.EventListener
    public void dnsStart(Call call, String str) {
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        Intrinsics.checkNotNullParameter(str, "domainName");
        super.dnsStart(call, str);
        this.dnsStartTime = System.currentTimeMillis();
        d(lda.b("dnsStart :  domainName=", str));
    }

    public final long getCallEndTime() {
        return this.callEndTime;
    }

    public final long getCallStartTime() {
        return this.callStartTime;
    }

    public final long getConnectEndTime() {
        return this.connectEndTime;
    }

    public final long getConnectStartTime() {
        return this.connectStartTime;
    }

    public final long getDnsEndTime() {
        return this.dnsEndTime;
    }

    public final long getDnsStartTime() {
        return this.dnsStartTime;
    }

    public final long getRequestBodyEndTime() {
        return this.requestBodyEndTime;
    }

    public final long getRequestBodyStartTime() {
        return this.requestBodyStartTime;
    }

    public final long getRequestHeadersEndTime() {
        return this.requestHeadersEndTime;
    }

    public final long getRequestHeadersStartTime() {
        return this.requestHeadersStartTime;
    }

    public final long getResponseBodyEndTime() {
        return this.responseBodyEndTime;
    }

    public final long getResponseBodyStartTime() {
        return this.responseBodyStartTime;
    }

    public final long getResponseHeadersEndTime() {
        return this.responseHeadersEndTime;
    }

    public final long getResponseHeadersStartTime() {
        return this.responseHeadersStartTime;
    }

    public final long getSecureConnectEndTime() {
        return this.secureConnectEndTime;
    }

    public final long getSecureConnectStartTime() {
        return this.secureConnectStartTime;
    }

    @Override // okhttp3.EventListener
    public void requestBodyEnd(Call call, long j) {
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        super.requestBodyEnd(call, j);
        this.requestBodyEndTime = System.currentTimeMillis();
        d(aw.a("requestBodyEnd  byteCount=", j));
        this.mr.setRequestBodyByteCount(j);
    }

    @Override // okhttp3.EventListener
    public void requestBodyStart(Call call) {
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        super.requestBodyStart(call);
        this.requestBodyStartTime = System.currentTimeMillis();
        d("requestBodyStart");
    }

    @Override // okhttp3.EventListener
    public void requestFailed(Call call, IOException iOException) {
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        Intrinsics.checkNotNullParameter(iOException, "ioe");
        super.requestFailed(call, iOException);
        this.callEndTime = System.currentTimeMillis();
        d(lda.b("requestFailed :  ioe=", iOException.getLocalizedMessage()));
        onEventError(call, iOException);
    }

    @Override // okhttp3.EventListener
    public void requestHeadersEnd(Call call, Request request) {
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        Intrinsics.checkNotNullParameter(request, SearchProtocol.ARG_REQUEST);
        super.requestHeadersEnd(call, request);
        this.requestHeadersEndTime = System.currentTimeMillis();
        d("requestHeadersEnd : request=" + request);
    }

    @Override // okhttp3.EventListener
    public void requestHeadersStart(Call call) {
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        super.requestHeadersStart(call);
        this.requestHeadersStartTime = System.currentTimeMillis();
        d("requestHeadersStart");
    }

    @Override // okhttp3.EventListener
    public void responseBodyEnd(Call call, long j) {
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        super.responseBodyEnd(call, j);
        this.responseBodyEndTime = System.currentTimeMillis();
        d(aw.a("responseBodyEnd :  byteCount=", j));
        this.mr.setResponseBodyByteCount(j);
    }

    @Override // okhttp3.EventListener
    public void responseBodyStart(Call call) {
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        super.responseBodyStart(call);
        this.responseBodyStartTime = System.currentTimeMillis();
        d("responseBodyStart");
    }

    @Override // okhttp3.EventListener
    public void responseFailed(Call call, IOException iOException) {
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        Intrinsics.checkNotNullParameter(iOException, "ioe");
        super.responseFailed(call, iOException);
        this.callEndTime = System.currentTimeMillis();
        d(lda.b("responseFailed : ioe=", iOException.getLocalizedMessage()));
        onEventError(call, iOException);
    }

    @Override // okhttp3.EventListener
    public void responseHeadersEnd(Call call, Response response) {
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        Intrinsics.checkNotNullParameter(response, "response");
        super.responseHeadersEnd(call, response);
        this.responseHeadersEndTime = System.currentTimeMillis();
        d("responseHeadersEnd :  response=" + response);
        this.mr.setResponseCode(response.code());
    }

    @Override // okhttp3.EventListener
    public void responseHeadersStart(Call call) {
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        super.responseHeadersStart(call);
        this.responseHeadersStartTime = System.currentTimeMillis();
        d("responseHeadersStart");
    }

    @Override // okhttp3.EventListener
    public void secureConnectEnd(Call call, Handshake handshake) {
        String str;
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        super.secureConnectEnd(call, handshake);
        this.secureConnectEndTime = System.currentTimeMillis();
        d("secureConnectEnd :  handshake=" + handshake);
        MonitorResult monitorResult = this.mr;
        if (handshake == null || (str = handshake.toString()) == null) {
            str = "";
        }
        monitorResult.setTlsHandshakeInfo(str);
    }

    @Override // okhttp3.EventListener
    public void secureConnectStart(Call call) {
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        super.secureConnectStart(call);
        this.secureConnectStartTime = System.currentTimeMillis();
        d("secureConnectStart");
    }

    public final void setCallEndTime(long j) {
        this.callEndTime = j;
    }

    public final void setCallStartTime(long j) {
        this.callStartTime = j;
    }

    public final void setConnectEndTime(long j) {
        this.connectEndTime = j;
    }

    public final void setConnectStartTime(long j) {
        this.connectStartTime = j;
    }

    public final void setDnsEndTime(long j) {
        this.dnsEndTime = j;
    }

    public final void setDnsStartTime(long j) {
        this.dnsStartTime = j;
    }

    public final void setRequestBodyEndTime(long j) {
        this.requestBodyEndTime = j;
    }

    public final void setRequestBodyStartTime(long j) {
        this.requestBodyStartTime = j;
    }

    public final void setRequestHeadersEndTime(long j) {
        this.requestHeadersEndTime = j;
    }

    public final void setRequestHeadersStartTime(long j) {
        this.requestHeadersStartTime = j;
    }

    public final void setResponseBodyEndTime(long j) {
        this.responseBodyEndTime = j;
    }

    public final void setResponseBodyStartTime(long j) {
        this.responseBodyStartTime = j;
    }

    public final void setResponseHeadersEndTime(long j) {
        this.responseHeadersEndTime = j;
    }

    public final void setResponseHeadersStartTime(long j) {
        this.responseHeadersStartTime = j;
    }

    public final void setSecureConnectEndTime(long j) {
        this.secureConnectEndTime = j;
    }

    public final void setSecureConnectStartTime(long j) {
        this.secureConnectStartTime = j;
    }

    public NetMonitor(NetMonitorCallback netMonitorCallback, boolean z) {
        Intrinsics.checkNotNullParameter(netMonitorCallback, "netMonitorCallback");
        this.netMonitorCallback = netMonitorCallback;
        this.openLog = z;
        this.mr = new MonitorResult(null, null, null, null, false, null, null, false, null, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554431, null);
    }
}
