package com.oplus.aiunit.vision;

import com.oplus.gallery.searchpage.SearchResultFragment;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class plj implements Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchResultFragment.i f8557a;
    public final /* synthetic */ Map b;
    public final /* synthetic */ List c;

    public /* synthetic */ plj(SearchResultFragment.i iVar, Map map, ArrayList arrayList) {
        this.f8557a = iVar;
        this.b = map;
        this.c = arrayList;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f8557a.getClass();
        qlc qlc = (qlc) this.b.get((Integer) obj);
        if (qlc != null) {
            this.c.add(SearchResultFragment.i.i(qlc));
        }
    }
}
