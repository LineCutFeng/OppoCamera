package com.oplus.gallery.business_lib.ui.dialog;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AlertDialog;
import com.coloros.gallery3d.app.MainActivity;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.dialog.widget.COUIDialogTitle;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.aiunit.vision.n4b;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.widget.PresentTypeGuideView;
import com.oplus.gallery.business_lib.model.data.config.PhotoPresentType;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoPresentGuideDialogBuilder.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/business_lib/ui/dialog/PhotoPresentGuideDialogBuilder;", "Lcom/coui/appcompat/dialog/COUIAlertDialogBuilder;", com.baidu.mapauto.auth.net.a.b, "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class PhotoPresentGuideDialogBuilder extends COUIAlertDialogBuilder {
    public static final PhotoPresentType[] j = {PhotoPresentType.DATE, PhotoPresentType.IMMERSE};

    /* renamed from: a  reason: collision with root package name */
    public final Context f13690a;
    public PhotoPresentType b = PhotoPresentType.IMMERSE;
    public com.oplus.gallery.basebiz.widget.a c;
    public AlertDialog d;
    public View e;
    public COUIDialogTitle f;
    public COUITextView g;
    public PresentTypeGuideView h;
    public PresentTypeGuideView i;

    /* compiled from: PhotoPresentGuideDialogBuilder.kt */
    /* loaded from: classes8.dex */
    public interface a {
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoPresentGuideDialogBuilder(MainActivity mainActivity, int i) {
        super(mainActivity, i);
        Intrinsics.checkNotNullParameter(mainActivity, "context");
        this.f13690a = mainActivity;
        View inflate = LayoutInflater.from(mainActivity).inflate(R$layout.base_dialog_photo_present_guide, (ViewGroup) null);
        this.f = (COUIDialogTitle) inflate.requireViewById(R$id.custom_title);
        this.g = (COUITextView) inflate.requireViewById(R$id.custom_message);
        this.h = (PresentTypeGuideView) inflate.requireViewById(R$id.child_view_photo_present_guide_date);
        PresentTypeGuideView presentTypeGuideView = (PresentTypeGuideView) inflate.requireViewById(R$id.child_view_photo_present_guide_immerse);
        this.i = presentTypeGuideView;
        com.oplus.gallery.basebiz.widget.a aVar = new com.oplus.gallery.basebiz.widget.a(new PresentTypeGuideView[]{this.h, presentTypeGuideView}, new n4b(this));
        PresentTypeGuideView presentTypeGuideView2 = aVar.f13527a[ArraysKt.m(j, this.b)];
        if (presentTypeGuideView2 != null) {
            presentTypeGuideView2.setChecked(true);
        }
        this.c = aVar;
        this.e = inflate;
    }

    public final void a() {
        if (this.b == PhotoPresentType.DATE) {
            COUITextView cOUITextView = this.g;
            if (cOUITextView != null) {
                cOUITextView.setText(R$string.base_photos_present_type_des_date);
            }
            PresentTypeGuideView presentTypeGuideView = this.h;
            if (presentTypeGuideView != null) {
                presentTypeGuideView.setImageResource(R$drawable.base_placeholder_photo_present_date_current);
            }
            PresentTypeGuideView presentTypeGuideView2 = this.i;
            if (presentTypeGuideView2 != null) {
                presentTypeGuideView2.setImageResource(R$drawable.base_placeholder_photo_present_immerse);
                return;
            }
            return;
        }
        COUITextView cOUITextView2 = this.g;
        if (cOUITextView2 != null) {
            cOUITextView2.setText(R$string.base_photos_present_type_des_immerse);
        }
        PresentTypeGuideView presentTypeGuideView3 = this.h;
        if (presentTypeGuideView3 != null) {
            presentTypeGuideView3.setImageResource(R$drawable.base_placeholder_photo_present_date);
        }
        PresentTypeGuideView presentTypeGuideView4 = this.i;
        if (presentTypeGuideView4 != null) {
            presentTypeGuideView4.setImageResource(R$drawable.base_placeholder_photo_present_immerse_current);
        }
    }

    @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
    public final AlertDialog show() {
        Activity activity;
        boolean z;
        Context context = this.f13690a;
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
        setView(this.e);
        setBlurBackgroundDrawable(false);
        AlertDialog show = super.show();
        this.d = show;
        if (show != null) {
            show.setCanceledOnTouchOutside(false);
        }
        return this.d;
    }

    @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
    public final COUIAlertDialogBuilder setMessage(int i) {
        COUITextView cOUITextView = this.g;
        if (cOUITextView != null) {
            cOUITextView.setText(i);
        }
        return this;
    }

    @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setTitle */
    public final COUIAlertDialogBuilder mo84setTitle(int i) {
        COUIDialogTitle cOUIDialogTitle = this.f;
        if (cOUIDialogTitle != null) {
            cOUIDialogTitle.setText(i);
        }
        return this;
    }
}
