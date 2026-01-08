package com.oplus.gallery.basebiz.transition;

import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.fragment.app.Fragment;
import com.oplus.aiunit.vision.at1;
import com.oplus.aiunit.vision.bmg;
import com.oplus.aiunit.vision.cmg;
import com.oplus.aiunit.vision.dmg;
import com.oplus.aiunit.vision.emg;
import com.oplus.aiunit.vision.evh;
import com.oplus.aiunit.vision.fmg;
import com.oplus.aiunit.vision.gmg;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.o6f;
import com.oplus.aiunit.vision.pj1;
import com.oplus.aiunit.vision.qmg;
import com.oplus.aiunit.vision.rmg;
import com.oplus.aiunit.vision.smg;
import com.oplus.aiunit.vision.t1c;
import com.oplus.aiunit.vision.wlg;
import com.oplus.aiunit.vision.xlg;
import com.oplus.aiunit.vision.xx0;
import com.oplus.aiunit.vision.ylg;
import com.oplus.gallery.basebiz.transition.c;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoPageTransitionManager.kt */
@SourceDebugExtension({"SMAP\nPhotoPageTransitionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPageTransitionManager.kt\ncom/oplus/gallery/basebiz/transition/PhotoPageTransitionManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1256:1\n1#2:1257\n*E\n"})
/* loaded from: classes8.dex */
public final class PhotoPageTransitionManager {

    /* renamed from: a  reason: collision with root package name */
    public final Fragment f13477a;
    public final evh b;
    public final pj1 c;
    public final Function0<Rect> d;
    public final a e;
    public a f = a.INIT;
    public xlg g;
    public t1c h;
    public boolean i;

    /* compiled from: PhotoPageTransitionManager.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/basebiz/transition/PhotoPageTransitionManager$ExitTransitionFromType;", "", "(Ljava/lang/String;I)V", "TYPE_BACK_KEY", "TYPE_PULL_DONE", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class ExitTransitionFromType extends Enum<ExitTransitionFromType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ExitTransitionFromType[] $VALUES;
        public static final ExitTransitionFromType TYPE_BACK_KEY = new ExitTransitionFromType("TYPE_BACK_KEY", 0);
        public static final ExitTransitionFromType TYPE_PULL_DONE = new ExitTransitionFromType("TYPE_PULL_DONE", 1);

        private static final /* synthetic */ ExitTransitionFromType[] $values() {
            return new ExitTransitionFromType[]{TYPE_BACK_KEY, TYPE_PULL_DONE};
        }

        static {
            ExitTransitionFromType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private ExitTransitionFromType(String str, int i) {
        }

        public static EnumEntries<ExitTransitionFromType> getEntries() {
            return $ENTRIES;
        }

        public static ExitTransitionFromType valueOf(String str) {
            return (ExitTransitionFromType) Enum.valueOf(ExitTransitionFromType.class, str);
        }

        public static ExitTransitionFromType[] values() {
            return (ExitTransitionFromType[]) $VALUES.clone();
        }
    }

    /* compiled from: PhotoPageTransitionManager.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/basebiz/transition/PhotoPageTransitionManager$TransitionType;", "", "(Ljava/lang/String;I)V", "NONE", "PAGE_TRANSITION", "THUMBNAIL_TRANSITION", "AUTO_TRANSITION", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class TransitionType extends Enum<TransitionType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ TransitionType[] $VALUES;
        public static final TransitionType NONE = new TransitionType("NONE", 0);
        public static final TransitionType PAGE_TRANSITION = new TransitionType("PAGE_TRANSITION", 1);
        public static final TransitionType THUMBNAIL_TRANSITION = new TransitionType("THUMBNAIL_TRANSITION", 2);
        public static final TransitionType AUTO_TRANSITION = new TransitionType("AUTO_TRANSITION", 3);

        private static final /* synthetic */ TransitionType[] $values() {
            return new TransitionType[]{NONE, PAGE_TRANSITION, THUMBNAIL_TRANSITION, AUTO_TRANSITION};
        }

        static {
            TransitionType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private TransitionType(String str, int i) {
        }

        public static EnumEntries<TransitionType> getEntries() {
            return $ENTRIES;
        }

        public static TransitionType valueOf(String str) {
            return (TransitionType) Enum.valueOf(TransitionType.class, str);
        }

        public static TransitionType[] values() {
            return (TransitionType[]) $VALUES.clone();
        }
    }

    /* compiled from: PhotoPageTransitionManager.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes8.dex */
    public static final class a extends Enum<a> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a INIT = new a("INIT", 0);
        public static final a ENTER_RUNNING = new a("ENTER_RUNNING", 1);
        public static final a ENTER_FINISHED = new a("ENTER_FINISHED", 2);
        public static final a EXIT_RUNNING = new a("EXIT_RUNNING", 3);
        public static final a EXIT_FINISHED = new a("EXIT_FINISHED", 4);

        private static final /* synthetic */ a[] $values() {
            return new a[]{INIT, ENTER_RUNNING, ENTER_FINISHED, EXIT_RUNNING, EXIT_FINISHED};
        }

        static {
            a[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private a(String str, int i) {
        }

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* compiled from: PhotoPageTransitionManager.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13480a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.INIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.ENTER_RUNNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.EXIT_RUNNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[a.EXIT_FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f13480a = iArr;
        }
    }

    /* compiled from: PhotoPageTransitionManager.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ String $entrance;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(0);
            this.$entrance = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyEnterTransitionEnd] notifying, entrance=" + this.$entrance;
        }
    }

    /* compiled from: PhotoPageTransitionManager.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ String $entrance;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str) {
            super(0);
            this.$entrance = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyOrScheduleEnterTransitionEnd] ignore,  enterTransition not running, entrance=" + this.$entrance;
        }
    }

    /* compiled from: PhotoPageTransitionManager.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isFirstFrameReady;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(boolean z) {
            super(0);
            this.$isFirstFrameReady = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyOrScheduleEnterTransitionEnd] isFirstFrameReady = " + this.$isFirstFrameReady;
        }
    }

    /* compiled from: PhotoPageTransitionManager.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ String $entrance;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str) {
            super(0);
            this.$entrance = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyOrScheduleEnterTransitionEnd] schedule, not ready of firstFrameReady, entrance=" + this.$entrance;
        }
    }

    public PhotoPageTransitionManager(Fragment fragment, evh evh, pj1 pj1, Function0 function0, at1 at1) {
        Intrinsics.checkNotNullParameter(fragment, "pageInstance");
        Intrinsics.checkNotNullParameter(evh, "previewTransition");
        Intrinsics.checkNotNullParameter(pj1, "backgroundColorTransition");
        Intrinsics.checkNotNullParameter(function0, "onGetConstraintRect");
        Intrinsics.checkNotNullParameter(at1, "transitionAdapter");
        this.f13477a = fragment;
        this.b = evh;
        this.c = pj1;
        this.d = function0;
        this.e = at1;
        at1.D(new ylg(this));
    }

    public final void a(String str) {
        kg8.i("PhotoPageTransitionManager", new d(str), 2);
        this.f = a.ENTER_FINISHED;
        a aVar = this.e;
        aVar.t();
        c(aVar.p());
    }

    public final void b(String str, boolean z) {
        if (this.f != a.ENTER_RUNNING) {
            kg8.i("PhotoPageTransitionManager", new e(str), 2);
        } else if (!z) {
            kg8.e("PhotoPageTransitionManager", "notifyOrScheduleEnterTransitionEnd: skip pagerThumbnailCheck", null);
            a(str);
        } else {
            boolean b2 = this.e.b();
            kg8.c("PhotoPageTransitionManager", 3, new f(b2));
            if (!b2) {
                kg8.i("PhotoPageTransitionManager", new g(str), 2);
                wlg wlg = new wlg(0, this, str);
                View view = this.f13477a.getView();
                if (view != null) {
                    view.postDelayed(wlg, 1500);
                }
                this.g = new xlg(0, this, wlg, str);
                this.h = new t1c(2, this, wlg);
                return;
            }
            a(str);
        }
    }

    public final void c(int i) {
        a aVar = this.e;
        aVar.w(i, aVar.n());
    }

    public final void d() {
        if (!this.i) {
            a aVar = this.e;
            int p = aVar.p();
            if (p != -1) {
                this.i = true;
            }
            aVar.a(p, aVar.n());
        }
    }

    public final void e(Function0 function0, Drawable drawable) {
        boolean z;
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        Intrinsics.checkNotNullParameter(function0, "transitionRegion");
        int i = c.f13480a[this.f.ordinal()];
        evh evh = this.b;
        if (i == 1) {
            a aVar = this.e;
            xx0<Color> q = aVar.q();
            if (q != null) {
                c.a.a(this.c, q, null, null, null, null, 30);
                kg8.c("PhotoPageTransitionManager", 3, new cmg(q));
            }
            Rect rect = (Rect) function0.invoke();
            xx0<Rect> i2 = aVar.i();
            if (i2.f12306a != 0) {
                Rect[] rectArr = i2.c;
                if (rectArr.length == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    evh.c = 0.0f;
                    evh.d = 1.0f;
                    evh.f(drawable);
                    Intrinsics.checkNotNullParameter(rect, "<set-?>");
                    evh.l = rect;
                    o6f k = aVar.k((Rect) ArraysKt.firstOrNull(rectArr));
                    Intrinsics.checkNotNullParameter(k, "<set-?>");
                    evh.i = k;
                    c.a.a(this.b, i2, new dmg(this), new emg(this), null, new fmg(this), 8);
                    kg8.c("PhotoPageTransitionManager", 3, new gmg(i2));
                    return;
                }
            }
            kg8.i("PhotoPageTransitionManager", new qmg("invalidTransition"), 2);
            this.f = a.ENTER_RUNNING;
            aVar.j();
            d();
            b("invalidTransition", aVar.d());
        } else if (i == 2 || i == 3) {
            d();
            kg8.i("PhotoPageTransitionManager", new rmg(this, drawable), 2);
            if ((evh.d() instanceof ColorDrawable) && !(drawable instanceof ColorDrawable)) {
                kg8.i("PhotoPageTransitionManager", smg.INSTANCE, 2);
                evh.f(drawable);
            }
        }
    }

    public final void f(TransitionType transitionType, ExitTransitionFromType exitTransitionFromType, Rect rect, Rect rect2) {
        Intrinsics.checkNotNullParameter(transitionType, "transitionType");
        Intrinsics.checkNotNullParameter(exitTransitionFromType, "exitTransitionFromType");
        this.i = false;
        int i = c.f13480a[this.f.ordinal()];
        evh evh = this.b;
        a aVar = this.e;
        if (i == 2) {
            xx0<Rect> i2 = aVar.i();
            Rect rect3 = (Rect) ArraysKt.firstOrNull(i2.c);
            if (rect3 == null || rect3.isEmpty()) {
                aVar.s(transitionType, exitTransitionFromType, rect, rect2);
                kg8.i("PhotoPageTransitionManager", new m(rect3), 2);
                return;
            }
            float f2 = evh.c;
            evh.c = (evh.e.g() * (evh.d - f2)) + f2;
            evh.d = 0.0f;
            evh evh2 = this.b;
            long j = i2.f12306a;
            long j2 = i2.b;
            Rect rect4 = (Rect) ArraysKt.firstOrNull(i2.c);
            if (rect4 == null) {
                rect4 = new Rect();
            }
            evh2.c(j, j2, i2.e, rect4, new n(this), new o(this));
            pj1 pj1 = this.c;
            long j3 = i2.f12306a;
            long j4 = i2.b;
            Color valueOf = Color.valueOf(0);
            Interpolator interpolator = i2.e;
            Intrinsics.checkNotNull(valueOf);
            pj1.c(j3, j4, interpolator, valueOf, d.INSTANCE, e.INSTANCE);
            kg8.i("PhotoPageTransitionManager", new p(i2), 2);
        } else if (i == 3) {
            kg8.i("PhotoPageTransitionManager", bmg.INSTANCE, 2);
            evh.e.d();
            this.c.d.d();
        } else if (i != 4) {
            aVar.s(transitionType, exitTransitionFromType, rect, rect2);
        } else {
            this.f = a.INIT;
        }
    }

    /* compiled from: PhotoPageTransitionManager.kt */
    /* loaded from: classes8.dex */
    public interface b {

        /* compiled from: PhotoPageTransitionManager.kt */
        /* loaded from: classes8.dex */
        public static final class a implements b {

            /* renamed from: a  reason: collision with root package name */
            public final int f13478a = 0;
            public final int b;

            public a(int i) {
                this.b = i;
            }

            public final boolean equals(Object obj) {
                a aVar;
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof a) && this.f13478a == (aVar = (a) obj).f13478a && this.b == aVar.b) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b) + (Integer.hashCode(this.f13478a) * 31);
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("PageTransitionArgument(enterTransitionRes=");
                sb.append(this.f13478a);
                sb.append(", exitTransitionRes=");
                return kj1.a(sb, this.b, ')');
            }
        }

        /* compiled from: PhotoPageTransitionManager.kt */
        /* renamed from: com.oplus.gallery.basebiz.transition.PhotoPageTransitionManager$b$b  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0640b implements b {

            /* renamed from: a  reason: collision with root package name */
            public final boolean f13479a;
            public final AnimateStyle b;
            public final xx0<Color> c;
            public final xx0<Rect> d;
            public final ExitTransitionFromType e;

            public C0640b(boolean z, AnimateStyle animateStyle, xx0<Color> xx0, xx0<Rect> xx02, ExitTransitionFromType exitTransitionFromType) {
                Intrinsics.checkNotNullParameter(animateStyle, "animateStyle");
                Intrinsics.checkNotNullParameter(exitTransitionFromType, "exitTransitionFromType");
                this.f13479a = z;
                this.b = animateStyle;
                this.c = xx0;
                this.d = xx02;
                this.e = exitTransitionFromType;
            }

            public final boolean equals(Object obj) {
                C0640b bVar;
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof C0640b) && this.f13479a == (bVar = (C0640b) obj).f13479a && this.b == bVar.b && Intrinsics.areEqual(this.c, bVar.c) && Intrinsics.areEqual(this.d, bVar.d) && this.e == bVar.e) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                int i;
                int hashCode = (this.b.hashCode() + (Boolean.hashCode(this.f13479a) * 31)) * 31;
                int i2 = 0;
                xx0<Color> xx0 = this.c;
                if (xx0 == null) {
                    i = 0;
                } else {
                    i = xx0.hashCode();
                }
                int i3 = (hashCode + i) * 31;
                xx0<Rect> xx02 = this.d;
                if (xx02 != null) {
                    i2 = xx02.hashCode();
                }
                return this.e.hashCode() + ((i3 + i2) * 31);
            }

            public final String toString() {
                return "ThumbnailTransitionArgument(shouldCleanPageTransition=" + this.f13479a + ", animateStyle=" + this.b + ", colorKeyParams=" + this.c + ", positionKeyParams=" + this.d + ", exitTransitionFromType=" + this.e + ')';
            }

            public /* synthetic */ C0640b(boolean z, xx0 xx0, xx0 xx02, ExitTransitionFromType exitTransitionFromType) {
                this(z, AnimateStyle.NONE, xx0, xx02, exitTransitionFromType);
            }
        }
    }
}
