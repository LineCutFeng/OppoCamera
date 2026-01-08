package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.h6n;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Typography;

/* compiled from: RestrictWatermarkMasterCornerMarkDataHelper.kt */
@SourceDebugExtension({"SMAP\nRestrictWatermarkMasterCornerMarkDataHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RestrictWatermarkMasterCornerMarkDataHelper.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/dbhelper/RestrictWatermarkMasterCornerMarkDataHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,167:1\n1#2:168\n*E\n"})
/* loaded from: classes9.dex */
public final class x1j {

    /* renamed from: a  reason: collision with root package name */
    public static final x1j f11936a = new x1j();

    /* compiled from: RestrictWatermarkMasterCornerMarkDataHelper.kt */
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

    public static ContentValues a(tzi tzi) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("corner_id", tzi.f10594a);
        contentValues.put("corner_url", tzi.b);
        contentValues.put("corner_filepath", tzi.c);
        contentValues.put("corner_md5", tzi.d);
        contentValues.put("need_show", Integer.valueOf(tzi.e));
        contentValues.put("version", tzi.f);
        return contentValues;
    }

    public static tzi b(String str) {
        Intrinsics.checkNotNullParameter(str, "cornerId");
        return (tzi) CollectionsKt.firstOrNull((List<? extends Object>) c("corner_id = ? ", new String[]{str}));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x002b, code lost:
        if (r7 != false) goto L_0x002d;
     */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0023  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0048 A[Catch: all -> 0x00d0, TRY_LEAVE, TryCatch #2 {all -> 0x00d0, blocks: (B:3:0x0006, B:5:0x0017, B:12:0x0025, B:19:0x0030, B:20:0x0034, B:22:0x0048, B:28:0x00ba, B:29:0x00c7, B:30:0x00cb, B:23:0x004e, B:24:0x007b, B:26:0x0081), top: B:41:0x0006 }] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00c7 A[Catch: all -> 0x00d0, TryCatch #2 {all -> 0x00d0, blocks: (B:3:0x0006, B:5:0x0017, B:12:0x0025, B:19:0x0030, B:20:0x0034, B:22:0x0048, B:28:0x00ba, B:29:0x00c7, B:30:0x00cb, B:23:0x004e, B:24:0x007b, B:26:0x0081), top: B:41:0x0006 }] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00e1  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00f8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.List c(java.lang.String r19, java.lang.String[] r20) {
        /*
        // Method dump skipped, instructions count: 252
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.x1j.c(java.lang.String, java.lang.String[]):java.util.List");
    }

    public static void d(x1j x1j, tzi tzi) {
        String str = "corner_id == \"" + tzi.f10594a + Typography.quote;
        x1j.getClass();
        Intrinsics.checkNotNullParameter(tzi, Downloads.Impl.COLUMN_APP_DATA);
        Intrinsics.checkNotNullParameter(str, "where");
        h6n.a aVar = new h6n.a();
        aVar.f6623a = 5;
        aVar.b = 7;
        aVar.g = str;
        aVar.f = new gjj(tzi, 2);
        Integer a2 = new h6n(aVar).a();
        Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
        a2.intValue();
    }
}
