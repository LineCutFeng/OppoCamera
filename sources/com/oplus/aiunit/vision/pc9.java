package com.oplus.aiunit.vision;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* compiled from: GroupPhotoPreHandler.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.groupphoto.prehandler.GroupPhotoPreHandler$doMainPreHandle$1", f = "GroupPhotoPreHandler.kt", i = {0, 1, 1}, l = {92, 119}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "taskResult"}, s = {"L$0", "L$0", "L$1"})
@SourceDebugExtension({"SMAP\nGroupPhotoPreHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupPhotoPreHandler.kt\ncom/oplus/gallery/framework/abilities/groupphoto/prehandler/GroupPhotoPreHandler$doMainPreHandle$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,215:1\n1726#2,3:216\n*S KotlinDebug\n*F\n+ 1 GroupPhotoPreHandler.kt\ncom/oplus/gallery/framework/abilities/groupphoto/prehandler/GroupPhotoPreHandler$doMainPreHandle$1\n*L\n117#1:216,3\n*E\n"})
/* loaded from: classes9.dex */
public final class pc9 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<ykh, Unit> $callbackAfterDone;
    final /* synthetic */ Function1<Continuation<? super ykh>, Object> $task;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ vc9 this$0;

    /* compiled from: GroupPhotoPreHandler.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ vc9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(vc9 vc9) {
            super(0);
            this.this$0 = vc9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[doMainPreHandle] all subTask ready. deferredList.size=" + this.this$0.d.size() + ". ";
        }
    }

    /* compiled from: GroupPhotoPreHandler.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ ykh $taskResult;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ykh ykh) {
            super(0);
            this.$taskResult = ykh;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[doMainPreHandle] all task done. callback with resultList, listSize=" + this.$taskResult.f12589a.size() + ' ';
        }
    }

    /* compiled from: GroupPhotoPreHandler.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.groupphoto.prehandler.GroupPhotoPreHandler$doMainPreHandle$1$allDone$1$1$1", f = "GroupPhotoPreHandler.kt", i = {}, l = {120}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Deferred<ykh> $it;
        final /* synthetic */ ykh $taskResult;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Deferred<ykh> deferred, ykh ykh, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$it = deferred;
            this.$taskResult = ykh;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.$it, this.$taskResult, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = true;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Deferred<ykh> deferred = this.$it;
                this.label = 1;
                obj = deferred.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ykh ykh = (ykh) obj;
            if (ykh != null) {
                this.$taskResult.f12589a.addAll(ykh.f12589a);
            } else {
                ykh = null;
            }
            if (ykh == null) {
                z = false;
            }
            return Boxing.boxBoolean(z);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super com.oplus.aiunit.vision.ykh>, ? extends java.lang.Object> */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.ykh, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pc9(Function1<? super Continuation<? super ykh>, ? extends Object> function1, vc9 vc9, Function1<? super ykh, Unit> function12, Continuation<? super pc9> continuation) {
        super(2, continuation);
        this.$task = function1;
        this.this$0 = vc9;
        this.$callbackAfterDone = function12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        pc9 pc9 = new pc9(this.$task, this.this$0, this.$callbackAfterDone, continuation);
        pc9.L$0 = obj;
        return pc9;
    }

    /* JADX WARNING: Removed duplicated region for block: B:38:0x010c  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x014d  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0164  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x017b  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x017e  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x018e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
        // Method dump skipped, instructions count: 410
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pc9.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((pc9) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
