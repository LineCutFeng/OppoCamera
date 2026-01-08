package com.oplus.aiunit.vision;

import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: GifSynthesisTipOperation.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.GifSynthesisTipOperation$downloadOrigAndDoAction$1$1", f = "GifSynthesisTipOperation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nGifSynthesisTipOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GifSynthesisTipOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/GifSynthesisTipOperation$downloadOrigAndDoAction$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,357:1\n1#2:358\n*E\n"})
/* loaded from: classes8.dex */
public final class b59 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ BaseFragment $this_apply;
    int label;
    final /* synthetic */ c59 this$0;

    /* compiled from: GifSynthesisTipOperation.kt */
    /* loaded from: classes8.dex */
    public static final class a implements y18 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ BaseFragment f2218a;
        public final /* synthetic */ c59 b;

        public a(BaseFragment baseFragment, c59 c59) {
            this.f2218a = baseFragment;
            this.b = c59;
        }

        @Override // com.oplus.aiunit.vision.y18
        public final void a(int i, String str, boolean z) {
            BaseFragment baseFragment = this.f2218a;
            Intrinsics.checkNotNullExpressionValue(baseFragment, "$this_apply");
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(baseFragment), tfj.i(Dispatchers.INSTANCE), null, new a59(z, this.b, i, str, null), 2, null);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b59(BaseFragment baseFragment, c59 c59, Continuation<? super b59> continuation) {
        super(2, continuation);
        this.$this_apply = baseFragment;
        this.this$0 = c59;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new b59(this.$this_apply, this.this$0, continuation);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:32:0x0078 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r2v11. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.ArrayList<com.oplus.aiunit.vision.fue>] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.util.ArrayList] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x008b  */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            if (r0 != 0) goto L_0x00b2
            kotlin.ResultKt.throwOnFailure(r6)
            com.oplus.gallery.basebiz.uikit.fragment.BaseFragment r6 = r5.$this_apply
            androidx.fragment.app.FragmentActivity r6 = r6.getActivity()
            if (r6 == 0) goto L_0x00af
            com.oplus.aiunit.vision.c59 r0 = r5.this$0
            com.oplus.gallery.basebiz.uikit.fragment.BaseFragment r5 = r5.$this_apply
            com.oplus.aiunit.vision.yv7 r1 = new com.oplus.aiunit.vision.yv7
            boolean r2 = r0.m
            if (r2 == 0) goto L_0x0062
            java.lang.String r2 = r0.w
            com.oplus.aiunit.vision.fue r2 = com.oplus.aiunit.vision.fue.b(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            com.oplus.gallery.business_lib.model.data.base.MediaObject r2 = com.oplus.aiunit.vision.j45.g(r2)
            boolean r3 = r2 instanceof com.oplus.aiunit.vision.wmc
            if (r3 == 0) goto L_0x0030
            com.oplus.aiunit.vision.wmc r2 = (com.oplus.aiunit.vision.wmc) r2
            goto L_0x0031
        L_0x0030:
            r2 = 0
        L_0x0031:
            if (r2 == 0) goto L_0x0076
            r3 = 0
            int r4 = r2.q()
            java.util.List r2 = r2.M(r3, r4)
            java.lang.String r3 = "getSubMediaItem(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r3 = new java.util.ArrayList
            int r4 = kotlin.collections.CollectionsKt.h(r2)
            r3.<init>(r4)
            java.util.Iterator r2 = r2.iterator()
        L_0x0050:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x0078
            java.lang.Object r4 = r2.next()
            com.oplus.aiunit.vision.qlc r4 = (com.oplus.aiunit.vision.qlc) r4
            com.oplus.aiunit.vision.fue r4 = r4.b
            r3.add(r4)
            goto L_0x0050
        L_0x0062:
            boolean r2 = r0.n
            if (r2 == 0) goto L_0x0076
            java.lang.String r2 = r0.q
            com.oplus.aiunit.vision.fue r2 = com.oplus.aiunit.vision.fue.b(r2)
            java.lang.String r3 = "fromString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            java.util.List r3 = kotlin.collections.CollectionsKt.listOf(r2)
            goto L_0x0078
        L_0x0076:
            java.util.ArrayList<com.oplus.aiunit.vision.fue> r3 = r0.j
        L_0x0078:
            com.oplus.aiunit.vision.b59$a r2 = new com.oplus.aiunit.vision.b59$a
            r2.<init>(r5, r0)
            com.oplus.gallery.business_lib.fileprocessor.FileProcessScene r5 = com.oplus.gallery.business_lib.fileprocessor.FileProcessScene.DOWNLOAD_ORIGIN_SCENE_GIF_SYNTHESIS
            r1.<init>(r6, r3, r2, r5)
            r1.a()
            com.oplus.aiunit.vision.mp1 r5 = r1.b()
            if (r5 == 0) goto L_0x00af
            com.oplus.aiunit.vision.wv7.c(r5)
            java.lang.ref.WeakReference<androidx.lifecycle.Lifecycle> r6 = r0.h
            if (r6 == 0) goto L_0x00af
            java.lang.Object r6 = r6.get()
            androidx.lifecycle.Lifecycle r6 = (androidx.lifecycle.Lifecycle) r6
            if (r6 == 0) goto L_0x00af
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "lifecycle"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.oplus.gallery.business_lib.fileprocessor.BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1 r0 = new com.oplus.gallery.business_lib.fileprocessor.BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1
            r0.<init>(r6, r5)
            com.oplus.aiunit.vision.fw4.d(r0)
        L_0x00af:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L_0x00b2:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.b59.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((b59) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
