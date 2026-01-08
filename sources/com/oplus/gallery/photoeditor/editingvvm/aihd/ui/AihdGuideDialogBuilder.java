package com.oplus.gallery.photoeditor.editingvvm.aihd.ui;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.oplus.aiunit.vision.lh2;
import com.oplus.aiunit.vision.om2;
import com.oplus.aiunit.vision.vzl;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AihdGuideDialog.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aihd/ui/AihdGuideDialogBuilder;", "Lcom/coui/appcompat/dialog/COUIAlertDialogBuilder;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAihdGuideDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AihdGuideDialog.kt\ncom/oplus/gallery/photoeditor/editingvvm/aihd/ui/AihdGuideDialogBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,89:1\n1#2:90\n*E\n"})
/* loaded from: classes10.dex */
public final class AihdGuideDialogBuilder extends COUIAlertDialogBuilder {
    public static final /* synthetic */ int d = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Context f14742a;
    public View b;
    public AlertDialog c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AihdGuideDialogBuilder(Context context, int i, int i2) {
        super(context, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f14742a = context;
        View inflate = LayoutInflater.from(context).inflate(R$layout.picture3d_editor_aihd_guide_layout, (ViewGroup) null);
        COUIViewPager2 cOUIViewPager2 = (COUIViewPager2) inflate.findViewById(R$id.pager_aihd);
        cOUIViewPager2.setAdapter(new AihdGuidePagerAdapter());
        cOUIViewPager2.setUserInputEnabled(false);
        COUIButton cOUIButton = (COUIButton) inflate.findViewById(R$id.btn_aihd_ok);
        Context context2 = cOUIButton.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        cOUIButton.setDrawableColor(vzl.b(context2));
        cOUIButton.setOnClickListener(new om2(this, 1));
        this.b = inflate;
    }

    @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
    public final AlertDialog show() {
        Activity activity;
        boolean z;
        Context context = this.f14742a;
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
        AlertDialog alertDialog = this.c;
        if (alertDialog != null) {
            lh2.f(alertDialog);
        }
        return this.c;
    }
}
