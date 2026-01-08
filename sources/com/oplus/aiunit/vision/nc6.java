package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorAiIDPhotoState.kt */
/* loaded from: classes10.dex */
public final class nc6 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ rc6 this$0;

    /* compiled from: EditorAiIDPhotoState.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isSupport;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z) {
            super(0);
            this.$isSupport = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "switchState, ipu isSupport:" + this.$isSupport;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nc6(rc6 rc6) {
        super(1);
        this.this$0 = rc6;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        kg8.c("EditorAiIDPhotoState", 3, new a(z));
        if (z) {
            this.this$0.W();
        }
    }
}
