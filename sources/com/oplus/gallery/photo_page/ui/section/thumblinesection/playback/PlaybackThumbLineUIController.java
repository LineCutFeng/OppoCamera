package com.oplus.gallery.photo_page.ui.section.thumblinesection.playback;

import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.coui.appcompat.uiutil.ShadowUtils;
import com.oplus.aiunit.vision.amn;
import com.oplus.aiunit.vision.dzg;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.klg;
import com.oplus.aiunit.vision.r84;
import com.oplus.aiunit.vision.zln;
import com.oplus.aiunit.vision.zrf;
import com.oplus.gallery.photo_page.R$dimen;
import com.oplus.gallery.photo_page.R$drawable;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.R$layout;
import com.oplus.gallery.photo_page.R$string;
import com.oplus.gallery.photo_page.ui.section.playback.uicontroller.PlaybackDefaultUIController;
import com.oplus.gallery.photo_page.ui.section.playback.uicontroller.a;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.q;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PlaybackThumbLineUIController.kt */
/* loaded from: classes9.dex */
public final class PlaybackThumbLineUIController extends PlaybackDefaultUIController {
    public final com.oplus.gallery.photo_page.widget.seekbar.a q;
    public boolean r;
    public zrf s;
    public final Lazy t = LazyKt.lazy(new a(this));
    public final int u = R$layout.photo_section_playback_thumbline;
    public final Lazy v = LazyKt.lazy(e.INSTANCE);
    public final Lazy w = LazyKt.lazy(f.INSTANCE);

    /* compiled from: PlaybackThumbLineUIController.kt */
    @SourceDebugExtension({"SMAP\nPlaybackThumbLineUIController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlaybackThumbLineUIController.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/playback/PlaybackThumbLineUIController$PlaybackThumbLineViewHolder\n+ 2 PlaybackBaseUIController.kt\ncom/oplus/gallery/photo_page/ui/section/playback/uicontroller/PlaybackBaseUIController$PlaybackViewHolder\n*L\n1#1,269:1\n477#2:270\n477#2:271\n477#2:272\n*S KotlinDebug\n*F\n+ 1 PlaybackThumbLineUIController.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/playback/PlaybackThumbLineUIController$PlaybackThumbLineViewHolder\n*L\n256#1:270\n261#1:271\n263#1:272\n*E\n"})
    /* loaded from: classes9.dex */
    public static class PlaybackThumbLineViewHolder extends PlaybackDefaultUIController.PlaybackDefaultViewHolder {
        public final com.oplus.gallery.photo_page.widget.seekbar.a i;
        public final Lazy j = LazyKt.lazy(new PlaybackThumbLineUIController$PlaybackThumbLineViewHolder$special$$inlined$bind$1(this, R$id.btn_playback_play));
        public final Lazy k = LazyKt.lazy(new PlaybackThumbLineUIController$PlaybackThumbLineViewHolder$special$$inlined$bind$2(this, R$id.ll_player_info_hints));
        public final Lazy l = LazyKt.lazy(new PlaybackThumbLineUIController$PlaybackThumbLineViewHolder$special$$inlined$bind$3(this, R$id.tv_slant));

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public PlaybackThumbLineViewHolder(ViewGroup viewGroup, View view, com.oplus.gallery.photo_page.widget.seekbar.a aVar) {
            super(viewGroup, view);
            Intrinsics.checkNotNullParameter(viewGroup, TtmlNode.RUBY_CONTAINER);
            Intrinsics.checkNotNullParameter(view, "playbackRoot");
            Intrinsics.checkNotNullParameter(aVar, "seekbar");
            this.i = aVar;
        }

        @Override // com.oplus.gallery.photo_page.ui.section.playback.uicontroller.PlaybackDefaultUIController.PlaybackDefaultViewHolder
        public final com.oplus.gallery.photo_page.widget.seekbar.a c() {
            return this.i;
        }
    }

    /* compiled from: PlaybackThumbLineUIController.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        final /* synthetic */ PlaybackThumbLineUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PlaybackThumbLineUIController playbackThumbLineUIController) {
            super(0);
            this.this$0 = playbackThumbLineUIController;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Resources resources;
            Context x = this.this$0.x();
            return Integer.valueOf((x == null || (resources = x.getResources()) == null) ? 0 : resources.getDimensionPixelSize(R$dimen.photopage_halfimmersive_playback_seekbar_section_height));
        }
    }

    /* compiled from: PlaybackThumbLineUIController.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onBindPlaybackPlayBtn] ignore, not PlaybackThumbLineViewHolder, check onCreateViewHolder returns";
        }
    }

    /* compiled from: PlaybackThumbLineUIController.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function1<COUIPressFeedbackHelper, View.OnTouchListener> {
        final /* synthetic */ PlaybackThumbLineUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(PlaybackThumbLineUIController playbackThumbLineUIController) {
            super(1);
            this.this$0 = playbackThumbLineUIController;
        }

        public final View.OnTouchListener invoke(COUIPressFeedbackHelper cOUIPressFeedbackHelper) {
            Intrinsics.checkNotNullParameter(cOUIPressFeedbackHelper, "animationHelper");
            return new PlaybackDefaultUIController.b(this.this$0.j(), cOUIPressFeedbackHelper);
        }
    }

    /* compiled from: PlaybackThumbLineUIController.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onUpdatePlayingStatus] ignore, not PlaybackThumbLineViewHolder, check onCreateViewHolder returns";
        }
    }

    /* compiled from: PlaybackThumbLineUIController.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<dzg> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final dzg invoke() {
            return new dzg(R$drawable.photo_thumbline_playback_button_selector, R$drawable.photo_thumbline_playback_button_selector_light);
        }
    }

    /* compiled from: PlaybackThumbLineUIController.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<dzg> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final dzg invoke() {
            return new dzg(R$drawable.photo_thumbline_playback_button_sound_selector, R$drawable.photo_thumbline_playback_button_sound_selector_light);
        }
    }

    public PlaybackThumbLineUIController(com.oplus.gallery.photo_page.widget.seekbar.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "seekbar");
        this.q = aVar;
    }

    @Override // com.oplus.gallery.photo_page.ui.section.playback.uicontroller.PlaybackDefaultUIController
    public final void A(ImageView imageView, boolean z) {
        Intrinsics.checkNotNullParameter(imageView, "button");
        imageView.setEnabled(z);
    }

    @Override // com.oplus.gallery.photo_page.ui.section.playback.uicontroller.PlaybackDefaultUIController
    public final void B(View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(view, "button");
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
    }

    @Override // com.oplus.gallery.photo_page.ui.section.playback.uicontroller.PlaybackDefaultUIController
    public final PlaybackDefaultUIController.PlaybackDefaultViewHolder C(ViewGroup viewGroup, View view) {
        Intrinsics.checkNotNullParameter(viewGroup, TtmlNode.RUBY_CONTAINER);
        Intrinsics.checkNotNullParameter(view, "playbackRoot");
        return new PlaybackThumbLineViewHolder(viewGroup, view, this.q);
    }

    @Override // com.oplus.gallery.photo_page.ui.section.playback.uicontroller.PlaybackDefaultUIController
    /* renamed from: D */
    public final void r(PlaybackDefaultUIController.PlaybackDefaultViewHolder playbackDefaultViewHolder, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(playbackDefaultViewHolder, "playbackVH");
        if (z) {
            i = R$string.photopage_playback_talkback_sound_on;
        } else {
            i = R$string.photopage_playback_talkback_sound_off;
        }
        ImageView b2 = playbackDefaultViewHolder.b();
        b2.setContentDescription(playbackDefaultViewHolder.f14476a.getResources().getString(i));
        if (this.f) {
            b2.setSelected(z);
            if (!z) {
                b2.sendAccessibilityEvent(4);
                return;
            }
            return;
        }
        b2.setImportantForAccessibility(2);
        b2.setSelected(z);
        b2.setImportantForAccessibility(1);
    }

    @Override // com.oplus.gallery.photo_page.ui.section.playback.uicontroller.PlaybackDefaultUIController
    /* renamed from: F */
    public final void t(PlaybackDefaultUIController.PlaybackDefaultViewHolder playbackDefaultViewHolder, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(playbackDefaultViewHolder, "playbackVH");
        if (!(playbackDefaultViewHolder instanceof PlaybackThumbLineViewHolder)) {
            kg8.P("PlaybackThumbLineUIController", null, d.INSTANCE, 2);
            return;
        }
        if (z) {
            i = R$string.photopage_playback_talkback_pause;
        } else {
            i = R$string.photopage_playback_talkback_play;
        }
        String string = playbackDefaultViewHolder.f14476a.getResources().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        PlaybackThumbLineViewHolder playbackThumbLineViewHolder = (PlaybackThumbLineViewHolder) playbackDefaultViewHolder;
        ((ImageView) playbackThumbLineViewHolder.j.getValue()).setContentDescription(string);
        LinearLayout linearLayout = (LinearLayout) playbackThumbLineViewHolder.k.getValue();
        linearLayout.setContentDescription(string);
        if (this.r) {
            linearLayout.setSelected(z);
            if (!z) {
                linearLayout.sendAccessibilityEvent(4);
                return;
            }
            return;
        }
        linearLayout.setImportantForAccessibility(2);
        linearLayout.setSelected(z);
        linearLayout.setImportantForAccessibility(1);
    }

    public final void I() {
        PlaybackThumbLineViewHolder playbackThumbLineViewHolder;
        TextView textView;
        TextView textView2;
        ImageView a2;
        ImageView b2;
        Context x = x();
        if (x != null) {
            zrf zrf = k().S().f.b.getValue().e;
            if (!Intrinsics.areEqual(zrf, this.s)) {
                this.s = zrf;
                int color = x.getColor(zrf.f13111a);
                int color2 = x.getColor(zrf.b);
                int color3 = x.getColor(zrf.c);
                VH vh = this.f14474a;
                if (vh instanceof PlaybackThumbLineViewHolder) {
                    playbackThumbLineViewHolder = (PlaybackThumbLineViewHolder) vh;
                } else {
                    playbackThumbLineViewHolder = null;
                }
                if (playbackThumbLineViewHolder != null) {
                    LinearLayout linearLayout = (LinearLayout) playbackThumbLineViewHolder.k.getValue();
                    ShadowUtils.clearShadow(linearLayout);
                    linearLayout.setBackgroundColor(color);
                    amn.b(linearLayout);
                    amn.a(color2, linearLayout);
                    ((TextView) playbackThumbLineViewHolder.l.getValue()).setTextColor(color3);
                }
                PlaybackDefaultUIController.PlaybackDefaultViewHolder playbackDefaultViewHolder = (PlaybackDefaultUIController.PlaybackDefaultViewHolder) this.f14474a;
                if (!(playbackDefaultViewHolder == null || (b2 = playbackDefaultViewHolder.b()) == null)) {
                    b2.setImageResource(((dzg) this.w.getValue()).b(Intrinsics.areEqual(zrf, zrf.f)));
                    b2.setBackgroundColor(color);
                    ShadowUtils.clearShadow(b2);
                    amn.b(b2);
                    amn.a(color2, b2);
                }
                PlaybackDefaultUIController.PlaybackDefaultViewHolder playbackDefaultViewHolder2 = (PlaybackDefaultUIController.PlaybackDefaultViewHolder) this.f14474a;
                if (!(playbackDefaultViewHolder2 == null || (a2 = playbackDefaultViewHolder2.a()) == null)) {
                    a2.setImageResource(((dzg) this.v.getValue()).b(Intrinsics.areEqual(zrf, zrf.f)));
                }
                PlaybackDefaultUIController.PlaybackDefaultViewHolder playbackDefaultViewHolder3 = (PlaybackDefaultUIController.PlaybackDefaultViewHolder) this.f14474a;
                if (!(playbackDefaultViewHolder3 == null || (textView2 = (TextView) playbackDefaultViewHolder3.g.getValue()) == null)) {
                    textView2.setTextColor(color3);
                }
                PlaybackDefaultUIController.PlaybackDefaultViewHolder playbackDefaultViewHolder4 = (PlaybackDefaultUIController.PlaybackDefaultViewHolder) this.f14474a;
                if (playbackDefaultViewHolder4 != null && (textView = (TextView) playbackDefaultViewHolder4.f.getValue()) != null) {
                    textView.setTextColor(color3);
                }
            }
        }
    }

    public final void J() {
        int i;
        PlaybackThumbLineViewHolder playbackThumbLineViewHolder;
        View view;
        boolean booleanValue = k().U().E.getValue().booleanValue();
        if (x() != null) {
            if (booleanValue) {
                i = ((Number) this.t.getValue()).intValue();
            } else {
                i = q.c(k().S());
            }
            a.b bVar = this.f14474a;
            if (bVar instanceof PlaybackThumbLineViewHolder) {
                playbackThumbLineViewHolder = (PlaybackThumbLineViewHolder) bVar;
            } else {
                playbackThumbLineViewHolder = null;
            }
            if (playbackThumbLineViewHolder != null && (view = playbackThumbLineViewHolder.b) != null) {
                zln.p(view, 0, 0, 0, i, 7);
            }
        }
    }

    @Override // com.oplus.gallery.photo_page.ui.section.playback.uicontroller.a, com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection.b
    public final void a() {
        this.r = false;
        this.f = false;
    }

    @Override // com.oplus.gallery.photo_page.ui.section.playback.uicontroller.PlaybackDefaultUIController, com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection.b
    public final void b(klg klg) {
        Intrinsics.checkNotNullParameter(klg, "theme");
        I();
    }

    @Override // com.oplus.gallery.photo_page.ui.section.playback.uicontroller.PlaybackDefaultUIController, com.oplus.gallery.photo_page.ui.section.playback.uicontroller.a
    public final int i() {
        return this.u;
    }

    /* Return type fixed from 'com.oplus.gallery.photo_page.ui.section.playback.uicontroller.a$b' to match base method */
    @Override // com.oplus.gallery.photo_page.ui.section.playback.uicontroller.PlaybackDefaultUIController, com.oplus.gallery.photo_page.ui.section.playback.uicontroller.a
    public final PlaybackDefaultUIController.PlaybackDefaultViewHolder o(ViewGroup viewGroup, View view) {
        Intrinsics.checkNotNullParameter(viewGroup, TtmlNode.RUBY_CONTAINER);
        Intrinsics.checkNotNullParameter(view, "playbackRoot");
        return new PlaybackThumbLineViewHolder(viewGroup, view, this.q);
    }

    @Override // com.oplus.gallery.photo_page.ui.section.playback.uicontroller.PlaybackDefaultUIController
    public final void y(PlaybackDefaultUIController.PlaybackDefaultViewHolder playbackDefaultViewHolder) {
        Intrinsics.checkNotNullParameter(playbackDefaultViewHolder, "playbackVH");
        if (!(playbackDefaultViewHolder instanceof PlaybackThumbLineViewHolder)) {
            kg8.P("PlaybackThumbLineUIController", null, b.INSTANCE, 2);
            return;
        }
        J();
        I();
        PlaybackThumbLineViewHolder playbackThumbLineViewHolder = (PlaybackThumbLineViewHolder) playbackDefaultViewHolder;
        LinearLayout linearLayout = (LinearLayout) playbackThumbLineViewHolder.k.getValue();
        c cVar = new c(this);
        Intrinsics.checkNotNullParameter(linearLayout, "view");
        linearLayout.setOnTouchListener(cVar.invoke((c) new COUIPressFeedbackHelper(linearLayout, 1)));
        ((LinearLayout) playbackThumbLineViewHolder.k.getValue()).setOnClickListener(new r84(this, 1));
    }

    @Override // com.oplus.gallery.photo_page.ui.section.playback.uicontroller.PlaybackDefaultUIController, com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection.b
    public final void d(int i) {
    }
}
