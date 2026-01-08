package com.oplus.gallery.cshot_page.ui.section.cshotpagersection;

import com.oplus.aiunit.vision.hq2;
import com.oplus.gallery.cshot_page.ui.section.cshotpagersection.d;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CShotPhotoSlotLoadingProxy.kt */
@SourceDebugExtension({"SMAP\nCShotPhotoSlotLoadingProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CShotPhotoSlotLoadingProxy.kt\ncom/oplus/gallery/cshot_page/ui/section/cshotpagersection/CShotPhotoSlotLoadingProxy$setupCShotPagerOverlay$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,621:1\n1#2:622\n*E\n"})
/* loaded from: classes8.dex */
public final class e extends Lambda implements Function1<hq2, Unit> {
    final /* synthetic */ Function1<hq2, Unit> $setSlotStateFunc;
    final /* synthetic */ d.C0756d $slotViewData;
    final /* synthetic */ com.oplus.gallery.photopager.d $this_setupCShotPagerOverlay;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.hq2, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e(d.C0756d dVar, Function1<? super hq2, Unit> function1, com.oplus.gallery.photopager.d dVar2) {
        super(1);
        this.$slotViewData = dVar;
        this.$setSlotStateFunc = function1;
        this.$this_setupCShotPagerOverlay = dVar2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(hq2 hq2) {
        invoke(hq2);
        return Unit.INSTANCE;
    }

    public final void invoke(hq2 hq2) {
        Intrinsics.checkNotNullParameter(hq2, "cShotPagerOverlay");
        d.C0756d dVar = this.$slotViewData;
        if (dVar.d == null) {
            dVar.d = hq2;
            this.$setSlotStateFunc.invoke(hq2);
            this.$this_setupCShotPagerOverlay.c(hq2);
        }
    }
}
