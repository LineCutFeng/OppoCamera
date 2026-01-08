package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.c0l;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: AudioTargetParser.kt */
@SourceDebugExtension({"SMAP\nAudioTargetParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudioTargetParser.kt\ncom/oplus/gallery/cobox/codec/solutions/v2/componentparser/AudioTargetParser\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ComponentParser.kt\ncom/oplus/gallery/cobox/codec/solutions/v2/componentparser/AbsComponentParser\n+ 4 ComponentParser.kt\ncom/oplus/gallery/cobox/codec/solutions/v2/componentparser/AbsComponentParser$getOrRef$1\n*L\n1#1,65:1\n1855#2,2:66\n178#3,17:68\n205#3,3:85\n197#3:88\n199#3:90\n181#4:89\n*S KotlinDebug\n*F\n+ 1 AudioTargetParser.kt\ncom/oplus/gallery/cobox/codec/solutions/v2/componentparser/AudioTargetParser\n*L\n34#1:66,2\n51#1:68,17\n52#1:85,3\n51#1:88\n51#1:90\n51#1:89\n*E\n"})
/* loaded from: classes8.dex */
public final class zc1 extends il<yc1> {
    public final bo4 c = new bo4("AudioTarget", yc1.i);

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zc1(c0l c0l) {
        super(c0l);
        Intrinsics.checkNotNullParameter(c0l, "spec");
    }

    @Override // com.oplus.aiunit.vision.yn4
    public final bo4 b() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.yn4
    public final nn4 f() {
        yc1 yc1 = new yc1();
        for (pan pan : this.c.c) {
            String str = pan.f8408a;
            c0l c0l = this.f5536a;
            c0l.e.getClass();
            if (Intrinsics.areEqual(str, "sampleRate")) {
                Object obj = pan.a().f2198a;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                yc1.b = ((Integer) obj).intValue();
            } else {
                c0l.d dVar = c0l.e;
                dVar.getClass();
                if (Intrinsics.areEqual(str, "sampleChannels")) {
                    Object obj2 = pan.a().f2198a;
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                    yc1.d = ((Integer) obj2).intValue();
                } else {
                    dVar.getClass();
                    if (Intrinsics.areEqual(str, "sampleBitDepth")) {
                        Object obj3 = pan.a().f2198a;
                        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Int");
                        yc1.c = ((Integer) obj3).intValue();
                    }
                }
            }
        }
        return yc1;
    }

    @Override // com.oplus.aiunit.vision.il
    public final void i(String str, String str2) {
        boolean z;
        Object obj;
        int i;
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "value");
        c0l c0l = this.f5536a;
        c0l.e.getClass();
        boolean areEqual = Intrinsics.areEqual(str, "sampleRate");
        c0l.d dVar = c0l.e;
        boolean z2 = true;
        if (areEqual) {
            z = true;
        } else {
            dVar.getClass();
            z = Intrinsics.areEqual(str, "sampleChannels");
        }
        if (!z) {
            dVar.getClass();
            z2 = Intrinsics.areEqual(str, "sampleBitDepth");
        }
        if (z2) {
            c0l.f.getClass();
            boolean z3 = StringsKt__StringsJVMKt.startsWith$default(str2, "@", false, 2, null);
            bo4 bo4 = this.c;
            if (z3) {
                bo4.c.add(il.g(str, str2));
                return;
            }
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Integer.class);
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
            Integer num = (Integer) obj;
            List<pan> list = bo4.c;
            if (num != null) {
                i = num.intValue();
            } else {
                i = 0;
            }
            Integer valueOf = Integer.valueOf(i);
            pan pan = new pan(str);
            pan.b(new b2n(valueOf, Reflection.getOrCreateKotlinClass(Integer.class), false));
            list.add(pan);
        }
    }

    @Override // com.oplus.aiunit.vision.il
    public final void j(String str, List<String> list) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(list, "values");
    }
}
