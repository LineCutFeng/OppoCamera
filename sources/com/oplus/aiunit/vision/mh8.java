package com.oplus.aiunit.vision;

import com.oplus.aiuint.open.bestface.plugin.GroupPhotoBestFace;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GPExpressionOptEngine.kt */
/* loaded from: classes9.dex */
public final class mh8 extends Lambda implements Function0<String> {
    final /* synthetic */ GroupPhotoBestFace $bestFace;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mh8(GroupPhotoBestFace groupPhotoBestFace) {
        super(0);
        this.$bestFace = groupPhotoBestFace;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("<optimizeExpression> errorCode=");
        GroupPhotoBestFace groupPhotoBestFace = this.$bestFace;
        sb.append(groupPhotoBestFace != null ? Integer.valueOf(groupPhotoBestFace.getError()) : null);
        return sb.toString();
    }
}
