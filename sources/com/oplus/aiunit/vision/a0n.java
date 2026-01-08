package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import com.oplus.aiunit.vision.qlc;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.Objects;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TravelItem.kt */
@SourceDebugExtension({"SMAP\nTravelItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TravelItem.kt\ncom/oplus/gallery/business_lib/model/data/travel/set/TravelItem\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,400:1\n1#2:401\n*E\n"})
/* loaded from: classes8.dex */
public final class a0n extends qwb {
    public int n0;
    public int o0;
    public int p0;
    public long r0;
    public long s0;
    public String t0;
    public qwb u0;
    public String q0 = "";
    public long v0 = -1;

    /* compiled from: TravelItem.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getRefItem exception, " + this.$it;
        }
    }

    /* compiled from: TravelItem.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $needUpdateRefItem;
        final /* synthetic */ a0n this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(a0n a0n, boolean z) {
            super(0);
            this.this$0 = a0n;
            this.$needUpdateRefItem = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "loadContentFromCursor, id:" + this.this$0.n0 + ", mediaId:" + this.this$0.o0 + ", mediaType:" + this.this$0.p0 + ", travelId:" + this.this$0.t0 + ", refItem:" + this.this$0.u0 + ", needUpdateRefItem:" + this.$needUpdateRefItem;
        }
    }

    /* compiled from: TravelItem.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateContent, cursor is null";
        }
    }

    /* compiled from: TravelItem.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ a0n this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(a0n a0n) {
            super(0);
            this.this$0 = a0n;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateContent, id:" + this.this$0.n0 + ", mediaId:" + this.this$0.o0 + ", mediaType:" + this.this$0.p0 + ", travelId:" + this.this$0.t0 + ", refItem:" + this.this$0.u0;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a0n(fue fue) {
        super(MediaObject.k());
        Intrinsics.checkNotNullParameter(fue, "path");
        this.t0 = "";
        String str = fue.b;
        Intrinsics.checkNotNullExpressionValue(str, "getSuffix(...)");
        this.t0 = str;
        fue.j(this);
        this.b = fue;
    }

    @Override // com.oplus.aiunit.vision.qwb, com.oplus.aiunit.vision.qlc
    public final void B(double[] dArr) {
        Unit unit;
        qwb qwb = this.u0;
        if (qwb != null) {
            qwb.B(dArr);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            super.B(dArr);
        }
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final int D() {
        qwb qwb = this.u0;
        if (qwb != null) {
            return qwb.D();
        }
        return 8;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final int F() {
        qwb qwb = this.u0;
        if (qwb != null) {
            return qwb.F();
        }
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final int G() {
        qwb qwb = this.u0;
        if (qwb != null) {
            return qwb.G();
        }
        return this.w;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final String H() {
        String str;
        qwb qwb = this.u0;
        if (qwb != null) {
            str = qwb.H();
        } else {
            str = null;
        }
        if (str != null) {
            return str;
        }
        String str2 = this.o;
        Intrinsics.checkNotNullExpressionValue(str2, "getMimeType(...)");
        return str2;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final String J() {
        String str;
        qwb qwb = this.u0;
        if (qwb != null) {
            str = qwb.J();
        } else {
            str = null;
        }
        if (str != null) {
            return str;
        }
        String str2 = this.p;
        Intrinsics.checkNotNullExpressionValue(str2, "getName(...)");
        return str2;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final int K() {
        qwb qwb = this.u0;
        if (qwb != null) {
            return qwb.K();
        }
        return this.q;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final Bundle N(Bundle bundle) {
        qwb l0 = l0();
        if (l0 != null) {
            Bundle N = l0.N(bundle);
            Intrinsics.checkNotNullExpressionValue(N, "getSpecifiedAttributes(...)");
            return N;
        }
        Bundle N2 = super.N(bundle);
        Intrinsics.checkNotNullExpressionValue(N2, "getSpecifiedAttributes(...)");
        return N2;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final long O(long j) {
        qwb qwb = this.u0;
        if (qwb != null) {
            return qwb.O(j);
        }
        return super.O(j);
    }

    @Override // com.oplus.aiunit.vision.qwb, com.oplus.aiunit.vision.qlc
    public final long Q() {
        qwb l0 = l0();
        if (l0 instanceof uvb) {
            return ((uvb) l0).h;
        }
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final int R() {
        qwb qwb = this.u0;
        if (qwb != null) {
            return qwb.R();
        }
        return 0;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final boolean T() {
        qwb qwb = this.u0;
        if (qwb != null) {
            return qwb.T();
        }
        return this.z;
    }

    @Override // com.oplus.aiunit.vision.qwb, com.oplus.aiunit.vision.qlc
    public final boolean U() {
        qwb qwb = this.u0;
        if (qwb != null) {
            return qwb.U();
        }
        return super.U();
    }

    @Override // com.oplus.aiunit.vision.qwb, com.oplus.aiunit.vision.qlc
    public final boolean W() {
        boolean z;
        qwb qwb = this.u0;
        if (qwb == null) {
            return false;
        }
        if (qwb != null) {
            z = qwb.W();
        } else {
            z = false;
        }
        if (z) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final Uri e() {
        Uri uri;
        qwb qwb = this.u0;
        if (qwb != null) {
            uri = qwb.e();
        } else {
            uri = null;
        }
        if (uri != null) {
            return uri;
        }
        throw new UnsupportedOperationException();
    }

    @Override // com.oplus.aiunit.vision.qwb, com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final vjc f(Context context) {
        vjc vjc;
        qwb qwb = this.u0;
        if (qwb != null) {
            vjc = qwb.f(context);
        } else {
            vjc = null;
        }
        if (vjc != null) {
            return vjc;
        }
        vjc f = super.f(context);
        Intrinsics.checkNotNullExpressionValue(f, "getDetails(...)");
        return f;
    }

    @Override // com.oplus.aiunit.vision.qwb
    public final boolean g0() {
        qwb qwb = this.u0;
        if (qwb != null) {
            return qwb.g0();
        }
        return super.g0();
    }

    @Override // com.oplus.aiunit.vision.qlc, com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final long h() {
        qwb qwb = this.u0;
        if (qwb != null) {
            return qwb.h();
        }
        return -1;
    }

    @Override // com.oplus.aiunit.vision.qwb
    public final void i0(Cursor cursor) {
        if (cursor != null) {
            m0(cursor, true);
        }
    }

    @Override // com.oplus.aiunit.vision.qwb
    public final boolean k0(Cursor cursor) {
        boolean z;
        long j;
        boolean z2 = false;
        if (cursor == null) {
            kg8.c("TravelItem", 3, c.INSTANCE);
            return false;
        }
        int columnIndex = cursor.getColumnIndex("_id");
        int columnIndex2 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
        int columnIndex3 = cursor.getColumnIndex("media_type");
        int columnIndex4 = cursor.getColumnIndex("travel_destination");
        int columnIndex5 = cursor.getColumnIndex("travel_start_time");
        int columnIndex6 = cursor.getColumnIndex("travel_end_time");
        int columnIndex7 = cursor.getColumnIndex("travel_id");
        if (columnIndex != -1) {
            z = !Objects.equals(Integer.valueOf(this.n0), Integer.valueOf(cursor.getInt(columnIndex)));
        } else {
            z = false;
        }
        if (columnIndex2 != -1 && !Objects.equals(Integer.valueOf(this.o0), Integer.valueOf(cursor.getInt(columnIndex2)))) {
            z = true;
        }
        if (columnIndex3 != -1 && !Objects.equals(Integer.valueOf(this.p0), Integer.valueOf(cursor.getInt(columnIndex3)))) {
            z = true;
        }
        if (columnIndex4 != -1 && !Objects.equals(this.q0, cursor.getString(columnIndex4))) {
            z = true;
        }
        if (columnIndex5 != -1 && !Objects.equals(Long.valueOf(this.r0), Long.valueOf(cursor.getLong(columnIndex5)))) {
            z = true;
        }
        if (columnIndex6 != -1 && !Objects.equals(Long.valueOf(this.s0), Long.valueOf(cursor.getLong(columnIndex6)))) {
            z = true;
        }
        if (columnIndex7 != -1 && !Objects.equals(this.t0, cursor.getString(columnIndex7))) {
            z = true;
        }
        qwb qwb = this.u0;
        if (qwb != null) {
            j = qwb.f13572a;
        } else {
            j = this.v0;
        }
        if (j != this.v0) {
            z2 = true;
        }
        if (z || z2) {
            this.f13572a = MediaObject.k();
            if (z2) {
                this.v0 = j;
            }
        }
        this.j0 = 1;
        if (bi8.g()) {
            kg8.c("TravelItem", 3, new d(this));
        }
        return z;
    }

    @Override // com.oplus.aiunit.vision.qwb, com.oplus.aiunit.vision.qlc
    public final int l() {
        qwb l0 = l0();
        if (l0 != null) {
            return l0.l();
        }
        return this.i0;
    }

    public final qwb l0() {
        Object obj;
        fue fue;
        if (this.u0 == null) {
            try {
                Result.Companion companion = Result.Companion;
                String[] h0 = qwb.h0();
                Intrinsics.checkNotNullExpressionValue(h0, "getProjection(...)");
                Cursor c2 = fwb.c(h0, (long) this.o0);
                if (c2 != null && c2.moveToNext()) {
                    if (this.p0 == 1) {
                        fue = uvb.q0;
                    } else {
                        fue = lxb.n0;
                    }
                    this.u0 = qwb.j0(fue.c(c2.getColumnIndex("_id")), c2);
                }
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                kg8.s("TravelItem", 3, null, new a(r0), 4);
            }
        }
        return this.u0;
    }

    @Override // com.oplus.aiunit.vision.qwb, com.oplus.aiunit.vision.qlc
    public final int m(int i) {
        qwb l0 = l0();
        if (l0 != null) {
            return l0.m(i);
        }
        return this.i0;
    }

    public final void m0(Cursor cursor, boolean z) {
        int columnIndex = cursor.getColumnIndex("_id");
        int columnIndex2 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
        int columnIndex3 = cursor.getColumnIndex("media_type");
        int columnIndex4 = cursor.getColumnIndex("travel_destination");
        int columnIndex5 = cursor.getColumnIndex("travel_start_time");
        int columnIndex6 = cursor.getColumnIndex("travel_end_time");
        int columnIndex7 = cursor.getColumnIndex("travel_id");
        if (columnIndex != -1) {
            this.n0 = cursor.getInt(columnIndex);
        }
        if (columnIndex2 != -1) {
            this.o0 = cursor.getInt(columnIndex2);
        }
        if (columnIndex3 != -1) {
            this.p0 = cursor.getInt(columnIndex3);
        }
        if (columnIndex4 != -1) {
            String string = cursor.getString(columnIndex4);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.q0 = string;
        }
        if (columnIndex5 != -1) {
            this.r0 = cursor.getLong(columnIndex5);
        }
        if (columnIndex6 != -1) {
            this.s0 = cursor.getLong(columnIndex6);
        }
        if (columnIndex7 != -1) {
            String string2 = cursor.getString(columnIndex7);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            this.t0 = string2;
        }
        if (z) {
            this.u0 = l0();
        }
        if (bi8.g()) {
            kg8.c("TravelItem", 3, new b(this, z));
        }
        this.j0 = 1;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final long p() {
        qwb qwb = this.u0;
        if (qwb != null) {
            return qwb.p();
        }
        return this.m;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final long q() {
        qwb qwb = this.u0;
        if (qwb != null) {
            return qwb.q();
        }
        return this.n;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final int s() {
        lxb lxb;
        qwb qwb = this.u0;
        if (qwb instanceof lxb) {
            lxb = (lxb) qwb;
        } else {
            lxb = null;
        }
        if (lxb != null) {
            return lxb.t;
        }
        return 0;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final int t() {
        lxb lxb;
        qwb qwb = this.u0;
        if (qwb instanceof lxb) {
            lxb = (lxb) qwb;
        } else {
            lxb = null;
        }
        if (lxb != null) {
            return lxb.u;
        }
        return 0;
    }

    @Override // com.oplus.aiunit.vision.qwb, com.oplus.aiunit.vision.qlc
    public final long u() {
        qwb l0 = l0();
        if (l0 instanceof uvb) {
            return ((uvb) l0).i;
        }
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final qlc.c v() {
        qlc.c v;
        qwb qwb = this.u0;
        if (qwb == null || (v = qwb.v()) == null) {
            return super.v();
        }
        return v;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final String w() {
        String str;
        qwb qwb = this.u0;
        if (qwb != null) {
            str = qwb.w();
        } else {
            str = null;
        }
        if (str != null) {
            return str;
        }
        String str2 = this.j;
        Intrinsics.checkNotNullExpressionValue(str2, "getFilePath(...)");
        return str2;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final long x() {
        qwb qwb = this.u0;
        if (qwb != null) {
            return qwb.x();
        }
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final int y() {
        qwb qwb = this.u0;
        if (qwb != null) {
            return qwb.y();
        }
        return 0;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final int z() {
        qwb qwb = this.u0;
        if (qwb != null) {
            return qwb.z();
        }
        return this.f;
    }
}
