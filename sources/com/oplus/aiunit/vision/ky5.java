package com.oplus.aiunit.vision;

import android.view.SurfaceControl;
import com.oplus.aiunit.vision.es9;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DualImageHdrMode.kt */
@SourceDebugExtension({"SMAP\nDualImageHdrMode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DualImageHdrMode.kt\ncom/oplus/gallery/photoeditor/renderer/brighten/DualImageHdrMode$invalidate$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,478:1\n1#2:479\n*E\n"})
/* loaded from: classes10.dex */
public final class ky5 extends Lambda implements Function0<Unit> {
    final /* synthetic */ ey5 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ky5(ey5 ey5) {
        super(0);
        this.this$0 = ey5;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        ey5 ey5 = this.this$0;
        rba rba = ey5.e;
        if (rba == null || !(!ey5.j)) {
            rba = null;
        }
        es9.b bVar = ey5.f3892a;
        boolean z = bVar.c;
        bVar.c = false;
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        if (rba != null) {
            ey5 ey52 = this.this$0;
            es9.b bVar2 = ey52.f3892a;
            boolean z2 = bVar2.f3828a;
            bVar2.f3828a = false;
            boolean z3 = bVar2.b;
            bVar2.b = false;
            qi8.b("DualImageHdrMode.enableHdrEffect", new jy5(ey52, z));
            if (z2) {
                ey5 ey53 = this.this$0;
                ey53.getClass();
                qi8.b("DualImageHdrMode.updateMask", new py5(ey53, transaction));
                ey5 ey54 = this.this$0;
                ey54.getClass();
                qi8.b("DualImageHdrMode.updateMetadata", new qy5(ey54, transaction));
            }
            if (z2 || z3) {
                ey5 ey55 = this.this$0;
                ey55.getClass();
                qi8.b("DualImageHdrMode.updateEdrParams", new oy5(ey55, transaction));
                return;
            }
            return;
        }
        ey5 ey56 = this.this$0;
        ey56.getClass();
        qi8.b("DualImageHdrMode.disableHdrEffect", new iy5(ey56, z));
        ey5 ey57 = this.this$0;
        ey57.getClass();
        qi8.b("DualImageHdrMode.updateEdrParams", new oy5(ey57, transaction));
    }
}
