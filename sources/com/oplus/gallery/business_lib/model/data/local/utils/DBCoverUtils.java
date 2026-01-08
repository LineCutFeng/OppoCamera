package com.oplus.gallery.business_lib.model.data.local.utils;

import android.database.Cursor;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.m65;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qwb;
import com.oplus.aiunit.vision.t1l;
import com.oplus.aiunit.vision.vv7;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DBCoverUtils.kt */
@SourceDebugExtension({"SMAP\nDBCoverUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBCoverUtils.kt\ncom/oplus/gallery/business_lib/model/data/local/utils/DBCoverUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,259:1\n1#2:260\n37#3,2:261\n37#3,2:265\n1855#4,2:263\n1855#4,2:267\n*S KotlinDebug\n*F\n+ 1 DBCoverUtils.kt\ncom/oplus/gallery/business_lib/model/data/local/utils/DBCoverUtils\n*L\n246#1:261,2\n252#1:265,2\n248#1:263,2\n252#1:267,2\n*E\n"})
/* loaded from: classes8.dex */
public final class DBCoverUtils {

    /* compiled from: DBCoverUtils.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $idIndex;
        final /* synthetic */ int $mediaTypeIndex;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, int i2) {
            super(0);
            this.$idIndex = i;
            this.$mediaTypeIndex = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "buildMediaItem, idIndex = " + this.$idIndex + ",mediaTypeIndex = " + this.$mediaTypeIndex;
        }
    }

    /* compiled from: DBCoverUtils.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[queryCoverMediaItemFromLocal] coverFilePath is empty!";
        }
    }

    @JvmStatic
    public static final qlc a(Cursor cursor) {
        fue fue;
        Intrinsics.checkNotNullParameter(cursor, "coverCursor");
        int columnIndex = cursor.getColumnIndex("_id");
        int columnIndex2 = cursor.getColumnIndex("media_type");
        if (columnIndex < 0 || columnIndex2 < 0) {
            kg8.q("CoverUtils", null, new a(columnIndex, columnIndex2));
            return null;
        }
        int i = cursor.getInt(columnIndex);
        if (cursor.getInt(columnIndex2) == 3) {
            fue = t1l.N1.c(i);
        } else {
            fue = t1l.M1.c(i);
        }
        Intrinsics.checkNotNull(fue);
        MediaObject g = j45.g(fue);
        Intrinsics.checkNotNull(g, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.base.item.MediaItem");
        qlc qlc = (qlc) g;
        qwb.j0(fue, cursor);
        return qlc;
    }

    /* JADX WARNING: Removed duplicated region for block: B:36:0x00af  */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final kotlin.Pair<java.lang.Integer, com.oplus.gallery.foundation.database.album.entry.CoverItem> b(int r8) {
        /*
            java.lang.String r0 = "item_sort_type"
            java.lang.String r1 = "cover_info"
            r2 = 0
            r3 = -1
            kotlin.Result$Companion r4 = kotlin.Result.Companion     // Catch: all -> 0x009d
            com.oplus.aiunit.vision.ebi$a r4 = new com.oplus.aiunit.vision.ebi$a     // Catch: all -> 0x009d
            r4.<init>()     // Catch: all -> 0x009d
            r5 = 4
            r4.f6623a = r5     // Catch: all -> 0x009d
            r5 = 1
            r4.b = r5     // Catch: all -> 0x009d
            r6 = 2
            java.lang.String[] r6 = new java.lang.String[r6]     // Catch: all -> 0x009d
            r7 = 0
            r6[r7] = r1     // Catch: all -> 0x009d
            r6[r5] = r0     // Catch: all -> 0x009d
            r4.f = r6     // Catch: all -> 0x009d
            java.lang.String r6 = "album_id = ? "
            r4.g = r6     // Catch: all -> 0x009d
            java.lang.String[] r6 = new java.lang.String[r5]     // Catch: all -> 0x009d
            java.lang.String r8 = java.lang.String.valueOf(r8)     // Catch: all -> 0x009d
            r6[r7] = r8     // Catch: all -> 0x009d
            r4.h = r6     // Catch: all -> 0x009d
            com.oplus.aiunit.vision.e93 r8 = new com.oplus.aiunit.vision.e93     // Catch: all -> 0x009d
            r8.<init>()     // Catch: all -> 0x009d
            r4.m = r8     // Catch: all -> 0x009d
            com.oplus.aiunit.vision.ebi r8 = r4.b()     // Catch: all -> 0x009d
            java.lang.Object r8 = r8.a()     // Catch: all -> 0x009d
            android.database.Cursor r8 = (android.database.Cursor) r8     // Catch: all -> 0x009d
            if (r8 == 0) goto L_0x0094
            java.io.Closeable r8 = (java.io.Closeable) r8     // Catch: all -> 0x009d
            r4 = r8
            android.database.Cursor r4 = (android.database.Cursor) r4     // Catch: all -> 0x008d
            boolean r6 = r4.moveToNext()     // Catch: all -> 0x008d
            if (r6 == 0) goto L_0x005e
            int r0 = r4.getColumnIndex(r0)     // Catch: all -> 0x008d
            int r1 = r4.getColumnIndex(r1)     // Catch: all -> 0x008d
            int r0 = r4.getInt(r0)     // Catch: all -> 0x008d
            java.lang.String r1 = r4.getString(r1)     // Catch: all -> 0x005b
            r3 = r0
            goto L_0x005f
        L_0x005b:
            r1 = move-exception
            r3 = r0
            goto L_0x008e
        L_0x005e:
            r1 = r2
        L_0x005f:
            com.oplus.gallery.business_lib.model.data.local.utils.DBCoverUtils$queryAlbumOrderAndCoverFromCache$1$1$1 r0 = new com.oplus.gallery.business_lib.model.data.local.utils.DBCoverUtils$queryAlbumOrderAndCoverFromCache$1$1$1     // Catch: all -> 0x008d
            r0.<init>()     // Catch: all -> 0x008d
            java.lang.reflect.Type r0 = r0.getType()     // Catch: all -> 0x008d
            java.lang.Object r0 = com.oplus.aiunit.vision.ydb.d(r1, r0)     // Catch: all -> 0x008d
            java.util.List r0 = (java.util.List) r0     // Catch: all -> 0x008d
            if (r0 == 0) goto L_0x0086
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1     // Catch: all -> 0x008d
            boolean r1 = r1.isEmpty()     // Catch: all -> 0x008d
            r1 = r1 ^ r5
            if (r1 == 0) goto L_0x007f
            java.lang.Object r0 = r0.get(r7)     // Catch: all -> 0x008d
            goto L_0x0080
        L_0x007f:
            r0 = r2
        L_0x0080:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0083
            goto L_0x0088
        L_0x0083:
            r1 = move-exception
            r2 = r0
            goto L_0x008e
        L_0x0086:
            r0 = r2
            r1 = r0
        L_0x0088:
            kotlin.io.CloseableKt.closeFinally(r8, r2)     // Catch: all -> 0x009a
            r2 = r1
            goto L_0x0095
        L_0x008d:
            r1 = move-exception
        L_0x008e:
            throw r1     // Catch: all -> 0x008f
        L_0x008f:
            r0 = move-exception
            kotlin.io.CloseableKt.closeFinally(r8, r1)     // Catch: all -> 0x009d
            throw r0     // Catch: all -> 0x009d
        L_0x0094:
            r0 = r2
        L_0x0095:
            java.lang.Object r8 = kotlin.Result.m99constructorimpl(r2)     // Catch: all -> 0x009a
            goto L_0x00a9
        L_0x009a:
            r8 = move-exception
            r2 = r0
            goto L_0x009e
        L_0x009d:
            r8 = move-exception
        L_0x009e:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r8 = kotlin.ResultKt.createFailure(r8)
            java.lang.Object r8 = kotlin.Result.m99constructorimpl(r8)
            r0 = r2
        L_0x00a9:
            java.lang.Throwable r8 = kotlin.Result.m102exceptionOrNullimpl(r8)
            if (r8 == 0) goto L_0x00b7
            java.lang.String r1 = "CoverUtils"
            java.lang.String r2 = "queryCoverItemFromCache, error = "
            com.oplus.aiunit.vision.kg8.o(r1, r2, r8)
        L_0x00b7:
            kotlin.Pair r8 = new kotlin.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            r8.<init>(r1, r0)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.model.data.local.utils.DBCoverUtils.b(int):kotlin.Pair");
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:36:? */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.aiunit.vision.qlc] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0086  */
    /* JADX WARNING: Unknown variable types count: 1 */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.oplus.aiunit.vision.qlc c(java.lang.String r4) {
        /*
            r0 = 0
            if (r4 == 0) goto L_0x000c
            int r1 = r4.length()
            if (r1 != 0) goto L_0x000a
            goto L_0x000c
        L_0x000a:
            r1 = r0
            goto L_0x000d
        L_0x000c:
            r1 = 1
        L_0x000d:
            java.lang.String r2 = "CoverUtils"
            r3 = 0
            if (r1 == 0) goto L_0x0019
            r4 = 3
            com.oplus.gallery.business_lib.model.data.local.utils.DBCoverUtils$b r0 = com.oplus.gallery.business_lib.model.data.local.utils.DBCoverUtils.b.INSTANCE
            com.oplus.aiunit.vision.kg8.H(r2, r4, r0)
            return r3
        L_0x0019:
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: all -> 0x0074
            com.oplus.aiunit.vision.ebi$a r1 = new com.oplus.aiunit.vision.ebi$a     // Catch: all -> 0x0074
            r1.<init>()     // Catch: all -> 0x0074
            r1.f6623a = r0     // Catch: all -> 0x0074
            r1.b = r0     // Catch: all -> 0x0074
            java.lang.String[] r0 = com.oplus.aiunit.vision.qwb.h0()     // Catch: all -> 0x0074
            r1.f = r0     // Catch: all -> 0x0074
            java.lang.String r0 = "_data = ? "
            r1.g = r0     // Catch: all -> 0x0074
            java.lang.String[] r4 = new java.lang.String[]{r4}     // Catch: all -> 0x0074
            r1.h = r4     // Catch: all -> 0x0074
            com.oplus.aiunit.vision.e93 r4 = new com.oplus.aiunit.vision.e93     // Catch: all -> 0x0074
            r4.<init>()     // Catch: all -> 0x0074
            r1.m = r4     // Catch: all -> 0x0074
            com.oplus.aiunit.vision.ebi r4 = r1.b()     // Catch: all -> 0x0074
            java.lang.Object r4 = r4.a()     // Catch: all -> 0x0074
            android.database.Cursor r4 = (android.database.Cursor) r4     // Catch: all -> 0x0074
            if (r4 == 0) goto L_0x006b
            java.io.Closeable r4 = (java.io.Closeable) r4     // Catch: all -> 0x0074
            r0 = r4
            android.database.Cursor r0 = (android.database.Cursor) r0     // Catch: all -> 0x0064
            boolean r1 = r0.moveToNext()     // Catch: all -> 0x0064
            if (r1 == 0) goto L_0x0057
            com.oplus.aiunit.vision.qlc r0 = a(r0)     // Catch: all -> 0x0064
            goto L_0x0058
        L_0x0057:
            r0 = r3
        L_0x0058:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0060
            kotlin.io.CloseableKt.closeFinally(r4, r3)     // Catch: all -> 0x0071
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0071
            goto L_0x006c
        L_0x0060:
            r1 = move-exception
            r3 = r0
            r0 = r1
            goto L_0x0065
        L_0x0064:
            r0 = move-exception
        L_0x0065:
            throw r0     // Catch: all -> 0x0066
        L_0x0066:
            r1 = move-exception
            kotlin.io.CloseableKt.closeFinally(r4, r0)     // Catch: all -> 0x0074
            throw r1     // Catch: all -> 0x0074
        L_0x006b:
            r0 = r3
        L_0x006c:
            java.lang.Object r4 = kotlin.Result.m99constructorimpl(r3)     // Catch: all -> 0x0071
            goto L_0x0080
        L_0x0071:
            r4 = move-exception
            r3 = r0
            goto L_0x0075
        L_0x0074:
            r4 = move-exception
        L_0x0075:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)
            java.lang.Object r4 = kotlin.Result.m99constructorimpl(r4)
            r0 = r3
        L_0x0080:
            java.lang.Throwable r4 = kotlin.Result.m102exceptionOrNullimpl(r4)
            if (r4 == 0) goto L_0x008c
            java.lang.String r1 = "queryCoverMediaItemFromLocal, error = "
            com.oplus.aiunit.vision.kg8.o(r2, r1, r4)
        L_0x008c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.model.data.local.utils.DBCoverUtils.c(java.lang.String):com.oplus.aiunit.vision.qlc");
    }

    @JvmStatic
    public static final void d(ArrayList arrayList) {
        Object obj;
        Unit unit;
        Intrinsics.checkNotNullParameter(arrayList, "coverFilePaths");
        if (!arrayList.isEmpty()) {
            try {
                Result.Companion companion = Result.Companion;
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 0;
                aVar.f = new String[]{"_data"};
                aVar.g = m65.G(arrayList.size(), "_data");
                aVar.h = (String[]) arrayList.toArray(new String[0]);
                aVar.m = new vv7();
                Object a2 = new ebi(aVar).a();
                Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
                for (String str : (Iterable) a2) {
                    arrayList.remove(str);
                }
                List<String> p = e01.f().p((String[]) arrayList.toArray(new String[0]));
                if (p != null) {
                    for (String str2 : p) {
                        arrayList.remove(str2);
                    }
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                obj = Result.m99constructorimpl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r4 = Result.m102exceptionOrNullimpl(obj);
            if (r4 != null) {
                kg8.o("CoverUtils", "queryCoverMediaItemFromLocal, error = ", r4);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:37:0x0077 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0078 A[Catch: all -> 0x00ea, TryCatch #1 {all -> 0x00ea, blocks: (B:10:0x001f, B:15:0x0027, B:18:0x002c, B:19:0x0032, B:21:0x0041, B:26:0x0052, B:28:0x005e, B:33:0x0069, B:38:0x0078, B:43:0x009d, B:44:0x00ad, B:48:0x00c1), top: B:62:0x001f }] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00fd  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0106  */
    /* JADX WARNING: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean e(java.util.List<com.oplus.gallery.foundation.database.album.entry.CoverItem> r10, int r11, boolean r12, java.lang.String r13, boolean r14, boolean r15) {
        /*
        // Method dump skipped, instructions count: 264
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.model.data.local.utils.DBCoverUtils.e(java.util.List, int, boolean, java.lang.String, boolean, boolean):boolean");
    }
}
