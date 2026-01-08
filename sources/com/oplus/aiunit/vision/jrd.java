package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import android.os.Handler;
import com.oplus.aiunit.vision.krd;
import com.oplus.gallery.business_lib.cloudsync.CloudSyncOpenEntrance;
import com.oplus.gallery.business_lib.ui.dialog.OldHiddenOfflineDialog;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OPOldHiddenCollectionHelper.kt */
@SourceDebugExtension({"SMAP\nOPOldHiddenCollectionHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OPOldHiddenCollectionHelper.kt\ncom/oplus/gallery/business_lib/model/data/oldhidden/OPOldHiddenCollectionHelper$cloudDialogListener$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,953:1\n1#2:954\n*E\n"})
/* loaded from: classes8.dex */
public final class jrd extends Lambda implements Function0<DialogInterface.OnClickListener> {
    final /* synthetic */ zrd this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jrd(zrd zrd) {
        super(0);
        this.this$0 = zrd;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$1(zrd zrd, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(zrd, "this$0");
        if (i == -3) {
            zrd.b = true;
            e01.c().T0((krd.a) zrd.u.getValue());
            e01.c().n(zrd.f13110a, true, CloudSyncOpenEntrance.OP_OLD_HIDDEN_COLLECTION, true);
            ((Handler) zrd.j.getValue()).postDelayed((Runnable) zrd.p.getValue(), 750);
        } else if (i == -2) {
            String str = zrd.v;
            OldHiddenOfflineDialog i2 = zrd.i();
            if (!i2.isShowing()) {
                i2.show();
            }
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final DialogInterface.OnClickListener invoke() {
        return new ird(this.this$0, 0);
    }
}
