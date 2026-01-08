package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.util.Pair;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.gfi;
import com.oplus.gallery.business_lib.api.IWidgetDM;
import com.oplus.gallery.business_lib.model.data.base.utils.MediaSetUtils;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: WidgetAlbum.kt */
/* loaded from: classes8.dex */
public final class v1o extends shc {
    public static final Uri[] D = {jt8.b, Uri.parse("content://com.oplus.gallery.database.provider.gallery/widget_set"), Uri.parse("content://com.oplus.gallery.database.provider.gallery/widget_display_list")};
    public final String A;
    public final int B;
    public String C;
    public final Lazy y;
    public boolean z;

    /* compiled from: WidgetAlbum.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ List<fue> $result;
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<fue> list, long j) {
            super(0);
            this.$result = list;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("getPaths, result size is ");
            nd5.a(this.$result, sb, ", cost time:");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: WidgetAlbum.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<IWidgetDM> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final IWidgetDM invoke() {
            return e01.o();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v1o(Context context, fue fue) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fue, "path");
        Lazy lazy = LazyKt.lazy(b.INSTANCE);
        this.y = lazy;
        String str = fue.b;
        Intrinsics.checkNotNullExpressionValue(str, "getSuffix(...)");
        this.A = str;
        this.B = ((IWidgetDM) lazy.getValue()).p(str);
        Z(D);
        fue.j(this);
        this.b = fue;
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final List<fue> I(int i, int i2) {
        long currentTimeMillis = System.currentTimeMillis();
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.h = new w51();
        aVar.f = MediaSetUtils.c(w51.f11559a, "widget_display_list", R(), H(), i, i2);
        List<fue> list = (List) cg2.a(aVar);
        if (list == null) {
            list = new ArrayList<>();
        }
        kg8.i("WidgetAlbum", new a(list, currentTimeMillis), 2);
        return list;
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
        List<qlc> list = (List) cg2.a(aVar);
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        return list;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "WidgetAlbum";
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final String R() {
        String str;
        StringBuilder sb = new StringBuilder("display_list_id = '");
        if (this.B == 1) {
            str = "recommended";
        } else {
            str = this.A;
        }
        String b2 = m65.b(vdo.a(sb, str, "' AND widget_display_list.invalid = 0"), super.R());
        Intrinsics.checkNotNullExpressionValue(b2, "appendSqlWhere(...)");
        return b2;
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc, com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final long h() {
        return super.h() & -18014398509481985L;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String u(boolean z) {
        return "widget_display_list._id ASC";
    }

    @Override // com.oplus.aiunit.vision.shc
    public final void x0() {
        this.z = false;
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 25;
        aVar.g = "widget_code = ?";
        aVar.h = new String[]{this.A};
        aVar.m = new e93();
        Closeable closeable = (Closeable) qci.a(aVar);
        try {
            Cursor cursor = (Cursor) closeable;
            if (cursor.moveToNext()) {
                Intrinsics.checkNotNull(cursor);
                Intrinsics.checkNotNullParameter(cursor, "cursor");
                this.C = cursor.getString(cursor.getColumnIndex("last_display_data"));
                this.z = true;
            }
            Unit unit = Unit.INSTANCE;
            th = null;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    @Override // com.oplus.aiunit.vision.shc
    public final Integer y0() {
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.h = new gw4();
        aVar.f = m65.s("count(DISTINCT local_media._data)", new Pair("local_media", "widget_display_list"), new Pair("_data", "_data"), R(), null);
        Object a2 = aVar.a().a();
        Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
        return (Integer) a2;
    }
}
