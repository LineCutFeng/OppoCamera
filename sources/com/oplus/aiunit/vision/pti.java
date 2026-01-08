package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.aiunit.vision.ng5;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.detect.FaceState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RepairSupportCheckStrategy.kt */
/* loaded from: classes10.dex */
public final class pti extends gim {
    public final /* synthetic */ nti b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pti(Function1<? super NotificationAction, Unit> function1, nti nti) {
        super(function1);
        this.b = nti;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        ng5.a aVar;
        Intrinsics.checkNotNullParameter(bundle, "param");
        ng5 ng5 = this.b.f7767a;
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
