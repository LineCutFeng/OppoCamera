package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Typography;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* compiled from: AlbumSetSortDataManager.kt */
@SourceDebugExtension({"SMAP\nAlbumSetSortDataManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumSetSortDataManager.kt\ncom/oplus/gallery/framework/abilities/data/sortablemodel/sort/AlbumSetSortDataManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,312:1\n1864#2,3:313\n1864#2,3:316\n1864#2,3:319\n1855#2,2:322\n1855#2,2:324\n1855#2,2:326\n1855#2,2:328\n1855#2,2:330\n1855#2,2:332\n1855#2,2:334\n1864#2,3:336\n1864#2,3:339\n*S KotlinDebug\n*F\n+ 1 AlbumSetSortDataManager.kt\ncom/oplus/gallery/framework/abilities/data/sortablemodel/sort/AlbumSetSortDataManager\n*L\n122#1:313,3\n145#1:316,3\n159#1:319,3\n176#1:322,2\n198#1:324,2\n223#1:326,2\n226#1:328,2\n244#1:330,2\n258#1:332,2\n266#1:334,2\n274#1:336,3\n281#1:339,3\n*E\n"})
/* loaded from: classes9.dex */
public final class hj0 {

    /* renamed from: a  reason: collision with root package name */
    public static final hj0 f5100a = new hj0();
    public static final ArrayList b = new ArrayList();
    public static final ArrayList c = new ArrayList();

    /* compiled from: AlbumSetSortDataManager.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.data.sortablemodel.sort.AlbumSetSortDataManager$saveAllAlbumSetOrder$1", f = "AlbumSetSortDataManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<hh0> $orderList;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<hh0> list, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$orderList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$orderList, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                pdb.b(qr4.f9131a, this.$orderList);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AlbumSetSortDataManager.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.data.sortablemodel.sort.AlbumSetSortDataManager$saveOtherAlbumSetOrder$1", f = "AlbumSetSortDataManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<hh0> $orderList;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<hh0> list, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$orderList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$orderList, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                pdb.b(qr4.b, this.$orderList);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static int a(wmc wmc, List list) {
        Intrinsics.checkNotNullParameter(wmc, "targetAlbum");
        Intrinsics.checkNotNullParameter(list, "orderList");
        int J = wmc.J();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (((hh0) obj).c() == J) {
                return i;
            }
            i = i2;
        }
        return -1;
    }

    public static String b(List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            hh0 hh0 = (hh0) obj;
            sb.append("<" + i + '|' + que.b.a(hh0.e()) + '|' + hh0.c() + '|' + hh0.f() + Typography.greater);
            i = i2;
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    public final synchronized List<hh0> c() {
        ArrayList arrayList;
        arrayList = b;
        if (arrayList.isEmpty()) {
            arrayList.addAll(pdb.a(hh0[].class, qr4.f9131a));
        }
        return CollectionsKt.toList(arrayList);
    }

    public final synchronized List<hh0> d() {
        ArrayList arrayList;
        arrayList = c;
        if (arrayList.isEmpty()) {
            arrayList.addAll(pdb.a(hh0[].class, qr4.b));
        }
        return CollectionsKt.toList(arrayList);
    }

    public final synchronized void e(List<hh0> list) {
        Intrinsics.checkNotNullParameter(list, "orderList");
        kg8.e("AlbumSetSortDataManager", "saveAllAlbumSetOrder. " + b(list), null);
        ArrayList arrayList = b;
        arrayList.clear();
        arrayList.addAll(list);
        Job unused = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, tfj.h(Dispatchers.INSTANCE), null, new a(list, null), 2, null);
    }

    public final synchronized void f(List<hh0> list) {
        Intrinsics.checkNotNullParameter(list, "orderList");
        kg8.e("AlbumSetSortDataManager", "saveOtherAlbumSetOrder. " + b(list), null);
        ArrayList arrayList = c;
        arrayList.clear();
        arrayList.addAll(list);
        Job unused = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, tfj.h(Dispatchers.INSTANCE), null, new b(list, null), 2, null);
    }
}
