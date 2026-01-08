package com.oplus.gallery.business_lib.model.data.local.set;

import android.content.Context;
import android.net.Uri;
import android.provider.MediaStore;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.kda;
import com.oplus.aiunit.vision.m65;
import com.oplus.aiunit.vision.pr4;
import com.oplus.gallery.business_lib.model.data.local.set.d;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.framework.datatmp.R$string;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ClassifiedOliveAlbum.kt */
/* loaded from: classes8.dex */
public final class j extends d {
    public static final /* synthetic */ int G = 0;

    /* compiled from: ClassifiedOliveAlbum.kt */
    /* loaded from: classes8.dex */
    public static final class a extends d.a {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<Integer> list, String str) {
            super(str, "/.AllOliveSet", "(tagflags > 0  AND media_type = 1 AND tagflags&8388608 = 8388608)", list);
            Intrinsics.checkNotNullParameter(list, "bucketIds");
            Intrinsics.checkNotNullParameter(str, "orderClause");
        }

        @Override // com.oplus.gallery.business_lib.model.data.local.set.d.a, com.oplus.gallery.business_lib.model.data.local.set.r.a, com.oplus.aiunit.vision.kda
        public final kda f(kda kda) {
            List<Integer> c = c();
            Intrinsics.checkNotNullExpressionValue(c, "getBucketIds(...)");
            String str = this.c;
            Intrinsics.checkNotNullExpressionValue(str, "mOrderClause");
            return super.f(new a(c, str));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context, fue fue, boolean z) {
        super(context, fue);
        Intrinsics.checkNotNullParameter(fue, "path");
        Intrinsics.checkNotNullParameter(context, "application");
        Intrinsics.checkNotNullParameter("/.AllOliveSet", "allBucketPath");
        String lowerCase = (OplusEnvironment.g() + "/.AllOliveSet").toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        List listOf = CollectionsKt.listOf(Integer.valueOf(com.oplus.gallery.standard_lib.file.utils.a.e(lowerCase)));
        String y = m65.y(z ^ true);
        Intrinsics.checkNotNullExpressionValue(y, "getOrderClauseDateTaken(...)");
        this.C = new a(listOf, y);
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final String E() {
        String string = this.c.getString(R$string.model_title_olive);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.d
    public final int N0() {
        return pr4.o();
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "ClassifiedOliveAlbum";
    }

    @Override // com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final Uri e() {
        Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        Intrinsics.checkNotNullExpressionValue(uri, "EXTERNAL_CONTENT_URI");
        return uri;
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final String u(boolean z) {
        String y = m65.y(z);
        Intrinsics.checkNotNullExpressionValue(y, "getOrderClauseDateTaken(...)");
        return y;
    }
}
