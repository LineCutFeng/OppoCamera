package com.oplus.aiunit.vision;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;
import androidx.core.app.NotificationCompat;
import androidx.core.hardware.display.DisplayManagerCompat;
import androidx.lifecycle.Lifecycle;
import com.oplus.aiunit.vision.nmb;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.gallery.cast_page.PresentationCustomContent;
import com.oplus.gallery.framework.abilities.cast.CastType;
import com.oplus.tbl.exoplayer2.extractor.ts.PsExtractor;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PresentationCast.kt */
@SourceDebugExtension({"SMAP\nPresentationCast.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PresentationCast.kt\ncom/oplus/gallery/framework/abilities/cast/protocol/presentation/PresentationCast\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,442:1\n1855#2,2:443\n1855#2,2:448\n3792#3:445\n4307#3,2:446\n1#4:450\n*S KotlinDebug\n*F\n+ 1 PresentationCast.kt\ncom/oplus/gallery/framework/abilities/cast/protocol/presentation/PresentationCast\n*L\n122#1:443,2\n192#1:448,2\n136#1:445\n136#1:446,2\n*E\n"})
/* loaded from: classes9.dex */
public final class lnh extends tn1 {
    public t73 m;
    public final Lazy n = LazyKt.lazy(c.INSTANCE);
    public final b o = new b(this);
    public s5a p;
    public boolean q;

    /* compiled from: PresentationCast.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.cast.protocol.presentation.PresentationCast$dismissPresentation$1$1", f = "PresentationCast.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ t73 $presentation;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(t73 t73, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$presentation = t73;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$presentation, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$presentation.isShowing()) {
                    this.$presentation.dismiss();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: PresentationCast.kt */
    /* loaded from: classes9.dex */
    public static final class b implements DisplayManager.DisplayListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ lnh f6845a;

        /* compiled from: PresentationCast.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.cast.protocol.presentation.PresentationCast$displayListener$1$onDisplayAdded$1", f = "PresentationCast.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes9.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ lnh this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(lnh lnh, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = lnh;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.k();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: PresentationCast.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.cast.protocol.presentation.PresentationCast$displayListener$1$onDisplayChanged$1", f = "PresentationCast.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.lnh$b$b  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0312b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ lnh this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0312b(lnh lnh, Continuation<? super C0312b> continuation) {
                super(2, continuation);
                this.this$0 = lnh;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0312b(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.k();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0312b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: PresentationCast.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.cast.protocol.presentation.PresentationCast$displayListener$1$onDisplayRemoved$1", f = "PresentationCast.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes9.dex */
        public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ lnh this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(lnh lnh, Continuation<? super c> continuation) {
                super(2, continuation);
                this.this$0 = lnh;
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
                    this.this$0.k();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public b(lnh lnh) {
            this.f6845a = lnh;
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayAdded(int i) {
            kg8.e("PresentationCast", "onDisplayAdded #" + i + " added.", null);
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.b(Dispatchers.INSTANCE), null, new a(this.f6845a, null), 2, null);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayChanged(int i) {
            kg8.e("PresentationCast", "onDisplayChanged #" + i + " changed.", null);
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.b(Dispatchers.INSTANCE), null, new C0312b(this.f6845a, null), 2, null);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayRemoved(int i) {
            kg8.e("PresentationCast", "onDisplayRemoved #" + i + " removed.", null);
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.b(Dispatchers.INSTANCE), null, new c(this.f6845a, null), 2, null);
        }
    }

    /* compiled from: PresentationCast.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<DisplayManager> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final DisplayManager invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            Object systemService = context.getSystemService(IndexProtocol.CONFIG_DISPLAY);
            if (systemService instanceof DisplayManager) {
                return (DisplayManager) systemService;
            }
            return null;
        }
    }

    /* compiled from: PresentationCast.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.cast.protocol.presentation.PresentationCast", f = "PresentationCast.kt", i = {}, l = {273, 278}, m = "onUpdateContentActionHandle", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class d extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ lnh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(lnh lnh, Continuation<? super d> continuation) {
            super(continuation);
            this.this$0 = lnh;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.j(null, null, this);
        }
    }

    /* compiled from: PresentationCast.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.cast.protocol.presentation.PresentationCast", f = "PresentationCast.kt", i = {0}, l = {PsExtractor.VIDEO_STREAM_MASK}, m = "release", n = {"this"}, s = {"L$0"})
    /* loaded from: classes9.dex */
    public static final class e extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ lnh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(lnh lnh, Continuation<? super e> continuation) {
            super(continuation);
            this.this$0 = lnh;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.y(this);
        }
    }

    public static final void g(lnh lnh, Lifecycle.Event event) {
        lnh.getClass();
        kg8.e("PresentationCast", "sendLifecycleEventAction, event=" + event, null);
        s5a s5a = lnh.p;
        if (s5a != null) {
            Intrinsics.checkNotNullParameter(event, NotificationCompat.CATEGORY_EVENT);
            nmb.a aVar = new nmb.a();
            Intrinsics.checkNotNullParameter(event, "<set-?>");
            aVar.f7655a = event;
            s5a.c(new nmb(aVar), null);
        }
    }

    @Override // com.oplus.aiunit.vision.p5a
    public final Unit A(t5a t5a, boolean z, boolean z2, Function0 function0) {
        StringBuilder sb = new StringBuilder("stopCast, castDevice=");
        sb.append(t5a);
        sb.append(" fromUser=");
        sb.append(z);
        sb.append(" changeToMirror=");
        k3c.a(sb, z2, "PresentationCast", null);
        this.q = z;
        a(1, t5a, 0);
        h();
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [V, java.lang.Boolean] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.tn1, com.oplus.aiunit.vision.p5a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void B(com.oplus.aiunit.vision.y5a r3) {
        /*
            r2 = this;
            r2.g = r3
            com.oplus.aiunit.vision.s5a r2 = r2.p
            if (r2 == 0) goto L_0x0023
            if (r3 == 0) goto L_0x000a
            r3 = 1
            goto L_0x000b
        L_0x000a:
            r3 = 0
        L_0x000b:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            com.oplus.aiunit.vision.wl4$a r0 = new com.oplus.aiunit.vision.wl4$a
            r0.<init>()
            java.lang.String r1 = "key_can_refresh_data"
            r0.f11738a = r1
            r0.b = r3
            com.oplus.aiunit.vision.wl4 r3 = new com.oplus.aiunit.vision.wl4
            r3.<init>(r0)
            r0 = 0
            r2.c(r3, r0)
        L_0x0023:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.lnh.B(com.oplus.aiunit.vision.y5a):void");
    }

    public final void h() {
        t73 t73 = this.m;
        if (t73 != null) {
            kg8.e("PresentationCast", "dismissPresentation, " + t73, null);
            if (BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE).getImmediate(), null, new a(t73, null), 2, null) != null) {
                return;
            }
        }
        this.f = false;
    }

    public final ArrayList i() {
        ArrayList arrayList;
        Display[] displays;
        boolean z;
        DisplayManager displayManager = (DisplayManager) this.n.getValue();
        boolean z2 = true;
        if (displayManager == null || (displays = displayManager.getDisplays(DisplayManagerCompat.DISPLAY_CATEGORY_PRESENTATION)) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Display display : displays) {
                kg8.e("PresentationCast", "getDevices, display=" + display, null);
                if (display == null || (display.getFlags() & 8) == 0 || display.getState() != 2) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    arrayList.add(display);
                }
            }
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            z2 = false;
        }
        if (z2) {
            kg8.e("PresentationCast", "getDevices, no device found.", null);
        }
        return arrayList;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x003c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object j(com.oplus.aiunit.vision.z5n r8, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super com.oplus.aiunit.vision.r5a, ? super java.lang.String, kotlin.Unit> r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
        // Method dump skipped, instructions count: 257
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.lnh.j(com.oplus.aiunit.vision.z5n, kotlin.jvm.functions.Function3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void k() {
        synchronized (this.h) {
            this.h.clear();
            ArrayList<Display> i = i();
            if (i != null) {
                for (Display display : i) {
                    this.h.add(new bph(display));
                }
                Unit unit = Unit.INSTANCE;
            }
        }
        c(this.h);
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.tn1, com.oplus.aiunit.vision.p5a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean p(int r8) {
        /*
            r7 = this;
            boolean r0 = super.p(r8)
            r1 = 0
            if (r0 == 0) goto L_0x0046
            com.oplus.aiunit.vision.y5a r7 = r7.g
            r0 = 1
            if (r7 == 0) goto L_0x0042
            java.lang.String r2 = r7.a(r8)
            boolean r2 = com.oplus.aiunit.vision.t0d.n(r2)
            r3 = 0
            if (r2 == 0) goto L_0x0018
            goto L_0x0019
        L_0x0018:
            r7 = r3
        L_0x0019:
            if (r7 == 0) goto L_0x0042
            int r2 = r7.j(r8)
            int r7 = r7.c(r8)
            java.lang.String r4 = "isResSupportedByDevice, offset"
            java.lang.String r5 = " width="
            java.lang.String r6 = " height="
            java.lang.StringBuilder r8 = com.oplus.aiunit.vision.bl2.a(r4, r8, r5, r2, r6)
            r8.append(r7)
            java.lang.String r8 = r8.toString()
            java.lang.String r4 = "PresentationCast"
            com.oplus.aiunit.vision.kg8.e(r4, r8, r3)
            int r2 = r2 * r7
            r7 = 2073600(0x1fa400, float:2.905732E-39)
            if (r2 > r7) goto L_0x0040
            goto L_0x0042
        L_0x0040:
            r7 = r1
            goto L_0x0043
        L_0x0042:
            r7 = r0
        L_0x0043:
            if (r7 == 0) goto L_0x0046
            r1 = r0
        L_0x0046:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.lnh.p(int):boolean");
    }

    @Override // com.oplus.aiunit.vision.p5a
    public final Unit q(t5a t5a) {
        bph bph;
        Display display;
        PresentationCustomContent i;
        kg8.e("PresentationCast", "startCast, start.", null);
        this.q = false;
        if (t5a instanceof bph) {
            bph = (bph) t5a;
        } else {
            bph = null;
        }
        if (bph == null || (display = bph.f2462a) == null) {
            kg8.e("PresentationCast", "startCast, no device. castDevice=" + t5a, null);
            return Unit.INSTANCE;
        }
        a(0, t5a, 0);
        this.c = t5a;
        pnh pnh = new pnh(this, display, t5a);
        s5a s5a = this.p;
        PresentationCustomContent presentationCustomContent = s5a;
        if (s5a == null) {
            y5a y5a = this.g;
            if (y5a == null || (i = y5a.i(CastType.PRESENTATION)) == null) {
                presentationCustomContent = null;
            } else {
                i.f13737a = new mnh(this);
                i.b = new nnh(this);
                presentationCustomContent = i;
            }
        }
        this.p = presentationCustomContent;
        if (presentationCustomContent != null) {
            pnh.invoke((pnh) presentationCustomContent);
        } else {
            kg8.o("PresentationCast", "initCustomContent content is null", null);
        }
        kg8.e("PresentationCast", "startCast, end.", null);
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.p5a
    public final Unit stopSearch() {
        DisplayManager displayManager = (DisplayManager) this.n.getValue();
        if (displayManager != null) {
            displayManager.unregisterDisplayListener(this.o);
        }
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.p5a
    public final Object t(r5a r5a, Function3<? super Integer, ? super r5a, ? super String, Unit> function3, Continuation<? super Unit> continuation) {
        kg8.e("PresentationCast", "onCastActionHandle, action=" + r5a, null);
        if (r5a instanceof z5n) {
            Object j = j((z5n) r5a, function3, continuation);
            if (j == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return j;
            }
            return Unit.INSTANCE;
        }
        s5a s5a = this.p;
        if (s5a != null) {
            s5a.c(r5a, function3);
        }
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.tn1, com.oplus.aiunit.vision.p5a
    public final boolean v() {
        boolean z;
        Object obj;
        if (this.q) {
            kg8.e("PresentationCast", "isSupportAutoCast, not need auto cast due to stop cast from user", null);
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        while (true) {
            ArrayList i = i();
            if (i == null || i.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                return true;
            }
            if (System.currentTimeMillis() - currentTimeMillis > 3000) {
                kg8.A("PresentationCast", "isSupportAutoCast, no device found.");
                return false;
            }
            try {
                Result.Companion companion = Result.Companion;
                Thread.sleep(100);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                kg8.K("PresentationCast", "isSupportAutoCast, e=" + r0.getMessage(), null);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.p5a
    public final Unit w(boolean z) {
        if (!p(0)) {
            kg8.e("PresentationCast", "startSearch, current item not support presentation cast.", null);
            return Unit.INSTANCE;
        }
        DisplayManager displayManager = (DisplayManager) this.n.getValue();
        if (displayManager != null) {
            displayManager.registerDisplayListener(this.o, null);
        }
        k();
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0035  */
    @Override // com.oplus.aiunit.vision.tn1, com.oplus.aiunit.vision.p5a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object y(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.oplus.aiunit.vision.lnh.e
            if (r0 == 0) goto L_0x0013
            r0 = r5
            com.oplus.aiunit.vision.lnh$e r0 = (com.oplus.aiunit.vision.lnh.e) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.oplus.aiunit.vision.lnh$e r0 = new com.oplus.aiunit.vision.lnh$e
            r0.<init>(r4, r5)
        L_0x0018:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            java.lang.Object r4 = r0.L$0
            com.oplus.aiunit.vision.lnh r4 = (com.oplus.aiunit.vision.lnh) r4
            kotlin.ResultKt.throwOnFailure(r5)
            goto L_0x0043
        L_0x002d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0035:
            kotlin.ResultKt.throwOnFailure(r5)
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = super.y(r0)
            if (r5 != r1) goto L_0x0043
            return r1
        L_0x0043:
            java.lang.String r5 = "PresentationCast"
            java.lang.String r0 = "release"
            r1 = 0
            com.oplus.aiunit.vision.kg8.e(r5, r0, r1)
            r5 = 0
            r4.q = r5
            r4.f = r5
            r4.p = r1
            r4.h()
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.lnh.y(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.oplus.aiunit.vision.tn1, com.oplus.aiunit.vision.p5a
    public final Unit z(Continuation continuation) {
        if (this.q) {
            kg8.e("PresentationCast", "autoCast, not need auto cast due to stop cast from user", null);
            return Unit.INSTANCE;
        } else if (!p(0)) {
            kg8.e("PresentationCast", "autoCast, current item not support presentation cast.", null);
            return Unit.INSTANCE;
        } else {
            synchronized (this.h) {
                this.h.clear();
                ArrayList<Display> i = i();
                if (i != null) {
                    for (Display display : i) {
                        this.h.add(new bph(display));
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
            if (this.h.isEmpty()) {
                kg8.o("PresentationCast", "autoCast, not found devices!", null);
                return Unit.INSTANCE;
            }
            this.d = true;
            t5a t5a = this.h.get(0);
            Intrinsics.checkNotNullExpressionValue(t5a, "get(...)");
            Unit q = q(t5a);
            if (q == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return q;
            }
            return Unit.INSTANCE;
        }
    }
}
