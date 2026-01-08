package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.util.Pair;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.gfi;
import com.oplus.gallery.business_lib.model.data.base.utils.MediaSetUtils;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WidgetDisplayListAlbum.kt */
/* loaded from: classes8.dex */
public final class i2o extends shc {
    public static final Uri[] z = {jt8.b, Uri.parse("content://com.oplus.gallery.database.provider.gallery/widget_display_list")};
    public final String y;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i2o(Context context, fue fue) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fue, "path");
        String str = fue.b;
        Intrinsics.checkNotNullExpressionValue(str, "getSuffix(...)");
        this.y = str;
        Z(z);
        fue.j(this);
        this.b = fue;
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final List<fue> I(int i, int i2) {
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.h = new w51();
        aVar.f = MediaSetUtils.c(w51.f11559a, "widget_display_list", R(), H(), i, i2);
        Object a2 = new gfi(aVar).a();
        Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
        return (List) a2;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final List<qlc> M(int i, int i2) {
        String[] h0 = qwb.h0();
        Intrinsics.checkNotNullExpressionValue(h0, "getProjection(...)");
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.h = new wlc();
        aVar.f = MediaSetUtils.c(h0, "widget_display_list", R(), H(), i, i2);
        aVar.g = null;
        List<qlc> list = (List) cg2.a(aVar);
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        return list;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "WidgetDisplayListAlbum";
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final String R() {
        String R = super.R();
        String b = m65.b(R, "display_list_id = '" + this.y + "' AND widget_display_list.invalid = 0");
        Intrinsics.checkNotNullExpressionValue(b, "appendSqlWhere(...)");
        return b;
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc, com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final long h() {
        return super.h() & -18014398509481985L;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String u(boolean z2) {
        return "widget_display_list._id ASC";
    }

    @Override // com.oplus.aiunit.vision.shc
    public final Integer y0() {
        if (((HashMap) j0()).isEmpty()) {
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 26;
            aVar.f = m65.l();
            aVar.g = R();
            aVar.m = new gw4();
            Object a2 = aVar.b().a();
            Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
            return (Integer) a2;
        }
        gfi.a aVar2 = new gfi.a();
        aVar2.f6623a = 0;
        aVar2.b = 20;
        aVar2.h = new gw4();
        aVar2.f = m65.s("count(*)", new Pair("widget_display_list", "local_media"), new Pair("_data", "_data"), R(), null);
        aVar2.g = null;
        Object a3 = aVar2.a().a();
        Intrinsics.checkNotNullExpressionValue(a3, "exec(...)");
        return (Integer) a3;
    }
}
