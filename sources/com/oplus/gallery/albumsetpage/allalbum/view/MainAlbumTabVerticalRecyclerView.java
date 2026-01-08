package com.oplus.gallery.albumsetpage.allalbum.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.basebiz.widget.ExceptionRecycleView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MainAlbumTabVerticalRecyclerView.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eR\u001b\u0010\u0007\u001a\u00020\u00028BX\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/oplus/gallery/albumsetpage/allalbum/view/MainAlbumTabVerticalRecyclerView;", "Lcom/oplus/gallery/basebiz/widget/ExceptionRecycleView;", "", "b", "Lkotlin/Lazy;", "getTouchSlop", "()I", "touchSlop", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class MainAlbumTabVerticalRecyclerView extends ExceptionRecycleView {
    public final Lazy b;
    public float c;
    public float d;
    public boolean e;
    public boolean f;

    /* compiled from: MainAlbumTabVerticalRecyclerView.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(ViewConfiguration.get(this.$context).getScaledTouchSlop());
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MainAlbumTabVerticalRecyclerView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final int getTouchSlop() {
        return ((Number) this.b.getValue()).intValue();
    }

    public final boolean b(MotionEvent motionEvent) {
        boolean z;
        float abs = Math.abs(motionEvent.getX() - this.c);
        float abs2 = Math.abs(motionEvent.getY() - this.d);
        if (abs2 <= abs || abs2 < ((float) getTouchSlop())) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (abs >= ((float) getTouchSlop())) {
            getParent().requestDisallowInterceptTouchEvent(false);
            return false;
        } else {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0051  */
    @Override // androidx.recyclerview.widget.COUIRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r1 = 1
            boolean r0 = com.oplus.aiunit.vision.zln.a(r4, r1, r0)
            if (r0 != 0) goto L_0x001b
            r0 = 1065353216(0x3f800000, float:1.0)
            boolean r0 = com.oplus.aiunit.vision.zln.a(r4, r1, r0)
            if (r0 != 0) goto L_0x001b
            boolean r4 = super.onInterceptTouchEvent(r5)
            return r4
        L_0x001b:
            int r0 = r5.getAction()
            r2 = 2
            r3 = 0
            if (r0 == 0) goto L_0x002c
            if (r0 == r2) goto L_0x0027
        L_0x0025:
            r0 = r1
            goto L_0x004f
        L_0x0027:
            boolean r0 = r4.b(r5)
            goto L_0x004f
        L_0x002c:
            r4.e = r3
            float r0 = r5.getX()
            r4.c = r0
            float r0 = r5.getY()
            r4.d = r0
            android.view.ViewParent r0 = r4.getParent()
            r0.requestDisallowInterceptTouchEvent(r1)
            int r0 = r4.getScrollState()
            if (r0 == 0) goto L_0x0025
            int r0 = r4.getScrollState()
            if (r0 != r2) goto L_0x004e
            goto L_0x0025
        L_0x004e:
            r0 = r3
        L_0x004f:
            if (r0 == 0) goto L_0x0058
            boolean r4 = super.onInterceptTouchEvent(r5)
            if (r4 == 0) goto L_0x0058
            goto L_0x0059
        L_0x0058:
            r1 = r3
        L_0x0059:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.allalbum.view.MainAlbumTabVerticalRecyclerView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // com.oplus.gallery.basebiz.widget.ExceptionRecycleView, androidx.recyclerview.widget.COUIRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        float abs;
        float abs2;
        boolean z2 = false;
        if (motionEvent == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.e = false;
            this.c = motionEvent.getX();
            this.d = motionEvent.getY();
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (action == 2) {
            if (this.e) {
                getParent().requestDisallowInterceptTouchEvent(true);
            } else {
                z = b(motionEvent);
                if (z && super.onTouchEvent(motionEvent)) {
                    z2 = true;
                }
                if (z2 && !this.e && 2 == motionEvent.getAction()) {
                    abs = Math.abs(motionEvent.getX() - this.c);
                    abs2 = Math.abs(motionEvent.getY() - this.d);
                    if (abs2 >= abs && abs2 >= ((float) getTouchSlop())) {
                        this.e = true;
                    }
                }
                return z2;
            }
        }
        z = true;
        if (z) {
            z2 = true;
        }
        if (z2) {
            abs = Math.abs(motionEvent.getX() - this.c);
            abs2 = Math.abs(motionEvent.getY() - this.d);
            if (abs2 >= abs) {
                this.e = true;
            }
        }
        return z2;
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        ViewParent parent;
        super.requestDisallowInterceptTouchEvent(z);
        if (!z && (parent = getParent()) != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MainAlbumTabVerticalRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ MainAlbumTabVerticalRecyclerView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MainAlbumTabVerticalRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt.lazy(new a(context));
        addOnScrollListener(new RecyclerView.OnScrollListener(this) { // from class: com.oplus.gallery.albumsetpage.allalbum.view.MainAlbumTabVerticalRecyclerView.1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ MainAlbumTabVerticalRecyclerView f13332a;

            {
                this.f13332a = r1;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView, int i2) {
                boolean z;
                Intrinsics.checkNotNullParameter(recyclerView, "rv");
                if (i2 == 2) {
                    z = true;
                } else {
                    z = false;
                }
                this.f13332a.f = z;
            }
        });
        addOnItemTouchListener(new RecyclerView.SimpleOnItemTouchListener(this) { // from class: com.oplus.gallery.albumsetpage.allalbum.view.MainAlbumTabVerticalRecyclerView.2

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ MainAlbumTabVerticalRecyclerView f13333a;

            {
                this.f13333a = r1;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.SimpleOnItemTouchListener, androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public final boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
                Intrinsics.checkNotNullParameter(recyclerView, "rv");
                Intrinsics.checkNotNullParameter(motionEvent, "e");
                if (motionEvent.getAction() == 0) {
                    MainAlbumTabVerticalRecyclerView mainAlbumTabVerticalRecyclerView = this.f13333a;
                    if (mainAlbumTabVerticalRecyclerView.f) {
                        mainAlbumTabVerticalRecyclerView.stopScroll();
                        mainAlbumTabVerticalRecyclerView.f = false;
                    }
                }
                return false;
            }
        });
    }
}
