package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.framework.abilities.cast.action.CastSlideTo;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoPageCastingManager.kt */
@SourceDebugExtension({"SMAP\nPhotoPageCastingManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPageCastingManager.kt\ncom/oplus/gallery/photo_page/viewmodel/outputmanager/PhotoPageCastingManager$diffedFocusViewDataCollector$1$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,914:1\n1#2:915\n*E\n"})
/* loaded from: classes8.dex */
public final class uig extends Lambda implements Function0<Unit> {
    final /* synthetic */ sig this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uig(sig sig) {
        super(0);
        this.this$0 = sig;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        PhotoItemViewData photoItemViewData;
        CastSlideTo castSlideTo;
        jj5 value = this.this$0.f9938a.H().f.getValue();
        if (value != null && (photoItemViewData = value.b) != null) {
            sig sig = this.this$0;
            int i = sig.p;
            sig.p = photoItemViewData.b;
            kg8.c("PhotoPageCastingManager", 3, new vig(i, sig));
            boolean boolean$default = ExtraMap.getBoolean$default(photoItemViewData.k, "isSupportCasting", false, 2, null);
            sig.r = boolean$default;
            if (!boolean$default) {
                x5a j6 = sig.j6();
                if (j6 != null) {
                    j6.C3(null, false, true);
                    return;
                }
                return;
            }
            x5a j62 = sig.j6();
            boolean z = j62 != null && j62.L5();
            if (!z) {
                sig.a(true);
                return;
            }
            bd2.g(sig.e, Boolean.valueOf(z));
            bd2.g(sig.f, Boolean.valueOf(z && t0d.n(photoItemViewData.h)));
            x5a j63 = sig.j6();
            if (j63 != null) {
                int i2 = sig.p;
                if (i == -1) {
                    castSlideTo = CastSlideTo.SLIDE_TO_NONE;
                } else if (i2 < i) {
                    castSlideTo = CastSlideTo.SLIDE_TO_RIGHT;
                } else {
                    castSlideTo = CastSlideTo.SLIDE_TO_LEFT;
                }
                kg8.c("PhotoPageCastingManager", 3, new wig(castSlideTo));
                j63.C6(n73.a(castSlideTo, false, false, sig.p, true), null);
            }
        }
    }
}
