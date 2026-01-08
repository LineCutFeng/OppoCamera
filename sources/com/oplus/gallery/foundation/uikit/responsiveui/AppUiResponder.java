package com.oplus.gallery.foundation.uikit.responsiveui;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.component.responsiveui.ResponsiveUIFeature;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.status.FoldingState;
import com.oplus.aiunit.vision.gao;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.s6o;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.foundation.ui.R$attr;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.uikit.responsiveui.a;
import com.oplus.gallery.foundation.uikit.responsiveui.c;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AppUiResponder.kt */
@SourceDebugExtension({"SMAP\nAppUiResponder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppUiResponder.kt\ncom/oplus/gallery/foundation/uikit/responsiveui/AppUiResponder\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,430:1\n215#2,2:431\n1#3:433\n*S KotlinDebug\n*F\n+ 1 AppUiResponder.kt\ncom/oplus/gallery/foundation/uikit/responsiveui/AppUiResponder\n*L\n255#1:431,2\n*E\n"})
/* loaded from: classes9.dex */
public final class AppUiResponder implements gao.b, d {

    /* renamed from: a  reason: collision with root package name */
    public final Activity f14054a;
    public final b b;
    public final gao c;
    public final ResponsiveUIModel g;
    public final MutableLiveData<Boolean> d = new MutableLiveData<>();
    public final WeakHashMap<c, Lifecycle> e = new WeakHashMap<>();
    public final MutableLiveData<Boolean> f = new MutableLiveData<>();
    public final WeakHashMap<c, b> h = new WeakHashMap<>();
    public Point i = c();

    /* compiled from: AppUiResponder.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/foundation/uikit/responsiveui/AppUiResponder$ScreenMode;", "", "(Ljava/lang/String;I)V", "LARGE", "SMALL", "libuikit_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class ScreenMode extends Enum<ScreenMode> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ScreenMode[] $VALUES;
        public static final ScreenMode LARGE = new ScreenMode("LARGE", 0);
        public static final ScreenMode SMALL = new ScreenMode("SMALL", 1);

        private static final /* synthetic */ ScreenMode[] $values() {
            return new ScreenMode[]{LARGE, SMALL};
        }

        static {
            ScreenMode[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private ScreenMode(String str, int i) {
        }

        public static EnumEntries<ScreenMode> getEntries() {
            return $ENTRIES;
        }

        public static ScreenMode valueOf(String str) {
            return (ScreenMode) Enum.valueOf(ScreenMode.class, str);
        }

        public static ScreenMode[] values() {
            return (ScreenMode[]) $VALUES.clone();
        }
    }

    /* compiled from: AppUiResponder.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ AppUiResponder this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(AppUiResponder appUiResponder) {
            super(0);
            this.this$0 = appUiResponder;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            AppUiResponder appUiResponder = this.this$0;
            appUiResponder.c.e(appUiResponder);
        }
    }

    /* compiled from: AppUiResponder.kt */
    /* loaded from: classes9.dex */
    public static final class b {
        public static final b l = new b();
        public final c<Float> f;
        public final c<ScreenMode> g;
        public final c<Boolean> h;
        public final c<Boolean> i;

        /* renamed from: a  reason: collision with root package name */
        public final c<Integer> f14055a = new c<>(0, 0);
        public final c<Integer> b = new c<>(0, 0);
        public final c<Integer> c = new c<>(0, 0);
        public final c<Integer> d = new c<>(0, 0);
        public final c<Integer> e = new c<>(0, 0);
        public final c<Integer> j = new c<>(0, 0);
        public final c<Integer> k = new c<>(0, 0);

        public b() {
            Float valueOf = Float.valueOf(1.0f);
            this.f = new c<>(valueOf, valueOf);
            ScreenMode screenMode = ScreenMode.SMALL;
            this.g = new c<>(screenMode, screenMode);
            Boolean bool = Boolean.FALSE;
            this.h = new c<>(bool, bool);
            this.i = new c<>(bool, bool);
        }

        public final b a() {
            b bVar = new b();
            bVar.f14055a.a(this.f14055a);
            bVar.b.a(this.b);
            bVar.e.a(this.e);
            bVar.f.a(this.f);
            bVar.g.a(this.g);
            bVar.h.a(this.h);
            bVar.i.a(this.i);
            bVar.c.a(this.c);
            bVar.d.a(this.d);
            bVar.j.a(this.j);
            bVar.k.a(this.k);
            return bVar;
        }

        public final boolean b() {
            if (this.f14055a.b() || this.b.b() || this.e.b() || this.f.b() || this.g.b() || this.h.b() || this.i.b() || this.j.b() || this.k.b()) {
                return true;
            }
            return false;
        }

        public final boolean c(b bVar) {
            boolean z;
            Intrinsics.checkNotNullParameter(bVar, "appUiConfig");
            if (this.f14055a.f14056a.intValue() != bVar.f14055a.f14056a.intValue() || this.b.f14056a.intValue() != bVar.b.f14056a.intValue() || this.e.f14056a.intValue() != bVar.e.f14056a.intValue()) {
                return true;
            }
            if (this.f.f14056a.floatValue() == bVar.f.f14056a.floatValue()) {
                z = true;
            } else {
                z = false;
            }
            if (z && this.g.f14056a == bVar.g.f14056a && this.h.f14056a.booleanValue() == bVar.h.f14056a.booleanValue() && this.i.f14056a.booleanValue() == bVar.i.f14056a.booleanValue() && this.j.f14056a.intValue() == bVar.j.f14056a.intValue() && this.k.f14056a.intValue() == bVar.k.f14056a.intValue()) {
                return false;
            }
            return true;
        }

        public final String toString() {
            return "w:" + this.f14055a + ",h:" + this.b + ",orientation:" + this.e + ",fontScale:" + this.f + "\n,mode:" + this.g + ",floating:" + this.h + "wDp:" + this.c + ",hDp:" + this.d + ",multiWindow:" + this.i + ",accentColor:" + this.j + ",uiMode:" + this.k;
        }
    }

    /* compiled from: AppUiResponder.kt */
    /* loaded from: classes9.dex */
    public static final class c<T> {

        /* renamed from: a  reason: collision with root package name */
        public T f14056a;
        public T b;

        public c(T t, T t2) {
            this.f14056a = t;
            this.b = t2;
        }

        public final void a(c<T> cVar) {
            Intrinsics.checkNotNullParameter(cVar, "newProperty");
            this.f14056a = cVar.f14056a;
            this.b = cVar.b;
        }

        public final boolean b() {
            return !Intrinsics.areEqual(this.b, this.f14056a);
        }

        public final String toString() {
            return this.b + "->" + this.f14056a;
        }
    }

    public AppUiResponder(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f14054a = activity;
        b bVar = new b();
        this.b = bVar;
        this.c = gao.c(activity.getPackageName(), activity.getClass().getName());
        this.g = new ResponsiveUIModel((Context) activity, 0, 0);
        b(bVar);
        qi8.b("registerZoomWindowObserver", new a(this));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r0v12, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r0v13, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r3v3, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Float, T] */
    /* JADX WARN: Type inference failed for: r4v3, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r3v10, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r3v13, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r3v16, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r3v19, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r3v23, types: [T, java.lang.Integer] */
    public static final void a(AppUiResponder appUiResponder, Boolean bool, b bVar) {
        T t;
        appUiResponder.getClass();
        qi8.d("AppUiResponder.updateNewestUIConfig");
        c<Integer> cVar = bVar.e;
        Activity activity = appUiResponder.f14054a;
        cVar.f14056a = Integer.valueOf(activity.getResources().getConfiguration().orientation);
        if (ResponsiveUIFeature.Companion.getFoldingState(activity) == FoldingState.UNFOLD) {
            t = ScreenMode.LARGE;
        } else {
            t = ScreenMode.SMALL;
        }
        bVar.g.f14056a = t;
        Point point = appUiResponder.i;
        bVar.f14055a.f14056a = Integer.valueOf(point.x);
        bVar.b.f14056a = Integer.valueOf(point.y);
        bVar.f.f14056a = Float.valueOf(activity.getResources().getConfiguration().fontScale);
        c<Boolean> cVar2 = bVar.h;
        if (bool == null) {
            bool = cVar2.f14056a;
        }
        cVar2.f14056a = Boolean.valueOf(bool.booleanValue());
        bVar.i.f14056a = Boolean.valueOf(activity.isInMultiWindowMode());
        Context baseContext = activity.getBaseContext();
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        bVar.c.f14056a = Integer.valueOf(ogj.d(baseContext));
        Context baseContext2 = activity.getBaseContext();
        Intrinsics.checkNotNullExpressionValue(baseContext2, "getBaseContext(...)");
        bVar.d.f14056a = Integer.valueOf(ogj.c(baseContext2));
        bVar.j.f14056a = Integer.valueOf(COUIContextUtil.getAttrColor(activity, R$attr.gColorPrimaryText, 0));
        bVar.k.f14056a = Integer.valueOf(activity.getResources().getConfiguration().uiMode);
        qi8.g();
    }

    @Override // com.oplus.aiunit.vision.gao.b
    public final void E(boolean z) {
        this.d.setValue(Boolean.valueOf(z));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v8, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r1v25, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r1v26, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r1v5, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.Float, T] */
    /* JADX WARN: Type inference failed for: r1v14, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r3v3, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r3v6, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r3v9, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r3v12, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r3v16, types: [T, java.lang.Integer] */
    /* JADX WARNING: Unknown variable types count: 10 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder.b r4) {
        /*
            r3 = this;
            android.graphics.Point r0 = r3.i
            int r0 = r0.x
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$c<java.lang.Integer> r1 = r4.f14055a
            r1.f14056a = r0
            r1.b = r0
            android.graphics.Point r0 = r3.i
            int r0 = r0.y
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$c<java.lang.Integer> r1 = r4.b
            r1.f14056a = r0
            r1.b = r0
            android.app.Activity r0 = r3.f14054a
            android.content.res.Resources r1 = r0.getResources()
            android.content.res.Configuration r1 = r1.getConfiguration()
            int r1 = r1.orientation
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$c<java.lang.Integer> r2 = r4.e
            r2.f14056a = r1
            r2.b = r1
            com.coui.component.responsiveui.ResponsiveUIFeature$Companion r1 = com.coui.component.responsiveui.ResponsiveUIFeature.Companion
            com.coui.component.responsiveui.status.FoldingState r1 = r1.getFoldingState(r0)
            com.coui.component.responsiveui.status.FoldingState r2 = com.coui.component.responsiveui.status.FoldingState.UNFOLD
            if (r1 != r2) goto L_0x003f
            com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$ScreenMode r1 = com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder.ScreenMode.LARGE
            goto L_0x0041
        L_0x003f:
            com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$ScreenMode r1 = com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder.ScreenMode.SMALL
        L_0x0041:
            com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$c<com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$ScreenMode> r2 = r4.g
            r2.f14056a = r1
            r2.b = r1
            android.content.res.Resources r1 = r0.getResources()
            android.content.res.Configuration r1 = r1.getConfiguration()
            float r1 = r1.fontScale
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$c<java.lang.Float> r2 = r4.f
            r2.f14056a = r1
            r2.b = r1
            boolean r1 = r0.isInMultiWindowMode()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$c<java.lang.Boolean> r2 = r4.i
            r2.f14056a = r1
            r2.b = r1
            com.oplus.aiunit.vision.gao r3 = r3.c
            boolean r1 = r3.g
            if (r1 != 0) goto L_0x0078
            boolean r1 = r3.d()
            r3.f = r1
            r1 = 1
            r3.g = r1
        L_0x0078:
            boolean r3 = r3.f
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$c<java.lang.Boolean> r1 = r4.h
            r1.f14056a = r3
            r1.b = r3
            android.content.Context r3 = r0.getBaseContext()
            java.lang.String r1 = "getBaseContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)
            int r3 = com.oplus.aiunit.vision.ogj.d(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$c<java.lang.Integer> r2 = r4.c
            r2.f14056a = r3
            r2.b = r3
            android.content.Context r3 = r0.getBaseContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)
            int r3 = com.oplus.aiunit.vision.ogj.c(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$c<java.lang.Integer> r1 = r4.d
            r1.f14056a = r3
            r1.b = r3
            int r3 = com.oplus.gallery.foundation.ui.R$attr.gColorPrimaryText
            r1 = 0
            int r3 = com.coui.appcompat.contextutil.COUIContextUtil.getAttrColor(r0, r3, r1)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$c<java.lang.Integer> r1 = r4.j
            r1.f14056a = r3
            r1.b = r3
            android.content.res.Resources r3 = r0.getResources()
            android.content.res.Configuration r3 = r3.getConfiguration()
            int r3 = r3.uiMode
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$c<java.lang.Integer> r4 = r4.k
            r4.f14056a = r3
            r4.b = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder.b(com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$b):void");
    }

    @SuppressLint({"NewApi"})
    public final Point c() {
        Point point = new Point();
        Rect bounds = this.f14054a.getWindowManager().getCurrentWindowMetrics().getBounds();
        point.x = bounds.width();
        point.y = bounds.height();
        return point;
    }

    @Override // com.oplus.gallery.foundation.uikit.responsiveui.d
    public final b k() {
        return this.b.a();
    }

    @Override // com.oplus.gallery.foundation.uikit.responsiveui.d
    public final void l(c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "observer");
        s6o.a();
        this.h.remove(cVar);
        this.e.remove(cVar);
    }

    @Override // com.oplus.gallery.foundation.uikit.responsiveui.d
    public final void w(LifecycleOwner lifecycleOwner, c cVar) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
        Intrinsics.checkNotNullParameter(cVar, "observer");
        s6o.a();
        WeakHashMap<c, b> weakHashMap = this.h;
        if (!weakHashMap.containsKey(cVar)) {
            b bVar = new b();
            b(bVar);
            weakHashMap.put(cVar, bVar);
            this.f.observe(lifecycleOwner, new Observer(this, cVar) { // from class: com.oplus.aiunit.vision.f51

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ c f3993a;
                public final /* synthetic */ AppUiResponder b;

                {
                    this.f3993a = r2;
                    this.b = r1;
                }

                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    boolean booleanValue = ((Boolean) obj).booleanValue();
                    c cVar2 = this.f3993a;
                    Intrinsics.checkNotNullParameter(cVar2, "$observer");
                    AppUiResponder appUiResponder = this.b;
                    Intrinsics.checkNotNullParameter(appUiResponder, "this$0");
                    kg8.e("AppUiResponder", "registerUiConfigChangeObserver:onChanged: " + cVar2 + FileHighlighter.PARAMS_DIVIDER + booleanValue + ",\n " + appUiResponder.f14054a.getResources().getConfiguration(), null);
                    AppUiResponder.b bVar2 = (AppUiResponder.b) qi8.b("AppUiResponder.notifyUiChanged", new a(appUiResponder, null, cVar2));
                }
            });
            this.d.observe(lifecycleOwner, new Observer(cVar) { // from class: com.oplus.aiunit.vision.g51
                public final /* synthetic */ c b;

                {
                    this.b = r2;
                }

                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    boolean booleanValue = ((Boolean) obj).booleanValue();
                    AppUiResponder appUiResponder = AppUiResponder.this;
                    Intrinsics.checkNotNullParameter(appUiResponder, "this$0");
                    c cVar2 = this.b;
                    Intrinsics.checkNotNullParameter(cVar2, "$observer");
                    Boolean valueOf = Boolean.valueOf(booleanValue);
                    appUiResponder.getClass();
                    AppUiResponder.b bVar2 = (AppUiResponder.b) qi8.b("AppUiResponder.notifyUiChanged", new a(appUiResponder, valueOf, cVar2));
                }
            });
            this.e.put(cVar, lifecycleOwner.getLifecycle());
        }
    }
}
