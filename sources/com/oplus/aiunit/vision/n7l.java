package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* compiled from: StateChangeObserver.kt */
@SourceDebugExtension({"SMAP\nStateChangeObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StateChangeObserver.kt\ncom/oplus/gallery/business_lib/timeline/view/StateChangeProcessor\n+ 2 Delegates.kt\nkotlin/properties/Delegates\n*L\n1#1,78:1\n33#2,3:79\n33#2,3:82\n33#2,3:85\n33#2,3:88\n*S KotlinDebug\n*F\n+ 1 StateChangeObserver.kt\ncom/oplus/gallery/business_lib/timeline/view/StateChangeProcessor\n*L\n33#1:79,3\n40#1:82,3\n45#1:85,3\n50#1:88,3\n*E\n"})
/* loaded from: classes8.dex */
public final class n7l implements m7l {
    public static final /* synthetic */ KProperty<Object>[] f = {it1.a(n7l.class, "selectModeSpec", "getSelectModeSpec()I", 0), it1.a(n7l.class, "isCheckBoxAnimEnable", "isCheckBoxAnimEnable()Z", 0), it1.a(n7l.class, "isMaskVisible", "isMaskVisible()Z", 0), it1.a(n7l.class, "isRTLMode", "isRTLMode()Z", 0)};

    /* renamed from: a  reason: collision with root package name */
    public l7l f7475a;
    public final a b = new a(Integer.valueOf(rmn.d(false, true, false, 12)), this);
    public final b c = new b(Boolean.TRUE, this);
    public final c d;
    public final d e;

    /* compiled from: Delegates.kt */
    @SourceDebugExtension({"SMAP\nDelegates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delegates.kt\nkotlin/properties/Delegates$observable$1\n+ 2 StateChangeObserver.kt\ncom/oplus/gallery/business_lib/timeline/view/StateChangeProcessor\n*L\n1#1,73:1\n36#2,3:74\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends ObservableProperty<Integer> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ n7l f7476a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Integer num, n7l n7l) {
            super(num);
            this.f7476a = n7l;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, Integer num, Integer num2) {
            l7l l7l;
            Intrinsics.checkNotNullParameter(kProperty, "property");
            if (num.intValue() != num2.intValue() && (l7l = this.f7476a.f7475a) != null) {
                l7l.a();
            }
        }
    }

    /* compiled from: Delegates.kt */
    @SourceDebugExtension({"SMAP\nDelegates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delegates.kt\nkotlin/properties/Delegates$observable$1\n+ 2 StateChangeObserver.kt\ncom/oplus/gallery/business_lib/timeline/view/StateChangeProcessor\n*L\n1#1,73:1\n41#2,3:74\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b extends ObservableProperty<Boolean> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ n7l f7477a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Boolean bool, n7l n7l) {
            super(bool);
            this.f7477a = n7l;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, Boolean bool, Boolean bool2) {
            l7l l7l;
            Intrinsics.checkNotNullParameter(kProperty, "property");
            if (bool.booleanValue() != bool2.booleanValue() && (l7l = this.f7477a.f7475a) != null) {
                l7l.c();
            }
        }
    }

    /* compiled from: Delegates.kt */
    @SourceDebugExtension({"SMAP\nDelegates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delegates.kt\nkotlin/properties/Delegates$observable$1\n+ 2 StateChangeObserver.kt\ncom/oplus/gallery/business_lib/timeline/view/StateChangeProcessor\n*L\n1#1,73:1\n46#2,3:74\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class c extends ObservableProperty<Boolean> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ n7l f7478a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Boolean bool, n7l n7l) {
            super(bool);
            this.f7478a = n7l;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, Boolean bool, Boolean bool2) {
            l7l l7l;
            Intrinsics.checkNotNullParameter(kProperty, "property");
            if (bool.booleanValue() != bool2.booleanValue() && (l7l = this.f7478a.f7475a) != null) {
                l7l.d();
            }
        }
    }

    /* compiled from: Delegates.kt */
    @SourceDebugExtension({"SMAP\nDelegates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delegates.kt\nkotlin/properties/Delegates$observable$1\n+ 2 StateChangeObserver.kt\ncom/oplus/gallery/business_lib/timeline/view/StateChangeProcessor\n*L\n1#1,73:1\n51#2,3:74\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class d extends ObservableProperty<Boolean> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ n7l f7479a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Boolean bool, n7l n7l) {
            super(bool);
            this.f7479a = n7l;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, Boolean bool, Boolean bool2) {
            l7l l7l;
            Intrinsics.checkNotNullParameter(kProperty, "property");
            boolean booleanValue = bool2.booleanValue();
            if (bool.booleanValue() != booleanValue && (l7l = this.f7479a.f7475a) != null) {
                l7l.b(booleanValue);
            }
        }
    }

    public n7l() {
        Delegates delegates = Delegates.INSTANCE;
        Boolean bool = Boolean.FALSE;
        this.d = new c(bool, this);
        this.e = new d(bool, this);
    }

    @Override // com.oplus.aiunit.vision.m7l
    public final void a(int i) {
        this.b.setValue(this, f[0], Integer.valueOf(i));
    }

    @Override // com.oplus.aiunit.vision.m7l
    public final void b() {
        l7l l7l = this.f7475a;
        if (l7l != null) {
            l7l.e();
        }
    }

    @Override // com.oplus.aiunit.vision.m7l
    public final void c(boolean z) {
        this.d.setValue(this, f[2], Boolean.valueOf(z));
    }

    @Override // com.oplus.aiunit.vision.m7l
    public final void d(boolean z) {
        this.c.setValue(this, f[1], Boolean.valueOf(z));
    }

    @Override // com.oplus.aiunit.vision.m7l
    public final void e(boolean z) {
        this.e.setValue(this, f[3], Boolean.valueOf(z));
    }
}
