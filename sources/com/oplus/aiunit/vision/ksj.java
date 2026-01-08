package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.fbe;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SelectionData.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.model.selection.SelectionData$notifyChange$1", f = "SelectionData.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nSelectionData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionData.kt\ncom/oplus/gallery/business_lib/model/selection/SelectionData$notifyChange$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,294:1\n1855#2,2:295\n*S KotlinDebug\n*F\n+ 1 SelectionData.kt\ncom/oplus/gallery/business_lib/model/selection/SelectionData$notifyChange$1\n*L\n247#1:295,2\n*E\n"})
/* loaded from: classes8.dex */
public final class ksj extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Object $item;
    final /* synthetic */ boolean $needClear;
    int label;
    final /* synthetic */ lsj<Object> this$0;

    /* compiled from: SelectionData.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Object $item;
        final /* synthetic */ boolean $needClear;
        final /* synthetic */ lsj<Object> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Object obj, boolean z, lsj<Object> lsj) {
            super(0);
            this.$item = obj;
            this.$needClear = z;
            this.this$0 = lsj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "notifyChange Dispatchers.UI item:" + this.$item + " needClear:" + this.$needClear + ' ' + this.this$0.d.size();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ksj(lsj<Object> lsj, boolean z, Object obj, Continuation<? super ksj> continuation) {
        super(2, continuation);
        this.this$0 = lsj;
        this.$needClear = z;
        this.$item = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ksj(this.this$0, this.$needClear, this.$item, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            kg8.i("SelectionData", new a(this.$item, this.$needClear, this.this$0), 2);
            CopyOnWriteArraySet<fbe<Object>> copyOnWriteArraySet = this.this$0.d;
            Object obj2 = this.$item;
            Iterator<fbe<Object>> it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                fbe<Object> next = it.next();
                Intrinsics.checkNotNull(next);
                fbe.a.a(next, obj2, null, 2);
            }
            if (this.$needClear) {
                this.this$0.d.clear();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ksj) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
