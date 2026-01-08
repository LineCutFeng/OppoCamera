package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.n55;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.z55;
import com.oplus.gallery.photo_page.viewmodel.dataloading.a;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class x extends Lambda implements Function0<z55<PhotoItemViewData>> {
    final /* synthetic */ j.c $key;
    final /* synthetic */ j.e $this_runCatching;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x(j.e eVar, j.c cVar) {
        super(0);
        this.$this_runCatching = eVar;
        this.$key = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final z55<PhotoItemViewData> invoke() {
        j.e eVar = this.$this_runCatching;
        j.c cVar = this.$key;
        eVar.getClass();
        String str = null;
        if (!Intrinsics.areEqual(cVar.c, a.d.C0873a.f14569a)) {
            return null;
        }
        j jVar = j.this;
        n55<qlc> n55 = jVar.l;
        if (n55 == null) {
            kg8.x("PhotoDataLoadingViewModel", 3, new p0(cVar));
            return null;
        } else if (n55.isClosed()) {
            kg8.x("PhotoDataLoadingViewModel", 3, new q0(cVar, n55));
            return null;
        } else {
            z55<PhotoItemViewData> a2 = c2.a(n55.b(0, 1, jVar.o));
            PhotoItemViewData a3 = a2.a(0);
            if (a3 != null) {
                str = a3.c;
            }
            kg8.x("PhotoDataLoadingViewModel", 3, new r0(str, cVar));
            jVar.v = str;
            return a2;
        }
    }
}
