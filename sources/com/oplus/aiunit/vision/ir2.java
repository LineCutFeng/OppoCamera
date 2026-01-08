package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.aiunit.vision.h6n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Typography;

/* compiled from: CShotScanner.kt */
@SourceDebugExtension({"SMAP\nCShotScanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CShotScanner.kt\ncom/oplus/gallery/framework/abilities/mediadbsync/sync/CShotScanner\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,339:1\n1#2:340\n1855#3,2:341\n*S KotlinDebug\n*F\n+ 1 CShotScanner.kt\ncom/oplus/gallery/framework/abilities/mediadbsync/sync/CShotScanner\n*L\n167#1:341,2\n*E\n"})
/* loaded from: classes9.dex */
public final class ir2 {
    public static final String[] e = {"image/jpeg", "image/heic", "image/x-adobe-dng"};
    public static final String f;
    public static final String g;

    /* renamed from: a  reason: collision with root package name */
    public final e48 f5608a = new e48();
    public final h28 b = new h28();
    public final List<Long> c = Collections.synchronizedList(new ArrayList());
    public final Lazy d = LazyKt.lazy(b.INSTANCE);

    /* compiled from: CShotScanner.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        public static final String a(a aVar, boolean z) {
            String[] strArr = ir2.e;
            StringBuilder sb = new StringBuilder("mime_type");
            if (z) {
                sb.append(" IN ");
            } else {
                sb.append(" NOT IN ");
            }
            sb.append("(");
            for (int i = 0; i < 3; i++) {
                String str = strArr[i];
                sb.append("\"" + str + Typography.quote);
                String[] strArr2 = ir2.e;
                if (i != 2) {
                    sb.append(",");
                }
            }
            return uyj.a(sb, ")", "toString(...)");
        }
    }

    /* compiled from: CShotScanner.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_quick_photo_public", false, 6));
        }
    }

    static {
        a aVar = new a();
        String str = "(media_type = 1) AND (" + a.a(aVar, true) + ")";
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        f = str;
        String str2 = "(media_type != 1) OR (" + a.a(aVar, false) + ")";
        Intrinsics.checkNotNullExpressionValue(str2, "toString(...)");
        g = str2;
    }

    public final String a() {
        int i;
        if (((Boolean) this.d.getValue()).booleanValue()) {
            i = 86400;
        } else {
            i = 35;
        }
        long currentTimeMillis = (System.currentTimeMillis() / ((long) 1000)) - ((long) i);
        kg8.e("CShotScanner", "getCShotsHavingOnePhotoQuery, date added before: " + currentTimeMillis, null);
        StringBuilder sb = new StringBuilder(" SELECT media_id,cshot_id,_id FROM local_media WHERE ");
        sb.append(f);
        sb.append(" AND (");
        sb.append(this.f5608a.f3534a + " OR " + this.b.f4891a);
        sb.append(") AND (cshot_id != 0 ) GROUP BY cshot_id HAVING count(*) < 2 AND ");
        Pattern pattern = m65.f7057a;
        sb.append(" MAX (date_added) < " + currentTimeMillis);
        sb.append(" LIMIT 50");
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    public final String b() {
        StringBuilder sb = new StringBuilder("(");
        String str = "(" + this.f5608a.b + " AND " + this.b.b + ")";
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        sb.append(str);
        sb.append(" OR (invalid NOT IN (0,4,5)) OR (");
        sb.append(g);
        sb.append(")) AND ((cshot_id != 0 ))");
        Pattern pattern = m65.f7057a;
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List, java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0116  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0119  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x013b A[ORIG_RETURN, RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c() {
        /*
        // Method dump skipped, instructions count: 316
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ir2.c():void");
    }

    public final void d() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            ContentValues contentValues = new ContentValues();
            contentValues.put("cshot_id", (Integer) 0);
            h6n.a aVar = new h6n.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            aVar.f = new ut4(contentValues);
            aVar.g = b();
            Integer a2 = new h6n(aVar).a();
            Intrinsics.checkNotNull(a2);
            if (a2.intValue() > 0) {
                kg8.K("CShotScanner", "updateForInvalidCShotId, updateCount: " + a2, null);
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r6 = Result.m102exceptionOrNullimpl(obj);
        if (r6 != null) {
            kg8.o("CShotScanner", "updateForInvalidCShotId, error: ", r6);
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(15:2|53|3|4|(17:9|(4:12|(3:56|14|59)(1:58)|57|10)|55|15|16|21|(1:23)|24|(1:26)|27|54|28|29|(9:34|(4:37|(3:61|39|64)(1:63)|62|35)|60|40|41|46|(1:48)|49|(2:51|52)(1:65))|42|43|66)|17|18|27|54|28|29|(10:31|34|(1:35)|60|40|41|46|(0)|49|(0)(0))|42|43|66) */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00ec, code lost:
        r12 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00ed, code lost:
        r0 = kotlin.Result.Companion;
        r12 = kotlin.Result.m99constructorimpl(kotlin.ResultKt.createFailure(r12));
     */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00ca A[Catch: all -> 0x00e5, TryCatch #5 {all -> 0x00ec, blocks: (B:28:0x009a, B:41:0x00d6, B:43:0x00e1, B:29:0x00a5, B:31:0x00aa, B:34:0x00b1, B:35:0x00c4, B:37:0x00ca, B:39:0x00d0, B:40:0x00d4, B:42:0x00de), top: B:54:0x009a }] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00fd  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0106  */
    /* JADX WARNING: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e() {
        /*
        // Method dump skipped, instructions count: 279
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ir2.e():void");
    }
}
