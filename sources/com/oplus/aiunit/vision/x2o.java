package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ebi;
import com.oplus.gallery.business_lib.api.IWidgetDM;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WidgetModel.kt */
/* loaded from: classes9.dex */
public final class x2o extends yv8<v1o> {
    public final Lazy c = LazyKt.lazy(w2o.INSTANCE);

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x2o(fue fue, String str) {
        super(fue, str, true);
        Intrinsics.checkNotNullParameter(str, "modelType");
        Intrinsics.checkNotNullParameter(fue, "path");
    }

    public final List<cm5> g() {
        String str;
        v1o mediaSet = getMediaSet();
        if (mediaSet != null) {
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 26;
            aVar.g = "display_list_id = ?";
            if (mediaSet.B == 1) {
                str = "recommended";
            } else {
                str = mediaSet.A;
            }
            aVar.h = new String[]{str};
            aVar.k = mediaSet.H();
            aVar.m = new u1o();
            List<cm5> list = (List) loi.a(aVar, "exec(...)");
            if (list != null) {
                return list;
            }
        }
        return CollectionsKt.emptyList();
    }

    public final IWidgetDM h() {
        return (IWidgetDM) this.c.getValue();
    }
}
