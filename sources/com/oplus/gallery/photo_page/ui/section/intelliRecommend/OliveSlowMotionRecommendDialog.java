package com.oplus.gallery.photo_page.ui.section.intelliRecommend;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.media.MediaPlayer;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.photo_page.R$dimen;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.OliveSlowMotionRecommendDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveSlowMotionRecommendDialog.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/intelliRecommend/OliveSlowMotionRecommendDialog;", "Lcom/coui/appcompat/dialog/COUIAlertDialogBuilder;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class OliveSlowMotionRecommendDialog extends COUIAlertDialogBuilder {
    public static final String j;

    /* renamed from: a  reason: collision with root package name */
    public final Context f14392a;
    public final int b;
    public final Function0<Unit> c;
    public final Function0<Unit> d;
    public View e;
    public AlertDialog f;
    public COUIRoundImageView g;
    public TextureView h;
    public final MediaPlayer i;

    /* compiled from: OliveSlowMotionRecommendDialog.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[show] OliveSlowMotionRecommendDialog show.";
        }
    }

    /* compiled from: OliveSlowMotionRecommendDialog.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[show] OliveSlowMotionRecommendDialog dismiss.";
        }
    }

    static {
        StringBuilder sb = new StringBuilder("android.resource://");
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        sb.append(context.getPackageName());
        sb.append("/raw/olive_slow_motion_recommend");
        j = sb.toString();
    }

    @JvmOverloads
    public OliveSlowMotionRecommendDialog() {
        throw null;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public OliveSlowMotionRecommendDialog(com.oplus.gallery.basebiz.uikit.activity.BaseActivity r3, int r4, java.lang.String r5, java.lang.String r6, com.oplus.aiunit.vision.ufg r7, com.oplus.aiunit.vision.vfg r8) {
        /*
            r2 = this;
            int r0 = com.support.dialog.R$style.COUIAlertDialog_Custom
            java.lang.String r1 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
            java.lang.String r1 = "titleTextString"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            java.lang.String r1 = "descTextString"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            java.lang.String r1 = "done"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r1)
            java.lang.String r1 = "onDismiss"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r1)
            r2.<init>(r3, r0)
            r2.f14392a = r3
            r2.b = r4
            r2.c = r7
            r2.d = r8
            android.media.MediaPlayer r4 = new android.media.MediaPlayer
            r4.<init>()
            r2.i = r4
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r3)
            int r4 = com.oplus.gallery.photo_page.R$layout.photo_olive_slow_motion_recommend
            r7 = 0
            android.view.View r3 = r3.inflate(r4, r7)
            int r4 = com.oplus.gallery.photo_page.R$id.video_background_image
            android.view.View r4 = r3.findViewById(r4)
            com.coui.appcompat.imageview.COUIRoundImageView r4 = (com.coui.appcompat.imageview.COUIRoundImageView) r4
            r2.g = r4
            int r4 = com.oplus.gallery.photo_page.R$id.video_content
            android.view.View r4 = r3.findViewById(r4)
            boolean r8 = r4 instanceof android.view.TextureView
            if (r8 == 0) goto L_0x0050
            r7 = r4
            android.view.TextureView r7 = (android.view.TextureView) r7
        L_0x0050:
            r2.h = r7
            int r4 = com.oplus.gallery.photo_page.R$id.page_title
            android.view.View r4 = r3.findViewById(r4)
            android.widget.TextView r4 = (android.widget.TextView) r4
            if (r4 == 0) goto L_0x0061
            android.widget.TextView$BufferType r7 = android.widget.TextView.BufferType.NORMAL
            r4.setText(r5, r7)
        L_0x0061:
            int r4 = com.oplus.gallery.photo_page.R$id.summary
            android.view.View r4 = r3.findViewById(r4)
            android.widget.TextView r4 = (android.widget.TextView) r4
            if (r4 == 0) goto L_0x0070
            android.widget.TextView$BufferType r5 = android.widget.TextView.BufferType.NORMAL
            r4.setText(r6, r5)
        L_0x0070:
            r2.e = r3
            int r4 = com.oplus.gallery.photo_page.R$id.btn_try
            android.view.View r3 = r3.findViewById(r4)
            r4 = 1
            if (r3 == 0) goto L_0x0083
            com.oplus.aiunit.vision.urk r5 = new com.oplus.aiunit.vision.urk
            r5.<init>(r2, r4)
            r3.setOnClickListener(r5)
        L_0x0083:
            android.view.View r3 = r2.e
            if (r3 == 0) goto L_0x0098
            int r5 = com.oplus.gallery.photo_page.R$id.btn_know
            android.view.View r3 = r3.findViewById(r5)
            if (r3 == 0) goto L_0x0098
            com.oplus.aiunit.vision.sd3 r5 = new com.oplus.aiunit.vision.sd3
            r6 = 2
            r5.<init>(r2, r6)
            r3.setOnClickListener(r5)
        L_0x0098:
            android.view.TextureView r3 = r2.h
            if (r3 != 0) goto L_0x009d
            goto L_0x00a0
        L_0x009d:
            r3.setClipToOutline(r4)
        L_0x00a0:
            android.view.TextureView r3 = r2.h
            if (r3 != 0) goto L_0x00a5
            goto L_0x00ad
        L_0x00a5:
            com.oplus.aiunit.vision.e3e r4 = new com.oplus.aiunit.vision.e3e
            r4.<init>(r2)
            r3.setOutlineProvider(r4)
        L_0x00ad:
            android.view.TextureView r3 = r2.h
            if (r3 != 0) goto L_0x00b2
            goto L_0x00ba
        L_0x00b2:
            com.oplus.aiunit.vision.f3e r4 = new com.oplus.aiunit.vision.f3e
            r4.<init>(r2)
            r3.setSurfaceTextureListener(r4)
        L_0x00ba:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.intelliRecommend.OliveSlowMotionRecommendDialog.<init>(com.oplus.gallery.basebiz.uikit.activity.BaseActivity, int, java.lang.String, java.lang.String, com.oplus.aiunit.vision.ufg, com.oplus.aiunit.vision.vfg):void");
    }

    @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
    public final AlertDialog show() {
        Activity activity;
        boolean z;
        Window window;
        View decorView;
        ViewParent parent;
        Context context = this.f14392a;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (activity == null || (!activity.isFinishing() && !activity.isDestroyed())) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        kg8.c("OliveSlowMotionRecommendDialog", 3, a.INSTANCE);
        View view = this.e;
        if (!(view == null || (parent = view.getParent()) == null)) {
            kg8.l("OliveSlowMotionRecommendDialog", 3, "contentView parent not null, need remove", null);
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.e);
            }
        }
        setView(this.e);
        setBlurBackgroundDrawable(false);
        AlertDialog show = super.show();
        this.f = show;
        if (show != null) {
            show.setCanceledOnTouchOutside(false);
        }
        AlertDialog alertDialog = this.f;
        if (alertDialog != null) {
            alertDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.oplus.aiunit.vision.b3e
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    String str = OliveSlowMotionRecommendDialog.j;
                    OliveSlowMotionRecommendDialog oliveSlowMotionRecommendDialog = OliveSlowMotionRecommendDialog.this;
                    Intrinsics.checkNotNullParameter(oliveSlowMotionRecommendDialog, "this$0");
                    kg8.c("OliveSlowMotionRecommendDialog", 3, OliveSlowMotionRecommendDialog.b.INSTANCE);
                    oliveSlowMotionRecommendDialog.d.invoke();
                    oliveSlowMotionRecommendDialog.i.release();
                }
            });
        }
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.photopage_slowmotion_recommend_bottom);
        AlertDialog alertDialog2 = this.f;
        if (!(alertDialog2 == null || (window = alertDialog2.getWindow()) == null || (decorView = window.getDecorView()) == null)) {
            decorView.setPadding(0, 0, 0, dimensionPixelSize);
        }
        return this.f;
    }
}
