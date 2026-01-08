package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.R$string;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIEliminateOfflineInterceptor.kt */
/* loaded from: classes10.dex */
public final class bb extends um1<Bundle> {
    public final Context e;

    /* compiled from: AIEliminateOfflineInterceptor.kt */
    @SourceDebugExtension({"SMAP\nAIEliminateOfflineInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIEliminateOfflineInterceptor.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/entrance/AIEliminateOfflineInterceptor$createAlert$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,90:1\n29#2:91\n81#3:92\n*S KotlinDebug\n*F\n+ 1 AIEliminateOfflineInterceptor.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/entrance/AIEliminateOfflineInterceptor$createAlert$1\n*L\n69#1:91\n69#1:92\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a implements b3a<ai5> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ bb f2286a;

        public a(bb bbVar) {
            this.f2286a = bbVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
        /* JADX WARN: Type inference failed for: r0v8 */
        @Override // com.oplus.aiunit.vision.b3a
        public final void a(y2a y2a) {
            GalleryApplication galleryApplication;
            Object obj;
            ai5 ai5 = (ai5) y2a;
            Intrinsics.checkNotNullParameter(ai5, "alert");
            bb bbVar = this.f2286a;
            Context applicationContext = bbVar.e.getApplicationContext();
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
                    yla.N(true);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } finally {
                        AutoCloseableKt.closeFinally(yla, th2);
                    }
                }
            }
            z2a z2a = bbVar.b;
            if (z2a != null) {
                z2a.a(ai5.d);
            }
        }
    }

    public bb(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = context;
    }

    @Override // com.oplus.aiunit.vision.um1, com.oplus.aiunit.vision.a3a
    public final void a(ofi ofi, y2a y2a, z2a z2a, vn0 vn0) {
        Intrinsics.checkNotNullParameter(ofi, "next");
        Intrinsics.checkNotNullParameter(y2a, "alert");
        boolean z = false;
        boolean e = bq4.e("eliminate_ai_has_shown_offline", false, 4);
        boolean e2 = bq4.e("ai_eliminate_has_used", false, 4);
        kg8.e("AIEliminateOfflineInterceptor", x8b.a("[shouldShowOfflineAlert] hasShownDialog:", e, ", hasUsedAIEliminate:", e2), null);
        if (!e && e2) {
            z = true;
        }
        if (!z) {
            kg8.e("AIEliminateOfflineInterceptor", "ai eliminate offline true,dialog has shown. need not show again", null);
            if (z2a != null) {
                z2a.a(10);
                return;
            }
            return;
        }
        super.a(ofi, y2a, z2a, vn0);
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final boolean b(vn0<Bundle> vn0) {
        if (bq4.f("ai_eliminate_detect_state", 0) == 12) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final y2a c() {
        Context context = this.e;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        Context context2 = this.e;
        String string = context2.getResources().getString(R$string.picture3d_editor_text_eliminate_removal_notice_title);
        String string2 = context2.getResources().getString(R$string.picture3d_editor_text_eliminate_removal_notice_content);
        String string3 = context2.getResources().getString(com.oplus.gallery.basebiz.R$string.common_ok);
        a aVar = new a(this);
        ai5 ai5 = new ai5(context, string, string2, 10, string3, null, null, 0);
        ai5.i = aVar;
        ai5.j = null;
        ai5.k = null;
        ai5.l = null;
        return ai5;
    }
}
