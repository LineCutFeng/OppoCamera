package com.oplus.gallery.photo_page.ui.section.intelliRecommend;

import com.oplus.aiunit.vision.t9c;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: FuncAdapter.kt */
/* loaded from: classes9.dex */
public final class a implements t9c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Map<String, Integer> f14397a;
    public final /* synthetic */ c b;

    public a(LinkedHashMap linkedHashMap, c cVar) {
        this.f14397a = linkedHashMap;
        this.b = cVar;
    }

    @Override // com.oplus.aiunit.vision.t9c
    public final void a() {
        c cVar = this.b;
        String d = cVar.d();
        String d2 = cVar.d();
        Map<String, Integer> map = this.f14397a;
        map.put(d, Integer.valueOf(map.getOrDefault(d2, 0).intValue() + 1));
    }

    @Override // com.oplus.aiunit.vision.t9c
    public final void b() {
        this.f14397a.put(this.b.d(), 2);
    }
}
