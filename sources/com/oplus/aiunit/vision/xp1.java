package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.util.Size;
import android.view.SurfaceControl;
import com.oplus.aiunit.vision.px6;
import com.oplus.gallery.framework.abilities.hardware.IScreen;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseHdrImageDrawableSession.kt */
/* loaded from: classes9.dex */
public class xp1 extends xe2 {
    public wmn m;
    public SurfaceControl.Transaction n;
    public Size o = new Size(0, 0);

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xp1(IScreen.BrightenScene brightenScene, xla xla) {
        super(brightenScene, xla);
        Intrinsics.checkNotNullParameter(brightenScene, "scene");
    }

    @Override // com.oplus.aiunit.vision.xe2, com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession
    public boolean H3(SurfaceControl.Transaction transaction, IHdrMetadataPack iHdrMetadataPack, px6 px6) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(iHdrMetadataPack, "metaDataPack");
        Intrinsics.checkNotNullParameter(px6, "edrApplyMode");
        boolean H3 = super.H3(transaction, iHdrMetadataPack, px6);
        if (H3) {
            this.m = null;
        }
        return H3;
    }

    @Override // com.oplus.aiunit.vision.xe2, com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession
    public boolean O7(SurfaceControl.Transaction transaction, Bitmap bitmap, px6 px6) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(px6, "edrApplyMode");
        boolean O7 = super.O7(transaction, bitmap, px6);
        if (O7) {
            this.m = null;
        }
        return O7;
    }

    @Override // com.oplus.aiunit.vision.xe2, com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession
    public final boolean Z3(ux6 ux6, SurfaceControl.Transaction transaction, px6 px6) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(ux6, "parameters");
        Intrinsics.checkNotNullParameter(px6, "edrApplyMode");
        wmn wmn = this.m;
        boolean z3 = true;
        if (wmn == null || !wmn.b) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            if (wmn == null) {
                z2 = true;
            } else {
                boolean a2 = ux6.a();
                ux6 ux62 = wmn.f11769a;
                if (!a2 || !ux62.a()) {
                    z2 = !Intrinsics.areEqual(ux6, ux62);
                } else {
                    z2 = false;
                }
            }
            if (!z2) {
                if (bi8.B()) {
                    kg8.b("BaseHdrImageDrawableSession", 3, "setEdrParameters. Current posture is the same with last one, ignore.");
                }
                return false;
            }
        }
        if (!ux6.a()) {
            if (!k()) {
                kg8.l("BaseHdrImageDrawableSession", 3, "canSetEdrParameters. Current session is not active, should be ignored.", null);
                z3 = false;
            }
            if (!z3) {
                kg8.G(3, "BaseHdrImageDrawableSession", "setEdrParameters. Can't set edr parameters with condition invalid.");
                return false;
            }
        }
        if (this.m == null) {
            this.m = new wmn(0);
        }
        wmn wmn2 = this.m;
        if (wmn2 != null) {
            Intrinsics.checkNotNullParameter(ux6, "parameters");
            ux6 ux63 = wmn2.f11769a;
            ux63.getClass();
            Intrinsics.checkNotNullParameter(ux6, "sourceParams");
            ux63.b = ux6.b;
            ux63.f11012a = new Size(ux6.f11012a.getWidth(), ux6.f11012a.getHeight());
            int[] iArr = ux63.c;
            System.arraycopy(ux6.c, 0, iArr, 0, iArr.length);
            ux63.d.set(ux6.d);
            ux63.e.Q(ux6.e);
            wmn2.b = false;
        }
        this.n = transaction;
        n(new Size(ux6.f11012a.getWidth(), ux6.f11012a.getHeight()));
        boolean Z3 = super.Z3(ux6, transaction, px6);
        wmn wmn3 = this.m;
        if (wmn3 != null) {
            wmn3.b = Z3;
        }
        return Z3;
    }

    public final void n(Size size) {
        px6 px6;
        if (!Intrinsics.areEqual(this.o, size)) {
            if (size.getWidth() <= 0 || size.getHeight() <= 0) {
                this.o = size;
                kg8.l("BaseHdrImageDrawableSession", 3, "Content size is invalid size: " + this.o, null);
                return;
            }
            this.o = size;
            xla xla = this.k;
            if (xla != null) {
                SurfaceControl.Transaction transaction = this.n;
                if (transaction == null) {
                    transaction = new SurfaceControl.Transaction();
                }
                if (this.n == null) {
                    px6 = px6.e.f8731a;
                } else {
                    px6 = px6.d.f8730a;
                }
                xla.k(this, size, transaction, px6);
                return;
            }
            kg8.l("BaseHdrImageDrawableSession", 3, "Executor instance is null when set content size to SF.", null);
        }
    }

    @Override // com.oplus.aiunit.vision.xe2, com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession
    public final void reset() {
        m();
        n(new Size(0, 0));
        this.m = null;
    }
}
