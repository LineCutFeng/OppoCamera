package com.oplus.aiunit.vision;

import android.util.Size;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIEliminateFuncGuard.kt */
/* loaded from: classes8.dex */
public final class oa extends lc {
    public final Size b;
    public final boolean c;
    public final String d;
    public final Lazy e = LazyKt.lazy(pa.INSTANCE);

    /* compiled from: AIEliminateFuncGuard.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isNeedDownloadAiEliminate;
        final /* synthetic */ boolean $isNeedDownloadPassersEliminate;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, boolean z2) {
            super(0);
            this.$isNeedDownloadAiEliminate = z;
            this.$isNeedDownloadPassersEliminate = z2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkUserActionRequired] recheck after updateConfig. isNeedDownloadAiEliminate=" + this.$isNeedDownloadAiEliminate + "isNeedDownloadPassersEliminate=" + this.$isNeedDownloadPassersEliminate;
        }
    }

    public oa(Size size, String str, boolean z) {
        Intrinsics.checkNotNullParameter(size, "size");
        this.b = size;
        this.c = z;
        this.d = str;
    }

    @Override // com.oplus.aiunit.vision.lc
    public final boolean a() {
        boolean e = bq4.e("feature_is_support_ai_eliminate", false, 6);
        u4c.a("[checkFunctionAvailable] aiEliminate support: ", e, "AIEliminateFuncGuard", 3);
        if (!e) {
            return false;
        }
        if (Intrinsics.areEqual(this.d, "autoEliminatePasserby")) {
            boolean e2 = bq4.e("is_support_passers_eliminate", false, 6);
            u4c.a("[checkFunctionAvailable] aiPasserbyEliminate support: ", e2, "AIEliminateFuncGuard", 3);
            if (!e2) {
                return false;
            }
        }
        int f = bq4.f("ai_eliminate_detect_state", 0);
        mq.b("[checkFunctionAvailable] aiEliminate detect state: ", f, "AIEliminateFuncGuard", 3);
        return !((Set) this.e.getValue()).contains(Integer.valueOf(f));
    }

    @Override // com.oplus.aiunit.vision.lc
    public final boolean c() {
        if ((bq4.e("is_region_cn", false, 6) || bq4.e("is_authorize_access_ai_eliminate", false, 4)) && lc.g() && bq4.e("is_agree_ai_unit_privacy", false, 6) && vid.d()) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.lc
    public final boolean d(PhotoViewModel photoViewModel) {
        Intrinsics.checkNotNullParameter(photoViewModel, "photoVM");
        if (this.c) {
            Size size = this.b;
            if (xsk.d(size) >= 256 && xsk.c(size) <= 10800) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.lc
    public final boolean e() {
        lc.i("is_need_download_ai_eliminate", "is_need_download_passerby_eliminate");
        boolean e = bq4.e("is_need_download_ai_eliminate", false, 6);
        boolean e2 = bq4.e("is_need_download_passerby_eliminate", false, 6);
        kg8.c("AIEliminateFuncGuard", 3, new a(e, e2));
        if (e || e2) {
            return true;
        }
        return false;
    }
}
