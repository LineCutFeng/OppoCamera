package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.viewmodel.base.SectionDiffer;
import com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel;
import com.oplus.gallery.photopager.PhotoPager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PresentationContentView.kt */
@SourceDebugExtension({"SMAP\nPresentationContentView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PresentationContentView.kt\ncom/oplus/gallery/cast_page/ui/PresentationContentView$subscribeData$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,430:1\n1#2:431\n*E\n"})
/* loaded from: classes8.dex */
public final class boh extends Lambda implements Function1<PresentationContentViewModel.d, Unit> {
    final /* synthetic */ ynh this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public boh(ynh ynh) {
        super(1);
        this.this$0 = ynh;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PresentationContentViewModel.d dVar) {
        invoke(dVar);
        return Unit.INSTANCE;
    }

    public final void invoke(PresentationContentViewModel.d dVar) {
        PhotoPager photoPager;
        if (dVar != null) {
            ynh ynh = this.this$0;
            ynh.getClass();
            kg8.i("PresentationContentView", new koh(ynh, dVar), 2);
            int i = PresentationContentViewModel.X;
            int c = PresentationContentViewModel.Companion.c(ynh.b.u);
            if (c <= 0) {
                kg8.e("PresentationContentView", "[updatePhotoPagerDataSet] invalid dataCount(" + c + "), exit", null);
                return;
            }
            boolean z = true;
            PresentationContentViewModel.j jVar = dVar.b;
            PresentationContentViewModel.j jVar2 = dVar.f13744a;
            if (!(jVar2 != null && jVar2.f13749a == jVar.f13749a) && jVar.b == null) {
                oph oph = ynh.g;
                if (oph != null) {
                    oph.f13059a.a(umg.INSTANCE);
                    return;
                }
                return;
            }
            SectionDiffer<?> sectionDiffer = jVar.b;
            if (sectionDiffer == null || !sectionDiffer.e()) {
                z = false;
            }
            SectionDiffer<?> sectionDiffer2 = jVar.b;
            if (sectionDiffer2 != null) {
                sectionDiffer2.b(ynh.i);
            }
            if (z && (photoPager = ynh.f) != null) {
                photoPager.postOnAnimation(new xnh(0, photoPager, ynh));
            }
        }
    }
}
