package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.VisibleForTesting;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import com.oplus.gallery.standard_lib.codec.player.AVPlayer;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AVPlayerDrawable.kt */
@SourceDebugExtension({"SMAP\nAVPlayerDrawable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AVPlayerDrawable.kt\ncom/oplus/gallery/business/drawable/AVPlayerDrawable\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,474:1\n1#2:475\n*E\n"})
/* loaded from: classes8.dex */
public final class oj extends mcn {
    public static final /* synthetic */ int i = 0;
    public final AVPlayer b;
    public final Size c;
    public final int d;
    public final boolean e = false;
    public Long f;
    public final a g;
    public Surface h;

    /* compiled from: AVPlayerDrawable.kt */
    @VisibleForTesting(otherwise = 2)
    /* loaded from: classes8.dex */
    public final class a implements AVController.c {

        /* renamed from: a  reason: collision with root package name */
        public final LinkedHashSet f8076a = new LinkedHashSet();
        public final LinkedHashSet b = new LinkedHashSet();
        public final LinkedHashSet c = new LinkedHashSet();
        public final LinkedHashSet d = new LinkedHashSet();

        /* compiled from: AVPlayerDrawable.kt */
        /* renamed from: com.oplus.aiunit.vision.oj$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public /* synthetic */ class C0370a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f8077a;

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
                try {
                    iArr[AVController.PlaybackState.END.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[AVController.PlaybackState.ERROR.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[AVController.PlaybackState.IDLE.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[AVController.PlaybackState.PREPARING.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[AVController.PlaybackState.INITIALIZED.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                f8077a = iArr;
            }
        }

        /* compiled from: AVPlayerDrawable.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ AVController $avController;
            final /* synthetic */ AVController.PlaybackState $state;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(AVController.PlaybackState playbackState, AVController aVController) {
                super(0);
                this.$state = playbackState;
                this.$avController = aVController;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onPlaybackStateChanged] state=" + this.$state + " player=" + this.$avController.hashCode();
            }
        }

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        @Override // com.oplus.gallery.standard_lib.codec.player.AVController.c
        public final void a(AVController aVController, int i, int i2, String str) {
            Intrinsics.checkNotNullParameter(aVController, "avController");
            Intrinsics.checkNotNullParameter(str, "details");
            kg8.o("AVPlayerDrawable", "[onError] " + AVPlayer.b.a(i) + " : " + AVPlayer.b.a(i2) + ", " + str, null);
        }

        @Override // com.oplus.gallery.standard_lib.codec.player.AVController.c
        public final void b(AVController aVController, AVController.PlaybackState playbackState) {
            Intrinsics.checkNotNullParameter(aVController, "avController");
            Intrinsics.checkNotNullParameter(playbackState, "state");
            kg8.i("AVPlayerDrawable", new b(playbackState, aVController), 2);
            int i = C0370a.f8077a[playbackState.ordinal()];
            oj ojVar = oj.this;
            switch (i) {
                case 1:
                    Drawable.Callback callback = ojVar.getCallback();
                    if (callback != null) {
                        callback.scheduleDrawable(ojVar, new s3o(ojVar, 3), SystemClock.uptimeMillis());
                    }
                    d(true);
                    i();
                    return;
                case 2:
                    d(true);
                    f(true);
                    return;
                case 3:
                case 8:
                default:
                    return;
                case 4:
                case 5:
                    g(true);
                    return;
                case 6:
                    g(true);
                    e(true);
                    ojVar.b.i(ojVar.g);
                    return;
                case 7:
                    d(false);
                    f(false);
                    g(false);
                    e(false);
                    return;
                case 9:
                    Drawable.Callback callback2 = ojVar.getCallback();
                    if (callback2 != null) {
                        callback2.scheduleDrawable(ojVar, new s3o(ojVar, 3), SystemClock.uptimeMillis());
                        return;
                    }
                    return;
                case 10:
                    kg8.e("AVPlayerDrawable", "[onPlaybackStateChanged] AVController.PlaybackState.INITIALIZED", null);
                    if (ojVar.h != null) {
                        h(false);
                        return;
                    }
                    return;
            }
        }

        @Override // com.oplus.gallery.standard_lib.codec.player.AVController.c
        public final void c(AVController aVController, int i, int i2, String str) {
            Drawable drawable;
            Drawable.Callback callback;
            Intrinsics.checkNotNullParameter(aVController, "avController");
            Intrinsics.checkNotNullParameter(str, "details");
            kg8.e("AVPlayerDrawable", "[onInfo] " + AVPlayer.b.b(i) + " : " + AVPlayer.b.b(i2) + ", " + str, null);
            if (i == -16777215 && (callback = (drawable = oj.this).getCallback()) != null) {
                callback.scheduleDrawable(drawable, new t3o(drawable, 3), SystemClock.uptimeMillis());
            }
        }

        public final void d(boolean z) {
            synchronized (this.f8076a) {
                Iterator it = this.f8076a.iterator();
                while (it.hasNext()) {
                    ((Function1) it.next()).invoke(Boolean.valueOf(z));
                    it.remove();
                }
                Unit unit = Unit.INSTANCE;
            }
        }

        public final void e(boolean z) {
            synchronized (this.d) {
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    ((Function1) it.next()).invoke(Boolean.valueOf(z));
                    it.remove();
                }
                Unit unit = Unit.INSTANCE;
            }
        }

        public final void f(boolean z) {
            synchronized (this.b) {
                Iterator it = this.b.iterator();
                while (it.hasNext()) {
                    ((Function1) it.next()).invoke(Boolean.valueOf(z));
                    it.remove();
                }
                Unit unit = Unit.INSTANCE;
            }
        }

        public final void g(boolean z) {
            synchronized (this.c) {
                Iterator it = this.c.iterator();
                while (it.hasNext()) {
                    ((Function1) it.next()).invoke(Boolean.valueOf(z));
                    it.remove();
                }
                Unit unit = Unit.INSTANCE;
            }
        }

        public final void h(boolean z) {
            boolean z2;
            boolean z3 = false;
            if (z || (!this.f8076a.isEmpty())) {
                z2 = true;
            } else {
                z2 = false;
            }
            oj ojVar = oj.this;
            AVPlayer aVPlayer = ojVar.b;
            if (aVPlayer.g == AVController.PlaybackState.INITIALIZED) {
                z3 = true;
            }
            AVPlayer aVPlayer2 = ojVar.b;
            if (!z2 || !z3) {
                StringBuilder a2 = ddo.a("[requestPrepare] reject, has prepare requests: ", z2, ", current playback state is ");
                a2.append(aVPlayer2.g);
                a2.append(" (except INITIALIZED)");
                kg8.e("AVPlayerDrawable", a2.toString(), null);
                return;
            }
            Long l = ojVar.f;
            if (l != null) {
                aVPlayer2.s(l.longValue());
            } else {
                aVPlayer.s(-1);
            }
        }

        public final void i() {
            boolean z;
            boolean z2 = true;
            boolean z3 = !this.b.isEmpty();
            oj ojVar = oj.this;
            if (ojVar.h != null) {
                z = true;
            } else {
                z = false;
            }
            AVPlayer aVPlayer = ojVar.b;
            AVController.PlaybackState playbackState = aVPlayer.g;
            if (!(playbackState == AVController.PlaybackState.PREPARED || playbackState == AVController.PlaybackState.PAUSED || playbackState == AVController.PlaybackState.STOPPED || playbackState == AVController.PlaybackState.COMPLETED)) {
                z2 = false;
            }
            if (!ojVar.e || !z3 || !z2 || !z) {
                StringBuilder a2 = ddo.a("[requestPrepare] reject, has start requests: ", z3, ", current playback state is ");
                a2.append(aVPlayer.g);
                a2.append(" (except PREPARED, PAUSED, STOPPED, COMPLETED)");
                kg8.e("AVPlayerDrawable", a2.toString(), null);
                return;
            }
            aVPlayer.g(null);
        }
    }

    /* compiled from: AVPlayerDrawable.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $videoHeightInPlayer;
        final /* synthetic */ oj this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, oj ojVar) {
            super(0);
            this.$videoHeightInPlayer = i;
            this.this$0 = ojVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onGetVideoHeight] player height(" + this.$videoHeightInPlayer + ") not equals suggested height(" + this.this$0.c.getHeight() + ')';
        }
    }

    /* compiled from: AVPlayerDrawable.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ int $videoWidthInPlayer;
        final /* synthetic */ oj this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i, oj ojVar) {
            super(0);
            this.$videoWidthInPlayer = i;
            this.this$0 = ojVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onGetVideoWidth] player width(" + this.$videoWidthInPlayer + ") not equals suggested width(" + this.this$0.c.getWidth() + ')';
        }
    }

    /* compiled from: AVPlayerDrawable.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function1<Boolean, Unit> {
        public static final d INSTANCE = new d();

        public d() {
            super(1);
        }

        public final void invoke(boolean z) {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AVPlayerDrawable.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function1<Boolean, Unit> {
        public static final e INSTANCE = new e();

        public e() {
            super(1);
        }

        public final void invoke(boolean z) {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AVPlayerDrawable.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function1<Boolean, Unit> {
        public static final f INSTANCE = new f();

        public f() {
            super(1);
        }

        public final void invoke(boolean z) {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AVPlayerDrawable.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function1<Boolean, Unit> {
        public static final g INSTANCE = new g();

        public g() {
            super(1);
        }

        public final void invoke(boolean z) {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    public oj(AVPlayer aVPlayer, Size size, int i2) {
        Intrinsics.checkNotNullParameter(aVPlayer, "avPlayer");
        Intrinsics.checkNotNullParameter(size, "suggestedSize");
        this.b = aVPlayer;
        this.c = size;
        this.d = i2;
        a aVar = new a();
        this.g = aVar;
        AVController.b.a(aVPlayer, aVar, 6);
    }

    public static void k(oj ojVar) {
        ojVar.getClass();
        kg8.e("AVPlayerDrawable", "[onSurfaceUnbind] present sink has uninstalled", null);
        ojVar.h = null;
        ojVar.b.y(true);
    }

    @Override // com.oplus.aiunit.vision.mcn
    public final int a() {
        int i2;
        int i3 = this.d % 180;
        AVPlayer aVPlayer = this.b;
        if (i3 == 0) {
            i2 = aVPlayer.p().b;
        } else {
            i2 = aVPlayer.q();
        }
        Size size = this.c;
        if (i2 <= 0) {
            return size.getHeight();
        }
        if (i2 == size.getHeight()) {
            return i2;
        }
        kg8.P("AVPlayerDrawable", null, new b(i2, this), 2);
        return i2;
    }

    @Override // com.oplus.aiunit.vision.mcn
    public final int b() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.mcn
    public final int c() {
        int i2;
        int i3 = this.d % 180;
        AVPlayer aVPlayer = this.b;
        if (i3 == 0) {
            i2 = aVPlayer.q();
        } else {
            i2 = aVPlayer.p().b;
        }
        Size size = this.c;
        if (i2 <= 0) {
            return size.getWidth();
        }
        if (i2 == size.getWidth()) {
            return i2;
        }
        kg8.P("AVPlayerDrawable", null, new c(i2, this), 2);
        return i2;
    }

    @Override // com.oplus.aiunit.vision.mcn
    public final void e(Surface surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        AVPlayer aVPlayer = this.b;
        aVPlayer.getClass();
        Intrinsics.checkNotNullParameter(surface, "surface");
        aVPlayer.v("bindVideoSink", new hj(aVPlayer, surface), null);
        this.h = surface;
        kg8.e("AVPlayerDrawable", "[onSurfaceBind] present sink has installed, execute pending prepare task", null);
        a aVar = this.g;
        aVar.h(true);
        aVar.i();
    }

    @Override // com.oplus.aiunit.vision.mcn
    public final void f(Surface surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        k(this);
    }

    @Override // com.oplus.aiunit.vision.mcn
    public final void g(Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        Boolean bool = Boolean.TRUE;
        function1.invoke(bool);
        this.g.e(false);
        this.g.f(false);
        this.g.g(false);
        a aVar = this.g;
        d dVar = d.INSTANCE;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(dVar, Constants.METHOD_CALLBACK);
        int i2 = a.C0370a.f8077a[oj.this.b.g.ordinal()];
        if (i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4 || i2 == 5) {
            dVar.invoke((d) bool);
            return;
        }
        LinkedHashSet linkedHashSet = aVar.f8076a;
        oj ojVar = oj.this;
        synchronized (linkedHashSet) {
            aVar.f8076a.add(dVar);
            kg8.e("AVPlayerDrawable", "attachPreparePendingCallback", null);
            if (ojVar.h != null) {
                aVar.h(false);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.mcn
    public final void h(Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        Boolean bool = Boolean.TRUE;
        function1.invoke(bool);
        this.g.d(false);
        this.g.f(false);
        a aVar = this.g;
        e eVar = e.INSTANCE;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(eVar, Constants.METHOD_CALLBACK);
        if (a.C0370a.f8077a[oj.this.b.g.ordinal()] == 6) {
            eVar.invoke((e) bool);
            return;
        }
        synchronized (aVar.c) {
            aVar.c.add(eVar);
            if (!aVar.c.isEmpty()) {
                oj ojVar = oj.this;
                ojVar.b.u();
                ojVar.b.t();
                aVar.e(true);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.mcn
    public final void i(Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        Boolean bool = Boolean.TRUE;
        function1.invoke(bool);
        this.g.e(false);
        this.g.g(false);
        a aVar = this.g;
        f fVar = f.INSTANCE;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(fVar, Constants.METHOD_CALLBACK);
        int i2 = a.C0370a.f8077a[oj.this.b.g.ordinal()];
        if (i2 == 2 || i2 == 3) {
            fVar.invoke((f) bool);
            return;
        }
        synchronized (aVar.b) {
            aVar.b.add(fVar);
            aVar.i();
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.mcn
    public final void j(Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        Boolean bool = Boolean.TRUE;
        function1.invoke(bool);
        this.g.e(false);
        this.g.d(false);
        this.g.f(false);
        a aVar = this.g;
        g gVar = g.INSTANCE;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(gVar, Constants.METHOD_CALLBACK);
        int i2 = a.C0370a.f8077a[oj.this.b.g.ordinal()];
        if (i2 == 3 || i2 == 5 || i2 == 6 || i2 == 7) {
            gVar.invoke((g) bool);
            return;
        }
        synchronized (aVar.c) {
            aVar.c.add(gVar);
            if (!aVar.c.isEmpty()) {
                oj.this.b.pause();
                aVar.g(true);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.mcn
    public final void d() {
    }
}
