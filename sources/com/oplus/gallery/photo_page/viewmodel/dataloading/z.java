package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.n55;
import com.oplus.aiunit.vision.psb;
import com.oplus.aiunit.vision.pzk;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.z55;
import com.oplus.gallery.photo_page.viewmodel.dataloading.a;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class z extends Lambda implements Function0<z55<PhotoItemViewData>> {
    final /* synthetic */ j.c $key;
    final /* synthetic */ psb $loadConfig;
    final /* synthetic */ j.e $this_runCatching;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z(j.e eVar, j.c cVar, psb psb) {
        super(0);
        this.$this_runCatching = eVar;
        this.$key = cVar;
        this.$loadConfig = psb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final z55<PhotoItemViewData> invoke() {
        j.e eVar = this.$this_runCatching;
        j.c cVar = this.$key;
        psb.a aVar = (psb.a) this.$loadConfig;
        eVar.getClass();
        if (Intrinsics.areEqual(cVar.c, a.d.C0873a.f14569a)) {
            j jVar = j.this;
            n55<qlc> n55 = jVar.l;
            if (n55 == null) {
                kg8.x("PhotoDataLoadingViewModel", 3, new c1(cVar));
            } else if (n55.isClosed()) {
                kg8.x("PhotoDataLoadingViewModel", 3, new d1(cVar, n55));
            } else {
                int first = aVar.f8677a.getFirst();
                IntRange intRange = aVar.f8677a;
                z55<PhotoItemViewData> z55 = (z55) j.y("loadDataFromFocusHintRange.toViewDataSnapshot", new i1((pzk) j.y("loadDataFromFocusHintRange.getData", new g1(n55, first, (intRange.getLast() - intRange.getFirst()) + 1, jVar))));
                String str = cVar.f14591a;
                h1 h1Var = new h1(str);
                if (!eVar.d(str, cVar.b, z55.d, h1Var)) {
                    kg8.x("PhotoDataLoadingViewModel", 3, new e1(cVar, str, z55));
                } else {
                    kg8.x("PhotoDataLoadingViewModel", 3, new f1(str, cVar));
                    jVar.v = str;
                    return z55;
                }
            }
        }
        return null;
    }
}
