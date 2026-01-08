package com.oplus.gallery.photoeditor.editingvvm.aigraffiti.ui;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.vision.lh2;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIGraffitiGuideDialog.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aigraffiti/ui/AIGraffitiGuideDialog;", "Lcom/coui/appcompat/dialog/COUIAlertDialogBuilder;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAIGraffitiGuideDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIGraffitiGuideDialog.kt\ncom/oplus/gallery/photoeditor/editingvvm/aigraffiti/ui/AIGraffitiGuideDialog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,94:1\n1#2:95\n*E\n"})
/* loaded from: classes10.dex */
public final class AIGraffitiGuideDialog extends COUIAlertDialogBuilder {
    public static final /* synthetic */ int d = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Context f14736a;
    public View b;
    public AlertDialog c;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public AIGraffitiGuideDialog(android.content.Context r4, java.lang.String r5) {
        /*
            r3 = this;
            int r0 = com.support.appcompat.R$style.Theme_COUI_Dark_Yellow
            int r1 = com.support.dialog.R$style.COUIAlertDialog_BottomWarning
            java.lang.String r2 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            java.lang.String r2 = "photoUsed"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            r3.<init>(r4, r0, r1)
            r3.f14736a = r4
            android.view.LayoutInflater r4 = android.view.LayoutInflater.from(r4)
            int r0 = com.oplus.gallery.photoeditor.R$layout.picture3d_editor_ai_graffiti_guide_layout
            r1 = 0
            android.view.View r4 = r4.inflate(r0, r1)
            int r0 = com.oplus.gallery.photoeditor.R$id.pager_ai_graffiti
            android.view.View r0 = r4.findViewById(r0)
            com.coui.appcompat.viewpager.COUIViewPager2 r0 = (com.coui.appcompat.viewpager.COUIViewPager2) r0
            com.oplus.gallery.photoeditor.editingvvm.aigraffiti.ui.AIGraffitiGuidePagerAdapter r1 = new com.oplus.gallery.photoeditor.editingvvm.aigraffiti.ui.AIGraffitiGuidePagerAdapter
            r1.<init>(r5)
            r0.setAdapter(r1)
            r5 = 0
            r0.setUserInputEnabled(r5)
            int r5 = com.oplus.gallery.photoeditor.R$id.btn_ai_graffiti_ok
            android.view.View r5 = r4.findViewById(r5)
            com.coui.appcompat.button.COUIButton r5 = (com.coui.appcompat.button.COUIButton) r5
            android.content.Context r0 = r5.getContext()
            java.lang.String r1 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            int r0 = com.oplus.aiunit.vision.vzl.b(r0)
            r5.setDrawableColor(r0)
            com.oplus.aiunit.vision.gm2 r0 = new com.oplus.aiunit.vision.gm2
            r1 = 2
            r0.<init>(r3, r1)
            r5.setOnClickListener(r0)
            r3.b = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.aigraffiti.ui.AIGraffitiGuideDialog.<init>(android.content.Context, java.lang.String):void");
    }

    @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
    public final AlertDialog show() {
        Activity activity;
        boolean z;
        Context context = this.f14736a;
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
