package com.oplus.gallery.business.renderer.olive;

import android.graphics.drawable.Drawable;
import android.view.SurfaceControl;
import android.view.View;
import androidx.annotation.UiThread;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.dnn;
import com.oplus.aiunit.vision.ega;
import com.oplus.aiunit.vision.f53;
import com.oplus.aiunit.vision.gbn;
import com.oplus.aiunit.vision.hqd;
import com.oplus.aiunit.vision.irl;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.oj;
import com.oplus.aiunit.vision.pba;
import com.oplus.aiunit.vision.q15;
import com.oplus.aiunit.vision.rd5;
import com.oplus.aiunit.vision.vp1;
import com.oplus.aiunit.vision.wx6;
import com.oplus.aiunit.vision.xpd;
import com.oplus.aiunit.vision.yod;
import com.oplus.dmp.sdk.search.SearchProtocol;
import com.oplus.gallery.business.renderer.olive.OLiveRenderer;
import com.oplus.gallery.framework.abilities.hardware.IScreen;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import com.oplus.gallery.olivesdk.view.AnimateFlag;
import com.oplus.gallery.olivesdk.view.Event;
import com.oplus.gallery.olivesdk.view.OliveState;
import com.oplus.gallery.olivesdk.view.OliveView;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import com.oplus.gallery.standard_lib.codec.player.AVPlayer;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt;

/* compiled from: OLiveStateOperator.kt */
@SourceDebugExtension({"SMAP\nOLiveStateOperator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OLiveStateOperator.kt\ncom/oplus/gallery/business/renderer/olive/OLiveStateOperator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1055:1\n1#2:1056\n*E\n"})
/* loaded from: classes8.dex */
public final class b {
    public static final Lazy<Long> k = LazyKt.lazy(C0646b.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public e f13542a;
    public final Lazy h;
    public g j;
    public final Lazy b = LazyKt.lazy(new p(this));
    public Boolean c = Boolean.FALSE;
    public final Lazy d = LazyKt.lazy(k.INSTANCE);
    public AVController.PlaybackState e = AVController.PlaybackState.IDLE;
    public AVPlayer.VideoPlayType f = AVPlayer.VideoPlayType.MAIN;
    public final Lazy g = LazyKt.lazy(j.INSTANCE);
    public final Lazy i = LazyKt.lazy(new i(this));

    /* compiled from: OLiveStateOperator.kt */
    /* loaded from: classes8.dex */
    public final class a {

        /* renamed from: a  reason: collision with root package name */
        public AVController f13543a;
        public final c b;
        public final /* synthetic */ b c;

        /* compiled from: OLiveStateOperator.kt */
        /* renamed from: com.oplus.gallery.business.renderer.olive.b$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0645a extends Lambda implements Function0<String> {
            final /* synthetic */ a this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0645a(a aVar) {
                super(0);
                this.this$0 = aVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[seek] callback onInfo = INFO_SEEK_COMPLETE avController = " + this.this$0.f13543a.hashCode();
            }
        }

        public a() {
            throw null;
        }

        public a(b bVar, c cVar) {
            AVController.a.C1016a aVar = AVController.a.f15530a;
            Intrinsics.checkNotNullParameter(aVar, "avController");
            Intrinsics.checkNotNullParameter(cVar, "eventListener");
            this.c = bVar;
            this.f13543a = aVar;
            this.b = cVar;
        }

        public final void a(long j) {
            if (j <= 0 || this.f13543a.getCurrentPosition() != j) {
                vp1.d("[seek] position=", j, "OLiveStateOperator", 3);
                this.f13543a.a(j, AVController.SeekType.NORMAL);
                return;
            }
            kg8.P("OLiveStateOperator", null, new C0645a(this), 2);
            this.b.c(this.f13543a, -16777210, -1, "null");
        }
    }

    /* compiled from: OLiveStateOperator.kt */
    /* renamed from: com.oplus.gallery.business.renderer.olive.b$b  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public static final class C0646b extends Lambda implements Function0<Long> {
        public static final C0646b INSTANCE = new C0646b();

        public C0646b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(bq4.g("olive_clip_play_position_max_limit_in_ms", 0));
        }
    }

    /* compiled from: OLiveStateOperator.kt */
    /* loaded from: classes8.dex */
    public final class c implements AVController.c {

        /* renamed from: a  reason: collision with root package name */
        public final b f13544a;
        public final /* synthetic */ b b;

        /* compiled from: OLiveStateOperator.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ AVController $avController;
            final /* synthetic */ String $details;
            final /* synthetic */ int $extra;
            final /* synthetic */ int $what;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(AVController aVController, int i, int i2, String str) {
                super(0);
                this.$avController = aVController;
                this.$what = i;
                this.$extra = i2;
                this.$details = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onError] avController = " + this.$avController.hashCode() + ", what = " + AVPlayer.b.a(this.$what) + ", extra = " + AVPlayer.b.a(this.$extra) + " , details: " + this.$details;
            }
        }

        /* compiled from: OLiveStateOperator.kt */
        /* renamed from: com.oplus.gallery.business.renderer.olive.b$c$b  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0647b extends Lambda implements Function0<String> {
            final /* synthetic */ AVController $avController;
            final /* synthetic */ String $details;
            final /* synthetic */ int $extra;
            final /* synthetic */ int $what;
            final /* synthetic */ b this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0647b(b bVar, AVController aVController, int i, int i2, String str) {
                super(0);
                this.this$0 = bVar;
                this.$avController = aVController;
                this.$what = i;
                this.$extra = i2;
                this.$details = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[onInfo] slot = ");
                b bVar = this.this$0;
                Lazy<Long> lazy = b.k;
                sb.append(bVar.b().f13545a.l);
                sb.append(", avController = ");
                sb.append(this.$avController.hashCode());
                sb.append(", what = ");
                sb.append(AVPlayer.b.b(this.$what));
                sb.append(" ,extra = ");
                sb.append(AVPlayer.b.b(this.$extra));
                sb.append(" , details = ");
                return q15.a(sb, this.$details, ' ');
            }
        }

        /* compiled from: OLiveStateOperator.kt */
        /* renamed from: com.oplus.gallery.business.renderer.olive.b$c$c  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0648c extends Lambda implements Function0<String> {
            final /* synthetic */ AVController $avController;
            final /* synthetic */ AVController.PlaybackState $state;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0648c(AVController aVController, AVController.PlaybackState playbackState) {
                super(0);
                this.$avController = aVController;
                this.$state = playbackState;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onPlaybackStateChanged] avController = " + this.$avController.hashCode() + ", state = " + this.$state;
            }
        }

        public c(b bVar, b bVar2) {
            Intrinsics.checkNotNullParameter(bVar2, "operator");
            this.b = bVar;
            this.f13544a = bVar2;
        }

        @Override // com.oplus.gallery.standard_lib.codec.player.AVController.c
        public final void a(AVController aVController, int i, int i2, String str) {
            Intrinsics.checkNotNullParameter(aVController, "avController");
            Intrinsics.checkNotNullParameter(str, "details");
            kg8.i("OLiveStateOperator", new a(aVController, i, i2, str), 2);
            Lazy<Long> lazy = b.k;
            b bVar = this.f13544a;
            bVar.getClass();
            bVar.j(new hqd(bVar));
        }

        @Override // com.oplus.gallery.standard_lib.codec.player.AVController.c
        public final void b(AVController aVController, AVController.PlaybackState playbackState) {
            Intrinsics.checkNotNullParameter(aVController, "avController");
            Intrinsics.checkNotNullParameter(playbackState, "state");
            kg8.i("OLiveStateOperator", new C0648c(aVController, playbackState), 2);
            b bVar = this.b;
            synchronized (bVar.e) {
                bVar.e = playbackState;
                Unit unit = Unit.INSTANCE;
            }
            b bVar2 = this.f13544a;
            bVar2.getClass();
            bVar2.j(new i(bVar2, playbackState, aVController));
        }

        @Override // com.oplus.gallery.standard_lib.codec.player.AVController.c
        public final void c(AVController aVController, int i, int i2, String str) {
            b bVar;
            g gVar;
            boolean z;
            Intrinsics.checkNotNullParameter(aVController, "avController");
            Intrinsics.checkNotNullParameter(str, "details");
            kg8.i("OLiveStateOperator", new C0647b(this.b, aVController, i, i2, str), 2);
            Lazy<Long> lazy = b.k;
            b bVar2 = this.f13544a;
            bVar2.getClass();
            bVar2.j(new h(bVar2, i, aVController));
            if (i == -1048568 && (gVar = (bVar = this.b).j) != null) {
                boolean z2 = true;
                if (bVar.c() == f.OPERATION) {
                    z = true;
                } else {
                    z = false;
                }
                if (bVar.e != AVController.PlaybackState.PREPARED) {
                    z2 = false;
                }
                if (z && z2) {
                    bVar.k(gVar.f13546a, gVar.b, gVar.c, gVar.d, gVar.e, bVar.f);
                }
                bVar.j = null;
            }
        }
    }

    /* compiled from: OLiveStateOperator.kt */
    /* loaded from: classes8.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        public final OLiveRenderer f13545a;
        public boolean b = true;
        public boolean c = true;
        public boolean d = false;

        /* compiled from: OLiveStateOperator.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[getClipPositionRange] coverTimeMs < 180ms return null";
            }
        }

        /* compiled from: OLiveStateOperator.kt */
        /* renamed from: com.oplus.gallery.business.renderer.olive.b$d$b  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0649b extends Lambda implements Function0<String> {
            public static final C0649b INSTANCE = new C0649b();

            public C0649b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[getClipPositionRange] contentSource is null";
            }
        }

        /* compiled from: OLiveStateOperator.kt */
        /* loaded from: classes8.dex */
        public static final class c extends Lambda implements Function0<String> {
            public static final c INSTANCE = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[getOliveEnable] contentSource is not oliveDrawable";
            }
        }

        public d(OLiveRenderer oLiveRenderer) {
            Intrinsics.checkNotNullParameter(oLiveRenderer, "renderer");
            this.f13545a = oLiveRenderer;
        }

        public final AVController a() {
            Drawable drawable;
            AVPlayer aVPlayer;
            yod yod = this.f13545a.q;
            oj ojVar = null;
            if (yod != null) {
                drawable = yod.b;
            } else {
                drawable = null;
            }
            if (drawable instanceof oj) {
                ojVar = (oj) drawable;
            }
            if (ojVar == null || (aVPlayer = ojVar.b) == null) {
                return AVController.a.f15530a;
            }
            return aVPlayer;
        }

        public final LongRange b() {
            yod yod = this.f13545a.q;
            if (yod == null) {
                kg8.i("OLiveStateOperator", C0649b.INSTANCE, 2);
                return null;
            } else if ((yod.k() - yod.u()) / 1000 < 180) {
                kg8.i("OLiveStateOperator", a.INSTANCE, 2);
                return null;
            } else {
                long coerceAtLeast = RangesKt.coerceAtLeast(yod.k() / 1000, 0L);
                return new LongRange(RangesKt.coerceAtLeast(RangesKt.coerceAtLeast(coerceAtLeast - b.k.getValue().longValue(), yod.u() / 1000), 0L), coerceAtLeast);
            }
        }

        public final boolean c() {
            yod yod = this.f13545a.q;
            if (yod != null) {
                return yod.q();
            }
            kg8.s("OLiveStateOperator", 3, null, c.INSTANCE, 4);
            return true;
        }

        public final boolean d() {
            Boolean bool = this.f13545a.m;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }

        public final AVPlayer.d e() {
            yod yod = this.f13545a.q;
            if (yod != null) {
                return yod.c();
            }
            return null;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (Intrinsics.areEqual(this.f13545a, dVar.f13545a) && this.b == dVar.b && this.c == dVar.c && this.d == dVar.d) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.d) + rd5.a(this.c, rd5.a(this.b, this.f13545a.hashCode() * 31, 31), 31);
        }

        public final String toString() {
            boolean z;
            StringBuilder sb = new StringBuilder(" OLiveInfo[ slot = ");
            OLiveRenderer oLiveRenderer = this.f13545a;
            sb.append(oLiveRenderer.l);
            sb.append(", rendererHasFocused = ");
            sb.append(d());
            sb.append(" avController = ");
            sb.append(a().hashCode());
            sb.append(", renderer = ");
            sb.append(oLiveRenderer.hashCode());
            sb.append(", clipPlayPositionRange = ");
            sb.append(b());
            sb.append(" isPlayedCompleted = ");
            sb.append(this.d);
            sb.append(", autoChangeToCover = ");
            sb.append(this.b);
            sb.append(", autoChangeToVideo = ");
            sb.append(this.c);
            sb.append(", oliveEnable = ");
            sb.append(c());
            sb.append(", oliveSoundEnable = ");
            yod yod = oLiveRenderer.q;
            if (yod == null) {
                kg8.s("OLiveStateOperator", 3, null, d.INSTANCE, 4);
                z = true;
            } else {
                z = yod.t();
            }
            sb.append(z);
            sb.append(" subVideoInfo = ");
            sb.append(e());
            sb.append(']');
            return sb.toString();
        }
    }

    /* compiled from: OLiveStateOperator.kt */
    /* loaded from: classes8.dex */
    public interface e {
        void a(OLiveState oLiveState, b bVar);

        void b(b bVar);
    }

    /* compiled from: OLiveStateOperator.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes8.dex */
    public static final class f extends Enum<f> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ f[] $VALUES;
        public static final f NORMAL = new f("NORMAL", 0);
        public static final f RENDERER = new f("RENDERER", 1);
        public static final f OPERATION = new f("OPERATION", 2);

        private static final /* synthetic */ f[] $values() {
            return new f[]{NORMAL, RENDERER, OPERATION};
        }

        static {
            f[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private f(String str, int i) {
        }

        public static EnumEntries<f> getEntries() {
            return $ENTRIES;
        }

        public static f valueOf(String str) {
            return (f) Enum.valueOf(f.class, str);
        }

        public static f[] values() {
            return (f[]) $VALUES.clone();
        }
    }

    /* compiled from: OLiveStateOperator.kt */
    /* loaded from: classes8.dex */
    public static final class g {

        /* renamed from: a  reason: collision with root package name */
        public final LongRange f13546a;
        public final boolean b;
        public final boolean c;
        public final boolean d;
        public final List<String> e;

        public g(LongRange longRange, boolean z, boolean z2, boolean z3, List<String> list) {
            this.f13546a = longRange;
            this.b = z;
            this.c = z2;
            this.d = z3;
            this.e = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            if (Intrinsics.areEqual(this.f13546a, gVar.f13546a) && this.b == gVar.b && this.c == gVar.c && this.d == gVar.d && Intrinsics.areEqual(this.e, gVar.e)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2 = 0;
            LongRange longRange = this.f13546a;
            if (longRange == null) {
                i = 0;
            } else {
                i = longRange.hashCode();
            }
            int a2 = rd5.a(this.d, rd5.a(this.c, rd5.a(this.b, i * 31, 31), 31), 31);
            List<String> list = this.e;
            if (list != null) {
                i2 = list.hashCode();
            }
            return a2 + i2;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("StartPlayRequest(positionRange=");
            sb.append(this.f13546a);
            sb.append(", isMute=");
            sb.append(this.b);
            sb.append(", autoChangeToCover=");
            sb.append(this.c);
            sb.append(", autoChangeToVideo=");
            sb.append(this.d);
            sb.append(", playEffectList=");
            return irl.a(sb, this.e, ')');
        }
    }

    /* compiled from: OLiveStateOperator.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class h {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13547a;

        static {
            int[] iArr = new int[f.values().length];
            try {
                iArr[f.OPERATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f13547a = iArr;
        }
    }

    /* compiled from: OLiveStateOperator.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<a> {
        final /* synthetic */ b this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(b bVar) {
            super(0);
            this.this$0 = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            b bVar = this.this$0;
            return new a(bVar, new c(bVar, bVar));
        }
    }

    /* compiled from: OLiveStateOperator.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<Boolean> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_olive", false, 6));
        }
    }

    /* compiled from: OLiveStateOperator.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<Boolean> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_olive_slide_play", false, 6));
        }
    }

    /* compiled from: OLiveStateOperator.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<String> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyResetOLiveStateToCoverIfNeed] force = false && operatorState ！= OPERATION. return";
        }
    }

    /* compiled from: OLiveStateOperator.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function0<d> {
        final /* synthetic */ OLiveRenderer $oliveRenderer;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(OLiveRenderer oLiveRenderer) {
            super(0);
            this.$oliveRenderer = oLiveRenderer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final d invoke() {
            return new d(this.$oliveRenderer);
        }
    }

    /* compiled from: OLiveStateOperator.kt */
    /* loaded from: classes8.dex */
    public static final class n extends Lambda implements Function0<String> {
        public static final n INSTANCE = new n();

        public n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[startPlayOLive] called, player cannot play";
        }
    }

    /* compiled from: OLiveStateOperator.kt */
    /* loaded from: classes8.dex */
    public static final class o extends Lambda implements Function0<String> {
        final /* synthetic */ LongRange $positionRange;
        final /* synthetic */ b this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(LongRange longRange, b bVar) {
            super(0);
            this.$positionRange = longRange;
            this.this$0 = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[startPlayOLive] positionRange = ");
            sb.append(this.$positionRange);
            sb.append(", oliveInfo = ");
            b bVar = this.this$0;
            Lazy<Long> lazy = b.k;
            sb.append(bVar.b());
            return sb.toString();
        }
    }

    /* compiled from: OLiveStateOperator.kt */
    /* loaded from: classes8.dex */
    public static final class p extends Lambda implements Function0<LongRange> {
        final /* synthetic */ b this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(b bVar) {
            super(0);
            this.this$0 = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final LongRange invoke() {
            b bVar = this.this$0;
            Lazy<Long> lazy = b.k;
            yod yod = bVar.b().f13545a.q;
            if (yod == null) {
                kg8.s("OLiveStateOperator", 3, null, e.INSTANCE, 4);
                return null;
            } else if (yod.u() >= 0 && yod.m() > 0 && yod.u() < yod.m()) {
                return new LongRange(yod.u() / 1000, yod.m() / 1000);
            } else {
                kg8.s("OLiveStateOperator", 3, null, new f(yod), 4);
                return null;
            }
        }
    }

    public b(OLiveRenderer oLiveRenderer) {
        Intrinsics.checkNotNullParameter(oLiveRenderer, "oliveRenderer");
        this.h = LazyKt.lazy(new m(oLiveRenderer));
    }

    public static void g(b bVar, OLiveStateRequest oLiveStateRequest) {
        boolean z;
        OLiveTransitionType oLiveTransitionType = OLiveTransitionType.DEFAULT_ANIMATION;
        boolean z2 = true;
        if (h.f13547a[bVar.c().ordinal()] == 1) {
            if (bVar.b().b || oLiveStateRequest != OLiveStateRequest.VIDEO_TO_COVER) {
                z = false;
            } else {
                z = true;
            }
            if (bVar.b().c || oLiveStateRequest != OLiveStateRequest.COVER_TO_VIDEO) {
                z2 = false;
            }
            if (z || z2) {
                kg8.i("OLiveStateOperator", new k(bVar), 2);
                return;
            }
        }
        if (!bVar.b().f13545a.o || oLiveStateRequest != OLiveStateRequest.COVER_TO_VIDEO) {
            bVar.h(oLiveStateRequest, oLiveTransitionType);
        } else {
            kg8.c("OLiveStateOperator", 3, new l(bVar, oLiveStateRequest));
        }
    }

    public final a a() {
        return (a) this.i.getValue();
    }

    public final d b() {
        return (d) this.h.getValue();
    }

    public final f c() {
        boolean d2 = b().d();
        OLiveRenderer.RendererState rendererState = b().f13545a.n;
        if (d2 && rendererState == OLiveRenderer.RendererState.PRESENT) {
            return f.OPERATION;
        }
        if (rendererState == OLiveRenderer.RendererState.CONTENT) {
            return f.RENDERER;
        }
        return f.NORMAL;
    }

    public final boolean d() {
        boolean z;
        if (!((Boolean) this.d.getValue()).booleanValue()) {
            return false;
        }
        if (b().b() != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z || !b().c() || !Intrinsics.areEqual(e(), Boolean.TRUE)) {
            return false;
        }
        return true;
    }

    public final Boolean e() {
        yod yod = b().f13545a.q;
        if (yod != null) {
            return yod.l();
        }
        return null;
    }

    public final void f(boolean z) {
        if (z || c() == f.OPERATION) {
            i(OLiveStateRequest.VIDEO_TO_COVER, OLiveTransitionType.NORMAL, true);
        } else {
            kg8.i("OLiveStateOperator", l.INSTANCE, 2);
        }
    }

    @UiThread
    public final void h(OLiveStateRequest oLiveStateRequest, OLiveTransitionType oLiveTransitionType) {
        boolean z;
        ega video;
        View view;
        SurfaceControl b;
        pba pba;
        com.oplus.gallery.framework.abilities.hardware.f v5;
        pba pba2;
        com.oplus.gallery.framework.abilities.hardware.f v52;
        OLiveRenderer oLiveRenderer = b().f13545a;
        oLiveRenderer.getClass();
        Intrinsics.checkNotNullParameter(oLiveStateRequest, SearchProtocol.ARG_REQUEST);
        Intrinsics.checkNotNullParameter(oLiveTransitionType, "transitionType");
        AnimateFlag animateFlag = AnimateFlag.ALPHA;
        OliveView oliveView = oLiveRenderer.p;
        oliveView.setOliveAnimator(animateFlag);
        kg8.b("OLiveRenderer", 3, "[requestMigrateState] slot=" + oLiveRenderer.l + ", request=" + oLiveStateRequest);
        int i2 = OLiveRenderer.d.c[oLiveStateRequest.ordinal()];
        boolean z2 = false;
        if (i2 == 1) {
            oLiveRenderer.W(false);
            oLiveRenderer.t = OliveState.VIDEO;
            int i3 = OLiveRenderer.d.b[oLiveTransitionType.ordinal()];
            if (i3 == 1) {
                oliveView.f(Event.COVER_DISAPPEAR_DIRECT);
            } else if (i3 == 2) {
                oliveView.f(Event.COVER_DISAPPEAR_START);
            }
        } else if (i2 == 2) {
            OliveState oliveState = oLiveRenderer.u;
            OliveState oliveState2 = OliveState.COVER;
            if (oliveState == oliveState2 || oliveState == OliveState.VIDEO_TO_COVER) {
                kg8.c("OLiveRenderer", 5, xpd.INSTANCE);
            } else {
                if (!((Boolean) oLiveRenderer.y.getValue()).booleanValue() || !dnn.a(oliveView)) {
                    z = false;
                } else {
                    z = true;
                }
                if (z && !oLiveRenderer.Q() && (pba2 = oLiveRenderer.x) != null && (v52 = pba2.v5()) != null) {
                    v52.c(IScreen.EdrScene.IMAGE_EDR_ENTER, 2100, 500);
                }
                if (oLiveRenderer.j.f2731a != null) {
                    z2 = true;
                }
                if (!(!z2 || (video = oliveView.getVideo()) == null || (view = video.getView()) == null || (b = wx6.b(view)) == null)) {
                    Lazy lazy = gbn.f4514a;
                    if (!(!gbn.e() || (pba = oLiveRenderer.x) == null || (v5 = pba.v5()) == null)) {
                        v5.m(b, IBrightenSession.SessionEvent.RESTORE_DEFAULT_RENDERING_TYPE);
                    }
                }
            }
            oLiveRenderer.t = oliveState2;
            int i4 = OLiveRenderer.d.b[oLiveTransitionType.ordinal()];
            if (i4 == 1) {
                oliveView.f(Event.VIDEO_DISAPPEAR_DIRECT);
            } else if (i4 == 2) {
                oliveView.f(Event.VIDEO_DISAPPEAR_START);
            }
        }
    }

    public final void i(OLiveStateRequest oLiveStateRequest, OLiveTransitionType oLiveTransitionType, boolean z) {
        if ((z || !b().b) && oLiveStateRequest == OLiveStateRequest.VIDEO_TO_COVER) {
            h(oLiveStateRequest, oLiveTransitionType);
            this.c = Boolean.FALSE;
        } else if ((z || !b().c) && oLiveStateRequest == OLiveStateRequest.COVER_TO_VIDEO) {
            h(oLiveStateRequest, oLiveTransitionType);
        }
    }

    public final void j(Function0<Unit> function0) {
        b().f13545a.p.post(new f53(function0, 1));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00c9, code lost:
        if (r1 != false) goto L_0x00cd;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void k(kotlin.ranges.LongRange r21, boolean r22, boolean r23, boolean r24, java.util.List<java.lang.String> r25, com.oplus.gallery.standard_lib.codec.player.AVPlayer.VideoPlayType r26) {
        /*
        // Method dump skipped, instructions count: 376
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business.renderer.olive.b.k(kotlin.ranges.LongRange, boolean, boolean, boolean, java.util.List, com.oplus.gallery.standard_lib.codec.player.AVPlayer$VideoPlayType):void");
    }
}
