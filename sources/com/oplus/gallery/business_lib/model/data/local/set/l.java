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

/* compiled from: ClassifiedPortraitBlurAlbum.kt */
/* loaded from: classes8.dex */
public final class l extends d {
    public static final /* synthetic */ int G = 0;

    /* compiled from: ClassifiedPortraitBlurAlbum.kt */
    /* loaded from: classes8.dex */
    public static final class a extends d.a {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<Integer> list, String str) {
            super(str, "/.PortraitBlur", "(tagflags > 0  AND media_type = 1 AND tagflags&65536 = 65536 AND ext_tag_flags&2 = 2)", list);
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
    public l(Context context, fue fue, boolean z) {
        super(context, fue);
        Intrinsics.checkNotNullParameter(fue, "path");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter("/.PortraitBlur", "allBucketPath");
        String lowerCase = (OplusEnvironment.g() + "/.PortraitBlur").toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        List listOf = CollectionsKt.listOf(Integer.valueOf(com.oplus.gallery.standard_lib.file.utils.a.e(lowerCase)));
        String y = m65.y(z ^ true);
        Intrinsics.checkNotNullExpressionValue(y, "getOrderClauseDateTaken(...)");
        this.C = new a(listOf, y);
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final String E() {
        String string = this.c.getString(R$string.model_title_portrait_blur);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.d
    public final int N0() {
        return pr4.q();
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "ClassifiedPortraitBlurAlbum";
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
