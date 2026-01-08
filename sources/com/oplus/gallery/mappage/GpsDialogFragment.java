package com.oplus.gallery.mappage;

import androidx.fragment.app.DialogFragment;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GpsDialogFragment.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/mappage/GpsDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "mappage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nGpsDialogFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GpsDialogFragment.kt\ncom/oplus/gallery/mappage/GpsDialogFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,98:1\n1#2:99\n*E\n"})
/* loaded from: classes9.dex */
public final class GpsDialogFragment extends DialogFragment {
    public static final /* synthetic */ int f = 0;
    public boolean d;
    public Function0<Unit> e;

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001a, code lost:
        if (r5 == null) goto L_0x001c;
     */
    @Override // androidx.fragment.app.DialogFragment
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.app.Dialog onCreateDialog(android.os.Bundle r5) {
        /*
            r4 = this;
            android.content.Context r5 = r4.getContext()
            r0 = 0
            if (r5 == 0) goto L_0x001c
            boolean r1 = r4.isAdded()
            if (r1 == 0) goto L_0x0015
            boolean r1 = r4.isDetached()
            if (r1 != 0) goto L_0x0015
            r1 = 1
            goto L_0x0016
        L_0x0015:
            r1 = 0
        L_0x0016:
            if (r1 == 0) goto L_0x0019
            goto L_0x001a
        L_0x0019:
            r5 = r0
        L_0x001a:
            if (r5 != 0) goto L_0x0024
        L_0x001c:
            android.content.Context r5 = r4.requireContext()
            android.content.Context r5 = r5.getApplicationContext()
        L_0x0024:
            com.coui.appcompat.dialog.COUIAlertDialogBuilder r1 = new com.coui.appcompat.dialog.COUIAlertDialogBuilder
            r1.<init>(r5)
            boolean r5 = r4.d
            if (r5 == 0) goto L_0x0030
            int r5 = com.oplus.gallery.mappage.R$string.permission_denied_title
            goto L_0x0032
        L_0x0030:
            int r5 = com.oplus.gallery.mappage.R$string.location_dialog_title
        L_0x0032:
            r1.mo84setTitle(r5)
            boolean r5 = r4.d
            if (r5 == 0) goto L_0x003c
            int r5 = com.oplus.gallery.mappage.R$string.permission_denied_content
            goto L_0x003e
        L_0x003c:
            int r5 = com.oplus.gallery.mappage.R$string.location_dialog_content
        L_0x003e:
            r1.setMessage(r5)
            int r5 = com.oplus.gallery.basebiz.R$string.common_settings
            com.oplus.aiunit.vision.g4b r2 = new com.oplus.aiunit.vision.g4b
            r3 = 2
            r2.<init>(r4, r3)
            r1.setPositiveButton(r5, r2)
            int r4 = com.oplus.gallery.basebiz.R$string.common_cancel
            r1.setNegativeButton(r4, r0)
            androidx.appcompat.app.AlertDialog r4 = r1.create()
            java.lang.String r5 = "create(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.mappage.GpsDialogFragment.onCreateDialog(android.os.Bundle):android.app.Dialog");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.e = null;
    }
}
