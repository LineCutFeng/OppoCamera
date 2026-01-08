package com.oplus.gallery.photo_page.ui.section.playback;

import android.graphics.Bitmap;
import android.util.Size;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.oplus.aiunit.vision.brf;
import com.oplus.aiunit.vision.c31;
import com.oplus.aiunit.vision.cla;
import com.oplus.aiunit.vision.e7j;
import com.oplus.aiunit.vision.nq0;
import com.oplus.aiunit.vision.oq0;
import com.oplus.aiunit.vision.pq0;
import com.oplus.aiunit.vision.qch;
import com.oplus.aiunit.vision.qq0;
import com.oplus.aiunit.vision.rq0;
import com.oplus.aiunit.vision.u38;
import com.oplus.aiunit.vision.zln;
import com.oplus.gallery.foundation.ui.widget.GalleryHorizontalScrollView;
import com.oplus.gallery.photo_page.R$dimen;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.e;
import com.oplus.gallery.photo_page.widget.seekbar.ThumbnailSeekBar;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AlterPlaybackThumbProgressController.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/playback/AlterPlaybackThumbProgressController;", "Landroidx/lifecycle/LifecycleOwner;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAlterPlaybackThumbProgressController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlterPlaybackThumbProgressController.kt\ncom/oplus/gallery/photo_page/ui/section/playback/AlterPlaybackThumbProgressController\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n+ 4 Color.kt\nandroidx/core/graphics/ColorKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,347:1\n260#2:348\n262#2,2:349\n162#2,8:351\n90#3,6:359\n117#4:365\n1#5:366\n*S KotlinDebug\n*F\n+ 1 AlterPlaybackThumbProgressController.kt\ncom/oplus/gallery/photo_page/ui/section/playback/AlterPlaybackThumbProgressController\n*L\n204#1:348\n211#1:349,2\n255#1:351,8\n307#1:359,6\n313#1:365\n*E\n"})
/* loaded from: classes9.dex */
public final class AlterPlaybackThumbProgressController implements LifecycleOwner {

    /* renamed from: a  reason: collision with root package name */
    public final cla<PhotoFragment, PhotoViewModel> f14453a;
    public final GalleryHorizontalScrollView b;
    public final ThumbnailSeekBar c;
    public final PhotoPlaybackSection.a d;
    public final Function0<Boolean> e;
    public qch f;
    public final View g;
    public boolean h;
    public final Lazy i;
    public int j;
    public final b k = new b(this);
    public final a l = new a(this);
    public final nq0 m = new nq0(this, 0);

    /* compiled from: AlterPlaybackThumbProgressController.kt */
    /* loaded from: classes9.dex */
    public static final class a implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f14454a;

        public a(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f14454a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f14454a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f14454a;
        }

        public final int hashCode() {
            return this.f14454a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f14454a.invoke(obj);
        }
    }

    public AlterPlaybackThumbProgressController(cla cla, GalleryHorizontalScrollView galleryHorizontalScrollView, ThumbnailSeekBar thumbnailSeekBar, PhotoPlaybackSection.a aVar, d dVar) {
        Intrinsics.checkNotNullParameter(cla, "sectionPage");
        Intrinsics.checkNotNullParameter(galleryHorizontalScrollView, TtmlNode.RUBY_CONTAINER);
        Intrinsics.checkNotNullParameter(thumbnailSeekBar, "seekBar");
        Intrinsics.checkNotNullParameter(aVar, "playbackControl");
        Intrinsics.checkNotNullParameter(dVar, "isAllowToShow");
        this.f14453a = cla;
        this.b = galleryHorizontalScrollView;
        this.c = thumbnailSeekBar;
        this.d = aVar;
        this.e = dVar;
        Lazy lazy = LazyKt.lazy(new c(this));
        this.i = lazy;
        thumbnailSeekBar.setMeasureMode(ThumbnailSeekBar.MeasureMode.SLICE_SIZE);
        thumbnailSeekBar.setThumbContent((Bitmap) lazy.getValue());
        int dimensionPixelSize = thumbnailSeekBar.getContext().getResources().getDimensionPixelSize(R$dimen.photopage_halfimmersive_playback_seekbar_indicator_offset);
        thumbnailSeekBar.setThumbTopOffset(dimensionPixelSize);
        thumbnailSeekBar.setThumbBottomOffset(dimensionPixelSize);
        thumbnailSeekBar.setUserInputEnabled(false);
        thumbnailSeekBar.setSeamlessAnimationEnabled(true);
        u38.a(b().S().c0, this, new oq0(this));
        b().S().z.observe(this, new a(new pq0(this)));
        b().I().t.observe(this, new a(new qq0(this)));
        b().U().s.observe(this, new a(new rq0(this)));
        this.g = galleryHorizontalScrollView.findViewById(R$id.ll_playback_progress_container);
    }

    public static final void a(AlterPlaybackThumbProgressController alterPlaybackThumbProgressController) {
        boolean z;
        boolean z2;
        int i;
        PhotoItemViewData f;
        boolean booleanValue = alterPlaybackThumbProgressController.e.invoke().booleanValue();
        boolean booleanValue2 = alterPlaybackThumbProgressController.b().S().c0.getValue().booleanValue();
        e value = alterPlaybackThumbProgressController.b().S().z.getValue();
        boolean z3 = true;
        int i2 = 0;
        if (value == null || !value.f14636a) {
            z = false;
        } else {
            z = true;
        }
        boolean z4 = !z;
        boolean j = brf.j(alterPlaybackThumbProgressController.b().I());
        if (!booleanValue || booleanValue2 || z4 || j || (f = e7j.f(alterPlaybackThumbProgressController.b().H())) == null || !f.n()) {
            z2 = false;
        } else {
            z2 = true;
        }
        GalleryHorizontalScrollView galleryHorizontalScrollView = alterPlaybackThumbProgressController.b;
        if (galleryHorizontalScrollView.getVisibility() != 0) {
            z3 = false;
        }
        if (z2 != z3) {
            nq0 nq0 = alterPlaybackThumbProgressController.m;
            if (z2) {
                Size value2 = alterPlaybackThumbProgressController.b().S().o.getValue();
                if (value2 != null) {
                    i = value2.getWidth();
                } else {
                    i = galleryHorizontalScrollView.getWidth();
                }
                int i3 = i / 2;
                View view = alterPlaybackThumbProgressController.g;
                if (view != null) {
                    view.setPadding(i3, view.getPaddingTop(), i3, view.getPaddingBottom());
                }
                galleryHorizontalScrollView.post(new c31(alterPlaybackThumbProgressController, 5));
                alterPlaybackThumbProgressController.b().U().h.observe(alterPlaybackThumbProgressController, nq0);
                galleryHorizontalScrollView.setOnScrollStateChangeListener(alterPlaybackThumbProgressController.k);
                galleryHorizontalScrollView.setOnScrollChangeListener(alterPlaybackThumbProgressController.l);
            } else {
                alterPlaybackThumbProgressController.j = 0;
                alterPlaybackThumbProgressController.b().U().h.removeObserver(nq0);
                galleryHorizontalScrollView.setOnScrollStateChangeListener(null);
                galleryHorizontalScrollView.setOnScrollChangeListener(null);
            }
            if (!z2) {
                i2 = 8;
            }
            galleryHorizontalScrollView.setVisibility(i2);
            alterPlaybackThumbProgressController.b().U().E.tryEmit(Boolean.valueOf(z2));
        }
    }

    public final PhotoViewModel b() {
        return this.f14453a.B0();
    }

    public final void c(qch qch) {
        if (!this.h) {
            ThumbnailSeekBar thumbnailSeekBar = this.c;
            int width = thumbnailSeekBar.getWidth();
            int i = (int) ((qch.j * ((double) (width + 0))) + ((double) 0));
            int i2 = com.oplus.gallery.photo_page.widget.seekbar.a.N;
            Intrinsics.checkNotNullParameter(thumbnailSeekBar, "<this>");
            thumbnailSeekBar.setMin(0);
            Intrinsics.checkNotNullParameter(thumbnailSeekBar, "<this>");
            thumbnailSeekBar.setMax(width);
            thumbnailSeekBar.setProgress(i, false);
            GalleryHorizontalScrollView galleryHorizontalScrollView = this.b;
            if (zln.g(galleryHorizontalScrollView)) {
                i = thumbnailSeekBar.getWidth() - i;
            }
            galleryHorizontalScrollView.scrollTo(i, 0);
        }
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.f14453a.d();
    }
}
