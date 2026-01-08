package com.oplus.gallery.videoeditorpage.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.lbm;
import com.oplus.aiunit.vision.xs7;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.videoeditorpage.R$id;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoTimeAnimFrameLayout.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002R\u001d\u0010\u000b\u001a\u0004\u0018\u00010\u00068BX\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/widget/VideoTimeAnimFrameLayout;", "Landroid/widget/FrameLayout;", "", "alpha", "", "setBackgroundAlpha", "Landroid/view/View;", "c", "Lkotlin/Lazy;", "getView", "()Landroid/view/View;", "view", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class VideoTimeAnimFrameLayout extends FrameLayout {
    public static final /* synthetic */ int d = 0;

    /* renamed from: a  reason: collision with root package name */
    public final xs7 f15903a;
    public final int b;
    public final Lazy c;

    /* compiled from: VideoTimeAnimFrameLayout.kt */
    /* loaded from: classes11.dex */
    public static final class a implements xs7.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ VideoTimeAnimFrameLayout f15904a;

        public a(VideoTimeAnimFrameLayout videoTimeAnimFrameLayout) {
            this.f15904a = videoTimeAnimFrameLayout;
        }

        @Override // com.oplus.aiunit.vision.xs7.a
        public final void b(float f) {
            VideoTimeAnimFrameLayout videoTimeAnimFrameLayout = this.f15904a;
            videoTimeAnimFrameLayout.setBackgroundAlpha(kw6.c(f, videoTimeAnimFrameLayout.b));
        }
    }

    /* compiled from: VideoTimeAnimFrameLayout.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<View> {
        final /* synthetic */ VideoTimeAnimFrameLayout this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(VideoTimeAnimFrameLayout videoTimeAnimFrameLayout) {
            super(0);
            this.this$0 = videoTimeAnimFrameLayout;
        }

        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            return this.this$0.findViewById(R$id.editor_btn_play_and_time);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VideoTimeAnimFrameLayout(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final View getView() {
        return (View) this.c.getValue();
    }

    /* access modifiers changed from: private */
    public final void setBackgroundAlpha(int i) {
        Drawable drawable;
        View view = getView();
        if (view != null) {
            drawable = view.getBackground();
        } else {
            drawable = null;
        }
        if (drawable != null) {
            drawable.setAlpha(i);
        }
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        View view = getView();
        if (view != null) {
            view.setOnTouchListener(new lbm(this, 1));
        }
        setBackgroundAlpha(this.b);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VideoTimeAnimFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ VideoTimeAnimFrameLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VideoTimeAnimFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = Color.alpha(context.getColor(R$color.base_editor_menu_item_mask));
        this.c = LazyKt.lazy(new b(this));
        xs7 xs7 = new xs7(this, 0);
        xs7.t = new a(this);
        xs7.s = false;
        this.f15903a = xs7;
    }
}
