package com.oplus.gallery.photopager;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.FloatRange;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.ing;
import com.oplus.aiunit.vision.n85;
import com.oplus.aiunit.vision.o85;
import com.oplus.aiunit.vision.p9e;
import com.oplus.aiunit.vision.xae;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SlotContainerView.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J\u0010\u0010\n\u001a\u00020\u00062\b\b\u0001\u0010\t\u001a\u00020\bJ\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bR.\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R*\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u00178\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR*\u0010\"\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u00178\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001dR~\u00100\u001a^\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b('\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b((\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b()\u0012\u0004\u0012\u00020\u0006\u0018\u00010#8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/RT\u0010:\u001a4\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(2\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(3\u0012\u0004\u0012\u00020\u0006\u0018\u0001018\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010B\u001a\u00020;8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR$\u0010G\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b8F@FX\u000e¢\u0006\f\u001a\u0004\bC\u0010D\"\u0004\bE\u0010F¨\u0006H"}, d2 = {"Lcom/oplus/gallery/photopager/SlotContainerView;", "Landroid/widget/FrameLayout;", "Lcom/oplus/aiunit/vision/xae;", "Lcom/oplus/aiunit/vision/p9e;", "Landroid/graphics/drawable/Drawable;", "thumbnail", "", "setThumbnailDrawable", "", "alpha", "setThumbnailAlpha", "", "targetVisibility", "setContentVisibility", "Landroid/view/View;", "value", "b", "Landroid/view/View;", "getContentView", "()Landroid/view/View;", "setContentView", "(Landroid/view/View;)V", "contentView", "Landroid/util/Size;", "e", "Landroid/util/Size;", "getRecommendSize", "()Landroid/util/Size;", "setRecommendSize", "(Landroid/util/Size;)V", "recommendSize", "f", "getContentSize", "setContentSize", "contentSize", "Lkotlin/Function4;", "Lkotlin/ParameterName;", "name", "left", GalleryOpenProvider.ALBUM_TAG_TOP, "right", GalleryOpenProvider.ALBUM_TAG_BOTTOM, "g", "Lkotlin/jvm/functions/Function4;", "getOnConstrainAreaChanged", "()Lkotlin/jvm/functions/Function4;", "setOnConstrainAreaChanged", "(Lkotlin/jvm/functions/Function4;)V", "onConstrainAreaChanged", "Lkotlin/Function2;", "width", "height", "h", "Lkotlin/jvm/functions/Function2;", "getOnContentSizeChanged", "()Lkotlin/jvm/functions/Function2;", "setOnContentSizeChanged", "(Lkotlin/jvm/functions/Function2;)V", "onContentSizeChanged", "", "i", "Z", "getShouldThumbnailGoneWhenContentValid", "()Z", "setShouldThumbnailGoneWhenContentValid", "(Z)V", "shouldThumbnailGoneWhenContentValid", "getThumbnailVisibility", "()I", "setThumbnailVisibility", "(I)V", "thumbnailVisibility", "photopager_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes10.dex */
public final class SlotContainerView extends FrameLayout implements xae, p9e {

    /* renamed from: a  reason: collision with root package name */
    public final d f15187a;
    public View b;
    public final ImageView c;
    public boolean d;
    public Function4<? super Integer, ? super Integer, ? super Integer, ? super Integer, Unit> g;
    public Function2<? super Integer, ? super Integer, Unit> h;
    public Size e = new Size(0, 0);
    public Size f = new Size(0, 0);
    public boolean i = true;

    /* compiled from: SlotContainerView.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isValid;
        final /* synthetic */ SlotContainerView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SlotContainerView slotContainerView, boolean z) {
            super(0);
            this.this$0 = slotContainerView;
            this.$isValid = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Size size = new Size(this.this$0.c.getWidth(), this.this$0.c.getHeight());
            View contentView = this.this$0.getContentView();
            int i = 0;
            int width = contentView != null ? contentView.getWidth() : 0;
            View contentView2 = this.this$0.getContentView();
            if (contentView2 != null) {
                i = contentView2.getHeight();
            }
            Size size2 = new Size(width, i);
            return "[onRenderingValid] slot=" + this.this$0.f15187a.b + ", isValid=(" + this.this$0.d + " --> " + this.$isValid + "), thumbnailSize=" + size + ", contentSize=" + size2 + ", shouldThumbnailGoneWhenContentValid=" + this.this$0.getShouldThumbnailGoneWhenContentValid();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SlotContainerView(d dVar, Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(dVar, "slot");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f15187a = dVar;
        ImageView imageView = new ImageView(context);
        imageView.setForceDarkAllowed(false);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.setVisibility(0);
        this.c = imageView;
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        addView(imageView, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.oplus.aiunit.vision.xae
    public final void a(boolean z) {
        int i;
        float f;
        n85.b("SlotContainerView", new a(this, z));
        this.d = z;
        ImageView imageView = this.c;
        if (!this.i || !z) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
        View view = this.b;
        if (view != null) {
            if (this.d) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            view.setAlpha(f);
        }
        b();
    }

    public final void b() {
        Size size;
        if (!this.d || this.b == null) {
            size = this.e;
        } else {
            size = this.f;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams.width != size.getWidth() || layoutParams.height != size.getHeight()) {
            layoutParams.width = size.getWidth();
            layoutParams.height = size.getHeight();
            setLayoutParams(layoutParams);
        }
    }

    public final Size getContentSize() {
        return this.f;
    }

    public final View getContentView() {
        return this.b;
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.jvm.functions.Function4<? super java.lang.Integer, ? super java.lang.Integer, ? super java.lang.Integer, ? super java.lang.Integer, kotlin.Unit>, kotlin.jvm.functions.Function4<java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, kotlin.Unit> */
    public final Function4<Integer, Integer, Integer, Integer, Unit> getOnConstrainAreaChanged() {
        return this.g;
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Integer, kotlin.Unit>, kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.Integer, kotlin.Unit> */
    public final Function2<Integer, Integer, Unit> getOnContentSizeChanged() {
        return this.h;
    }

    public final Size getRecommendSize() {
        return this.e;
    }

    public final boolean getShouldThumbnailGoneWhenContentValid() {
        return this.i;
    }

    public final int getThumbnailVisibility() {
        return this.c.getVisibility();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        String str = "[onConfigurationChanged] slot=" + this.f15187a.b + ", newConfig=" + configuration;
        ing ing = n85.f7485a;
        Intrinsics.checkNotNullParameter("SlotContainerView", TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        n85.d.invoke("SlotContainerView", null, new o85(str));
        b();
    }

    @Override // com.oplus.aiunit.vision.p9e
    public final void onContentChanged() {
        b();
    }

    @Override // android.widget.FrameLayout, android.view.View, android.view.ViewGroup
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view;
        super.onLayout(z, getLeft(), getTop(), getRight(), getBottom());
        Function2<? super Integer, ? super Integer, Unit> function2 = this.h;
        if (function2 != null) {
            function2.invoke(Integer.valueOf((getWidth() - getPaddingLeft()) - getPaddingRight()), Integer.valueOf((getHeight() - getPaddingTop()) - getPaddingBottom()));
        }
        ViewParent parent = getParent();
        Unit unit = null;
        if (parent instanceof View) {
            view = (View) parent;
        } else {
            view = null;
        }
        if (view != null) {
            Function4<? super Integer, ? super Integer, ? super Integer, ? super Integer, Unit> function4 = this.g;
            if (function4 != null) {
                function4.invoke(Integer.valueOf(view.getPaddingStart()), Integer.valueOf(view.getPaddingTop()), Integer.valueOf(view.getWidth() - view.getPaddingEnd()), Integer.valueOf(view.getHeight() - view.getPaddingBottom()));
                unit = Unit.INSTANCE;
            }
            if (unit != null) {
                return;
            }
        }
        Function4<? super Integer, ? super Integer, ? super Integer, ? super Integer, Unit> function42 = this.g;
        if (function42 != null) {
            function42.invoke(0, 0, 0, 0);
            Unit unit2 = Unit.INSTANCE;
        }
    }

    public final void setContentSize(Size size) {
        Intrinsics.checkNotNullParameter(size, "value");
        if (!Intrinsics.areEqual(this.f, size)) {
            n85.a("SlotContainerView", "[contentSizeChanged] slot=" + this.f15187a.b + ", " + this.f + "->" + size);
            this.f = size;
        }
        b();
    }

    public final void setContentView(View view) {
        if (!Intrinsics.areEqual(this.b, view)) {
            View view2 = this.b;
            if (view2 != null) {
                removeView(view2);
            }
            this.b = view;
            if (view != null) {
                addView(view, 0, new FrameLayout.LayoutParams(-1, -1));
                view.setAlpha(0.0f);
            }
        }
    }

    public final void setContentVisibility(int i) {
        View view = this.b;
        if (view != null) {
            view.setVisibility(i);
        }
    }

    public final void setOnConstrainAreaChanged(Function4<? super Integer, ? super Integer, ? super Integer, ? super Integer, Unit> function4) {
        this.g = function4;
    }

    public final void setOnContentSizeChanged(Function2<? super Integer, ? super Integer, Unit> function2) {
        this.h = function2;
    }

    public final void setRecommendSize(Size size) {
        Intrinsics.checkNotNullParameter(size, "value");
        if (!Intrinsics.areEqual(this.e, size)) {
            n85.a("SlotContainerView", "[recommendSizeChanged] slot=" + this.f15187a.b + ", " + this.e + "->" + size);
            this.e = size;
        }
        b();
    }

    public final void setShouldThumbnailGoneWhenContentValid(boolean z) {
        this.i = z;
    }

    public final void setThumbnailAlpha(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        this.c.setAlpha(f);
    }

    public final void setThumbnailDrawable(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "thumbnail");
        ImageView imageView = this.c;
        imageView.setImageDrawable(drawable);
        imageView.invalidateDrawable(drawable);
        setRecommendSize(new Size(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight()));
    }

    public final void setThumbnailVisibility(int i) {
        this.c.setVisibility(i);
    }
}
