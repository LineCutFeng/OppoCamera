package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.SurfaceView;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.channel.client.data.Action;
import com.videoeditor.requestconverter.utils.VideoUtils;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: OlivePlayer.kt */
@SourceDebugExtension({"SMAP\nOlivePlayer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OlivePlayer.kt\ncom/oplus/gallery/timelinepage/slotcarouse/sourceplayer/OlivePlayer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,195:1\n1#2:196\n*E\n"})
/* loaded from: classes10.dex */
public final class b1e extends bp {

    /* renamed from: a  reason: collision with root package name */
    public final Context f2183a;
    public final SurfaceView b;
    public c c;
    public Function1<? super Boolean, Unit> d;
    public CoroutineScope e;
    public int f = 960;
    public int g = VideoUtils.VIDEO_RESOLUTION_1280;

    /* compiled from: OlivePlayer.kt */
    /* loaded from: classes10.dex */
    public static final class a {
    }

    /* compiled from: OlivePlayer.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes10.dex */
    public static final class b extends Enum<b> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b BACK_FORTH = new b("BACK_FORTH", 0);
        public static final b EXPOSURE = new b("EXPOSURE", 1);

        private static final /* synthetic */ b[] $values() {
            return new b[]{BACK_FORTH, EXPOSURE};
        }

        static {
            b[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private b(String str, int i) {
        }

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* compiled from: OlivePlayer.kt */
    /* loaded from: classes10.dex */
    public static final class c {
        public c(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
        }
    }

    /* compiled from: OlivePlayer.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f2184a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.BACK_FORTH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.EXPOSURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f2184a = iArr;
        }
    }

    /* compiled from: OlivePlayer.kt */
    @DebugMetadata(c = "com.oplus.gallery.timelinepage.slotcarouse.sourceplayer.OlivePlayer$play$1", f = "OlivePlayer.kt", i = {}, l = {61}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ qlc $item;
        final /* synthetic */ c $olivePlayer;
        int label;
        final /* synthetic */ b1e this$0;

        /* compiled from: OlivePlayer.kt */
        @DebugMetadata(c = "com.oplus.gallery.timelinepage.slotcarouse.sourceplayer.OlivePlayer$play$1$1", f = "OlivePlayer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ a $decode;
            int label;
            final /* synthetic */ b1e this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(b1e b1e, a aVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = b1e;
                this.$decode = aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$decode, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    b1e b1e = this.this$0;
                    this.$decode.getClass();
                    b bVar = b.BACK_FORTH;
                    Intrinsics.checkNotNullParameter(bVar, "playMode");
                    b1e.getClass();
                    kg8.e("OlivePlayer", "switchDisplayMode. mode", null);
                    if (b1e.c != null) {
                        int i = d.f2184a[bVar.ordinal()];
                        if (i == 1 || i == 2) {
                            Intrinsics.checkNotNullParameter(bVar, RequestParamConstant.RSP_KEY_MODE);
                            kg8.e("OlivePlayer", "setDisplayMode. empty func", null);
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    if (this.this$0.c != null) {
                        kg8.e("OlivePlayer", "play. empty func", null);
                    }
                    Function1<? super Boolean, Unit> function1 = this.this$0.d;
                    if (function1 != null) {
                        function1.invoke(Boxing.boxBoolean(true));
                    }
                    this.this$0.d = null;
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(c cVar, b1e b1e, qlc qlc, Continuation<? super e> continuation) {
            super(2, continuation);
            this.$olivePlayer = cVar;
            this.this$0 = b1e;
            this.$item = qlc;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.$olivePlayer, this.this$0, this.$item, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            int i;
            int i2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.label;
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                c cVar = this.$olivePlayer;
                Context context = this.this$0.f2183a;
                String w = this.$item.w();
                Intrinsics.checkNotNullExpressionValue(w, "getFilePath(...)");
                cVar.getClass();
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(w, "filePath");
                a aVar = new a();
                b1e b1e = this.this$0;
                qlc qlc = this.$item;
                b1e.getClass();
                kg8.e("OlivePlayer", "prepare.", null);
                int R = qlc.R();
                int y = qlc.y();
                int K = qlc.K();
                if (K % 180 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    i = y;
                } else {
                    i = R;
                }
                b1e.f = i;
                if (!z) {
                    R = y;
                }
                b1e.g = R;
                StringBuilder a2 = be8.a("initSize. ", K, ", ");
                a2.append(b1e.f);
                a2.append(", ");
                d3c.a(a2, b1e.g, "OlivePlayer", null);
                int i4 = b1e.f;
                if (i4 <= 0 || (i2 = b1e.g) <= 0) {
                    StringBuilder sb = new StringBuilder("updateAspectRatio. video param invalid. ");
                    sb.append(b1e.f);
                    sb.append(" x ");
                    gf2.a(sb, b1e.g, "OlivePlayer", null);
                } else {
                    float f = ((float) i4) / ((float) i2);
                    SurfaceView surfaceView = b1e.b;
                    if (surfaceView.getWidth() <= 0 || surfaceView.getHeight() <= 0) {
                        kg8.o("OlivePlayer", "updateAspectRatio. surfaceView param invalid. " + surfaceView.getWidth() + " x " + surfaceView.getHeight(), null);
                    } else if (f > ((float) surfaceView.getWidth()) / ((float) surfaceView.getHeight())) {
                        surfaceView.setScaleX((f * ((float) surfaceView.getHeight())) / ((float) surfaceView.getWidth()));
                        surfaceView.setScaleY(1.0f);
                    } else {
                        surfaceView.setScaleX(1.0f);
                        surfaceView.setScaleY(((((float) 1) / f) * ((float) surfaceView.getWidth())) / ((float) surfaceView.getHeight()));
                    }
                }
                MainCoroutineDispatcher main = Dispatchers.getMain();
                a aVar2 = new a(this.this$0, aVar, null);
                this.label = 1;
                if (BuildersKt.withContext(main, aVar2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i3 == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public b1e(Context context, SurfaceView surfaceView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        this.f2183a = context;
        this.b = surfaceView;
    }

    @Override // com.oplus.aiunit.vision.bp
    public final void a() {
        kg8.e("OlivePlayer", Action.LIFE_CIRCLE_VALUE_PAUSE, null);
        if (this.c != null) {
            kg8.e("OlivePlayer", "stop. empty func", null);
        }
    }

    @Override // com.oplus.aiunit.vision.bp
    public final void b(g73 g73, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(g73, "source");
        kg8.e("OlivePlayer", "play. " + g73, null);
        f();
        qlc qlc = g73.f;
        if (qlc == null) {
            kg8.o("OlivePlayer", "play. Unsupported source. " + g73 + ". skip...", null);
            function1.invoke(Boolean.FALSE);
            return;
        }
        this.d = function1;
        c cVar = new c(this.f2183a);
        Intrinsics.checkNotNullParameter(this.b, "surfaceView");
        kg8.e("OlivePlayer", "setVideoSurfaceView. empty func", null);
        kg8.e("OlivePlayer", "setMute. empty func", null);
        kg8.e("OlivePlayer", "play. enableMiniView func", null);
        CoroutineScope coroutineScope = this.e;
        if (coroutineScope != null) {
            Intrinsics.checkNotNullParameter(coroutineScope, "scope");
            this.e = coroutineScope;
        }
        this.c = cVar;
        CoroutineScope coroutineScope2 = this.e;
        if (coroutineScope2 != null) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(coroutineScope2, Dispatchers.getIO(), null, new e(cVar, this, qlc, null), 2, null);
        }
    }

    @Override // com.oplus.aiunit.vision.bp
    public final void c() {
        kg8.e("OlivePlayer", "release", null);
        if (this.c != null) {
            kg8.e("OlivePlayer", "release. empty func", null);
        }
    }

    @Override // com.oplus.aiunit.vision.bp
    public final void d() {
        kg8.e("OlivePlayer", Action.LIFE_CIRCLE_VALUE_RESUME, null);
        if (this.c != null) {
            kg8.e("OlivePlayer", "play. empty func", null);
        }
    }

    @Override // com.oplus.aiunit.vision.bp
    public final void f() {
        kg8.e("OlivePlayer", Action.LIFE_CIRCLE_VALUE_STOP, null);
        if (this.c != null) {
            kg8.e("OlivePlayer", "stop. empty func", null);
        }
        this.c = null;
        this.d = null;
    }
}
