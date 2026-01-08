package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.c0l;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: TouchableParser.kt */
@SourceDebugExtension({"SMAP\nTouchableParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TouchableParser.kt\ncom/oplus/gallery/cobox/codec/solutions/v2/componentparser/TouchableParser\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ComponentParser.kt\ncom/oplus/gallery/cobox/codec/solutions/v2/componentparser/AbsComponentParser\n+ 4 ComponentParser.kt\ncom/oplus/gallery/cobox/codec/solutions/v2/componentparser/AbsComponentParser$getOrRef$1\n*L\n1#1,63:1\n1855#2,2:64\n178#3,17:66\n205#3,3:83\n197#3:86\n199#3:88\n181#4:87\n*S KotlinDebug\n*F\n+ 1 TouchableParser.kt\ncom/oplus/gallery/cobox/codec/solutions/v2/componentparser/TouchableParser\n*L\n33#1:64,2\n49#1:66,17\n50#1:83,3\n49#1:86\n49#1:88\n49#1:87\n*E\n"})
/* loaded from: classes8.dex */
public final class rkm extends il<qkm> {
    public final bo4 c = new bo4("Touchable", qkm.f);

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rkm(c0l c0l) {
        super(c0l);
        Intrinsics.checkNotNullParameter(c0l, "spec");
    }

    @Override // com.oplus.aiunit.vision.yn4
    public final bo4 b() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.yn4
    public final nn4 f() {
        qkm qkm = new qkm();
        for (pan pan : this.c.c) {
            String str = pan.f8408a;
            c0l c0l = this.f5536a;
            c0l.e.getClass();
            if (Intrinsics.areEqual(str, "touchDelegateLeft")) {
                Object obj = pan.a().f2198a;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Float");
                ((Float) obj).floatValue();
            } else {
                c0l.d dVar = c0l.e;
                dVar.getClass();
                if (Intrinsics.areEqual(str, "touchDelegateTop")) {
                    Object obj2 = pan.a().f2198a;
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Float");
                    ((Float) obj2).floatValue();
                } else {
                    dVar.getClass();
                    if (Intrinsics.areEqual(str, "touchDelegateRight")) {
                        Object obj3 = pan.a().f2198a;
                        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Float");
                        ((Float) obj3).floatValue();
                    } else {
                        dVar.getClass();
                        if (Intrinsics.areEqual(str, "touchDelegateBottom")) {
                            Object obj4 = pan.a().f2198a;
                            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Float");
                            ((Float) obj4).floatValue();
                        }
                    }
                }
            }
        }
        return qkm;
    }

    @Override // com.oplus.aiunit.vision.il
    public final void i(String str, String str2) {
        boolean z;
        boolean z2;
        Object obj;
        float f;
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "value");
        c0l c0l = this.f5536a;
        c0l.e.getClass();
        boolean areEqual = Intrinsics.areEqual(str, "touchDelegateLeft");
        c0l.d dVar = c0l.e;
        boolean z3 = true;
        if (areEqual) {
            z = true;
        } else {
            dVar.getClass();
            z = Intrinsics.areEqual(str, "touchDelegateTop");
        }
        if (z) {
            z2 = true;
        } else {
            dVar.getClass();
            z2 = Intrinsics.areEqual(str, "touchDelegateRight");
        }
        if (!z2) {
            dVar.getClass();
            z3 = Intrinsics.areEqual(str, "touchDelegateBottom");
        }
        if (z3) {
            c0l.f.getClass();
            boolean z4 = StringsKt__StringsJVMKt.startsWith$default(str2, "@", false, 2, null);
            bo4 bo4 = this.c;
            if (z4) {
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
