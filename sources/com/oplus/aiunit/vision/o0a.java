package com.oplus.aiunit.vision;

import com.heytap.httpdns.whilteList.DomainWhiteEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;

/* compiled from: HttpDnsCore.kt */
/* loaded from: classes6.dex */
public final class o0a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s0a f7857a;

    public o0a(s0a s0a) {
        this.f7857a = s0a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s0a s0a = this.f7857a;
        uq5 uq5 = s0a.f9709a;
        List<String> innerWhiteList = s0a.g.getInnerWhiteList();
        if (innerWhiteList != null) {
            w0a w0a = uq5.k;
            List<DomainWhiteEntity> b = w0a.b();
            long j = uq5.j.e.getLong("dn_list_pull_time", 0);
            if (b.isEmpty() && Long.valueOf(j).equals(0L)) {
                j0c a2 = uq5.a();
                j0c.b(a2, "WhiteDnsLogic", "setInnerWhiteList:" + innerWhiteList, null, 12);
                List<String> list = innerWhiteList;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (String str : list) {
                    arrayList.add(new DomainWhiteEntity(str, 0, 2, null));
                }
                w0a.f(arrayList);
                return;
            }
            return;
        }
        uq5.getClass();
    }
}
