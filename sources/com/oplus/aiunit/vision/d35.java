package com.oplus.aiunit.vision;

import java.util.HashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: DTTravelApi.kt */
@DebugMetadata(c = "com.oplus.gallery.foundation.travel.DTTravelApi$getResidenceData$2", f = "DTTravelApi.kt", i = {0}, l = {252}, m = "invokeSuspend", n = {"resultSet"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nDTTravelApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DTTravelApi.kt\ncom/oplus/gallery/foundation/travel/DTTravelApi$getResidenceData$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,396:1\n1855#2,2:397\n*S KotlinDebug\n*F\n+ 1 DTTravelApi.kt\ncom/oplus/gallery/foundation/travel/DTTravelApi$getResidenceData$2\n*L\n251#1:397,2\n*E\n"})
/* loaded from: classes9.dex */
public final class d35 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super HashSet<String>>, Object> {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ t25 this$0;

    /* compiled from: DTTravelApi.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ List<xvi> $labelList;
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<xvi> list, long j) {
            super(0);
            this.$labelList = list;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("getResidenceData, labelList size:");
            nd5.a(this.$labelList, sb, ", cost time:");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: DTTravelApi.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ HashSet<String> $resultSet;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(HashSet<String> hashSet) {
            super(0);
            this.$resultSet = hashSet;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getResidenceData, decode size:" + this.$resultSet.size();
        }
    }

    /* compiled from: DTTravelApi.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ HashSet<String> $resultSet;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(HashSet<String> hashSet) {
            super(0);
            this.$resultSet = hashSet;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getResidenceData, Residence:" + CollectionsKt.toList(this.$resultSet);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d35(t25 t25, Continuation<? super d35> continuation) {
        super(2, continuation);
        this.this$0 = t25;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new d35(this.this$0, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:47:0x0146  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0172  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0176  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x017b  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x017f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
        // Method dump skipped, instructions count: 407
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.d35.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super HashSet<String>> continuation) {
        return ((d35) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
