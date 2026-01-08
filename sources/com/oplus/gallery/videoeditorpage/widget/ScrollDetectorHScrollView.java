package com.oplus.gallery.videoeditorpage.widget;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.HorizontalScrollView;
import androidx.core.app.NotificationCompat;
import com.oplus.gallery.videoeditorpage.widget.ScrollDetectorHScrollView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ScrollDetectorHScrollView.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0003B'\b\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/widget/ScrollDetectorHScrollView;", "Landroid/widget/HorizontalScrollView;", "Lcom/oplus/gallery/videoeditorpage/widget/ScrollDetectorHScrollView$a;", com.baidu.mapauto.auth.net.a.b, "Lcom/oplus/gallery/videoeditorpage/widget/ScrollDetectorHScrollView$a;", "getOnScrollListener", "()Lcom/oplus/gallery/videoeditorpage/widget/ScrollDetectorHScrollView$a;", "setOnScrollListener", "(Lcom/oplus/gallery/videoeditorpage/widget/ScrollDetectorHScrollView$a;)V", "onScrollListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class ScrollDetectorHScrollView extends HorizontalScrollView {
    public static final /* synthetic */ int d = 0;

    /* renamed from: a  reason: collision with root package name */
    public a f15897a;
    public int b;
    public final b c;

    /* compiled from: ScrollDetectorHScrollView.kt */
    /* loaded from: classes11.dex */
    public interface a {
        void a(int i);

        void b(int i);

        void onMove(int i);
    }

    /* compiled from: ScrollDetectorHScrollView.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Handler {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ScrollDetectorHScrollView f15898a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ScrollDetectorHScrollView scrollDetectorHScrollView, Looper looper) {
            super(looper);
            this.f15898a = scrollDetectorHScrollView;
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
            if (message.what == 1) {
                ScrollDetectorHScrollView scrollDetectorHScrollView = this.f15898a;
                if (scrollDetectorHScrollView.getScrollX() == scrollDetectorHScrollView.b) {
                    a onScrollListener = scrollDetectorHScrollView.getOnScrollListener();
                    if (onScrollListener != null) {
                        onScrollListener.a(scrollDetectorHScrollView.getScrollX());
                        return;
                    }
                    return;
                }
                scrollDetectorHScrollView.b = scrollDetectorHScrollView.getScrollX();
                sendEmptyMessageDelayed(1, 100);
            }
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ScrollDetectorHScrollView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final a getOnScrollListener() {
        return this.f15897a;
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.removeCallbacksAndMessages(null);
        setOnTouchListener(null);
        setOnScrollChangeListener(null);
        this.f15897a = null;
    }

    public final void setOnScrollListener(a aVar) {
        this.f15897a = aVar;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ScrollDetectorHScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ScrollDetectorHScrollView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ScrollDetectorHScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new b(this, Looper.getMainLooper());
        setHorizontalScrollBarEnabled(true);
        setOverScrollMode(2);
        setOnTouchListener(new View.OnTouchListener() { // from class: com.oplus.aiunit.vision.vgj
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                int i2 = ScrollDetectorHScrollView.d;
                ScrollDetectorHScrollView scrollDetectorHScrollView = ScrollDetectorHScrollView.this;
                Intrinsics.checkNotNullParameter(scrollDetectorHScrollView, "this$0");
                int action = motionEvent.getAction();
                if (action == 0) {
                    ScrollDetectorHScrollView.a aVar = scrollDetectorHScrollView.f15897a;
                    if (aVar == null) {
                        return false;
                    }
                    aVar.b(scrollDetectorHScrollView.getScrollX());
                    return false;
                } else if (action != 1 && action != 3) {
                    return false;
                } else {
                    scrollDetectorHScrollView.c.removeMessages(1);
                    scrollDetectorHScrollView.b = scrollDetectorHScrollView.getScrollX();
                    scrollDetectorHScrollView.c.sendEmptyMessageDelayed(1, 100);
                    return false;
                }
            }
        });
        setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.oplus.aiunit.vision.wgj
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view, int i2, int i3, int i4, int i5) {
                ScrollDetectorHScrollView.a aVar;
                int i6 = ScrollDetectorHScrollView.d;
                ScrollDetectorHScrollView scrollDetectorHScrollView = ScrollDetectorHScrollView.this;
                Intrinsics.checkNotNullParameter(scrollDetectorHScrollView, "this$0");
                if (i2 != i4 && (aVar = scrollDetectorHScrollView.f15897a) != null) {
                    aVar.onMove(i2);
                }
            }
        });
    }
}
