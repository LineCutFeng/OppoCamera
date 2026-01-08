package com.oplus.gallery.photo_page.ui.section.playback.uicontroller;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.klg;
import com.oplus.aiunit.vision.mln;
import com.oplus.aiunit.vision.qch;
import com.oplus.aiunit.vision.zln;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.R$layout;
import com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection;
import com.oplus.gallery.photo_page.ui.section.playback.uicontroller.PlaybackDefaultUIController;
import com.oplus.gallery.photo_page.ui.section.playback.uicontroller.a;
import com.oplus.gallery.photo_page.widget.seekbar.ThumbnailSeekBar;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KMutableProperty0;

/* compiled from: PlaybackThumbnailUIController.kt */
@SourceDebugExtension({"SMAP\nPlaybackThumbnailUIController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlaybackThumbnailUIController.kt\ncom/oplus/gallery/photo_page/ui/section/playback/uicontroller/PlaybackThumbnailUIController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,159:1\n1#2:160\n*E\n"})
/* loaded from: classes9.dex */
public final class PlaybackThumbnailUIController extends PlaybackDefaultUIController {
    public static final COUIEaseInterpolator s = new COUIEaseInterpolator();
    public c q;
    public final int r = R$layout.photo_section_playback_thumbnail;

    /* compiled from: PlaybackThumbnailUIController.kt */
    @SourceDebugExtension({"SMAP\nPlaybackThumbnailUIController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlaybackThumbnailUIController.kt\ncom/oplus/gallery/photo_page/ui/section/playback/uicontroller/PlaybackThumbnailUIController$PlaybackThumbnailViewHolder\n+ 2 PlaybackBaseUIController.kt\ncom/oplus/gallery/photo_page/ui/section/playback/uicontroller/PlaybackBaseUIController$PlaybackViewHolder\n*L\n1#1,159:1\n477#2:160\n*S KotlinDebug\n*F\n+ 1 PlaybackThumbnailUIController.kt\ncom/oplus/gallery/photo_page/ui/section/playback/uicontroller/PlaybackThumbnailUIController$PlaybackThumbnailViewHolder\n*L\n127#1:160\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class PlaybackThumbnailViewHolder extends PlaybackDefaultUIController.PlaybackDefaultViewHolder {
        public final Lazy i = LazyKt.lazy(new PlaybackThumbnailUIController$PlaybackThumbnailViewHolder$special$$inlined$bind$1(this, R$id.tv_thumbnail_playback_message));

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public PlaybackThumbnailViewHolder(ViewGroup viewGroup, View view) {
            super(viewGroup, view);
            Intrinsics.checkNotNullParameter(viewGroup, TtmlNode.RUBY_CONTAINER);
            Intrinsics.checkNotNullParameter(view, "playbackRoot");
        }

        /* renamed from: d */
        public final ThumbnailSeekBar c() {
            com.oplus.gallery.photo_page.widget.seekbar.a c = super.c();
            Intrinsics.checkNotNull(c, "null cannot be cast to non-null type com.oplus.gallery.photo_page.widget.seekbar.ThumbnailSeekBar");
            return (ThumbnailSeekBar) c;
        }
    }

    /* compiled from: PlaybackThumbnailUIController.kt */
    /* loaded from: classes9.dex */
    public final class a extends PlaybackDefaultUIController.a {
        public final PlaybackThumbnailViewHolder b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PlaybackThumbnailViewHolder playbackThumbnailViewHolder, PhotoPlaybackSection.a aVar) {
            super(aVar);
            Intrinsics.checkNotNullParameter(playbackThumbnailViewHolder, "playbackVH");
            Intrinsics.checkNotNullParameter(aVar, "playbackControl");
            this.b = playbackThumbnailViewHolder;
        }

        @Override // com.oplus.gallery.photo_page.ui.section.playback.uicontroller.PlaybackDefaultUIController.a, com.oplus.gallery.photo_page.widget.seekbar.a.AbstractC0903a
        public final void b(com.oplus.gallery.photo_page.widget.seekbar.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "seekBar");
            super.b(aVar);
            mln.a((TextView) this.b.i.getValue(), PlaybackThumbnailUIController.s);
        }

        @Override // com.oplus.gallery.photo_page.ui.section.playback.uicontroller.PlaybackDefaultUIController.a, com.oplus.gallery.photo_page.widget.seekbar.a.AbstractC0903a
        public final void c(com.oplus.gallery.photo_page.widget.seekbar.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "seekBar");
            super.c(aVar);
            mln.b((TextView) this.b.i.getValue(), PlaybackThumbnailUIController.s);
        }
    }

    /* compiled from: PlaybackThumbnailUIController.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onBindViewHolder] ignore, not PlaybackThumbnailViewHolder";
        }
    }

    /* compiled from: PlaybackThumbnailUIController.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class c implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ KMutableProperty0<com.oplus.gallery.photo_page.widget.seekbar.c> f14473a;

        public c(d dVar) {
            this.f14473a = dVar;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return new FunctionReferenceImpl(1, this.f14473a, KMutableProperty0.class, "set", "set(Ljava/lang/Object;)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            this.f14473a.set((com.oplus.gallery.photo_page.widget.seekbar.c) obj);
        }
    }

    /* compiled from: PlaybackThumbnailUIController.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class d extends MutablePropertyReference0Impl {
        public d(Object obj) {
            super(obj, ThumbnailSeekBar.class, "sliceRetrieverFactory", "getSliceRetrieverFactory()Lcom/oplus/gallery/photo_page/widget/seekbar/ISliceRetrieverFactory;", 0);
        }

        @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
        public Object get() {
            return ((ThumbnailSeekBar) this.receiver).getSliceRetrieverFactory();
        }

        @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
        public void set(Object obj) {
            ((ThumbnailSeekBar) this.receiver).setSliceRetrieverFactory((com.oplus.gallery.photo_page.widget.seekbar.c) obj);
        }
    }

    /* compiled from: PlaybackThumbnailUIController.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onUpdatePlaybackInfo] ignore, not PlaybackThumbnailViewHolder";
        }
    }

    /* compiled from: PlaybackThumbnailUIController.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onUpdateTimeTipsStatus] ignore, not PlaybackThumbnailViewHolder";
        }
    }

    @Override // com.oplus.gallery.photo_page.ui.section.playback.uicontroller.PlaybackDefaultUIController
    /* renamed from: C */
    public final PlaybackDefaultUIController.PlaybackDefaultViewHolder o(ViewGroup viewGroup, View view) {
        Intrinsics.checkNotNullParameter(viewGroup, TtmlNode.RUBY_CONTAINER);
        Intrinsics.checkNotNullParameter(view, "playbackRoot");
        return new PlaybackThumbnailViewHolder(viewGroup, view);
    }

    @Override // com.oplus.gallery.photo_page.ui.section.playback.uicontroller.PlaybackDefaultUIController
    /* renamed from: E */
    public final void s(PlaybackDefaultUIController.PlaybackDefaultViewHolder playbackDefaultViewHolder, qch qch, qch qch2) {
        Integer num;
        Intrinsics.checkNotNullParameter(playbackDefaultViewHolder, "playbackVH");
        Integer num2 = null;
        if (!(playbackDefaultViewHolder instanceof PlaybackThumbnailViewHolder)) {
            kg8.u("PlaybackThumbnailUIController", null, e.INSTANCE, 2);
            return;
        }
        PlaybackThumbnailViewHolder playbackThumbnailViewHolder = (PlaybackThumbnailViewHolder) playbackDefaultViewHolder;
        if (qch != null) {
            num = Integer.valueOf(qch.e);
        } else {
            num = null;
        }
        if (qch2 != null) {
            num2 = Integer.valueOf(qch2.e);
        }
        boolean z = true;
        boolean z2 = !Intrinsics.areEqual(num, num2);
        if (qch == null || !qch.o) {
            z = false;
        }
        if (z2 || z) {
            kg8.i("PlaybackThumbnailUIController", new b(z2, z), 2);
            ThumbnailSeekBar d2 = playbackThumbnailViewHolder.c();
            int i = ThumbnailSeekBar.k0;
            d2.f(false);
        }
    }

    @Override // com.oplus.gallery.photo_page.ui.section.playback.uicontroller.PlaybackDefaultUIController
    /* renamed from: G */
    public final void v(PlaybackDefaultUIController.PlaybackDefaultViewHolder playbackDefaultViewHolder, a.C0853a aVar) {
        StringBuilder sb;
        Intrinsics.checkNotNullParameter(playbackDefaultViewHolder, "playbackVH");
        Intrinsics.checkNotNullParameter(aVar, "playbackTimeMsg");
        if (!(playbackDefaultViewHolder instanceof PlaybackThumbnailViewHolder)) {
            kg8.u("PlaybackThumbnailUIController", null, f.INSTANCE, 2);
            return;
        }
        Lazy lazy = ((PlaybackThumbnailViewHolder) playbackDefaultViewHolder).i;
        boolean g = zln.g((TextView) lazy.getValue());
        String str = aVar.f14475a;
        String str2 = aVar.b;
        if (g) {
            sb = new StringBuilder();
            sb.append(str2);
            sb.append(" / ");
            sb.append(str);
        } else {
            sb = new StringBuilder();
            sb.append(str);
            sb.append(" / ");
            sb.append(str2);
        }
        ((TextView) lazy.getValue()).setText(sb.toString());
    }

    @Override // com.oplus.gallery.photo_page.ui.section.playback.uicontroller.PlaybackDefaultUIController, com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection.b
    public final void b(klg klg) {
        Intrinsics.checkNotNullParameter(klg, "theme");
    }

    @Override // com.oplus.gallery.photo_page.ui.section.playback.uicontroller.PlaybackDefaultUIController, com.oplus.gallery.photo_page.ui.section.playback.uicontroller.a
    public final int i() {
        return this.r;
    }

    @Override // com.oplus.gallery.photo_page.ui.section.playback.uicontroller.PlaybackDefaultUIController, com.oplus.gallery.photo_page.ui.section.playback.uicontroller.a
    public final void q() {
        c cVar = this.q;
        if (cVar != null) {
            k().U().s.removeObserver(cVar);
        }
        this.q = null;
    }

    @Override // com.oplus.gallery.photo_page.ui.section.playback.uicontroller.PlaybackDefaultUIController
    /* renamed from: z */
    public final void n(PlaybackDefaultUIController.PlaybackDefaultViewHolder playbackDefaultViewHolder) {
        Intrinsics.checkNotNullParameter(playbackDefaultViewHolder, "playbackVH");
        super.n(playbackDefaultViewHolder);
        if (!(playbackDefaultViewHolder instanceof PlaybackThumbnailViewHolder)) {
            kg8.u("PlaybackThumbnailUIController", null, b.INSTANCE, 2);
            return;
        }
        PlaybackThumbnailViewHolder playbackThumbnailViewHolder = (PlaybackThumbnailViewHolder) playbackDefaultViewHolder;
        playbackThumbnailViewHolder.c().setOnSeekBarChangeListener(new a(playbackThumbnailViewHolder, j()));
        ThumbnailSeekBar d2 = playbackThumbnailViewHolder.c();
        Intrinsics.checkNotNull(d2, "null cannot be cast to non-null type com.oplus.gallery.photo_page.widget.seekbar.ThumbnailSeekBar");
        c cVar = new c(new d(d2));
        this.q = cVar;
        k().U().s.observeForever(cVar);
    }
}
