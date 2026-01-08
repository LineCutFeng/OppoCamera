package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageSelfSplittingManager.kt */
/* loaded from: classes8.dex */
public final class hlg extends Lambda implements Function1<d4l, Unit> {
    final /* synthetic */ jlg this$0;

    /* compiled from: PhotoPageSelfSplittingManager.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ d4l $splitUsability;
        final /* synthetic */ jlg this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(d4l d4l, jlg jlg) {
            super(0);
            this.$splitUsability = d4l;
            this.this$0 = jlg;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateSelfSplitState]  isChanged=" + Intrinsics.areEqual(this.$splitUsability, this.this$0.f5947a.getValue()) + ", usability=" + this.$splitUsability + ' ';
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hlg(jlg jlg) {
        super(1);
        this.this$0 = jlg;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(d4l d4l) {
        invoke(d4l);
        return Unit.INSTANCE;
    }

    public final void invoke(d4l d4l) {
        Intrinsics.checkNotNullParameter(d4l, "splitUsability");
        kg8.i("PhotoPageSelfSplitManager", new a(d4l, this.this$0), 2);
        bd2.g(this.this$0.f5947a, d4l);
    }
}
