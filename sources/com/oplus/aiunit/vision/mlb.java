package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.c0l;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.List;
import kotlin.UInt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: LayoutParser.kt */
@SourceDebugExtension({"SMAP\nLayoutParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutParser.kt\ncom/oplus/gallery/cobox/codec/solutions/v2/componentparser/LayoutParser\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ComponentParser.kt\ncom/oplus/gallery/cobox/codec/solutions/v2/componentparser/AbsComponentParser\n+ 4 ComponentParser.kt\ncom/oplus/gallery/cobox/codec/solutions/v2/componentparser/AbsComponentParser$getOrRef$1\n*L\n1#1,85:1\n1855#2,2:86\n178#3,17:88\n205#3,3:105\n197#3:108\n199#3:110\n178#3,17:111\n205#3,3:128\n197#3:131\n199#3:133\n178#3,17:134\n205#3,3:151\n197#3:154\n199#3:156\n181#4:109\n181#4:132\n181#4:155\n*S KotlinDebug\n*F\n+ 1 LayoutParser.kt\ncom/oplus/gallery/cobox/codec/solutions/v2/componentparser/LayoutParser\n*L\n33#1:86,2\n55#1:88,17\n56#1:105,3\n55#1:108\n55#1:110\n64#1:111,17\n65#1:128,3\n64#1:131\n64#1:133\n71#1:134,17\n72#1:151,3\n71#1:154\n71#1:156\n55#1:109\n64#1:132\n71#1:155\n*E\n"})
/* loaded from: classes8.dex */
public final class mlb extends il<clb> {
    public final bo4 c = new bo4("Layout", clb.t);

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mlb(c0l c0l) {
        super(c0l);
        Intrinsics.checkNotNullParameter(c0l, "spec");
    }

    @Override // com.oplus.aiunit.vision.yn4
    public final bo4 b() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.yn4
    public final nn4 f() {
        clb clb = new clb();
        for (pan pan : this.c.c) {
            String str = pan.f8408a;
            c0l c0l = this.f5536a;
            c0l.e.getClass();
            if (Intrinsics.areEqual(str, "left")) {
                Object obj = pan.a().f2198a;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Float");
                clb.c = ((Float) obj).floatValue();
            } else {
                c0l.e.getClass();
                if (Intrinsics.areEqual(str, GalleryOpenProvider.ALBUM_TAG_TOP)) {
                    Object obj2 = pan.a().f2198a;
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Float");
                    clb.d = ((Float) obj2).floatValue();
                } else if (Intrinsics.areEqual(str, "right")) {
                    Object obj3 = pan.a().f2198a;
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Float");
                    clb.e = ((Float) obj3).floatValue();
                } else if (Intrinsics.areEqual(str, GalleryOpenProvider.ALBUM_TAG_BOTTOM)) {
                    Object obj4 = pan.a().f2198a;
                    Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Float");
                    clb.f = ((Float) obj4).floatValue();
                } else if (Intrinsics.areEqual(str, "inset")) {
                    Object obj5 = pan.a().f2198a;
                    Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.Float");
                    float floatValue = ((Float) obj5).floatValue();
                    clb.p.b(clb.u[5], Float.valueOf(floatValue));
                } else if (Intrinsics.areEqual(str, "spacing")) {
                    Object obj6 = pan.a().f2198a;
                    Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.Float");
                    float floatValue2 = ((Float) obj6).floatValue();
                    clb.q.b(clb.u[6], Float.valueOf(floatValue2));
                } else if (Intrinsics.areEqual(str, "cornerRadius")) {
                    Object obj7 = pan.a().f2198a;
                    Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type kotlin.Float");
                    float floatValue3 = ((Float) obj7).floatValue();
                    clb.r.b(clb.u[7], Float.valueOf(floatValue3));
                } else if (Intrinsics.areEqual(str, "layer")) {
                    Object obj8 = pan.a().f2198a;
                    Intrinsics.checkNotNull(obj8, "null cannot be cast to non-null type kotlin.UInt");
                    clb.b = ((UInt) obj8).m246unboximpl();
                }
            }
        }
        return clb;
    }

    @Override // com.oplus.aiunit.vision.il
    public final void i(String str, String str2) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Object obj;
        int i;
        Object obj2;
        float f;
        Object obj3;
        float f2;
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "value");
        c0l c0l = this.f5536a;
        c0l.e.getClass();
        boolean areEqual = Intrinsics.areEqual(str, "left");
        c0l.d dVar = c0l.e;
        boolean z5 = true;
        if (areEqual) {
            z = true;
        } else {
            dVar.getClass();
            z = Intrinsics.areEqual(str, GalleryOpenProvider.ALBUM_TAG_TOP);
        }
        if (z) {
            z2 = true;
        } else {
            dVar.getClass();
            z2 = Intrinsics.areEqual(str, "right");
        }
        if (z2) {
            z3 = true;
        } else {
            dVar.getClass();
            z3 = Intrinsics.areEqual(str, GalleryOpenProvider.ALBUM_TAG_BOTTOM);
        }
        c0l.b bVar = c0l.f;
        bo4 bo4 = this.c;
        if (z3) {
            bVar.getClass();
            if (StringsKt__StringsJVMKt.startsWith$default(str2, "@", false, 2, null)) {
                bo4.c.add(il.g(str, str2));
                return;
            }
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Float.class);
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                obj3 = StringsKt.toIntOrNull(str2);
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                obj3 = StringsKt.toLongOrNull(str2);
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                obj3 = StringsKt.toFloatOrNull(str2);
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                obj3 = StringsKt.toDoubleOrNull(str2);
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                obj3 = Boolean.valueOf(Boolean.parseBoolean(str2));
            } else {
                obj3 = str2;
                if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                    obj3 = null;
                }
            }
            Float f3 = (Float) obj3;
            List<pan> list = bo4.c;
            if (f3 != null) {
                f2 = f3.floatValue();
            } else {
                f2 = 0.0f;
            }
            Float valueOf = Float.valueOf(f2);
            pan pan = new pan(str);
            pan.b(new b2n(valueOf, Reflection.getOrCreateKotlinClass(Float.class), false));
            list.add(pan);
            return;
        }
        dVar.getClass();
        if (Intrinsics.areEqual(str, "inset")) {
            z4 = true;
        } else {
            dVar.getClass();
            z4 = Intrinsics.areEqual(str, "spacing");
        }
        if (!z4) {
            dVar.getClass();
            z5 = Intrinsics.areEqual(str, "cornerRadius");
        }
        if (z5) {
            bVar.getClass();
            if (StringsKt__StringsJVMKt.startsWith$default(str2, "@", false, 2, null)) {
                bo4.c.add(il.g(str, str2));
                return;
            }
            KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Float.class);
            if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                obj2 = StringsKt.toIntOrNull(str2);
            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                obj2 = StringsKt.toLongOrNull(str2);
            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                obj2 = StringsKt.toFloatOrNull(str2);
            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                obj2 = StringsKt.toDoubleOrNull(str2);
            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                obj2 = Boolean.valueOf(Boolean.parseBoolean(str2));
            } else {
                obj2 = str2;
                if (!Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                    obj2 = null;
                }
            }
            Float f4 = (Float) obj2;
            List<pan> list2 = bo4.c;
            if (f4 != null) {
                f = f4.floatValue();
            } else {
                f = -1.0f;
            }
            Float valueOf2 = Float.valueOf(f);
            pan pan2 = new pan(str);
            pan2.b(new b2n(valueOf2, Reflection.getOrCreateKotlinClass(Float.class), false));
            list2.add(pan2);
            return;
        }
        dVar.getClass();
        if (Intrinsics.areEqual(str, "layer")) {
            bVar.getClass();
            if (StringsKt__StringsJVMKt.startsWith$default(str2, "@", false, 2, null)) {
                bo4.c.add(il.g(str, str2));
                return;
            }
            KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(UInt.class);
            if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                obj = StringsKt.toIntOrNull(str2);
            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                obj = StringsKt.toLongOrNull(str2);
            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                obj = StringsKt.toFloatOrNull(str2);
            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                obj = StringsKt.toDoubleOrNull(str2);
            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                obj = Boolean.valueOf(Boolean.parseBoolean(str2));
            } else {
                obj = str2;
                if (!Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(String.class))) {
                    obj = null;
                }
            }
            UInt uInt = (UInt) obj;
            List<pan> list3 = bo4.c;
            if (uInt != null) {
                i = uInt.m246unboximpl();
            } else {
                i = 0;
            }
            UInt r11 = UInt.m188boximpl(i);
            pan pan3 = new pan(str);
            pan3.b(new b2n(r11, Reflection.getOrCreateKotlinClass(UInt.class), false));
            list3.add(pan3);
        }
    }

    @Override // com.oplus.aiunit.vision.il
    public final void j(String str, List<String> list) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(list, "values");
    }
}
