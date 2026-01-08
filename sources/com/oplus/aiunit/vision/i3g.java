package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PhotoMenuActionRule.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuActionRule$isQuickCShotList$1", f = "PhotoMenuActionRule.kt", i = {}, l = {271}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class i3g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $galleryId;
    final /* synthetic */ Ref.BooleanRef $hasQuick;
    int label;
    final /* synthetic */ j3g this$0;

    /* compiled from: PhotoMenuActionRule.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuActionRule$isQuickCShotList$1$queryJob$1", f = "PhotoMenuActionRule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nPhotoMenuActionRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoMenuActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuActionRule$isQuickCShotList$1$queryJob$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,538:1\n1855#2,2:539\n*S KotlinDebug\n*F\n+ 1 PhotoMenuActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuActionRule$isQuickCShotList$1$queryJob$1\n*L\n264#1:539,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $galleryId;
        final /* synthetic */ Ref.BooleanRef $hasQuick;
        int label;
        final /* synthetic */ j3g this$0;

        /* compiled from: PhotoMenuActionRule.kt */
        /* renamed from: com.oplus.aiunit.vision.i3g$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0243a extends Lambda implements Function0<Unit> {
            final /* synthetic */ int $galleryId;
            final /* synthetic */ Ref.ObjectRef<List<qlc>> $mediaItemList;
            final /* synthetic */ j3g this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0243a(Ref.ObjectRef<List<qlc>> objectRef, j3g j3g, int i) {
                super(0);
                this.$mediaItemList = objectRef;
                this.this$0 = j3g;
                this.$galleryId = i;
            }

            /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List, T] */
            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                Ref.ObjectRef<List<qlc>> objectRef = this.$mediaItemList;
                mdi mdi = this.this$0.i;
                int i = this.$galleryId;
                mdi.getClass();
                objectRef.element = mdi.f(i);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(j3g j3g, int i, Ref.BooleanRef booleanRef, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = j3g;
            this.$galleryId = i;
            this.$hasQuick = booleanRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$galleryId, this.$hasQuick, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                Ref.ObjectRef b = ou8.b(obj);
                qi8.b("PhotoMenuActionRule.isQuickCShotList", new C0243a(b, this.this$0, this.$galleryId));
                List<qlc> list = (List) b.element;
                if (list != null) {
                    Ref.BooleanRef booleanRef = this.$hasQuick;
                    for (qlc qlc : list) {
                        if (kr7.g(qlc)) {
                            booleanRef.element = true;
                            return Unit.INSTANCE;
                        }
                    }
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
    public i3g(j3g j3g, int i, Ref.BooleanRef booleanRef, Continuation<? super i3g> continuation) {
        super(2, continuation);
        this.this$0 = j3g;
        this.$galleryId = i;
        this.$hasQuick = booleanRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new i3g(this.this$0, this.$galleryId, this.$hasQuick, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Job job = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.b(Dispatchers.INSTANCE), null, new a(this.this$0, this.$galleryId, this.$hasQuick, null), 2, null);
            this.label = 1;
            if (job.join(this) == coroutine_suspended) {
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
        return ((i3g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
