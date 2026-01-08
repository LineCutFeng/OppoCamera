package com.oplus.gallery.photoeditor.editingvvm.airepair;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.oplus.aiunit.vision.AIRepairIntroductionDialog;
import com.oplus.aiunit.vision.lh2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIRepairIntroductionDialog.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/airepair/AIRepairIntroductionBuilder;", "Lcom/coui/appcompat/dialog/COUIAlertDialogBuilder;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAIRepairIntroductionDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIRepairIntroductionDialog.kt\ncom/oplus/gallery/photoeditor/editingvvm/airepair/AIRepairIntroductionBuilder\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,145:1\n262#2,2:146\n262#2,2:148\n1#3:150\n*S KotlinDebug\n*F\n+ 1 AIRepairIntroductionDialog.kt\ncom/oplus/gallery/photoeditor/editingvvm/airepair/AIRepairIntroductionBuilder\n*L\n63#1:146,2\n67#1:148,2\n*E\n"})
/* loaded from: classes10.dex */
public final class AIRepairIntroductionBuilder extends COUIAlertDialogBuilder {
    public static final /* synthetic */ int f = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Context f14763a;
    public final List<AIRepairIntroductionDialog> b;
    public View c;
    public AlertDialog d;
    public COUIViewPager2 e;

    @JvmOverloads
    public AIRepairIntroductionBuilder() {
        throw null;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public AIRepairIntroductionBuilder(android.content.Context r5, java.util.List r6) {
        /*
            r4 = this;
            int r0 = com.support.appcompat.R$style.Theme_COUI_Dark_Yellow
            int r1 = com.support.dialog.R$style.COUIAlertDialog_BottomWarning
            java.lang.String r2 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            java.lang.String r2 = "viewDataList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
            r4.<init>(r5, r0, r1)
            r4.f14763a = r5
            r4.b = r6
            android.view.LayoutInflater r5 = android.view.LayoutInflater.from(r5)
            int r0 = com.oplus.gallery.photoeditor.R$layout.picture3d_editor_ai_repair_introduction
            r1 = 0
            android.view.View r5 = r5.inflate(r0, r1)
            int r0 = com.oplus.gallery.photoeditor.R$id.viewpager2
            android.view.View r0 = r5.findViewById(r0)
            com.coui.appcompat.viewpager.COUIViewPager2 r0 = (com.coui.appcompat.viewpager.COUIViewPager2) r0
            com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairIntroductionPagerAdapter r1 = new com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairIntroductionPagerAdapter
            r1.<init>(r6)
            r0.setAdapter(r1)
            int r1 = r6.size()
            r2 = 0
            r3 = 1
            if (r1 <= r3) goto L_0x003b
            r1 = r3
            goto L_0x003c
        L_0x003b:
            r1 = r2
        L_0x003c:
            r0.setOverScrollEnable(r1)
            r4.e = r0
            int r0 = com.oplus.gallery.photoeditor.R$id.page_indicator_dot
            android.view.View r0 = r5.findViewById(r0)
            com.coui.appcompat.indicator.COUIPageIndicator r0 = (com.coui.appcompat.indicator.COUIPageIndicator) r0
            int r1 = r6.size()
            if (r1 <= r3) goto L_0x0069
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r0.setVisibility(r2)
            int r6 = r6.size()
            r0.setDotsCount(r6)
            com.coui.appcompat.viewpager.COUIViewPager2 r6 = r4.e
            if (r6 == 0) goto L_0x0071
            com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairIntroductionBuilder$setImagePagerCallback$1 r1 = new com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairIntroductionBuilder$setImagePagerCallback$1
            r1.<init>(r4)
            r6.registerOnPageChangeCallback(r1)
            goto L_0x0071
        L_0x0069:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r6 = 8
            r0.setVisibility(r6)
        L_0x0071:
            int r6 = com.oplus.gallery.photoeditor.R$id.btn_introduction_ok
            android.view.View r6 = r5.findViewById(r6)
            com.coui.appcompat.button.COUIButton r6 = (com.coui.appcompat.button.COUIButton) r6
            android.content.Context r0 = r6.getContext()
            java.lang.String r1 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            int r0 = com.oplus.aiunit.vision.vzl.b(r0)
            r6.setDrawableColor(r0)
            com.oplus.aiunit.vision.dp3 r0 = new com.oplus.aiunit.vision.dp3
            r1 = 3
            r0.<init>(r4, r1)
            r6.setOnClickListener(r0)
            r4.c = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairIntroductionBuilder.<init>(android.content.Context, java.util.List):void");
    }

    @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
    public final AlertDialog show() {
        Activity activity;
        boolean z;
        Context context = this.f14763a;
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
        setView(this.c);
        setBlurBackgroundDrawable(false);
        AlertDialog show = super.show();
        this.d = show;
        if (show != null) {
            show.setCanceledOnTouchOutside(false);
        }
        AlertDialog alertDialog = this.d;
        if (alertDialog != null) {
            lh2.f(alertDialog);
        }
        return this.d;
    }
}
