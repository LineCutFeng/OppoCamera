package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.o8k;
import com.oplus.aiunit.vision.pzk;
import com.oplus.aiunit.vision.z55;
import com.oplus.gallery.photo_page.viewmodel.dataloading.a;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class a0 extends Lambda implements Function0<z55<PhotoItemViewData>> {
    final /* synthetic */ j.c $key;
    final /* synthetic */ j.e $this_runCatching;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a0(j.e eVar, j.c cVar) {
        super(0);
        this.$this_runCatching = eVar;
        this.$key = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final z55<PhotoItemViewData> invoke() {
        j.e eVar = this.$this_runCatching;
        j.c cVar = this.$key;
        eVar.getClass();
        if (!Intrinsics.areEqual(cVar.c, a.d.C0873a.f14569a)) {
            return null;
        }
        j jVar = j.this;
        PhotoInputArgumentsViewModel.DataSource value = jVar.c.J().f.getValue();
        if (Intrinsics.areEqual(value != null ? value.f14604a : null, "/Picked/DayAlbum")) {
            kg8.x("PhotoDataLoadingViewModel", 3, new j1(cVar));
            return null;
        }
        PhotoInputArgumentsViewModel.DataSource value2 = jVar.c.J().f.getValue();
        if (Intrinsics.areEqual(value2 != null ? value2.f14604a : null, "/Local/AllPicture")) {
            kg8.x("PhotoDataLoadingViewModel", 3, new k1(cVar));
            return null;
        }
        o8k o8k = jVar.m;
        if (o8k == null) {
            kg8.x("PhotoDataLoadingViewModel", 3, new r1(cVar));
            return null;
        } else if (o8k.isClosed()) {
            kg8.x("PhotoDataLoadingViewModel", 3, new l1(cVar, o8k));
            return null;
        } else {
            Object a2 = o8k.a();
            if (a2 == null) {
                kg8.x("PhotoDataLoadingViewModel", 3, new q1(cVar, o8k));
                return null;
            }
            o8k.close();
            pzk pzk = a2 instanceof pzk ? (pzk) a2 : null;
            if (pzk != null) {
                if (!(pzk.f8758a == -1 || pzk.b == -1)) {
                    String str = cVar.f14591a;
                    if (!eVar.d(str, cVar.b, pzk.d, new p1(str))) {
                        kg8.x("PhotoDataLoadingViewModel", 3, new n1(cVar, str, pzk));
                        return null;
                    }
                    kg8.x("PhotoDataLoadingViewModel", 3, new o1(str, cVar));
                    jVar.v = str;
                    return c2.a(pzk);
                }
            }
            kg8.x("PhotoDataLoadingViewModel", 3, new m1(cVar, pzk, a2, o8k));
            return null;
        }
    }
}
