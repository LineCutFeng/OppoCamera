package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.jtd;
import com.oplus.aiunit.vision.tg2;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OcrEmbeddingScanProviderHelper.kt */
@SourceDebugExtension({"SMAP\nOcrEmbeddingScanProviderHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OcrEmbeddingScanProviderHelper.kt\ncom/oplus/gallery/framework/abilities/search/ocrembedding/OcrEmbeddingScanProviderHelper\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,348:1\n37#2,2:349\n*S KotlinDebug\n*F\n+ 1 OcrEmbeddingScanProviderHelper.kt\ncom/oplus/gallery/framework/abilities/search/ocrembedding/OcrEmbeddingScanProviderHelper\n*L\n88#1:349,2\n*E\n"})
/* loaded from: classes9.dex */
public final class qtd {

    /* renamed from: a  reason: collision with root package name */
    public static final qtd f9158a = new qtd();
    public static final String[] b = {"_id", GalleryOpenProvider.COLUMN_MEDIA_ID, "local_media_table_id", "_data", "media_type", "invalid", "is_recycled", "version", "scan_state", "datetaken"};
    public static final String[] c = {"_data", "content"};

    public static jtd a(String str, String[] strArr) {
        Object obj;
        Unit unit;
        Intrinsics.checkNotNullParameter("media_id = ?", "where");
        Intrinsics.checkNotNullParameter(strArr, "whereArgs");
        Intrinsics.checkNotNullParameter(str, "path");
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            aVar.f = bua.c();
            aVar.g = "media_id = ?";
            aVar.h = strArr;
            aVar.m = new e93();
            Cursor cursor = (Cursor) new ebi(aVar).a();
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                if (cursor3.getCount() == 0) {
                    CloseableKt.closeFinally(cursor2, null);
                    return null;
                }
                ArrayList<bua> b2 = bua.b(cursor3);
                Intrinsics.checkNotNullExpressionValue(b2, "buildImageInfoListFromLocalMedia(...)");
                bua bua = (bua) CollectionsKt.first((List<? extends Object>) b2);
                if (Intrinsics.areEqual(str, bua.f)) {
                    jtd jtd = new jtd();
                    jtd.f2950a = bua.f2950a;
                    jtd.b = bua.b;
                    jtd.c = bua.c;
                    jtd.d = bua.d;
                    jtd.e = bua.e;
                    jtd.f = bua.f;
                    jtd.g = bua.g;
                    jtd.h = bua.h;
                    jtd.i = bua.i;
                    jtd.j = bua.j;
                    jtd.k = bua.k;
                    jtd.l = bua.l;
                    jtd.m = bua.m;
                    CloseableKt.closeFinally(cursor2, null);
                    return jtd;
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
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            kg8.l("OcrEmbeddingScanProviderHelper", 3, "getBaseOcrEmbeddingInfoFromDB, failed", r4);
        }
        return null;
    }

    public static jtd b(String[] strArr) {
        Object obj;
        Cursor cursor;
        Intrinsics.checkNotNullParameter("media_id = ?", "where");
        Intrinsics.checkNotNullParameter(strArr, "whereArgs");
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 39;
            aVar.f = b;
            aVar.g = "media_id = ?";
            aVar.h = strArr;
            aVar.m = new e93();
            cursor = (Cursor) new ebi(aVar).a();
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (cursor != null) {
            Intrinsics.checkNotNull(cursor);
            Cursor cursor2 = cursor;
            Cursor cursor3 = cursor2;
            if (cursor3.getCount() == 0) {
                CloseableKt.closeFinally(cursor2, null);
                return null;
            }
            jtd jtd = (jtd) CollectionsKt.first((List<? extends Object>) jtd.a.a(cursor3));
            CloseableKt.closeFinally(cursor2, null);
            return jtd;
        }
        obj = Result.m99constructorimpl(null);
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            kg8.l("OcrEmbeddingScanProviderHelper", 3, "getOcrEmbeddingInfoFromDB, failed", r4);
        }
        return null;
    }

    public static void c(String str, List list) {
        Intrinsics.checkNotNullParameter(str, "version");
        if (list != null && !list.isEmpty()) {
            tg2.a aVar = new tg2.a();
            aVar.f6623a = 0;
            aVar.b = 39;
            aVar.f = new s7a(list, str) { // from class: com.oplus.aiunit.vision.ktd

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ List f6464a;
                public final /* synthetic */ String b;

                {
                    this.f6464a = r1;
                    this.b = r2;
                }

                @Override // com.oplus.aiunit.vision.s7a
                public final Object convert(Object obj) {
                    Void r9 = (Void) obj;
                    String str2 = this.b;
                    ArrayList b2 = vk4.b(str2, "$version");
                    List list2 = this.f6464a;
                    int size = list2.size();
                    for (int i = 0; i < size; i++) {
                        cq1 cq1 = (cq1) list2.get(i);
                        if (cq1.m != 0) {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put(GalleryOpenProvider.COLUMN_MEDIA_ID, Long.valueOf(cq1.b));
                            contentValues.put("local_media_table_id", Long.valueOf(cq1.f2950a));
                            contentValues.put("_data", cq1.f);
                            contentValues.put("media_type", Integer.valueOf(cq1.c));
                            contentValues.put("invalid", Boolean.valueOf(cq1.g));
                            contentValues.put("is_recycled", Boolean.valueOf(cq1.h));
                            contentValues.put("version", str2);
                            contentValues.put("scan_state", Integer.valueOf(cq1.m));
                            contentValues.put("datetaken", Long.valueOf(cq1.e));
                            b2.add(contentValues);
                        }
                    }
                    return (ContentValues[]) b2.toArray(new ContentValues[0]);
                }
            };
            new tg2(aVar).a();
        }
    }

    public static void d(String str, List list) {
        if (!(list == null || list.isEmpty())) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                cq1 cq1 = (cq1) list.get(i);
                if (cq1.m != 0) {
                    h6n.a aVar = new h6n.a();
                    aVar.f6623a = 0;
                    aVar.b = 39;
                    aVar.g = "local_media_table_id = ? ";
                    aVar.h = new String[]{String.valueOf(cq1.f2950a)};
                    aVar.f = new s7a(cq1, str) { // from class: com.oplus.aiunit.vision.ltd

                        /* renamed from: a  reason: collision with root package name */
                        public final /* synthetic */ String f6913a;
                        public final /* synthetic */ cq1 b;

                        {
                            this.f6913a = r2;
                            this.b = r1;
                        }

                        @Override // com.oplus.aiunit.vision.s7a
                        public final Object convert(Object obj) {
                            boolean z;
                            Void r5 = (Void) obj;
                            cq1 cq12 = this.b;
                            Intrinsics.checkNotNullParameter(cq12, "$curImageInfo");
                            ContentValues contentValues = new ContentValues();
                            String str2 = this.f6913a;
                            boolean z2 = false;
                            if (str2 != null) {
                                if (str2.length() == 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (!z) {
                                    z2 = true;
                                }
                            }
                            if (z2) {
                                contentValues.put("version", str2);
                            }
                            contentValues.put("scan_state", Integer.valueOf(cq12.m));
                            return contentValues;
                        }
                    };
                    new h6n(aVar).a();
                }
            }
        }
    }
}
