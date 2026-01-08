package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.xbd;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MultiModalScanProviderHelper.kt */
@SourceDebugExtension({"SMAP\nMultiModalScanProviderHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiModalScanProviderHelper.kt\ncom/oplus/gallery/framework/abilities/search/multimodal/MultiModalScanProviderHelper\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,275:1\n37#2,2:276\n*S KotlinDebug\n*F\n+ 1 MultiModalScanProviderHelper.kt\ncom/oplus/gallery/framework/abilities/search/multimodal/MultiModalScanProviderHelper\n*L\n90#1:276,2\n*E\n"})
/* loaded from: classes9.dex */
public final class lcd {

    /* renamed from: a  reason: collision with root package name */
    public static final lcd f6707a = new lcd();
    public static final String[] b = {"_id", GalleryOpenProvider.COLUMN_MEDIA_ID, "local_media_table_id", "_data", "media_type", "invalid", "is_recycled", "version", "scan_state", "datetaken"};

    public static ArrayList a() {
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 34;
        aVar.f = b;
        aVar.m = new e93();
        ebi ebi = new ebi(aVar);
        ArrayList arrayList = new ArrayList();
        Cursor cursor = (Cursor) j35.b.c(ebi);
        if (cursor != null) {
            Cursor cursor2 = cursor;
            try {
                Cursor cursor3 = cursor2;
                th = null;
                Result.Companion companion = Result.Companion;
                if (cursor.getCount() == 0) {
                    return arrayList;
                }
                Object r2 = Result.m99constructorimpl(Boolean.valueOf(arrayList.addAll(xbd.a.a(cursor))));
                Throwable r5 = Result.m102exceptionOrNullimpl(r2);
                if (r5 != null) {
                    kg8.o("MultiModalScanProviderHelper", "getAllMultiModalScanData, throwable = " + r5.getMessage(), th);
                }
                Result.m98boximpl(r2);
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return arrayList;
    }
}
