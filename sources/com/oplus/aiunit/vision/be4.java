package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.aiunit.vision.pa4;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollagePopoutViewModel.kt */
/* loaded from: classes8.dex */
public final class be4 extends Lambda implements Function1<Bundle, Unit> {
    final /* synthetic */ ae4 this$0;

    /* compiled from: CollagePopoutViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Bundle $bundle;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Bundle bundle) {
            super(0);
            this.$bundle = bundle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "checkPopoutSupportability: " + this.$bundle;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public be4(ae4 ae4) {
        super(1);
        this.this$0 = ae4;
    }

    public final void invoke(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        kg8.c("CollagePopoutViewModel", 3, new a(bundle));
        Float valueOf = bundle.containsKey("model_download_progress") ? Float.valueOf(bundle.getFloat("model_download_progress")) : null;
        boolean z = bundle.getBoolean("model_download_start");
        boolean z2 = bundle.getBoolean("model_download_success");
        boolean z3 = bundle.getBoolean("model_download_cancel");
        int i = bundle.getInt("model_download_error_code");
        if (z) {
            this.this$0.t.mo1583trySendJP2dKIU(new pa4.b());
        }
        if (valueOf != null) {
            this.this$0.t.mo1583trySendJP2dKIU(new pa4.a(valueOf.floatValue()));
        }
        if (z2) {
            this.this$0.t.mo1583trySendJP2dKIU(new pa4.b());
        }
        if (z3) {
            this.this$0.t.mo1583trySendJP2dKIU(new pa4.b());
        }
        if (i != 0) {
            this.this$0.t.mo1583trySendJP2dKIU(new pa4.b());
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
        invoke(bundle);
        return Unit.INSTANCE;
    }
}
