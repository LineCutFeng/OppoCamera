package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BitmapDebugExt.kt */
/* loaded from: classes9.dex */
public final class g32 extends Lambda implements Function0<String> {
    final /* synthetic */ String $text;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g32(String str) {
        super(0);
        this.$text = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "addDebugText. Add failed. Bitmap is immutable. text=" + this.$text;
    }
}
