package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SidePaneCacheMediaSet.kt */
/* loaded from: classes8.dex */
public final class jlk extends wmc {
    public final String q;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jlk(fue fue, String str) {
        super(MediaObject.k());
        Intrinsics.checkNotNullParameter(fue, "path");
        Intrinsics.checkNotNullParameter(str, "modelType");
        this.q = str;
        this.b = fue;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "SidePaneCacheMediaSet";
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final boolean T() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final long a0() {
        long k = MediaObject.k();
        this.f13572a = k;
        return k;
    }
}
