package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.util.Pair;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.gfi;
import com.oplus.gallery.business_lib.model.data.pet.RelationShipType;
import com.oplus.gallery.framework.datatmp.R$string;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PetDataHelper.kt */
/* loaded from: classes8.dex */
public final class a4f {

    /* compiled from: PetDataHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f1782a;
        public final long b;
        public final fue c;
        public h4f d = null;

        public a(int i, long j, fue fue) {
            Intrinsics.checkNotNullParameter(fue, "path");
            this.f1782a = i;
            this.b = j;
            this.c = fue;
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f1782a == (aVar = (a) obj).f1782a && this.b == aVar.b && Intrinsics.areEqual(this.c, aVar.c) && Intrinsics.areEqual(this.d, aVar.d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int hashCode = (this.c.hashCode() + u8b.a(this.b, Integer.hashCode(this.f1782a) * 31, 31)) * 31;
            h4f h4f = this.d;
            if (h4f == null) {
                i = 0;
            } else {
                i = h4f.hashCode();
            }
            return hashCode + i;
        }

        public final String toString() {
            return "PetEntry(cursorPosition=" + this.f1782a + ", mediaId=" + this.b + ", path=" + this.c + ", item=" + this.d + ')';
        }
    }

    /* compiled from: PetDataHelper.kt */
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
            return "getGroupName,  Fail to get group name. " + this.$it;
        }
    }

    @JvmStatic
    public static final String a(boolean z, boolean z2) {
        String str;
        String str2 = " DESC ";
        if (z) {
            str = " ASC ";
        } else {
            str = str2;
        }
        if (z2) {
            if (!Intrinsics.areEqual(str, " ASC ")) {
                str2 = " ASC ";
            }
            str = str2;
        }
        return k03.b("pet_view.datetaken", str, ",local_id", str);
    }

    @JvmStatic
    public static final Pair<String, uni> b(long j) {
        Object obj;
        Unit unit;
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 44;
            aVar.f = new String[]{"group_name", "relation_type", "custom_relation"};
            aVar.g = "group_id = " + j + " AND role_type = 'pet'";
            aVar.m = new e93();
            Cursor cursor = (Cursor) new ebi(aVar).a();
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                if (cursor3.getCount() <= 0 || !cursor3.moveToNext()) {
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursor2, null);
                    unit = Unit.INSTANCE;
                } else {
                    int columnIndex = cursor3.getColumnIndex("group_name");
                    int columnIndex2 = cursor3.getColumnIndex("relation_type");
                    Pair<String, uni> pair = new Pair<>(cursor3.getString(columnIndex), new uni(cursor3.getString(cursor3.getColumnIndex("custom_relation")), cursor3.getInt(columnIndex2)));
                    CloseableKt.closeFinally(cursor2, null);
                    return pair;
                }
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
            kg8.s("PetDataHelper", 3, null, new b(r7), 4);
        }
        return null;
    }

    @JvmStatic
    public static final String c(int i, String str) {
        Integer num;
        String str2 = null;
        Context context = null;
        if (i == RelationShipType.NONE.ordinal()) {
            num = Integer.valueOf(R$string.none);
        } else if (i == RelationShipType.SELF.ordinal()) {
            num = Integer.valueOf(R$string.self);
        } else if (i == RelationShipType.DAD.ordinal()) {
            num = Integer.valueOf(R$string.dad);
        } else if (i == RelationShipType.MOM.ordinal()) {
            num = Integer.valueOf(R$string.mom);
        } else if (i == RelationShipType.MATE.ordinal()) {
            num = Integer.valueOf(R$string.mate);
        } else if (i == RelationShipType.SON.ordinal()) {
            num = Integer.valueOf(R$string.son);
        } else if (i == RelationShipType.DAUGHTER.ordinal()) {
            num = Integer.valueOf(R$string.daughter);
        } else if (i == RelationShipType.GRANDFATHER.ordinal()) {
            num = Integer.valueOf(R$string.grandfather);
        } else if (i == RelationShipType.GRANDMOTHER.ordinal()) {
            num = Integer.valueOf(R$string.grandmother);
        } else if (i == RelationShipType.MATERNAL_GRANDFATHER.ordinal()) {
            num = Integer.valueOf(R$string.maternal_grandfather);
        } else if (i == RelationShipType.MATERNAL_GRANDMOTHER.ordinal()) {
            num = Integer.valueOf(R$string.maternal_grandmother);
        } else if (i == RelationShipType.OLDER_SISTER.ordinal()) {
            num = Integer.valueOf(R$string.older_sister);
        } else if (i == RelationShipType.YOUNGER_SISTER.ordinal()) {
            num = Integer.valueOf(R$string.younger_sister);
        } else if (i == RelationShipType.OLDER_BROTHER.ordinal()) {
            num = Integer.valueOf(R$string.older_brother);
        } else if (i == RelationShipType.YOUNGER_BROTHER.ordinal()) {
            num = Integer.valueOf(R$string.younger_brother);
        } else if (i == RelationShipType.RELATIVES.ordinal()) {
            num = Integer.valueOf(R$string.relatives);
        } else if (i == RelationShipType.FRIEND.ordinal()) {
            num = Integer.valueOf(R$string.friend);
        } else if (i == RelationShipType.CLASSMATE.ordinal()) {
            num = Integer.valueOf(R$string.classmate);
        } else if (i == RelationShipType.COLLEAGUE.ordinal()) {
            num = Integer.valueOf(R$string.colleague);
        } else if (i == RelationShipType.PET.ordinal()) {
            num = Integer.valueOf(R$string.pet);
        } else if (i == RelationShipType.OTHER.ordinal()) {
            num = Integer.valueOf(R$string.other);
        } else {
            num = null;
        }
        if (num != null) {
            int intValue = num.intValue();
            Context context2 = zt4.f13129a;
            if (context2 != null) {
                context = context2;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            str2 = context.getResources().getString(intValue);
        }
        if (str2 == null) {
            return str;
        }
        return str2;
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(r9v0 int), (wrap: char : ?: SGET   com.oplus.dmp.sdk.search.bean.v2.FileHighlighter.PARAMS_DIVIDER char), (r10v0 int)] */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0039 A[Catch: all -> 0x00f9, TryCatch #2 {all -> 0x00f9, blocks: (B:3:0x0012, B:5:0x0029, B:13:0x0039, B:15:0x0044, B:18:0x004e, B:19:0x0054, B:20:0x005b, B:22:0x0076, B:24:0x008c, B:26:0x00a2, B:39:0x00e6, B:41:0x00f4, B:27:0x00a7, B:28:0x00aa, B:30:0x00b0, B:34:0x00c4, B:35:0x00cb, B:37:0x00d3, B:38:0x00e4), top: B:48:0x0012 }] */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0044 A[Catch: all -> 0x00f9, TryCatch #2 {all -> 0x00f9, blocks: (B:3:0x0012, B:5:0x0029, B:13:0x0039, B:15:0x0044, B:18:0x004e, B:19:0x0054, B:20:0x005b, B:22:0x0076, B:24:0x008c, B:26:0x00a2, B:39:0x00e6, B:41:0x00f4, B:27:0x00a7, B:28:0x00aa, B:30:0x00b0, B:34:0x00c4, B:35:0x00cb, B:37:0x00d3, B:38:0x00e4), top: B:48:0x0012 }] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0076 A[Catch: all -> 0x00f9, TryCatch #2 {all -> 0x00f9, blocks: (B:3:0x0012, B:5:0x0029, B:13:0x0039, B:15:0x0044, B:18:0x004e, B:19:0x0054, B:20:0x005b, B:22:0x0076, B:24:0x008c, B:26:0x00a2, B:39:0x00e6, B:41:0x00f4, B:27:0x00a7, B:28:0x00aa, B:30:0x00b0, B:34:0x00c4, B:35:0x00cb, B:37:0x00d3, B:38:0x00e4), top: B:48:0x0012 }] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x008b  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00a2 A[Catch: all -> 0x00f9, TRY_LEAVE, TryCatch #2 {all -> 0x00f9, blocks: (B:3:0x0012, B:5:0x0029, B:13:0x0039, B:15:0x0044, B:18:0x004e, B:19:0x0054, B:20:0x005b, B:22:0x0076, B:24:0x008c, B:26:0x00a2, B:39:0x00e6, B:41:0x00f4, B:27:0x00a7, B:28:0x00aa, B:30:0x00b0, B:34:0x00c4, B:35:0x00cb, B:37:0x00d3, B:38:0x00e4), top: B:48:0x0012 }] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00f3  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x010a  */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.util.LinkedHashMap d(java.lang.String r8, int r9, int r10, boolean r11, java.util.Set r12) {
        /*
        // Method dump skipped, instructions count: 278
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.a4f.d(java.lang.String, int, int, boolean, java.util.Set):java.util.LinkedHashMap");
    }

    @JvmStatic
    public static final Cursor e(int i, int i2, String str, String str2, boolean z, String[] strArr) {
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(strArr, "projection");
        Intrinsics.checkNotNullParameter(str, "where");
        Intrinsics.checkNotNullParameter(str2, "order");
        try {
            Result.Companion companion = Result.Companion;
            String sb = m65.P(null, strArr).toString();
            Intrinsics.checkNotNullExpressionValue(sb, "toString(...)");
            if (z) {
                i4 = -1;
                i3 = -1;
            } else {
                i4 = i;
                i3 = i2;
            }
            gfi.a aVar = new gfi.a();
            aVar.f6623a = 0;
            aVar.b = 20;
            aVar.f = m65.t(sb, new Pair("pet_view", "local_media"), new Pair(GalleryOpenProvider.COLUMN_MEDIA_ID, GalleryOpenProvider.COLUMN_MEDIA_ID), str, "pet_view.media_id", str2, i4, i3);
            aVar.g = null;
            aVar.h = new e93();
            return (Cursor) new gfi(aVar).a();
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                kg8.s("PetDataHelper", 3, null, new d4f(c), 4);
            }
            return null;
        }
    }
}
