package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OcrEmbeddingAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class itd extends fp1 implements zfa {
    public final itd g = this;
    public final String h = "OCR_Text";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public itd(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.vision.fp1
    public final int Y0() {
        return 2;
    }

    @Override // com.oplus.aiunit.vision.p9a
    public final String getTag() {
        return "Search.OcrEmbeddingAbilityImpl";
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
