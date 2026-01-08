package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: MaterialAnimationParser.kt */
@SourceDebugExtension({"SMAP\nMaterialAnimationParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MaterialAnimationParser.kt\ncom/oplus/gallery/cobox/codec/solutions/v2/componentparser/MaterialAnimationParser\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ComponentParser.kt\ncom/oplus/gallery/cobox/codec/solutions/v2/componentparser/AbsComponentParser\n+ 4 ComponentParser.kt\ncom/oplus/gallery/cobox/codec/solutions/v2/componentparser/AbsComponentParser$getOrRef$1\n*L\n1#1,58:1\n1855#2,2:59\n178#3,17:61\n205#3,3:78\n197#3:81\n199#3:83\n181#4:82\n*S KotlinDebug\n*F\n+ 1 MaterialAnimationParser.kt\ncom/oplus/gallery/cobox/codec/solutions/v2/componentparser/MaterialAnimationParser\n*L\n34#1:59,2\n44#1:61,17\n45#1:78,3\n44#1:81\n44#1:83\n44#1:82\n*E\n"})
/* loaded from: classes8.dex */
public final class lcc extends il<kcc> {
    public final bo4 c = new bo4("MaterialAnimation", qkm.f);

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lcc(c0l c0l) {
        super(c0l);
        Intrinsics.checkNotNullParameter(c0l, "spec");
    }

    @Override // com.oplus.aiunit.vision.yn4
    public final bo4 b() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.yn4
    public final nn4 f() {
        kcc kcc = new kcc();
        for (pan pan : this.c.c) {
            String str = pan.f8408a;
            this.f5536a.e.getClass();
            if (Intrinsics.areEqual(str, "duration")) {
                Object obj = pan.a().f2198a;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Long");
                kcc.c = ((Long) obj).longValue();
            }
        }
        return kcc;
    }

    @Override // com.oplus.aiunit.vision.il
    public final void i(String str, String str2) {
        Object obj;
        long j;
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "value");
        c0l c0l = this.f5536a;
        c0l.e.getClass();
        if (Intrinsics.areEqual(str, "duration")) {
            c0l.f.getClass();
            boolean z = StringsKt__StringsJVMKt.startsWith$default(str2, "@", false, 2, null);
            bo4 bo4 = this.c;
            if (z) {
                bo4.c.add(il.g(str, str2));
                return;
            }
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Long.class);
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                obj = StringsKt.toIntOrNull(str2);
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                obj = StringsKt.toLongOrNull(str2);
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                obj = StringsKt.toFloatOrNull(str2);
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                obj = StringsKt.toDoubleOrNull(str2);
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                obj = Boolean.valueOf(Boolean.parseBoolean(str2));
            } else {
                obj = str2;
                if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                    obj = null;
                }
            }
            Long l = (Long) obj;
            List<pan> list = bo4.c;
            if (l != null) {
                j = l.longValue();
            } else {
                j = 0;
            }
            Long valueOf = Long.valueOf(j);
            pan pan = new pan(str);
            pan.b(new b2n(valueOf, Reflection.getOrCreateKotlinClass(Long.class), false));
            list.add(pan);
        }
    }

    @Override // com.oplus.aiunit.vision.il
    public final void j(String str, List<String> list) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(list, "values");
    }
}
