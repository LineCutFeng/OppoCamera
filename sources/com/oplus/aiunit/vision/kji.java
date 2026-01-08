package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import com.oplus.aiunit.vision.ebi;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.framework.datatmp.R$string;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: RecycleAlbum.kt */
/* loaded from: classes8.dex */
public final class kji extends shc {
    public static final Uri[] B = {jt8.b, j45.c};
    public String A;
    public final Lazy y = LazyKt.lazy(a.INSTANCE);
    public Locale z;

    /* compiled from: RecycleAlbum.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String str = "((" + m65.w("local_media") + " AND (invalid IN (0,4))) OR invalid = 5) AND ((cshot_id = 0 ) OR _id IN ( SELECT local_media._id FROM local_media WHERE (cshot_id != 0 ) GROUP BY cshot_id HAVING _original_data =  MIN (_original_data)))";
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
            return str;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kji(Context context, fue fue) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fue, "path");
        fue.j(this);
        this.b = fue;
        Z(B);
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String E() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        Locale a2 = xxb.a(context);
        if (!Intrinsics.areEqual(this.z, a2)) {
            this.z = a2;
            this.A = this.c.getResources().getString(R$string.model_recycle_bin);
        }
        return this.A;
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final List<fue> I(int i, int i2) {
        Integer num;
        long currentTimeMillis = System.currentTimeMillis();
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = yki.f12590a;
        aVar.g = R();
        aVar.m = new yki();
        aVar.l = z51.b(i, ", ", i2);
        aVar.k = this.h;
        List<fue> list = (List) aVar.b().a();
        StringBuilder sb = new StringBuilder("getPaths, result size ");
        if (list != null) {
            num = Integer.valueOf(list.size());
        } else {
            num = null;
        }
        sb.append(num);
        sb.append(", cost time: ");
        kg8 kg8 = kg8.f6299a;
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        kg8.b("RecycleAlbum", 5, sb.toString());
        Intrinsics.checkNotNull(list);
        return list;
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(r6v0 int), (wrap: char : ?: SGET   com.oplus.dmp.sdk.search.bean.v2.FileHighlighter.PARAMS_DIVIDER char), (r7v0 int)] */
    @Override // com.oplus.aiunit.vision.wmc
    public final List<qlc> M(int i, int i2) {
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        String[] h0 = qwb.h0();
        int length = h0.length;
        String[] strArr = new String[length];
        System.arraycopy(h0, 0, strArr, 0, length);
        strArr[39] = "_id";
        strArr[40] = "date_recycled";
        aVar.f = strArr;
        aVar.g = R();
        aVar.k = this.h;
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append(FileHighlighter.PARAMS_DIVIDER);
        sb.append(i2);
        aVar.l = sb.toString();
        aVar.m = new zki();
        List<qlc> list = (List) qci.a(aVar);
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        return list;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "RecycleAlbum";
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final String R() {
        String b = m65.b((String) this.y.getValue(), super.R());
        Intrinsics.checkNotNullExpressionValue(b, "appendSqlWhere(...)");
        return b;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final boolean V() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc, com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final long h() {
        return 1;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String u(boolean z) {
        String str;
        Pattern pattern = m65.f7057a;
        if (z) {
            str = "local_media.date_recycled ASC, local_media._id ASC";
        } else {
            str = "local_media.date_recycled DESC, local_media._id DESC";
        }
        Intrinsics.checkNotNullExpressionValue(str, "getOrderClauseDateRecycled(...)");
        return str;
    }

    @Override // com.oplus.aiunit.vision.shc
    public final int[] z0() {
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = m65.k();
        aVar.g = R();
        aVar.i = "media_type";
        aVar.m = new iw4();
        return (int[]) aVar.b().a();
    }
}
