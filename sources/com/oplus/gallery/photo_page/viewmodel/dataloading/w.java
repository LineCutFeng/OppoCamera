package com.oplus.gallery.photo_page.viewmodel.dataloading;

import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.m65;
import com.oplus.aiunit.vision.n55;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qwb;
import com.oplus.aiunit.vision.z55;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.photo_page.viewmodel.dataloading.a;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class w extends Lambda implements Function0<z55<PhotoItemViewData>> {
    final /* synthetic */ j.c $key;
    final /* synthetic */ j.e $this_runCatching;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w(j.e eVar, j.c cVar) {
        super(0);
        this.$this_runCatching = eVar;
        this.$key = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final z55<PhotoItemViewData> invoke() {
        j jVar;
        j.e eVar = this.$this_runCatching;
        j.c cVar = this.$key;
        eVar.getClass();
        if (Intrinsics.areEqual(cVar.c, a.d.C0873a.f14569a)) {
            String str = cVar.f14591a;
            if (str.length() == 0) {
                kg8.x("PhotoDataLoadingViewModel", 3, new f0(cVar));
            } else {
                j jVar2 = j.this;
                n55<qlc> n55 = jVar2.l;
                if (n55 == null) {
                    kg8.x("PhotoDataLoadingViewModel", 3, new g0(cVar, str));
                } else if (n55.isClosed()) {
                    kg8.x("PhotoDataLoadingViewModel", 3, new h0(cVar, str, n55));
                } else {
                    int intValue = ((Number) j.y("session.findIndex", new n0(n55, fue.b(str), cVar, jVar2))).intValue();
                    if (intValue == -1) {
                        kg8.H("PhotoDataLoadingViewModel", 3, new i0(cVar, str));
                    } else {
                        kg8.x("PhotoDataLoadingViewModel", 3, new j0(cVar, str));
                        z55<PhotoItemViewData> z55 = (z55) j.y("loadDataFromFocusHint.toViewDataSnapshot", new o0(n55.b(RangesKt.coerceAtLeast(intValue - 1, 0), 3, jVar2.o)));
                        for (PhotoItemViewData photoItemViewData : z55.d) {
                            Intrinsics.checkNotNullParameter(photoItemViewData, "<this>");
                            qlc qlc = photoItemViewData.f14564a;
                            qwb qwb = qlc instanceof qwb ? (qwb) qlc : null;
                            if (qwb != null && m65.I(qwb.V)) {
                                String w = qwb.w();
                                Intrinsics.checkNotNullExpressionValue(w, "getFilePath(...)");
                                jVar = jVar2;
                                com.oplus.gallery.business_lib.model.data.fastcapture.a aVar = new com.oplus.gallery.business_lib.model.data.fastcapture.a(w, qwb.V, qwb.x(), qwb.R(), qwb.y(), 0, 32);
                                aVar.a();
                                Context context = zt4.f13129a;
                                if (context == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("context");
                                    context = null;
                                }
                                boolean c = aVar.c(context);
                                boolean h = aVar.h();
                                Bundle bundle = photoItemViewData.l;
                                bundle.putBoolean("result_key_is_cshot_being_taken", c);
                                bundle.putBoolean("result_key_is_fast_capture_temporary_tmp", h);
                            } else {
                                jVar = jVar2;
                            }
                            jVar2 = jVar;
                        }
                        if (!((Boolean) j.y("checkFocusHintAndSnapshotValid", new m0(eVar, str, intValue, z55))).booleanValue()) {
                            kg8.x("PhotoDataLoadingViewModel", 3, new k0(cVar, str));
                        } else {
                            kg8.x("PhotoDataLoadingViewModel", 3, new l0(str, cVar));
                            jVar2.v = str;
                            return z55;
                        }
                    }
                }
            }
        }
        return null;
    }
}
