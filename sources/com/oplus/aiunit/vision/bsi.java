package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: RenderTargetParser.kt */
@SourceDebugExtension({"SMAP\nRenderTargetParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderTargetParser.kt\ncom/oplus/gallery/cobox/codec/solutions/v2/componentparser/RenderTargetParser\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ComponentParser.kt\ncom/oplus/gallery/cobox/codec/solutions/v2/componentparser/AbsComponentParser\n+ 4 ComponentParser.kt\ncom/oplus/gallery/cobox/codec/solutions/v2/componentparser/AbsComponentParser$getOrRef$1\n*L\n1#1,59:1\n1855#2,2:60\n178#3,17:62\n205#3,3:79\n197#3:82\n199#3:84\n181#4:83\n*S KotlinDebug\n*F\n+ 1 RenderTargetParser.kt\ncom/oplus/gallery/cobox/codec/solutions/v2/componentparser/RenderTargetParser\n*L\n33#1:60,2\n45#1:62,17\n46#1:79,3\n45#1:82\n45#1:84\n45#1:83\n*E\n"})
/* loaded from: classes8.dex */
public final class bsi extends il<zri> {
    public final bo4 c = new bo4("RenderTarget", zri.w);

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bsi(c0l c0l) {
        super(c0l);
        Intrinsics.checkNotNullParameter(c0l, "spec");
    }

    @Override // com.oplus.aiunit.vision.yn4
    public final bo4 b() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.yn4
    public final nn4 f() {
        zri zri = new zri();
        for (pan pan : this.c.c) {
            String str = pan.f8408a;
            c0l c0l = this.f5536a;
            c0l.e.getClass();
            if (Intrinsics.areEqual(str, "viewportWidth")) {
                Object obj = pan.a().f2198a;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Float");
                zri.b = ((Float) obj).floatValue();
            } else {
                c0l.e.getClass();
                if (Intrinsics.areEqual(str, "viewportHeight")) {
                    Object obj2 = pan.a().f2198a;
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Float");
                    zri.c = ((Float) obj2).floatValue();
                }
            }
        }
        return zri;
    }

    @Override // com.oplus.aiunit.vision.il
    public final void i(String str, String str2) {
        boolean z;
        Object obj;
        float f;
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "value");
        c0l c0l = this.f5536a;
        c0l.e.getClass();
        if (Intrinsics.areEqual(str, "viewportWidth")) {
            z = true;
        } else {
            c0l.e.getClass();
            z = Intrinsics.areEqual(str, "viewportHeight");
        }
        if (z) {
            c0l.f.getClass();
            boolean z2 = StringsKt__StringsJVMKt.startsWith$default(str2, "@", false, 2, null);
            bo4 bo4 = this.c;
            if (z2) {
                bo4.c.add(il.g(str, str2));
                return;
            }
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Float.class);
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
            Float f2 = (Float) obj;
            List<pan> list = bo4.c;
            if (f2 != null) {
                f = f2.floatValue();
            } else {
                f = 0.0f;
            }
            Float valueOf = Float.valueOf(f);
            pan pan = new pan(str);
            pan.b(new b2n(valueOf, Reflection.getOrCreateKotlinClass(Float.class), false));
            list.add(pan);
        }
    }

    @Override // com.oplus.aiunit.vision.il
    public final void j(String str, List<String> list) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(list, "values");
    }
}
