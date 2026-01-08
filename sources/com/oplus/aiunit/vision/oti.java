package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Size;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.R$string;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RepairSupportCheckStrategy.kt */
@SourceDebugExtension({"SMAP\nRepairSupportCheckStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RepairSupportCheckStrategy.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/repair/RepairSupportCheckStrategy$getInterceptors$imageSizeInterceptor$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,107:1\n1#2:108\n*E\n"})
/* loaded from: classes10.dex */
public final class oti extends gim {
    public final /* synthetic */ Size b;
    public final /* synthetic */ Context c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oti(Application application, Size size, Function1 function1) {
        super(function1);
        this.b = size;
        this.c = application;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        Size size = this.b;
        if (size == null) {
            return true;
        }
        if (size.getWidth() * size.getHeight() < 20971520) {
            if (size.getWidth() * size.getHeight() > 102400) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.gim
    public final NotificationAction.ToastAction e() {
        int i;
        String str;
        Size size = this.b;
        if (size != null) {
            i = size.getWidth() * size.getHeight();
        } else {
            i = 0;
        }
        Context context = this.c;
        if (i > 20971520) {
            str = context.getString(R$string.picture3d_photo_editor_repair_toast_unsupport_max_size, 20);
        } else {
            str = context.getString(R$string.picture3d_photo_editor_repair_toast_unsupport_min_size, 100);
        }
        Intrinsics.checkNotNull(str);
        return new NotificationAction.ToastAction(null, null, str, 3);
    }
}
