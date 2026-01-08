package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import androidx.graphics.surface.SurfaceControlCompat;
import androidx.graphics.surface.SurfaceControlWrapper$Transaction$addTransactionCommittedListener$1;
import com.coloros.gallery3d.app.manager.AppModule;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplus.gallery.addon.osense.LongBgTaskQuotaManager;
import com.oplus.gallery.business_lib.timeline.viewmodel.a;
import com.oplus.gallery.framework.abilities.basecloudability.sync.BaseConditionManager;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.ui.section.brighten.BrightenCompareComponent;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeSection;
import com.oplus.gallery.pictureeditorpage.app.blur.BlurView;
import com.oplus.gallery.pictureeditorpage.app.blur.b;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import com.oplus.gallery.videoeditorpage.video.business.transition.EditorTransitionUIController;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class kkl implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6363a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kkl(Object obj, int i) {
        this.f6363a = i;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r0v8 */
    @Override // java.lang.Runnable
    public final void run() {
        GalleryApplication galleryApplication;
        Object obj;
        int i = 0;
        switch (this.f6363a) {
            case 0:
                SurfaceControlWrapper$Transaction$addTransactionCommittedListener$1.onTransactionCommitted$lambda$0((SurfaceControlCompat.TransactionCommittedListener) this.b);
                return;
            case 1:
                AppModule appModule = (AppModule) this.b;
                Intrinsics.checkNotNullParameter(appModule, "this$0");
                Context applicationContext = appModule.f15340a.getApplicationContext();
                Throwable th = null;
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication = th;
                }
                if (galleryApplication != 0) {
                    obj = galleryApplication.a(yla.class);
                } else {
                    obj = th;
                }
                yla yla = (yla) obj;
                if (yla != null) {
                    try {
                        yla.U6(appModule.f15340a, "feature_is_support_super_text_v2", "feature_is_support_super_text_v1_ocr");
                        Unit unit = Unit.INSTANCE;
                        return;
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } finally {
                            AutoCloseableKt.closeFinally(yla, th2);
                        }
                    }
                } else {
                    return;
                }
            case 2:
                a aVar = (a) this.b;
                a.C0684a aVar2 = a.z;
                Intrinsics.checkNotNullParameter(aVar, "this$0");
                afi afi = aVar.v;
                IntRange intRange = afi.b;
                int first = intRange.getFirst();
                int last = intRange.getLast();
                if (first <= last) {
                    while (true) {
                        if (!aVar.v(first) && aVar.m(first)) {
                            i++;
                        }
                        if (first != last) {
                            first++;
                        }
                    }
                }
                String s = aVar.s();
                kg8.b(s, 3, "freeInvisibleViewData. freeCount:" + i + ", " + afi);
                return;
            case 3:
                BaseConditionManager baseConditionManager = (BaseConditionManager) this.b;
                String[] strArr = BaseConditionManager.u;
                Intrinsics.checkNotNullParameter(baseConditionManager, "this$0");
                baseConditionManager.j(true);
                Object obj2 = LongBgTaskQuotaManager.f13303a;
                LongBgTaskQuotaManager.d(baseConditionManager.f14070a, "BaseConditionManager.refreshAppStateAction run");
                return;
            case 4:
                BrightenCompareComponent brightenCompareComponent = (BrightenCompareComponent) this.b;
                COUIEaseInterpolator cOUIEaseInterpolator = BrightenCompareComponent.l;
                Intrinsics.checkNotNullParameter(brightenCompareComponent, "this$0");
                View view = brightenCompareComponent.c;
                if (view != null) {
                    brightenCompareComponent.b(view);
                    return;
                }
                return;
            case 5:
                AIBestTakeSection aIBestTakeSection = (AIBestTakeSection) this.b;
                doj doj = AIBestTakeSection.l0;
                Intrinsics.checkNotNullParameter(aIBestTakeSection, "this$0");
                aIBestTakeSection.M0();
                return;
            case 6:
                Function1 function1 = (Function1) this.b;
                Intrinsics.checkNotNullParameter(function1, "$networkStateCallback");
                function1.invoke(Boolean.valueOf(NetworkMonitor.d));
                return;
            case 7:
                BlurView blurView = ((b) this.b).B;
                return;
            default:
                ((EditorTransitionUIController) this.b).l.setVisibility(0);
                return;
        }
    }
}
