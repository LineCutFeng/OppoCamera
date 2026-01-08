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

/* compiled from: ClassifiedRawAlbum.kt */
/* loaded from: classes8.dex */
public final class m extends d {

    /* compiled from: ClassifiedRawAlbum.kt */
    /* loaded from: classes8.dex */
    public static final class a extends d.a {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<Integer> list, String str) {
            super(str, "/.AllRawSet", "(mime_type = 'image/x-adobe-dng' OR _data like '%.dng')", list);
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
    public m(Context context, fue fue, boolean z) {
        super(context, fue);
        Intrinsics.checkNotNullParameter(fue, "path");
        Intrinsics.checkNotNullParameter(context, "application");
        Intrinsics.checkNotNullParameter("/.AllRawSet", "allBucketPath");
        String lowerCase = (OplusEnvironment.g() + "/.AllRawSet").toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        this.C = new a(CollectionsKt.listOf(Integer.valueOf(com.oplus.gallery.standard_lib.file.utils.a.e(lowerCase))), u(z ^ true));
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final String E() {
        String string = this.c.getString(R$string.common_title_mediatype_raw);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.d
    public final int N0() {
        return pr4.r();
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "ClassifiedRawAlbum";
    }

    @Override // com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final Uri e() {
        Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        Intrinsics.checkNotNullExpressionValue(uri, "EXTERNAL_CONTENT_URI");
        return uri;
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final String u(boolean z) {
        String x = m65.x(z);
        Intrinsics.checkNotNullExpressionValue(x, "getOrderClauseDateModified(...)");
        return x;
    }
}
