package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.kxg;
import com.oplus.gallery.photo_page.ui.b;
import com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsPanelSection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoDetailsPanelSection.kt */
@SourceDebugExtension({"SMAP\nPhotoDetailsPanelSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoDetailsPanelSection.kt\ncom/oplus/gallery/photo_page/ui/section/details/PhotoDetailsPanelSection$slotOverlayRecords$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,413:1\n1#2:414\n*E\n"})
/* loaded from: classes9.dex */
public final class pqf<T extends kxg> implements b.d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoDetailsPanelSection f8615a;

    public pqf(PhotoDetailsPanelSection photoDetailsPanelSection) {
        this.f8615a = photoDetailsPanelSection;
    }

    @Override // com.oplus.gallery.photo_page.ui.b.d
    public final void a(kxg kxg) {
        lpf lpf;
        Intrinsics.checkNotNullParameter(kxg, "overlay");
        if (kxg instanceof lpf) {
            lpf = (lpf) kxg;
        } else {
            lpf = null;
        }
        if (lpf != null) {
            re5 e0 = this.f8615a.e0();
            e0.getClass();
            Intrinsics.checkNotNullParameter(lpf, "overlay");
            int o = lpf.o();
            boolean contains = e0.c.contains(Integer.valueOf(o));
            kg8.b("DetailOverlayManger", 3, "recycleOverlay overlay " + lpf + ", lastOutMapWindowIndex " + e0.c + ", overlayInLastOutWindow " + contains);
            if (e0.c.contains(Integer.valueOf(o))) {
                lpf.r(o, "recycleOverlay");
            }
            une une = (une) e0.b.getValue();
            une.getClass();
            Intrinsics.checkNotNullParameter(lpf, "overlay");
            une.c.release(lpf);
        }
    }
}
