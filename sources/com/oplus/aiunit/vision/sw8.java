package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: GeoSceneLimitProcessor.kt */
@SourceDebugExtension({"SMAP\nGeoSceneLimitProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GeoSceneLimitProcessor.kt\ncom/oplus/gallery/business_lib/model/data/location/service/GeoSceneLimitProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,219:1\n1855#2:220\n1856#2:222\n1#3:221\n*S KotlinDebug\n*F\n+ 1 GeoSceneLimitProcessor.kt\ncom/oplus/gallery/business_lib/model/data/location/service/GeoSceneLimitProcessor\n*L\n113#1:220\n113#1:222\n*E\n"})
/* loaded from: classes8.dex */
public final class sw8 implements uka {

    /* renamed from: a  reason: collision with root package name */
    public boolean f10116a;
    public boolean b = true;
    public boolean c = true;
    public final Lazy d = LazyKt.lazy(d.INSTANCE);

    /* compiled from: GeoSceneLimitProcessor.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ sw8 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(sw8 sw8) {
            super(0);
            this.this$0 = sw8;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "init: isAppForeground=" + this.this$0.c;
        }
    }

    /* compiled from: GeoSceneLimitProcessor.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "checkGeoServiceDisabledBeforeRunJob = true";
        }
    }

    /* compiled from: GeoSceneLimitProcessor.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ ArrayList<uka> $receivers;
        final /* synthetic */ int $scene;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i, ArrayList<uka> arrayList) {
            super(0);
            this.$scene = i;
            this.$receivers = arrayList;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("dispatch: scene=");
            sb.append(this.$scene);
            sb.append(" size=");
            return z53.b(this.$receivers, sb);
        }
    }

    /* compiled from: GeoSceneLimitProcessor.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<HashSet<uka>> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HashSet<uka> invoke() {
            return new HashSet<>();
        }
    }

    public sw8() {
        kg8.i("GeoSceneLimitProcessor", new a(this), 2);
        Lazy lazy = jfj.f5878a;
        Intrinsics.checkNotNullParameter(this, "receiver");
        ((HashSet) jfj.f5878a.getValue()).add(this);
    }

    @Override // com.oplus.aiunit.vision.uka
    public final int a() {
        return 63;
    }

    @Override // com.oplus.aiunit.vision.uka
    public final void b(int i) {
        y41 y41 = y41.f12395a;
        if (i == 1) {
            this.c = true;
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41, tfj.b(Dispatchers.INSTANCE), null, new zw8(this, null), 2, null);
        } else if (i == 2) {
            this.b = false;
        } else if (i == 4) {
            this.b = true;
        } else if (i == 8) {
            Job unused2 = BuildersKt__Builders_commonKt.launch$default(y41, tfj.h(Dispatchers.INSTANCE), null, new yw8(this, null), 2, null);
        } else if (i == 16) {
            this.c = true;
        } else if (i == 32) {
            this.c = false;
        }
        d(i);
    }

    public final boolean c() {
        if (e()) {
            return true;
        }
        if (!mfj.a(this.c)) {
            return false;
        }
        kg8.i("GeoSceneLimitProcessor", b.INSTANCE, 2);
        this.f10116a = true;
        return true;
    }

    public final void d(int i) {
        boolean z;
        ArrayList arrayList = new ArrayList((HashSet) this.d.getValue());
        kg8.i("GeoSceneLimitProcessor", new c(i, arrayList), 2);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            uka uka = (uka) it.next();
            Integer valueOf = Integer.valueOf(uka.a());
            int intValue = valueOf.intValue();
            if ((intValue & i) == i || intValue == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                valueOf = null;
            }
            if (valueOf != null) {
                valueOf.intValue();
                uka.b(i);
            }
        }
    }

    public final boolean e() {
        if (!this.b || this.f10116a) {
            return true;
        }
        return false;
    }
}
