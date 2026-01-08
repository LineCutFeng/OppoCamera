package com.oplus.aiunit.vision;

import android.location.Address;
import com.oplus.aiunit.vision.iw8;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GeoConfig.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.model.config.allowlist.GeoConfig$convertToLegally$4", f = "GeoConfig.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nGeoConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GeoConfig.kt\ncom/oplus/gallery/business_lib/model/config/allowlist/GeoConfig$convertToLegally$4\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 GeoConfig.kt\ncom/oplus/gallery/business_lib/model/config/allowlist/GeoConfig\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,721:1\n37#2,2:722\n1789#3,2:724\n766#3:728\n857#3,2:729\n766#3:736\n857#3,2:737\n1791#3:742\n591#4,2:726\n593#4,3:731\n591#4,2:734\n593#4,3:739\n1#5:743\n*S KotlinDebug\n*F\n+ 1 GeoConfig.kt\ncom/oplus/gallery/business_lib/model/config/allowlist/GeoConfig$convertToLegally$4\n*L\n329#1:722,2\n333#1:724,2\n347#1:728\n347#1:729,2\n350#1:736\n350#1:737,2\n333#1:742\n345#1:726,2\n345#1:731,3\n348#1:734,2\n348#1:739,3\n*E\n"})
/* loaded from: classes8.dex */
public final class jw8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super eq4>, Object> {
    final /* synthetic */ Address $address;
    int label;

    /* compiled from: GeoConfig.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function2<Integer, String, String> {
        final /* synthetic */ iw8.a $location;
        final /* synthetic */ Lazy<Map<String, String>> $transformMap$delegate;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.Lazy<? extends java.util.Map<java.lang.String, java.lang.String>> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(iw8.a aVar, Lazy<? extends Map<String, String>> lazy) {
            super(2);
            this.$location = aVar;
            this.$transformMap$delegate = lazy;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ String invoke(Integer num, String str) {
            return invoke(num.intValue(), str);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:16:0x003c, code lost:
            if (r7 != false) goto L_0x003f;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.String invoke(int r7, java.lang.String r8) {
            /*
                r6 = this;
                com.oplus.aiunit.vision.iw8$a r0 = r6.$location
                r1 = 1
                r2 = 0
                if (r8 == 0) goto L_0x000f
                int r3 = r8.length()
                if (r3 != 0) goto L_0x000d
                goto L_0x000f
            L_0x000d:
                r3 = r2
                goto L_0x0010
            L_0x000f:
                r3 = r1
            L_0x0010:
                r4 = 124(0x7c, float:1.74E-43)
                java.lang.String r5 = "|"
                if (r3 != 0) goto L_0x003f
                java.lang.String r0 = r0.e
                if (r0 == 0) goto L_0x003b
                com.oplus.aiunit.vision.iw8 r3 = com.oplus.aiunit.vision.iw8.j
                java.lang.String r7 = java.lang.String.valueOf(r7)
                r3.getClass()
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>(r5)
                r3.append(r7)
                r3.append(r4)
                java.lang.String r7 = r3.toString()
                boolean r7 = kotlin.text.StringsKt.e(r0, r7)
                if (r7 != r1) goto L_0x003b
                r7 = r1
                goto L_0x003c
            L_0x003b:
                r7 = r2
            L_0x003c:
                if (r7 != 0) goto L_0x003f
                goto L_0x0040
            L_0x003f:
                r1 = r2
            L_0x0040:
                r7 = 0
                if (r1 == 0) goto L_0x0044
                goto L_0x0045
            L_0x0044:
                r8 = r7
            L_0x0045:
                if (r8 == 0) goto L_0x00d3
                com.oplus.aiunit.vision.iw8$a r0 = r6.$location
                kotlin.Lazy<java.util.Map<java.lang.String, java.lang.String>> r6 = r6.$transformMap$delegate
                java.lang.String r1 = r0.d
                if (r1 == 0) goto L_0x00d2
                com.oplus.aiunit.vision.iw8 r1 = com.oplus.aiunit.vision.iw8.j
                r1.getClass()
                java.lang.String r1 = "<this>"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r1)
                java.lang.String r1 = "\\"
                java.lang.String r2 = "\\\\"
                java.lang.String r1 = kotlin.text.StringsKt.C(r8, r1, r2)
                java.lang.String r2 = "\\|"
                java.lang.String r1 = kotlin.text.StringsKt.C(r1, r5, r2)
                java.lang.String r2 = "-"
                java.lang.String r3 = "\\-"
                java.lang.String r1 = kotlin.text.StringsKt.C(r1, r2, r3)
                java.lang.String r1 = com.oplus.aiunit.vision.gc7.a(r5, r1, r4)
                java.lang.String r0 = r0.b
                boolean r0 = kotlin.text.StringsKt.e(r0, r1)
                if (r0 == 0) goto L_0x00d2
                java.util.Map r6 = com.oplus.aiunit.vision.jw8.access$invokeSuspend$lambda$5$lambda$0(r6)
                java.lang.String r8 = "transformMap"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r8)
                android.content.Context r8 = com.oplus.aiunit.vision.zt4.f13129a
                java.lang.String r0 = "context"
                if (r8 == 0) goto L_0x008c
                goto L_0x0090
            L_0x008c:
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                r8 = r7
            L_0x0090:
                java.util.Locale r8 = com.oplus.aiunit.vision.xxb.a(r8)
                java.lang.String r1 = r8.toLanguageTag()
                java.lang.Object r1 = r6.get(r1)
                java.lang.String r1 = (java.lang.String) r1
                if (r1 != 0) goto L_0x00d0
                android.content.Context r1 = com.oplus.aiunit.vision.zt4.f13129a
                if (r1 == 0) goto L_0x00a5
                goto L_0x00a9
            L_0x00a5:
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                r1 = r7
            L_0x00a9:
                boolean r0 = com.oplus.aiunit.vision.xxb.k(r1)
                if (r0 == 0) goto L_0x00b8
                java.lang.String r7 = "zh-Hant"
                java.lang.Object r7 = r6.get(r7)
                java.lang.String r7 = (java.lang.String) r7
            L_0x00b8:
                if (r7 != 0) goto L_0x00d3
                java.lang.String r7 = r8.getLanguage()
                java.lang.Object r7 = r6.get(r7)
                java.lang.String r7 = (java.lang.String) r7
                if (r7 != 0) goto L_0x00d3
                java.lang.String r7 = "en"
                java.lang.Object r6 = r6.get(r7)
                r7 = r6
                java.lang.String r7 = (java.lang.String) r7
                goto L_0x00d3
            L_0x00d0:
                r7 = r1
                goto L_0x00d3
            L_0x00d2:
                r7 = r8
            L_0x00d3:
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jw8.a.invoke(int, java.lang.String):java.lang.String");
        }
    }

    /* compiled from: GeoConfig.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Map<String, ? extends String>> {
        final /* synthetic */ iw8.a $location;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(iw8.a aVar) {
            super(0);
            this.$location = aVar;
        }

        /* Return type fixed from 'java.util.Map<java.lang.String, java.lang.String>' to match base method */
        /* JADX WARNING: Removed duplicated region for block: B:26:0x0095  */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.util.Map<java.lang.String, ? extends java.lang.String> invoke() {
            /*
                r6 = this;
                com.oplus.aiunit.vision.iw8$a r6 = r6.$location
                r6.getClass()
                java.util.Map r0 = kotlin.collections.MapsKt.createMapBuilder()
                kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: all -> 0x0084
                java.lang.String r6 = r6.d     // Catch: all -> 0x0084
                if (r6 == 0) goto L_0x007e
                java.util.regex.Pattern r1 = com.oplus.aiunit.vision.iw8.l     // Catch: all -> 0x0084
                java.lang.String r2 = "access$getREGEX_SPLIT$p(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)     // Catch: all -> 0x0084
                java.util.List r6 = kotlin.text.StringsKt.H(r6, r1)     // Catch: all -> 0x0084
                if (r6 == 0) goto L_0x007e
                java.lang.Iterable r6 = (java.lang.Iterable) r6     // Catch: all -> 0x0084
                java.util.ArrayList r1 = new java.util.ArrayList     // Catch: all -> 0x0084
                r1.<init>()     // Catch: all -> 0x0084
                java.util.Iterator r6 = r6.iterator()     // Catch: all -> 0x0084
            L_0x0027:
                boolean r2 = r6.hasNext()     // Catch: all -> 0x0084
                r3 = 0
                r4 = 1
                if (r2 == 0) goto L_0x0043
                java.lang.Object r2 = r6.next()     // Catch: all -> 0x0084
                r5 = r2
                java.lang.String r5 = (java.lang.String) r5     // Catch: all -> 0x0084
                int r5 = r5.length()     // Catch: all -> 0x0084
                if (r5 <= 0) goto L_0x003d
                r3 = r4
            L_0x003d:
                if (r3 == 0) goto L_0x0027
                r1.add(r2)     // Catch: all -> 0x0084
                goto L_0x0027
            L_0x0043:
                java.util.Iterator r6 = r1.iterator()     // Catch: all -> 0x0084
            L_0x0047:
                boolean r1 = r6.hasNext()     // Catch: all -> 0x0084
                if (r1 == 0) goto L_0x007b
                java.lang.Object r1 = r6.next()     // Catch: all -> 0x0084
                java.lang.String r1 = (java.lang.String) r1     // Catch: all -> 0x0084
                java.util.regex.Pattern r2 = com.oplus.aiunit.vision.iw8.k     // Catch: all -> 0x0084
                java.lang.String r5 = "access$getREGEX_CONNECT$p(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r5)     // Catch: all -> 0x0084
                java.util.List r1 = kotlin.text.StringsKt.H(r1, r2)     // Catch: all -> 0x0084
                com.oplus.aiunit.vision.iw8 r2 = com.oplus.aiunit.vision.iw8.j     // Catch: all -> 0x0084
                java.lang.Object r5 = r1.get(r3)     // Catch: all -> 0x0084
                java.lang.String r5 = (java.lang.String) r5     // Catch: all -> 0x0084
                r2.getClass()     // Catch: all -> 0x0084
                java.lang.String r2 = com.oplus.aiunit.vision.iw8.r(r5)     // Catch: all -> 0x0084
                java.lang.Object r1 = r1.get(r4)     // Catch: all -> 0x0084
                java.lang.String r1 = (java.lang.String) r1     // Catch: all -> 0x0084
                java.lang.String r1 = com.oplus.aiunit.vision.iw8.r(r1)     // Catch: all -> 0x0084
                r0.put(r2, r1)     // Catch: all -> 0x0084
                goto L_0x0047
            L_0x007b:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0084
                goto L_0x007f
            L_0x007e:
                r6 = 0
            L_0x007f:
                java.lang.Object r6 = kotlin.Result.m99constructorimpl(r6)     // Catch: all -> 0x0084
                goto L_0x008f
            L_0x0084:
                r6 = move-exception
                kotlin.Result$Companion r1 = kotlin.Result.Companion
                java.lang.Object r6 = kotlin.ResultKt.createFailure(r6)
                java.lang.Object r6 = kotlin.Result.m99constructorimpl(r6)
            L_0x008f:
                java.lang.Throwable r6 = kotlin.Result.m102exceptionOrNullimpl(r6)
                if (r6 == 0) goto L_0x009d
                java.lang.String r1 = "GeoConfig"
                java.lang.String r2 = "toTransformMap: "
                com.oplus.aiunit.vision.kg8.o(r1, r2, r6)
            L_0x009d:
                java.util.Map r6 = kotlin.collections.MapsKt.build(r0)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jw8.b.invoke():java.util.Map");
        }
    }

    /* compiled from: GeoConfig.kt */
    @SourceDebugExtension({"SMAP\nGeoConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GeoConfig.kt\ncom/oplus/gallery/business_lib/model/config/allowlist/GeoConfig$convertToLegally$4$configAddress$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,721:1\n1#2:722\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function2<Integer, String, String> {
        public static final c INSTANCE = new c();

        public c() {
            super(2);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ String invoke(Integer num, String str) {
            return invoke(num.intValue(), str);
        }

        public final String invoke(int i, String str) {
            if (true ^ (str == null || str.length() == 0)) {
                return str;
            }
            return null;
        }
    }

    /* compiled from: GeoConfig.kt */
    @SourceDebugExtension({"SMAP\nGeoConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GeoConfig.kt\ncom/oplus/gallery/business_lib/model/config/allowlist/GeoConfig$convertToLegally$4$configAddress$defaultAddress$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,721:1\n1#2:722\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function2<Integer, String, String> {
        public static final d INSTANCE = new d();

        public d() {
            super(2);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ String invoke(Integer num, String str) {
            return invoke(num.intValue(), str);
        }

        public final String invoke(int i, String str) {
            if (true ^ (str == null || str.length() == 0)) {
                return str;
            }
            return null;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jw8(Address address, Continuation<? super jw8> continuation) {
        super(2, continuation);
        this.$address = address;
    }

    /* access modifiers changed from: private */
    public static final Map<String, String> invokeSuspend$lambda$5$lambda$0(Lazy<? extends Map<String, String>> lazy) {
        return (Map) lazy.getValue();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new jw8(this.$address, continuation);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r15v25, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r15v29, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r15v34, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r15v39, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r11v13, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Can't wrap try/catch for region: R(28:96|(1:99)|100|(2:183|101)|(2:103|(24:105|(5:108|(1:110)(1:111)|(3:189|113|192)(1:191)|190|106)|188|115|(1:117)|118|121|(1:123)|124|(1:126)|(1:128)|181|129|(2:131|(12:133|(5:136|(1:138)(1:139)|(3:194|141|197)(1:196)|195|134)|193|143|(1:145)(1:146)|147|150|(1:152)|153|(1:155)|(1:187)(2:157|186)|158))|142|143|(0)(0)|147|150|(0)|153|(0)|(0)(0)|158))|114|115|(0)|118|121|(0)|124|(0)|(0)|181|129|(0)|142|143|(0)(0)|147|150|(0)|153|(0)|(0)(0)|158|94) */
    /* JADX WARNING: Code restructure failed: missing block: B:148:0x03d6, code lost:
        r15 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:0x03d7, code lost:
        r6 = kotlin.Result.Companion;
        r15 = kotlin.Result.m99constructorimpl(kotlin.ResultKt.createFailure(r15));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x015e, code lost:
        if (r5 == false) goto L_0x0160;
     */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x0365  */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x037f  */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x0388  */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x038c  */
    /* JADX WARNING: Removed duplicated region for block: B:131:0x0396 A[Catch: all -> 0x03d6, TryCatch #0 {all -> 0x03d6, blocks: (B:129:0x038d, B:131:0x0396, B:133:0x03a1, B:134:0x03ac, B:136:0x03b2, B:141:0x03c4, B:143:0x03c9, B:147:0x03d1), top: B:181:0x038d }] */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x03cf  */
    /* JADX WARNING: Removed duplicated region for block: B:146:0x03d0  */
    /* JADX WARNING: Removed duplicated region for block: B:152:0x03e7  */
    /* JADX WARNING: Removed duplicated region for block: B:155:0x03f0  */
    /* JADX WARNING: Removed duplicated region for block: B:157:0x03f4  */
    /* JADX WARNING: Removed duplicated region for block: B:187:0x03f5 A[SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
        // Method dump skipped, instructions count: 1221
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jw8.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super eq4> continuation) {
        return ((jw8) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
