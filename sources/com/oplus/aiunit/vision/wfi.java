package com.oplus.aiunit.vision;

import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.heytap.common.bean.DnsType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.httpdns.IpInfo;

/* compiled from: RealDnsInterceptor.kt */
/* loaded from: classes6.dex */
public final class wfi implements e7a {

    /* renamed from: a  reason: collision with root package name */
    public final Function1<String, List<IpInfo>> f11677a;
    public final j0c b;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.String, ? extends java.util.List<okhttp3.httpdns.IpInfo>> */
    /* JADX WARN: Multi-variable type inference failed */
    public wfi(Function1<? super String, ? extends List<IpInfo>> function1, j0c j0c) {
        Intrinsics.checkNotNullParameter(function1, "lookup");
        this.f11677a = function1;
        this.b = j0c;
    }

    public final op5 a(np5 np5) {
        j0c j0c = this.b;
        if (j0c != null) {
            j0c.b(j0c, "RealDnsInterceptor", "start use default local dns lookup " + np5.c.f6415a, null, 12);
        }
        Intrinsics.checkNotNullParameter(np5, "source");
        kp5 kp5 = np5.c;
        List<IpInfo> invoke = this.f11677a.invoke(kp5.f6415a);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(invoke, 10));
        for (IpInfo ipInfo : invoke) {
            IpInfo ipInfo2 = new IpInfo(kp5.f6415a, DnsType.TYPE_LOCAL.value(), 0, null, ipInfo.getIp(), 0, 0, null, 0, 0, null, 0, null, null, 0, 32748, null);
            ipInfo2.setInetAddress(ipInfo.getInetAddress());
            ipInfo2.setInetAddressList(ipInfo.getInetAddressList());
            if (j0c != null) {
                j0c.b(j0c, "RealDnsInterceptor", "use default local dns lookup " + ipInfo2.getHost() + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + ipInfo2, null, 12);
            }
            arrayList.add(ipInfo2);
        }
        List mutableList = CollectionsKt.toMutableList((Collection) arrayList);
        Intrinsics.checkNotNullParameter(mutableList, "inetAddressList");
        return new op5(np5, null, null, mutableList, 101, "", null, 1);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0040, code lost:
        if (r0 == false) goto L_0x0042;
     */
    @Override // com.oplus.aiunit.vision.e7a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.op5 b(com.oplus.aiunit.vision.vfi r10) {
        /*
            r9 = this;
            java.lang.String r0 = "chain"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.util.List<com.oplus.aiunit.vision.e7a> r0 = r10.b
            int r0 = r0.size()
            int r1 = r10.d
            r2 = 0
            r3 = 1
            if (r1 != r0) goto L_0x0013
            r0 = r3
            goto L_0x0014
        L_0x0013:
            r0 = r2
        L_0x0014:
            com.oplus.aiunit.vision.np5 r1 = r10.c
            if (r0 == 0) goto L_0x001d
            com.oplus.aiunit.vision.op5 r9 = r9.a(r1)
            return r9
        L_0x001d:
            com.oplus.aiunit.vision.op5 r10 = r10.a(r1)
            java.util.List<okhttp3.httpdns.IpInfo> r0 = r10.d
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L_0x0030
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x002e
            goto L_0x0030
        L_0x002e:
            r0 = r2
            goto L_0x0031
        L_0x0030:
            r0 = r3
        L_0x0031:
            if (r0 != 0) goto L_0x0042
            int r0 = r10.e
            r4 = 100
            if (r0 != r4) goto L_0x003f
            com.oplus.aiunit.vision.op5 r0 = r10.b
            if (r0 == 0) goto L_0x003f
            r0 = r3
            goto L_0x0040
        L_0x003f:
            r0 = r2
        L_0x0040:
            if (r0 != 0) goto L_0x0043
        L_0x0042:
            r2 = r3
        L_0x0043:
            if (r2 == 0) goto L_0x004a
            com.oplus.aiunit.vision.op5 r9 = r9.a(r1)
            goto L_0x006b
        L_0x004a:
            java.lang.String r9 = "result"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r9)
            com.oplus.aiunit.vision.np5 r1 = r10.f8151a
            java.lang.String r9 = "source"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r9)
            com.oplus.aiunit.vision.op5 r2 = r10.b
            com.oplus.aiunit.vision.op5 r3 = r10.c
            java.util.List<okhttp3.httpdns.IpInfo> r4 = r10.d
            java.lang.String r6 = r10.f
            java.lang.Object r7 = r10.g
            r5 = 100
            if (r1 == 0) goto L_0x006c
            com.oplus.aiunit.vision.op5 r9 = new com.oplus.aiunit.vision.op5
            r8 = 1
            r0 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
        L_0x006b:
            return r9
        L_0x006c:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "domainUnit == null"
            r9.<init>(r10)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.wfi.b(com.oplus.aiunit.vision.vfi):com.oplus.aiunit.vision.op5");
    }
}
