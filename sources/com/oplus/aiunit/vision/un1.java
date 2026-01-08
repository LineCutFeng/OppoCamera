package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.sig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: BaseCastService.kt */
/* loaded from: classes9.dex */
public abstract class un1 implements x5a {

    /* renamed from: a  reason: collision with root package name */
    public t5a f10888a;
    public final LinkedHashMap b = new LinkedHashMap();
    public final b c = new b(this);
    public final ArrayList d = new ArrayList();
    public final d e = new d(this);
    public Function1<? super Boolean, Unit> f;

    /* compiled from: BaseCastService.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "changeToMirrorIfNecessary do nothing.";
        }
    }

    /* compiled from: BaseCastService.kt */
    /* loaded from: classes9.dex */
    public static final class d implements w5a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ un1 f10891a;

        /* compiled from: BaseCastService.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.cast.BaseCastService$remoteControllerListener$1$onError$1", f = "BaseCastService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nBaseCastService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseCastService.kt\ncom/oplus/gallery/framework/abilities/cast/BaseCastService$remoteControllerListener$1$onError$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,190:1\n1855#2,2:191\n*S KotlinDebug\n*F\n+ 1 BaseCastService.kt\ncom/oplus/gallery/framework/abilities/cast/BaseCastService$remoteControllerListener$1$onError$1\n*L\n61#1:191,2\n*E\n"})
        /* loaded from: classes9.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ int $errorCode;
            int label;
            final /* synthetic */ un1 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(un1 un1, int i, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = un1;
                this.$errorCode = i;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$errorCode, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    ArrayList arrayList = this.this$0.d;
                    int i = this.$errorCode;
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((w5a) it.next()).onError(i);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: BaseCastService.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.cast.BaseCastService$remoteControllerListener$1$onLoading$1", f = "BaseCastService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nBaseCastService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseCastService.kt\ncom/oplus/gallery/framework/abilities/cast/BaseCastService$remoteControllerListener$1$onLoading$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,190:1\n1855#2,2:191\n*S KotlinDebug\n*F\n+ 1 BaseCastService.kt\ncom/oplus/gallery/framework/abilities/cast/BaseCastService$remoteControllerListener$1$onLoading$1\n*L\n55#1:191,2\n*E\n"})
        /* loaded from: classes9.dex */
        public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ un1 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(un1 un1, Continuation<? super b> continuation) {
                super(2, continuation);
                this.this$0 = un1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    Iterator it = this.this$0.d.iterator();
                    while (it.hasNext()) {
                        ((w5a) it.next()).onLoading();
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: BaseCastService.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.cast.BaseCastService$remoteControllerListener$1$onPlaybackCompletion$1", f = "BaseCastService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nBaseCastService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseCastService.kt\ncom/oplus/gallery/framework/abilities/cast/BaseCastService$remoteControllerListener$1$onPlaybackCompletion$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,190:1\n1855#2,2:191\n*S KotlinDebug\n*F\n+ 1 BaseCastService.kt\ncom/oplus/gallery/framework/abilities/cast/BaseCastService$remoteControllerListener$1$onPlaybackCompletion$1\n*L\n97#1:191,2\n*E\n"})
        /* loaded from: classes9.dex */
        public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ un1 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(un1 un1, Continuation<? super c> continuation) {
                super(2, continuation);
                this.this$0 = un1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    Iterator it = this.this$0.d.iterator();
                    while (it.hasNext()) {
                        ((w5a) it.next()).f();
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: BaseCastService.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.cast.BaseCastService$remoteControllerListener$1$onPlaybackPause$1", f = "BaseCastService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nBaseCastService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseCastService.kt\ncom/oplus/gallery/framework/abilities/cast/BaseCastService$remoteControllerListener$1$onPlaybackPause$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,190:1\n1855#2,2:191\n*S KotlinDebug\n*F\n+ 1 BaseCastService.kt\ncom/oplus/gallery/framework/abilities/cast/BaseCastService$remoteControllerListener$1$onPlaybackPause$1\n*L\n85#1:191,2\n*E\n"})
        /* renamed from: com.oplus.aiunit.vision.un1$d$d  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0490d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ un1 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0490d(un1 un1, Continuation<? super C0490d> continuation) {
                super(2, continuation);
                this.this$0 = un1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0490d(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    Iterator it = this.this$0.d.iterator();
                    while (it.hasNext()) {
                        ((w5a) it.next()).g();
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0490d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: BaseCastService.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.cast.BaseCastService$remoteControllerListener$1$onPlaybackPositionUpdate$1", f = "BaseCastService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nBaseCastService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseCastService.kt\ncom/oplus/gallery/framework/abilities/cast/BaseCastService$remoteControllerListener$1$onPlaybackPositionUpdate$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,190:1\n1855#2,2:191\n*S KotlinDebug\n*F\n+ 1 BaseCastService.kt\ncom/oplus/gallery/framework/abilities/cast/BaseCastService$remoteControllerListener$1$onPlaybackPositionUpdate$1\n*L\n103#1:191,2\n*E\n"})
        /* loaded from: classes9.dex */
        public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ long $duration;
            final /* synthetic */ boolean $isPlaying;
            final /* synthetic */ long $position;
            int label;
            final /* synthetic */ un1 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public e(un1 un1, long j, long j2, boolean z, Continuation<? super e> continuation) {
                super(2, continuation);
                this.this$0 = un1;
                this.$duration = j;
                this.$position = j2;
                this.$isPlaying = z;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new e(this.this$0, this.$duration, this.$position, this.$isPlaying, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    ArrayList arrayList = this.this$0.d;
                    long j = this.$duration;
                    long j2 = this.$position;
                    boolean z = this.$isPlaying;
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((w5a) it.next()).c(j, j2, z);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: BaseCastService.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.cast.BaseCastService$remoteControllerListener$1$onPlaybackResume$1", f = "BaseCastService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nBaseCastService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseCastService.kt\ncom/oplus/gallery/framework/abilities/cast/BaseCastService$remoteControllerListener$1$onPlaybackResume$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,190:1\n1855#2,2:191\n*S KotlinDebug\n*F\n+ 1 BaseCastService.kt\ncom/oplus/gallery/framework/abilities/cast/BaseCastService$remoteControllerListener$1$onPlaybackResume$1\n*L\n79#1:191,2\n*E\n"})
        /* loaded from: classes9.dex */
        public static final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ un1 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public f(un1 un1, Continuation<? super f> continuation) {
                super(2, continuation);
                this.this$0 = un1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new f(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    Iterator it = this.this$0.d.iterator();
                    while (it.hasNext()) {
                        ((w5a) it.next()).d();
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: BaseCastService.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.cast.BaseCastService$remoteControllerListener$1$onPresentPrepared$1", f = "BaseCastService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nBaseCastService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseCastService.kt\ncom/oplus/gallery/framework/abilities/cast/BaseCastService$remoteControllerListener$1$onPresentPrepared$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,190:1\n1855#2,2:191\n*S KotlinDebug\n*F\n+ 1 BaseCastService.kt\ncom/oplus/gallery/framework/abilities/cast/BaseCastService$remoteControllerListener$1$onPresentPrepared$1\n*L\n73#1:191,2\n*E\n"})
        /* loaded from: classes9.dex */
        public static final class g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ un1 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public g(un1 un1, Continuation<? super g> continuation) {
                super(2, continuation);
                this.this$0 = un1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new g(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    Iterator it = this.this$0.d.iterator();
                    while (it.hasNext()) {
                        ((w5a) it.next()).e();
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: BaseCastService.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.cast.BaseCastService$remoteControllerListener$1$onPresentStart$1", f = "BaseCastService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nBaseCastService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseCastService.kt\ncom/oplus/gallery/framework/abilities/cast/BaseCastService$remoteControllerListener$1$onPresentStart$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,190:1\n1855#2,2:191\n*S KotlinDebug\n*F\n+ 1 BaseCastService.kt\ncom/oplus/gallery/framework/abilities/cast/BaseCastService$remoteControllerListener$1$onPresentStart$1\n*L\n67#1:191,2\n*E\n"})
        /* loaded from: classes9.dex */
        public static final class h extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ un1 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public h(un1 un1, Continuation<? super h> continuation) {
                super(2, continuation);
                this.this$0 = un1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new h(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    Iterator it = this.this$0.d.iterator();
                    while (it.hasNext()) {
                        ((w5a) it.next()).b();
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((h) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: BaseCastService.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.cast.BaseCastService$remoteControllerListener$1$onPresentStop$1", f = "BaseCastService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nBaseCastService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseCastService.kt\ncom/oplus/gallery/framework/abilities/cast/BaseCastService$remoteControllerListener$1$onPresentStop$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,190:1\n1855#2,2:191\n*S KotlinDebug\n*F\n+ 1 BaseCastService.kt\ncom/oplus/gallery/framework/abilities/cast/BaseCastService$remoteControllerListener$1$onPresentStop$1\n*L\n91#1:191,2\n*E\n"})
        /* loaded from: classes9.dex */
        public static final class i extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ un1 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public i(un1 un1, Continuation<? super i> continuation) {
                super(2, continuation);
                this.this$0 = un1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new i(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    Iterator it = this.this$0.d.iterator();
                    while (it.hasNext()) {
                        ((w5a) it.next()).a();
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((i) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public d(un1 un1) {
            this.f10891a = un1;
        }

        @Override // com.oplus.aiunit.vision.w5a
        public final void a() {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new i(this.f10891a, null), 2, null);
        }

        @Override // com.oplus.aiunit.vision.w5a
        public final void b() {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new h(this.f10891a, null), 2, null);
        }

        @Override // com.oplus.aiunit.vision.w5a
        public final void c(long j, long j2, boolean z) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new e(this.f10891a, j, j2, z, null), 2, null);
        }

        @Override // com.oplus.aiunit.vision.w5a
        public final void d() {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new f(this.f10891a, null), 2, null);
        }

        @Override // com.oplus.aiunit.vision.w5a
        public final void e() {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new g(this.f10891a, null), 2, null);
        }

        @Override // com.oplus.aiunit.vision.w5a
        public final void f() {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new c(this.f10891a, null), 2, null);
        }

        @Override // com.oplus.aiunit.vision.w5a
        public final void g() {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new C0490d(this.f10891a, null), 2, null);
        }

        @Override // com.oplus.aiunit.vision.w5a
        public final void onError(int i2) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new a(this.f10891a, i2, null), 2, null);
        }

        @Override // com.oplus.aiunit.vision.w5a
        public final void onLoading() {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new b(this.f10891a, null), 2, null);
        }
    }

    @Override // com.oplus.aiunit.vision.x5a
    public void C3(Function0 function0, boolean z, boolean z2) {
        kg8.e("BaseCastService", "stopCast do nothing", null);
    }

    @Override // com.oplus.aiunit.vision.x5a
    public final boolean L5() {
        if (this.f10888a != null) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.x5a
    public void U5(com.oplus.gallery.photo_page.ui.section.castingsection.b bVar, boolean z) {
        Intrinsics.checkNotNullParameter(bVar, "listener");
        kg8.e("BaseCastService", "startSearch do nothing", null);
    }

    @Override // com.oplus.aiunit.vision.x5a
    public final void Z0(sig.e eVar) {
        if (!Intrinsics.areEqual(this.f, eVar)) {
            Function1<? super Boolean, Unit> function1 = this.f;
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
            }
            this.f = eVar;
            if (eVar != null) {
                eVar.invoke((sig.e) Boolean.TRUE);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.x5a
    public void j0() {
        kg8.e("BaseCastService", "autoCast do nothing", null);
    }

    @Override // com.oplus.aiunit.vision.x5a
    public boolean k8(t5a t5a) {
        Intrinsics.checkNotNullParameter(t5a, "castDevice");
        return false;
    }

    @Override // com.oplus.aiunit.vision.x5a
    public final void l5(z5a z5a) {
        Intrinsics.checkNotNullParameter(z5a, "listener");
        LinkedHashMap linkedHashMap = this.b;
        linkedHashMap.remove(z5a);
        kg8.e("BaseCastService", "removeCastStateListener outerCastStateListeners.size=" + linkedHashMap.size(), null);
    }

    @Override // com.oplus.aiunit.vision.x5a
    public void m1() {
        kg8.c("BaseCastService", 3, c.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.x5a
    public boolean p(int i) {
        return L5();
    }

    @Override // com.oplus.aiunit.vision.x5a
    public void q(t5a t5a) {
        Intrinsics.checkNotNullParameter(t5a, "castDevice");
        kg8.e("BaseCastService", "startCast do nothing", null);
    }

    @Override // com.oplus.aiunit.vision.x5a
    public final void q6(sig.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "listener");
        this.d.add(fVar);
    }

    @Override // com.oplus.aiunit.vision.x5a
    public void stopSearch() {
        kg8.e("BaseCastService", "stopSearch do nothing", null);
    }

    @Override // com.oplus.aiunit.vision.x5a
    public final void v3(z5a z5a) {
        Object obj;
        Intrinsics.checkNotNullParameter(z5a, "listener");
        if (!(z5a instanceof ica)) {
            obj = new a(z5a);
        } else {
            obj = (ica) z5a;
        }
        LinkedHashMap linkedHashMap = this.b;
        linkedHashMap.put(z5a, obj);
        kg8.e("BaseCastService", "addCastStateListener outerCastStateListeners.size=" + linkedHashMap.size(), null);
    }

    @Override // com.oplus.aiunit.vision.x5a
    public final void w3(sig.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "listener");
        this.d.remove(fVar);
    }

    /* compiled from: BaseCastService.kt */
    /* loaded from: classes9.dex */
    public static final class a implements ica {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ z5a f10889a;

        public a(z5a z5a) {
            this.f10889a = z5a;
        }

        @Override // com.oplus.aiunit.vision.ica
        public final void a(int i, t5a t5a, int i2) {
            Intrinsics.checkNotNullParameter(t5a, "device");
            this.f10889a.b(i);
        }

        @Override // com.oplus.aiunit.vision.z5a
        public final void b(int i) {
        }
    }

    /* compiled from: BaseCastService.kt */
    /* loaded from: classes9.dex */
    public static final class b implements ica {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ un1 f10890a;

        /* compiled from: BaseCastService.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.cast.BaseCastService$castStateListener$1$onCastStateChanged$1", f = "BaseCastService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nBaseCastService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseCastService.kt\ncom/oplus/gallery/framework/abilities/cast/BaseCastService$castStateListener$1$onCastStateChanged$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,190:1\n1855#2,2:191\n*S KotlinDebug\n*F\n+ 1 BaseCastService.kt\ncom/oplus/gallery/framework/abilities/cast/BaseCastService$castStateListener$1$onCastStateChanged$1\n*L\n42#1:191,2\n*E\n"})
        /* loaded from: classes9.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ t5a $device;
            final /* synthetic */ int $errorCode;
            final /* synthetic */ int $state;
            int label;
            final /* synthetic */ un1 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(un1 un1, int i, t5a t5a, int i2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = un1;
                this.$state = i;
                this.$device = t5a;
                this.$errorCode = i2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$state, this.$device, this.$errorCode, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    int i = this.$state;
                    t5a t5a = this.$device;
                    int i2 = this.$errorCode;
                    for (ica ica : this.this$0.b.values()) {
                        ica.a(i, t5a, i2);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public b(un1 un1) {
            this.f10890a = un1;
        }

        @Override // com.oplus.aiunit.vision.ica
        public final void a(int i, t5a t5a, int i2) {
            Intrinsics.checkNotNullParameter(t5a, "device");
            StringBuilder sb = new StringBuilder("castStateListener onCastStateChanged state=");
            sb.append(i);
            sb.append(" size=");
            un1 un1 = this.f10890a;
            sb.append(un1.b.size());
            kg8.e("BaseCastService", sb.toString(), null);
            if (i == 2) {
                un1.f10888a = t5a;
            } else if (i == 3 || i == 4) {
                un1.f10888a = null;
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new a(this.f10890a, i, t5a, i2, null), 2, null);
        }

        @Override // com.oplus.aiunit.vision.z5a
        public final void b(int i) {
        }
    }
}
