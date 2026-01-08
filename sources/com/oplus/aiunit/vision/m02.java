package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.R$string;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: BeautySupportCheckStrategy.kt */
/* loaded from: classes10.dex */
public final class m02 extends gim {
    public final /* synthetic */ k02 b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m02(Function1<? super NotificationAction, Unit> function1, k02 k02) {
        super(function1);
        this.b = k02;
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0049 A[ORIG_RETURN, RETURN] */
    @Override // com.oplus.aiunit.vision.tp4
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b(android.os.Bundle r3) {
        /*
            r2 = this;
            java.lang.String r0 = "param"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.oplus.aiunit.vision.k02 r2 = r2.b
            kotlin.Lazy r3 = r2.d
            java.lang.Object r3 = r3.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            com.oplus.aiunit.vision.ng5 r0 = r2.f6106a
            r1 = 0
            if (r3 != 0) goto L_0x0037
            kotlin.Lazy r2 = r2.e
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 != 0) goto L_0x0047
            boolean r2 = r0 instanceof com.oplus.aiunit.vision.ng5.a
            if (r2 == 0) goto L_0x002d
            com.oplus.aiunit.vision.ng5$a r0 = (com.oplus.aiunit.vision.ng5.a) r0
            goto L_0x002e
        L_0x002d:
            r0 = r1
        L_0x002e:
            if (r0 == 0) goto L_0x0032
            com.oplus.gallery.photoeditor.editingvvm.detect.FaceState r1 = r0.f7586a
        L_0x0032:
            com.oplus.gallery.photoeditor.editingvvm.detect.FaceState r2 = com.oplus.gallery.photoeditor.editingvvm.detect.FaceState.FACE
            if (r1 != r2) goto L_0x0049
            goto L_0x0047
        L_0x0037:
            boolean r2 = r0 instanceof com.oplus.aiunit.vision.ng5.a
            if (r2 == 0) goto L_0x003e
            com.oplus.aiunit.vision.ng5$a r0 = (com.oplus.aiunit.vision.ng5.a) r0
            goto L_0x003f
        L_0x003e:
            r0 = r1
        L_0x003f:
            if (r0 == 0) goto L_0x0043
            com.oplus.gallery.photoeditor.editingvvm.detect.FaceState r1 = r0.f7586a
        L_0x0043:
            com.oplus.gallery.photoeditor.editingvvm.detect.FaceState r2 = com.oplus.gallery.photoeditor.editingvvm.detect.FaceState.FACE
            if (r1 != r2) goto L_0x0049
        L_0x0047:
            r2 = 1
            goto L_0x004a
        L_0x0049:
            r2 = 0
        L_0x004a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.m02.b(android.os.Bundle):boolean");
    }

    @Override // com.oplus.aiunit.vision.gim
    public final NotificationAction.ToastAction e() {
        return new NotificationAction.ToastAction(Integer.valueOf(R$string.picture3d_editor_text_face_beauty_no_face_detected), null, null, 6);
    }
}
