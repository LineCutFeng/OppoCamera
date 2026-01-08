package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CaptionEmbeddingAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class n03 extends fp1 implements n5a {
    public final n03 g = this;
    public final String h = "Caption_Text";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n03(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.vision.fp1
    public final int Y0() {
        return 3;
    }

    @Override // com.oplus.aiunit.vision.p9a
    public final String getTag() {
        return "Search.CaptionEmbeddingAbilityImpl";
    }

    @Override // com.oplus.aiunit.vision.p9a
    public final String getType() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.m3a
    public final AutoCloseable n0() {
        return this.g;
    }
}
