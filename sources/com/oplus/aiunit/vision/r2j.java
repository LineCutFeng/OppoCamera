package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.x2b;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RestrictWatermarkMasterTypeButtonDataHelper.kt */
@SourceDebugExtension({"SMAP\nRestrictWatermarkMasterTypeButtonDataHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RestrictWatermarkMasterTypeButtonDataHelper.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/dbhelper/RestrictWatermarkMasterTypeButtonDataHelper\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,207:1\n37#2,2:208\n1#3:210\n*S KotlinDebug\n*F\n+ 1 RestrictWatermarkMasterTypeButtonDataHelper.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/dbhelper/RestrictWatermarkMasterTypeButtonDataHelper\n*L\n126#1:208,2\n*E\n"})
/* loaded from: classes9.dex */
public final class r2j {

    /* renamed from: a  reason: collision with root package name */
    public static final r2j f9255a = new r2j();

    /* compiled from: RestrictWatermarkMasterTypeButtonDataHelper.kt */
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

    public static List a(String str) {
        Intrinsics.checkNotNullParameter(str, "buttonId");
        return e("type_button_id = ? ", new String[]{str});
    }

    public static ContentValues b(szi szi) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("type_button_id", szi.f10156a);
        contentValues.put("type_button_text_id", szi.b);
        contentValues.put("type_button_statue", szi.c);
        contentValues.put("bg_color", szi.d);
        contentValues.put("bg_pic_url", szi.e);
        contentValues.put("bg_pic_filepath", szi.f);
        contentValues.put("bg_pic_md5", szi.g);
        contentValues.put("side_icon_url", szi.h);
        contentValues.put("side_icon_filepath", szi.i);
        contentValues.put("side_md5", szi.j);
        contentValues.put("text_color", szi.k);
        contentValues.put("font_url", szi.l);
        contentValues.put("font_filepath", szi.m);
        contentValues.put("font_md5", szi.n);
        contentValues.put("version", szi.o);
        return contentValues;
    }

    public static szi c(Integer num, String str) {
        ArrayList b = vk4.b(str, "buttonId");
        ArrayList arrayList = new ArrayList();
        b.add("type_button_id = ? ");
        arrayList.add(str);
        if (num != null) {
            b.add("type_button_statue = ? ");
            arrayList.add(num.toString());
        }
        return (szi) CollectionsKt.firstOrNull((List<? extends Object>) e(CollectionsKt___CollectionsKt.joinToString$default(b, " AND ", null, null, 0, null, null, 62, null), (String[]) arrayList.toArray(new String[0])));
    }

    public static void d(szi szi) {
        Intrinsics.checkNotNullParameter(szi, Downloads.Impl.COLUMN_APP_DATA);
        if (szi.f10156a != null) {
            x2b.a aVar = new x2b.a();
            aVar.f6623a = 5;
            aVar.b = 2;
            aVar.f = new kub(szi, 3);
            q15.c(aVar);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0029, code lost:
        if (r6 != false) goto L_0x002b;
     */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x0207  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0021  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0046 A[Catch: all -> 0x01df, TRY_LEAVE, TryCatch #3 {all -> 0x01df, blocks: (B:3:0x0004, B:5:0x0015, B:12:0x0023, B:19:0x002e, B:20:0x0032, B:22:0x0046, B:84:0x01c4, B:91:0x01d6, B:92:0x01da, B:90:0x01cf), top: B:107:0x0004 }] */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x01d6 A[Catch: all -> 0x01df, TryCatch #3 {all -> 0x01df, blocks: (B:3:0x0004, B:5:0x0015, B:12:0x0023, B:19:0x002e, B:20:0x0032, B:22:0x0046, B:84:0x01c4, B:91:0x01d6, B:92:0x01da, B:90:0x01cf), top: B:107:0x0004 }] */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x01f0  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.List e(java.lang.String r34, java.lang.String[] r35) {
        /*
        // Method dump skipped, instructions count: 523
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.r2j.e(java.lang.String, java.lang.String[]):java.util.List");
    }

    public static int f(szi szi) {
        Intrinsics.checkNotNullParameter(szi, Downloads.Impl.COLUMN_APP_DATA);
        h6n.a aVar = new h6n.a();
        aVar.f6623a = 5;
        aVar.b = 2;
        aVar.g = "type_button_id = ?  AND type_button_statue = ? ";
        aVar.h = new String[]{szi.f10156a, String.valueOf(szi.c)};
        aVar.f = new t8d(szi, 2);
        Integer a2 = new h6n(aVar).a();
        Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
        return a2.intValue();
    }
}
