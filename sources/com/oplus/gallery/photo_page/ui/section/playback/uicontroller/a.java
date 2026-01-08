package com.oplus.gallery.photo_page.ui.section.playback.uicontroller;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import com.oplus.aiunit.vision.c95;
import com.oplus.aiunit.vision.dob;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nbh;
import com.oplus.aiunit.vision.obh;
import com.oplus.aiunit.vision.pbh;
import com.oplus.aiunit.vision.q15;
import com.oplus.aiunit.vision.qch;
import com.oplus.aiunit.vision.uam;
import com.oplus.aiunit.vision.xxb;
import com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection;
import com.oplus.gallery.photo_page.ui.section.playback.uicontroller.a;
import com.oplus.gallery.photo_page.ui.section.playback.uicontroller.a.b;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* compiled from: PlaybackBaseUIController.kt */
@SourceDebugExtension({"SMAP\nPlaybackBaseUIController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlaybackBaseUIController.kt\ncom/oplus/gallery/photo_page/ui/section/playback/uicontroller/PlaybackBaseUIController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,495:1\n1#2:496\n1855#3,2:497\n1855#3,2:499\n*S KotlinDebug\n*F\n+ 1 PlaybackBaseUIController.kt\ncom/oplus/gallery/photo_page/ui/section/playback/uicontroller/PlaybackBaseUIController\n*L\n423#1:497,2\n424#1:499,2\n*E\n"})
/* loaded from: classes9.dex */
public abstract class a<VH extends b> implements PhotoPlaybackSection.b {

    /* renamed from: a  reason: collision with root package name */
    public VH f14474a;
    public PhotoViewModel b;
    public PhotoPlaybackSection.a c;
    public ViewGroup d;
    public boolean f;
    public View i;
    public final ArrayList e = new ArrayList();
    public final ArrayList g = new ArrayList();
    public PhotoPageManagementViewModel.PageTransitionState h = PhotoPageManagementViewModel.PageTransitionState.NEW;

    /* compiled from: PlaybackBaseUIController.kt */
    /* renamed from: com.oplus.gallery.photo_page.ui.section.playback.uicontroller.a$a  reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public static final class C0853a {

        /* renamed from: a  reason: collision with root package name */
        public final String f14475a;
        public final String b;

        public C0853a(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "progress");
            Intrinsics.checkNotNullParameter(str2, "duration");
            this.f14475a = str;
            this.b = str2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0853a)) {
                return false;
            }
            C0853a aVar = (C0853a) obj;
            if (Intrinsics.areEqual(this.f14475a, aVar.f14475a) && Intrinsics.areEqual(this.b, aVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode() + (this.f14475a.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("PlaybackTimeMsg(progress=");
            sb.append(this.f14475a);
            sb.append(", duration=");
            return q15.a(sb, this.b, ')');
        }
    }

    /* compiled from: PlaybackBaseUIController.kt */
    /* loaded from: classes9.dex */
    public static abstract class b {

        /* renamed from: a  reason: collision with root package name */
        public final ViewGroup f14476a;
        public final View b;

        public b(ViewGroup viewGroup, View view) {
            Intrinsics.checkNotNullParameter(viewGroup, TtmlNode.RUBY_CONTAINER);
            Intrinsics.checkNotNullParameter(view, "playbackRoot");
            this.f14476a = viewGroup;
            this.b = view;
        }
    }

    /* compiled from: PlaybackBaseUIController.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[attach]";
        }
    }

    /* compiled from: PlaybackBaseUIController.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[detach]";
        }
    }

    /* compiled from: PlaybackBaseUIController.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoPlaybackSection.d $playbackFeature;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(PhotoPlaybackSection.d dVar) {
            super(0);
            this.$playbackFeature = dVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onPlaybackFeatureChanged] playbackFeature=" + this.$playbackFeature;
        }
    }

    /* compiled from: PlaybackBaseUIController.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoPlaybackSection.d $playbackFeature;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(PhotoPlaybackSection.d dVar) {
            super(0);
            this.$playbackFeature = dVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onPlaybackFeatureChanged] no playback views, playbackFeature=" + this.$playbackFeature;
        }
    }

    @Override // com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection.b
    public final void c(PhotoPlaybackSection.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "playbackFeature");
        VH vh = this.f14474a;
        if (vh == null) {
            kg8.i("PlaybackBaseUIController", new f(dVar), 2);
            this.e.add(dVar);
            return;
        }
        kg8.i("PlaybackBaseUIController", new e(dVar), 2);
        p(vh, dVar);
    }

    @Override // com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection.b
    public final void detach() {
        ViewGroup viewGroup;
        kg8.i("PlaybackBaseUIController", d.INSTANCE, 2);
        q();
        this.c = PhotoPlaybackSection.a.C0851a.f14455a;
        VH vh = this.f14474a;
        if (vh != null) {
            View view = vh.b;
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                viewGroup = (ViewGroup) parent;
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                viewGroup.removeView(view);
            }
        }
        this.f14474a = null;
        this.d = null;
        this.i = null;
        l(false);
    }

    @Override // com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection.b
    public final void e(PhotoPageManagementViewModel.PageTransitionState pageTransitionState) {
        Intrinsics.checkNotNullParameter(pageTransitionState, "state");
        this.h = pageTransitionState;
        View view = this.i;
        ViewGroup viewGroup = this.d;
        if (view != null && viewGroup != null && pageTransitionState == PhotoPageManagementViewModel.PageTransitionState.PRESENTED) {
            g(viewGroup, view);
        }
    }

    @Override // com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection.b
    public final void f(qch qch, qch qch2) {
        Double d2;
        Boolean bool;
        Boolean bool2;
        Long l;
        boolean z;
        long j;
        String str;
        String str2;
        VH vh = this.f14474a;
        if (vh == null) {
            this.g.add(new Pair(qch, qch2));
            return;
        }
        Double d3 = null;
        if (qch == null) {
            s(vh, null, qch2);
            return;
        }
        if (qch2 != null) {
            d2 = Double.valueOf(qch2.j);
        } else {
            d2 = null;
        }
        double d4 = qch.j;
        boolean z2 = true;
        if (!Intrinsics.areEqual(d4, d2)) {
            u(vh, d4);
        }
        if (qch2 != null) {
            bool = Boolean.valueOf(qch2.g);
        } else {
            bool = null;
        }
        boolean z3 = qch.g;
        if (!Intrinsics.areEqual(Boolean.valueOf(z3), bool)) {
            kg8.i("PlaybackBaseUIController", new pbh(z3), 2);
            t(vh, z3);
        }
        if (qch2 != null) {
            bool2 = Boolean.valueOf(qch2.f);
        } else {
            bool2 = null;
        }
        boolean z4 = qch.f;
        if (!Intrinsics.areEqual(Boolean.valueOf(z4), bool2)) {
            kg8.i("PlaybackBaseUIController", new obh(z4), 2);
            r(vh, z4);
        }
        if (qch2 != null) {
            l = Long.valueOf(qch2.i);
        } else {
            l = null;
        }
        if (qch2 != null) {
            d3 = Double.valueOf(qch2.j);
        }
        boolean areEqual = Intrinsics.areEqual(d4, d3);
        long j2 = qch.i;
        if (!areEqual || l == null || j2 != l.longValue()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            long j3 = (long) (((double) j2) * d4);
            Context context = vh.f14476a.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Locale a2 = xxb.a(context);
            long j4 = 0;
            if (j2 <= 0) {
                j = 0;
            } else if (j2 < 1000) {
                j = 1;
            } else {
                j = MathKt.roundToLong(((float) j2) / 1000.0f);
            }
            if (j3 > 0) {
                if (j2 - j3 <= 20) {
                    j4 = j;
                } else {
                    j4 = j3 / ((long) 1000);
                }
            }
            int[] A = uam.A(j4);
            int[] A2 = uam.A(j);
            int i = A[0];
            int i2 = A[1];
            int i3 = A[2];
            int i4 = A2[0];
            int i5 = A2[1];
            int i6 = A2[2];
            if (i4 > 0) {
                z2 = false;
            }
            if (z2) {
                str = dob.a(new Object[]{Integer.valueOf(i2), Integer.valueOf(i3)}, 2, a2, "%02d:%02d", "format(...)");
            } else {
                str = dob.a(new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)}, 3, a2, "%d:%02d:%02d", "format(...)");
            }
            if (z2) {
                str2 = dob.a(new Object[]{Integer.valueOf(i5), Integer.valueOf(i6)}, 2, a2, "%02d:%02d", "format(...)");
            } else {
                str2 = dob.a(new Object[]{Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6)}, 3, a2, "%d:%02d:%02d", "format(...)");
            }
            v(vh, new C0853a(str, str2));
        }
        s(vh, qch, qch2);
    }

    public final void g(ViewGroup viewGroup, View view) {
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.i = null;
        VH o = o(viewGroup, view);
        kg8.i("PlaybackBaseUIController", nbh.INSTANCE, 2);
        this.f14474a = o;
        n(o);
        l(true);
    }

    public final void h(PhotoViewModel photoViewModel, PhotoPlaybackSection.a aVar, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(photoViewModel, "outViewModel");
        Intrinsics.checkNotNullParameter(aVar, "outPlaybackControl");
        Intrinsics.checkNotNullParameter(viewGroup, TtmlNode.RUBY_CONTAINER);
        kg8.i("PlaybackBaseUIController", c.INSTANCE, 2);
        this.b = photoViewModel;
        this.c = aVar;
        this.d = viewGroup;
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        new AsyncLayoutInflater(c95.i(context)).inflate(i(), viewGroup, new AsyncLayoutInflater.OnInflateFinishedListener(viewGroup) { // from class: com.oplus.aiunit.vision.lbh
            public final /* synthetic */ ViewGroup b;

            {
                this.b = r2;
            }

            @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
            public final void onInflateFinished(View view, int i, ViewGroup viewGroup2) {
                a aVar2 = a.this;
                Intrinsics.checkNotNullParameter(aVar2, "this$0");
                ViewGroup viewGroup3 = this.b;
                Intrinsics.checkNotNullParameter(viewGroup3, "$container");
                Intrinsics.checkNotNullParameter(view, "playbackRoot");
                if (!(!Intrinsics.areEqual(aVar2.j(), PhotoPlaybackSection.a.C0851a.f14455a))) {
                    kg8.P("PlaybackBaseUIController", null, new mbh(aVar2), 2);
                } else if (aVar2.h == PhotoPageManagementViewModel.PageTransitionState.PRESENTED) {
                    aVar2.g(viewGroup3, view);
                } else {
                    aVar2.i = view;
                }
            }
        });
    }

    public abstract int i();

    public final PhotoPlaybackSection.a j() {
        PhotoPlaybackSection.a aVar = this.c;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("playbackControl");
        return null;
    }

    public final PhotoViewModel k() {
        PhotoViewModel photoViewModel = this.b;
        if (photoViewModel != null) {
            return photoViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void l(boolean z) {
        ArrayList arrayList = this.g;
        List<Pair> list = CollectionsKt.toList(arrayList);
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        List<PhotoPlaybackSection.d> list2 = CollectionsKt.toList(arrayList2);
        arrayList2.clear();
        if (z) {
            for (PhotoPlaybackSection.d dVar : list2) {
                c(dVar);
            }
            for (Pair pair : list) {
                if (pair != null) {
                    f((qch) pair.getFirst(), (qch) pair.getSecond());
                }
            }
        }
    }

    public final boolean m() {
        qch playbackInfo = j().getPlaybackInfo();
        if (playbackInfo == null || !playbackInfo.g) {
            return false;
        }
        return true;
    }

    public abstract void n(VH vh);

    public abstract VH o(ViewGroup viewGroup, View view);

    public abstract void p(VH vh, PhotoPlaybackSection.d dVar);

    public abstract void q();

    public abstract void r(VH vh, boolean z);

    public abstract void s(VH vh, qch qch, qch qch2);

    public abstract void t(VH vh, boolean z);

    public abstract void u(VH vh, double d2);

    public abstract void v(VH vh, C0853a aVar);

    @Override // com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection.b
    public void a() {
    }
}
