package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.aiunit.vision.ld5;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: UpgradeAlbumSetTable.kt */
@SourceDebugExtension({"SMAP\nUpgradeAlbumSetTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpgradeAlbumSetTable.kt\ncom/oplus/gallery/framework/abilities/album/UpgradeAlbumSetTable\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,221:1\n1#2:222\n1864#3,3:223\n37#4,2:226\n*S KotlinDebug\n*F\n+ 1 UpgradeAlbumSetTable.kt\ncom/oplus/gallery/framework/abilities/album/UpgradeAlbumSetTable\n*L\n169#1:223,3\n173#1:226,2\n*E\n"})
/* loaded from: classes9.dex */
public final class j6n {

    /* renamed from: a  reason: collision with root package name */
    public static final j6n f5784a = new j6n();
    public static boolean b;
    public static boolean c;

    /* compiled from: UpgradeAlbumSetTable.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $table;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(0);
            this.$table = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("clearAlbumTableCount,"), this.$table, " err");
        }
    }

    /* compiled from: UpgradeAlbumSetTable.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.IntRef $deleteCount;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Ref.IntRef intRef) {
            super(0);
            this.$deleteCount = intRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "clearAlbumTableCount: deleteCount=" + this.$deleteCount.element;
        }
    }

    public static ContentValues a(int i, int i2, String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("group_id", Integer.valueOf(i));
        contentValues.put("group_sort", Integer.valueOf(i2));
        contentValues.put("group_display", (Integer) 1);
        contentValues.put("group_name", str);
        return contentValues;
    }

    public static void b(int i) {
        Object obj;
        Ref.IntRef intRef = new Ref.IntRef();
        try {
            Result.Companion companion = Result.Companion;
            ld5.a aVar = new ld5.a();
            aVar.f6623a = 4;
            aVar.b = i;
            aVar.e.put("no-notify", "1");
            Integer a2 = new ld5(aVar).a();
            Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
            intRef.element = a2.intValue();
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            kg8.L("", "UpgradeAlbumSetTable", r1, 3, new a(i));
        }
        kg8.c("UpgradeAlbumSetTable", 3, new b(intRef));
    }
}
