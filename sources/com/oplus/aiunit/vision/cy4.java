package com.oplus.aiunit.vision;

import android.app.Activity;
import android.os.Bundle;
import com.oplus.aiunit.vision.gxc;
import java.lang.ref.WeakReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: CreateShareAlbumOperation.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.CreateShareAlbumOperation$onRun$1", f = "CreateShareAlbumOperation.kt", i = {0}, l = {67}, m = "invokeSuspend", n = {"isShareAlbumOpen"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nCreateShareAlbumOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreateShareAlbumOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/CreateShareAlbumOperation$onRun$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,106:1\n1#2:107\n*E\n"})
/* loaded from: classes8.dex */
public final class cy4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ dy4 this$0;

    /* compiled from: CreateShareAlbumOperation.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.CreateShareAlbumOperation$onRun$1$1", f = "CreateShareAlbumOperation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.BooleanRef $isShareAlbumOpen;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Ref.BooleanRef booleanRef, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$isShareAlbumOpen = booleanRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$isShareAlbumOpen, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$isShareAlbumOpen.element = e01.l().b();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cy4(dy4 dy4, Continuation<? super cy4> continuation) {
        super(2, continuation);
        this.this$0 = dy4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new cy4(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.BooleanRef booleanRef;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        WeakReference<Activity> weakReference = null;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            CoroutineDispatcher io2 = Dispatchers.getIO();
            a aVar = new a(booleanRef2, null);
            this.L$0 = booleanRef2;
            this.label = 1;
            if (BuildersKt.withContext(io2, aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            booleanRef = booleanRef2;
        } else if (i == 1) {
            booleanRef = (Ref.BooleanRef) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (!booleanRef.element) {
            kg8.e("MenuOperation", "onCheckAndPrepare, share album state = false", null);
            gxc.m(this.this$0, "RESULT_SHARE_ALBUM_NOT_OPEN", null, new gxc.c("failed_external_dependencies_unsatisfied", "share album not open"), false, 10);
            return Unit.INSTANCE;
        }
        WeakReference<Activity> weakReference2 = this.this$0.i;
        if (weakReference2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentActivityRef");
            weakReference2 = null;
        }
        Activity activity = weakReference2.get();
        if (activity == null || !e01.c().g1(activity)) {
            WeakReference<Activity> weakReference3 = this.this$0.i;
            if (weakReference3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentActivityRef");
            } else {
                weakReference = weakReference3;
            }
            Activity activity2 = weakReference.get();
            if (activity2 != null) {
                e01.k().c(activity2);
            }
            return Unit.INSTANCE;
        }
        e01.c().G(activity, null);
        com.oplus.gallery.framework.abilities.data.model.a d = y45.d(new Bundle(), "/Shared/SharedAlbumSet");
        Intrinsics.checkNotNull(d, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.data.model.AlbumSetModel");
        wmc packedMediaSet = ((vi0) d).getPackedMediaSet();
        Intrinsics.checkNotNull(packedMediaSet, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.share.SharedAlbumSet");
        efk efk = (efk) packedMediaSet;
        efk.z = false;
        efk.W(null);
        kg8.e("MenuOperation", "onRun show off shelf tip !", null);
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((cy4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
