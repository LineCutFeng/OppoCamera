package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.oplus.gallery.basebiz.widget.GestureType;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GestureTypeDetector.kt */
/* loaded from: classes8.dex */
public final class j09 {

    /* renamed from: a  reason: collision with root package name */
    public final Function2<GestureType, MotionEvent, Unit> f5705a;
    public GestureType b = GestureType.NULL;
    public boolean c;
    public final Lazy d;

    /* compiled from: GestureTypeDetector.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<GestureDetector> {
        final /* synthetic */ Context $context;
        final /* synthetic */ j09 this$0;

        /* compiled from: GestureTypeDetector.kt */
        /* renamed from: com.oplus.aiunit.vision.j09$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class GestureDetector$OnDoubleTapListenerC0259a extends GestureDetector.SimpleOnGestureListener implements GestureDetector.OnDoubleTapListener {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ j09 f5706a;

            public GestureDetector$OnDoubleTapListenerC0259a(j09 j09) {
                this.f5706a = j09;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
                Intrinsics.checkNotNullParameter(motionEvent, "e");
                j09 j09 = this.f5706a;
                j09.a(j09, "OnGestureListener, onDoubleTapEvent", motionEvent);
                j09.b = GestureType.DOUBLE_TAP;
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent motionEvent) {
                Intrinsics.checkNotNullParameter(motionEvent, "e");
                j09 j09 = this.f5706a;
                j09.a(j09, "OnGestureListener, onDown", motionEvent);
                j09.b = GestureType.NULL;
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                Intrinsics.checkNotNullParameter(motionEvent2, "e2");
                j09 j09 = this.f5706a;
                j09.a(j09, "OnGestureListener, onFling", motionEvent);
                j09.b = GestureType.FLING;
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent motionEvent) {
                Intrinsics.checkNotNullParameter(motionEvent, "e");
                j09 j09 = this.f5706a;
                j09.a(j09, "OnGestureListener, onLongPress", motionEvent);
                j09.b = GestureType.LONG_PRESS;
                j09.c = true;
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setAction(2);
                Function2<GestureType, MotionEvent, Unit> function2 = j09.f5705a;
                if (function2 != null) {
                    GestureType gestureType = j09.b;
                    Intrinsics.checkNotNull(obtain);
                    function2.invoke(gestureType, obtain);
                }
                j09.c = false;
                obtain.recycle();
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                Intrinsics.checkNotNullParameter(motionEvent2, "e2");
                j09 j09 = this.f5706a;
                j09.a(j09, "OnGestureListener, onScroll", motionEvent);
                j09.b = GestureType.SCROLL;
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onShowPress(MotionEvent motionEvent) {
                Intrinsics.checkNotNullParameter(motionEvent, "e");
                j09.a(this.f5706a, "OnGestureListener, onShowPress", motionEvent);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                Intrinsics.checkNotNullParameter(motionEvent, "e");
                j09 j09 = this.f5706a;
                j09.a(j09, "OnGestureListener, onSingleTapConfirmed", motionEvent);
                j09.b = GestureType.SINGLE_TAP;
                j09.c = true;
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setAction(1);
                Function2<GestureType, MotionEvent, Unit> function2 = j09.f5705a;
                if (function2 != null) {
                    GestureType gestureType = j09.b;
                    Intrinsics.checkNotNull(obtain);
                    function2.invoke(gestureType, obtain);
                }
                obtain.recycle();
                j09.c = false;
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent motionEvent) {
                Intrinsics.checkNotNullParameter(motionEvent, "e");
                j09 j09 = this.f5706a;
                j09.a(j09, "OnGestureListener, onSingleTapUp", motionEvent);
                j09.b = GestureType.TAP;
                return false;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, j09 j09) {
            super(0);
            this.$context = context;
            this.this$0 = j09;
        }

        @Override // kotlin.jvm.functions.Function0
        public final GestureDetector invoke() {
            return new GestureDetector(this.$context, new GestureDetector$OnDoubleTapListenerC0259a(this.this$0));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function2<? super com.oplus.gallery.basebiz.widget.GestureType, ? super android.view.MotionEvent, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public j09(Context context, Function2<? super GestureType, ? super MotionEvent, Unit> function2) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f5705a = function2;
        this.d = LazyKt.lazy(new a(context, this));
    }

    public static final void a(j09 j09, String str, MotionEvent motionEvent) {
        int i;
        j09.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" event=");
        if (motionEvent != null) {
            i = motionEvent.getAction();
        } else {
            i = -1;
        }
        sb.append(MotionEvent.actionToString(i));
        sb.append(" type=");
        sb.append(j09.b);
        kg8.F("GestureTypeDetector", sb.toString());
    }

    public final GestureType b(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return this.b;
        }
        if (this.c) {
            return this.b;
        }
        this.c = true;
        ((GestureDetector) this.d.getValue()).onTouchEvent(motionEvent);
        this.c = false;
        return this.b;
    }
}
