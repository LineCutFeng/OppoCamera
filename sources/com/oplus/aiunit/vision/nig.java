package com.oplus.aiunit.vision;

import androidx.lifecycle.Lifecycle;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoOutputChannelsViewModel.kt */
/* loaded from: classes8.dex */
public final class nig extends lyg {
    public final PhotoViewModel c;
    public boolean d;
    public final Lazy g;
    public boolean e = true;
    public final jig f = new jig(this);
    public final Lazy h = LazyKt.lazy(new lig(this));
    public final Lazy i = LazyKt.lazy(new mig(this));
    public final Lazy j = LazyKt.lazy(new pig(this));

    /* compiled from: PhotoOutputChannelsViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[openLensChannel] lensChannelOpened is true.";
        }
    }

    /* compiled from: PhotoOutputChannelsViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoPageManagementViewModel.PageTransitionState $state;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PhotoPageManagementViewModel.PageTransitionState pageTransitionState) {
            super(0);
            this.$state = pageTransitionState;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[openLensChannel] state is not PRESENTED:" + this.$state;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nig(PhotoViewModel photoViewModel, d3g d3g) {
        super(photoViewModel);
        Intrinsics.checkNotNullParameter(photoViewModel, "pageViewModel");
        Intrinsics.checkNotNullParameter(d3g, "mediaItemGetter");
        this.c = photoViewModel;
        this.g = LazyKt.lazy(new kig(this, d3g));
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void b() {
        this.c.S().C.observeForever(this.f);
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void d() {
        super.d();
        this.c.S().C.removeObserver(this.f);
        ema ema = (ema) this.j.getValue();
        if (ema != null) {
            ema.close();
        }
        h().getClass();
    }

    public final sig h() {
        return (sig) this.g.getValue();
    }

    public final cjg i() {
        return (cjg) this.h.getValue();
    }

    public final void j(PhotoPageManagementViewModel.PageTransitionState pageTransitionState) {
        boolean z;
        if (this.d) {
            kg8.P("PhotoOutputChannelsViewModel", null, a.INSTANCE, 2);
        } else if (pageTransitionState != PhotoPageManagementViewModel.PageTransitionState.PRESENTED) {
            kg8.P("PhotoOutputChannelsViewModel", null, new b(pageTransitionState), 2);
        } else {
            cjg i = i();
            if (!i.a()) {
                z = false;
            } else {
                PhotoViewModel photoViewModel = i.f2817a;
                Lifecycle lifecycle = photoViewModel.b;
                if (lifecycle != null) {
                    sca invoke = i.b.invoke();
                    if (invoke != null) {
                        invoke.O(lifecycle, i.d);
                    }
                    photoViewModel.J().n.observeForever(i.e);
                }
                z = true;
            }
            this.d = z;
        }
    }
}
