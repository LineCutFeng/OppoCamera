package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Typography;

/* compiled from: BaseReloadAllInfo.kt */
@SourceDebugExtension({"SMAP\nBaseReloadAllInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseReloadAllInfo.kt\ncom/oplus/gallery/business_lib/viewmodel/base/all/BaseReloadAllInfo\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,150:1\n1855#2:151\n1856#2:153\n1855#2,2:154\n1#3:152\n*S KotlinDebug\n*F\n+ 1 BaseReloadAllInfo.kt\ncom/oplus/gallery/business_lib/viewmodel/base/all/BaseReloadAllInfo\n*L\n102#1:151\n102#1:153\n106#1:154,2\n*E\n"})
/* loaded from: classes8.dex */
public class bu1<Data, ViewData> {

    /* renamed from: a  reason: collision with root package name */
    public long f2521a;
    public final List<obb<Data>> b;
    public final List<ViewData> c;
    public int d;
    public final vei e;
    public final vei f;
    public final Lazy g = LazyKt.lazy(b.INSTANCE);
    public final Lazy h = LazyKt.lazy(c.INSTANCE);

    /* compiled from: BaseReloadAllInfo.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $index;
        final /* synthetic */ bu1<Data, ViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, bu1<Data, ViewData> bu1) {
            super(0);
            this.$index = i;
            this.this$0 = bu1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("getModeData:out of index ");
            sb.append(this.$index);
            sb.append(Typography.greater);
            return dic.a(this.this$0.b, sb);
        }
    }

    /* compiled from: BaseReloadAllInfo.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<List<obb<Data>>> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final List<obb<Data>> invoke() {
            return new ArrayList();
        }
    }

    /* compiled from: BaseReloadAllInfo.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<List<ViewData>> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final List<ViewData> invoke() {
            return new ArrayList();
        }
    }

    public bu1(long j, List<obb<Data>> list, List<ViewData> list2, int i, vei vei, vei vei2) {
        Intrinsics.checkNotNullParameter(list, "modelDataList");
        Intrinsics.checkNotNullParameter(list2, "viewDataList");
        Intrinsics.checkNotNullParameter(vei, "visibleRange");
        Intrinsics.checkNotNullParameter(vei2, "activeRange");
        this.f2521a = j;
        this.b = list;
        this.c = list2;
        this.d = i;
        this.e = vei;
        this.f = vei2;
    }

    public final Data a(int i) {
        if (i >= 0) {
            List<obb<Data>> list = this.b;
            if (i < list.size()) {
                obb<Data> obb = list.get(i);
                if (obb != null) {
                    return obb.b;
                }
                return null;
            }
        }
        kg8.s("BaseReloadAllInfo", 3, null, new a(i, this), 4);
        return null;
    }

    public final List<obb<Data>> b() {
        return (List) this.g.getValue();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ReloadAllInfo[ver:");
        sb.append(this.f2521a);
        sb.append(",total:");
        return kj1.a(sb, this.d, ']');
    }
}
