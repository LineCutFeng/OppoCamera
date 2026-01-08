package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentActivity;
import com.oplus.aiunit.vision.fel;
import com.oplus.aiunit.vision.mwe;
import com.oplus.gallery.foundation.authorizing.R$string;
import com.oplus.gallery.foundation.authorizing.ui.ListStatementBuilder;
import com.oplus.gallery.foundation.authorizing.ui.NormalStatementBuilder;
import com.support.dialog.R$style;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PermissionDialogHelper.kt */
/* loaded from: classes8.dex */
public final class mwe {

    /* renamed from: a  reason: collision with root package name */
    public static final int f7357a = R$string.authorizing_agree_use_of_privacy_title;
    public static final int b = R$string.authorizing_option_agree_and_use;
    public static final int c = R$string.authorizing_option_disagree;

    /* compiled from: PermissionDialogHelper.kt */
    /* loaded from: classes8.dex */
    public interface a {
        void a();
    }

    /* compiled from: PermissionDialogHelper.kt */
    /* loaded from: classes8.dex */
    public interface b {
        void a(ArrayList arrayList);
    }

    /* compiled from: PermissionDialogHelper.kt */
    /* loaded from: classes8.dex */
    public interface c {
        void b();
    }

    public static CharSequence a(Context context) {
        int i = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_check_details_msg_2;
        int i2 = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_privacy_policy;
        String string = context.getString(i2);
        int i3 = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_privacy_sharing_list;
        return new fel(context.getString(i, string, context.getString(i3)), new int[]{i2, i3}, new fel.a[]{new qok(context, 3), new rok(context)}).a(context);
    }

    public static void b(Context context, b bVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bVar, "positiveClick");
        int i = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_agree_use_of_batch_privacy_statement;
        int i2 = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_privacy_policy;
        String string = context.getString(i2);
        int i3 = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_privacy_sharing_list;
        CharSequence a2 = new fel(context.getString(i, string, context.getString(i3)), new int[]{i2, i3}, new fel.a[]{new kok(context, 3), new qum(context)}).a(context);
        String string2 = context.getString(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_person_album_sub_title);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = context.getString(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_person_album_sub_statement);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        wnb wnb = new wnb(string2, string3, false, "authorize_face_scan");
        String string4 = context.getString(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_request_update_and_download_sub_title);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        String string5 = context.getString(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_request_update_and_download_sub_statement);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        ArrayList arrayListOf = CollectionsKt.arrayListOf(wnb, new wnb(string4, string5, false, "authorize_request_server_update_and_download"));
        ListStatementBuilder listStatementBuilder = new ListStatementBuilder(context, R$style.COUIAlertDialog_BottomWarning);
        TextView textView = listStatementBuilder.d;
        if (textView != null) {
            textView.setText(a2);
        }
        listStatementBuilder.a(arrayListOf);
        listStatementBuilder.c(f7357a);
        listStatementBuilder.b(b, new nwe(bVar));
        Intrinsics.checkNotNullExpressionValue(listStatementBuilder.setNegativeButton(c, (DialogInterface.OnClickListener) new yj8(null, 1)).show(), "show(...)");
    }

    public static AlertDialog c(Activity activity, c cVar, a aVar) {
        Intrinsics.checkNotNullParameter(activity, "context");
        Intrinsics.checkNotNullParameter(cVar, "positiveClick");
        String string = activity.getString(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_cloud_sync_statement);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        CharSequence a2 = a(activity);
        NormalStatementBuilder normalStatementBuilder = new NormalStatementBuilder(activity, R$style.COUIAlertDialog_BottomWarning);
        normalStatementBuilder.a(string);
        normalStatementBuilder.b(a2);
        AlertDialog show = normalStatementBuilder.mo84setTitle(f7357a).setPositiveButton(b, (DialogInterface.OnClickListener) new iwe(cVar, 0)).setNegativeButton(c, (DialogInterface.OnClickListener) new jwe(aVar, 0)).show();
        Intrinsics.checkNotNullExpressionValue(show, "show(...)");
        return show;
    }

    public static AlertDialog d(Context context, c cVar, a aVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cVar, "positiveClick");
        String string = context.getString(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_request_server_update_and_download_statement);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        CharSequence a2 = a(context);
        NormalStatementBuilder normalStatementBuilder = new NormalStatementBuilder(context, R$style.COUIAlertDialog_BottomWarning);
        normalStatementBuilder.a(string);
        normalStatementBuilder.b(a2);
        AlertDialog show = normalStatementBuilder.mo84setTitle(f7357a).setPositiveButton(b, (DialogInterface.OnClickListener) new vj8(cVar, 1)).setNegativeButton(c, (DialogInterface.OnClickListener) new vve(aVar, 0)).show();
        Intrinsics.checkNotNullExpressionValue(show, "show(...)");
        return show;
    }

    public static AlertDialog e(Context context, c cVar, a aVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cVar, "positiveClick");
        String string = context.getString(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_gallery_map_statement);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        CharSequence a2 = a(context);
        NormalStatementBuilder normalStatementBuilder = new NormalStatementBuilder(context, R$style.COUIAlertDialog_BottomWarning);
        normalStatementBuilder.a(string);
        normalStatementBuilder.b(a2);
        AlertDialog show = normalStatementBuilder.mo84setTitle(f7357a).setPositiveButton(b, (DialogInterface.OnClickListener) new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.gwe
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                mwe.c cVar2 = mwe.c.this;
                Intrinsics.checkNotNullParameter(cVar2, "$positiveClick");
                cVar2.b();
            }
        }).setNegativeButton(c, (DialogInterface.OnClickListener) new hwe(aVar, 0)).show();
        Intrinsics.checkNotNullExpressionValue(show, "show(...)");
        return show;
    }

    public static AlertDialog f(Context context, c cVar, a aVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cVar, "positiveClick");
        String string = context.getString(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_location_resolve_statement);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        CharSequence a2 = a(context);
        NormalStatementBuilder normalStatementBuilder = new NormalStatementBuilder(context, R$style.COUIAlertDialog_BottomWarning);
        normalStatementBuilder.a(string);
        normalStatementBuilder.b(a2);
        AlertDialog show = normalStatementBuilder.mo84setTitle(f7357a).setPositiveButton(b, (DialogInterface.OnClickListener) new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.ewe
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                mwe.c cVar2 = mwe.c.this;
                Intrinsics.checkNotNullParameter(cVar2, "$positiveClick");
                cVar2.b();
            }
        }).setNegativeButton(c, (DialogInterface.OnClickListener) new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.fwe
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                mwe.a aVar2 = mwe.a.this;
                if (aVar2 != null) {
                    aVar2.a();
                }
            }
        }).show();
        Intrinsics.checkNotNullExpressionValue(show, "show(...)");
        return show;
    }

    public static void g(Context context, c cVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cVar, "positiveClick");
        String string = context.getString(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_person_album_statement);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        int i = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_check_details_msg_1;
        int i2 = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_privacy_policy;
        CharSequence a2 = new fel(context.getString(i, context.getString(i2)), new int[]{i2}, new fel.a[]{new u2b(context)}).a(context);
        NormalStatementBuilder normalStatementBuilder = new NormalStatementBuilder(context, R$style.COUIAlertDialog_BottomWarning);
        normalStatementBuilder.a(string);
        normalStatementBuilder.b(a2);
        Intrinsics.checkNotNullExpressionValue(normalStatementBuilder.mo84setTitle(f7357a).setPositiveButton(b, (DialogInterface.OnClickListener) new ak8(cVar, 1)).setNegativeButton(c, (DialogInterface.OnClickListener) new yve(null, 0)).show(), "show(...)");
    }

    public static void h(Context context, c cVar, pdk pdk) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cVar, "positiveClick");
        String string = context.getString(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_share_album_statement);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        CharSequence a2 = a(context);
        NormalStatementBuilder normalStatementBuilder = new NormalStatementBuilder(context, R$style.COUIAlertDialog_BottomWarning);
        normalStatementBuilder.a(string);
        normalStatementBuilder.b(a2);
        Intrinsics.checkNotNullExpressionValue(normalStatementBuilder.mo84setTitle(f7357a).setPositiveButton(b, (DialogInterface.OnClickListener) new kwe(cVar, 0)).setNegativeButton(c, (DialogInterface.OnClickListener) new lwe(pdk, 0)).show(), "show(...)");
    }

    public static void i(FragmentActivity fragmentActivity, g0n g0n, h0n h0n) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        Intrinsics.checkNotNullParameter(g0n, "positiveClick");
        String string = fragmentActivity.getString(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_travel_album_statement);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        CharSequence a2 = a(fragmentActivity);
        NormalStatementBuilder normalStatementBuilder = new NormalStatementBuilder(fragmentActivity, R$style.COUIAlertDialog_BottomWarning);
        normalStatementBuilder.a(string);
        normalStatementBuilder.b(a2);
        Intrinsics.checkNotNullExpressionValue(normalStatementBuilder.mo84setTitle(f7357a).setPositiveButton(b, (DialogInterface.OnClickListener) new zve(g0n, 0)).setNegativeButton(c, (DialogInterface.OnClickListener) new awe(h0n, 0)).show(), "show(...)");
    }
}
