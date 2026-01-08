package com.oplus.aiunit.vision;

import android.content.Intent;
import com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionActivity;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import com.oplus.gallery.framework.abilities.transform.TransformMode;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: SelectionActivity.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionActivity$dealActionPick$1", f = "SelectionActivity.kt", i = {0}, l = {454}, m = "invokeSuspend", n = {"rtnIntent"}, s = {"L$0"})
/* loaded from: classes8.dex */
public final class qrj extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Set<fue> $selectedItems;
    Object L$0;
    int label;
    final /* synthetic */ SelectionActivity this$0;

    /* compiled from: SelectionActivity.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionActivity$dealActionPick$1$1", f = "SelectionActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Intent $rtnIntent;
        final /* synthetic */ Set<fue> $selectedItems;
        int label;
        final /* synthetic */ SelectionActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SelectionActivity selectionActivity, Intent intent, Set<fue> set, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = selectionActivity;
            this.$rtnIntent = intent;
            this.$selectedItems = set;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$rtnIntent, this.$selectedItems, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                SelectionActivity selectionActivity = this.this$0;
                qqm qqm = new qqm(selectionActivity, selectionActivity.O(), TransformMode.APP_CACHE);
                this.$rtnIntent.setData(new vue(this.this$0, qqm).convert((fue) CollectionsKt.last(this.$selectedItems)));
                SelectInputData selectInputData = this.this$0.D;
                boolean z = false;
                if (selectInputData != null && selectInputData.getSelectMulti()) {
                    z = true;
                }
                if (z) {
                    this.$rtnIntent.setClipData(new zue(this.this$0, qqm).convert(this.$selectedItems));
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
    public qrj(SelectionActivity selectionActivity, Set<fue> set, Continuation<? super qrj> continuation) {
        super(2, continuation);
        this.this$0 = selectionActivity;
        this.$selectedItems = set;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new qrj(this.this$0, this.$selectedItems, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Intent intent;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Intent addFlags = new Intent().addFlags(1);
            Intrinsics.checkNotNullExpressionValue(addFlags, "addFlags(...)");
            CoroutineDispatcher b = tfj.b(Dispatchers.INSTANCE);
            a aVar = new a(this.this$0, addFlags, this.$selectedItems, null);
            this.L$0 = addFlags;
            this.label = 1;
            if (BuildersKt.withContext(b, aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            intent = addFlags;
        } else if (i == 1) {
            intent = (Intent) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.this$0.setResult(-1, intent);
        this.this$0.s0();
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((qrj) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
