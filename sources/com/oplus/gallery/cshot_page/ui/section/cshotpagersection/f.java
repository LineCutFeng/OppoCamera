package com.oplus.gallery.cshot_page.ui.section.cshotpagersection;

import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.ci8;
import com.oplus.aiunit.vision.hq2;
import com.oplus.aiunit.vision.kf8;
import com.oplus.gallery.cshot_page.ui.section.cshotpagersection.d;
import com.oplus.gallery.cshot_page.widget.CShotAppUiObserverCheckBox;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotPhotoSlotLoadingProxy.kt */
/* loaded from: classes8.dex */
public final class f extends Lambda implements Function1<hq2, Unit> {
    final /* synthetic */ float $ratio;
    final /* synthetic */ d.C0756d $slotViewData;
    final /* synthetic */ com.oplus.gallery.photopager.d $this_setupCShotPagerOverlay;
    final /* synthetic */ d this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f(com.oplus.gallery.photopager.d dVar, d dVar2, float f, d.C0756d dVar3) {
        super(1);
        this.$this_setupCShotPagerOverlay = dVar;
        this.this$0 = dVar2;
        this.$ratio = f;
        this.$slotViewData = dVar3;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(hq2 hq2) {
        invoke(hq2);
        return Unit.INSTANCE;
    }

    public final void invoke(hq2 hq2) {
        Intrinsics.checkNotNullParameter(hq2, "overlay");
        hq2.c = this.$this_setupCShotPagerOverlay.b;
        boolean b = this.this$0.f13914a.Y().f.b(this.$this_setupCShotPagerOverlay.b);
        boolean z = hq2.d;
        CShotAppUiObserverCheckBox cShotAppUiObserverCheckBox = hq2.b;
        if (b != z) {
            hq2.d = b;
            cShotAppUiObserverCheckBox.post(new kf8(hq2, 3));
        }
        float f = this.$ratio;
        if (Float.compare(f, 0.0f) != 0) {
            hq2.e = f;
            cShotAppUiObserverCheckBox.setPhotoRatio(f);
        }
        int i = 0;
        if (bi8.f2380a ? ((Boolean) ci8.d0.getValue()).booleanValue() : false) {
            if (d.b(this.this$0, this.$slotViewData.b)) {
                i = 4;
            }
            cShotAppUiObserverCheckBox.setVisibility(i);
        }
    }
}
