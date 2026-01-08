package com.oplus.aiunit.vision;

import com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PresentationContentView.kt */
@SourceDebugExtension({"SMAP\nPresentationContentView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PresentationContentView.kt\ncom/oplus/gallery/cast_page/ui/PresentationContentView$subscribeData$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,430:1\n1#2:431\n*E\n"})
/* loaded from: classes8.dex */
public final class coh extends Lambda implements Function1<PresentationContentViewModel.g, Unit> {
    final /* synthetic */ ynh this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public coh(ynh ynh) {
        super(1);
        this.this$0 = ynh;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PresentationContentViewModel.g gVar) {
        invoke(gVar);
        return Unit.INSTANCE;
    }

    public final void invoke(PresentationContentViewModel.g gVar) {
        if (gVar != null) {
            ynh ynh = this.this$0;
            ynh.getClass();
            kg8.i("PresentationContentView", new joh(ynh, gVar), 2);
            oph oph = ynh.g;
            if (oph != null) {
                oph.e(ynh.a());
            }
        }
    }
}
