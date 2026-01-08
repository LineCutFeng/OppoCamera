package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.SurfaceView;
import com.oplus.channel.client.data.Action;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import com.oplus.gallery.standard_lib.codec.player.AVPlayer;
import com.oplus.gallery.standard_lib.codec.player.c;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: VideoPlayer.kt */
/* loaded from: classes10.dex */
public final class rhn extends bp {

    /* renamed from: a  reason: collision with root package name */
    public final Context f9488a;
    public final SurfaceView b;
    public Job c;
    public boolean d;
    public final a e = new a(this);
    public AVPlayer f;
    public Function1<? super Boolean, Unit> g;

    /* compiled from: VideoPlayer.kt */
    /* loaded from: classes10.dex */
    public static final class a implements AVController.c {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ rhn f9489a;

        /* compiled from: VideoPlayer.kt */
        /* renamed from: com.oplus.aiunit.vision.rhn$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public /* synthetic */ class C0435a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f9490a;

            static {
                int[] iArr = new int[AVController.PlaybackState.values().length];
                try {
                    iArr[AVController.PlaybackState.PREPARED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f9490a = iArr;
            }
        }

        public a(rhn rhn) {
            this.f9489a = rhn;
        }

        @Override // com.oplus.gallery.standard_lib.codec.player.AVController.c
        public final void a(AVController aVController, int i, int i2, String str) {
            Intrinsics.checkNotNullParameter(aVController, "avController");
            Intrinsics.checkNotNullParameter(str, "details");
            StringBuilder sb = new StringBuilder("onError. ");
            sb.append(i);
            sb.append(", ");
            sb.append(i2);
            sb.append(", ");
            zr2.e(sb, str, "VideoPlayer", null);
            rhn rhn = this.f9489a;
            Function1<? super Boolean, Unit> function1 = rhn.g;
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
            }
            rhn.g = null;
        }

        @Override // com.oplus.gallery.standard_lib.codec.player.AVController.c
        public final void b(AVController aVController, AVController.PlaybackState playbackState) {
            Intrinsics.checkNotNullParameter(aVController, "avController");
            Intrinsics.checkNotNullParameter(playbackState, "state");
            kg8.e("VideoPlayer", "onPlaybackStateChanged. state=" + playbackState, null);
            if (C0435a.f9490a[playbackState.ordinal()] == 1) {
                AVController.d c = aVController.c();
                SurfaceView surfaceView = this.f9489a.b;
                surfaceView.post(new qhn(((float) c.f15531a) / ((float) c.b), surfaceView));
            }
        }

        @Override // com.oplus.gallery.standard_lib.codec.player.AVController.c
        public final void c(AVController aVController, int i, int i2, String str) {
            Intrinsics.checkNotNullParameter(aVController, "avController");
            Intrinsics.checkNotNullParameter(str, "details");
            StringBuilder sb = new StringBuilder("onInfo. ");
            sb.append(i);
            sb.append(", ");
            sb.append(i2);
            sb.append(", ");
            zr2.e(sb, str, "VideoPlayer", null);
            if (i == -1048568) {
                aVController.g(null);
                rhn rhn = this.f9489a;
                Function1<? super Boolean, Unit> function1 = rhn.g;
                if (function1 != null) {
                    function1.invoke(Boolean.TRUE);
                }
                rhn.g = null;
            }
        }
    }

    /* compiled from: VideoPlayer.kt */
    @DebugMetadata(c = "com.oplus.gallery.timelinepage.slotcarouse.sourceplayer.VideoPlayer$play$1", f = "VideoPlayer.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nVideoPlayer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoPlayer.kt\ncom/oplus/gallery/timelinepage/slotcarouse/sourceplayer/VideoPlayer$play$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,157:1\n1#2:158\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ lxb $localVideo;
        final /* synthetic */ Function1<Boolean, Unit> $startAction;
        int label;
        final /* synthetic */ rhn this$0;

        /* compiled from: VideoPlayer.kt */
        @DebugMetadata(c = "com.oplus.gallery.timelinepage.slotcarouse.sourceplayer.VideoPlayer$play$1$1", f = "VideoPlayer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ lxb $localVideo;
            int label;
            final /* synthetic */ rhn this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(rhn rhn, lxb lxb, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = rhn;
                this.$localVideo = lxb;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$localVideo, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    kg8.e("VideoPlayer", "play. first init avPlayer", null);
                    rhn rhn = this.this$0;
                    rhn.f = fmc.a(rhn.f9488a, this.$localVideo, null);
                    rhn rhn2 = this.this$0;
                    AVPlayer aVPlayer = rhn2.f;
                    if (aVPlayer == null) {
                        return null;
                    }
                    AVController.b.a(aVPlayer, rhn2.e, 6);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(rhn rhn, lxb lxb, Function1<? super Boolean, Unit> function1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = rhn;
            this.$localVideo = lxb;
            this.$startAction = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, this.$localVideo, this.$startAction, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AVPlayer aVPlayer;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                rhn rhn = this.this$0;
                if (rhn.f == null) {
                    CoroutineContext plus = tfj.b(Dispatchers.INSTANCE).plus(new CoroutineName("VideoPlayer"));
                    a aVar = new a(this.this$0, this.$localVideo, null);
                    this.label = 1;
                    if (BuildersKt.withContext(plus, aVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    AVPlayer.e b = fmc.b(rhn.f9488a, this.$localVideo, null);
                    if (!(b == null || (aVPlayer = this.this$0.f) == null)) {
                        aVPlayer.x(b);
                    }
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rhn rhn2 = this.this$0;
            rhn2.g = this.$startAction;
            AVPlayer aVPlayer2 = rhn2.f;
            if (aVPlayer2 != null) {
                SurfaceView surfaceView = rhn2.b;
                Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
                aVPlayer2.v("setSurfaceView", new mj(aVPlayer2, surfaceView), null);
                aVPlayer2.v("enableMiniView", new jj(aVPlayer2, true), null);
                aVPlayer2.b(true);
                aVPlayer2.setLooping(rhn2.d);
                aVPlayer2.v("prepare", new c(aVPlayer2, -1), new com.oplus.gallery.standard_lib.codec.player.b(aVPlayer2));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public rhn(Context context, SurfaceView surfaceView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        this.f9488a = context;
        this.b = surfaceView;
    }

    @Override // com.oplus.aiunit.vision.bp
    public final void a() {
        kg8.e("VideoPlayer", "pause video", null);
        AVPlayer aVPlayer = this.f;
        if (aVPlayer != null) {
            aVPlayer.pause();
        }
    }

    @Override // com.oplus.aiunit.vision.bp
    public final void b(g73 g73, Function1<? super Boolean, Unit> function1) {
        lxb lxb;
        Intrinsics.checkNotNullParameter(g73, "source");
        kg8.e("VideoPlayer", "play. " + g73, null);
        f();
        qlc qlc = g73.f;
        if (qlc instanceof lxb) {
            lxb = (lxb) qlc;
        } else {
            lxb = null;
        }
        if (lxb == null) {
            kg8.o("VideoPlayer", "play. Unsupported source. " + g73 + ". skip...", null);
            function1.invoke(Boolean.FALSE);
            return;
        }
        this.c = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getMain().plus(new CoroutineName("VideoPlayer")), null, new b(this, lxb, function1, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.bp
    public final void c() {
        kg8.e("VideoPlayer", "release", null);
        Job job = this.c;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        AVPlayer aVPlayer = this.f;
        if (aVPlayer != null) {
            aVPlayer.t();
        }
        this.f = null;
    }

    @Override // com.oplus.aiunit.vision.bp
    public final void d() {
        kg8.e("VideoPlayer", "resume video", null);
        AVPlayer aVPlayer = this.f;
        if (aVPlayer != null) {
            aVPlayer.g(null);
        }
    }

    @Override // com.oplus.aiunit.vision.bp
    public final void e(boolean z) {
        this.d = z;
        AVPlayer aVPlayer = this.f;
        if (aVPlayer != null) {
            aVPlayer.setLooping(z);
        }
    }

    @Override // com.oplus.aiunit.vision.bp
    public final void f() {
        kg8.e("VideoPlayer", Action.LIFE_CIRCLE_VALUE_STOP, null);
        AVPlayer aVPlayer = this.f;
        if (aVPlayer != null) {
            aVPlayer.stop();
            SurfaceView surfaceView = this.b;
            Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
            aVPlayer.v("clearSurfaceView", new ij(aVPlayer, surfaceView), null);
            aVPlayer.u();
        }
        this.g = null;
    }
}
