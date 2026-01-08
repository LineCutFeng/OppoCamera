package com.oplus.gallery.photo_page.ui.section.playback.uicontroller;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Observer;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.oplus.aiunit.vision.bt7;
import com.oplus.aiunit.vision.dzg;
import com.oplus.aiunit.vision.ich;
import com.oplus.aiunit.vision.jch;
import com.oplus.aiunit.vision.kch;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.klg;
import com.oplus.aiunit.vision.nch;
import com.oplus.aiunit.vision.qch;
import com.oplus.aiunit.vision.vch;
import com.oplus.aiunit.vision.zaf;
import com.oplus.gallery.photo_page.R$drawable;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.R$layout;
import com.oplus.gallery.photo_page.R$string;
import com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection;
import com.oplus.gallery.photo_page.ui.section.playback.uicontroller.PlaybackDefaultUIController;
import com.oplus.gallery.photo_page.ui.section.playback.uicontroller.a;
import com.oplus.gallery.photo_page.viewmodel.cloudsync.PlayerStateOnNetwork;
import com.oplus.gallery.photo_page.widget.autostepsize.AutoStepSizeFrameLayout;
import com.oplus.gallery.photo_page.widget.seekbar.a;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PlaybackDefaultUIController.kt */
@SourceDebugExtension({"SMAP\nPlaybackDefaultUIController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlaybackDefaultUIController.kt\ncom/oplus/gallery/photo_page/ui/section/playback/uicontroller/PlaybackDefaultUIController\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,482:1\n262#2,2:483\n46#3,3:485\n1#4:488\n*S KotlinDebug\n*F\n+ 1 PlaybackDefaultUIController.kt\ncom/oplus/gallery/photo_page/ui/section/playback/uicontroller/PlaybackDefaultUIController\n*L\n124#1:483,2\n215#1:485,3\n*E\n"})
/* loaded from: classes9.dex */
public class PlaybackDefaultUIController extends a<PlaybackDefaultViewHolder> {
    public vch o;
    public final int j = R$layout.photo_section_playback_normal;
    public final Lazy k = LazyKt.lazy(e.INSTANCE);
    public final Lazy l = LazyKt.lazy(f.INSTANCE);
    public final Lazy m = LazyKt.lazy(g.INSTANCE);
    public final Lazy n = LazyKt.lazy(d.INSTANCE);
    public final Lazy p = LazyKt.lazy(new h(this));

    /* compiled from: PlaybackDefaultUIController.kt */
    @SourceDebugExtension({"SMAP\nPlaybackDefaultUIController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlaybackDefaultUIController.kt\ncom/oplus/gallery/photo_page/ui/section/playback/uicontroller/PlaybackDefaultUIController$PlaybackDefaultViewHolder\n+ 2 PlaybackBaseUIController.kt\ncom/oplus/gallery/photo_page/ui/section/playback/uicontroller/PlaybackBaseUIController$PlaybackViewHolder\n*L\n1#1,482:1\n477#2:483\n477#2:484\n477#2:485\n477#2:486\n477#2:487\n*S KotlinDebug\n*F\n+ 1 PlaybackDefaultUIController.kt\ncom/oplus/gallery/photo_page/ui/section/playback/uicontroller/PlaybackDefaultUIController$PlaybackDefaultViewHolder\n*L\n352#1:483\n357#1:484\n369#1:485\n375#1:486\n381#1:487\n*E\n"})
    /* loaded from: classes9.dex */
    public static class PlaybackDefaultViewHolder extends a.b {
        public final Lazy e;
        public final Lazy c = LazyKt.lazy(new PlaybackDefaultUIController$PlaybackDefaultViewHolder$special$$inlined$bind$1(this, R$id.btn_playback_play));
        public final Lazy d = LazyKt.lazy(new PlaybackDefaultUIController$PlaybackDefaultViewHolder$special$$inlined$bind$2(this, R$id.btn_playback_sound));
        public final Lazy f = LazyKt.lazy(new PlaybackDefaultUIController$PlaybackDefaultViewHolder$special$$inlined$bind$3(this, R$id.tv_normal_playback_progress));
        public final Lazy g = LazyKt.lazy(new PlaybackDefaultUIController$PlaybackDefaultViewHolder$special$$inlined$bind$4(this, R$id.tv_normal_playback_duration));
        public final Lazy h = LazyKt.lazy(new PlaybackDefaultUIController$PlaybackDefaultViewHolder$special$$inlined$bind$5(this, R$id.layout_playback_control));

        /* compiled from: PlaybackDefaultUIController.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<com.oplus.gallery.photo_page.widget.seekbar.a> {
            final /* synthetic */ View $playbackRoot;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(View view) {
                super(0);
                this.$playbackRoot = view;
            }

            @Override // kotlin.jvm.functions.Function0
            public final com.oplus.gallery.photo_page.widget.seekbar.a invoke() {
                View findViewById = this.$playbackRoot.findViewById(R$id.sb_playback_progress);
                Intrinsics.checkNotNull(findViewById, "null cannot be cast to non-null type com.oplus.gallery.photo_page.widget.seekbar.ISeekBar");
                return (com.oplus.gallery.photo_page.widget.seekbar.a) findViewById;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public PlaybackDefaultViewHolder(ViewGroup viewGroup, View view) {
            super(viewGroup, view);
            Intrinsics.checkNotNullParameter(viewGroup, TtmlNode.RUBY_CONTAINER);
            Intrinsics.checkNotNullParameter(view, "playbackRoot");
            this.e = LazyKt.lazy(new a(view));
        }

        public final ImageView a() {
            return (ImageView) this.c.getValue();
        }

        public final ImageView b() {
            return (ImageView) this.d.getValue();
        }

        public com.oplus.gallery.photo_page.widget.seekbar.a c() {
            return (com.oplus.gallery.photo_page.widget.seekbar.a) this.e.getValue();
        }
    }

    /* compiled from: PlaybackDefaultUIController.kt */
    /* loaded from: classes9.dex */
    public static class a implements a.AbstractC0903a {

        /* renamed from: a  reason: collision with root package name */
        public final PhotoPlaybackSection.a f14470a;

        public a(PhotoPlaybackSection.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "playbackControl");
            this.f14470a = aVar;
        }

        @Override // com.oplus.gallery.photo_page.widget.seekbar.a.AbstractC0903a
        public final void a(com.oplus.gallery.photo_page.widget.seekbar.a aVar, int i, boolean z) {
            Intrinsics.checkNotNullParameter(aVar, "seekBar");
            if (z) {
                int i2 = com.oplus.gallery.photo_page.widget.seekbar.a.N;
                Intrinsics.checkNotNullParameter(aVar, "<this>");
                double min = (double) (i - aVar.getMin());
                Intrinsics.checkNotNullParameter(aVar, "<this>");
                int max = aVar.getMax();
                Intrinsics.checkNotNullParameter(aVar, "<this>");
                this.f14470a.c(new PhotoPlaybackSection.e.b(min / ((double) (max - aVar.getMin()))));
            }
        }

        @Override // com.oplus.gallery.photo_page.widget.seekbar.a.AbstractC0903a
        public void b(com.oplus.gallery.photo_page.widget.seekbar.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "seekBar");
            this.f14470a.c(PhotoPlaybackSection.e.c.f14460a);
        }

        @Override // com.oplus.gallery.photo_page.widget.seekbar.a.AbstractC0903a
        public void c(com.oplus.gallery.photo_page.widget.seekbar.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "seekBar");
            this.f14470a.c(PhotoPlaybackSection.e.a.f14458a);
        }
    }

    /* compiled from: PlaybackDefaultUIController.kt */
    @SourceDebugExtension({"SMAP\nPlaybackDefaultUIController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlaybackDefaultUIController.kt\ncom/oplus/gallery/photo_page/ui/section/playback/uicontroller/PlaybackDefaultUIController$PlayControlFloatWindowCompatibilityTouchListener\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,482:1\n1#2:483\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class b implements View.OnTouchListener {

        /* renamed from: a  reason: collision with root package name */
        public final PhotoPlaybackSection.a f14471a;
        public final COUIPressFeedbackHelper b;
        public final boolean c = true;
        public boolean d;

        /* compiled from: PlaybackDefaultUIController.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $shouldDisable;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z) {
                super(0);
                this.$shouldDisable = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onTouch] ignore, playing status changed in click duration, shouldDisable: " + this.$shouldDisable;
            }
        }

        public b(PhotoPlaybackSection.a aVar, COUIPressFeedbackHelper cOUIPressFeedbackHelper) {
            Intrinsics.checkNotNullParameter(aVar, "playbackControl");
            this.f14471a = aVar;
            this.b = cOUIPressFeedbackHelper;
        }

        /* JADX WARNING: Removed duplicated region for block: B:19:0x0037  */
        /* JADX WARNING: Removed duplicated region for block: B:28:0x0078  */
        @Override // android.view.View.OnTouchListener
        @android.annotation.SuppressLint({"ClickableViewAccessibility"})
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final boolean onTouch(android.view.View r11, android.view.MotionEvent r12) {
            /*
                r10 = this;
                java.lang.String r0 = "v"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                java.lang.String r0 = "event"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection$a r0 = r10.f14471a
                boolean r1 = r10.c
                r2 = 1
                r3 = 0
                if (r1 == 0) goto L_0x0021
                com.oplus.aiunit.vision.qch r1 = r0.getPlaybackInfo()
                if (r1 == 0) goto L_0x001c
                boolean r1 = r1.h
                goto L_0x001d
            L_0x001c:
                r1 = r3
            L_0x001d:
                if (r1 == 0) goto L_0x0021
                r1 = r2
                goto L_0x0022
            L_0x0021:
                r1 = r3
            L_0x0022:
                if (r1 == 0) goto L_0x002a
                int r4 = r12.getAction()
                if (r4 == 0) goto L_0x0031
            L_0x002a:
                com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper r4 = r10.b
                if (r4 == 0) goto L_0x0031
                com.oplus.aiunit.vision.bt7.b(r4, r12)
            L_0x0031:
                int r4 = r12.getAction()
                if (r4 == 0) goto L_0x0078
                if (r4 == r2) goto L_0x003e
                boolean r10 = r11.onTouchEvent(r12)
                goto L_0x0086
            L_0x003e:
                boolean r10 = r10.d
                com.oplus.aiunit.vision.qch r0 = r0.getPlaybackInfo()
                if (r0 == 0) goto L_0x0048
                boolean r3 = r0.g
            L_0x0048:
                if (r10 != r3) goto L_0x0051
                if (r1 != 0) goto L_0x0051
                boolean r10 = r11.onTouchEvent(r12)
                goto L_0x0086
            L_0x0051:
                com.oplus.gallery.photo_page.ui.section.playback.uicontroller.PlaybackDefaultUIController$b$a r10 = new com.oplus.gallery.photo_page.ui.section.playback.uicontroller.PlaybackDefaultUIController$b$a
                r10.<init>(r1)
                java.lang.String r0 = "PlaybackDefaultUIController"
                r1 = 3
                com.oplus.aiunit.vision.kg8.c(r0, r1, r10)
                long r2 = r12.getDownTime()
                long r4 = r12.getEventTime()
                r6 = 3
                r7 = 0
                r8 = 0
                int r9 = r12.getMetaState()
                android.view.MotionEvent r10 = android.view.MotionEvent.obtain(r2, r4, r6, r7, r8, r9)
                boolean r11 = r11.onTouchEvent(r10)
                r10.recycle()
                r10 = r11
                goto L_0x0086
            L_0x0078:
                com.oplus.aiunit.vision.qch r0 = r0.getPlaybackInfo()
                if (r0 == 0) goto L_0x0080
                boolean r3 = r0.g
            L_0x0080:
                r10.d = r3
                boolean r10 = r11.onTouchEvent(r12)
            L_0x0086:
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.playback.uicontroller.PlaybackDefaultUIController.b.onTouch(android.view.View, android.view.MotionEvent):boolean");
        }
    }

    /* compiled from: PlaybackDefaultUIController.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function1<COUIPressFeedbackHelper, View.OnTouchListener> {
        final /* synthetic */ PlaybackDefaultUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(PlaybackDefaultUIController playbackDefaultUIController) {
            super(1);
            this.this$0 = playbackDefaultUIController;
        }

        /* access modifiers changed from: private */
        public static final boolean invoke$lambda$0(PlaybackDefaultUIController playbackDefaultUIController, b bVar, View view, MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(playbackDefaultUIController, "this$0");
            Intrinsics.checkNotNullParameter(bVar, "$innerTouchListener");
            Intrinsics.checkNotNullParameter(view, "v");
            Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
            playbackDefaultUIController.B(view, motionEvent);
            return bVar.onTouch(view, motionEvent);
        }

        public final View.OnTouchListener invoke(COUIPressFeedbackHelper cOUIPressFeedbackHelper) {
            Intrinsics.checkNotNullParameter(cOUIPressFeedbackHelper, "animationHelper");
            return new kch(this.this$0, new b(this.this$0.j(), cOUIPressFeedbackHelper));
        }
    }

    /* compiled from: PlaybackDefaultUIController.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<dzg> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final dzg invoke() {
            return new dzg(R$drawable.photopage_playback_sound_off, R$drawable.photopage_playback_sound_off_light);
        }
    }

    /* compiled from: PlaybackDefaultUIController.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<dzg> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final dzg invoke() {
            return new dzg(R$drawable.photopage_playback_play_start, R$drawable.photopage_playback_play_start_light);
        }
    }

    /* compiled from: PlaybackDefaultUIController.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<dzg> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final dzg invoke() {
            return new dzg(R$drawable.photopage_playback_play_pause, R$drawable.photopage_playback_play_pause_light);
        }
    }

    /* compiled from: PlaybackDefaultUIController.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<dzg> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final dzg invoke() {
            return new dzg(R$drawable.photopage_playback_sound_on, R$drawable.photopage_playback_sound_on_light);
        }
    }

    /* compiled from: PlaybackDefaultUIController.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<Observer<PlayerStateOnNetwork>> {
        final /* synthetic */ PlaybackDefaultUIController this$0;

        /* compiled from: PlaybackDefaultUIController.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ PlayerStateOnNetwork $playUIState;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(PlayerStateOnNetwork playerStateOnNetwork) {
                super(0);
                this.$playUIState = playerStateOnNetwork;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[playerStateOnlineVideoObserver] playUIState=" + this.$playUIState;
            }
        }

        /* compiled from: PlaybackDefaultUIController.kt */
        /* loaded from: classes9.dex */
        public /* synthetic */ class b {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f14472a;

            static {
                int[] iArr = new int[PlayerStateOnNetwork.values().length];
                try {
                    iArr[PlayerStateOnNetwork.PAUSED_ON_MOBILE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PlayerStateOnNetwork.PAUSED_ON_NO_NETWORK.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f14472a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(PlaybackDefaultUIController playbackDefaultUIController) {
            super(0);
            this.this$0 = playbackDefaultUIController;
        }

        /* access modifiers changed from: private */
        public static final void invoke$lambda$0(PlaybackDefaultUIController playbackDefaultUIController, PlayerStateOnNetwork playerStateOnNetwork) {
            Intrinsics.checkNotNullParameter(playbackDefaultUIController, "this$0");
            Intrinsics.checkNotNullParameter(playerStateOnNetwork, "playUIState");
            kg8.i("PlaybackDefaultUIController", new a(playerStateOnNetwork), 2);
            int i = b.f14472a[playerStateOnNetwork.ordinal()];
            if (i == 1) {
                playbackDefaultUIController.H(false);
            } else if (i != 2) {
                vch vch = playbackDefaultUIController.o;
                if (vch != null) {
                    vch.b();
                }
            } else {
                playbackDefaultUIController.H(false);
                vch vch2 = playbackDefaultUIController.o;
                if (vch2 != null) {
                    vch2.b();
                }
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public final Observer<PlayerStateOnNetwork> invoke() {
            return new nch(this.this$0);
        }
    }

    /* compiled from: PlaybackDefaultUIController.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isVisible;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(boolean z) {
            super(0);
            this.$isVisible = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setPlayUIVisible] isVisible=" + this.$isVisible;
        }
    }

    public void A(ImageView imageView, boolean z) {
        float f2;
        Intrinsics.checkNotNullParameter(imageView, "button");
        imageView.setEnabled(z);
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.15f;
        }
        imageView.setAlpha(f2);
    }

    public void B(View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(view, "button");
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        if (!view.isEnabled()) {
            view.setAlpha(0.15f);
            return;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            view.setAlpha(0.2f);
        } else if (action == 1 || action == 3) {
            view.setAlpha(1.0f);
        }
    }

    /* renamed from: C */
    public PlaybackDefaultViewHolder o(ViewGroup viewGroup, View view) {
        Intrinsics.checkNotNullParameter(viewGroup, TtmlNode.RUBY_CONTAINER);
        Intrinsics.checkNotNullParameter(view, "playbackRoot");
        k().O().d.observeForever((Observer) this.p.getValue());
        return new PlaybackDefaultViewHolder(viewGroup, view);
    }

    /* renamed from: D */
    public void r(PlaybackDefaultViewHolder playbackDefaultViewHolder, boolean z) {
        dzg dzg;
        int i2;
        Intrinsics.checkNotNullParameter(playbackDefaultViewHolder, "playbackVH");
        if (z) {
            dzg = (dzg) this.n.getValue();
        } else {
            dzg = (dzg) this.m.getValue();
        }
        if (z) {
            i2 = R$string.photopage_playback_talkback_sound_on;
        } else {
            i2 = R$string.photopage_playback_talkback_sound_off;
        }
        ImageView b2 = playbackDefaultViewHolder.b();
        b2.setImageResource(dzg.a(k().S().f.b.getValue()));
        b2.setContentDescription(playbackDefaultViewHolder.f14476a.getResources().getString(i2));
    }

    /* renamed from: E */
    public void s(PlaybackDefaultViewHolder playbackDefaultViewHolder, qch qch, qch qch2) {
        boolean z;
        Intrinsics.checkNotNullParameter(playbackDefaultViewHolder, "playbackVH");
        if (qch != null) {
            if (!qch.a(qch2) || !qch.g || !k().O().n()) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                qch = null;
            }
            if (qch != null) {
                H(true);
            }
        }
    }

    /* renamed from: F */
    public void t(PlaybackDefaultViewHolder playbackDefaultViewHolder, boolean z) {
        dzg dzg;
        int i2;
        Intrinsics.checkNotNullParameter(playbackDefaultViewHolder, "playbackVH");
        if (z) {
            dzg = (dzg) this.l.getValue();
        } else {
            dzg = (dzg) this.k.getValue();
        }
        if (z) {
            i2 = R$string.photopage_playback_talkback_pause;
        } else {
            i2 = R$string.photopage_playback_talkback_play;
        }
        ImageView a2 = playbackDefaultViewHolder.a();
        a2.setImageResource(dzg.a(k().S().f.b.getValue()));
        a2.setContentDescription(playbackDefaultViewHolder.f14476a.getResources().getString(i2));
    }

    /* renamed from: G */
    public void v(PlaybackDefaultViewHolder playbackDefaultViewHolder, a.C0853a aVar) {
        CharSequence charSequence;
        TextView textView;
        TextView textView2;
        Intrinsics.checkNotNullParameter(playbackDefaultViewHolder, "playbackVH");
        Intrinsics.checkNotNullParameter(aVar, "playbackTimeMsg");
        Lazy lazy = playbackDefaultViewHolder.f;
        TextView textView3 = (TextView) lazy.getValue();
        CharSequence charSequence2 = null;
        if (textView3 != null) {
            charSequence = textView3.getText();
        } else {
            charSequence = null;
        }
        String str = aVar.f14475a;
        if (!Intrinsics.areEqual(str, charSequence) && (textView2 = (TextView) lazy.getValue()) != null) {
            textView2.setText(str);
        }
        Lazy lazy2 = playbackDefaultViewHolder.g;
        TextView textView4 = (TextView) lazy2.getValue();
        if (textView4 != null) {
            charSequence2 = textView4.getText();
        }
        String str2 = aVar.b;
        if (!Intrinsics.areEqual(str2, charSequence2) && (textView = (TextView) lazy2.getValue()) != null) {
            textView.setText(str2);
        }
    }

    public final void H(boolean z) {
        View view;
        int i2;
        kg8.i("PlaybackDefaultUIController", new i(z), 2);
        PlaybackDefaultViewHolder playbackDefaultViewHolder = (PlaybackDefaultViewHolder) this.f14474a;
        if (playbackDefaultViewHolder != null) {
            view = playbackDefaultViewHolder.b;
        } else {
            view = null;
        }
        if (view != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            view.setVisibility(i2);
        }
    }

    @Override // com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection.b
    public void b(klg klg) {
        Intrinsics.checkNotNullParameter(klg, "theme");
        w(klg);
    }

    @Override // com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection.b
    public void d(int i2) {
        AutoStepSizeFrameLayout autoStepSizeFrameLayout;
        PlaybackDefaultViewHolder playbackDefaultViewHolder = (PlaybackDefaultViewHolder) this.f14474a;
        if (playbackDefaultViewHolder != null && (autoStepSizeFrameLayout = (AutoStepSizeFrameLayout) playbackDefaultViewHolder.h.getValue()) != null) {
            autoStepSizeFrameLayout.setBackgroundColor(autoStepSizeFrameLayout.getContext().getColor(i2));
        }
    }

    @Override // com.oplus.gallery.photo_page.ui.section.playback.uicontroller.a
    public int i() {
        return this.j;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.photo_page.ui.section.playback.uicontroller.a$b, com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection$d] */
    @Override // com.oplus.gallery.photo_page.ui.section.playback.uicontroller.a
    public final void p(PlaybackDefaultViewHolder playbackDefaultViewHolder, PhotoPlaybackSection.d dVar) {
        PlaybackDefaultViewHolder playbackDefaultViewHolder2 = playbackDefaultViewHolder;
        Intrinsics.checkNotNullParameter(playbackDefaultViewHolder2, "playbackVH");
        Intrinsics.checkNotNullParameter(dVar, "playbackFeature");
        if (dVar instanceof PhotoPlaybackSection.d.a) {
            A(playbackDefaultViewHolder2.b(), ((PhotoPlaybackSection.d.a) dVar).f14457a);
        } else if (dVar instanceof PhotoPlaybackSection.d.b) {
            ImageView a2 = playbackDefaultViewHolder2.a();
            ((PhotoPlaybackSection.d.b) dVar).getClass();
            A(a2, false);
        }
    }

    @Override // com.oplus.gallery.photo_page.ui.section.playback.uicontroller.a
    public void q() {
        k().O().d.removeObserver((Observer) this.p.getValue());
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.photo_page.ui.section.playback.uicontroller.a$b, double] */
    @Override // com.oplus.gallery.photo_page.ui.section.playback.uicontroller.a
    public final void u(PlaybackDefaultViewHolder playbackDefaultViewHolder, double d2) {
        PlaybackDefaultViewHolder playbackDefaultViewHolder2 = playbackDefaultViewHolder;
        Intrinsics.checkNotNullParameter(playbackDefaultViewHolder2, "playbackVH");
        com.oplus.gallery.photo_page.widget.seekbar.a c2 = playbackDefaultViewHolder2.c();
        if (c2 == null) {
            kg8.K("PlaybackDefaultUIController", "getOrLog: [onUpdateProgressStatus] sbPlaybackProgress is null.", null);
            c2 = null;
        }
        if (c2 != null) {
            Intrinsics.checkNotNullParameter(c2, "<this>");
            int max = c2.getMax();
            Intrinsics.checkNotNullParameter(c2, "<this>");
            Intrinsics.checkNotNullParameter(c2, "<this>");
            Intrinsics.checkNotNullParameter(c2, "<this>");
            c2.setProgress((int) ((d2 * ((double) (max - c2.getMin()))) + ((double) c2.getMin())), false);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0057, code lost:
        if (r3.f == true) goto L_0x005b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void w(com.oplus.aiunit.vision.klg r6) {
        /*
            r5 = this;
            VH extends com.oplus.gallery.photo_page.ui.section.playback.uicontroller.a$b r0 = r5.f14474a
            com.oplus.gallery.photo_page.ui.section.playback.uicontroller.PlaybackDefaultUIController$PlaybackDefaultViewHolder r0 = (com.oplus.gallery.photo_page.ui.section.playback.uicontroller.PlaybackDefaultUIController.PlaybackDefaultViewHolder) r0
            if (r0 == 0) goto L_0x00ce
            android.content.Context r1 = r5.x()
            if (r1 != 0) goto L_0x000d
            return
        L_0x000d:
            kotlin.Lazy r2 = r0.h
            java.lang.Object r2 = r2.getValue()
            com.oplus.gallery.photo_page.widget.autostepsize.AutoStepSizeFrameLayout r2 = (com.oplus.gallery.photo_page.widget.autostepsize.AutoStepSizeFrameLayout) r2
            if (r2 == 0) goto L_0x0024
            com.oplus.aiunit.vision.twc r3 = r6.c
            int r3 = r3.c
            kotlin.Lazy r4 = com.oplus.aiunit.vision.nj1.f7615a
            int r3 = r1.getColor(r3)
            r2.setBackgroundColor(r3)
        L_0x0024:
            com.oplus.aiunit.vision.zrf r2 = r6.e
            int r2 = r2.c
            int r2 = r1.getColor(r2)
            kotlin.Lazy r3 = r0.g
            java.lang.Object r3 = r3.getValue()
            android.widget.TextView r3 = (android.widget.TextView) r3
            if (r3 == 0) goto L_0x0039
            r3.setTextColor(r2)
        L_0x0039:
            kotlin.Lazy r3 = r0.f
            java.lang.Object r3 = r3.getValue()
            android.widget.TextView r3 = (android.widget.TextView) r3
            if (r3 == 0) goto L_0x0046
            r3.setTextColor(r2)
        L_0x0046:
            android.widget.ImageView r2 = r0.b()
            com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection$a r3 = r5.j()
            com.oplus.aiunit.vision.qch r3 = r3.getPlaybackInfo()
            if (r3 == 0) goto L_0x005a
            boolean r3 = r3.f
            r4 = 1
            if (r3 != r4) goto L_0x005a
            goto L_0x005b
        L_0x005a:
            r4 = 0
        L_0x005b:
            if (r4 == 0) goto L_0x0066
            kotlin.Lazy r3 = r5.n
            java.lang.Object r3 = r3.getValue()
            com.oplus.aiunit.vision.dzg r3 = (com.oplus.aiunit.vision.dzg) r3
            goto L_0x006e
        L_0x0066:
            kotlin.Lazy r3 = r5.m
            java.lang.Object r3 = r3.getValue()
            com.oplus.aiunit.vision.dzg r3 = (com.oplus.aiunit.vision.dzg) r3
        L_0x006e:
            int r3 = r3.a(r6)
            r2.setImageResource(r3)
            android.widget.ImageView r2 = r0.a()
            boolean r3 = r5.m()
            if (r3 == 0) goto L_0x0088
            kotlin.Lazy r5 = r5.l
            java.lang.Object r5 = r5.getValue()
            com.oplus.aiunit.vision.dzg r5 = (com.oplus.aiunit.vision.dzg) r5
            goto L_0x0090
        L_0x0088:
            kotlin.Lazy r5 = r5.k
            java.lang.Object r5 = r5.getValue()
            com.oplus.aiunit.vision.dzg r5 = (com.oplus.aiunit.vision.dzg) r5
        L_0x0090:
            int r5 = r5.a(r6)
            r2.setImageResource(r5)
            com.oplus.gallery.photo_page.widget.seekbar.a r5 = r0.c()
            boolean r0 = r5 instanceof com.oplus.gallery.photo_page.widget.seekbar.NormalSeekBar
            if (r0 == 0) goto L_0x00a2
            com.oplus.gallery.photo_page.widget.seekbar.NormalSeekBar r5 = (com.oplus.gallery.photo_page.widget.seekbar.NormalSeekBar) r5
            goto L_0x00a3
        L_0x00a2:
            r5 = 0
        L_0x00a3:
            if (r5 == 0) goto L_0x00ce
            com.oplus.aiunit.vision.mpg r6 = r6.h
            int r0 = r6.f7273a
            int r0 = r1.getColor(r0)
            android.content.res.ColorStateList r0 = android.content.res.ColorStateList.valueOf(r0)
            r5.setProgressColor(r0)
            int r0 = r6.b
            int r0 = r1.getColor(r0)
            android.content.res.ColorStateList r0 = android.content.res.ColorStateList.valueOf(r0)
            r5.setThumbColor(r0)
            int r6 = r6.c
            int r6 = r1.getColor(r6)
            android.content.res.ColorStateList r6 = android.content.res.ColorStateList.valueOf(r6)
            r5.setSeekBarBackgroundColor(r6)
        L_0x00ce:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.playback.uicontroller.PlaybackDefaultUIController.w(com.oplus.aiunit.vision.klg):void");
    }

    public final Context x() {
        View view;
        PlaybackDefaultViewHolder playbackDefaultViewHolder = (PlaybackDefaultViewHolder) this.f14474a;
        if (playbackDefaultViewHolder == null || (view = playbackDefaultViewHolder.b) == null) {
            return null;
        }
        return view.getContext();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void y(PlaybackDefaultViewHolder playbackDefaultViewHolder) {
        Intrinsics.checkNotNullParameter(playbackDefaultViewHolder, "playbackVH");
        ImageView a2 = playbackDefaultViewHolder.a();
        c cVar = new c(this);
        Intrinsics.checkNotNullParameter(a2, "view");
        a2.setOnTouchListener(cVar.invoke((c) new COUIPressFeedbackHelper(a2, 1)));
        playbackDefaultViewHolder.a().setOnClickListener(new zaf(this, 2));
        w(k().S().f.b.getValue());
    }

    /* renamed from: z */
    public void n(PlaybackDefaultViewHolder playbackDefaultViewHolder) {
        Intrinsics.checkNotNullParameter(playbackDefaultViewHolder, "playbackVH");
        Intrinsics.checkNotNullParameter(playbackDefaultViewHolder, "playbackVH");
        com.oplus.gallery.photo_page.widget.seekbar.a c2 = playbackDefaultViewHolder.c();
        if (c2 != null) {
            int i2 = com.oplus.gallery.photo_page.widget.seekbar.a.N;
            Intrinsics.checkNotNullParameter(c2, "<this>");
            c2.setMin(0);
        }
        com.oplus.gallery.photo_page.widget.seekbar.a c3 = playbackDefaultViewHolder.c();
        if (c3 != null) {
            int i3 = com.oplus.gallery.photo_page.widget.seekbar.a.N;
            Intrinsics.checkNotNullParameter(c3, "<this>");
            c3.setMax(10000);
        }
        com.oplus.gallery.photo_page.widget.seekbar.a c4 = playbackDefaultViewHolder.c();
        if (c4 != null) {
            c4.setOnSeekBarChangeListener(new a(j()));
        }
        Intrinsics.checkNotNullParameter(playbackDefaultViewHolder, "playbackVH");
        ImageView b2 = playbackDefaultViewHolder.b();
        ich ich = new View.OnTouchListener() { // from class: com.oplus.aiunit.vision.ich
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                PlaybackDefaultUIController playbackDefaultUIController = PlaybackDefaultUIController.this;
                Intrinsics.checkNotNullParameter(playbackDefaultUIController, "this$0");
                Intrinsics.checkNotNull(view);
                Intrinsics.checkNotNull(motionEvent);
                playbackDefaultUIController.B(view, motionEvent);
                return false;
            }
        };
        Intrinsics.checkNotNullParameter(b2, "view");
        bt7.a(ich, b2, new COUIPressFeedbackHelper(b2, 1));
        playbackDefaultViewHolder.b().setOnClickListener(new jch(this, 0));
        y(playbackDefaultViewHolder);
    }
}
