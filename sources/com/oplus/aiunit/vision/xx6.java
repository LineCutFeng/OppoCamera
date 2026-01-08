package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.photoeditor.editingvvm.operating.ResultCode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OperatingExtendDataChecker.kt */
@SourceDebugExtension({"SMAP\nOperatingExtendDataChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OperatingExtendDataChecker.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/EffectChecker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,257:1\n1549#2:258\n1620#2,3:259\n1549#2:262\n1620#2,3:263\n*S KotlinDebug\n*F\n+ 1 OperatingExtendDataChecker.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/EffectChecker\n*L\n208#1:258\n208#1:259,3\n211#1:262\n211#1:263,3\n*E\n"})
/* loaded from: classes10.dex */
public final class xx6 extends aee {
    public static final Lazy<Boolean> b = LazyKt.lazy(a.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public final a0k f12309a;

    /* compiled from: OperatingExtendDataChecker.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_olive", false, 6));
        }
    }

    /* compiled from: OperatingExtendDataChecker.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ List<String> $deviceSupportEffectList;
        final /* synthetic */ List<String> $inputEffectList;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<String> list, List<String> list2) {
            super(0);
            this.$deviceSupportEffectList = list;
            this.$inputEffectList = list2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[check] EffectChecker: deviceSupportEffectList:" + this.$deviceSupportEffectList + ",\n inputEffectList:" + this.$inputEffectList;
        }
    }

    public xx6(a0k a0k) {
        Intrinsics.checkNotNullParameter(a0k, "sessionProxy");
        this.f12309a = a0k;
    }

    @Override // com.oplus.aiunit.vision.aee
    public final oa3 a(List<? extends yde> list) {
        List<com.oplus.gallery.framework.abilities.editing.effect.a> list2;
        List list3;
        eh1 n0;
        Intrinsics.checkNotNullParameter(list, "records");
        a0k a0k = this.f12309a;
        c9a c9a = a0k.b;
        boolean z = true;
        if (c9a == null || (n0 = c9a.n0()) == null || (list2 = n0.a(false, true)) == null) {
            list2 = null;
        } else {
            a0k.h = list2;
        }
        oa3 oa3 = new oa3(ResultCode.SUCCESS, list);
        if (list2 != null) {
            List<com.oplus.gallery.framework.abilities.editing.effect.a> list4 = list2;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
            for (com.oplus.gallery.framework.abilities.editing.effect.a aVar : list4) {
                arrayList.add(aVar.c().b());
            }
            list3 = CollectionsKt.toMutableList((Collection) arrayList);
        } else {
            list3 = null;
        }
        if (list3 != null) {
            ArrayList arrayList2 = new ArrayList();
            if (b.getValue().booleanValue()) {
                AvEffect.a0.f14093a.getClass();
                arrayList2.add(AvEffect.a0.b);
            }
            list3.addAll(arrayList2);
        }
        List<? extends yde> list5 = list;
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
        for (yde yde : list5) {
            arrayList3.add(yde.e());
        }
        if (list3 == null || !list3.containsAll(arrayList3)) {
            z = false;
        }
        if (z) {
            return oa3;
        }
        kg8.s("EffectChecker", 3, null, new b(list3, arrayList3), 4);
        return new oa3(ResultCode.FAIL, CollectionsKt.emptyList());
    }
}
