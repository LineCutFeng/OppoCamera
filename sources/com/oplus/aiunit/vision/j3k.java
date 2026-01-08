package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBindings;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.dialog.widget.COUIAlertDialogClipCornerLinearLayout;
import com.coui.appcompat.dialog.widget.COUIDialogTitle;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.R$style;
import com.oplus.gallery.videoeditorpage.databinding.VideoeditorDialogSettingsCoverBinding;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SettingsCoverDialog.kt */
/* loaded from: classes11.dex */
public final class j3k {

    /* renamed from: a  reason: collision with root package name */
    public final View.OnClickListener f5739a;
    public final View.OnClickListener b;
    public final VideoeditorDialogSettingsCoverBinding c;
    public final AlertDialog d;

    public j3k(Context context, eu6 eu6, fu6 fu6) {
        View findChildViewById;
        View findChildViewById2;
        WindowManager.LayoutParams attributes;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eu6, "selectVideoListener");
        Intrinsics.checkNotNullParameter(fu6, "selectAlbumListener");
        this.f5739a = eu6;
        this.b = fu6;
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(context, R$style.ResolutionTypeDialogStyle);
        View inflate = LayoutInflater.from(context).inflate(R$layout.videoeditor_dialog_settings_cover, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        int i = R$id.cancel;
        AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(inflate, i);
        if (appCompatTextView != null) {
            i = R$id.select_album;
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.findChildViewById(inflate, i);
            if (!(appCompatTextView2 == null || (findChildViewById = ViewBindings.findChildViewById(inflate, (i = R$id.select_album_line))) == null)) {
                i = R$id.select_video;
                AppCompatTextView appCompatTextView3 = (AppCompatTextView) ViewBindings.findChildViewById(inflate, i);
                if (!(appCompatTextView3 == null || (findChildViewById2 = ViewBindings.findChildViewById(inflate, (i = R$id.select_video_line))) == null)) {
                    i = R$id.tv_title;
                    if (((COUIDialogTitle) ViewBindings.findChildViewById(inflate, i)) != null) {
                        COUIAlertDialogClipCornerLinearLayout cOUIAlertDialogClipCornerLinearLayout = (COUIAlertDialogClipCornerLinearLayout) inflate;
                        this.c = new VideoeditorDialogSettingsCoverBinding(cOUIAlertDialogClipCornerLinearLayout, appCompatTextView, appCompatTextView2, findChildViewById, appCompatTextView3, findChildViewById2);
                        cOUIAlertDialogBuilder.setView(cOUIAlertDialogClipCornerLinearLayout);
                        cOUIAlertDialogBuilder.setBlurBackgroundDrawable(true);
                        cOUIAlertDialogBuilder.setWindowAnimStyle(R$style.dialogSettingsSoverAnimation);
                        cOUIAlertDialogBuilder.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.oplus.aiunit.vision.i3k
                            /* JADX WARNING: Code restructure failed: missing block: B:5:0x0010, code lost:
                                if (r2.isShowing() == true) goto L_0x0014;
                             */
                            @Override // android.content.DialogInterface.OnDismissListener
                            /* Code decompiled incorrectly, please refer to instructions dump. */
                            public final void onDismiss(android.content.DialogInterface r2) {
                                /*
                                    r1 = this;
                                    java.lang.String r2 = "this$0"
                                    com.oplus.aiunit.vision.j3k r1 = com.oplus.aiunit.vision.j3k.this
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r2)
                                    androidx.appcompat.app.AlertDialog r2 = r1.d
                                    if (r2 == 0) goto L_0x0013
                                    boolean r2 = r2.isShowing()
                                    r0 = 1
                                    if (r2 != r0) goto L_0x0013
                                    goto L_0x0014
                                L_0x0013:
                                    r0 = 0
                                L_0x0014:
                                    if (r0 == 0) goto L_0x001d
                                    androidx.appcompat.app.AlertDialog r1 = r1.d
                                    if (r1 == 0) goto L_0x001d
                                    r1.dismiss()
                                L_0x001d:
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.i3k.onDismiss(android.content.DialogInterface):void");
                            }
                        });
                        AlertDialog create = cOUIAlertDialogBuilder.create();
                        Window window = create.getWindow();
                        if (!(window == null || (attributes = window.getAttributes()) == null)) {
                            Intrinsics.checkNotNull(attributes);
                            attributes.width = -1;
                            attributes.height = -2;
                            attributes.gravity = 81;
                            attributes.y = create.getContext().getResources().getDimensionPixelSize(R$dimen.videoeditor_settings_cover_dialog_show_bottom_margin);
                        }
                        this.d = create;
                        appCompatTextView3.setOnClickListener(new fal(this, 1));
                        appCompatTextView2.setOnClickListener(new bs4(this, 2));
                        appCompatTextView.setOnClickListener(new lal(this, 2));
                        return;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }
}
