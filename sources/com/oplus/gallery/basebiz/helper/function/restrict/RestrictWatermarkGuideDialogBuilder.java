package com.oplus.gallery.basebiz.helper.function.restrict;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.AppCompatImageView;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.dialog.widget.COUIDialogTitle;
import com.coui.appcompat.textview.COUITextView;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RestrictWatermarkGuideDialogBuilder.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/basebiz/helper/function/restrict/RestrictWatermarkGuideDialogBuilder;", "Lcom/coui/appcompat/dialog/COUIAlertDialogBuilder;", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nRestrictWatermarkGuideDialogBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RestrictWatermarkGuideDialogBuilder.kt\ncom/oplus/gallery/basebiz/helper/function/restrict/RestrictWatermarkGuideDialogBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,138:1\n1#2:139\n*E\n"})
/* loaded from: classes8.dex */
public final class RestrictWatermarkGuideDialogBuilder extends COUIAlertDialogBuilder {
    public static final /* synthetic */ int h = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Context f13455a;
    public View b;
    public AlertDialog c;
    public AppCompatImageView d;
    public COUIDialogTitle e;
    public COUITextView f;
    public COUIButton g;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public RestrictWatermarkGuideDialogBuilder(android.content.Context r11, com.oplus.aiunit.vision.b3j.a r12) {
        /*
            r10 = this;
            int r0 = com.support.dialog.R$style.COUIAlertDialog_Custom
            java.lang.String r1 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r1)
            r10.<init>(r11, r0)
            r10.f13455a = r11
            android.view.LayoutInflater r11 = android.view.LayoutInflater.from(r11)
            int r0 = com.oplus.gallery.basebiz.R$layout.ai_watermark_master_spring_introduction
            r1 = 0
            android.view.View r11 = r11.inflate(r0, r1)
            int r0 = com.oplus.gallery.basebiz.R$id.guideImage
            android.view.View r0 = r11.findViewById(r0)
            androidx.appcompat.widget.AppCompatImageView r0 = (androidx.appcompat.widget.AppCompatImageView) r0
            r10.d = r0
            int r0 = com.oplus.gallery.basebiz.R$id.customTitle
            android.view.View r0 = r11.findViewById(r0)
            com.coui.appcompat.dialog.widget.COUIDialogTitle r0 = (com.coui.appcompat.dialog.widget.COUIDialogTitle) r0
            r10.e = r0
            int r0 = com.oplus.gallery.basebiz.R$id.customMessage
            android.view.View r0 = r11.findViewById(r0)
            com.coui.appcompat.textview.COUITextView r0 = (com.coui.appcompat.textview.COUITextView) r0
            r10.f = r0
            int r0 = com.oplus.gallery.basebiz.R$id.btn_introduction_ok
            android.view.View r2 = r11.findViewById(r0)
            com.coui.appcompat.button.COUIButton r2 = (com.coui.appcompat.button.COUIButton) r2
            r10.g = r2
            android.view.View r0 = r11.findViewById(r0)
            com.coui.appcompat.button.COUIButton r0 = (com.coui.appcompat.button.COUIButton) r0
            com.oplus.aiunit.vision.mm2 r2 = new com.oplus.aiunit.vision.mm2
            r3 = 2
            r2.<init>(r10, r3)
            r0.setOnClickListener(r2)
            if (r12 == 0) goto L_0x00a3
            com.oplus.aiunit.vision.y41 r4 = com.oplus.aiunit.vision.y41.f12395a
            kotlinx.coroutines.CoroutineDispatcher r5 = kotlinx.coroutines.Dispatchers.getIO()
            r6 = 0
            com.oplus.aiunit.vision.u1j r7 = new com.oplus.aiunit.vision.u1j
            java.lang.String r0 = r12.b
            r7.<init>(r0, r10, r1)
            r8 = 2
            r9 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r4, r5, r6, r7, r8, r9)
            java.lang.String r0 = r12.c
            int r1 = r0.length()
            r2 = 1
            r3 = 0
            if (r1 <= 0) goto L_0x006f
            r1 = r2
            goto L_0x0070
        L_0x006f:
            r1 = r3
        L_0x0070:
            if (r1 == 0) goto L_0x007a
            com.coui.appcompat.dialog.widget.COUIDialogTitle r1 = r10.e
            if (r1 != 0) goto L_0x0077
            goto L_0x007a
        L_0x0077:
            r1.setText(r0)
        L_0x007a:
            java.lang.String r0 = r12.d
            int r1 = r0.length()
            if (r1 <= 0) goto L_0x0084
            r1 = r2
            goto L_0x0085
        L_0x0084:
            r1 = r3
        L_0x0085:
            if (r1 == 0) goto L_0x008f
            com.coui.appcompat.textview.COUITextView r1 = r10.f
            if (r1 != 0) goto L_0x008c
            goto L_0x008f
        L_0x008c:
            r1.setText(r0)
        L_0x008f:
            java.lang.String r12 = r12.e
            int r0 = r12.length()
            if (r0 <= 0) goto L_0x0098
            goto L_0x0099
        L_0x0098:
            r2 = r3
        L_0x0099:
            if (r2 == 0) goto L_0x00a3
            com.coui.appcompat.button.COUIButton r0 = r10.g
            if (r0 != 0) goto L_0x00a0
            goto L_0x00a3
        L_0x00a0:
            r0.setText(r12)
        L_0x00a3:
            r10.b = r11
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.basebiz.helper.function.restrict.RestrictWatermarkGuideDialogBuilder.<init>(android.content.Context, com.oplus.aiunit.vision.b3j$a):void");
    }

    @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
    public final AlertDialog show() {
        Activity activity;
        boolean z;
        Context context = this.f13455a;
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
        AlertDialog show = super.show();
        this.c = show;
        if (show != null) {
            show.setCanceledOnTouchOutside(false);
        }
        return this.c;
    }
}
