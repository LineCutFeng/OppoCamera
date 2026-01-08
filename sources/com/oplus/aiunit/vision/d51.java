package com.oplus.aiunit.vision;

import com.google.common.net.HttpHeaders;
import com.heytap.trace.TraceSegment;
import com.oplus.aiunit.vision.alm;
import com.oplus.aiunit.vision.pp5;
import com.oplus.dmp.sdk.search.SearchProtocol;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppTraceImpl.kt */
/* loaded from: classes6.dex */
public final class d51 implements o3a {

    /* renamed from: a  reason: collision with root package name */
    public final zkm f3117a;
    public final o3k b;

    public d51(wkm wkm) {
        Intrinsics.checkNotNullParameter(wkm, "settingsStore");
        this.b = wkm;
        this.f3117a = new zkm(wkm);
    }

    @Override // com.oplus.aiunit.vision.o3a
    public final int a() {
        return this.b.a();
    }

    @Override // com.oplus.aiunit.vision.o3a
    public final void b(TraceSegment traceSegment) {
        boolean z;
        Intrinsics.checkNotNullParameter(traceSegment, "segment");
        zkm zkm = this.f3117a;
        zkm.getClass();
        Intrinsics.checkNotNullParameter(traceSegment, "traceSegment");
        List<String> b = zkm.c.b();
        if (b == null || b.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            ((ThreadPoolExecutor) zkm.b.getValue()).execute(new ykm(zkm, traceSegment));
        }
    }

    @Override // com.oplus.aiunit.vision.o3a
    public final eka c(yja yja, pp5.a aVar) {
        Intrinsics.checkNotNullParameter(yja, SearchProtocol.ARG_REQUEST);
        Intrinsics.checkNotNullParameter("GET", "method");
        Intrinsics.checkNotNullParameter(aVar, "processChain");
        alm.a aVar2 = alm.c;
        Map<String, String> map = yja.b;
        aVar2.getClass();
        TraceSegment a2 = alm.a.a(Integer.valueOf(a()), alm.a.b(yja.f12577a, "GET", map.get(HttpHeaders.HOST)));
        try {
            if (a2 == null) {
                return aVar.invoke((pp5.a) yja);
            }
            try {
                try {
                    String traceId = a2.getTraceId();
                    String str = "";
                    if (traceId == null) {
                        traceId = str;
                    }
                    map.put("traceId", traceId);
                    String level = a2.getLevel();
                    if (level == null) {
                        level = str;
                    }
                    map.put("level", level);
                    eka invoke = aVar.invoke((pp5.a) yja);
                    String str2 = (String) invoke.a();
                    if (str2 != null) {
                        str = str2;
                    }
                    a2.setServerIp(str);
                    a2.setEndTime(ram.a());
                    a2.setStatus(String.valueOf(invoke.f3725a));
                    try {
                        b(a2);
                    } catch (Throwable unused) {
                    }
                    return invoke;
                } catch (RuntimeException e) {
                    a2.setEndTime(ram.a());
                    a2.setStatus("error");
                    a2.setErrorMsg(e.toString());
                    throw e;
                }
            } catch (IOException e2) {
                a2.setEndTime(ram.a());
                a2.setStatus("error");
                a2.setErrorMsg(e2.toString());
                throw e2;
            }
        } catch (Throwable th) {
            try {
                b(a2);
            } catch (Throwable unused2) {
            }
            throw th;
        }
    }
}
