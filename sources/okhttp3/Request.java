package okhttp3;

import androidx.exifinterface.media.ExifInterface;
import com.android.providers.downloads.Downloads;
import com.baidu.mapapi.http.wrapper.HttpManager;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.google.common.net.HttpHeaders;
import com.heytap.common.bean.NetworkType;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import com.oplus.aiunit.vision.if3;
import com.oplus.aiunit.vision.lci;
import com.oplus.aiunit.vision.nui;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.dmp.sdk.search.SearchProtocol;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.httpdns.IpInfo;
import okhttp3.internal.Util;
import okhttp3.internal.http.HttpMethod;

/* compiled from: Request.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u00019B\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0016\u0010\n\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f\u0012\u0004\u0012\u00020\u00010\u000b\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0017J\u000f\u0010\b\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0002\b*J\r\u0010\u0019\u001a\u00020\u001aH\u0007¢\u0006\u0002\b+J\b\u0010,\u001a\u0004\u0018\u00010\u0005J\u0010\u0010-\u001a\u0004\u0018\u00010\u00052\u0006\u0010.\u001a\u00020\u0005J\r\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\b/J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00122\u0006\u0010.\u001a\u00020\u0005J\r\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\b0J\u0006\u00101\u001a\u000202J\b\u00103\u001a\u0004\u0018\u00010\u0001J#\u00103\u001a\u0004\u0018\u0001H4\"\u0004\b\u0000\u001042\u000e\u00105\u001a\n\u0012\u0006\b\u0001\u0012\u0002H40\f¢\u0006\u0002\u00106J\b\u00107\u001a\u00020\u0005H\u0016J\r\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\b8R\u0015\u0010\b\u001a\u0004\u0018\u00010\t8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u001a8G¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001bR\u0013\u0010\r\u001a\u00020\u000e8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u001cR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u001dR\u0013\u0010\u0006\u001a\u00020\u00078\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u001eR\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u001dR\u0011\u0010\u001f\u001a\u00020 8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010!R\u0010\u0010\"\u001a\u0004\u0018\u00010\u001aX\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u0004\u001a\u00020\u00058\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u001dR\u0013\u0010\u0014\u001a\u00020\u00158\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010#R\u001b\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010$R\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u001d\"\u0004\b%\u0010&R$\u0010\n\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f\u0012\u0004\u0012\u00020\u00010\u000bX\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u0002\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010)¨\u0006:"}, d2 = {"Lokhttp3/Request;", "", MapBundleKey.MapObjKey.OBJ_URL, "Lokhttp3/HttpUrl;", "method", "", Downloads.Impl.RequestHeaders.URI_SEGMENT, "Lokhttp3/Headers;", TtmlNode.TAG_BODY, "Lokhttp3/RequestBody;", GalleryOpenProvider.COLUMN_TAGS, "", "Ljava/lang/Class;", "connectTimeout", "", "domain", IpInfo.COLUMN_IP, "protocols", "", "Lokhttp3/Protocol;", "networkType", "Lcom/heytap/common/bean/NetworkType;", "requestId", "(Lokhttp3/HttpUrl;Ljava/lang/String;Lokhttp3/Headers;Lokhttp3/RequestBody;Ljava/util/Map;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/heytap/common/bean/NetworkType;Ljava/lang/String;)V", "()Lokhttp3/RequestBody;", "cacheControl", "Lokhttp3/CacheControl;", "()Lokhttp3/CacheControl;", "()I", "()Ljava/lang/String;", "()Lokhttp3/Headers;", "isHttps", "", "()Z", "lazyCacheControl", "()Lcom/heytap/common/bean/NetworkType;", "()Ljava/util/List;", "setRequestId", "(Ljava/lang/String;)V", "getTags$okhttp4_extension_release", "()Ljava/util/Map;", "()Lokhttp3/HttpUrl;", "-deprecated_body", "-deprecated_cacheControl", "getRequestId", Downloads.Impl.RequestHeaders.COLUMN_HEADER, "name", "-deprecated_headers", "-deprecated_method", "newBuilder", "Lokhttp3/Request$Builder;", TriggerEvent.NOTIFICATION_TAG, ExifInterface.GPS_DIRECTION_TRUE, "type", "(Ljava/lang/Class;)Ljava/lang/Object;", "toString", "-deprecated_url", "Builder", "okhttp4_extension_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes3.dex */
public final class Request {
    private final RequestBody body;
    private final int connectTimeout;
    private final String domain;
    private final Headers headers;
    private final String ip;
    private CacheControl lazyCacheControl;
    private final String method;
    private final NetworkType networkType;
    private final List<Protocol> protocols;
    private String requestId;
    private final Map<Class<?>, Object> tags;
    private final HttpUrl url;

    /* compiled from: Request.kt */
    @Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010%\n\u0002\b\u000b\b\u0016\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\ba\u0010bB\u0011\b\u0010\u0012\u0006\u0010c\u001a\u00020.¢\u0006\u0004\ba\u0010dJ\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002J\u0006\u0010\u0006\u001a\u00020\u0005J\b\u0010\b\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\u0006\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0005H\u0016J\u0012\u0010\b\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0016J\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bJ\b\u0010\r\u001a\u0004\u0018\u00010\u0007J\u0012\u0010\u000e\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0012\u0010\r\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0016J\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011J\u0010\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0007H\u0016J\u0010\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0014H\u0016J\u0018\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007H\u0016J\u0018\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007H\u0016J\u0010\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0007H\u0016J\u0010\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001aH\u0016J\u0010\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001cH\u0016J\b\u0010\u001e\u001a\u00020\u0000H\u0016J\b\u0010\u001f\u001a\u00020\u0000H\u0016J\u0010\u0010\"\u001a\u00020\u00002\u0006\u0010!\u001a\u00020 H\u0016J\u0014\u0010#\u001a\u00020\u00002\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 H\u0017J\u0010\u0010$\u001a\u00020\u00002\u0006\u0010!\u001a\u00020 H\u0016J\u0010\u0010%\u001a\u00020\u00002\u0006\u0010!\u001a\u00020 H\u0016J\u001a\u0010&\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\u00072\b\u0010!\u001a\u0004\u0018\u00010 H\u0016J\u0012\u0010'\u001a\u00020\u00002\b\u0010'\u001a\u0004\u0018\u00010\u0001H\u0016J'\u0010+\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010(2\u000e\u0010*\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000)H\u0016¢\u0006\u0004\b+\u0010,J/\u0010'\u001a\u00020\u0000\"\u0004\b\u0000\u0010(2\u000e\u0010*\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000)2\b\u0010'\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b'\u0010-J\b\u0010/\u001a\u00020.H\u0016R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\u0010\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u0010&\u001a\u00020\u00078\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b&\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010\u001b\u001a\u00020:8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R$\u0010!\u001a\u0004\u0018\u00010 8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b!\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010\u0006\u001a\u00020\u00058\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\b\u00105\u001a\u0004\bJ\u00107\"\u0004\bK\u00109R$\u0010\r\u001a\u0004\u0018\u00010\u00078\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\r\u00105\u001a\u0004\bL\u00107\"\u0004\bM\u00109R*\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010\f\u001a\u00020\u000b8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\f\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR$\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\u000e\u00105\u001a\u0004\bX\u00107\"\u0004\bY\u00109R2\u0010[\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030)\u0012\u0004\u0012\u00020\u00010Z8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`¨\u0006e"}, d2 = {"Lokhttp3/Request$Builder;", "", "", "Lokhttp3/Protocol;", "protocols", "", "connectTimeout", "", "domain", RequestParamConstant.PARAM_KEY_TIME_OUT, "host", "Lcom/heytap/common/bean/NetworkType;", "networkType", IpInfo.COLUMN_IP, "requestId", "Lokhttp3/HttpUrl;", MapBundleKey.MapObjKey.OBJ_URL, "Lcom/oplus/aiunit/vision/lci;", "config", "quicConfig", "Ljava/net/URL;", "name", "value", Downloads.Impl.RequestHeaders.COLUMN_HEADER, "addHeader", "removeHeader", "Lokhttp3/Headers;", Downloads.Impl.RequestHeaders.URI_SEGMENT, "Lokhttp3/CacheControl;", "cacheControl", "get", "head", "Lokhttp3/RequestBody;", TtmlNode.TAG_BODY, "post", IndexProtocol.METHOD_DELETE, "put", "patch", "method", TriggerEvent.NOTIFICATION_TAG, ExifInterface.GPS_DIRECTION_TRUE, "Ljava/lang/Class;", "type", "gtag", "(Ljava/lang/Class;)Ljava/lang/Object;", "(Ljava/lang/Class;Ljava/lang/Object;)Lokhttp3/Request$Builder;", "Lokhttp3/Request;", "build", "Lokhttp3/HttpUrl;", "getUrl$okhttp4_extension_release", "()Lokhttp3/HttpUrl;", "setUrl$okhttp4_extension_release", "(Lokhttp3/HttpUrl;)V", "Ljava/lang/String;", "getMethod$okhttp4_extension_release", "()Ljava/lang/String;", "setMethod$okhttp4_extension_release", "(Ljava/lang/String;)V", "Lokhttp3/Headers$Builder;", "Lokhttp3/Headers$Builder;", "getHeaders$okhttp4_extension_release", "()Lokhttp3/Headers$Builder;", "setHeaders$okhttp4_extension_release", "(Lokhttp3/Headers$Builder;)V", "Lokhttp3/RequestBody;", "getBody$okhttp4_extension_release", "()Lokhttp3/RequestBody;", "setBody$okhttp4_extension_release", "(Lokhttp3/RequestBody;)V", "I", "getConnectTimeout$okhttp4_extension_release", "()I", "setConnectTimeout$okhttp4_extension_release", "(I)V", "getDomain$okhttp4_extension_release", "setDomain$okhttp4_extension_release", "getIp$okhttp4_extension_release", "setIp$okhttp4_extension_release", "Ljava/util/List;", "getProtocols$okhttp4_extension_release", "()Ljava/util/List;", "setProtocols$okhttp4_extension_release", "(Ljava/util/List;)V", "Lcom/heytap/common/bean/NetworkType;", "getNetworkType$okhttp4_extension_release", "()Lcom/heytap/common/bean/NetworkType;", "setNetworkType$okhttp4_extension_release", "(Lcom/heytap/common/bean/NetworkType;)V", "getRequestId$okhttp4_extension_release", "setRequestId$okhttp4_extension_release", "", GalleryOpenProvider.COLUMN_TAGS, "Ljava/util/Map;", "getTags$okhttp4_extension_release", "()Ljava/util/Map;", "setTags$okhttp4_extension_release", "(Ljava/util/Map;)V", "<init>", "()V", SearchProtocol.ARG_REQUEST, "(Lokhttp3/Request;)V", "okhttp4_extension_release"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes3.dex */
    public static class Builder {
        private RequestBody body;
        private int connectTimeout;
        private String domain;
        private Headers.Builder headers;
        private String ip;
        private String method;
        private NetworkType networkType;
        private List<? extends Protocol> protocols;
        private String requestId;
        private Map<Class<?>, Object> tags;
        private HttpUrl url;

        public Builder() {
            this.networkType = NetworkType.DEFAULT;
            this.tags = new LinkedHashMap();
            this.method = "GET";
            this.headers = new Headers.Builder();
        }

        public static /* synthetic */ Builder delete$default(Builder builder, RequestBody requestBody, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    requestBody = Util.EMPTY_REQUEST;
                }
                return builder.delete(requestBody);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: delete");
        }

        public Builder addHeader(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "name");
            Intrinsics.checkNotNullParameter(str2, "value");
            this.headers.add(str, str2);
            return this;
        }

        public Request build() {
            Intrinsics.checkNotNullParameter(this, SearchProtocol.ARG_REQUEST);
            nui nui = (nui) gtag(nui.class);
            if (nui == null) {
                nui = new nui(0);
            }
            tag(nui.class, nui);
            HttpUrl httpUrl = this.url;
            if (httpUrl != null) {
                return new Request(httpUrl, this.method, this.headers.build(), this.body, Util.toImmutableMap(this.tags), this.connectTimeout, this.domain, this.ip, this.protocols, this.networkType, this.requestId);
            }
            throw new IllegalStateException("url == null".toString());
        }

        public Builder cacheControl(CacheControl cacheControl) {
            boolean z;
            Intrinsics.checkNotNullParameter(cacheControl, "cacheControl");
            String cacheControl2 = cacheControl.toString();
            if (cacheControl2.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return removeHeader(HttpHeaders.CACHE_CONTROL);
            }
            return header(HttpHeaders.CACHE_CONTROL, cacheControl2);
        }

        public final int connectTimeout() {
            return this.connectTimeout;
        }

        @JvmOverloads
        public final Builder delete() {
            return delete$default(this, null, 1, null);
        }

        public final String domain() {
            return this.domain;
        }

        public Builder get() {
            return method("GET", null);
        }

        public final RequestBody getBody$okhttp4_extension_release() {
            return this.body;
        }

        public final int getConnectTimeout$okhttp4_extension_release() {
            return this.connectTimeout;
        }

        public final String getDomain$okhttp4_extension_release() {
            return this.domain;
        }

        public final Headers.Builder getHeaders$okhttp4_extension_release() {
            return this.headers;
        }

        public final String getIp$okhttp4_extension_release() {
            return this.ip;
        }

        public final String getMethod$okhttp4_extension_release() {
            return this.method;
        }

        public final NetworkType getNetworkType$okhttp4_extension_release() {
            return this.networkType;
        }

        /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: java.util.List<? extends okhttp3.Protocol>, java.util.List<okhttp3.Protocol> */
        public final List<Protocol> getProtocols$okhttp4_extension_release() {
            return this.protocols;
        }

        public final String getRequestId$okhttp4_extension_release() {
            return this.requestId;
        }

        public final Map<Class<?>, Object> getTags$okhttp4_extension_release() {
            return this.tags;
        }

        public final HttpUrl getUrl$okhttp4_extension_release() {
            return this.url;
        }

        public <T> T gtag(Class<? extends T> cls) {
            Intrinsics.checkNotNullParameter(cls, "type");
            return (T) cls.cast(this.tags.get(cls));
        }

        public Builder head() {
            return method("HEAD", null);
        }

        public Builder header(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "name");
            Intrinsics.checkNotNullParameter(str2, "value");
            this.headers.set(str, str2);
            return this;
        }

        public Builder headers(Headers headers) {
            Intrinsics.checkNotNullParameter(headers, Downloads.Impl.RequestHeaders.URI_SEGMENT);
            this.headers = headers.newBuilder();
            return this;
        }

        public final String ip() {
            return this.ip;
        }

        public Builder method(String str, RequestBody requestBody) {
            boolean z;
            Intrinsics.checkNotNullParameter(str, "method");
            if (str.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (requestBody == null) {
                    if (!(true ^ HttpMethod.requiresRequestBody(str))) {
                        throw new IllegalArgumentException(if3.a("method ", str, " must have a request body.").toString());
                    }
                } else if (!HttpMethod.permitsRequestBody(str)) {
                    throw new IllegalArgumentException(if3.a("method ", str, " must not have a request body.").toString());
                }
                this.method = str;
                this.body = requestBody;
                return this;
            }
            throw new IllegalArgumentException("method.isEmpty() == true".toString());
        }

        public final Builder networkType(NetworkType networkType) {
            Intrinsics.checkNotNullParameter(networkType, "networkType");
            this.networkType = networkType;
            return this;
        }

        public Builder patch(RequestBody requestBody) {
            Intrinsics.checkNotNullParameter(requestBody, TtmlNode.TAG_BODY);
            return method("PATCH", requestBody);
        }

        public Builder post(RequestBody requestBody) {
            Intrinsics.checkNotNullParameter(requestBody, TtmlNode.TAG_BODY);
            return method("POST", requestBody);
        }

        /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: java.util.List<? extends okhttp3.Protocol>, java.util.List<okhttp3.Protocol> */
        public final List<Protocol> protocols() {
            return this.protocols;
        }

        public Builder put(RequestBody requestBody) {
            Intrinsics.checkNotNullParameter(requestBody, TtmlNode.TAG_BODY);
            return method(HttpManager.HTTP_PUT, requestBody);
        }

        public final Builder quicConfig(lci lci) {
            Intrinsics.checkNotNullParameter(lci, "config");
            return this;
        }

        public Builder removeHeader(String str) {
            Intrinsics.checkNotNullParameter(str, "name");
            this.headers.removeAll(str);
            return this;
        }

        public Builder requestId(String str) {
            this.requestId = str;
            return this;
        }

        public final void setBody$okhttp4_extension_release(RequestBody requestBody) {
            this.body = requestBody;
        }

        public final void setConnectTimeout$okhttp4_extension_release(int i) {
            this.connectTimeout = i;
        }

        public final void setDomain$okhttp4_extension_release(String str) {
            this.domain = str;
        }

        public final void setHeaders$okhttp4_extension_release(Headers.Builder builder) {
            Intrinsics.checkNotNullParameter(builder, "<set-?>");
            this.headers = builder;
        }

        public final void setIp$okhttp4_extension_release(String str) {
            this.ip = str;
        }

        public final void setMethod$okhttp4_extension_release(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.method = str;
        }

        public final void setNetworkType$okhttp4_extension_release(NetworkType networkType) {
            Intrinsics.checkNotNullParameter(networkType, "<set-?>");
            this.networkType = networkType;
        }

        public final void setProtocols$okhttp4_extension_release(List<? extends Protocol> list) {
            this.protocols = list;
        }

        public final void setRequestId$okhttp4_extension_release(String str) {
            this.requestId = str;
        }

        public final void setTags$okhttp4_extension_release(Map<Class<?>, Object> map) {
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            this.tags = map;
        }

        public final void setUrl$okhttp4_extension_release(HttpUrl httpUrl) {
            this.url = httpUrl;
        }

        public Builder tag(Object obj) {
            return tag(Object.class, obj);
        }

        public Builder url(HttpUrl httpUrl) {
            Intrinsics.checkNotNullParameter(httpUrl, MapBundleKey.MapObjKey.OBJ_URL);
            this.url = httpUrl;
            return this;
        }

        public Builder connectTimeout(int i) {
            this.connectTimeout = i;
            return this;
        }

        @JvmOverloads
        public Builder delete(RequestBody requestBody) {
            return method("DELETE", requestBody);
        }

        public Builder domain(String str) {
            this.domain = str;
            return this;
        }

        public Builder ip(String str) {
            this.ip = str;
            return this;
        }

        public <T> Builder tag(Class<? super T> cls, T t) {
            Intrinsics.checkNotNullParameter(cls, "type");
            if (t == null) {
                this.tags.remove(cls);
            } else {
                if (this.tags.isEmpty()) {
                    this.tags = new LinkedHashMap();
                }
                Map<Class<?>, Object> map = this.tags;
                Object cast = cls.cast(t);
                Intrinsics.checkNotNull(cast);
                map.put(cls, cast);
            }
            return this;
        }

        public Builder url(String str) {
            Intrinsics.checkNotNullParameter(str, MapBundleKey.MapObjKey.OBJ_URL);
            if (StringsKt.startsWith(str, "ws:", true)) {
                StringBuilder sb = new StringBuilder("http:");
                String substring = str.substring(3);
                Intrinsics.checkNotNullExpressionValue(substring, "(this as java.lang.String).substring(startIndex)");
                sb.append(substring);
                str = sb.toString();
            } else if (StringsKt.startsWith(str, "wss:", true)) {
                StringBuilder sb2 = new StringBuilder("https:");
                String substring2 = str.substring(4);
                Intrinsics.checkNotNullExpressionValue(substring2, "(this as java.lang.String).substring(startIndex)");
                sb2.append(substring2);
                str = sb2.toString();
            }
            return url(HttpUrl.Companion.get(str));
        }

        public Builder(Request request) {
            Map<Class<?>, Object> map;
            Intrinsics.checkNotNullParameter(request, SearchProtocol.ARG_REQUEST);
            this.networkType = NetworkType.DEFAULT;
            this.tags = new LinkedHashMap();
            this.url = request.url();
            this.method = request.method();
            this.body = request.body();
            if (request.getTags$okhttp4_extension_release().isEmpty()) {
                map = new LinkedHashMap<>();
            } else {
                map = MapsKt.toMutableMap(request.getTags$okhttp4_extension_release());
            }
            this.tags = map;
            this.headers = request.headers().newBuilder();
            this.connectTimeout = request.connectTimeout();
            this.domain = request.domain();
            this.ip = request.ip();
            this.protocols = request.protocols();
            this.networkType = request.networkType();
            this.requestId = request.requestId();
        }

        public Builder url(URL url) {
            Intrinsics.checkNotNullParameter(url, MapBundleKey.MapObjKey.OBJ_URL);
            HttpUrl.Companion companion = HttpUrl.Companion;
            String url2 = url.toString();
            Intrinsics.checkNotNullExpressionValue(url2, "url.toString()");
            return url(companion.get(url2));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r10v0, resolved type: java.util.List<? extends okhttp3.Protocol> */
    /* JADX WARN: Multi-variable type inference failed */
    public Request(HttpUrl httpUrl, String str, Headers headers, RequestBody requestBody, Map<Class<?>, ? extends Object> map, int i, String str2, String str3, List<? extends Protocol> list, NetworkType networkType, String str4) {
        Intrinsics.checkNotNullParameter(httpUrl, MapBundleKey.MapObjKey.OBJ_URL);
        Intrinsics.checkNotNullParameter(str, "method");
        Intrinsics.checkNotNullParameter(headers, Downloads.Impl.RequestHeaders.URI_SEGMENT);
        Intrinsics.checkNotNullParameter(map, GalleryOpenProvider.COLUMN_TAGS);
        Intrinsics.checkNotNullParameter(networkType, "networkType");
        this.url = httpUrl;
        this.method = str;
        this.headers = headers;
        this.body = requestBody;
        this.tags = map;
        this.connectTimeout = i;
        this.domain = str2;
        this.ip = str3;
        this.protocols = list;
        this.networkType = networkType;
        this.requestId = str4;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "body", imports = {}))
    @JvmName(name = "-deprecated_body")
    /* renamed from: -deprecated_body  reason: not valid java name */
    public final RequestBody m1760deprecated_body() {
        return this.body;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "cacheControl", imports = {}))
    @JvmName(name = "-deprecated_cacheControl")
    /* renamed from: -deprecated_cacheControl  reason: not valid java name */
    public final CacheControl m1761deprecated_cacheControl() {
        return cacheControl();
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "headers", imports = {}))
    @JvmName(name = "-deprecated_headers")
    /* renamed from: -deprecated_headers  reason: not valid java name */
    public final Headers m1762deprecated_headers() {
        return this.headers;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "method", imports = {}))
    @JvmName(name = "-deprecated_method")
    /* renamed from: -deprecated_method  reason: not valid java name */
    public final String m1763deprecated_method() {
        return this.method;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "url", imports = {}))
    @JvmName(name = "-deprecated_url")
    /* renamed from: -deprecated_url  reason: not valid java name */
    public final HttpUrl m1764deprecated_url() {
        return this.url;
    }

    @JvmName(name = TtmlNode.TAG_BODY)
    public final RequestBody body() {
        return this.body;
    }

    @JvmName(name = "cacheControl")
    public final CacheControl cacheControl() {
        CacheControl cacheControl = this.lazyCacheControl;
        if (cacheControl != null) {
            return cacheControl;
        }
        CacheControl parse = CacheControl.Companion.parse(this.headers);
        this.lazyCacheControl = parse;
        return parse;
    }

    @JvmName(name = "connectTimeout")
    public final int connectTimeout() {
        return this.connectTimeout;
    }

    @JvmName(name = "domain")
    public final String domain() {
        return this.domain;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final Map<Class<?>, Object> getTags$okhttp4_extension_release() {
        return this.tags;
    }

    public final String header(String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        return this.headers.get(str);
    }

    @JvmName(name = Downloads.Impl.RequestHeaders.URI_SEGMENT)
    public final Headers headers() {
        return this.headers;
    }

    @JvmName(name = IpInfo.COLUMN_IP)
    public final String ip() {
        return this.ip;
    }

    public final boolean isHttps() {
        return this.url.isHttps();
    }

    @JvmName(name = "method")
    public final String method() {
        return this.method;
    }

    @JvmName(name = "networkType")
    public final NetworkType networkType() {
        return this.networkType;
    }

    public final Builder newBuilder() {
        return new Builder(this);
    }

    @JvmName(name = "protocols")
    public final List<Protocol> protocols() {
        return this.protocols;
    }

    @JvmName(name = "requestId")
    public final String requestId() {
        return this.requestId;
    }

    public final void setRequestId(String str) {
        this.requestId = str;
    }

    public final Object tag() {
        return tag(Object.class);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Request{method=");
        sb.append(this.method);
        sb.append(", url=");
        sb.append(this.url);
        if (this.headers.size() != 0) {
            sb.append(", headers=[");
            int i = 0;
            for (Pair<? extends String, ? extends String> pair : this.headers) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Pair<? extends String, ? extends String> pair2 = pair;
                String str = (String) pair2.component1();
                String str2 = (String) pair2.component2();
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(str);
                sb.append(COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR);
                sb.append(str2);
                i = i2;
            }
            sb.append(']');
        }
        if (!this.tags.isEmpty()) {
            sb.append(", tags=");
            sb.append(this.tags);
        }
        sb.append('}');
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    @JvmName(name = MapBundleKey.MapObjKey.OBJ_URL)
    public final HttpUrl url() {
        return this.url;
    }

    public final List<String> headers(String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        return this.headers.values(str);
    }

    public final <T> T tag(Class<? extends T> cls) {
        Intrinsics.checkNotNullParameter(cls, "type");
        return (T) cls.cast(this.tags.get(cls));
    }
}
