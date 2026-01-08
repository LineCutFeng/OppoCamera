package com.oplus.gallery.business_lib.model.data.local.set;

import android.content.Context;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.kda;
import com.oplus.aiunit.vision.m65;
import com.oplus.gallery.business_lib.model.data.local.set.d;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.framework.datatmp.R$string;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DoubleExposureAlbum.kt */
/* loaded from: classes8.dex */
public final class o extends d {
    public static final Lazy<Integer> G = LazyKt.lazy(a.INSTANCE);

    /* compiled from: DoubleExposureAlbum.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(com.oplus.gallery.standard_lib.file.utils.a.e("/.DoubleExposure"));
        }
    }

    /* compiled from: DoubleExposureAlbum.kt */
    /* loaded from: classes8.dex */
    public static final class b extends d.a {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<Integer> list, String str) {
            super(str, "/.DoubleExposure", "(media_type = 3 AND  (   height   <=   1080   OR   width   <=   1080   ) )", list);
            Intrinsics.checkNotNullParameter(list, "bucketIds");
            Intrinsics.checkNotNullParameter(str, "orderClause");
        }

        @Override // com.oplus.gallery.business_lib.model.data.local.set.d.a, com.oplus.gallery.business_lib.model.data.local.set.r.a, com.oplus.aiunit.vision.kda
        public final kda f(kda kda) {
            List<Integer> c = c();
            Intrinsics.checkNotNullExpressionValue(c, "getBucketIds(...)");
            String str = this.c;
            Intrinsics.checkNotNullExpressionValue(str, "mOrderClause");
            return super.f(new b(c, str));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o(Context context, fue fue) {
        super(context, fue);
        Intrinsics.checkNotNullParameter(fue, "path");
        Intrinsics.checkNotNullParameter(context, "application");
        Intrinsics.checkNotNullParameter("/.DoubleExposure", "allBucketPath");
        String lowerCase = (OplusEnvironment.g() + "/.DoubleExposure").toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        List listOf = CollectionsKt.listOf(Integer.valueOf(com.oplus.gallery.standard_lib.file.utils.a.e(lowerCase)));
        String H = H();
        Intrinsics.checkNotNullExpressionValue(H, "getOrder(...)");
        this.C = new b(listOf, H);
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final String E() {
        String string = this.c.getString(R$string.model_select_video);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.d
    public final int N0() {
        return G.getValue().intValue();
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "DoubleExposureAlbum";
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final String u(boolean z) {
        String y = m65.y(z);
        Intrinsics.checkNotNullExpressionValue(y, "getOrderClauseDateTaken(...)");
        return y;
    }
}
