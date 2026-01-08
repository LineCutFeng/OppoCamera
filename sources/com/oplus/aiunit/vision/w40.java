package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.gao;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class w40 implements gao.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ x40 f11546a;

    public /* synthetic */ w40(x40 x40) {
        this.f11546a = x40;
    }

    @Override // com.oplus.aiunit.vision.gao.b
    public final void E(boolean z) {
        x40 x40 = this.f11546a;
        Intrinsics.checkNotNullParameter(x40, "this$0");
        kg8.e("AiIDPhotoFloatWindowManager", "[onWindowStateChanged] showWindow->" + z, null);
        x40.d = false;
    }
}
