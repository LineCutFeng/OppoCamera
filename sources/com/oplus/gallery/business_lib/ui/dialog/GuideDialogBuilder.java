package com.oplus.gallery.business_lib.ui.dialog;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.res.ResourcesCompat;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.dialog.widget.COUIDialogTitle;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.R$id;
import com.oplus.gallery.business_lib.R$layout;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GuideDialogBuilder.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/business_lib/ui/dialog/GuideDialogBuilder;", "Lcom/coui/appcompat/dialog/COUIAlertDialogBuilder;", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class GuideDialogBuilder extends COUIAlertDialogBuilder {

    /* renamed from: a  reason: collision with root package name */
    public final Context f13689a;
    public View b;
    public AlertDialog c;
    public AppCompatImageView d;
    public COUIDialogTitle e;
    public COUITextView f;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GuideDialogBuilder(BaseActivity baseActivity, int i) {
        super(baseActivity, i);
        Intrinsics.checkNotNullParameter(baseActivity, "context");
        this.f13689a = baseActivity;
        View inflate = LayoutInflater.from(baseActivity).inflate(R$layout.dialog_guide_view, (ViewGroup) null);
        this.d = (AppCompatImageView) inflate.findViewById(R$id.guideImage);
        this.e = (COUIDialogTitle) inflate.findViewById(R$id.customTitle);
        this.f = (COUITextView) inflate.findViewById(R$id.customMessage);
        this.b = inflate;
    }

    public final void a(int i) {
        AppCompatImageView appCompatImageView = this.d;
        if (appCompatImageView != null) {
            appCompatImageView.setImageDrawable(ResourcesCompat.getDrawable(this.f13689a.getResources(), i, null));
        }
    }

    @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
    public final AlertDialog show() {
        Activity activity;
        boolean z;
        Context context = this.f13689a;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        setView(this.b);
        setBlurBackgroundDrawable(false);
        AlertDialog show = super.show();
        this.c = show;
        if (show != null) {
            show.setCanceledOnTouchOutside(false);
        }
        return this.c;
    }
}
