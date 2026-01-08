package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.view.EliminateIntroductionBuilder;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EliminateIntroductionBuilder.kt */
@SourceDebugExtension({"SMAP\nEliminateIntroductionBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EliminateIntroductionBuilder.kt\ncom/oplus/gallery/photoeditor/editingvvm/eliminate/view/EliminateIntroductionBuilder$initSelectPage$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,222:1\n29#2:223\n81#3:224\n*S KotlinDebug\n*F\n+ 1 EliminateIntroductionBuilder.kt\ncom/oplus/gallery/photoeditor/editingvvm/eliminate/view/EliminateIntroductionBuilder$initSelectPage$1\n*L\n120#1:223\n120#1:224\n*E\n"})
/* loaded from: classes10.dex */
public final class e17 extends Lambda implements Function0<Unit> {
    final /* synthetic */ boolean $isAIEliminateFirstUse;
    final /* synthetic */ boolean $isPasserbyEliminateFirstUse;
    final /* synthetic */ EliminateIntroductionBuilder this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e17(EliminateIntroductionBuilder eliminateIntroductionBuilder, boolean z, boolean z2) {
        super(0);
        this.this$0 = eliminateIntroductionBuilder;
        this.$isAIEliminateFirstUse = z;
        this.$isPasserbyEliminateFirstUse = z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r0v8 */
    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Context applicationContext = this.this$0.f14811a.getApplicationContext();
        Throwable th = null;
        GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : th;
        yla yla = (yla) (galleryApplication != 0 ? galleryApplication.a(yla.class) : th);
        if (yla != null) {
            boolean z = this.$isAIEliminateFirstUse;
            boolean z2 = this.$isPasserbyEliminateFirstUse;
            EliminateIntroductionBuilder eliminateIntroductionBuilder = this.this$0;
            if (z) {
                try {
                    yla.V6();
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } finally {
                        AutoCloseableKt.closeFinally(yla, th2);
                    }
                }
            }
            if (z2 && ((Boolean) eliminateIntroductionBuilder.h.getValue()).booleanValue()) {
                yla.Z5();
            }
            Unit unit = Unit.INSTANCE;
        }
    }
}
