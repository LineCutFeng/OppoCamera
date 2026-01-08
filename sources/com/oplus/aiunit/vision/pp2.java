package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.cshot_page.ui.section.CShotMenuSection;
import com.oplus.gallery.cshot_page.viewmodel.CShotViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotMenuSection.kt */
/* loaded from: classes8.dex */
public final class pp2 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ CShotMenuSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pp2(CShotMenuSection cShotMenuSection) {
        super(1);
        this.this$0 = cShotMenuSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        np2 np2 = this.this$0.D().X().f;
        if (np2 != null) {
            kg8.A("CShotMenuExecutor", "[doAction] action: " + i);
            for (ip2 ip2 : np2.f7692a) {
                if (i == ip2.b) {
                    CShotViewModel cShotViewModel = ip2.c;
                    Integer value = cShotViewModel.x.getValue();
                    vbb vbb = value != null ? (vbb) cShotViewModel.A.b(value.intValue()) : null;
                    String str = ip2.f5582a;
                    if (vbb == null) {
                        kg8.o(str, "[execute] error, viewData or mediaItem is null!", null);
                    } else {
                        fue b = fue.b(vbb.getId());
                        Intrinsics.checkNotNullExpressionValue(b, "fromString(...)");
                        MediaObject g = j45.g(b);
                        qlc qlc = g instanceof qlc ? (qlc) g : null;
                        if (qlc == null) {
                            kg8.o(str, "[execute] error, viewData or mediaItem is null!", null);
                        } else {
                            ip2.c(vbb, qlc);
                        }
                    }
                }
            }
        }
    }
}
