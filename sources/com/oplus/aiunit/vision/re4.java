package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.collagepage.viewmodel.CollagePrebuildArtifact;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: CollagePopoutViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.popout.CollagePopoutViewModel$extractLivePhoto$2$1", f = "CollagePopoutViewModel.kt", i = {}, l = {839}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class re4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $assetSlot;
    final /* synthetic */ CompletableDeferred<Boolean> $completableDeferred;
    final /* synthetic */ Ref.ObjectRef<CollagePrebuildArtifact.a.b> $contentError;
    final /* synthetic */ Ref.ObjectRef<Uri> $imageUri;
    final /* synthetic */ int $layoutSlot;
    final /* synthetic */ CollageViewModel $this_apply;
    final /* synthetic */ Uri $uri;
    final /* synthetic */ Ref.ObjectRef<Uri> $videoUri;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: CollagePopoutViewModel.kt */
    @SourceDebugExtension({"SMAP\nCollagePopoutViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollagePopoutViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/popout/CollagePopoutViewModel$extractLivePhoto$2$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1077:1\n1#2:1078\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a<T> implements FlowCollector {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ CoroutineScope f9391a;
        public final /* synthetic */ Ref.ObjectRef<Uri> b;
        public final /* synthetic */ Ref.ObjectRef<Uri> c;
        public final /* synthetic */ CompletableDeferred<Boolean> d;
        public final /* synthetic */ Ref.ObjectRef<CollagePrebuildArtifact.a.b> e;
        public final /* synthetic */ Uri f;
        public final /* synthetic */ int g;
        public final /* synthetic */ int h;

        public a(CoroutineScope coroutineScope, Ref.ObjectRef<Uri> objectRef, Ref.ObjectRef<Uri> objectRef2, CompletableDeferred<Boolean> completableDeferred, Ref.ObjectRef<CollagePrebuildArtifact.a.b> objectRef3, Uri uri, int i, int i2) {
            this.f9391a = coroutineScope;
            this.b = objectRef;
            this.c = objectRef2;
            this.d = completableDeferred;
            this.e = objectRef3;
            this.f = uri;
            this.g = i;
            this.h = i2;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            T t;
            T t2;
            boolean z;
            Set set = (Set) obj;
            CoroutineScope coroutineScope = this.f9391a;
            if (!CoroutineScopeKt.isActive(coroutineScope)) {
                return Unit.INSTANCE;
            }
            Iterator<T> it = set.iterator();
            while (true) {
                if (!it.hasNext()) {
                    t = null;
                    break;
                }
                t = it.next();
                CollagePrebuildArtifact collagePrebuildArtifact = (CollagePrebuildArtifact) t;
                if (!Intrinsics.areEqual(collagePrebuildArtifact.f13856a.f10686a, this.f) || collagePrebuildArtifact.f13856a.b != this.g) {
                    z = false;
                    continue;
                } else {
                    z = true;
                    continue;
                }
                if (z) {
                    break;
                }
            }
            CollagePrebuildArtifact collagePrebuildArtifact2 = (CollagePrebuildArtifact) t;
            CompletableDeferred<Boolean> completableDeferred = this.d;
            if (collagePrebuildArtifact2 == null) {
                kg8.H("CollagePopoutViewModel", 3, new ne4(this.h));
                CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
                completableDeferred.complete(Boxing.boxBoolean(false));
                return Unit.INSTANCE;
            }
            Map<CollagePrebuildArtifact.ArtifactType, CollagePrebuildArtifact.a> b = collagePrebuildArtifact2.b();
            CollagePrebuildArtifact.ArtifactType artifactType = CollagePrebuildArtifact.ArtifactType.LIVE_PHOTO_COVER;
            CollagePrebuildArtifact.a aVar = b.get(artifactType);
            Map<CollagePrebuildArtifact.ArtifactType, CollagePrebuildArtifact.a> b2 = collagePrebuildArtifact2.b();
            CollagePrebuildArtifact.ArtifactType artifactType2 = CollagePrebuildArtifact.ArtifactType.TRANSCODE_FOR_POPOUT;
            CollagePrebuildArtifact.a aVar2 = b2.get(artifactType2);
            kg8.c("CollagePopoutViewModel", 3, new oe4(aVar, aVar2));
            if (((aVar instanceof CollagePrebuildArtifact.a.e) || (aVar instanceof CollagePrebuildArtifact.a.g)) && ((aVar2 instanceof CollagePrebuildArtifact.a.e) || (aVar2 instanceof CollagePrebuildArtifact.a.g))) {
                T t3 = (T) collagePrebuildArtifact2.c().get(artifactType);
                if (t3 == null) {
                    t3 = (T) Uri.EMPTY;
                }
                this.b.element = t3;
                T t4 = (T) collagePrebuildArtifact2.c().get(artifactType2);
                if (t4 == null) {
                    t4 = (T) Uri.EMPTY;
                }
                this.c.element = t4;
                CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
                completableDeferred.complete(Boxing.boxBoolean(true));
            } else {
                boolean z2 = aVar instanceof CollagePrebuildArtifact.a.b;
                if (z2 || (aVar2 instanceof CollagePrebuildArtifact.a.b)) {
                    kg8.H("CollagePopoutViewModel", 3, new pe4(aVar, aVar2));
                    if (z2) {
                        t2 = (T) ((CollagePrebuildArtifact.a.b) aVar);
                    } else {
                        t2 = null;
                    }
                    if (t2 == null) {
                        if (aVar2 instanceof CollagePrebuildArtifact.a.b) {
                            t2 = (T) ((CollagePrebuildArtifact.a.b) aVar2);
                        } else {
                            t2 = null;
                        }
                    }
                    this.e.element = t2;
                    CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
                    completableDeferred.complete(Boxing.boxBoolean(false));
                } else {
                    kg8.c("CollagePopoutViewModel", 3, qe4.INSTANCE);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public re4(CollageViewModel collageViewModel, Ref.ObjectRef<Uri> objectRef, Ref.ObjectRef<Uri> objectRef2, CompletableDeferred<Boolean> completableDeferred, Ref.ObjectRef<CollagePrebuildArtifact.a.b> objectRef3, Uri uri, int i, int i2, Continuation<? super re4> continuation) {
        super(2, continuation);
        this.$this_apply = collageViewModel;
        this.$imageUri = objectRef;
        this.$videoUri = objectRef2;
        this.$completableDeferred = completableDeferred;
        this.$contentError = objectRef3;
        this.$uri = uri;
        this.$assetSlot = i;
        this.$layoutSlot = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        re4 re4 = new re4(this.$this_apply, this.$imageUri, this.$videoUri, this.$completableDeferred, this.$contentError, this.$uri, this.$assetSlot, this.$layoutSlot, continuation);
        re4.L$0 = obj;
        return re4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            StateFlow asStateFlow = FlowKt.asStateFlow(this.$this_apply.L().g);
            a aVar = new a(coroutineScope, this.$imageUri, this.$videoUri, this.$completableDeferred, this.$contentError, this.$uri, this.$assetSlot, this.$layoutSlot);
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
        return ((re4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
