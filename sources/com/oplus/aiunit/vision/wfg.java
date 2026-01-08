package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.OliveSlowMotionRecommendDialog;
import com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoOliveSection.kt */
@SourceDebugExtension({"SMAP\nPhotoOliveSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoOliveSection.kt\ncom/oplus/gallery/photo_page/ui/section/olive/PhotoOliveSection$checkShowRecommendDialog$3\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,826:1\n50#2:827\n29#2:828\n81#3:829\n*S KotlinDebug\n*F\n+ 1 PhotoOliveSection.kt\ncom/oplus/gallery/photo_page/ui/section/olive/PhotoOliveSection$checkShowRecommendDialog$3\n*L\n714#1:827\n714#1:828\n714#1:829\n*E\n"})
/* loaded from: classes9.dex */
public final class wfg extends Lambda implements Function0<Unit> {
    final /* synthetic */ Activity $ctx;
    final /* synthetic */ String $oliveId;
    final /* synthetic */ PhotoOliveSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wfg(PhotoOliveSection photoOliveSection, String str, Activity activity) {
        super(0);
        this.this$0 = photoOliveSection;
        this.$oliveId = str;
        this.$ctx = activity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: com.oplus.aiunit.vision.cla<PageArch, PageViewModel>, com.oplus.aiunit.vision.cla */
    /* JADX DEBUG: Type inference failed for r0v5. Raw type applied. Possible types: com.oplus.aiunit.vision.cla<PageArch, PageViewModel>, com.oplus.aiunit.vision.cla */
    /* JADX DEBUG: Type inference failed for r0v16. Raw type applied. Possible types: com.oplus.aiunit.vision.cla<PageArch, PageViewModel>, com.oplus.aiunit.vision.cla */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v7 */
    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        OliveSlowMotionRecommendDialog oliveSlowMotionRecommendDialog;
        if (this.this$0.f13946a.d().getCurrentState() == Lifecycle.State.RESUMED) {
            PhotoItemViewData f = e7j.f(((PhotoViewModel) this.this$0.f13946a.B0()).H());
            Throwable th = null;
            if (Intrinsics.areEqual(f != null ? f.c : th, this.$oliveId) && (oliveSlowMotionRecommendDialog = this.this$0.z) != null && oliveSlowMotionRecommendDialog.show() != null) {
                PhotoOliveSection photoOliveSection = this.this$0;
                Activity activity = this.$ctx;
                ((PhotoViewModel) photoOliveSection.f13946a.B0()).L().j(false);
                Context applicationContext = activity.getApplicationContext();
                GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : th;
                AutoCloseable a2 = galleryApplication != 0 ? galleryApplication.a(yla.class) : th;
                try {
                    yla yla = (yla) a2;
                    if (yla != null) {
                        yla.Q3();
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } finally {
                        AutoCloseableKt.closeFinally(a2, th2);
                    }
                }
            }
        }
    }
}
