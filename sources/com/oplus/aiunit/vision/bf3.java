package com.oplus.aiunit.vision;

import com.arcsoft.livebroadcast.ArcSpotlightOffscreen;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.oplus.aiunit.vision.glm;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.nearx.track.internal.remoteconfig.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.Interceptor;
import okhttp3.Response;

/* compiled from: CloudCtrlUpdateInterceptor.kt */
/* loaded from: classes11.dex */
public final class bf3 implements Interceptor {
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        int i;
        Pair<String, Integer> pair;
        Pair<String, Integer> e;
        Pair<String, Integer> e2;
        Intrinsics.checkParameterIsNotNull(chain, "chain");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ConcurrentHashMap<Long, glm> concurrentHashMap = au4.f2090a;
        Long[] c = au4.c();
        if (c != null) {
            for (Long l : c) {
                long longValue = l.longValue();
                glm.v.getClass();
                a aVar = glm.b.a(longValue).j;
                aVar.getClass();
                i0c.b(tmm.f10424a, "RemoteConfigManager", tmc.a(new StringBuilder("appId=["), aVar.f, "] ===getProductVersion==="), null, 12);
                ArrayList arrayList = new ArrayList();
                String str = ppi.f8603a;
                i0c.b(tmm.f10424a, "RemoteGlobalConfigManager", "get globalConfig productInfo...", null, 12);
                f79 f79 = ppi.d;
                if (f79 != null) {
                    pair = f79.e();
                } else {
                    pair = null;
                }
                if (pair != null) {
                    arrayList.add(pair);
                }
                l79 l79 = aVar.b;
                if (!(l79 == null || (e2 = l79.e()) == null)) {
                    arrayList.add(e2);
                }
                d21 d21 = aVar.c;
                if (!(d21 == null || (e = d21.e()) == null)) {
                    arrayList.add(e);
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Pair pair2 = (Pair) it.next();
                    i0c.b(tmm.f10424a, "CloudCtrlUpdateInterceptor", "appId=[" + longValue + "] productVersion=" + pair2, null, 12);
                    linkedHashMap.put(pair2.getFirst(), String.valueOf(((Number) pair2.getSecond()).intValue()));
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            StringBuilder sb = new StringBuilder();
            sb.append((String) entry.getKey());
            sb.append(COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR);
            qa3.a(sb, (String) entry.getValue(), arrayList2);
        }
        Response proceed = chain.proceed(chain.request().newBuilder().header("TAP-APP-CONF-VER", CollectionsKt___CollectionsKt.joinToString$default(arrayList2, ",", null, null, 0, null, null, 62, null)).build());
        String header = proceed.header("TAP-APP-CONF-VER");
        if (header != null) {
            Intrinsics.checkExpressionValueIsNotNull(header, "value");
            Intrinsics.checkParameterIsNotNull(header, "value");
            i0c.b(tmm.f10424a, "GatewayUpdate", gc7.a("gateway exists update, result=[", header, ']'), null, 12);
            for (String str2 : StringsKt__StringsKt.split$default(header, new String[]{","}, false, 0, 6, (Object) null)) {
                List list = StringsKt__StringsKt.split$default(str2, new String[]{EventType.EventAssociationExtra.JOINT}, false, 0, 6, (Object) null);
                if (list.size() >= 2) {
                    String str3 = (String) CollectionsKt.first((List<? extends Object>) list);
                    Integer intOrNull = StringsKt.toIntOrNull((String) list.get(1));
                    if (intOrNull != null) {
                        i = intOrNull.intValue();
                    } else {
                        i = 0;
                    }
                    if (StringsKt__StringsKt.contains$default(str3, "compass_", false, 2, (Object) null)) {
                        try {
                            ConcurrentHashMap<Long, glm> concurrentHashMap2 = au4.f2090a;
                            Long[] c2 = au4.c();
                            if (c2 != null) {
                                for (Long l2 : c2) {
                                    long longValue2 = l2.longValue();
                                    glm.v.getClass();
                                    glm.b.a(longValue2).j.n(i, str3);
                                }
                            }
                        } catch (Throwable th) {
                            i0c.d(tmm.f10424a, "CloudCtrlUpdateInterceptor", "Throwable error=[" + th + ']', null, 12);
                        }
                    } else {
                        glm.v.getClass();
                        glm b = glm.b.b();
                        if (b != null) {
                            roa i2 = b.i();
                            if (i2 != null) {
                                dom dom = (dom) i2;
                                long nextLong = Random.Default.nextLong(0, 600000);
                                if (Intrinsics.areEqual(str3, "50351")) {
                                    dom.f3369a.c(50351, i, nextLong, str3);
                                } else {
                                    dom.f3369a.c(ArcSpotlightOffscreen.ASVL_PAF_YUYV, i, nextLong, str3);
                                }
                            } else {
                                throw new TypeCastException("null cannot be cast to non-null type com.oplus.nearx.track.internal.upload.TrackUploadManager");
                            }
                        } else {
                            i0c.m(tmm.f10424a, "CloudCtrlUpdateInterceptor", "trackApi for app is null", null, 12);
                        }
                    }
                }
            }
        }
        Intrinsics.checkExpressionValueIsNotNull(proceed, "chain.proceed(request).a…          }\n            }");
        return proceed;
    }
}
