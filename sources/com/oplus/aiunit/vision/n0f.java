package com.oplus.aiunit.vision;

import android.database.Cursor;
import android.net.Uri;
import android.util.Pair;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.gfi;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PersonPetGroupAlbum.kt */
@SourceDebugExtension({"SMAP\nPersonPetGroupAlbum.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonPetGroupAlbum.kt\ncom/oplus/gallery/business_lib/model/data/personpetgroup/set/PersonPetGroupAlbum\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,305:1\n1#2:306\n1855#3,2:307\n*S KotlinDebug\n*F\n+ 1 PersonPetGroupAlbum.kt\ncom/oplus/gallery/business_lib/model/data/personpetgroup/set/PersonPetGroupAlbum\n*L\n173#1:307,2\n*E\n"})
/* loaded from: classes8.dex */
public final class n0f extends shc {
    public static final Uri[] F = {jt8.b, Uri.parse("content://com.oplus.gallery.database.provider.gallery/person_pet_group"), j45.c};
    public final String A;
    public String B;
    public final long C;
    public boolean D;
    public String E;
    public final String y;
    public final String z;

    /* compiled from: PersonPetGroupAlbum.kt */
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
            return "getCoverItems,  Fail to get cover. " + this.$it;
        }
    }

    /* compiled from: PersonPetGroupAlbum.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "querySubMediaItemTypeCount,  Fail to query. " + this.$it;
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public n0f(com.oplus.aiunit.vision.fue r5) {
        /*
            r4 = this;
            java.lang.String r0 = "path"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            android.content.Context r0 = com.oplus.aiunit.vision.zt4.f13129a
            if (r0 == 0) goto L_0x000b
            goto L_0x0011
        L_0x000b:
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        L_0x0011:
            r4.<init>(r0)
            java.lang.String r0 = ""
            r4.y = r0
            r4.z = r0
            r4.A = r0
            r4.E = r0
            java.lang.String r0 = r5.b
            java.lang.String r1 = "getSuffix(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            long r0 = java.lang.Long.parseLong(r0)
            r4.C = r0
            r5.j(r4)
            r4.b = r5
            android.net.Uri[] r5 = com.oplus.aiunit.vision.n0f.F
            r4.Z(r5)
            com.oplus.aiunit.vision.u1f r5 = com.oplus.aiunit.vision.u1f.f10616a
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r2 = "person_pet_group"
            java.lang.String r2 = com.oplus.aiunit.vision.m65.m(r2)
            r5.append(r2)
            java.lang.String r2 = " AND is_recycled = 0  AND is_disband = 0  AND media_id > 0 "
            r5.append(r2)
            java.lang.String r5 = r5.toString()
            java.lang.String r2 = "merge_group_id = "
            java.lang.String r2 = com.oplus.aiunit.vision.aw.a(r2, r0)
            r4.y = r2
            java.lang.String r2 = "merge_group_id >= "
            java.lang.String r3 = " AND merge_group_id <= "
            java.lang.StringBuilder r2 = com.oplus.aiunit.vision.gq.a(r2, r0, r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r4.z = r0
            java.lang.String r1 = " AND "
            java.lang.String r5 = com.oplus.aiunit.vision.fq.a(r5, r1, r0)
            r4.A = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.n0f.<init>(com.oplus.aiunit.vision.fue):void");
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final List<qlc> D(int i, int i2) {
        return G0(i, i2, true);
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String E() {
        String str = this.B;
        boolean z = false;
        String str2 = "";
        if (str == null) {
            long j = this.C;
            u1f u1f = u1f.f10616a;
            try {
                Result.Companion companion = Result.Companion;
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 46;
                aVar.f = new String[]{"merge_group_name"};
                aVar.g = "merge_group_id = " + j;
                aVar.m = new bel("merge_group_name");
                Object a2 = new ebi(aVar).a();
                Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
                str = (String) a2;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Throwable c = vp1.c(th);
                if (c != null) {
                    kg8.s("PersonPetGroupDataHelper", 3, null, new w1f(c), 4);
                }
                str = str2;
            }
            this.B = str;
        }
        if (str.length() == 0) {
            z = true;
        }
        if (!z) {
            return str;
        }
        String str3 = this.E;
        if (str3 != null) {
            str2 = str3;
        }
        return str2;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:70:0x01a1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x01c7  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.ArrayList G0(int r20, int r21, boolean r22) {
        /*
        // Method dump skipped, instructions count: 466
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.n0f.G0(int, int, boolean):java.util.ArrayList");
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final List<fue> I(int i, int i2) {
        fue fue;
        String b2 = m65.b(this.y, R());
        Intrinsics.checkNotNullParameter(this, "mediaSet");
        String[] strArr = fo7.c;
        Intrinsics.checkNotNull(b2);
        Cursor g = u1f.g(i, i2, b2, u1f.c(r0(), false), false, strArr);
        ArrayList arrayList = new ArrayList();
        if (g == null) {
            kg8.o("FaceItemPathConvert", "convert cursor is null!", null);
        } else if (g.getCount() <= 0) {
            kg8.K("FaceItemPathConvert", "convert cursor is empty!", null);
        } else {
            while (g.moveToNext()) {
                int i3 = g.getInt(1);
                int i4 = g.getInt(2);
                if (i3 == 1) {
                    fue = uvb.q0.c(i4);
                } else {
                    fue = lxb.n0.c(i4);
                }
                Intrinsics.checkNotNull(fue);
                arrayList.add(fue);
            }
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final List<qlc> M(int i, int i2) {
        return G0(i, i2, false);
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "PersonPetGroupAlbum";
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final boolean V() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final void e0(String str) {
        if (!Intrinsics.areEqual(str, this.B)) {
            this.E = this.B;
        }
        if (str == null) {
            str = "";
        }
        this.B = str;
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc, com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final long h() {
        return super.h() | 268435456;
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final List<qlc> s() {
        Object obj;
        Unit unit;
        fue fue;
        qlc qlc;
        CopyOnWriteArrayList copyOnWriteArrayList = this.e;
        Intrinsics.checkNotNullExpressionValue(copyOnWriteArrayList, "mCoverItems");
        if (!copyOnWriteArrayList.isEmpty()) {
            Intrinsics.checkNotNullExpressionValue(copyOnWriteArrayList, "mCoverItems");
            return CollectionsKt.toMutableList((Collection) copyOnWriteArrayList);
        }
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 45;
            aVar.f = f2f.z0;
            aVar.g = this.z;
            aVar.k = " CASE  WHEN is_chosen = 1  THEN 2 ELSE is_default_cover END DESC ,score DESC  LIMIT 1";
            aVar.m = new e93();
            Cursor cursor = (Cursor) new ebi(aVar).a();
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                if (cursor3.moveToNext()) {
                    int columnIndex = cursor3.getColumnIndex("_id");
                    int columnIndex2 = cursor3.getColumnIndex("media_type");
                    int i = cursor3.getInt(columnIndex);
                    if (cursor3.getInt(columnIndex2) == 3) {
                        fue = w1l.e.c(i);
                    } else {
                        fue = w1l.d.c(i);
                    }
                    Intrinsics.checkNotNull(fue);
                    MediaObject g = j45.g(fue);
                    if (g instanceof qlc) {
                        qlc = (qlc) g;
                    } else {
                        qlc = null;
                    }
                    if (qlc instanceof f2f) {
                        ((f2f) qlc).i0(cursor3);
                    }
                    copyOnWriteArrayList.add(qlc);
                    Intrinsics.checkNotNullExpressionValue(copyOnWriteArrayList, "mCoverItems");
                    List<qlc> mutableList = CollectionsKt.toMutableList((Collection) copyOnWriteArrayList);
                    CloseableKt.closeFinally(cursor2, null);
                    return mutableList;
                }
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor2, null);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r7 = Result.m102exceptionOrNullimpl(obj);
        if (r7 != null) {
            kg8.s("PersonPetGroupAlbum", 3, null, new a(r7), 4);
        }
        return new ArrayList();
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String u(boolean z) {
        String y = m65.y(false);
        Intrinsics.checkNotNullExpressionValue(y, "getOrderClauseDateTaken(...)");
        return y;
    }

    @Override // com.oplus.aiunit.vision.shc
    public final void x0() {
        this.B = null;
    }

    @Override // com.oplus.aiunit.vision.shc
    public final int[] z0() {
        try {
            Result.Companion companion = Result.Companion;
            if (((HashMap) j0()).isEmpty()) {
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 46;
                aVar.f = new String[]{"num_all_faces", "num_image_faces", "num_video_faces"};
                aVar.g = this.y;
                aVar.m = new hn7();
                Object a2 = new ebi(aVar).a();
                Intrinsics.checkNotNull(a2);
                return (int[]) a2;
            }
            gfi.a aVar2 = new gfi.a();
            aVar2.f6623a = 0;
            aVar2.b = 20;
            aVar2.f = " SELECT media_type,count(*) FROM (" + m65.s("local_media.media_type", new Pair("person_pet_group", "local_media"), new Pair("_data", "_data"), m65.b(this.A, R()), "local_media._data") + ')';
            aVar2.g = null;
            aVar2.h = new iw4();
            Object a3 = new gfi(aVar2).a();
            Intrinsics.checkNotNull(a3);
            return (int[]) a3;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                kg8.s("PersonPetGroupAlbum", 3, null, new b(c), 4);
            }
            return new int[]{0, 0, 0};
        }
    }
}
