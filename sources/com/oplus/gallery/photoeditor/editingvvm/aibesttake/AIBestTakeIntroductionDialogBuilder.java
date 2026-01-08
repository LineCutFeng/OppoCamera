package com.oplus.gallery.photoeditor.editingvvm.aibesttake;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lh2;
import com.support.dialog.R$id;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIBestTakeIntroductionDialogBuilder.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeIntroductionDialogBuilder;", "Lcom/coui/appcompat/dialog/COUIAlertDialogBuilder;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAIBestTakeIntroductionDialogBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIBestTakeIntroductionDialogBuilder.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeIntroductionDialogBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,124:1\n1#2:125\n*E\n"})
/* loaded from: classes10.dex */
public final class AIBestTakeIntroductionDialogBuilder extends COUIAlertDialogBuilder {
    public static final /* synthetic */ int e = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Context f14699a;
    public final Function0<Unit> b;
    public View c;
    public AlertDialog d;

    public AIBestTakeIntroductionDialogBuilder() {
        throw null;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public AIBestTakeIntroductionDialogBuilder(android.content.Context r4, kotlin.jvm.functions.Function0 r5) {
        /*
            r3 = this;
            int r0 = com.support.appcompat.R$style.Theme_COUI_Dark_Yellow
            int r1 = com.support.dialog.R$style.COUIAlertDialog_BottomWarning
            java.lang.String r2 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            java.lang.String r2 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            r3.<init>(r4, r0, r1)
            r3.f14699a = r4
            r3.b = r5
            boolean r5 = com.oplus.aiunit.vision.ogj.k(r4)
            if (r5 == 0) goto L_0x001e
            int r5 = com.oplus.gallery.photoeditor.R$layout.picture3d_editor_ai_best_take_indroduction_large
            goto L_0x0020
        L_0x001e:
            int r5 = com.oplus.gallery.photoeditor.R$layout.picture3d_editor_ai_best_take_indroduction
        L_0x0020:
            android.view.LayoutInflater r4 = android.view.LayoutInflater.from(r4)
            r0 = 0
            android.view.View r4 = r4.inflate(r5, r0)
            int r5 = com.oplus.gallery.photoeditor.R$id.btn_introduction_ok
            android.view.View r5 = r4.findViewById(r5)
            com.coui.appcompat.button.COUIButton r5 = (com.coui.appcompat.button.COUIButton) r5
            android.content.Context r0 = r5.getContext()
            java.lang.String r1 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            int r0 = com.oplus.aiunit.vision.vzl.b(r0)
            r5.setDrawableColor(r0)
            com.oplus.aiunit.vision.cb4 r0 = new com.oplus.aiunit.vision.cb4
            r1 = 1
            r0.<init>(r3, r1)
            r5.setOnClickListener(r0)
            int r5 = com.oplus.gallery.photoeditor.R$id.effective_anim_view
            android.view.View r5 = r4.findViewById(r5)
            com.oplus.anim.EffectiveAnimationView r5 = (com.oplus.anim.EffectiveAnimationView) r5
            r0 = 0
            r5.setProgress(r0)
            com.oplus.aiunit.vision.ws4 r0 = new com.oplus.aiunit.vision.ws4
            r1 = 3
            r0.<init>(r5, r1)
            r1 = 200(0xc8, double:9.9E-322)
            r5.postDelayed(r0, r1)
            r3.c = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeIntroductionDialogBuilder.<init>(android.content.Context, kotlin.jvm.functions.Function0):void");
    }

    @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
    public final AlertDialog show() {
        Activity activity;
        boolean z;
        ViewGroup viewGroup;
        setView(this.c);
        AlertDialog show = super.show();
        Context context = this.f14699a;
        ViewGroup viewGroup2 = null;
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
            kg8.G(3, "AIBestTakeIntroductionDialogBuilder", "show: activity is destroyed");
            Intrinsics.checkNotNull(show);
            return show;
        }
        this.d = show;
        if (show != null) {
            show.setCanceledOnTouchOutside(false);
        }
        AlertDialog alertDialog = this.d;
        if (alertDialog != null) {
            lh2.f(alertDialog);
        }
        AlertDialog alertDialog2 = this.d;
        if (alertDialog2 != null) {
            viewGroup = (ViewGroup) alertDialog2.findViewById(R$id.customPanel);
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            viewGroup.setPaddingRelative(viewGroup.getPaddingStart(), viewGroup.getPaddingTop(), viewGroup.getPaddingEnd(), 0);
        }
        AlertDialog alertDialog3 = this.d;
        if (alertDialog3 != null) {
            viewGroup2 = (ViewGroup) alertDialog3.findViewById(R$id.custom);
        }
        if (viewGroup2 != null) {
            viewGroup2.setPaddingRelative(viewGroup2.getPaddingStart(), 0, viewGroup2.getPaddingEnd(), viewGroup2.getPaddingBottom());
        }
        Intrinsics.checkNotNull(show);
        return show;
    }
}
