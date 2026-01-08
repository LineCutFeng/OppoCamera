package com.oplus.aiunit.vision;

import android.content.Intent;
import android.net.Uri;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.util.ShareUtils;
import com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel;
import com.oplus.shortcuts.chooser.TargetInfo;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: ShareInnerViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel$handleShareAfterConvert$1", f = "ShareInnerViewModel.kt", i = {}, l = {988, 994}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class r7k extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ BaseActivity $activity;
    final /* synthetic */ Map<fue, Uri> $convertedMap;
    final /* synthetic */ boolean $isForDirectShare;
    int label;
    final /* synthetic */ ShareInnerViewModel this$0;

    /* compiled from: ShareInnerViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel$handleShareAfterConvert$1$1", f = "ShareInnerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BaseActivity $activity;
        int label;
        final /* synthetic */ ShareInnerViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ShareInnerViewModel shareInnerViewModel, BaseActivity baseActivity, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = shareInnerViewModel;
            this.$activity = baseActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$activity, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ShareInnerViewModel shareInnerViewModel = this.this$0;
                shareInnerViewModel.b0(this.$activity, shareInnerViewModel.R);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: ShareInnerViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel$handleShareAfterConvert$1$2", f = "ShareInnerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BaseActivity $activity;
        int label;
        final /* synthetic */ ShareInnerViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ShareInnerViewModel shareInnerViewModel, BaseActivity baseActivity, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = shareInnerViewModel;
            this.$activity = baseActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, this.$activity, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ShareInnerViewModel shareInnerViewModel = this.this$0;
                shareInnerViewModel.a0(this.$activity, shareInnerViewModel.Q);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.Map<com.oplus.aiunit.vision.fue, ? extends android.net.Uri> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r7k(boolean z, Map<fue, ? extends Uri> map, ShareInnerViewModel shareInnerViewModel, BaseActivity baseActivity, Continuation<? super r7k> continuation) {
        super(2, continuation);
        this.$isForDirectShare = z;
        this.$convertedMap = map;
        this.this$0 = shareInnerViewModel;
        this.$activity = baseActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new r7k(this.$isForDirectShare, this.$convertedMap, this.this$0, this.$activity, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Intent intent;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            StringBuilder b2 = kj1.b(obj, "handleShareAfterConvert directShare ");
            b2.append(this.$isForDirectShare);
            b2.append(", map ");
            b2.append(this.$convertedMap);
            kg8.e("ShareInnerViewModel", b2.toString(), null);
            if (this.$isForDirectShare) {
                TargetInfo targetInfo = this.this$0.R;
                if (targetInfo != null) {
                    intent = targetInfo.getTargetIntent();
                } else {
                    intent = null;
                }
                if (intent != null) {
                    ShareUtils.o(intent, this.this$0.getSelectedItems(), this.$convertedMap);
                    MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
                    a aVar = new a(this.this$0, this.$activity, null);
                    this.label = 1;
                    if (BuildersKt.withContext(i2, aVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                ShareUtils.o(this.this$0.Z(), this.this$0.getSelectedItems(), this.$convertedMap);
                MainCoroutineDispatcher i3 = tfj.i(Dispatchers.INSTANCE);
                b bVar = new b(this.this$0, this.$activity, null);
                this.label = 2;
                if (BuildersKt.withContext(i3, bVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else if (i == 1 || i == 2) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((r7k) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
