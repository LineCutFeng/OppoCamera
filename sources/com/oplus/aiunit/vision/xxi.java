package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.resource.room.bean.Item;
import com.oplus.gallery.videoeditorpage.resource.util.ErrorCode;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ResourceLoader.kt */
@DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.controler.ResourceLoader$loadResourcesWithPriority$2", f = "ResourceLoader.kt", i = {0, 1, 1}, l = {111, 126, 143}, m = "invokeSuspend", n = {"$this$withContext", "$this$withContext", "resourceLists"}, s = {"L$0", "L$0", "L$1"})
@SourceDebugExtension({"SMAP\nResourceLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResourceLoader.kt\ncom/oplus/gallery/videoeditorpage/video/controler/ResourceLoader$loadResourcesWithPriority$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,221:1\n1549#2:222\n1620#2,3:223\n1360#2:226\n1446#2,5:227\n1549#2:232\n1620#2,3:233\n*S KotlinDebug\n*F\n+ 1 ResourceLoader.kt\ncom/oplus/gallery/videoeditorpage/video/controler/ResourceLoader$loadResourcesWithPriority$2\n*L\n98#1:222\n98#1:223,3\n120#1:226\n120#1:227,5\n135#1:232\n135#1:233,3\n*E\n"})
/* loaded from: classes11.dex */
public final class xxi extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $requestNetwork;
    final /* synthetic */ List<bv1<? extends Item>> $resourceManagers;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ yxi this$0;

    /* compiled from: ResourceLoader.kt */
    @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.controler.ResourceLoader$loadResourcesWithPriority$2$1$1$1", f = "ResourceLoader.kt", i = {}, l = {122}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes11.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Item $item;
        final /* synthetic */ bv1<? extends Item> $manager;
        int label;
        final /* synthetic */ yxi this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(yxi yxi, bv1<? extends Item> bv1, Item item, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = yxi;
            this.$manager = bv1;
            this.$item = item;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$manager, this.$item, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                yxi yxi = this.this$0;
                bv1<? extends Item> bv1 = this.$manager;
                Item item = this.$item;
                this.label = 1;
                yxi.getClass();
                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), 1);
                cancellableContinuationImpl.initCancellability();
                String itemUniqueId = item.getItemUniqueId();
                Intrinsics.checkNotNullExpressionValue(itemUniqueId, "getItemUniqueId(...)");
                bv1.loadIcon(itemUniqueId, new vxi(cancellableContinuationImpl));
                Object result = cancellableContinuationImpl.getResult();
                if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (result != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    result = Unit.INSTANCE;
                }
                if (result == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: ResourceLoader.kt */
    @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.controler.ResourceLoader$loadResourcesWithPriority$2$1$1$2", f = "ResourceLoader.kt", i = {}, l = {123}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes11.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Item $item;
        final /* synthetic */ bv1<? extends Item> $manager;
        int label;
        final /* synthetic */ yxi this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(yxi yxi, bv1<? extends Item> bv1, Item item, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = yxi;
            this.$manager = bv1;
            this.$item = item;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, this.$manager, this.$item, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                yxi yxi = this.this$0;
                bv1<? extends Item> bv1 = this.$manager;
                Item item = this.$item;
                this.label = 1;
                yxi.getClass();
                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), 1);
                cancellableContinuationImpl.initCancellability();
                String itemUniqueId = item.getItemUniqueId();
                Intrinsics.checkNotNullExpressionValue(itemUniqueId, "getItemUniqueId(...)");
                bv1.loadTextTranslate(itemUniqueId, new vxi(cancellableContinuationImpl));
                Object result = cancellableContinuationImpl.getResult();
                if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (result != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    result = Unit.INSTANCE;
                }
                if (result == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: ResourceLoader.kt */
    @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.controler.ResourceLoader$loadResourcesWithPriority$2$2$1$1", f = "ResourceLoader.kt", i = {}, l = {137}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes11.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Item $item;
        final /* synthetic */ bv1<? extends Item> $manager;
        int label;
        final /* synthetic */ yxi this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(yxi yxi, bv1<? extends Item> bv1, Item item, Continuation<? super c> continuation) {
            super(2, continuation);
            this.this$0 = yxi;
            this.$manager = bv1;
            this.$item = item;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.this$0, this.$manager, this.$item, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                yxi yxi = this.this$0;
                bv1<? extends Item> bv1 = this.$manager;
                Item item = this.$item;
                this.label = 1;
                yxi.getClass();
                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), 1);
                cancellableContinuationImpl.initCancellability();
                String itemUniqueId = item.getItemUniqueId();
                Intrinsics.checkNotNullExpressionValue(itemUniqueId, "getItemUniqueId(...)");
                bv1.loadFile(itemUniqueId, new vxi(cancellableContinuationImpl));
                Object result = cancellableContinuationImpl.getResult();
                if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (result != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    result = Unit.INSTANCE;
                }
                if (result == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: ResourceLoader.kt */
    @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.controler.ResourceLoader$loadResourcesWithPriority$2$resourceLists$1$1", f = "ResourceLoader.kt", i = {}, l = {222}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nResourceLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResourceLoader.kt\ncom/oplus/gallery/videoeditorpage/video/controler/ResourceLoader$loadResourcesWithPriority$2$resourceLists$1$1\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,221:1\n314#2,11:222\n*S KotlinDebug\n*F\n+ 1 ResourceLoader.kt\ncom/oplus/gallery/videoeditorpage/video/controler/ResourceLoader$loadResourcesWithPriority$2$resourceLists$1$1\n*L\n100#1:222,11\n*E\n"})
    /* loaded from: classes11.dex */
    public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Item>>, Object> {
        final /* synthetic */ bv1<? extends Item> $manager;
        final /* synthetic */ boolean $requestNetwork;
        Object L$0;
        boolean Z$0;
        int label;

        /* compiled from: ResourceLoader.kt */
        /* loaded from: classes11.dex */
        public static final class a extends nqk<Item> {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ CancellableContinuation<List<? extends Item>> f12314a;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(CancellableContinuationImpl cancellableContinuationImpl) {
                super(null, 1, null);
                this.f12314a = cancellableContinuationImpl;
            }

            @Override // com.oplus.aiunit.vision.nqk, com.oplus.aiunit.vision.nae
            public final void onError(ErrorCode errorCode) {
                Intrinsics.checkNotNullParameter(errorCode, "errCode");
                Result.Companion companion = Result.Companion;
                this.f12314a.resumeWith(Result.m99constructorimpl(CollectionsKt.emptyList()));
            }

            @Override // com.oplus.aiunit.vision.nqk, com.oplus.aiunit.vision.nae
            public final void onLoadFinish(List<? extends Item> list) {
                Intrinsics.checkNotNullParameter(list, "items");
                this.f12314a.resumeWith(Result.m99constructorimpl(list));
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(bv1<? extends Item> bv1, boolean z, Continuation<? super d> continuation) {
            super(2, continuation);
            this.$manager = bv1;
            this.$requestNetwork = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.$manager, this.$requestNetwork, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                bv1<? extends Item> bv1 = this.$manager;
                boolean z = this.$requestNetwork;
                this.L$0 = bv1;
                this.Z$0 = z;
                this.label = 1;
                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), 1);
                cancellableContinuationImpl.initCancellability();
                bv1.loadList(z, new a(cancellableContinuationImpl));
                obj = cancellableContinuationImpl.getResult();
                if (obj == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                bv1 bv12 = (bv1) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Item>> continuation) {
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.bv1<? extends com.oplus.gallery.videoeditorpage.resource.room.bean.Item>> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xxi(List<? extends bv1<? extends Item>> list, boolean z, yxi yxi, Continuation<? super xxi> continuation) {
        super(2, continuation);
        this.$resourceManagers = list;
        this.$requestNetwork = z;
        this.this$0 = yxi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        xxi xxi = new xxi(this.$resourceManagers, this.$requestNetwork, this.this$0, continuation);
        xxi.L$0 = obj;
        return xxi;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:62:0x0129 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:66:0x01ba */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r16v2. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x015e  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x01d0 A[RETURN] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r27) {
        /*
        // Method dump skipped, instructions count: 468
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xxi.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((xxi) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
