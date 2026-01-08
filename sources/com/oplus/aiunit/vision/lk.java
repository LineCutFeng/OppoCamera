package com.oplus.aiunit.vision;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.codec.language.Soundex;

/* compiled from: IAdapterConfigProvider.kt */
@SourceDebugExtension({"SMAP\nIAdapterConfigProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IAdapterConfigProvider.kt\ncom/oplus/gallery/standard_lib/baselist/adapter/config/AbsAdapterConfigProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,101:1\n1864#2,3:102\n*S KotlinDebug\n*F\n+ 1 IAdapterConfigProvider.kt\ncom/oplus/gallery/standard_lib/baselist/adapter/config/AbsAdapterConfigProvider\n*L\n78#1:102,3\n*E\n"})
/* loaded from: classes10.dex */
public abstract class lk implements e2a {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f6806a = LazyKt.lazy(new a(this));

    /* compiled from: IAdapterConfigProvider.kt */
    @SourceDebugExtension({"SMAP\nIAdapterConfigProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IAdapterConfigProvider.kt\ncom/oplus/gallery/standard_lib/baselist/adapter/config/AbsAdapterConfigProvider$allViewTypes$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,101:1\n1#2:102\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<List<Integer>> {
        final /* synthetic */ lk this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(lk lkVar) {
            super(0);
            this.this$0 = lkVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final List<Integer> invoke() {
            int size = this.this$0.d().size();
            ArrayList arrayList = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                arrayList.add(Integer.valueOf(i));
            }
            return arrayList;
        }
    }

    @Override // com.oplus.aiunit.vision.e2a
    public final gy1 a(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (i >= 0 && d().size() > i) {
            gy1<T, ?> gy1 = ((dbb) d().get(i)).b;
            Intrinsics.checkNotNull(gy1, "null cannot be cast to non-null type T of com.oplus.gallery.standard_lib.baselist.adapter.config.AbsAdapterConfigProvider.getViewDataBinding");
            return gy1;
        } else if (!d().isEmpty()) {
            kg8.H("AbsAdapterConfigProvider", 3, new mk(i, this));
            gy1<T, ?> gy12 = ((dbb) d().get(0)).b;
            Intrinsics.checkNotNull(gy12, "null cannot be cast to non-null type T of com.oplus.gallery.standard_lib.baselist.adapter.config.AbsAdapterConfigProvider.getViewDataBinding");
            return gy12;
        } else {
            throw new IllegalArgumentException("Not found Binding,setup config pls,type:" + i + Soundex.SILENT_MARKER + d().size() + ' ' + getClass().getSimpleName());
        }
    }

    @Override // com.oplus.aiunit.vision.e2a
    public int b(int i, uln uln, int i2) {
        return 1;
    }

    @Override // com.oplus.aiunit.vision.e2a
    public final <T extends uln> int c(T t) {
        if (t == null) {
            return 0;
        }
        int i = 0;
        for (Object obj : d()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (Intrinsics.areEqual(t.getClass(), ((dbb) obj).f3182a)) {
                return i;
            }
            i = i2;
        }
        return 0;
    }

    public abstract ArrayList d();
}
