package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.gfi;
import java.lang.reflect.Type;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* compiled from: PetBRComponent.kt */
@SourceDebugExtension({"SMAP\nPetBRComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PetBRComponent.kt\ncom/oplus/gallery/phoneclonepage/br/ai/PetBRComponent\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,208:1\n1855#2,2:209\n*S KotlinDebug\n*F\n+ 1 PetBRComponent.kt\ncom/oplus/gallery/phoneclonepage/br/ai/PetBRComponent\n*L\n174#1:209,2\n*E\n"})
/* loaded from: classes9.dex */
public final class q3f extends nk1 {
    public static final Lazy<Map<String, String>> j = LazyKt.lazy(a.INSTANCE);
    public int c;
    public int d;
    public final String e = "PetBRComponent";
    public final String f = "/Gallery/Pet/";
    public final int g = 42;
    public final String h = " SELECT  *  FROM 42 ORDER BY _data";
    public final String i = "_data";

    /* compiled from: PetBRComponent.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Map<String, String>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Map<String, String> invoke() {
            return new LinkedHashMap();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q3f(LinkedHashMap linkedHashMap) {
        super(linkedHashMap);
        Intrinsics.checkNotNullParameter(linkedHashMap, "existFileMap");
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final String g() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final void h(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final pk1 i(Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        u3f u3f = new u3f();
        u3f.f(cursor);
        if (u3f.c(u3f.d())) {
            return u3f;
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final String k() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final String l() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final int m() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final String n() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final boolean r(pk1 pk1, Set<String> set) {
        int i;
        boolean z;
        Intrinsics.checkNotNullParameter(pk1, "baseAIBRData");
        Intrinsics.checkNotNullParameter(set, "existSet");
        int i2 = 0;
        if (!super.r(pk1, set)) {
            return false;
        }
        u3f u3f = (u3f) pk1;
        Integer e = u3f.e();
        if (e != null) {
            i = e.intValue();
        } else {
            i = 0;
        }
        if (3 > i || i >= 1073741823) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            i2 = this.c;
        } else if (i >= 1073741823) {
            i2 = this.d;
        }
        int i3 = i2 + i;
        if (i != i3) {
            j.getValue().put(String.valueOf(i), String.valueOf(i3));
            u3f.g(Integer.valueOf(i3));
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final void s() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        context.getContentResolver().notifyChange(Uri.parse("content://com.oplus.gallery.database.provider.gallery/pet"), null);
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final LinkedHashMap t(String str, HashSet hashSet) {
        Integer num;
        Intrinsics.checkNotNullParameter(str, "jsonStr");
        Intrinsics.checkNotNullParameter(hashSet, "existSet");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!bq4.e("feature_is_support_pet_classify", false, 6)) {
            return linkedHashMap;
        }
        Type type = new TypeToken<List<? extends u3f>>() { // from class: com.oplus.gallery.phoneclonepage.br.ai.PetBRComponent$parseDataList$listType$1
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        List<u3f> list = (List) ydb.d(str, type);
        if (list != null) {
            for (u3f u3f : list) {
                String d = u3f.d();
                u3f.f8536a = d;
                if (!TextUtils.isEmpty(d) && r(u3f, hashSet)) {
                    if (linkedHashMap.containsKey(u3f.f8536a)) {
                        List list2 = (List) linkedHashMap.get(u3f.f8536a);
                        if (list2 != null) {
                            list2.add(u3f);
                        }
                    } else {
                        String str2 = u3f.f8536a;
                        if (str2 != null) {
                            linkedHashMap.put(str2, CollectionsKt.mutableListOf(u3f));
                        }
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder("parseDataList ");
        sb.append(this.f);
        sb.append(' ');
        if (list != null) {
            num = Integer.valueOf(list.size());
        } else {
            num = null;
        }
        sb.append(num);
        sb.append("->");
        sb.append(linkedHashMap.size());
        kg8.b("PetBRComponent", 3, sb.toString());
        return linkedHashMap;
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final void u(Context context, String str) {
        Object obj;
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "rootPath");
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.IntRef intRef2 = new Ref.IntRef();
        try {
            Result.Companion companion = Result.Companion;
            gfi.a aVar = new gfi.a();
            aVar.f6623a = 0;
            aVar.b = 42;
            aVar.f = nk1.f(42, "group_id");
            aVar.h = new e93();
            Cursor cursor = (Cursor) new gfi(aVar).a();
            Unit unit = null;
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                int columnIndex = cursor3.getColumnIndex("group_id");
                while (cursor3.moveToNext()) {
                    int i = cursor3.getInt(columnIndex);
                    if (3 > i || i >= 1073741823) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        if (i > intRef.element) {
                            intRef.element = i;
                        }
                    } else if (i >= 1073741823 && i > intRef2.element) {
                        intRef2.element = i;
                    }
                }
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor2, null);
                unit = Unit.INSTANCE;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.H("PetBRComponent", 3, new r3f(r0));
        }
        int i2 = intRef.element;
        if (i2 != 0) {
            this.c = (i2 - 3) + 1;
        }
        int i3 = intRef2.element;
        if (i3 != 0) {
            this.d = (i3 - LockFreeTaskQueueCore.MAX_CAPACITY_MASK) + 1;
        }
        kg8.c("PetBRComponent", 3, new s3f(intRef, intRef2, this));
        j.getValue().clear();
        super.u(context, str);
    }
}
