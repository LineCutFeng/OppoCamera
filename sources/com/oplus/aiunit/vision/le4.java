package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.collagepage.viewmodel.CollagePrebuildArtifact;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: CollagePopoutViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.popout.CollagePopoutViewModel$downsampleImage$2$1", f = "CollagePopoutViewModel.kt", i = {}, l = {781}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class le4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $assetSlot;
    final /* synthetic */ CompletableDeferred<Boolean> $completableDeferred;
    final /* synthetic */ Ref.ObjectRef<CollagePrebuildArtifact.a.b> $contentError;
    final /* synthetic */ Ref.ObjectRef<Uri> $imageUri;
    final /* synthetic */ int $layoutSlot;
    final /* synthetic */ CollageViewModel $this_apply;
    final /* synthetic */ Uri $uri;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: CollagePopoutViewModel.kt */
    @SourceDebugExtension({"SMAP\nCollagePopoutViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollagePopoutViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/popout/CollagePopoutViewModel$downsampleImage$2$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1077:1\n1#2:1078\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a<T> implements FlowCollector {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ CoroutineScope f6726a;
        public final /* synthetic */ Ref.ObjectRef<Uri> b;
        public final /* synthetic */ CompletableDeferred<Boolean> c;
        public final /* synthetic */ Ref.ObjectRef<CollagePrebuildArtifact.a.b> d;
        public final /* synthetic */ Uri e;
        public final /* synthetic */ int f;
        public final /* synthetic */ int g;

        public a(CoroutineScope coroutineScope, Ref.ObjectRef<Uri> objectRef, CompletableDeferred<Boolean> completableDeferred, Ref.ObjectRef<CollagePrebuildArtifact.a.b> objectRef2, Uri uri, int i, int i2) {
            this.f6726a = coroutineScope;
            this.b = objectRef;
            this.c = completableDeferred;
            this.d = objectRef2;
            this.e = uri;
            this.f = i;
            this.g = i2;
        }

        /* JADX WARN: Type inference failed for: r6v2, types: [T, com.oplus.gallery.collagepage.viewmodel.CollagePrebuildArtifact$a] */
        /* JADX WARNING: Unknown variable types count: 1 */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object emit(java.lang.Object r11, kotlin.coroutines.Continuation r12) {
            /*
                r10 = this;
                java.util.Set r11 = (java.util.Set) r11
                kotlinx.coroutines.CoroutineScope r12 = r10.f6726a
                boolean r0 = kotlinx.coroutines.CoroutineScopeKt.isActive(r12)
                if (r0 != 0) goto L_0x000e
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                goto L_0x00c0
            L_0x000e:
                java.util.Iterator r11 = r11.iterator()
            L_0x0012:
                boolean r0 = r11.hasNext()
                r1 = 0
                r2 = 1
                r3 = 0
                if (r0 == 0) goto L_0x003c
                java.lang.Object r0 = r11.next()
                r4 = r0
                com.oplus.gallery.collagepage.viewmodel.CollagePrebuildArtifact r4 = (com.oplus.gallery.collagepage.viewmodel.CollagePrebuildArtifact) r4
                com.oplus.aiunit.vision.u74 r5 = r4.f13856a
                android.net.Uri r5 = r5.f10686a
                android.net.Uri r6 = r10.e
                boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
                if (r5 == 0) goto L_0x0038
                com.oplus.aiunit.vision.u74 r4 = r4.f13856a
                int r4 = r4.b
                int r5 = r10.f
                if (r4 != r5) goto L_0x0038
                r4 = r2
                goto L_0x0039
            L_0x0038:
                r4 = r1
            L_0x0039:
                if (r4 == 0) goto L_0x0012
                goto L_0x003d
            L_0x003c:
                r0 = r3
            L_0x003d:
                com.oplus.gallery.collagepage.viewmodel.CollagePrebuildArtifact r0 = (com.oplus.gallery.collagepage.viewmodel.CollagePrebuildArtifact) r0
                kotlinx.coroutines.CompletableDeferred<java.lang.Boolean> r11 = r10.c
                r4 = 3
                java.lang.String r5 = "CollagePopoutViewModel"
                if (r0 != 0) goto L_0x005d
                com.oplus.aiunit.vision.he4 r0 = new com.oplus.aiunit.vision.he4
                int r10 = r10.g
                r0.<init>(r10)
                com.oplus.aiunit.vision.kg8.H(r5, r4, r0)
                kotlinx.coroutines.CoroutineScopeKt.cancel$default(r12, r3, r2, r3)
                java.lang.Boolean r10 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r1)
                r11.complete(r10)
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                goto L_0x00c0
            L_0x005d:
                java.util.Map r6 = r0.b()
                com.oplus.gallery.collagepage.viewmodel.CollagePrebuildArtifact$ArtifactType r7 = com.oplus.gallery.collagepage.viewmodel.CollagePrebuildArtifact.ArtifactType.DOWNSAMPLE_IMAGE_FOR_POPOUT
                java.lang.Object r6 = r6.get(r7)
                com.oplus.gallery.collagepage.viewmodel.CollagePrebuildArtifact$a r6 = (com.oplus.gallery.collagepage.viewmodel.CollagePrebuildArtifact.a) r6
                com.oplus.aiunit.vision.ie4 r8 = new com.oplus.aiunit.vision.ie4
                r8.<init>(r6)
                com.oplus.aiunit.vision.kg8.c(r5, r4, r8)
                boolean r8 = r6 instanceof com.oplus.gallery.collagepage.viewmodel.CollagePrebuildArtifact.a.e
                if (r8 == 0) goto L_0x0077
                r8 = r2
                goto L_0x0079
            L_0x0077:
                boolean r8 = r6 instanceof com.oplus.gallery.collagepage.viewmodel.CollagePrebuildArtifact.a.g
            L_0x0079:
                kotlin.jvm.internal.Ref$ObjectRef<android.net.Uri> r9 = r10.b
                if (r8 == 0) goto L_0x0098
                java.util.Map r10 = r0.c()
                java.lang.Object r10 = r10.get(r7)
                android.net.Uri r10 = (android.net.Uri) r10
                if (r10 != 0) goto L_0x008b
                android.net.Uri r10 = android.net.Uri.EMPTY
            L_0x008b:
                r9.element = r10
                kotlinx.coroutines.CoroutineScopeKt.cancel$default(r12, r3, r2, r3)
                java.lang.Boolean r10 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
                r11.complete(r10)
                goto L_0x00be
            L_0x0098:
                boolean r7 = r6 instanceof com.oplus.gallery.collagepage.viewmodel.CollagePrebuildArtifact.a.b
                if (r7 == 0) goto L_0x00b9
                com.oplus.aiunit.vision.je4 r7 = new com.oplus.aiunit.vision.je4
                r7.<init>(r6)
                com.oplus.aiunit.vision.kg8.H(r5, r4, r7)
                com.oplus.aiunit.vision.u74 r0 = r0.f13856a
                android.net.Uri r0 = r0.f10686a
                r9.element = r0
                kotlin.jvm.internal.Ref$ObjectRef<com.oplus.gallery.collagepage.viewmodel.CollagePrebuildArtifact$a$b> r10 = r10.d
                r10.element = r6
                kotlinx.coroutines.CoroutineScopeKt.cancel$default(r12, r3, r2, r3)
                java.lang.Boolean r10 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r1)
                r11.complete(r10)
                goto L_0x00be
            L_0x00b9:
                com.oplus.aiunit.vision.ke4 r10 = com.oplus.aiunit.vision.ke4.INSTANCE
                com.oplus.aiunit.vision.kg8.c(r5, r4, r10)
            L_0x00be:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
            L_0x00c0:
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.le4.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public le4(CollageViewModel collageViewModel, Ref.ObjectRef<Uri> objectRef, CompletableDeferred<Boolean> completableDeferred, Ref.ObjectRef<CollagePrebuildArtifact.a.b> objectRef2, Uri uri, int i, int i2, Continuation<? super le4> continuation) {
        super(2, continuation);
        this.$this_apply = collageViewModel;
        this.$imageUri = objectRef;
        this.$completableDeferred = completableDeferred;
        this.$contentError = objectRef2;
        this.$uri = uri;
        this.$assetSlot = i;
        this.$layoutSlot = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        le4 le4 = new le4(this.$this_apply, this.$imageUri, this.$completableDeferred, this.$contentError, this.$uri, this.$assetSlot, this.$layoutSlot, continuation);
        le4.L$0 = obj;
        return le4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            StateFlow asStateFlow = FlowKt.asStateFlow(this.$this_apply.L().g);
            a aVar = new a(coroutineScope, this.$imageUri, this.$completableDeferred, this.$contentError, this.$uri, this.$assetSlot, this.$layoutSlot);
            this.label = 1;
            if (asStateFlow.collect(aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((le4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
