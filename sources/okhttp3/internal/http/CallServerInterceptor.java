package okhttp3.internal.http;

import com.google.common.net.HttpHeaders;
import com.oplus.aiunit.vision.be8;
import java.net.ProtocolException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Util;
import okhttp3.internal.connection.Exchange;
import okio.BufferedSink;
import okio.Okio;

/* compiled from: CallServerInterceptor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lokhttp3/internal/http/CallServerInterceptor;", "Lokhttp3/Interceptor;", "forWebSocket", "", "(Z)V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "okhttp4_extension_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes3.dex */
public final class CallServerInterceptor implements Interceptor {
    private final boolean forWebSocket;

    public CallServerInterceptor(boolean z) {
        this.forWebSocket = z;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) {
        Response.Builder builder;
        Response response;
        long j;
        boolean z;
        Intrinsics.checkNotNullParameter(chain, "chain");
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
        Exchange exchange$okhttp4_extension_release = realInterceptorChain.getExchange$okhttp4_extension_release();
        Intrinsics.checkNotNull(exchange$okhttp4_extension_release);
        Request request$okhttp4_extension_release = realInterceptorChain.getRequest$okhttp4_extension_release();
        RequestBody body = request$okhttp4_extension_release.body();
        long currentTimeMillis = System.currentTimeMillis();
        exchange$okhttp4_extension_release.writeRequestHeaders(request$okhttp4_extension_release);
        boolean z2 = true;
        Long l = null;
        if (!HttpMethod.permitsRequestBody(request$okhttp4_extension_release.method()) || body == null) {
            exchange$okhttp4_extension_release.noRequestBody();
            builder = null;
        } else {
            if (StringsKt__StringsJVMKt.equals("100-continue", request$okhttp4_extension_release.header(HttpHeaders.EXPECT), true)) {
                exchange$okhttp4_extension_release.flushRequest();
                builder = exchange$okhttp4_extension_release.readResponseHeaders(true);
                exchange$okhttp4_extension_release.responseHeadersStart();
                z = false;
            } else {
                z = true;
                builder = null;
            }
            if (builder != null) {
                exchange$okhttp4_extension_release.noRequestBody();
                if (!exchange$okhttp4_extension_release.getConnection$okhttp4_extension_release().isMultiplexed$okhttp4_extension_release()) {
                    exchange$okhttp4_extension_release.noNewExchangesOnConnection();
                }
            } else if (body.isDuplex()) {
                exchange$okhttp4_extension_release.flushRequest();
                body.writeTo(Okio.buffer(exchange$okhttp4_extension_release.createRequestBody(request$okhttp4_extension_release, true)));
            } else {
                BufferedSink buffer = Okio.buffer(exchange$okhttp4_extension_release.createRequestBody(request$okhttp4_extension_release, false));
                body.writeTo(buffer);
                buffer.close();
            }
            z2 = z;
        }
        if (body == null || !body.isDuplex()) {
            exchange$okhttp4_extension_release.finishRequest();
        }
        if (builder == null) {
            builder = exchange$okhttp4_extension_release.readResponseHeaders(false);
            Intrinsics.checkNotNull(builder);
            if (z2) {
                exchange$okhttp4_extension_release.responseHeadersStart();
                z2 = false;
            }
        }
        Response build = builder.request(request$okhttp4_extension_release).handshake(exchange$okhttp4_extension_release.getConnection$okhttp4_extension_release().handshake()).sentRequestAtMillis(currentTimeMillis).receivedResponseAtMillis(System.currentTimeMillis()).build();
        int code = build.code();
        if (code == 100) {
            Response.Builder readResponseHeaders = exchange$okhttp4_extension_release.readResponseHeaders(false);
            Intrinsics.checkNotNull(readResponseHeaders);
            if (z2) {
                exchange$okhttp4_extension_release.responseHeadersStart();
            }
            build = readResponseHeaders.request(request$okhttp4_extension_release).handshake(exchange$okhttp4_extension_release.getConnection$okhttp4_extension_release().handshake()).sentRequestAtMillis(currentTimeMillis).receivedResponseAtMillis(System.currentTimeMillis()).build();
            code = build.code();
        }
        exchange$okhttp4_extension_release.responseHeadersEnd(build);
        if (!this.forWebSocket || code != 101) {
            response = build.newBuilder().body(exchange$okhttp4_extension_release.openResponseBody(build)).build();
        } else {
            response = build.newBuilder().body(Util.EMPTY_RESPONSE).build();
        }
        if ((StringsKt__StringsJVMKt.equals("close", response.request().header(HttpHeaders.CONNECTION), true)) || (StringsKt__StringsJVMKt.equals("close", Response.header$default(response, HttpHeaders.CONNECTION, null, 2, null), true))) {
            exchange$okhttp4_extension_release.noNewExchangesOnConnection();
        }
        if (code == 204 || code == 205) {
            ResponseBody body2 = response.body();
            if (body2 != null) {
                j = body2.contentLength();
            } else {
                j = -1;
            }
            if (j > 0) {
                StringBuilder a2 = be8.a("HTTP ", code, " had non-zero Content-Length: ");
                ResponseBody body3 = response.body();
                if (body3 != null) {
                    l = Long.valueOf(body3.contentLength());
                }
                a2.append(l);
                throw new ProtocolException(a2.toString());
            }
        }
        return response;
    }
}
