package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.b4a;
import com.oplus.aiunit.vision.d4a;
import com.oplus.aiunit.vision.gyk;
import com.oplus.aiunit.vision.z8a;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.framework.abilities.editing.track.IAvTrack;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: SlowMotionPipelineImpl.kt */
/* loaded from: classes10.dex */
public final class myk extends Lambda implements Function0<Flow<? extends Map<String, ? extends Object>>> {
    final /* synthetic */ pyk $record;
    final /* synthetic */ gyk this$0;

    /* compiled from: SlowMotionPipelineImpl.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.edit.vm.slowmotion.SlowMotionPipelineImpl$request$1$1", f = "SlowMotionPipelineImpl.kt", i = {}, l = {192}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nSlowMotionPipelineImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlowMotionPipelineImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/vm/slowmotion/SlowMotionPipelineImpl$request$1$1\n+ 2 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,371:1\n90#2,6:372\n*S KotlinDebug\n*F\n+ 1 SlowMotionPipelineImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/vm/slowmotion/SlowMotionPipelineImpl$request$1$1\n*L\n164#1:372,6\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<ProducerScope<? super Map<String, ? extends Object>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<Function0<Unit>> $cancelFunc;
        final /* synthetic */ pyk $record;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ gyk this$0;

        /* compiled from: SlowMotionPipelineImpl.kt */
        /* renamed from: com.oplus.aiunit.vision.myk$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0337a extends Lambda implements Function0<Unit> {
            final /* synthetic */ a4a $avClip;
            final /* synthetic */ d4a $effectUsage;
            final /* synthetic */ c9a $session;

            /* compiled from: SlowMotionPipelineImpl.kt */
            /* renamed from: com.oplus.aiunit.vision.myk$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0338a extends Lambda implements Function0<String> {
                public static final C0338a INSTANCE = new C0338a();

                public C0338a() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "request: do cancel.";
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0337a(c9a c9a, a4a a4a, d4a d4a) {
                super(0);
                this.$session = c9a;
                this.$avClip = a4a;
                this.$effectUsage = d4a;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                kg8.s("SlowMotionPipelineImpl", 3, null, C0338a.INSTANCE, 4);
                this.$session.a().X(this.$avClip, this.$effectUsage);
            }
        }

        /* compiled from: SlowMotionPipelineImpl.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<Unit> {
            final /* synthetic */ d4a $effectUsage;
            final /* synthetic */ d4a.a $observer;
            final /* synthetic */ Function1<mp6, Unit> $resultCallback;
            final /* synthetic */ c9a $session;
            final /* synthetic */ gyk this$0;

            /* compiled from: SlowMotionPipelineImpl.kt */
            /* renamed from: com.oplus.aiunit.vision.myk$a$b$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0339a extends Lambda implements Function0<String> {
                public static final C0339a INSTANCE = new C0339a();

                public C0339a() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "request: callbackFlow is closed.";
                }
            }

            /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.mp6, kotlin.Unit> */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(d4a d4a, d4a.a aVar, Function1<? super mp6, Unit> function1, gyk gyk, c9a c9a) {
                super(0);
                this.$effectUsage = d4a;
                this.$observer = aVar;
                this.$resultCallback = function1;
                this.this$0 = gyk;
                this.$session = c9a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v6, types: [com.oplus.gallery.framework.app.GalleryApplication] */
            /* JADX WARN: Type inference failed for: r0v11 */
            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                kg8.c("SlowMotionPipelineImpl", 3, C0339a.INSTANCE);
                this.$effectUsage.h("slow_motion_result", this.$observer);
                this.$effectUsage.f(this.$resultCallback);
                gyk gyk = this.this$0;
                c9a c9a = this.$session;
                Context applicationContext = gyk.b.getApplicationContext();
                Throwable th = null;
                GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : th;
                z8a z8a = (z8a) (galleryApplication != 0 ? galleryApplication.a(z8a.class) : th);
                if (z8a != null) {
                    try {
                        z8a.r2(c9a.m());
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } finally {
                            AutoCloseableKt.closeFinally(z8a, th2);
                        }
                    }
                }
            }
        }

        /* compiled from: SlowMotionPipelineImpl.kt */
        /* loaded from: classes10.dex */
        public static final class c extends Lambda implements Function1<e4a, Unit> {
            final /* synthetic */ pyk $record;

            /* compiled from: SlowMotionPipelineImpl.kt */
            /* renamed from: com.oplus.aiunit.vision.myk$a$c$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public /* synthetic */ class C0340a extends FunctionReferenceImpl implements Function2<String, Object, Unit> {
                public C0340a(Object obj) {
                    super(2, obj, e4a.class, "setArg", "setArg(Ljava/lang/String;Ljava/lang/Object;)V", 0);
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(String str, Object obj) {
                    invoke(str, obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(String str, Object obj) {
                    Intrinsics.checkNotNullParameter(str, "p0");
                    ((e4a) this.receiver).a(obj, str);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(pyk pyk) {
                super(1);
                this.$record = pyk;
            }

            /* access modifiers changed from: private */
            public static final void invoke$lambda$0(Function2 function2, Object obj, Object obj2) {
                Intrinsics.checkNotNullParameter(function2, "$tmp0");
                function2.invoke(obj, obj2);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(e4a e4a) {
                invoke(e4a);
                return Unit.INSTANCE;
            }

            public final void invoke(e4a e4a) {
                Intrinsics.checkNotNullParameter(e4a, "$this$addEffect");
                this.$record.a(null).forEach(new nyk(new C0340a(e4a)));
            }
        }

        /* compiled from: SlowMotionPipelineImpl.kt */
        /* loaded from: classes10.dex */
        public static final class d extends Lambda implements Function0<String> {
            final /* synthetic */ String $key;
            final /* synthetic */ Object $value;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(String str, Object obj) {
                super(0);
                this.$key = str;
                this.$value = obj;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "request: observer: key:" + this.$key + ", value:" + this.$value;
            }
        }

        /* compiled from: SlowMotionPipelineImpl.kt */
        /* loaded from: classes10.dex */
        public static final class e extends Lambda implements Function1<mp6, Unit> {
            final /* synthetic */ ProducerScope<Map<String, ? extends Object>> $$this$callbackFlow;

            /* compiled from: SlowMotionPipelineImpl.kt */
            /* renamed from: com.oplus.aiunit.vision.myk$a$e$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0341a extends Lambda implements Function0<String> {
                final /* synthetic */ mp6 $state;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0341a(mp6 mp6) {
                    super(0);
                    this.$state = mp6;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "request: resultCallback: " + this.$state;
                }
            }

            /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlinx.coroutines.channels.ProducerScope<? super java.util.Map<java.lang.String, ? extends java.lang.Object>> */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public e(ProducerScope<? super Map<String, ? extends Object>> producerScope) {
                super(1);
                this.$$this$callbackFlow = producerScope;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(mp6 mp6) {
                invoke(mp6);
                return Unit.INSTANCE;
            }

            public final void invoke(mp6 mp6) {
                Intrinsics.checkNotNullParameter(mp6, "state");
                kg8.c("SlowMotionPipelineImpl", 3, new C0341a(mp6));
                if (!mp6.b.isSuccess()) {
                    ProducerScope<Map<String, ? extends Object>> producerScope = this.$$this$callbackFlow;
                    Map<String, Integer> map = ryk.h;
                    producerScope.mo1583trySendJP2dKIU(ryk.h);
                }
                SendChannel.DefaultImpls.close$default(this.$$this$callbackFlow, null, 1, null);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(gyk gyk, Ref.ObjectRef<Function0<Unit>> objectRef, pyk pyk, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = gyk;
            this.$cancelFunc = objectRef;
            this.$record = pyk;
        }

        /* access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(ProducerScope producerScope, String str, Object obj) {
            Map<String, Integer> map;
            kg8.c("SlowMotionPipelineImpl", 3, new d(str, obj));
            if (obj instanceof Map) {
                map = (Map) obj;
            } else {
                map = null;
            }
            if (map == null) {
                Map<String, Integer> map2 = ryk.h;
                map = ryk.h;
            }
            producerScope.mo1583trySendJP2dKIU(map);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.this$0, this.$cancelFunc, this.$record, continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        /* JADX INFO: finally extract failed */
        /* JADX WARN: Type inference failed for: r7v5, types: [T, com.oplus.aiunit.vision.myk$a$a] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            GalleryApplication galleryApplication;
            AutoCloseable autoCloseable;
            c9a c9a;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ProducerScope producerScope = (ProducerScope) this.L$0;
                Context applicationContext = this.this$0.b.getApplicationContext();
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication = null;
                }
                if (galleryApplication != null) {
                    autoCloseable = galleryApplication.a(z8a.class);
                } else {
                    autoCloseable = null;
                }
                z8a z8a = (z8a) autoCloseable;
                if (z8a != null) {
                    try {
                        c9a a2 = z8a.a.a(z8a, new gyk.a(), null, jyk.INSTANCE, 5);
                        AutoCloseableKt.closeFinally(z8a, null);
                        c9a = a2;
                    } finally {
                        try {
                            throw th;
                        } catch (Throwable th) {
                        }
                    }
                } else {
                    c9a = null;
                }
                if (c9a == null) {
                    gyk gyk = this.this$0;
                    Map<String, Integer> map = ryk.h;
                    gyk.getClass();
                    producerScope.mo1583trySendJP2dKIU(map);
                    SendChannel.DefaultImpls.close$default(producerScope, null, 1, null);
                    return Unit.INSTANCE;
                }
                r96 r96 = (r96) c9a;
                bh1 a3 = r96.a();
                wg1 c2 = a3.c(a3.n("SlowMotion", IAvTrack.AvTrackType.VIDEO), a3.a(Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888)), fhm.d, "");
                List unused = r96.p.a(false, false);
                d4a c3 = b4a.a.c(r96.a(), c2, AvEffect.e0.f14101a, false, new c(this.$record), 12);
                this.$cancelFunc.element = new C0337a(c9a, c2, c3);
                lyk lyk = new lyk(producerScope);
                e eVar = new e(producerScope);
                fh1 fh1 = (fh1) c3;
                fh1.e("slow_motion_result", lyk);
                fh1.g(eVar);
                b bVar = new b(fh1, lyk, eVar, this.this$0, c9a);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, bVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(ProducerScope<? super Map<String, ? extends Object>> producerScope, Continuation<? super Unit> continuation) {
            return ((a) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: SlowMotionPipelineImpl.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.edit.vm.slowmotion.SlowMotionPipelineImpl$request$1$2", f = "SlowMotionPipelineImpl.kt", i = {}, l = {201, 202}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class b extends SuspendLambda implements Function3<FlowCollector<? super Map<String, ? extends Object>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* compiled from: SlowMotionPipelineImpl.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "request: catch exception";
            }
        }

        public b(Continuation<? super b> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                Throwable th = (Throwable) this.L$1;
                kg8.m("SlowMotionPipelineImpl", 3, th, a.INSTANCE);
                if (th instanceof TimeoutCancellationException) {
                    Map<String, Integer> map = ryk.h;
                    Map<String, ?> map2 = ryk.i;
                    this.L$0 = null;
                    this.label = 1;
                    if (flowCollector.emit(map2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    Map<String, Integer> map3 = ryk.h;
                    Map<String, Integer> map4 = ryk.h;
                    this.L$0 = null;
                    this.label = 2;
                    if (flowCollector.emit(map4, this) == coroutine_suspended) {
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

        public final Object invoke(FlowCollector<? super Map<String, ? extends Object>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            b bVar = new b(continuation);
            bVar.L$0 = flowCollector;
            bVar.L$1 = th;
            return bVar.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: SlowMotionPipelineImpl.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.edit.vm.slowmotion.SlowMotionPipelineImpl$request$1$3", f = "SlowMotionPipelineImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class c extends SuspendLambda implements Function3<FlowCollector<? super Map<String, ? extends Object>>, Throwable, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<Function0<Unit>> $cancelFunc;
        /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Ref.ObjectRef<Function0<Unit>> objectRef, Continuation<? super c> continuation) {
            super(3, continuation);
            this.$cancelFunc = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Function0<Unit> function0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if ((((Throwable) this.L$0) instanceof CancellationException) && (function0 = this.$cancelFunc.element) != null) {
                    function0.invoke();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(FlowCollector<? super Map<String, ? extends Object>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            c cVar = new c(this.$cancelFunc, continuation);
            cVar.L$0 = th;
            return cVar.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public myk(gyk gyk, pyk pyk) {
        super(0);
        this.this$0 = gyk;
        this.$record = pyk;
    }

    /* Return type fixed from 'kotlinx.coroutines.flow.Flow<java.util.Map<java.lang.String, java.lang.Object>>' to match base method */
    @Override // kotlin.jvm.functions.Function0
    public final Flow<? extends Map<String, ? extends Object>> invoke() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        return FlowKt.onCompletion(FlowKt.m1612catch(FlowKt.m1615timeoutHG0u8IE(FlowKt.callbackFlow(new a(this.this$0, objectRef, this.$record, null)), gyk.g), new b(null)), new c(objectRef, null));
    }
}
