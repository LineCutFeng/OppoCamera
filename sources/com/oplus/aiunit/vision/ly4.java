package com.oplus.aiunit.vision;

import com.oplus.gallery.pictureeditorpage.CropImageFragment;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class ly4 implements vd8 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CropImageFragment f6962a;

    public /* synthetic */ ly4(CropImageFragment cropImageFragment) {
        this.f6962a = cropImageFragment;
    }

    @Override // com.oplus.aiunit.vision.vd8
    public final void c(qd8 qd8) {
        int i = CropImageFragment.r0;
        CropImageFragment cropImageFragment = this.f6962a;
        Intrinsics.checkNotNullParameter(cropImageFragment, "this$0");
        cropImageFragment.m0 = null;
        qja qja = (qja) qd8.get();
        if (!qd8.isCancelled()) {
            cropImageFragment.P2().sendMessage(cropImageFragment.P2().obtainMessage(1, qja));
        } else if (qja != null) {
            qja.b();
        }
    }
}
