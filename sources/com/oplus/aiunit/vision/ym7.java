package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* compiled from: FaceBRComponent.kt */
@SourceDebugExtension({"SMAP\nFaceBRComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FaceBRComponent.kt\ncom/oplus/gallery/phoneclonepage/br/ai/FaceBRComponent\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,183:1\n1855#2,2:184\n*S KotlinDebug\n*F\n+ 1 FaceBRComponent.kt\ncom/oplus/gallery/phoneclonepage/br/ai/FaceBRComponent\n*L\n162#1:184,2\n*E\n"})
/* loaded from: classes9.dex */
public final class ym7 extends nk1 {
    public static final Lazy<Map<String, String>> j = LazyKt.lazy(a.INSTANCE);
    public int c;
    public int d;
    public final String e = "FaceBRComponent";
    public final String f = "/Gallery/Faces/";
    public final int g = 6;
    public final String h = " SELECT  *  FROM 6 ORDER BY _data";
    public final String i = "_data";

    /* compiled from: FaceBRComponent.kt */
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
    public ym7(LinkedHashMap linkedHashMap) {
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
        an7 an7 = new an7();
        an7.g(cursor);
        if (an7.c(an7.e())) {
            return an7;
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
        long j2;
        boolean z;
        Intrinsics.checkNotNullParameter(pk1, "baseAIBRData");
        Intrinsics.checkNotNullParameter(set, "existSet");
        int i = 0;
        if (!super.r(pk1, set)) {
            return false;
        }
        an7 an7 = (an7) pk1;
        Long f = an7.f();
        if (f != null) {
            j2 = f.longValue();
        } else {
            j2 = 0;
        }
        if (3 > j2 || j2 >= LockFreeTaskQueueCore.HEAD_MASK) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            i = this.c;
        } else if (j2 >= LockFreeTaskQueueCore.HEAD_MASK) {
            i = this.d;
        }
        long j3 = ((long) i) + j2;
        if (j2 != j3) {
            j.getValue().put(String.valueOf(j2), String.valueOf(j3));
            an7.h(Long.valueOf(j3));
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
        context.getContentResolver().notifyChange(ot8.a(), null);
    }

    @Override // com.oplus.aiunit.vision.nk1
    public final LinkedHashMap t(String str, HashSet hashSet) {
        Integer num;
        Intrinsics.checkNotNullParameter(str, "jsonStr");
        Intrinsics.checkNotNullParameter(hashSet, "existSet");
        Type type = new TypeToken<List<? extends an7>>() { // from class: com.oplus.gallery.phoneclonepage.br.ai.FaceBRComponent$parseDataList$listType$1
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        List<an7> list = (List) ydb.d(str, type);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (list != null) {
            for (an7 an7 : list) {
                String e = an7.e();
                an7.f8536a = e;
                if (!TextUtils.isEmpty(e) && r(an7, hashSet)) {
                    if (linkedHashMap.containsKey(an7.f8536a)) {
                        Object obj = linkedHashMap.get(an7.f8536a);
                        Intrinsics.checkNotNull(obj);
                        ((List) obj).add(an7);
                    } else {
                        String str2 = an7.f8536a;
                        Intrinsics.checkNotNull(str2);
                        linkedHashMap.put(str2, CollectionsKt.mutableListOf(an7));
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
        kg8.b("FaceBRComponent", 3, sb.toString());
        return linkedHashMap;
    }

    /* JADX WARNING: Removed duplicated region for block: B:38:0x0099  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00ac  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00b4  */
    @Override // com.oplus.aiunit.vision.nk1
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void u(android.content.Context r10, java.lang.String r11) {
        /*
        // Method dump skipped, instructions count: 237
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ym7.u(android.content.Context, java.lang.String):void");
    }
}
