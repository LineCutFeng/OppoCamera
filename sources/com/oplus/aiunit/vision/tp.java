package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AbstractItemClickProcessor.kt */
/* loaded from: classes10.dex */
public abstract class tp {

    /* renamed from: a  reason: collision with root package name */
    public final Context f10449a;
    public boolean b;
    public boolean c;
    public boolean d;
    public final Lazy e = LazyKt.lazy(new b(this));
    public final GestureDetector f;

    /* compiled from: AbstractItemClickProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class a {
        @JvmStatic
        public static boolean a(Rect rect, Point point, int i, Rect rect2, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(rect, "rect");
            Intrinsics.checkNotNullParameter(point, "touchPoint");
            Intrinsics.checkNotNullParameter(rect2, "globalViewRect");
            boolean z3 = false;
            if (rect.width() == 0 || rect.height() == 0) {
                kg8.e("AbstractItemClickProcessor", "this rect width or height is 0", null);
                return false;
            }
            int i2 = point.x;
            int i3 = rect2.left;
            int i4 = (i2 - rect.left) + i3;
            int i5 = (rect.right - i2) - i3;
            int i6 = (rect.bottom - point.y) - rect2.top;
            int height = rect.height() - i6;
            if (z2) {
                if (!z) {
                    if (i4 >= rect.width() / 2 || height >= rect.height() / 2) {
                        return false;
                    }
                    return true;
                } else if (i5 >= rect.width() / 2 || height >= rect.height() / 2) {
                    return false;
                } else {
                    return true;
                }
            } else if (!z) {
                if (i5 < i && i6 < i) {
                    z3 = true;
                }
                return !z3;
            } else {
                if (i4 < i && i6 < i) {
                    z3 = true;
                }
                return !z3;
            }
        }
    }

    /* compiled from: AbstractItemClickProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        final /* synthetic */ tp this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(tp tpVar) {
            super(0);
            this.this$0 = tpVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(ResourceUtils.a(this.this$0.f10449a, 44.0f));
        }
    }

    /* compiled from: AbstractItemClickProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class c implements GestureDetector.OnGestureListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ tp f10450a;

        /* compiled from: AbstractItemClickProcessor.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onDown";
            }
        }

        /* compiled from: AbstractItemClickProcessor.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ int $position;
            final /* synthetic */ boolean $this_apply;
            final /* synthetic */ int $touchClickType;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i, int i2, boolean z) {
                super(0);
                this.$position = i;
                this.$touchClickType = i2;
                this.$this_apply = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onSingleTapUp position:" + this.$position + " touchClickType:" + this.$touchClickType + " action.result:" + this.$this_apply;
            }
        }

        public c(tp tpVar) {
            this.f10450a = tpVar;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "e");
            kg8.i("AbstractItemClickProcessor", a.INSTANCE, 2);
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            Intrinsics.checkNotNullParameter(motionEvent2, "p1");
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final void onLongPress(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "e");
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            Intrinsics.checkNotNullParameter(motionEvent2, "p1");
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final void onShowPress(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "e");
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(MotionEvent motionEvent) {
            int i;
            BaseListAdapter baseListAdapter;
            int i2;
            Rect rect;
            int i3;
            boolean z;
            Intrinsics.checkNotNullParameter(motionEvent, "e");
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            tp tpVar = this.f10450a;
            mqk mqk = (mqk) tpVar;
            Float valueOf = Float.valueOf(y);
            View view = mqk.g;
            float floatValue = ((Number) tgc.f(valueOf, Float.valueOf((float) view.getTop()), Float.valueOf((float) view.getBottom()))).floatValue();
            Function3<Float, Float, Boolean, Integer> function3 = mqk.i;
            if (function3 != null) {
                i = function3.invoke(Float.valueOf(x), Float.valueOf(floatValue), Boolean.FALSE).intValue();
            } else {
                i = -1;
            }
            mma mma = mqk.h;
            if (mma instanceof BaseListAdapter) {
                baseListAdapter = (BaseListAdapter) mma;
            } else {
                baseListAdapter = null;
            }
            if (baseListAdapter != null) {
                i2 = baseListAdapter.F();
            } else {
                i2 = 0;
            }
            if (baseListAdapter != null) {
                rect = baseListAdapter.I(i - i2);
            } else {
                rect = new Rect();
            }
            Point point = new Point((int) motionEvent.getX(), (int) motionEvent.getY());
            mqk.getClass();
            if (bi8.g()) {
                i3 = rfm.g;
            } else {
                i3 = ((Number) mqk.e.getValue()).intValue();
            }
            mqk.getClass();
            Rect rect2 = new Rect();
            mqk.g.getGlobalVisibleRect(rect2);
            int i4 = !a.a(rect, point, i3, rect2, ResourceUtils.e(tpVar.f10449a), tpVar.d) ? 1 : 0;
            if (i < 0) {
                return false;
            }
            Function2<Integer, Integer, Boolean> function2 = ((mqk) tpVar).j;
            if (function2 == null || !function2.invoke(Integer.valueOf(i), Integer.valueOf(i4)).booleanValue()) {
                z = false;
            } else {
                z = true;
            }
            kg8.i("AbstractItemClickProcessor", new b(i, i4, z), 2);
            if (z) {
                return true;
            }
            return false;
        }
    }

    public tp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f10449a = context;
        this.f = new GestureDetector(context, new c(this));
    }
}
