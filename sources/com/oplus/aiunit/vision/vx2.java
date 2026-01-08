package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.c0l;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: CameraPoseParser.kt */
@SourceDebugExtension({"SMAP\nCameraPoseParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CameraPoseParser.kt\ncom/oplus/gallery/cobox/codec/solutions/v2/componentparser/CameraPoseParser\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ComponentParser.kt\ncom/oplus/gallery/cobox/codec/solutions/v2/componentparser/AbsComponentParser\n+ 4 ComponentParser.kt\ncom/oplus/gallery/cobox/codec/solutions/v2/componentparser/AbsComponentParser$getOrRef$1\n*L\n1#1,67:1\n1855#2,2:68\n178#3,17:70\n205#3,3:87\n197#3:90\n199#3:92\n181#4:91\n*S KotlinDebug\n*F\n+ 1 CameraPoseParser.kt\ncom/oplus/gallery/cobox/codec/solutions/v2/componentparser/CameraPoseParser\n*L\n33#1:68,2\n53#1:70,17\n54#1:87,3\n53#1:90\n53#1:92\n53#1:91\n*E\n"})
/* loaded from: classes8.dex */
public final class vx2 extends il<ux2> {
    public final bo4 c = new bo4("CameraPose", ux2.c);

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vx2(c0l c0l) {
        super(c0l);
        Intrinsics.checkNotNullParameter(c0l, "spec");
    }

    @Override // com.oplus.aiunit.vision.yn4
    public final bo4 b() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.yn4
    public final nn4 f() {
        ux2 ux2 = new ux2();
        for (pan pan : this.c.c) {
            String str = pan.f8408a;
            c0l c0l = this.f5536a;
            c0l.e.getClass();
            if (Intrinsics.areEqual(str, "positionX")) {
                Object obj = pan.a().f2198a;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Float");
                ((Float) obj).floatValue();
            } else {
                c0l.d dVar = c0l.e;
                dVar.getClass();
                if (Intrinsics.areEqual(str, "positionY")) {
                    Object obj2 = pan.a().f2198a;
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Float");
                    ((Float) obj2).floatValue();
                } else {
                    dVar.getClass();
                    if (Intrinsics.areEqual(str, "positionZ")) {
                        Object obj3 = pan.a().f2198a;
                        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Float");
                        ((Float) obj3).floatValue();
                    } else {
                        dVar.getClass();
                        if (Intrinsics.areEqual(str, "targetX")) {
                            Object obj4 = pan.a().f2198a;
                            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Float");
                            ((Float) obj4).floatValue();
                        } else {
                            dVar.getClass();
                            if (Intrinsics.areEqual(str, "targetY")) {
                                Object obj5 = pan.a().f2198a;
                                Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.Float");
                                ((Float) obj5).floatValue();
                            } else {
                                dVar.getClass();
                                if (Intrinsics.areEqual(str, "targetZ")) {
                                    Object obj6 = pan.a().f2198a;
                                    Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.Float");
                                    ((Float) obj6).floatValue();
                                } else {
                                    dVar.getClass();
                                    if (Intrinsics.areEqual(str, "upAxisX")) {
                                        Object obj7 = pan.a().f2198a;
                                        Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type kotlin.Float");
                                        ((Float) obj7).floatValue();
                                    } else {
                                        dVar.getClass();
                                        if (Intrinsics.areEqual(str, "upAxisY")) {
                                            Object obj8 = pan.a().f2198a;
                                            Intrinsics.checkNotNull(obj8, "null cannot be cast to non-null type kotlin.Float");
                                            ((Float) obj8).floatValue();
                                        } else {
                                            dVar.getClass();
                                            if (Intrinsics.areEqual(str, "upAxisZ")) {
                                                Object obj9 = pan.a().f2198a;
                                                Intrinsics.checkNotNull(obj9, "null cannot be cast to non-null type kotlin.Float");
                                                ((Float) obj9).floatValue();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return ux2;
    }

    @Override // com.oplus.aiunit.vision.il
    public final void i(String str, String str2) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        Object obj;
        float f;
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "value");
        c0l c0l = this.f5536a;
        c0l.e.getClass();
        boolean areEqual = Intrinsics.areEqual(str, "positionX");
        c0l.d dVar = c0l.e;
        boolean z8 = true;
        if (areEqual) {
            z = true;
        } else {
            dVar.getClass();
            z = Intrinsics.areEqual(str, "positionY");
        }
        if (z) {
            z2 = true;
        } else {
            dVar.getClass();
            z2 = Intrinsics.areEqual(str, "positionZ");
        }
        if (z2) {
            z3 = true;
        } else {
            dVar.getClass();
            z3 = Intrinsics.areEqual(str, "targetX");
        }
        if (z3) {
            z4 = true;
        } else {
            dVar.getClass();
            z4 = Intrinsics.areEqual(str, "targetY");
        }
        if (z4) {
            z5 = true;
        } else {
            dVar.getClass();
            z5 = Intrinsics.areEqual(str, "targetZ");
        }
        if (z5) {
            z6 = true;
        } else {
            dVar.getClass();
            z6 = Intrinsics.areEqual(str, "upAxisX");
        }
        if (z6) {
            z7 = true;
        } else {
            dVar.getClass();
            z7 = Intrinsics.areEqual(str, "upAxisY");
        }
        if (!z7) {
            dVar.getClass();
            z8 = Intrinsics.areEqual(str, "upAxisZ");
        }
        if (z8) {
            c0l.f.getClass();
            boolean z9 = StringsKt__StringsJVMKt.startsWith$default(str2, "@", false, 2, null);
            bo4 bo4 = this.c;
            if (z9) {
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
