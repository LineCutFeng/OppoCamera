package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.aiunit.vision.ng5;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.detect.FaceState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BestTakeSupportCheckStrategy.kt */
/* loaded from: classes10.dex */
public final class o22 extends gim {
    public final /* synthetic */ m22 b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o22(Function1<? super NotificationAction, Unit> function1, m22 m22) {
        super(function1);
        this.b = m22;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        ng5.a aVar;
        Intrinsics.checkNotNullParameter(bundle, "param");
        ng5 ng5 = this.b.b;
        FaceState faceState = null;
        if (ng5 instanceof ng5.a) {
            aVar = (ng5.a) ng5;
        } else {
            aVar = null;
        }
        if (aVar != null) {
            faceState = aVar.f7586a;
        }
        if (faceState == FaceState.FACE) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.gim
    public final NotificationAction.ToastAction e() {
        return new NotificationAction.ToastAction(Integer.valueOf(R$string.picture3d_photo_editor_repair_toast_no_face), null, null, 6);
    }
}
