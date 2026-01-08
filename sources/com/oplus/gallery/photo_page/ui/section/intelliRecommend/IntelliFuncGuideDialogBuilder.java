package com.oplus.gallery.photo_page.ui.section.intelliRecommend;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.qg9;
import com.oplus.aiunit.vision.rg9;
import com.oplus.aiunit.vision.sg9;
import com.oplus.aiunit.vision.u5b;
import com.oplus.aiunit.vision.yla;
import com.oplus.aiunit.vision.ynm;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.R$drawable;
import com.support.dialog.R$style;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: IntelliFuncGuideDialogBuilder.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/intelliRecommend/IntelliFuncGuideDialogBuilder;", "Lcom/coui/appcompat/dialog/COUIAlertDialogBuilder;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nIntelliFuncGuideDialogBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntelliFuncGuideDialogBuilder.kt\ncom/oplus/gallery/photo_page/ui/section/intelliRecommend/IntelliFuncGuideDialogBuilder\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,242:1\n50#2:243\n29#2:244\n50#2:247\n29#2:248\n81#3:245\n81#3:249\n1#4:246\n*S KotlinDebug\n*F\n+ 1 IntelliFuncGuideDialogBuilder.kt\ncom/oplus/gallery/photo_page/ui/section/intelliRecommend/IntelliFuncGuideDialogBuilder\n*L\n156#1:243\n156#1:244\n91#1:247\n91#1:248\n156#1:245\n91#1:249\n*E\n"})
/* loaded from: classes9.dex */
public final class IntelliFuncGuideDialogBuilder extends COUIAlertDialogBuilder {
    public static final /* synthetic */ int j = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Context f14388a;
    public View b;
    public AlertDialog c;
    public FuncAdapter e;
    public COUIViewPager2 f;
    public int g;
    public final List<Integer> d = CollectionsKt.mutableListOf(Integer.valueOf(R$drawable.photo_intelli_func_guide_deblur), Integer.valueOf(R$drawable.photo_intelli_func_guide_dereflection), Integer.valueOf(R$drawable.photo_intelli_func_guide_image_quality_enhance));
    public final Handler h = new Handler(Looper.getMainLooper());
    public final a i = new a(this);

    /* compiled from: IntelliFuncGuideDialogBuilder.kt */
    /* loaded from: classes9.dex */
    public static final class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ IntelliFuncGuideDialogBuilder f14389a;

        public a(IntelliFuncGuideDialogBuilder intelliFuncGuideDialogBuilder) {
            this.f14389a = intelliFuncGuideDialogBuilder;
        }

        @Override // java.lang.Runnable
        public final void run() {
            IntelliFuncGuideDialogBuilder intelliFuncGuideDialogBuilder = this.f14389a;
            COUIViewPager2 cOUIViewPager2 = intelliFuncGuideDialogBuilder.f;
            if (cOUIViewPager2 != null) {
                cOUIViewPager2.setCurrentItem(intelliFuncGuideDialogBuilder.g, true);
            }
            intelliFuncGuideDialogBuilder.g++;
            intelliFuncGuideDialogBuilder.h.postDelayed(this, 3000);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public IntelliFuncGuideDialogBuilder(Context context) {
        super(context, R$style.COUIAlertDialog_Custom);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f14388a = context;
    }

    public final void a() {
        AlertDialog alertDialog = this.c;
        if (alertDialog != null) {
            if (!alertDialog.isShowing()) {
                alertDialog = null;
            }
            if (alertDialog != null) {
                alertDialog.dismiss();
            }
        }
        this.h.removeCallbacks(this.i);
    }

    /* JADX INFO: finally extract failed */
    public final void b() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Context applicationContext = this.f14388a.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = null;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(yla.class);
        } else {
            autoCloseable = null;
        }
        try {
            yla yla = (yla) autoCloseable;
            int f = bq4.f("feature_intelligent_editing_recommendation_count", 0);
            if (yla != null) {
                yla.L(f + 1);
            }
            if (yla != null) {
                yla.b4(System.currentTimeMillis());
            }
            Unit unit = Unit.INSTANCE;
            AutoCloseableKt.closeFinally(autoCloseable, null);
            ynm.c(kom.b, "2006003001", "2006003", null, false, new u5b(false), 12);
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    public final List<c> c(int i) {
        Context context = this.f14388a;
        if (i == 0) {
            return CollectionsKt.listOf(new qg9(context));
        }
        if (i == 1) {
            return CollectionsKt.listOf(new rg9(context));
        }
        if (i != 2) {
            return CollectionsKt.emptyList();
        }
        return CollectionsKt.listOf(new sg9(context));
    }

    @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
    public final AlertDialog show() {
        Activity activity;
        boolean z;
        Context context = this.f14388a;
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
