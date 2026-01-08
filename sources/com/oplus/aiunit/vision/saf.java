package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleKt;
import com.coui.appcompat.cardview.COUICardView;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.photo_page.R$dimen;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.R$layout;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PhotoBubbleWindowDecoration.kt */
@SourceDebugExtension({"SMAP\nPhotoBubbleWindowDecoration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoBubbleWindowDecoration.kt\ncom/oplus/gallery/photo_page/ui/section/pagedecoration/PhotoBubbleWindowDecoration\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,278:1\n1#2:279\n*E\n"})
/* loaded from: classes9.dex */
public final class saf implements x4a {

    /* renamed from: a  reason: collision with root package name */
    public final cla<PhotoFragment, PhotoViewModel> f9824a;
    public bg2 b;
    public COUICardView c;
    public ImageView d;
    public a e;

    /* compiled from: PhotoBubbleWindowDecoration.kt */
    /* loaded from: classes9.dex */
    public final class a {

        /* renamed from: a  reason: collision with root package name */
        public final long f9825a;
        public final Drawable b;
        public final ag2 c;
        public final Function1<a, Unit> d;
        public final Function1<ag2, Unit> e;
        public final Function0<Unit> f;
        public final Job g;

        public a(saf saf, long j, Drawable drawable, ag2 ag2, c cVar, d dVar, e eVar) {
            Intrinsics.checkNotNullParameter(drawable, "preview");
            Intrinsics.checkNotNullParameter(ag2, TrackHelper.KEY_ACTION_NAME);
            Intrinsics.checkNotNullParameter(cVar, "onStart");
            Intrinsics.checkNotNullParameter(dVar, "onClick");
            Intrinsics.checkNotNullParameter(eVar, "onFinish");
            this.f9825a = j;
            this.b = drawable;
            this.c = ag2;
            this.d = cVar;
            this.e = dVar;
            this.f = eVar;
            Job launch = BuildersKt.launch(LifecycleKt.getCoroutineScope(saf.f9824a.d()), Dispatchers.getMain(), CoroutineStart.LAZY, new qaf(saf, this, null));
            launch.invokeOnCompletion(new raf(this));
            this.g = launch;
            launch.isActive();
        }
    }

    /* compiled from: PhotoBubbleWindowDecoration.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[adjustPreviewWindowLayout] adjust layout failed cause BubbleWindow.layout is null !!";
        }
    }

    /* compiled from: PhotoBubbleWindowDecoration.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function1<ag2, Unit> {
        public static final d INSTANCE = new d();

        public d() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ag2 ag2) {
            invoke(ag2);
            return Unit.INSTANCE;
        }

        public final void invoke(ag2 ag2) {
            Intrinsics.checkNotNullParameter(ag2, TrackHelper.KEY_ACTION_NAME);
            ag2.c.invoke(ag2);
        }
    }

    /* compiled from: PhotoBubbleWindowDecoration.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<Unit> {
        final /* synthetic */ saf this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(saf saf) {
            super(0);
            this.this$0 = saf;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            COUICardView cOUICardView = this.this$0.c;
            if (cOUICardView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewWindow");
                cOUICardView = null;
            }
            cOUICardView.setVisibility(8);
            ImageView imageView = this.this$0.d;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewView");
                imageView = null;
            }
            imageView.setImageDrawable(null);
        }
    }

    public saf(cla<PhotoFragment, PhotoViewModel> cla) {
        Intrinsics.checkNotNullParameter(cla, "sectionPage");
        this.f9824a = cla;
    }

    public final void a() {
        ConstraintLayout.LayoutParams layoutParams;
        COUICardView cOUICardView = this.c;
        if (cOUICardView != null) {
            int dimensionPixelSize = cOUICardView.getResources().getDimensionPixelSize(R$dimen.photopage_bubble_horizontal_margin);
            Context context = zt4.f13129a;
            ConstraintLayout.LayoutParams layoutParams2 = null;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            boolean e2 = ResourceUtils.e(context);
            COUICardView cOUICardView2 = this.c;
            if (cOUICardView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewWindow");
                cOUICardView2 = null;
            }
            COUICardView cOUICardView3 = this.c;
            if (cOUICardView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewWindow");
                cOUICardView3 = null;
            }
            ViewGroup.LayoutParams layoutParams3 = cOUICardView3.getLayoutParams();
            if (layoutParams3 instanceof ConstraintLayout.LayoutParams) {
                layoutParams = (ConstraintLayout.LayoutParams) layoutParams3;
            } else {
                layoutParams = null;
            }
            if (layoutParams != null) {
                if (e2) {
                    layoutParams.leftToLeft = 0;
                } else {
                    layoutParams.rightToRight = 0;
                }
                cla<PhotoFragment, PhotoViewModel> cla = this.f9824a;
                ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = cla.w1().O0(true) + dimensionPixelSize;
                ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = cla.w1().k1(true) + dimensionPixelSize;
                layoutParams2 = layoutParams;
            } else {
                kg8.u("PhotoBubbleWindowDecoration", null, b.INSTANCE, 2);
            }
            cOUICardView2.setLayoutParams(layoutParams2);
        }
    }

    @Override // com.oplus.aiunit.vision.x4a
    public final void d() {
        a();
    }

    @Override // com.oplus.aiunit.vision.x4a
    public final void dismiss() {
        a aVar = this.e;
        if (aVar != null) {
            Job.DefaultImpls.cancel$default(aVar.g, (CancellationException) null, 1, (Object) null);
        }
    }

    @Override // com.oplus.aiunit.vision.x4a
    public final void e() {
        boolean z;
        if (this.b != null) {
            if (this.c != null) {
                kg8.i("PhotoBubbleWindowDecoration", taf.INSTANCE, 2);
            } else {
                int i = R$id.pager_container;
                cla<PhotoFragment, PhotoViewModel> cla = this.f9824a;
                LayoutInflater layoutInflater = cla.w1().getLayoutInflater();
                Intrinsics.checkNotNullExpressionValue(layoutInflater, "getLayoutInflater(...)");
                View inflate = layoutInflater.inflate(R$layout.photo_bubble_window, (ViewGroup) cla.U0(i), true);
                int i2 = R$id.bubble;
                View findViewById = inflate.findViewById(i2);
                View findViewById2 = findViewById.findViewById(i2);
                Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
                this.c = (COUICardView) findViewById2;
                View findViewById3 = findViewById.findViewById(R$id.bubble_preview);
                Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
                this.d = (ImageView) findViewById3;
                a();
                kg8.i("PhotoBubbleWindowDecoration", new uaf(this), 2);
            }
            bg2 bg2 = this.b;
            if (bg2 != null) {
                a aVar = this.e;
                if (aVar == null || aVar.f9825a != bg2.f2349a) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    if (aVar != null) {
                        Job.DefaultImpls.cancel$default(aVar.g, (CancellationException) null, 1, (Object) null);
                    }
                    long j = bg2.f2349a;
                    ag2 ag2 = bg2.c;
                    a aVar2 = new a(this, j, ag2.f1918a, ag2, new c(this), d.INSTANCE, new e(this));
                    aVar2.g.start();
                    this.e = aVar2;
                }
            }
        }
    }

    /* compiled from: PhotoBubbleWindowDecoration.kt */
    @SourceDebugExtension({"SMAP\nPhotoBubbleWindowDecoration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoBubbleWindowDecoration.kt\ncom/oplus/gallery/photo_page/ui/section/pagedecoration/PhotoBubbleWindowDecoration$showIfNecessary$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,278:1\n1#2:279\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function1<a, Unit> {
        final /* synthetic */ saf this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(saf saf) {
            super(1);
            this.this$0 = saf;
        }

        public final void invoke(a aVar) {
            Context P;
            Resources resources;
            Intrinsics.checkNotNullParameter(aVar, "job");
            ImageView imageView = this.this$0.d;
            COUICardView cOUICardView = null;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewView");
                imageView = null;
            }
            int dimensionPixelSize = imageView.getResources().getDimensionPixelSize(R$dimen.photopage_bubble_inside_corner_radius);
            saf saf = this.this$0;
            h6j e = e93.e(aVar.b, null, 0.0f, (float) dimensionPixelSize, 0.0f, 0, null, 59);
            ImageView imageView2 = saf.d;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewView");
                imageView2 = null;
            }
            imageView2.setImageDrawable(e);
            saf saf2 = this.this$0;
            Drawable drawable = aVar.b;
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            saf2.getClass();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                boolean z = true;
                boolean z2 = ((float) intrinsicWidth) / ((float) intrinsicHeight) > 1.0f;
                ImageView imageView3 = saf2.d;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("previewView");
                    imageView3 = null;
                }
                if (((float) imageView3.getWidth()) / ((float) imageView3.getHeight()) <= 1.0f) {
                    z = false;
                }
                if (!(z == z2 || (P = saf2.f9824a.P()) == null || (resources = P.getResources()) == null)) {
                    int dimensionPixelSize2 = resources.getDimensionPixelSize(R$dimen.photopage_bubble_min_size);
                    int dimensionPixelSize3 = resources.getDimensionPixelSize(R$dimen.photopage_bubble_max_size);
                    int max = z2 ? Math.max(dimensionPixelSize2, dimensionPixelSize3) : Math.min(dimensionPixelSize2, dimensionPixelSize3);
                    int min = z2 ? Math.min(dimensionPixelSize2, dimensionPixelSize3) : Math.max(dimensionPixelSize2, dimensionPixelSize3);
                    ImageView imageView4 = saf2.d;
                    if (imageView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("previewView");
                        imageView4 = null;
                    }
                    ImageView imageView5 = saf2.d;
                    if (imageView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("previewView");
                        imageView5 = null;
                    }
                    ViewGroup.LayoutParams layoutParams = imageView5.getLayoutParams();
                    layoutParams.width = max;
                    layoutParams.height = min;
                    imageView4.setLayoutParams(layoutParams);
                }
            }
            COUICardView cOUICardView2 = this.this$0.c;
            if (cOUICardView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewWindow");
            } else {
                cOUICardView = cOUICardView2;
            }
            cOUICardView.setVisibility(0);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(a aVar) {
            invoke(aVar);
            return Unit.INSTANCE;
        }
    }
}
