package com.oplus.aiunit.vision;

import android.content.Context;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;

/* compiled from: StatisticManager.java */
/* loaded from: classes11.dex */
public final class b8l implements ana {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedList<ana> f2261a = new LinkedList<>();
    public final HashMap b = new HashMap();

    /* compiled from: StatisticManager.java */
    /* loaded from: classes11.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final b8l f2262a = new b8l();
    }

    @Override // com.oplus.aiunit.vision.ana
    public final void a(Context context, HashMap hashMap) {
        ufb ufb = new ufb();
        LinkedList<ana> linkedList = this.f2261a;
        linkedList.add(ufb);
        Iterator<ana> it = linkedList.iterator();
        while (it.hasNext()) {
            it.next().a(context, hashMap);
        }
    }

    @Override // com.oplus.aiunit.vision.ana
    public final void b(Context context, String str, Map<String, String> map) {
        HashMap hashMap = this.b;
        if (map == null) {
            map = hashMap;
        } else {
            map.putAll(hashMap);
        }
        StringBuilder a2 = yxh.a("埋点信息：eventId：", str, " detailMap：");
        a2.append(map.toString());
        dve.a(a2.toString());
        map.put("eventTime", System.currentTimeMillis() + "");
        Iterator<ana> it = this.f2261a.iterator();
        while (it.hasNext()) {
            it.next().b(context, str, map);
        }
    }
}
