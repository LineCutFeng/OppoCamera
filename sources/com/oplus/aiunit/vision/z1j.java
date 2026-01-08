package com.oplus.aiunit.vision;

import android.content.ContentValues;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RestrictWatermarkMasterGreetingDataHelper.kt */
@SourceDebugExtension({"SMAP\nRestrictWatermarkMasterGreetingDataHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RestrictWatermarkMasterGreetingDataHelper.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/dbhelper/RestrictWatermarkMasterGreetingDataHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,173:1\n1#2:174\n*E\n"})
/* loaded from: classes9.dex */
public final class z1j {

    /* renamed from: a  reason: collision with root package name */
    public static final z1j f12808a = new z1j();

    /* compiled from: RestrictWatermarkMasterGreetingDataHelper.kt */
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

    public static ContentValues a(s1j s1j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("greeting_id", s1j.f9722a);
        contentValues.put("greeting_lang_text_id", s1j.b);
        contentValues.put("greeting_button_text_id", s1j.c);
        contentValues.put("version", s1j.d);
        return contentValues;
    }

    public static s1j b(String str) {
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(str, "styleId");
        p2j f = n2j.f7416a.f(str);
        if (f == null || (str2 = f.i) == null) {
            return null;
        }
        k2j.f6135a.getClass();
        l3j b = k2j.b(str2);
        if (b == null || (str3 = b.i) == null) {
            return null;
        }
        f12808a.getClass();
        Intrinsics.checkNotNullParameter(str3, "greetingId");
        return (s1j) CollectionsKt.firstOrNull((List<? extends Object>) c("greeting_id = ? ", new String[]{str3}));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0028, code lost:
        if (r5 != false) goto L_0x002a;
     */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0020  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0045 A[Catch: all -> 0x00a7, TRY_LEAVE, TryCatch #2 {all -> 0x00a7, blocks: (B:3:0x0003, B:5:0x0014, B:12:0x0022, B:19:0x002d, B:20:0x0031, B:22:0x0045, B:27:0x0093, B:28:0x009e, B:29:0x00a2, B:23:0x004a, B:24:0x006b, B:26:0x0071), top: B:40:0x0003 }] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x009e A[Catch: all -> 0x00a7, TryCatch #2 {all -> 0x00a7, blocks: (B:3:0x0003, B:5:0x0014, B:12:0x0022, B:19:0x002d, B:20:0x0031, B:22:0x0045, B:27:0x0093, B:28:0x009e, B:29:0x00a2, B:23:0x004a, B:24:0x006b, B:26:0x0071), top: B:40:0x0003 }] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00b8  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00ce  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.List c(java.lang.String r12, java.lang.String[] r13) {
        /*
            java.lang.String r0 = "getString(...)"
            r1 = 0
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch: all -> 0x00a7
            com.oplus.aiunit.vision.ebi$a r2 = new com.oplus.aiunit.vision.ebi$a     // Catch: all -> 0x00a7
            r2.<init>()     // Catch: all -> 0x00a7
            r3 = 5
            r2.f6623a = r3     // Catch: all -> 0x00a7
            r3 = 6
            r2.b = r3     // Catch: all -> 0x00a7
            r3 = 0
            r4 = 1
            if (r12 == 0) goto L_0x001d
            boolean r5 = kotlin.text.StringsKt.isBlank(r12)     // Catch: all -> 0x00a7
            if (r5 == 0) goto L_0x001b
            goto L_0x001d
        L_0x001b:
            r5 = r3
            goto L_0x001e
        L_0x001d:
            r5 = r4
        L_0x001e:
            if (r5 != 0) goto L_0x0031
            if (r13 == 0) goto L_0x002a
            int r5 = r13.length     // Catch: all -> 0x00a7
            if (r5 != 0) goto L_0x0027
            r5 = r4
            goto L_0x0028
        L_0x0027:
            r5 = r3
        L_0x0028:
            if (r5 == 0) goto L_0x002b
        L_0x002a:
            r3 = r4
        L_0x002b:
            if (r3 != 0) goto L_0x0031
            r2.g = r12     // Catch: all -> 0x00a7
            r2.h = r13     // Catch: all -> 0x00a7
        L_0x0031:
            com.oplus.aiunit.vision.e93 r12 = new com.oplus.aiunit.vision.e93     // Catch: all -> 0x00a7
            r12.<init>()     // Catch: all -> 0x00a7
            r2.m = r12     // Catch: all -> 0x00a7
            com.oplus.aiunit.vision.ebi r12 = new com.oplus.aiunit.vision.ebi     // Catch: all -> 0x00a7
            r12.<init>(r2)     // Catch: all -> 0x00a7
            java.lang.Object r12 = r12.a()     // Catch: all -> 0x00a7
            android.database.Cursor r12 = (android.database.Cursor) r12     // Catch: all -> 0x00a7
            if (r12 == 0) goto L_0x009e
            kotlin.jvm.internal.Intrinsics.checkNotNull(r12)     // Catch: all -> 0x00a7
            java.io.Closeable r12 = (java.io.Closeable) r12     // Catch: all -> 0x00a7
            r13 = r12
            android.database.Cursor r13 = (android.database.Cursor) r13     // Catch: all -> 0x0097
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: all -> 0x0097
            r2.<init>()     // Catch: all -> 0x0097
            java.lang.String r3 = "greeting_id"
            int r3 = r13.getColumnIndex(r3)     // Catch: all -> 0x0097
            java.lang.String r4 = "greeting_lang_text_id"
            int r4 = r13.getColumnIndex(r4)     // Catch: all -> 0x0097
            java.lang.String r5 = "greeting_button_text_id"
            int r5 = r13.getColumnIndex(r5)     // Catch: all -> 0x0097
            java.lang.String r6 = "version"
            int r6 = r13.getColumnIndex(r6)     // Catch: all -> 0x0097
        L_0x006b:
            boolean r7 = r13.moveToNext()     // Catch: all -> 0x0097
            if (r7 == 0) goto L_0x0093
            java.lang.String r7 = r13.getString(r4)     // Catch: all -> 0x0097
            com.oplus.aiunit.vision.s1j r8 = new com.oplus.aiunit.vision.s1j     // Catch: all -> 0x0097
            java.lang.String r9 = r13.getString(r3)     // Catch: all -> 0x0097
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)     // Catch: all -> 0x0097
            java.lang.String r10 = r13.getString(r5)     // Catch: all -> 0x0097
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r0)     // Catch: all -> 0x0097
            java.lang.String r11 = r13.getString(r6)     // Catch: all -> 0x0097
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r0)     // Catch: all -> 0x0097
            r8.<init>(r9, r7, r10, r11)     // Catch: all -> 0x0097
            r2.add(r8)     // Catch: all -> 0x0097
            goto L_0x006b
        L_0x0093:
            kotlin.io.CloseableKt.closeFinally(r12, r1)     // Catch: all -> 0x00a7
            goto L_0x00a2
        L_0x0097:
            r13 = move-exception
            throw r13     // Catch: all -> 0x0099
        L_0x0099:
            r0 = move-exception
            kotlin.io.CloseableKt.closeFinally(r12, r13)     // Catch: all -> 0x00a7
            throw r0     // Catch: all -> 0x00a7
        L_0x009e:
            java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()     // Catch: all -> 0x00a7
        L_0x00a2:
            java.lang.Object r12 = kotlin.Result.m99constructorimpl(r2)     // Catch: all -> 0x00a7
            goto L_0x00b2
        L_0x00a7:
            r12 = move-exception
            kotlin.Result$Companion r13 = kotlin.Result.Companion
            java.lang.Object r12 = kotlin.ResultKt.createFailure(r12)
            java.lang.Object r12 = kotlin.Result.m99constructorimpl(r12)
        L_0x00b2:
            java.lang.Throwable r13 = kotlin.Result.m102exceptionOrNullimpl(r12)
            if (r13 == 0) goto L_0x00c4
            com.oplus.aiunit.vision.z1j$a r0 = new com.oplus.aiunit.vision.z1j$a
            r0.<init>(r13)
            r13 = 4
            java.lang.String r2 = "RestrictWatermarkMasterGreetingDataHelper"
            r3 = 3
            com.oplus.aiunit.vision.kg8.s(r2, r3, r1, r0, r13)
        L_0x00c4:
            java.util.List r13 = kotlin.collections.CollectionsKt.emptyList()
            boolean r0 = kotlin.Result.m105isFailureimpl(r12)
            if (r0 == 0) goto L_0x00cf
            r12 = r13
        L_0x00cf:
            java.util.List r12 = (java.util.List) r12
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.z1j.c(java.lang.String, java.lang.String[]):java.util.List");
    }
}
