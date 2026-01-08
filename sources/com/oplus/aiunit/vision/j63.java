package com.oplus.aiunit.vision;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CardCaseSceneIdConfig.kt */
@SourceDebugExtension({"SMAP\nCardCaseSceneIdConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardCaseSceneIdConfig.kt\ncom/oplus/gallery/business_lib/cardcase/config/CardCaseSceneIdConfig\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,189:1\n1611#2:190\n1855#2:191\n1856#2:194\n1612#2:195\n1#3:192\n1#3:193\n*S KotlinDebug\n*F\n+ 1 CardCaseSceneIdConfig.kt\ncom/oplus/gallery/business_lib/cardcase/config/CardCaseSceneIdConfig\n*L\n183#1:190\n183#1:191\n183#1:194\n183#1:195\n183#1:193\n*E\n"})
/* loaded from: classes8.dex */
public final class j63 {
    public static final HashSet<String> b;
    public static final HashSet<String> c;
    public static final HashSet<String> d;
    public static volatile boolean e;

    /* renamed from: a  reason: collision with root package name */
    public static final j63 f5769a = new j63();
    public static final HashSet<Integer> f = new HashSet<>();
    public static final HashSet<Integer> g = new HashSet<>();
    public static final HashSet<Integer> h = new HashSet<>();
    public static final HashSet<Integer> i = new HashSet<>();

    static {
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add("身份证");
        hashSet.add("户口本");
        hashSet.add("毕业证");
        hashSet.add("行驶证");
        hashSet.add("营业执照");
        hashSet.add("工牌");
        hashSet.add("社保卡");
        hashSet.add("学位证");
        hashSet.add("准考证");
        hashSet.add("学生证");
        hashSet.add("出生证明");
        hashSet.add("房产证");
        hashSet.add("港澳通行证");
        hashSet.add("结婚证");
        hashSet.add("驾驶证");
        hashSet.add("离婚证");
        hashSet.add("护照");
        hashSet.add("证件照");
        b = hashSet;
        HashSet<String> hashSet2 = new HashSet<>();
        hashSet2.add("银行卡");
        c = hashSet2;
        HashSet<String> hashSet3 = new HashSet<>();
        hashSet3.add("机票");
        hashSet3.add("车票");
        hashSet3.add("发票");
        hashSet3.add("收据");
        d = hashSet3;
    }

    public static final void a(HashSet hashSet, Function1 function1) {
        boolean z;
        HashSet hashSet2 = new HashSet();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Integer valueOf = Integer.valueOf(zhb.d((String) it.next()));
            if (valueOf.intValue() != -1) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                valueOf = null;
            }
            if (valueOf != null) {
                hashSet2.add(valueOf);
            }
        }
        function1.invoke(hashSet2);
    }

    public final synchronized void b() {
        qi8.b("CardCaseSceneIConfig.checkInit", a.INSTANCE);
    }

    /* compiled from: CardCaseSceneIdConfig.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            if (!j63.e) {
                long currentTimeMillis = System.currentTimeMillis();
                s6o.b();
                if (!ps7.j()) {
                    j63 j63 = j63.f5769a;
                    j63.e = true;
                    kg8.e("CardCaseSceneIConfig", "checkInit no isSupportCardCase", null);
                } else if (!zhb.g) {
                    kg8.e("CardCaseSceneIConfig", "checkInit LabelDictionary have not loaded yet", null);
                } else {
                    j63.a(j63.b, C0266a.INSTANCE);
                    j63.a(j63.c, b.INSTANCE);
                    j63.a(j63.d, c.INSTANCE);
                    xn.c(currentTimeMillis, new StringBuilder("initCardCaseSceneIdSet end total cost time = "), "CardCaseSceneIConfig", null);
                    j63.e = true;
                }
            }
        }

        /* compiled from: CardCaseSceneIdConfig.kt */
        /* renamed from: com.oplus.aiunit.vision.j63$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0266a extends Lambda implements Function1<Set<? extends Integer>, Unit> {
            public static final C0266a INSTANCE = new C0266a();

            public C0266a() {
                super(1);
            }

            public final void invoke(Set<Integer> set) {
                Intrinsics.checkNotNullParameter(set, "it");
                j63.f.addAll(set);
                j63.i.addAll(set);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Set<? extends Integer> set) {
                invoke((Set<Integer>) set);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: CardCaseSceneIdConfig.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function1<Set<? extends Integer>, Unit> {
            public static final b INSTANCE = new b();

            public b() {
                super(1);
            }

            public final void invoke(Set<Integer> set) {
                Intrinsics.checkNotNullParameter(set, "it");
                j63.g.addAll(set);
                j63.i.addAll(set);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Set<? extends Integer> set) {
                invoke((Set<Integer>) set);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: CardCaseSceneIdConfig.kt */
        /* loaded from: classes8.dex */
        public static final class c extends Lambda implements Function1<Set<? extends Integer>, Unit> {
            public static final c INSTANCE = new c();

            public c() {
                super(1);
            }

            public final void invoke(Set<Integer> set) {
                Intrinsics.checkNotNullParameter(set, "it");
                j63.h.addAll(set);
                j63.i.addAll(set);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Set<? extends Integer> set) {
                invoke((Set<Integer>) set);
                return Unit.INSTANCE;
            }
        }
    }
}
