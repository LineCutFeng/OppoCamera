package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeVM.kt */
/* loaded from: classes10.dex */
public final class w8 extends Lambda implements Function0<String> {
    final /* synthetic */ gn7 $faceContent;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w8(gn7 gn7) {
        super(0);
        this.$faceContent = gn7;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("updateFaceFrameSelectedState  faceContent[");
        sb.append(this.$faceContent.c);
        sb.append("][");
        sb.append(this.$faceContent.b);
        sb.append("][");
        return mu7.a(sb, this.$faceContent.f4667a, ']');
    }
}
