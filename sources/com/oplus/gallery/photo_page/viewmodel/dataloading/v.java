package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.aiunit.vision.dic;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.n55;
import com.oplus.aiunit.vision.psb;
import com.oplus.aiunit.vision.pzk;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.z55;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class v extends Lambda implements Function0<z55<PhotoItemViewData>> {
    final /* synthetic */ j.c $key;
    final /* synthetic */ psb $loadConfig;
    final /* synthetic */ j.e $this_runCatching;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v(j.e eVar, j.c cVar, psb psb) {
        super(0);
        this.$this_runCatching = eVar;
        this.$key = cVar;
        this.$loadConfig = psb;
    }

    /* JADX DEBUG: Type inference failed for r6v11. Raw type applied. Possible types: com.oplus.aiunit.vision.z55<java.lang.Object>, java.lang.Object, com.oplus.aiunit.vision.z55<com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData> */
    /* JADX DEBUG: Type inference failed for r6v13. Raw type applied. Possible types: com.oplus.aiunit.vision.z55<java.lang.Object>, java.lang.Object, com.oplus.aiunit.vision.z55<com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData> */
    @Override // kotlin.jvm.functions.Function0
    public final z55<PhotoItemViewData> invoke() {
        j.e eVar = this.$this_runCatching;
        psb.a aVar = (psb.a) this.$loadConfig;
        j jVar = j.this;
        n55<qlc> n55 = jVar.l;
        if (n55 == null) {
            kg8.x("PhotoDataLoadingViewModel", 3, b0.INSTANCE);
            z55 z55 = z55.e;
            Intrinsics.checkNotNull(z55, "null cannot be cast to non-null type com.oplus.gallery.foundation.gallerypaging.bean.DataSnapshot<com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData>");
            return z55;
        } else if (n55.isClosed()) {
            kg8.x("PhotoDataLoadingViewModel", 3, c0.INSTANCE);
            z55 z552 = z55.e;
            Intrinsics.checkNotNull(z552, "null cannot be cast to non-null type com.oplus.gallery.foundation.gallerypaging.bean.DataSnapshot<com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData>");
            return z552;
        } else {
            int first = aVar.f8677a.getFirst();
            IntRange intRange = aVar.f8677a;
            pzk pzk = (pzk) j.y("session.getData", new e0(n55, first, (intRange.getLast() - intRange.getFirst()) + 1, jVar));
            return (z55) j.y(dic.a(pzk.d, new StringBuilder("toViewDataSnapshot.")), new d0(pzk));
        }
    }
}
