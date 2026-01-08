package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.R$string;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BestTakeSupportCheckStrategy.kt */
/* loaded from: classes10.dex */
public final class n22 extends gim {

    /* compiled from: BestTakeSupportCheckStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isScannerIdle;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z) {
            super(0);
            this.$isScannerIdle = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isScannerIdle: " + this.$isScannerIdle;
        }
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        boolean O = e01.i().O();
        kg8.c("BestTakeSupportCheckStrategy", 3, new a(O));
        return O;
    }

    @Override // com.oplus.aiunit.vision.gim
    public final NotificationAction.ToastAction e() {
        return new NotificationAction.ToastAction(Integer.valueOf(R$string.photoeditorpage_best_take_scanning_again_prompt), null, null, 6);
    }
}
