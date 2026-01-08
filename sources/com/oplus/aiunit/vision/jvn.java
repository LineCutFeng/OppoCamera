package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterUiBeanId;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* compiled from: WatermarkMasterVM.kt */
/* loaded from: classes10.dex */
public final class jvn extends Lambda implements Function1<List<pzn>, Unit> {
    final /* synthetic */ String $seriesId;
    final /* synthetic */ g this$0;

    /* compiled from: WatermarkMasterVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterVM$notifyRefreshRestrictWatermarkStyle$1$1", f = "WatermarkMasterVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nWatermarkMasterVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkMasterVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/WatermarkMasterVM$notifyRefreshRestrictWatermarkStyle$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,3718:1\n766#2:3719\n857#2,2:3720\n*S KotlinDebug\n*F\n+ 1 WatermarkMasterVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/WatermarkMasterVM$notifyRefreshRestrictWatermarkStyle$1$1\n*L\n2359#1:3719\n2359#1:3720,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<pzn> $dataList;
        final /* synthetic */ String $seriesId;
        int label;
        final /* synthetic */ g this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(g gVar, List<pzn> list, String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = gVar;
            this.$dataList = list;
            this.$seriesId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$dataList, this.$seriesId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            pun pun;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                g gVar = this.this$0;
                List<pzn> list = this.$dataList;
                if (list == null || !(!list.isEmpty())) {
                    z = false;
                } else {
                    z = true;
                }
                int i = g.v0;
                gVar.getClass();
                Integer num = null;
                Job unused = BuildersKt__Builders_commonKt.launch$default(gVar, tfj.i(Dispatchers.INSTANCE), null, new kvn(gVar, z, null), 2, null);
                StringBuilder sb = new StringBuilder("[restrictDownloadLoader] dataList.size: ");
                List<pzn> list2 = this.$dataList;
                if (list2 != null) {
                    num = Boxing.boxInt(list2.size());
                }
                sb.append(num);
                kg8.b("WatermarkMasterVM", 3, sb.toString());
                List<pzn> list3 = this.$dataList;
                if (list3 != null) {
                    String str = this.$seriesId;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list3) {
                        if (Intrinsics.areEqual(((pzn) obj2).g, str)) {
                            arrayList.add(obj2);
                        }
                    }
                }
                xpa xpa = this.this$0.c;
                if (xpa == null || (pun = (pun) han.b(xpa, "WatermarkMasterVM/UiBean")) == null) {
                    pun = new pun(null, null, 0, 0, null, null, null, null, false, LockFreeTaskQueueCore.MAX_CAPACITY_MASK);
                }
                pun.b(WatermarkMasterUiBeanId.REFRESH_RESTRICT_WATERMARK_STYLE);
                if (this.this$0.d0()) {
                    pun.l = this.$dataList;
                }
                pun.k = this.this$0.b0(true);
                g gVar2 = this.this$0;
                pun.p = gVar2.O;
                k8i<pun> k8i = gVar2.l;
                if (k8i != null) {
                    k8i.a(pun);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jvn(g gVar, String str) {
        super(1);
        this.this$0 = gVar;
        this.$seriesId = str;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<pzn> list) {
        invoke(list);
        return Unit.INSTANCE;
    }

    public final void invoke(List<pzn> list) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.this$0, tfj.i(Dispatchers.INSTANCE), null, new a(this.this$0, list, this.$seriesId, null), 2, null);
    }
}
