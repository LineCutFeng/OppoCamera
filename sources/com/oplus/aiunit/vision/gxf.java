package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import com.oplus.gallery.basebiz.widget.GestureType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: PhotoLnSInterceptTouchEventListener.kt */
/* loaded from: classes9.dex */
public final class gxf extends Lambda implements Function1<MotionEvent, Boolean> {
    final /* synthetic */ Ref.ObjectRef<GestureType> $gestureType;
    final /* synthetic */ jxf this$0;

    /* compiled from: PhotoLnSInterceptTouchEventListener.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ MotionEvent $event;
        final /* synthetic */ Ref.ObjectRef<GestureType> $gestureType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(MotionEvent motionEvent, Ref.ObjectRef<GestureType> objectRef) {
            super(0);
            this.$event = motionEvent;
            this.$gestureType = objectRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[dispatchTouchEvent] action=" + MotionEvent.actionToString(this.$event.getAction()) + " gestureType=" + this.$gestureType.element;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gxf(jxf jxf, Ref.ObjectRef<GestureType> objectRef) {
        super(1);
        this.this$0 = jxf;
        this.$gestureType = objectRef;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.oplus.gallery.basebiz.widget.GestureType] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Boolean invoke(android.view.MotionEvent r5) {
        /*
            r4 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.oplus.aiunit.vision.jxf r0 = r4.this$0
            com.oplus.gallery.basebiz.widget.GestureType r0 = r0.q
            com.oplus.gallery.basebiz.widget.GestureType r1 = com.oplus.gallery.basebiz.widget.GestureType.LONG_PRESS
            if (r0 != r1) goto L_0x0011
            kotlin.jvm.internal.Ref$ObjectRef<com.oplus.gallery.basebiz.widget.GestureType> r0 = r4.$gestureType
            r0.element = r1
        L_0x0011:
            boolean r0 = com.oplus.aiunit.vision.bi8.G()
            if (r0 == 0) goto L_0x0024
            com.oplus.aiunit.vision.gxf$a r0 = new com.oplus.aiunit.vision.gxf$a
            kotlin.jvm.internal.Ref$ObjectRef<com.oplus.gallery.basebiz.widget.GestureType> r2 = r4.$gestureType
            r0.<init>(r5, r2)
            r2 = 0
            java.lang.String r3 = "PhotoLnSInterceptTouchEventListener"
            com.oplus.aiunit.vision.kg8.z(r3, r2, r0)
        L_0x0024:
            com.oplus.aiunit.vision.jxf r0 = r4.this$0
            kotlin.jvm.internal.Ref$ObjectRef<com.oplus.gallery.basebiz.widget.GestureType> r4 = r4.$gestureType
            T r4 = r4.element
            com.oplus.gallery.basebiz.widget.GestureType r4 = (com.oplus.gallery.basebiz.widget.GestureType) r4
            r0.getClass()
            com.oplus.gallery.basebiz.widget.GestureType r2 = com.oplus.gallery.basebiz.widget.GestureType.TAP
            if (r2 != r4) goto L_0x0040
            kotlin.jvm.functions.Function1<? super android.view.MotionEvent, java.lang.Boolean> r4 = r0.d
            java.lang.Object r4 = r4.invoke(r5)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            goto L_0x0079
        L_0x0040:
            com.oplus.gallery.basebiz.widget.GestureType r2 = com.oplus.gallery.basebiz.widget.GestureType.SCROLL
            r3 = 0
            if (r2 != r4) goto L_0x004d
            kotlin.jvm.functions.Function0<kotlin.Unit> r4 = r0.f
            r4.invoke()
            r0.k = r3
            goto L_0x0077
        L_0x004d:
            if (r1 != r4) goto L_0x0063
            boolean r4 = r0.l
            r1 = 1
            if (r4 != 0) goto L_0x005b
            r0.l = r1
            kotlin.jvm.functions.Function1<? super android.view.MotionEvent, kotlin.Unit> r4 = r0.g
            r4.invoke(r5)
        L_0x005b:
            android.graphics.PointF r4 = r0.n
            r0.a(r5, r4)
            r0.k = r1
            goto L_0x0077
        L_0x0063:
            com.oplus.gallery.basebiz.widget.GestureType r1 = com.oplus.gallery.basebiz.widget.GestureType.NULL
            if (r4 != r1) goto L_0x0077
            int r4 = r5.getAction()
            r5 = 3
            if (r4 != r5) goto L_0x0077
            kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r4 = r0.e
            java.lang.String r5 = "(gestureType == GestureType.NULL) && (event.action == MotionEvent.ACTION_CANCEL)"
            r4.invoke(r5)
            r0.k = r3
        L_0x0077:
            boolean r4 = r0.k
        L_0x0079:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gxf.invoke(android.view.MotionEvent):java.lang.Boolean");
    }
}
