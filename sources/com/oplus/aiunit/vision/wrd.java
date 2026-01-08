package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.oplus.gallery.business_lib.ui.dialog.SafeBoxEntryTipsDialog;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Job;

/* compiled from: OPOldHiddenCollectionHelper.kt */
@SourceDebugExtension({"SMAP\nOPOldHiddenCollectionHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OPOldHiddenCollectionHelper.kt\ncom/oplus/gallery/business_lib/model/data/oldhidden/OPOldHiddenCollectionHelper$showDownloadDialog$downloadDialogListener$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,953:1\n1#2:954\n*E\n"})
/* loaded from: classes8.dex */
public final class wrd extends Lambda implements Function0<DialogInterface.OnClickListener> {
    final /* synthetic */ zrd this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wrd(zrd zrd) {
        super(0);
        this.this$0 = zrd;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$1(zrd zrd, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(zrd, "this$0");
        if (i == -3) {
            zrd.c = 1;
            r8j.h(zrd.f13110a, null, "old_hidden_allow_mobile_network", true);
        } else if (i == -2) {
            zrd.c = 0;
        }
        zrd.k(zrd);
        ((Job) zrd.l.getValue()).start();
        SafeBoxEntryTipsDialog safeBoxEntryTipsDialog = (SafeBoxEntryTipsDialog) zrd.s.getValue();
        if (!safeBoxEntryTipsDialog.isShowing()) {
            safeBoxEntryTipsDialog.show();
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final DialogInterface.OnClickListener invoke() {
        return new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.vrd
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                wrd.invoke$lambda$1(zrd.this, dialogInterface, i);
            }
        };
    }
}
