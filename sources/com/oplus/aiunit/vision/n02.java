package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.qlc;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.track.EditErrorCode;
import com.oplus.gallery.photoeditor.track.EditExceptionType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BeautySupportCheckStrategy.kt */
/* loaded from: classes10.dex */
public final class n02 extends gim {
    public final /* synthetic */ k02 b;
    public final /* synthetic */ Context c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n02(Function1<? super NotificationAction, Unit> function1, k02 k02, Context context) {
        super(function1);
        this.b = k02;
        this.c = context;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        boolean z = true;
        if (((Boolean) this.b.d.getValue()).booleanValue()) {
            if (new wx2(this.c).f11893a == null) {
                z = false;
            }
            if (!z) {
                int i = R$id.strategy_beauty;
                int ordinal = EditExceptionType.CAMERA_EXCEPTION.ordinal();
                int ordinal2 = EditErrorCode.CAMERA_CONTEXT_EXCEPTION.ordinal();
                qlc.a aVar = qlc.U;
                Intrinsics.checkNotNull(aVar);
                sh6.a(ordinal, ordinal2, "getCameraContextFailed", i, aVar);
            }
        }
        return z;
    }

    @Override // com.oplus.aiunit.vision.gim
    public final NotificationAction.ToastAction e() {
        return new NotificationAction.ToastAction(Integer.valueOf(R$string.picture3d_editor_text_beauty_can_not_use_for_the_moment), null, null, 6);
    }
}
