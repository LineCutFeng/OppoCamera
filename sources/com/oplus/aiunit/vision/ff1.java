package com.oplus.aiunit.vision;

import com.oplus.aiunit.eraser.client.AutoCorrectionCallback;
import com.oplus.aiunit.eraser.data.AutoCorrectionResult;
import com.oplus.aiunit.vision.gf1;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class ff1 implements AutoCorrectionCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ gf1 f4106a;

    public /* synthetic */ ff1(gf1 gf1) {
        this.f4106a = gf1;
    }

    @Override // com.oplus.aiunit.eraser.client.AutoCorrectionCallback
    public final void onCorrectionResult(AutoCorrectionResult autoCorrectionResult) {
        gf1.a.invoke$lambda$3(this.f4106a, autoCorrectionResult);
    }
}
