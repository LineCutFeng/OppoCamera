package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.ld5;
import com.oplus.aiunit.vision.nz1;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RecycleOperation.kt */
@SourceDebugExtension({"SMAP\nRecycleOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecycleOperation.kt\ncom/oplus/gallery/recyclebinpage/RecycleOperation$deleteFilesToRecycle$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,374:1\n1549#2:375\n1620#2,3:376\n*S KotlinDebug\n*F\n+ 1 RecycleOperation.kt\ncom/oplus/gallery/recyclebinpage/RecycleOperation$deleteFilesToRecycle$1$1\n*L\n63#1:375\n63#1:376,3\n*E\n"})
/* loaded from: classes10.dex */
public final class hli extends Lambda implements Function1<List<? extends wli>, List<? extends wli>> {
    final /* synthetic */ Context $context;
    final /* synthetic */ naa $fileOperator;
    final /* synthetic */ Ref.IntRef $successCount;
    final /* synthetic */ Ref.IntRef $updateCount;
    final /* synthetic */ uli this$0;

    /* compiled from: RecycleOperation.kt */
    @SourceDebugExtension({"SMAP\nRecycleOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecycleOperation.kt\ncom/oplus/gallery/recyclebinpage/RecycleOperation$deleteFilesToRecycle$1$1$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,374:1\n1855#2,2:375\n*S KotlinDebug\n*F\n+ 1 RecycleOperation.kt\ncom/oplus/gallery/recyclebinpage/RecycleOperation$deleteFilesToRecycle$1$1$2\n*L\n66#1:375,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<List<? extends wli>, Unit> {
        final /* synthetic */ ArrayList<l55<?>> $operations;
        final /* synthetic */ Ref.IntRef $successCount;
        final /* synthetic */ uli this$0;

        /* compiled from: RecycleOperation.kt */
        /* renamed from: com.oplus.aiunit.vision.hli$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0237a extends Lambda implements Function0<String> {
            final /* synthetic */ oz1[] $mediaResult;
            final /* synthetic */ ArrayList<l55<?>> $operations;
            final /* synthetic */ long $startCostTime;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0237a(ArrayList<l55<?>> arrayList, oz1[] oz1Arr, long j) {
                super(0);
                this.$operations = arrayList;
                this.$mediaResult = oz1Arr;
                this.$startCostTime = j;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("deleteFilesToRecycle:count=");
                u4c.b(this.$operations, sb, "->");
                sb.append(this.$mediaResult.length);
                sb.append(",galleryCost=");
                long j = this.$startCostTime;
                kg8 kg8 = kg8.f6299a;
                return i3c.a(j, sb, "ms");
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ArrayList<l55<?>> arrayList, Ref.IntRef intRef, uli uli) {
            super(1);
            this.$operations = arrayList;
            this.$successCount = intRef;
            this.this$0 = uli;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends wli> list) {
            invoke((List<wli>) list);
            return Unit.INSTANCE;
        }

        public final void invoke(List<wli> list) {
            String str;
            Intrinsics.checkNotNullParameter(list, "recycleOperationEntryList");
            ArrayList<l55<?>> arrayList = this.$operations;
            uli uli = this.this$0;
            for (wli wli : list) {
                if (wli.h && (str = wli.b) != null) {
                    String valueOf = String.valueOf(wli.c);
                    Integer valueOf2 = Integer.valueOf(wli.d);
                    uli.getClass();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("_data", str);
                    contentValues.put("is_recycle_data_updated", (Integer) 1);
                    if (valueOf2 != null) {
                        wr3.f(valueOf2, contentValues, GalleryOpenProvider.COLUMN_MEDIA_ID);
                    }
                    h6n.a aVar = new h6n.a();
                    aVar.f6623a = 0;
                    aVar.b = 0;
                    aVar.e.put("no-notify", "1");
                    aVar.g = "( _id  =  " + valueOf + " ) AND  ( is_trashed  =   1 )";
                    aVar.f = new eli(contentValues);
                    h6n h6n = new h6n(aVar);
                    Intrinsics.checkNotNullExpressionValue(h6n, "build(...)");
                    arrayList.add(h6n);
                }
            }
            if (!this.$operations.isEmpty()) {
                long currentTimeMillis = System.currentTimeMillis();
                nz1.a aVar2 = new nz1.a();
                aVar2.f6623a = 0;
                aVar2.b(this.$operations);
                kg8.c("RecycleOperation", 3, new C0237a(this.$operations, new nz1(aVar2).a(), currentTimeMillis));
                Ref.IntRef intRef = this.$successCount;
                intRef.element = this.$operations.size() + intRef.element;
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hli(Ref.IntRef intRef, uli uli, naa naa, Context context, Ref.IntRef intRef2) {
        super(1);
        this.$updateCount = intRef;
        this.this$0 = uli;
        this.$fileOperator = naa;
        this.$context = context;
        this.$successCount = intRef2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ List<? extends wli> invoke(List<? extends wli> list) {
        return invoke((List<wli>) list);
    }

    public final List<wli> invoke(List<wli> list) {
        Unit unit;
        int i;
        Unit unit2;
        Object obj;
        Intrinsics.checkNotNullParameter(list, "batchList");
        Ref.IntRef intRef = this.$updateCount;
        this.this$0.getClass();
        if (t65.b(list)) {
            i = 0;
            unit = null;
        } else {
            Ref.IntRef intRef2 = new Ref.IntRef();
            long currentTimeMillis = System.currentTimeMillis();
            nz1.a aVar = new nz1.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            for (wli wli : list) {
                String str = "_id = " + wli.c;
                ContentValues contentValues = wli.f;
                if (contentValues != null) {
                    contentValues.put("is_recycle_data_updated", (Integer) 0);
                }
                h6n.a aVar2 = new h6n.a();
                aVar2.g = str;
                aVar2.f6623a = 0;
                aVar2.e.put("no-notify", "1");
                aVar2.b = 0;
                aVar2.f = new s7a() { // from class: com.oplus.aiunit.vision.fli
                    @Override // com.oplus.aiunit.vision.s7a
                    public final Object convert(Object obj2) {
                        Void r1 = (Void) obj2;
                        wli wli2 = wli.this;
                        Intrinsics.checkNotNullParameter(wli2, "$it");
                        return wli2.f;
                    }
                };
                aVar.a(new h6n(aVar2));
            }
            try {
                Result.Companion companion = Result.Companion;
                intRef2.element = j35.b.a(new nz1(aVar)).length;
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                unit = null;
                kg8.s("RecycleOperation", 3, null, new pli(r0), 4);
            } else {
                unit = null;
            }
            kg8.c("RecycleOperation", 3, new qli(list, intRef2, currentTimeMillis));
            i = intRef2.element;
        }
        intRef.element = i;
        uli uli = this.this$0;
        List<wli> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (wli wli2 : list2) {
            arrayList.add(Integer.valueOf(wli2.d));
        }
        uli.getClass();
        if (arrayList.isEmpty()) {
            kg8.H("RecycleOperation", 3, rli.INSTANCE);
        } else {
            boolean c = fy6.c();
            kg8.c("RecycleOperation", 3, new sli(c));
            if (c) {
                String E = m65.E(GalleryOpenProvider.COLUMN_MEDIA_ID, arrayList);
                ld5.a aVar3 = new ld5.a();
                aVar3.f6623a = 0;
                aVar3.b = 17;
                aVar3.f = E;
                kg8.c("RecycleOperation", 3, new tli(new ld5(aVar3).a()));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        naa naa = this.$fileOperator;
        if (naa != null) {
            naa.c(this.$context, list, new a(arrayList2, this.$successCount, this.this$0));
            unit2 = Unit.INSTANCE;
        } else {
            unit2 = unit;
        }
        if (unit2 == null) {
            Ref.IntRef intRef3 = this.$successCount;
            intRef3.element = list.size() + intRef3.element;
        }
        return CollectionsKt.emptyList();
    }
}
