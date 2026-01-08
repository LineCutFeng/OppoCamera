package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.x2b;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Typography;

/* compiled from: RestrictWatermarkMasterSeriesDataHelper.kt */
@SourceDebugExtension({"SMAP\nRestrictWatermarkMasterSeriesDataHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RestrictWatermarkMasterSeriesDataHelper.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/dbhelper/RestrictWatermarkMasterSeriesDataHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,247:1\n1#2:248\n*E\n"})
/* loaded from: classes9.dex */
public final class k2j {

    /* renamed from: a  reason: collision with root package name */
    public static final k2j f6135a = new k2j();

    /* compiled from: RestrictWatermarkMasterSeriesDataHelper.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[queryEntity] failed! error: " + this.$it;
        }
    }

    public static ContentValues a(l3j l3j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("series_id", l3j.f6604a);
        contentValues.put("series_name", l3j.b);
        contentValues.put("support_regions", l3j.c);
        contentValues.put("publish_time", l3j.d);
        contentValues.put("offline_time", l3j.e);
        contentValues.put("type_button_id", l3j.f);
        contentValues.put("guide_pop_id", l3j.g);
        contentValues.put("corner_icon_id", l3j.h);
        contentValues.put("greeting_id", l3j.i);
        contentValues.put("style_ids", l3j.j);
        contentValues.put("res_all_download", Integer.valueOf(l3j.k));
        return contentValues;
    }

    public static l3j b(String str) {
        Intrinsics.checkNotNullParameter(str, "seriesId");
        return (l3j) CollectionsKt.firstOrNull((List<? extends Object>) d("series_id = ? ", new String[]{str}));
    }

    public static void c(l3j l3j) {
        Intrinsics.checkNotNullParameter(l3j, Downloads.Impl.COLUMN_APP_DATA);
        if (l3j.f6604a != null) {
            x2b.a aVar = new x2b.a();
            aVar.f6623a = 5;
            aVar.b = 1;
            aVar.f = new er8(l3j, 1);
            q15.c(aVar);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0022  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0048 A[Catch: all -> 0x0145, TRY_LEAVE, TryCatch #2 {all -> 0x0145, blocks: (B:3:0x0006, B:5:0x0016, B:12:0x0024, B:20:0x0030, B:21:0x0034, B:23:0x0048, B:30:0x012f, B:31:0x013c, B:32:0x0140, B:24:0x004e, B:25:0x009f, B:27:0x00a5), top: B:43:0x0006 }] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x013c A[Catch: all -> 0x0145, TryCatch #2 {all -> 0x0145, blocks: (B:3:0x0006, B:5:0x0016, B:12:0x0024, B:20:0x0030, B:21:0x0034, B:23:0x0048, B:30:0x012f, B:31:0x013c, B:32:0x0140, B:24:0x004e, B:25:0x009f, B:27:0x00a5), top: B:43:0x0006 }] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0156  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x016d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.List d(java.lang.String r36, java.lang.String[] r37) {
        /*
        // Method dump skipped, instructions count: 369
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.k2j.d(java.lang.String, java.lang.String[]):java.util.List");
    }

    public static void e(k2j k2j, l3j l3j) {
        k2j.getClass();
        h6n.a aVar = new h6n.a();
        aVar.f6623a = 5;
        aVar.b = 1;
        aVar.g = "series_id == \"" + l3j.f6604a + Typography.quote;
        aVar.f = new dr8(l3j, 1);
        Integer a2 = new h6n(aVar).a();
        Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
        a2.intValue();
    }
}
