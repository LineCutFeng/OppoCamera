package com.oplus.aiunit.vision;

import android.util.Size;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ImageCompositionFuncGuard.kt */
@SourceDebugExtension({"SMAP\nImageCompositionFuncGuard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageCompositionFuncGuard.kt\ncom/oplus/gallery/business/open/guard/ImageCompositionFuncGuard\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,116:1\n1726#2,3:117\n*S KotlinDebug\n*F\n+ 1 ImageCompositionFuncGuard.kt\ncom/oplus/gallery/business/open/guard/ImageCompositionFuncGuard\n*L\n78#1:117,3\n*E\n"})
/* loaded from: classes8.dex */
public final class wra extends lc {
    public final qlc b;
    public final Size c;
    public final boolean d;

    /* compiled from: ImageCompositionFuncGuard.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ List<Integer> $labelIds;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<Integer> list) {
            super(0);
            this.$labelIds = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("onCheckCondition. labels#[");
            String arrays = Arrays.toString(CollectionsKt.toIntArray(this.$labelIds));
            Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
            sb.append(arrays);
            sb.append("] all in blacklist#");
            String arrays2 = Arrays.toString(nx.f7820a);
            Intrinsics.checkNotNullExpressionValue(arrays2, "toString(...)");
            sb.append(arrays2);
            return sb.toString();
        }
    }

    /* compiled from: ImageCompositionFuncGuard.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isNeedDownloadImageComposition;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z) {
            super(0);
            this.$isNeedDownloadImageComposition = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkUserActionRequired] isNeedDownload after updateConfig=" + this.$isNeedDownloadImageComposition;
        }
    }

    public wra(qlc qlc, Size size, boolean z) {
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(size, "imageSize");
        this.b = qlc;
        this.c = size;
        this.d = z;
    }

    @Override // com.oplus.aiunit.vision.lc
    public final boolean a() {
        if (!bq4.e("feature_is_support_ai_composition", false, 6) || bq4.f("ai_composition_detect_state", 0) == 12) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.lc
    public final boolean c() {
        if ((bq4.e("is_region_cn", false, 6) || bq4.e("is_authorize_access_ai_composition", false, 4)) && lc.g() && bq4.e("is_agree_ai_unit_privacy", false, 6) && vid.d()) {
            return true;
        }
        return false;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:8:0x001e */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:10:0x0028 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: java.util.ArrayList */
    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: java.util.List */
    /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: java.util.List */
    /* JADX DEBUG: Multi-variable search result rejected for r0v7, resolved type: java.util.List */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.util.ArrayList] */
    @Override // com.oplus.aiunit.vision.lc
    public final boolean d(PhotoViewModel photoViewModel) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(photoViewModel, "photoVM");
        qlc qlc = this.b;
        List m = cjj.m(qlc.w());
        if (m == 0 || m.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            m = e01.i().t(qlc, false);
        }
        if (m == 0) {
            m = CollectionsKt.emptyList();
        }
        List<Number> list = m;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (Number number : list) {
                if (!ArraysKt.contains(nx.f7820a, number.intValue())) {
                    z2 = false;
                    break;
                }
            }
        }
        z2 = true;
        if (z2) {
            kg8.c("ImageCompositionFuncGuard", 3, new a(m));
        }
        if (z2 || !this.d) {
            return false;
        }
        Size size = this.c;
        if (xsk.d(size) <= 256 || xsk.c(size) >= 10800) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.lc
    public final boolean e() {
        lc.i("is_need_download_image_composition");
        boolean e = bq4.e("is_need_download_image_composition", false, 6);
        kg8.c("ImageCompositionFuncGuard", 3, new b(e));
        return e;
    }
}
