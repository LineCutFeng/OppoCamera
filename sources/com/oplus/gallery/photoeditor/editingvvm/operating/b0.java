package com.oplus.gallery.photoeditor.editingvvm.operating;

import android.os.Bundle;
import com.oplus.aiunit.vision.kg8;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: RecoverPreviewManager.kt */
/* loaded from: classes10.dex */
public final class b0 extends Lambda implements Function1<Bundle, Unit> {
    final /* synthetic */ RecoverPreviewManager this$0;

    /* compiled from: RecoverPreviewManager.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $failReason;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(0);
            this.$failReason = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "invoke: fail process:" + this.$failReason;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b0(RecoverPreviewManager recoverPreviewManager) {
        super(1);
        this.this$0 = recoverPreviewManager;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
        invoke(bundle);
        return Unit.INSTANCE;
    }

    public final void invoke(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        kg8.H("RecoverPreviewManager", 3, new a(bundle.getString("failReason")));
        this.this$0.d();
    }
}
