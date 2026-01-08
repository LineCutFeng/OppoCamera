package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.dmp.sdk.search.SearchProtocol;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CloudHttpClient.kt */
/* loaded from: classes11.dex */
public final class yf3 implements p6a {

    /* renamed from: a  reason: collision with root package name */
    public final long f12533a;

    /* compiled from: CloudHttpClient.kt */
    /* loaded from: classes11.dex */
    public static final class a implements Function0<byte[]> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ snm f12534a;

        public a(snm snm) {
            this.f12534a = snm;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final byte[] invoke() {
            return this.f12534a.d;
        }
    }

    /* compiled from: CloudHttpClient.kt */
    /* loaded from: classes11.dex */
    public static final class b implements Function0<Long> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ snm f12535a;

        public b(snm snm) {
            this.f12535a = snm;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(this.f12535a.e);
        }
    }

    public yf3(long j) {
        this.f12533a = j;
    }

    @Override // com.oplus.aiunit.vision.p6a
    public final eka a(yja yja) {
        Intrinsics.checkParameterIsNotNull(yja, SearchProtocol.ARG_REQUEST);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        Intrinsics.checkParameterIsNotNull("GET", "value");
        if (Intrinsics.areEqual("GET", "POST") || Intrinsics.areEqual("GET", "GET")) {
            for (Map.Entry<String, Object> entry : yja.d.entrySet()) {
                String key = entry.getKey();
                String obj = entry.getValue().toString();
                Intrinsics.checkParameterIsNotNull(key, "key");
                Intrinsics.checkParameterIsNotNull(obj, "value");
                linkedHashMap3.put(key, obj);
            }
            for (Map.Entry<String, String> entry2 : yja.b.entrySet()) {
                String key2 = entry2.getKey();
                String value = entry2.getValue();
                Intrinsics.checkParameterIsNotNull(key2, "key");
                Intrinsics.checkParameterIsNotNull(value, "value");
                linkedHashMap.put(key2, value);
            }
            Map<String, String> map = yja.c;
            Intrinsics.checkParameterIsNotNull(map, "params");
            linkedHashMap2.putAll(map);
            String str = yja.f12577a;
            Intrinsics.checkParameterIsNotNull(str, MapBundleKey.MapObjKey.OBJ_URL);
            rnm rnm = new rnm(str, linkedHashMap, linkedHashMap2, linkedHashMap3, null, "GET", null);
            Intrinsics.checkParameterIsNotNull(rnm, "trackRequest");
            snm c = new qvd(this.f12533a, rnm).c();
            i0c i0c = tmm.f10424a;
            i0c.b(i0c, "CloudHttpClient", "body=[" + c.d + ']', null, 12);
            return new eka(c.f10010a, c.b, c.c, new a(c), new b(c), new LinkedHashMap());
        }
        throw new IllegalArgumentException("You should set requestMethod 'POST' or 'GET'");
    }
}
