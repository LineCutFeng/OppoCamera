package com.oplus.gallery.business_lib.viewmodel.base;

import androidx.recyclerview.widget.DiffUtil;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.ci8;
import com.oplus.aiunit.vision.cq;
import com.oplus.aiunit.vision.fu1;
import com.oplus.aiunit.vision.gq;
import com.oplus.aiunit.vision.gu1;
import com.oplus.aiunit.vision.hu1;
import com.oplus.aiunit.vision.iu1;
import com.oplus.aiunit.vision.ju1;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ku1;
import com.oplus.aiunit.vision.lu1;
import com.oplus.aiunit.vision.mu1;
import com.oplus.aiunit.vision.nu1;
import com.oplus.aiunit.vision.obb;
import com.oplus.aiunit.vision.ou1;
import com.oplus.aiunit.vision.pu1;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.tgc;
import com.oplus.aiunit.vision.vei;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* compiled from: BaseReloadTask.kt */
@SourceDebugExtension({"SMAP\nBaseReloadTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseReloadTask.kt\ncom/oplus/gallery/business_lib/viewmodel/base/BaseReloadTask\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,271:1\n1#2:272\n1855#3,2:273\n1855#3,2:275\n*S KotlinDebug\n*F\n+ 1 BaseReloadTask.kt\ncom/oplus/gallery/business_lib/viewmodel/base/BaseReloadTask\n*L\n164#1:273,2\n167#1:275,2\n*E\n"})
/* loaded from: classes8.dex */
public abstract class BaseReloadTask<Data, ViewData> extends cq<Data, ViewData> {
    public final a<Data, ViewData> p;
    public int q;
    public final vei r = new vei(-1, -1);
    public final ArrayList s = new ArrayList();

    /* compiled from: BaseReloadTask.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0014\u0018\u0000*\u0004\b\u0002\u0010\u00012\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00020\u00030\u0002¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/business_lib/viewmodel/base/BaseReloadTask$DiffCallback;", "Data", "Lcom/oplus/gallery/business_lib/viewmodel/base/BaseDiffCallback;", "Lcom/oplus/aiunit/vision/obb;", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes8.dex */
    public static class DiffCallback<Data> extends BaseDiffCallback<obb<Data>> {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public DiffCallback(ArrayList arrayList, ArrayList arrayList2) {
            super(arrayList, arrayList2);
            Intrinsics.checkNotNullParameter(arrayList, "oldList");
            Intrinsics.checkNotNullParameter(arrayList2, "newList");
        }

        @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseDiffCallback, androidx.recyclerview.widget.DiffUtil.Callback
        public boolean areItemsTheSame(int i, int i2) {
            return Intrinsics.areEqual(((obb) this.f13730a.get(i)).b, ((obb) this.b.get(i2)).b);
        }
    }

    /* compiled from: BaseReloadTask.kt */
    /* loaded from: classes8.dex */
    public interface a<Data, ViewData> {
        void onDataLoaded(cq<Data, ViewData> cqVar, int i, Data data);

        void onReloadFinish(cq<Data, ViewData> cqVar, fu1<Data, ViewData> fu1, SectionDiffer<Data> sectionDiffer);

        void onReloadStart(cq<Data, ViewData> cqVar);
    }

    /* compiled from: BaseReloadTask.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ fu1<Data, ViewData> $result;
        final /* synthetic */ BaseReloadTask<Data, ViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(BaseReloadTask<Data, ViewData> baseReloadTask, fu1<Data, ViewData> fu1) {
            super(0);
            this.this$0 = baseReloadTask;
            this.$result = fu1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            SectionDiffer<Data> sectionDiffer;
            BaseReloadTask<Data, ViewData> baseReloadTask = this.this$0;
            a<Data, ViewData> aVar = baseReloadTask.p;
            if (aVar != null) {
                fu1<Data, ViewData> fu1 = this.$result;
                fu1<Data, ViewData> fu12 = baseReloadTask.k;
                if (fu12.d == -1) {
                    kg8.H("BaseReloadTask", 3, new gu1(baseReloadTask));
                } else {
                    ArrayList arrayList = baseReloadTask.s;
                    if (!arrayList.isEmpty() || baseReloadTask.q == 0) {
                        ArrayList arrayList2 = new ArrayList();
                        vei vei = baseReloadTask.r;
                        if (vei.c()) {
                            kg8.c(baseReloadTask.t(), 3, new hu1(vei));
                            arrayList.clear();
                        } else {
                            int coerceAtMost = RangesKt.coerceAtMost(vei.b, fu12.l - 1);
                            int i = vei.f11210a;
                            if (i <= coerceAtMost) {
                                while (true) {
                                    obb<Data> b = fu12.b(i);
                                    if (b == null) {
                                        b = baseReloadTask.w();
                                    }
                                    if (b != null) {
                                        arrayList2.add(b);
                                    }
                                    if (i == coerceAtMost) {
                                        break;
                                    }
                                    i++;
                                }
                            }
                            kg8.c(baseReloadTask.t(), 3, new iu1(vei, coerceAtMost, baseReloadTask, arrayList2));
                            if (bi8.f2380a ? ((Boolean) ci8.v.getValue()).booleanValue() : false) {
                                kg8.c("BaseReloadTask", 3, ju1.INSTANCE);
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    kg8.c("BaseReloadTask", 3, new ku1((obb) it.next()));
                                }
                                Iterator it2 = arrayList2.iterator();
                                while (it2.hasNext()) {
                                    kg8.c("BaseReloadTask", 3, new lu1((obb) it2.next()));
                                }
                                kg8.c("BaseReloadTask", 3, mu1.INSTANCE);
                            }
                            SectionDiffer<Data> sectionDiffer2 = new SectionDiffer<>(baseReloadTask.m, vei.f11210a, fu12.i.e(), fu12.l, baseReloadTask.q);
                            sectionDiffer2.a(baseReloadTask.v(arrayList, arrayList2));
                            arrayList.clear();
                            sectionDiffer = sectionDiffer2;
                            aVar.onReloadFinish(baseReloadTask, fu1, sectionDiffer);
                        }
                    }
                }
                sectionDiffer = null;
                aVar.onReloadFinish(baseReloadTask, fu1, sectionDiffer);
            }
        }
    }

    /* compiled from: BaseReloadTask.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ BaseReloadTask<Data, ViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(BaseReloadTask<Data, ViewData> baseReloadTask) {
            super(0);
            this.this$0 = baseReloadTask;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            BaseReloadTask<Data, ViewData> baseReloadTask = this.this$0;
            a<Data, ViewData> aVar = baseReloadTask.p;
            if (aVar != null) {
                aVar.onReloadStart(baseReloadTask);
            }
        }
    }

    /* compiled from: BaseReloadTask.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<fu1<Data, ViewData>> {
        final /* synthetic */ BaseReloadTask<Data, ViewData> this$0;

        /* compiled from: BaseReloadTask.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ BaseReloadTask<Data, ViewData> this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(BaseReloadTask<Data, ViewData> baseReloadTask) {
                super(0);
                this.this$0 = baseReloadTask;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onReloading. should not reload, skip. " + this.this$0.j;
            }
        }

        /* compiled from: BaseReloadTask.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ vei $reloadRange;
            final /* synthetic */ BaseReloadTask<Data, ViewData> this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(BaseReloadTask<Data, ViewData> baseReloadTask, vei vei) {
                super(0);
                this.this$0 = baseReloadTask;
                this.$reloadRange = vei;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onReloading, total=" + this.this$0.k.l + ",reloadInfo=" + this.this$0.k + ",needDiff=" + this.this$0.l + ",reloadRange=" + this.$reloadRange + ' ' + this.this$0.j;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(BaseReloadTask<Data, ViewData> baseReloadTask) {
            super(0);
            this.this$0 = baseReloadTask;
        }

        @Override // kotlin.jvm.functions.Function0
        public final fu1<Data, ViewData> invoke() {
            int i;
            vei vei;
            int i2;
            long reload = this.this$0.j.reload();
            BaseReloadTask<Data, ViewData> baseReloadTask = this.this$0;
            fu1<Data, ViewData> fu1 = baseReloadTask.k;
            baseReloadTask.q = fu1.l;
            int count = baseReloadTask.j.getCount();
            fu1.l = count;
            Integer valueOf = Integer.valueOf(count - baseReloadTask.q);
            int i3 = fu1.h;
            int intValue = ((Number) tgc.f(valueOf, 0, Integer.valueOf(i3))).intValue();
            if (intValue != 0 && (i2 = (vei = fu1.i).b) == baseReloadTask.q - 1) {
                int i4 = i2 + intValue;
                vei.b = i4;
                int coerceAtLeast = RangesKt.coerceAtLeast(vei.f11210a, (i4 - i3) + 1);
                vei.f11210a = coerceAtLeast;
                vei.f11210a = RangesKt.coerceAtLeast(coerceAtLeast, 0);
                vei vei2 = fu1.j;
                int i5 = vei2.b + intValue;
                vei2.b = i5;
                int coerceAtLeast2 = RangesKt.coerceAtLeast(vei2.f11210a, (i5 - fu1.n) + 1);
                vei2.f11210a = coerceAtLeast2;
                vei2.f11210a = RangesKt.coerceAtLeast(coerceAtLeast2, 0);
                vei vei3 = fu1.k;
                int i6 = vei3.b + intValue;
                vei3.b = i6;
                int coerceAtLeast3 = RangesKt.coerceAtLeast(vei3.f11210a, (i6 - fu1.m) + 1);
                vei3.f11210a = coerceAtLeast3;
                vei3.f11210a = RangesKt.coerceAtLeast(coerceAtLeast3, 0);
                kg8.c("BaseReloadTask", 3, new nu1(intValue, baseReloadTask));
            }
            BaseReloadTask<Data, ViewData> baseReloadTask2 = this.this$0;
            fu1<Data, ViewData> fu12 = baseReloadTask2.k;
            vei vei4 = fu12.j;
            boolean z = baseReloadTask2.l;
            vei vei5 = fu12.i;
            vei vei6 = fu12.k;
            if (z) {
                if (fu12.c()) {
                    if (bi8.j0()) {
                        kg8.e("BaseReloadInfo", "findFirstDirtyPositionIfNeedDiff. invalid. visibleRange=" + vei5 + ",activeRange=" + vei4 + ",cacheRange=" + vei6, null);
                    }
                    i = -1;
                } else {
                    i = fu12.a(new IntRange(vei4.f11210a, vei4.b), reload);
                    if (i == -1) {
                        i = fu12.a(RangesKt.until(vei6.f11210a, vei4.f11210a), reload);
                    }
                    if (i == -1) {
                        i = fu12.a(new IntRange(vei4.b + 1, vei6.b), reload);
                    }
                }
            } else if (fu12.c()) {
                if (bi8.j0()) {
                    kg8.e("BaseReloadInfo", "findFirstDirtyPosition. invalid. visible=" + vei5 + ",active=" + vei4 + ",cache=" + vei6, null);
                }
                i = -1;
            } else {
                i = fu12.a(new IntRange(vei5.f11210a, vei5.b), reload);
                if (i == -1) {
                    i = fu12.a(RangesKt.until(vei4.f11210a, vei5.f11210a), reload);
                }
                if (i == -1) {
                    i = fu12.a(new IntRange(vei5.b + 1, vei4.b), reload);
                }
                if (i == -1) {
                    i = fu12.a(RangesKt.until(vei6.f11210a, vei4.f11210a), reload);
                }
                if (i == -1) {
                    i = fu12.a(new IntRange(vei4.b + 1, vei6.b), reload);
                }
                if (bi8.j0()) {
                    kg8.e("BaseReloadInfo", "findFirstDirtyPosition not find position returns -1", null);
                }
            }
            fu12.d = i;
            boolean z2 = fu12.f4281a != reload || i >= 0;
            if (bi8.j0()) {
                StringBuilder a2 = gq.a("checkUpdateRequirement,newVersion: ", reload, ", reloadVersion: ");
                a2.append(fu12.f4281a);
                a2.append(" reloadStartPosition=");
                a2.append(fu12.d);
                a2.append(" shouldReload=");
                a2.append(z2);
                kg8.A("BaseReloadInfo", a2.toString());
            }
            if (fu12.d == -1 && !fu12.c()) {
                StringBuilder a3 = gq.a("checkUpdateRequirement, update version, newVersion: ", reload, ", reloadVersion: ");
                a3.append(fu12.f4281a);
                kg8.A("BaseReloadInfo", a3.toString());
                fu12.f4281a = reload;
                z2 = false;
            }
            if (!z2) {
                kg8.c(this.this$0.t(), 3, new a(this.this$0));
                return this.this$0.k;
            }
            BaseReloadTask<Data, ViewData> baseReloadTask3 = this.this$0;
            fu1<Data, ViewData> fu13 = baseReloadTask3.k;
            int i7 = fu13.d;
            vei vei7 = new vei(i7, (fu13.e + i7) - 1);
            if (baseReloadTask3.l && fu13.j.a(vei7)) {
                BaseReloadTask<Data, ViewData> baseReloadTask4 = this.this$0;
                ArrayList arrayList = baseReloadTask4.s;
                arrayList.clear();
                fu1<Data, ViewData> fu14 = baseReloadTask4.k;
                vei vei8 = fu14.j;
                if (vei8.c()) {
                    kg8.c(baseReloadTask4.t(), 3, ou1.INSTANCE);
                } else {
                    vei vei9 = baseReloadTask4.r;
                    vei9.getClass();
                    Intrinsics.checkNotNullParameter(vei8, "range");
                    vei9.f11210a = vei8.f11210a;
                    int i8 = vei8.b;
                    vei9.b = i8;
                    int coerceAtMost = RangesKt.coerceAtMost(i8, baseReloadTask4.q - 1);
                    int i9 = vei9.f11210a;
                    if (i9 <= coerceAtMost) {
                        int i10 = i9;
                        while (true) {
                            obb<Data> b2 = fu14.b(i10);
                            if (b2 == null) {
                                b2 = baseReloadTask4.w();
                            }
                            if (b2 != null) {
                                arrayList.add(b2);
                            }
                            if (i10 == coerceAtMost) {
                                break;
                            }
                            i10++;
                        }
                    }
                    kg8.c(baseReloadTask4.t(), 3, new pu1(i9, coerceAtMost, baseReloadTask4, vei8));
                }
            }
            kg8.c(this.this$0.t(), 3, new b(this.this$0, vei7));
            fu1<Data, ViewData> fu15 = this.this$0.k;
            int i11 = fu15.d;
            fu15.e = ((Number) tgc.f(Integer.valueOf(fu15.e), 0, Integer.valueOf(this.this$0.r()))).intValue();
            BaseReloadTask<Data, ViewData> baseReloadTask5 = this.this$0;
            fu1<Data, ViewData> fu16 = baseReloadTask5.k;
            int i12 = fu16.e + i11;
            int i13 = fu16.l;
            if (i12 >= i13) {
                fu16.e = i13 - i11;
            }
            return baseReloadTask5.u(i11, reload);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public BaseReloadTask(com.oplus.gallery.framework.abilities.data.model.a<Data> aVar, fu1<Data, ViewData> fu1, boolean z, a<Data, ViewData> aVar2, int i) {
        super(aVar, fu1, z, i);
        Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
        Intrinsics.checkNotNullParameter(fu1, "reloadInfo");
        this.p = aVar2;
    }

    @Override // com.oplus.aiunit.vision.cq
    public final void o(fu1<Data, ViewData> fu1) {
        qi8.b(t() + ".onReloadFinished", new b(this, fu1));
    }

    @Override // com.oplus.aiunit.vision.cq
    public final void p() {
        qi8.b(t() + ".onReloadStart", new c(this));
    }

    @Override // com.oplus.aiunit.vision.cq
    public final fu1<Data, ViewData> q() {
        return (fu1) qi8.b(t() + ".onReloading", new d(this));
    }

    public abstract int r();

    public abstract String t();

    public abstract fu1<Data, ViewData> u(int i, long j);

    public DiffUtil.Callback v(ArrayList arrayList, ArrayList arrayList2) {
        Intrinsics.checkNotNullParameter(arrayList, "oldList");
        Intrinsics.checkNotNullParameter(arrayList2, "newList");
        return new DiffCallback(arrayList, arrayList2);
    }

    public obb w() {
        return null;
    }
}
