package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.c0l;
import com.oplus.gallery.cobox.components.Constraints;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: ConstraintsParser.kt */
@SourceDebugExtension({"SMAP\nConstraintsParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConstraintsParser.kt\ncom/oplus/gallery/cobox/codec/solutions/v2/componentparser/ConstraintsParser\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ComponentParser.kt\ncom/oplus/gallery/cobox/codec/solutions/v2/componentparser/AbsComponentParser\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,137:1\n1855#2,2:138\n1549#2:159\n1620#2,2:160\n1622#2:165\n183#3,15:140\n205#3,3:155\n199#3:158\n205#3,3:162\n1#4:166\n*S KotlinDebug\n*F\n+ 1 ConstraintsParser.kt\ncom/oplus/gallery/cobox/codec/solutions/v2/componentparser/ConstraintsParser\n*L\n38#1:138,2\n76#1:159\n76#1:160,2\n76#1:165\n50#1:140,15\n58#1:155,3\n50#1:158\n90#1:162,3\n*E\n"})
/* loaded from: classes8.dex */
public final class yr4 extends il<Constraints> {
    public final bo4 c = new bo4(androidx.constraintlayout.widget.Constraints.TAG, Constraints.c);

    /* compiled from: ConstraintsParser.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        public a(String str) {
            Intrinsics.checkNotNullParameter(str, "referencedEntity");
        }
    }

    /* compiled from: ConstraintsParser.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ String $value;
        final /* synthetic */ yr4 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(yr4 yr4, String str) {
            super(0);
            this.this$0 = yr4;
            this.$value = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            this.this$0.f5536a.e.getClass();
            return if3.a("Illegal reference format for 'constraintBorder': '", this.$value, "'");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yr4(c0l c0l) {
        super(c0l);
        Intrinsics.checkNotNullParameter(c0l, "spec");
    }

    @Override // com.oplus.aiunit.vision.yn4
    public final bo4 b() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.yn4
    public final nn4 f() {
        Constraints constraints = new Constraints();
        for (pan pan : this.c.c) {
            String str = pan.f8408a;
            this.f5536a.e.getClass();
            if (Intrinsics.areEqual(str, "slideDirection")) {
                Object obj = pan.a().f2198a;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.cobox.components.Constraints.SlideDirection");
                Intrinsics.checkNotNullParameter((Constraints.SlideDirection) obj, "<set-?>");
            }
        }
        return constraints;
    }

    @Override // com.oplus.aiunit.vision.il
    public final void i(String str, String str2) {
        Object obj;
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "value");
        c0l c0l = this.f5536a;
        c0l.e.getClass();
        if (Intrinsics.areEqual(str, "slideDirection")) {
            c0l.f.getClass();
            boolean z = StringsKt__StringsJVMKt.startsWith$default(str2, "@", false, 2, null);
            bo4 bo4 = this.c;
            if (z) {
                bo4.c.add(il.g(str, str2));
                return;
            }
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
            Constraints.SlideDirection slideDirection = null;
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
            Locale locale = Locale.ROOT;
            String lowerCase = str2.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            c0l.d dVar = c0l.e;
            dVar.getClass();
            String lowerCase2 = "Horizontal".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, lowerCase2)) {
                slideDirection = Constraints.SlideDirection.Horizontal;
            } else {
                dVar.getClass();
                String lowerCase3 = "Vertical".toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                if (Intrinsics.areEqual(lowerCase, lowerCase3)) {
                    slideDirection = Constraints.SlideDirection.Vertical;
                }
            }
            if (slideDirection != null) {
                List<pan> list = bo4.c;
                pan pan = new pan(str);
                pan.b(new b2n(slideDirection, Reflection.getOrCreateKotlinClass(Constraints.SlideDirection.class), false));
                list.add(pan);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:47:0x00db A[LOOP:0: B:5:0x0029->B:47:0x00db, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00ff A[SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.il
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j(java.lang.String r11, java.util.List<java.lang.String> r12) {
        /*
        // Method dump skipped, instructions count: 266
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.yr4.j(java.lang.String, java.util.List):void");
    }
}
