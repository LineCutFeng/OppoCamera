package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.Choreographer;
import androidx.annotation.MainThread;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel;
import com.oplus.gallery.common.playbackcontrol.PlaybackState;
import com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Function;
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
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: PresentationPlaybackViewModel.kt */
@SourceDebugExtension({"SMAP\nPresentationPlaybackViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PresentationPlaybackViewModel.kt\ncom/oplus/gallery/cast_page/viewmodel/playbackcontrol/PresentationPlaybackViewModel\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,642:1\n81#2:643\n*S KotlinDebug\n*F\n+ 1 PresentationPlaybackViewModel.kt\ncom/oplus/gallery/cast_page/viewmodel/playbackcontrol/PresentationPlaybackViewModel\n*L\n177#1:643\n*E\n"})
/* loaded from: classes8.dex */
public final class kqh extends g83 {
    public final PresentationContentViewModel c;
    public final Function1<Integer, qlc> d;
    public final CoroutineScope e;
    public final MutableLiveData<rch> f = new MutableLiveData<>(null);
    public final MutableLiveData<PlaybackState> g = new MutableLiveData<>(null);
    public final AtomicReference<Runnable> h = new AtomicReference<>();
    public long i = -1;
    public final Choreographer j = Choreographer.getInstance();
    public final jqh k = new jqh(this);
    public final nqh l = new nqh(this);
    public final iqh m;

    /* compiled from: PresentationPlaybackViewModel.kt */
    /* loaded from: classes8.dex */
    public final class a implements AVController.c {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ kqh f6433a;

        /* compiled from: PresentationPlaybackViewModel.kt */
        /* renamed from: com.oplus.aiunit.vision.kqh$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public /* synthetic */ class C0294a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f6434a;

            static {
                int[] iArr = new int[AVController.PlaybackState.values().length];
                try {
                    iArr[AVController.PlaybackState.PREPARED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AVController.PlaybackState.STARTED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AVController.PlaybackState.PAUSED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[AVController.PlaybackState.STOPPED.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[AVController.PlaybackState.COMPLETED.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f6434a = iArr;
            }
        }

        public a(kqh kqh, PresentationContentViewModel presentationContentViewModel) {
            Intrinsics.checkNotNullParameter(presentationContentViewModel, "viewModel");
            this.f6433a = kqh;
        }

        @Override // com.oplus.gallery.standard_lib.codec.player.AVController.c
        public final void a(AVController aVController, int i, int i2, String str) {
            Intrinsics.checkNotNullParameter(aVController, "avController");
            Intrinsics.checkNotNullParameter(str, "details");
        }

        @Override // com.oplus.gallery.standard_lib.codec.player.AVController.c
        public final void b(AVController aVController, AVController.PlaybackState playbackState) {
            Intrinsics.checkNotNullParameter(aVController, "avController");
            Intrinsics.checkNotNullParameter(playbackState, "state");
            int i = C0294a.f6434a[playbackState.ordinal()];
            kqh kqh = this.f6433a;
            if (i == 1) {
                bd2.f(kqh.g, PlaybackState.PREPARED);
            } else if (i == 2) {
                bd2.f(kqh.g, PlaybackState.PLAYING);
            } else if (i == 3) {
                bd2.f(kqh.g, PlaybackState.PAUSED);
            } else if (i == 4) {
                bd2.f(kqh.g, PlaybackState.STOP);
            } else if (i != 5) {
                kg8.e("PresentationPlaybackViewModel", "onPlaybackStateChanged, ignore playbackState: " + playbackState, null);
            } else {
                bd2.f(kqh.g, PlaybackState.COMPLETED);
            }
        }

        @Override // com.oplus.gallery.standard_lib.codec.player.AVController.c
        public final void c(AVController aVController, int i, int i2, String str) {
            Intrinsics.checkNotNullParameter(aVController, "avController");
            Intrinsics.checkNotNullParameter(str, "details");
        }
    }

    /* compiled from: PresentationPlaybackViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[launchUpdatePlaybackInfoTask] task replaced, drop";
        }
    }

    /* compiled from: PresentationPlaybackViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.cast_page.viewmodel.playbackcontrol.PresentationPlaybackViewModel$launchUpdatePlaybackInfoTask$2", f = "PresentationPlaybackViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<Runnable> $task;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Ref.ObjectRef<Runnable> objectRef, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$task = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.$task, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$task.element.run();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: PresentationPlaybackViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[launchUpdatePlaybackInfoTask] task exists, skip";
        }
    }

    /* compiled from: PresentationPlaybackViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class e implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f6435a;

        public e(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f6435a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f6435a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f6435a;
        }

        public final int hashCode() {
            return this.f6435a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f6435a.invoke(obj);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kqh(PresentationContentViewModel presentationContentViewModel, poh poh, iwh iwh, CoroutineScope coroutineScope) {
        super(presentationContentViewModel);
        Intrinsics.checkNotNullParameter(presentationContentViewModel, "pageViewModel");
        Intrinsics.checkNotNullParameter(poh, "mediaItemGetter");
        Intrinsics.checkNotNullParameter(iwh, "workerSession");
        Intrinsics.checkNotNullParameter(coroutineScope, "queueWorkScope");
        this.c = presentationContentViewModel;
        this.d = poh;
        this.e = coroutineScope;
        this.m = new iqh(e(), new a(this, presentationContentViewModel), new lqh(this));
    }

    public final void a() {
        gqh gqh = this.m.b;
        if (gqh.g) {
            kg8.e("PresentationPlaybackViewModel", "[doScheduleRefreshPlaybackInfo] not schedule when player Seeking", null);
        } else if (gqh.h()) {
            kg8.e("PresentationPlaybackViewModel", "[doScheduleRefreshPlaybackInfo] not schedule, not a valid player", null);
        } else {
            Choreographer choreographer = this.j;
            jqh jqh = this.k;
            choreographer.removeFrameCallback(jqh);
            choreographer.postFrameCallback(jqh);
        }
    }

    @Override // com.oplus.aiunit.vision.g83, com.oplus.aiunit.vision.gla
    public final void b() {
        iqh iqh = this.m;
        long currentPosition = iqh.b.getCurrentPosition();
        iqh.b.j(PlaybackState.PAUSED, null);
        StringBuilder sb = new StringBuilder("switchPlayer, old=");
        sb.append(iqh.b);
        sb.append(" new=");
        gqh gqh = iqh.f5604a;
        sb.append(gqh);
        kg8.e("PresentationPlaybackControlManager", sb.toString(), null);
        if (!Intrinsics.areEqual(iqh.b, gqh)) {
            iqh.b.f = false;
            iqh.b = gqh;
            gqh.f = true;
        }
        iqh.b.a(currentPosition, null);
        iqh.b.j(PlaybackState.PLAYING, null);
        this.c.z.c.observeForever(new e(new pqh(this)));
        this.f.observeForever(new e(new qqh(this)));
    }

    @Override // com.oplus.aiunit.vision.gla
    public final void d() {
        CoroutineScopeKt.cancel$default(this, null, 1, null);
        this.m.f5604a.k(null);
        f();
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable, com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController] */
    public final IAudioVolumeController e() {
        GalleryApplication galleryApplication;
        pba pba;
        IAudioVolumeController iAudioVolumeController;
        Context context = this.c.getContext();
        th = 0;
        if (context instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) context;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication == null || (pba = (pba) galleryApplication.a(pba.class)) == null) {
            return th;
        }
        try {
            v3a volume = pba.getVolume();
            if (volume != null) {
                iAudioVolumeController = volume.L3("cast_page_audio_controller");
                if (iAudioVolumeController == null) {
                    iAudioVolumeController = volume.b1("cast_page_audio_controller", zbn.b());
                }
            } else {
                iAudioVolumeController = th;
            }
            return iAudioVolumeController;
        } catch (Throwable th) {
            try {
                throw th;
            } finally {
                AutoCloseableKt.closeFinally(pba, th);
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: java.util.concurrent.atomic.AtomicReference<java.lang.Runnable> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.oplus.aiunit.vision.xmn, java.lang.Object] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f() {
        /*
            r10 = this;
            kotlin.jvm.internal.Ref$ObjectRef r0 = new kotlin.jvm.internal.Ref$ObjectRef
            r0.<init>()
            com.oplus.aiunit.vision.xmn r1 = new com.oplus.aiunit.vision.xmn
            r2 = 1
            r1.<init>(r10, r0, r2)
            r0.element = r1
            java.util.concurrent.atomic.AtomicReference<java.lang.Runnable> r2 = r10.h
            r3 = 0
            boolean r1 = r2.compareAndSet(r3, r1)
            if (r1 == 0) goto L_0x0025
            kotlinx.coroutines.CoroutineScope r4 = r10.e
            r5 = 0
            r6 = 0
            com.oplus.aiunit.vision.kqh$c r7 = new com.oplus.aiunit.vision.kqh$c
            r7.<init>(r0, r3)
            r8 = 3
            r9 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r4, r5, r6, r7, r8, r9)
            goto L_0x002d
        L_0x0025:
            com.oplus.aiunit.vision.kqh$d r10 = com.oplus.aiunit.vision.kqh.d.INSTANCE
            r0 = 2
            java.lang.String r1 = "PresentationPlaybackViewModel"
            com.oplus.aiunit.vision.kg8.i(r1, r10, r0)
        L_0x002d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.kqh.f():void");
    }

    @MainThread
    public final void g(Long l) {
        kg8.e("PresentationPlaybackViewModel", "[recordPosition] position=" + l, null);
        this.m.f5604a.n(l);
    }

    @Override // com.oplus.aiunit.vision.g83, com.oplus.aiunit.vision.gla
    public final void onStart() {
        IAudioVolumeController e2 = e();
        if (e2 != null) {
            e2.h(this.l);
            e2.k();
        }
    }

    @Override // com.oplus.aiunit.vision.g83, com.oplus.aiunit.vision.gla
    public final void onStop() {
        IAudioVolumeController e2 = e();
        if (e2 != null) {
            e2.e(this.l);
            e2.i();
        }
    }
}
