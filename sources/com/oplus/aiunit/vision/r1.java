package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Size;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import java.util.Collection;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIBestTakeFuncGuard.kt */
@SourceDebugExtension({"SMAP\nAIBestTakeFuncGuard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIBestTakeFuncGuard.kt\ncom/oplus/gallery/business/open/guard/AIBestTakeFuncGuard\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,141:1\n50#2:142\n29#2:143\n81#3:144\n*S KotlinDebug\n*F\n+ 1 AIBestTakeFuncGuard.kt\ncom/oplus/gallery/business/open/guard/AIBestTakeFuncGuard\n*L\n105#1:142\n105#1:143\n105#1:144\n*E\n"})
/* loaded from: classes8.dex */
public final class r1 extends lc {
    public final Size b;
    public final boolean c;

    /* compiled from: AIBestTakeFuncGuard.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z) {
            super(0);
            this.$it = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkFunctionAvailable] aiBestTake support: " + this.$it;
        }
    }

    /* compiled from: AIBestTakeFuncGuard.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i) {
            super(0);
            this.$it = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkFunctionAvailable] aiBestTake detect state: " + this.$it;
        }
    }

    /* compiled from: AIBestTakeFuncGuard.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkResourceSupported] failed to decode bitmap from file path";
        }
    }

    /* compiled from: AIBestTakeFuncGuard.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkResourceSupported] filePath == null";
        }
    }

    /* compiled from: AIBestTakeFuncGuard.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkResourceSupported] focusItemViewData == null";
        }
    }

    /* compiled from: AIBestTakeFuncGuard.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ int $state;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i) {
            super(0);
            this.$state = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkUserActionRequired] aiBestTake detect state: " + this.$state;
        }
    }

    /* compiled from: AIBestTakeFuncGuard.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ int $stateV2;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(int i) {
            super(0);
            this.$stateV2 = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkUserActionRequired] aiBestTake detect after updateConfig. state: " + this.$stateV2;
        }
    }

    public r1(Size size, boolean z) {
        Intrinsics.checkNotNullParameter(size, "size");
        this.b = size;
        this.c = z;
    }

    @Override // com.oplus.aiunit.vision.lc
    public final boolean a() {
        boolean e2 = bq4.e("feature_is_support_ai_best_take", false, 4);
        kg8.c("AIBestTakeFuncGuard", 3, new a(e2));
        if (!e2) {
            return false;
        }
        int f2 = bq4.f("ai_best_take_detect_state", 0);
        kg8.c("AIBestTakeFuncGuard", 3, new b(f2));
        if (f2 != 12) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.lc
    public final boolean c() {
        if ((bq4.e("is_region_cn", false, 6) || bq4.e("is_authorize_access_ai_best_take", false, 4)) && lc.g() && bq4.e("is_agree_ai_unit_privacy", false, 6) && vid.d()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.AutoCloseable, com.oplus.aiunit.vision.rn7] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v10 */
    @Override // com.oplus.aiunit.vision.lc
    public final boolean d(PhotoViewModel photoViewModel) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        rn7 rn7;
        Object obj;
        Intrinsics.checkNotNullParameter(photoViewModel, "photoVM");
        PhotoItemViewData f2 = e7j.f(photoViewModel.H());
        Throwable th = null;
        if (f2 == null) {
            kg8.s("AIBestTakeFuncGuard", 3, th, e.INSTANCE, 4);
            return false;
        }
        String str = f2.f;
        if (str == null) {
            kg8.s("AIBestTakeFuncGuard", 3, th, d.INSTANCE, 4);
            return false;
        }
        Bitmap decodeFile = BitmapFactory.decodeFile(str);
        if (decodeFile == null) {
            kg8.s("AIBestTakeFuncGuard", 3, th, c.INSTANCE, 4);
            return false;
        }
        Context applicationContext = photoViewModel.getContext().getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            autoCloseable = galleryApplication.a(faa.class);
        } else {
            autoCloseable = th;
        }
        try {
            faa faa = (faa) autoCloseable;
            if (faa != null) {
                rn7 = faa.D6();
            } else {
                rn7 = th;
            }
            if (rn7 != 0) {
                obj = rn7.G7(decodeFile).f8137a;
            } else {
                obj = th;
            }
            if (!(!t65.b((Collection) obj)) || !this.c) {
                return false;
            }
            Size size = this.b;
            if (xsk.d(size) < 256 || xsk.c(size) > 10800) {
                return false;
            }
            return true;
        } catch (Throwable th2) {
            try {
                throw th2;
            } finally {
                AutoCloseableKt.closeFinally(autoCloseable, th2);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.lc
    public final boolean e() {
        int f2 = bq4.f("ai_best_take_download_state", 0);
        kg8.c("AIBestTakeFuncGuard", 3, new f(f2));
        if (f2 != 6) {
            return false;
        }
        lc.i("ai_best_take_download_state");
        int f3 = bq4.f("ai_best_take_download_state", 0);
        kg8.c("AIBestTakeFuncGuard", 3, new g(f3));
        if (f3 == 6) {
            return true;
        }
        return false;
    }
}
