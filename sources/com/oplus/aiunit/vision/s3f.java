package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: PetBRComponent.kt */
/* loaded from: classes9.dex */
public final class s3f extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.IntRef $maxGroupId;
    final /* synthetic */ Ref.IntRef $maxGroupIdSingle;
    final /* synthetic */ q3f this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s3f(Ref.IntRef intRef, Ref.IntRef intRef2, q3f q3f) {
        super(0);
        this.$maxGroupId = intRef;
        this.$maxGroupIdSingle = intRef2;
        this.this$0 = q3f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "queryExitMaxGroupId,  " + this.$maxGroupId.element + FileHighlighter.PARAMS_DIVIDER + this.$maxGroupIdSingle.element + " - " + this.this$0.c + FileHighlighter.PARAMS_DIVIDER + this.this$0.d;
    }
}
