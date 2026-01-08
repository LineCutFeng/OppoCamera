package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.view.SurfaceControl;
import com.oplus.aiunit.vision.px6;
import com.oplus.gallery.framework.abilities.hardware.IScreen;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HdrImageDrawableSession.kt */
/* loaded from: classes9.dex */
public final class cq9 extends xp1 {
    public int p;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cq9(IScreen.BrightenScene brightenScene, xla xla) {
        super(brightenScene, xla);
        Intrinsics.checkNotNullParameter(brightenScene, "scene");
    }

    @Override // com.oplus.aiunit.vision.xp1, com.oplus.aiunit.vision.xe2, com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession
    public final boolean H3(SurfaceControl.Transaction transaction, IHdrMetadataPack iHdrMetadataPack, px6 px6) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(iHdrMetadataPack, "metaDataPack");
        Intrinsics.checkNotNullParameter(px6, "edrApplyMode");
        boolean areEqual = Intrinsics.areEqual(px6, px6.a.f8727a);
        if ((this.p & 2) != 2 || areEqual) {
            boolean H3 = super.H3(transaction, iHdrMetadataPack, px6);
            if (H3) {
                this.p |= 2;
            }
            return H3;
        }
        kg8.b("HdrImageDrawableSession", 3, "The session already set or inherited metadata, ignore this request.");
        return true;
    }

    @Override // com.oplus.aiunit.vision.xp1, com.oplus.aiunit.vision.xe2, com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession
    public final boolean O7(SurfaceControl.Transaction transaction, Bitmap bitmap, px6 px6) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(px6, "edrApplyMode");
        boolean areEqual = Intrinsics.areEqual(px6, px6.a.f8727a);
        if ((this.p & 1) != 1 || areEqual) {
            boolean O7 = super.O7(transaction, bitmap, px6);
            if (O7) {
                this.p |= 1;
            }
            return O7;
        }
        kg8.b("HdrImageDrawableSession", 3, "The session already set or inherited mask image, ignore this request.");
        return true;
    }

    @Override // com.oplus.aiunit.vision.xe2
    public final xe2 a() {
        cq9 cq9 = new cq9(this.f12072a, this.k);
        cq9.c(this);
        return cq9;
    }

    @Override // com.oplus.aiunit.vision.xe2
    public final boolean c(xe2 xe2) {
        Intrinsics.checkNotNullParameter(xe2, "session");
        if (!super.c(xe2)) {
            return false;
        }
        if (xe2 instanceof cq9) {
            this.p = ((cq9) xe2).p;
            return true;
        }
        kg8.G(3, "HdrImageDrawableSession", "<inheritFrom> The given session " + xe2 + ", is not local hdr session when inherit from it.");
        return true;
    }

    @Override // com.oplus.aiunit.vision.xe2
    public final boolean k() {
        int i = this.p;
        if ((i & 1) <= 0 || (i & 2) <= 0) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.xe2
    public final void m() {
        this.p = 0;
    }
}
