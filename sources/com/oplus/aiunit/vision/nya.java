package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.oplus.gallery.foundation.ui.widget.BoundsType;
import com.oplus.gallery.foundation.ui.widget.ClipBoundTransitionView;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ImageTransitionScene.kt */
@SourceDebugExtension({"SMAP\nImageTransitionScene.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageTransitionScene.kt\ncom/oplus/gallery/photoeditor/editingvvm/transition/scene/ImageTransitionScene\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,103:1\n96#2,13:104\n29#3:117\n81#4:118\n*S KotlinDebug\n*F\n+ 1 ImageTransitionScene.kt\ncom/oplus/gallery/photoeditor/editingvvm/transition/scene/ImageTransitionScene\n*L\n57#1:104,13\n84#1:117\n84#1:118\n*E\n"})
/* loaded from: classes10.dex */
public final class nya implements voa {

    /* renamed from: a  reason: collision with root package name */
    public ClipBoundTransitionView f7835a;
    public c7a b;
    public Window c;

    @Override // com.oplus.aiunit.vision.voa
    public final void a(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        ClipBoundTransitionView clipBoundTransitionView = this.f7835a;
        if (clipBoundTransitionView != null) {
            clipBoundTransitionView.setDestinationBound(rect);
        }
    }

    public final void b(Context context, Window window) {
        GalleryApplication galleryApplication;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(window, "window");
        Context applicationContext = context.getApplicationContext();
        AutoCloseable autoCloseable = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = null;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(c7a.class);
        }
        this.b = (c7a) autoCloseable;
        this.c = window;
    }

    public final ClipBoundTransitionView c() {
        return this.f7835a;
    }

    public final void d(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ClipBoundTransitionView clipBoundTransitionView = new ClipBoundTransitionView(context, null, 6, 0);
        clipBoundTransitionView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        clipBoundTransitionView.setForceDarkAllowed(false);
        ((ViewGroup) view).addView(clipBoundTransitionView, new ViewGroup.LayoutParams(-1, -1));
        clipBoundTransitionView.setBoundsType(BoundsType.SPECIAL);
        if (ViewCompat.isAttachedToWindow(clipBoundTransitionView)) {
            zln.l(clipBoundTransitionView, false);
            f(true);
        } else {
            clipBoundTransitionView.addOnAttachStateChangeListener(new a(clipBoundTransitionView, clipBoundTransitionView, this));
        }
        this.f7835a = clipBoundTransitionView;
    }

    public final void e(Drawable drawable) {
        ClipBoundTransitionView clipBoundTransitionView = this.f7835a;
        if (clipBoundTransitionView != null) {
            clipBoundTransitionView.setImageDrawable(drawable);
        }
    }

    public final void f(boolean z) {
        boolean z2;
        ClipBoundTransitionView clipBoundTransitionView;
        Window window = this.c;
        if (window != null) {
            c7a c7a = this.b;
            if (c7a != null) {
                z2 = c7a.Q6(window, z);
            } else {
                z2 = false;
            }
            if (z2 && (clipBoundTransitionView = this.f7835a) != null) {
                clipBoundTransitionView.invalidate();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.voa
    public final void setVisibility(int i) {
        ClipBoundTransitionView clipBoundTransitionView = this.f7835a;
        if (clipBoundTransitionView != null) {
            clipBoundTransitionView.setVisibility(i);
        }
    }

    @Override // com.oplus.aiunit.vision.voa
    public final void release() {
    }

    /* compiled from: View.kt */
    @SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnAttach$1\n+ 2 ImageTransitionScene.kt\ncom/oplus/gallery/photoeditor/editingvvm/transition/scene/ImageTransitionScene\n*L\n1#1,432:1\n59#2,4:433\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a implements View.OnAttachStateChangeListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ View f7836a;
        public final /* synthetic */ ClipBoundTransitionView b;
        public final /* synthetic */ nya c;

        public a(ClipBoundTransitionView clipBoundTransitionView, ClipBoundTransitionView clipBoundTransitionView2, nya nya) {
            this.f7836a = clipBoundTransitionView;
            this.b = clipBoundTransitionView2;
            this.c = nya;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            this.f7836a.removeOnAttachStateChangeListener(this);
            zln.l(this.b, false);
            this.c.f(true);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }
}
