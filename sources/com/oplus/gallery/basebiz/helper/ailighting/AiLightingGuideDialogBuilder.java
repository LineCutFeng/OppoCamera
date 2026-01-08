package com.oplus.gallery.basebiz.helper.ailighting;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nd6;
import com.oplus.gallery.basebiz.helper.ailighting.AiLightingGuideDialogBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AiLightingGuideDialogBuilder.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/basebiz/helper/ailighting/AiLightingGuideDialogBuilder;", "Lcom/coui/appcompat/dialog/COUIAlertDialogBuilder;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAiLightingGuideDialogBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiLightingGuideDialogBuilder.kt\ncom/oplus/gallery/basebiz/helper/ailighting/AiLightingGuideDialogBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,153:1\n1#2:154\n262#3,2:155\n*S KotlinDebug\n*F\n+ 1 AiLightingGuideDialogBuilder.kt\ncom/oplus/gallery/basebiz/helper/ailighting/AiLightingGuideDialogBuilder\n*L\n137#1:155,2\n*E\n"})
/* loaded from: classes8.dex */
public final class AiLightingGuideDialogBuilder extends COUIAlertDialogBuilder {
    public static final /* synthetic */ int g = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Context f13454a;
    public final Function0<Unit> b;
    public View c;
    public AlertDialog d;
    public COUITextView e;
    public COUITextView f;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public AiLightingGuideDialogBuilder(android.content.Context r4, com.oplus.aiunit.vision.zcg r5) {
        /*
            r3 = this;
            int r0 = com.support.dialog.R$style.COUIAlertDialog_Custom
            java.lang.String r1 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            java.lang.String r1 = "onDismiss"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            r3.<init>(r4, r0)
            r3.f13454a = r4
            r3.b = r5
            android.view.LayoutInflater r4 = android.view.LayoutInflater.from(r4)
            int r5 = com.oplus.gallery.photo_page.R$layout.picture3d_editor_ai_lighting_introduction
            r0 = 0
            android.view.View r4 = r4.inflate(r5, r0)
            int r5 = com.oplus.gallery.photo_page.R$id.tv_label_before
            android.view.View r5 = r4.findViewById(r5)
            com.coui.appcompat.textview.COUITextView r5 = (com.coui.appcompat.textview.COUITextView) r5
            r3.e = r5
            int r5 = com.oplus.gallery.photo_page.R$id.tv_label_after
            android.view.View r5 = r4.findViewById(r5)
            com.coui.appcompat.textview.COUITextView r5 = (com.coui.appcompat.textview.COUITextView) r5
            r3.f = r5
            int r5 = com.oplus.gallery.photo_page.R$id.btn_introduction_ok
            android.view.View r5 = r4.findViewById(r5)
            com.coui.appcompat.button.COUIButton r5 = (com.coui.appcompat.button.COUIButton) r5
            com.oplus.aiunit.vision.j60 r0 = new com.oplus.aiunit.vision.j60
            r1 = 0
            r0.<init>(r3, r1)
            r5.setOnClickListener(r0)
            int r5 = com.oplus.gallery.photo_page.R$id.effective_anim_view
            android.view.View r5 = r4.findViewById(r5)
            com.oplus.anim.EffectiveAnimationView r5 = (com.oplus.anim.EffectiveAnimationView) r5
            r0 = 0
            r5.setProgress(r0)
            com.oplus.aiunit.vision.t3o r0 = new com.oplus.aiunit.vision.t3o
            r1 = 2
            r0.<init>(r5, r1)
            r1 = 200(0xc8, double:9.9E-322)
            r5.postDelayed(r0, r1)
            com.oplus.aiunit.vision.l60 r0 = new com.oplus.aiunit.vision.l60
            r0.<init>(r3)
            r5.addAnimatorListener(r0)
            r3.c = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.basebiz.helper.ailighting.AiLightingGuideDialogBuilder.<init>(android.content.Context, com.oplus.aiunit.vision.zcg):void");
    }

    public static final void a(AiLightingGuideDialogBuilder aiLightingGuideDialogBuilder) {
        COUITextView cOUITextView = aiLightingGuideDialogBuilder.f;
        if (cOUITextView != null) {
            b(cOUITextView, 500, true);
        }
        COUITextView cOUITextView2 = aiLightingGuideDialogBuilder.e;
        if (cOUITextView2 != null) {
            b(cOUITextView2, 500, true);
        }
        COUITextView cOUITextView3 = aiLightingGuideDialogBuilder.f;
        if (cOUITextView3 != null) {
            b(cOUITextView3, 3750, false);
        }
        COUITextView cOUITextView4 = aiLightingGuideDialogBuilder.e;
        if (cOUITextView4 != null) {
            b(cOUITextView4, 3750, false);
        }
    }

    public static void b(COUITextView cOUITextView, int i, boolean z) {
        nd6.d(cOUITextView, z, i, 200, new COUIEaseInterpolator(), new nd6.a(cOUITextView, z) { // from class: com.oplus.aiunit.vision.k60

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ View f6169a;
            public final /* synthetic */ boolean b;

            {
                this.f6169a = r1;
                this.b = r2;
            }

            @Override // com.oplus.aiunit.vision.nd6.a
            public final void onAnimationEnd() {
                int i2;
                int i3 = AiLightingGuideDialogBuilder.g;
                View view = this.f6169a;
                Intrinsics.checkNotNullParameter(view, "$this_startAnim");
                if (this.b) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                view.setVisibility(i2);
            }
        });
    }

    @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
    public final AlertDialog show() {
        Activity activity;
        boolean z;
        Context context = this.f13454a;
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
            kg8.G(3, "AiLightingGuideDialogBuilder", "show: activity is destroyed");
            return null;
        }
        setView(this.c);
        AlertDialog show = super.show();
        this.d = show;
        if (show != null) {
            show.setCanceledOnTouchOutside(false);
        }
        AlertDialog alertDialog = this.d;
        if (alertDialog != null) {
            alertDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.oplus.aiunit.vision.i60
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    int i = AiLightingGuideDialogBuilder.g;
                    AiLightingGuideDialogBuilder aiLightingGuideDialogBuilder = AiLightingGuideDialogBuilder.this;
                    Intrinsics.checkNotNullParameter(aiLightingGuideDialogBuilder, "this$0");
                    aiLightingGuideDialogBuilder.b.invoke();
                }
            });
        }
        return this.d;
    }
}
