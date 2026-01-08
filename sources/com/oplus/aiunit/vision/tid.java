package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.vision.a3a;
import com.oplus.aiunit.vision.er4;
import com.oplus.gallery.basebiz.R$string;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: NetworkPermissionAlertInterceptor.kt */
/* loaded from: classes10.dex */
public final class tid extends Lambda implements Function0<er4> {
    final /* synthetic */ uid<Object> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tid(uid<Object> uid) {
        super(0);
        this.this$0 = uid;
    }

    public static final void invoke$lambda$0(uid uid, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(uid, "this$0");
        vid.h(true);
        a3a.a<D> aVar = uid.f10877a;
        if (aVar != 0) {
            aVar.a(uid.b, uid.d);
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final er4 invoke() {
        er4.a aVar = new er4.a(this.this$0.e);
        int i = R$string.base_statement_agree;
        ih0 ih0 = new ih0(this.this$0, 2);
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
        cOUIAlertDialogBuilder.setPositiveButton(i, (DialogInterface.OnClickListener) ih0);
        cOUIAlertDialogBuilder.setMessage(com.oplus.gallery.photoeditor.R$string.picture3d_super_text_apply_network_to_convert_doc);
        cOUIAlertDialogBuilder.setNegativeButton(R$string.base_statement_refuse, (DialogInterface.OnClickListener) new sid());
        aVar.i(R$string.base_request_network_title);
        aVar.e(false);
        return aVar.a();
    }

    public static final void invoke$lambda$1(DialogInterface dialogInterface, int i) {
    }
}
