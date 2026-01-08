package com.oplus.aiunit.vision;

import android.graphics.Color;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.aiunit.vision.c0l;
import com.oplus.aiunit.vision.wj4;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: MaterialParser.kt */
@SourceDebugExtension({"SMAP\nMaterialParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MaterialParser.kt\ncom/oplus/gallery/cobox/codec/solutions/v2/componentparser/MaterialParser\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ComponentParser.kt\ncom/oplus/gallery/cobox/codec/solutions/v2/componentparser/AbsComponentParser\n+ 4 ComponentParser.kt\ncom/oplus/gallery/cobox/codec/solutions/v2/componentparser/AbsComponentParser$getOrRef$1\n+ 5 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,86:1\n1855#2,2:87\n1855#2,2:112\n178#3,17:89\n205#3,3:106\n197#3:109\n199#3:111\n181#4:110\n441#5:114\n*S KotlinDebug\n*F\n+ 1 MaterialParser.kt\ncom/oplus/gallery/cobox/codec/solutions/v2/componentparser/MaterialParser\n*L\n39#1:87,2\n64#1:112,2\n53#1:89,17\n54#1:106,3\n53#1:109\n53#1:111\n53#1:110\n76#1:114\n*E\n"})
/* loaded from: classes8.dex */
public final class ngc extends il<jcc> {
    public final bo4 c = new bo4("Material", jcc.l);

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ngc(c0l c0l) {
        super(c0l);
        Intrinsics.checkNotNullParameter(c0l, "spec");
    }

    @Override // com.oplus.aiunit.vision.yn4
    public final bo4 b() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.il, com.oplus.aiunit.vision.yn4
    public final void d(rz9 rz9) {
        Intrinsics.checkNotNullParameter(rz9, EventType.ResidenceFenceExtra.TYPE_HOME);
        for (pan pan : this.c.c) {
            Object obj = pan.a().f2198a;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj;
            if (StringsKt__StringsJVMKt.startsWith$default(str, "~/", false, 2, null)) {
                str = rz9.b(str).toString();
            }
            pan.a().f2198a = str;
        }
    }

    @Override // com.oplus.aiunit.vision.yn4
    public final nn4 f() {
        jcc jcc = new jcc();
        for (pan pan : this.c.c) {
            String str = pan.f8408a;
            c0l c0l = this.f5536a;
            c0l.e.getClass();
            if (Intrinsics.areEqual(str, MapBundleKey.MapObjKey.OBJ_SRC)) {
                Object obj = pan.a().f2198a;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                jcc.b = k((String) obj);
            } else {
                c0l.d dVar = c0l.e;
                dVar.getClass();
                if (Intrinsics.areEqual(str, "mask")) {
                    Object obj2 = pan.a().f2198a;
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                    jcc.e = k((String) obj2);
                } else {
                    dVar.getClass();
                    if (Intrinsics.areEqual(str, "outline")) {
                        Object obj3 = pan.a().f2198a;
                        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                        jcc.d = k((String) obj3);
                    }
                }
            }
        }
        return jcc;
    }

    @Override // com.oplus.aiunit.vision.il
    public final void i(String str, String str2) {
        boolean z;
        Object obj;
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "value");
        c0l c0l = this.f5536a;
        c0l.e.getClass();
        boolean areEqual = Intrinsics.areEqual(str, MapBundleKey.MapObjKey.OBJ_SRC);
        c0l.d dVar = c0l.e;
        boolean z2 = true;
        if (areEqual) {
            z = true;
        } else {
            dVar.getClass();
            z = Intrinsics.areEqual(str, "mask");
        }
        if (!z) {
            dVar.getClass();
            z2 = Intrinsics.areEqual(str, "outline");
        }
        if (z2) {
            c0l.f.getClass();
            boolean z3 = StringsKt__StringsJVMKt.startsWith$default(str2, "@", false, 2, null);
            bo4 bo4 = this.c;
            if (z3) {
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
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                obj = str2;
            } else {
                obj = null;
            }
            String str3 = (String) obj;
            List<pan> list = bo4.c;
            pan pan = new pan(str);
            pan.b(new b2n(str2, Reflection.getOrCreateKotlinClass(String.class), false));
            list.add(pan);
        }
    }

    @Override // com.oplus.aiunit.vision.il
    public final void j(String str, List<String> list) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(list, "values");
    }

    public final b71 k(String str) {
        q5n q5n;
        try {
            Result.Companion companion = Result.Companion;
            Lazy<wj4> lazy = wj4.d;
            q5n = Result.m99constructorimpl(new yj4(wj4.g.d(Color.parseColor(str))));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            q5n = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        q5n q5n2 = new q5n(str);
        if (Result.m105isFailureimpl(q5n)) {
            q5n = q5n2;
        }
        return (b71) q5n;
    }
}
