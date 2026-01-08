package com.oplus.aiunit.vision;

import android.util.Size;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiLightingFuncGuard.kt */
/* loaded from: classes8.dex */
public final class h60 extends lc {
    public final Size b;
    public final boolean c;

    /* compiled from: AiLightingFuncGuard.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isNeedDownloadAiLighting;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z) {
            super(0);
            this.$isNeedDownloadAiLighting = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkUserActionRequired] isNeedDownload after updateConfig=" + this.$isNeedDownloadAiLighting;
        }
    }

    public h60(Size size, boolean z) {
        Intrinsics.checkNotNullParameter(size, "imageSize");
        this.b = size;
        this.c = z;
    }

    @Override // com.oplus.aiunit.vision.lc
    public final boolean a() {
        boolean e = bq4.e("feature_is_support_ai_lighting", false, 6);
        u4c.a("[checkFunctionAvailable] aiLighting support: ", e, "AiLightingFuncGuard", 3);
        if (e && bq4.f("ai_lighting_detect_state", 0) != 12) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.lc
    public final boolean c() {
        if ((bq4.e("is_region_cn", false, 6) || bq4.e("is_authorize_access_ai_lighting", false, 4)) && lc.g() && bq4.e("is_agree_ai_unit_privacy", false, 6) && vid.d()) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.lc
    public final boolean d(PhotoViewModel photoViewModel) {
        Intrinsics.checkNotNullParameter(photoViewModel, "photoVM");
        if (this.c) {
            Size size = this.b;
            if (xsk.d(size) > 512 && xsk.c(size) < 10800 && ((float) xsk.c(size)) / ((float) xsk.d(size)) <= 3.0f) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.lc
    public final boolean e() {
        lc.i("is_need_download_ai_lighting");
        boolean e = bq4.e("is_need_download_ai_lighting", false, 6);
        kg8.c("AiLightingFuncGuard", 3, new a(e));
        return e;
    }
}
