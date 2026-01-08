package com.oplus.aiunit.vision;

import android.util.Size;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageQualityEnhanceFuncGuard.kt */
/* loaded from: classes8.dex */
public final class yua extends lc {
    public final Size b;
    public final boolean c;

    /* compiled from: ImageQualityEnhanceFuncGuard.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isNeedDownloadImageEnhance;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z) {
            super(0);
            this.$isNeedDownloadImageEnhance = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkUserActionRequired] isNeedDownload after updateConfig=" + this.$isNeedDownloadImageEnhance;
        }
    }

    public yua(Size size, boolean z) {
        Intrinsics.checkNotNullParameter(size, "imageSize");
        this.b = size;
        this.c = z;
    }

    @Override // com.oplus.aiunit.vision.lc
    public final boolean a() {
        if (!bq4.e("feature_is_support_image_quality_enhance", false, 6) || bq4.f("image_quality_enhance_detect_state", 0) == 12) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.lc
    public final boolean c() {
        if ((bq4.e("is_region_cn", false, 6) || bq4.e("is_authorize_access_image_quality_enhance", false, 4)) && lc.g() && bq4.e("is_agree_ai_unit_privacy", false, 6) && vid.d()) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.lc
    public final boolean d(PhotoViewModel photoViewModel) {
        Intrinsics.checkNotNullParameter(photoViewModel, "photoVM");
        if (this.c) {
            Size size = this.b;
            if (xsk.d(size) > 256 && xsk.c(size) < 10800) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.lc
    public final boolean e() {
        lc.i("is_need_download_image_quality_enhance");
        boolean e = bq4.e("is_need_download_image_quality_enhance", false, 6);
        kg8.c("ImageQualityEnhanceFuncGuard", 3, new a(e));
        return e;
    }
}
