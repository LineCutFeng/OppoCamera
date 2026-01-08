package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.c0l;
import com.oplus.gallery.cobox.systemdependencies.layout.LayoutManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: LayoutContainerParser.kt */
@SourceDebugExtension({"SMAP\nLayoutContainerParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutContainerParser.kt\ncom/oplus/gallery/cobox/codec/solutions/v2/componentparser/LayoutContainerParser\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ComponentParser.kt\ncom/oplus/gallery/cobox/codec/solutions/v2/componentparser/AbsComponentParser\n+ 4 ComponentParser.kt\ncom/oplus/gallery/cobox/codec/solutions/v2/componentparser/AbsComponentParser$getOrRef$1\n*L\n1#1,65:1\n1855#2,2:66\n178#3,17:68\n205#3,3:85\n197#3:88\n199#3:90\n181#4:89\n*S KotlinDebug\n*F\n+ 1 LayoutContainerParser.kt\ncom/oplus/gallery/cobox/codec/solutions/v2/componentparser/LayoutContainerParser\n*L\n35#1:66,2\n51#1:68,17\n52#1:85,3\n51#1:88\n51#1:90\n51#1:89\n*E\n"})
/* loaded from: classes8.dex */
public final class ilb extends il<hlb> {
    public final bo4 c = new bo4("LayoutContainer", hlb.g);

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ilb(c0l c0l) {
        super(c0l);
        Intrinsics.checkNotNullParameter(c0l, "spec");
    }

    @Override // com.oplus.aiunit.vision.yn4
    public final bo4 b() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.yn4
    public final nn4 f() {
        LayoutManager.LayoutClassification layoutClassification;
        hlb hlb = new hlb();
        for (pan pan : this.c.c) {
            String str = pan.f8408a;
            c0l c0l = this.f5536a;
            c0l.e.getClass();
            if (Intrinsics.areEqual(str, "type")) {
                Object obj = pan.a().f2198a;
                c0l.d dVar = c0l.e;
                dVar.getClass();
                if (Intrinsics.areEqual(obj, "Fixed")) {
                    layoutClassification = LayoutManager.LayoutClassification.FIXED;
                } else {
                    dVar.getClass();
                    if (Intrinsics.areEqual(obj, "Resizable")) {
                        layoutClassification = LayoutManager.LayoutClassification.RESIZEABLE;
                    } else {
                        dVar.getClass();
                        if (Intrinsics.areEqual(obj, "Horizontal")) {
                            layoutClassification = LayoutManager.LayoutClassification.HORIZONTAL;
                        } else {
                            dVar.getClass();
                            if (Intrinsics.areEqual(obj, "Vertical")) {
                                layoutClassification = LayoutManager.LayoutClassification.VERTICAL;
                            } else {
                                layoutClassification = LayoutManager.LayoutClassification.FIXED;
                            }
                        }
                    }
                }
                Intrinsics.checkNotNullParameter(layoutClassification, "<set-?>");
                hlb.b = layoutClassification;
            }
        }
        return hlb;
    }

    @Override // com.oplus.aiunit.vision.il
    public final void i(String str, String str2) {
        Object obj;
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "value");
        c0l c0l = this.f5536a;
        c0l.e.getClass();
        if (Intrinsics.areEqual(str, "type")) {
            c0l.f.getClass();
            boolean z = StringsKt__StringsJVMKt.startsWith$default(str2, "@", false, 2, null);
            bo4 bo4 = this.c;
            if (z) {
                bo4.c.add(il.g(str, str2));
                return;
            }
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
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
            String str3 = (String) obj;
            List<pan> list = bo4.c;
            if (str3 == null) {
                c0l.e.getClass();
                str3 = "Fixed";
            }
            pan pan = new pan(str);
            pan.b(new b2n(str3, Reflection.getOrCreateKotlinClass(String.class), false));
            list.add(pan);
        }
    }

    @Override // com.oplus.aiunit.vision.il
    public final void j(String str, List<String> list) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(list, "values");
    }
}
