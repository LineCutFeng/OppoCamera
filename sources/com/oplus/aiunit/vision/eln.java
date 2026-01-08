package com.oplus.aiunit.vision;

import android.content.Intent;
import com.oplus.backup.sdk.common.utils.Constants;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ViewAction.kt */
/* loaded from: classes8.dex */
public final class eln extends Lambda implements Function2<ka7, Intent, Boolean> {
    final /* synthetic */ fln this$0;

    /* compiled from: ViewAction.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        final /* synthetic */ ka7 $ensuredIntent;
        final /* synthetic */ Intent $intent;
        final /* synthetic */ fln this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(fln fln, ka7 ka7, Intent intent) {
            super(0);
            this.this$0 = fln;
            this.$ensuredIntent = ka7;
            this.$intent = intent;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(this.this$0.d(this.$ensuredIntent, this.$intent));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eln(fln fln) {
        super(2);
        this.this$0 = fln;
    }

    public final Boolean invoke(ka7 ka7, Intent intent) {
        Intrinsics.checkNotNullParameter(ka7, "ensuredIntent");
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        return (Boolean) qi8.b(this.this$0.getClass().getSimpleName().concat(".onHandleIntent"), new a(this.this$0, ka7, intent));
    }
}
