package com.oplus.aiunit.vision;

import android.content.Context;
import com.arcsoft.livebroadcast.ArcSpotlightOffscreen;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.thd;
import com.oplus.dmp.sdk.search.SearchProtocol;
import com.oplus.gallery.foundation.networkaccess.R$string;
import com.oplus.gallery.framework.abilities.download.networkrequest.CacheType;
import com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import java.util.Map;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* compiled from: NetworkExecutor.kt */
/* loaded from: classes9.dex */
public final class did {

    /* renamed from: a  reason: collision with root package name */
    public static final did f3289a = new did();
    public static final thd b = new thd();

    /* compiled from: NetworkExecutor.kt */
    /* loaded from: classes9.dex */
    public static final class a<T> implements x41<T> {

        /* renamed from: a  reason: collision with root package name */
        public final x41<T> f3290a;
        public final Function0<Unit> b;

        public a(x41<T> x41, Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(function0, "successAction");
            this.f3290a = x41;
            this.b = function0;
        }

        @Override // com.oplus.aiunit.vision.x41
        public final void onFailed(int i, String str) {
            x41<T> x41 = this.f3290a;
            if (x41 != null) {
                x41.onFailed(i, str);
            }
        }

        @Override // com.oplus.aiunit.vision.x41
        public final void onSuccess(T t) {
            this.b.invoke();
            x41<T> x41 = this.f3290a;
            if (x41 != null) {
                x41.onSuccess(t);
            }
        }
    }

    /* compiled from: NetworkExecutor.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ NetworkRequest<Object, Object> $request;
        final /* synthetic */ pyi<Object> $responseBean;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(NetworkRequest<Object, Object> networkRequest, pyi<Object> pyi) {
            super(0);
            this.$request = networkRequest;
            this.$responseBean = pyi;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder(" doRequest\n            url=");
            sb.append(this.$request.getUrl());
            sb.append("\n            header=");
            sb.append(this.$request.getHeader());
            sb.append("\n            requestParam=");
            sb.append(this.$request.getRequestParam());
            sb.append("\n            responseBean[code=");
            pyi<Object> pyi = this.$responseBean;
            Object obj = null;
            sb.append(pyi != null ? Integer.valueOf(pyi.a()) : null);
            sb.append(",msg=");
            pyi<Object> pyi2 = this.$responseBean;
            sb.append(pyi2 != null ? pyi2.b() : null);
            sb.append(",data=");
            pyi<Object> pyi3 = this.$responseBean;
            if (pyi3 != null) {
                obj = pyi3.c();
            }
            sb.append(obj);
            sb.append("]\n            ");
            return StringsKt.trimIndent(sb.toString());
        }
    }

    static {
        kg8.e("NetworkExecutor", "init, build config=release", null);
    }

    public static pyi a(NetworkRequest networkRequest) {
        pyi pyi;
        if (networkRequest.getRequestType() == NetworkRequest.HttpMethod.GET) {
            pyi = fhd.b().a(networkRequest.getUrl(), networkRequest.getHeader(), networkRequest.getRequestParam(), networkRequest.getAllowRequestRule(), networkRequest.getResponseConvert());
        } else {
            fhd b2 = fhd.b();
            String url = networkRequest.getUrl();
            Map<String, String> header = networkRequest.getHeader();
            tu1 requestParam = networkRequest.getRequestParam();
            dea allowRequestRule = networkRequest.getAllowRequestRule();
            vvd responseConvert = networkRequest.getResponseConvert();
            b2.getClass();
            if (allowRequestRule == null || allowRequestRule.a()) {
                long currentTimeMillis = System.currentTimeMillis();
                Context context = zt4.f13129a;
                if (!NetworkMonitor.d) {
                    pyi = pyi.d(2, context.getString(R$string.common_text_net_disabled));
                } else {
                    fw5 fw5 = b2.f4137a;
                    String uuid = UUID.randomUUID().toString();
                    fw5.getClass();
                    qkh qkh = new qkh(url, uuid, header, requestParam);
                    b2.f4137a.getClass();
                    pyi = fw5.a(qkh).a(responseConvert);
                    xn.c(currentTimeMillis, new StringBuilder("post request time :"), "NetSend", null);
                }
            } else {
                pyi = pyi.d(4, "");
            }
        }
        if (bi8.H()) {
            kg8.i("NetworkExecutor", new b(networkRequest, pyi), 2);
        }
        return pyi;
    }

    public static String b(Context context, x41 x41, NetworkRequest networkRequest) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(networkRequest, SearchProtocol.ARG_REQUEST);
        Intrinsics.checkNotNullParameter(x41, "appResultCallback");
        kg8.e("NetworkExecutor", "enqueue, request=" + networkRequest, null);
        fid fid = new fid(context, x41, networkRequest);
        ihd.c().a(fid);
        return fid.f11000a;
    }

    public static pyi c(Context context, NetworkRequest networkRequest) {
        int i;
        if (!networkRequest.getCacheConfig().f3414a) {
            return pyi.d(769, "");
        }
        du2 cacheConfig = networkRequest.getCacheConfig();
        TypeToken typeToken = networkRequest.getTypeToken();
        b.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cacheConfig, "cacheConfig");
        CacheType cacheType = cacheConfig.c;
        if (cacheType == null) {
            i = -1;
        } else {
            i = thd.a.f10356a[cacheType.ordinal()];
        }
        Object obj = null;
        boolean z = true;
        if (i != 1) {
            kg8.o("NetworkCache", "get, not support cache type!", null);
        } else if (typeToken != null) {
            Intrinsics.checkNotNullParameter(context, "context");
            String str = cacheConfig.b;
            Intrinsics.checkNotNullParameter(str, "key");
            Intrinsics.checkNotNullParameter(typeToken, "typeToken");
            String g = r8j.g(context, "network_cache", str, "");
            if (!(g == null || g.length() == 0)) {
                z = false;
            }
            if (z) {
                kg8.e("JsonCache", "get, get " + str + " value failed!", null);
            } else {
                obj = ydb.b(g, typeToken);
            }
        }
        pyi pyi = (pyi) obj;
        if (pyi == null) {
            return pyi.d(ArcSpotlightOffscreen.ASVL_PAF_RGB32_B8G8R8A8, "");
        }
        return pyi;
    }
}
