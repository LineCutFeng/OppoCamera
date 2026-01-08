package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import com.coui.appcompat.tooltips.COUIToolTips;
import com.oplus.aiunit.vision.tdg;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.e;
import java.util.Comparator;
import java.util.LinkedHashSet;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoMenuTextTips.kt */
@SourceDebugExtension({"SMAP\nPhotoMenuTextTips.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoMenuTextTips.kt\ncom/oplus/gallery/photo_page/ui/section/photomenu/PhotoMenuTextTips\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,305:1\n1855#2,2:306\n1045#2:308\n1#3:309\n*S KotlinDebug\n*F\n+ 1 PhotoMenuTextTips.kt\ncom/oplus/gallery/photo_page/ui/section/photomenu/PhotoMenuTextTips\n*L\n147#1:306,2\n165#1:308\n*E\n"})
/* loaded from: classes9.dex */
public final class seg implements kia {

    /* renamed from: a  reason: collision with root package name */
    public final Context f9875a;
    public final Function0<Boolean> b;
    public COUIToolTips c;
    public final LinkedHashSet d = new LinkedHashSet();
    public a e;

    /* compiled from: PhotoMenuTextTips.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final MenuItem f9876a;
        public final e.d b;
        public final Function1<Integer, View> c;

        /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends android.view.View> */
        /* JADX WARN: Multi-variable type inference failed */
        public a(MenuItem menuItem, e.d dVar, Function1<? super Integer, ? extends View> function1) {
            Intrinsics.checkNotNullParameter(menuItem, "menuItem");
            Intrinsics.checkNotNullParameter(dVar, "textTips");
            Intrinsics.checkNotNullParameter(function1, "anchorViewGetter");
            this.f9876a = menuItem;
            this.b = dVar;
            this.c = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a) || this.f9876a.getItemId() != ((a) obj).f9876a.getItemId()) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f9876a.getItemId());
        }

        public final String toString() {
            return "TipsInfo(menuItem=" + this.f9876a + ", textTips=" + this.b + ", anchorViewGetter=" + this.c + ')';
        }
    }

    /* compiled from: PhotoMenuTextTips.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[innerShow] allowShowTips is false";
        }
    }

    /* compiled from: Comparisons.kt */
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 PhotoMenuTextTips.kt\ncom/oplus/gallery/photo_page/ui/section/photomenu/PhotoMenuTextTips\n*L\n1#1,328:1\n165#2:329\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class c<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((a) t).b.f14624a), Integer.valueOf(((a) t2).b.f14624a));
        }
    }

    public seg(Context context, tdg.a aVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aVar, "allowShowTips");
        this.f9875a = context;
        this.b = aVar;
    }

    @Override // com.oplus.aiunit.vision.kia
    public final void a(int i) {
        LinkedHashSet<a> linkedHashSet = this.d;
        for (a aVar : linkedHashSet) {
            if (aVar.b.b == i) {
                linkedHashSet.remove(aVar);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.kia
    public final void b() {
        h();
    }

    @Override // com.oplus.aiunit.vision.kia
    public final void c() {
        i();
    }

    @Override // com.oplus.aiunit.vision.kia
    public final void d(boolean z) {
        if (!this.d.isEmpty()) {
            if (z) {
                h();
            }
            i();
        }
    }

    @Override // com.oplus.aiunit.vision.kia
    public final void destroy() {
        this.d.clear();
        dismiss();
    }

    @Override // com.oplus.aiunit.vision.kia
    public final void dismiss() {
        a aVar = this.e;
        if (aVar != null) {
            f();
            aVar.b.d.invoke();
        }
    }

    @Override // com.oplus.aiunit.vision.kia
    public final void e(MenuItem menuItem, e.d dVar, Function1<? super Integer, ? extends View> function1) {
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        Intrinsics.checkNotNullParameter(dVar, "tipsText");
        Intrinsics.checkNotNullParameter(function1, "anchorViewGetter");
        this.d.add(new a(menuItem, dVar, function1));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x000d, code lost:
        if (r1.isShowing() == true) goto L_0x0011;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f() {
        /*
            r3 = this;
            com.oplus.aiunit.vision.seg$a r0 = r3.e
            if (r0 == 0) goto L_0x001b
            com.coui.appcompat.tooltips.COUIToolTips r1 = r3.c
            if (r1 == 0) goto L_0x0010
            boolean r1 = r1.isShowing()
            r2 = 1
            if (r1 != r2) goto L_0x0010
            goto L_0x0011
        L_0x0010:
            r2 = 0
        L_0x0011:
            if (r2 == 0) goto L_0x0016
            r3.h()
        L_0x0016:
            java.util.LinkedHashSet r1 = r3.d
            r1.remove(r0)
        L_0x001b:
            r0 = 0
            r3.e = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.seg.f():void");
    }

    public final void g(View view, e.d dVar) {
        if (!this.b.invoke().booleanValue()) {
            kg8.i("PhotoMenuTextTips", b.INSTANCE, 2);
        } else {
            view.post(new Runnable(view, this, dVar) { // from class: com.oplus.aiunit.vision.qeg

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ View f8949a;
                public final /* synthetic */ e.d b;
                public final /* synthetic */ seg c;

                {
                    this.f8949a = r1;
                    this.b = r3;
                    this.c = r2;
                }

                /* JADX WARNING: Removed duplicated region for block: B:21:0x008b  */
                /* JADX WARNING: Removed duplicated region for block: B:24:0x009a  */
                /* JADX WARNING: Removed duplicated region for block: B:27:0x00a6  */
                /* JADX WARNING: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
                @Override // java.lang.Runnable
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public final void run() {
                    /*
                        r7 = this;
                        android.view.View r1 = r7.f8949a
                        java.lang.String r0 = "$anchor"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                        com.oplus.gallery.photo_page.viewmodel.menucontrol.e$d r6 = r7.b
                        java.lang.String r0 = "$textTips"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                        com.oplus.aiunit.vision.seg r7 = r7.c
                        java.lang.String r0 = "this$0"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                        boolean r0 = r1.isInLayout()
                        if (r0 == 0) goto L_0x0027
                        com.oplus.aiunit.vision.rt5 r0 = new com.oplus.aiunit.vision.rt5
                        r2 = 1
                        r0.<init>(r2, r7, r1, r6)
                        r1.post(r0)
                        goto L_0x00ae
                    L_0x0027:
                        android.content.res.Resources r0 = r1.getResources()
                        int r2 = r6.b
                        java.lang.String r0 = r0.getString(r2)
                        com.coui.appcompat.tooltips.COUIToolTips r2 = r7.c
                        if (r2 == 0) goto L_0x0038
                        r2.setContent(r0)
                    L_0x0038:
                        android.content.Context r0 = r7.f9875a
                        boolean r2 = com.oplus.gallery.foundation.util.systemcore.ResourceUtils.e(r0)
                        android.graphics.Rect r3 = new android.graphics.Rect
                        r3.<init>()
                        r1.getGlobalVisibleRect(r3)
                        java.lang.String r4 = "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.activity.BaseActivity"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r4)
                        com.oplus.gallery.basebiz.uikit.activity.BaseActivity r0 = (com.oplus.gallery.basebiz.uikit.activity.BaseActivity) r0
                        com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$b r0 = r0.k()
                        com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$c<java.lang.Integer> r0 = r0.f14055a
                        T r0 = r0.f14056a
                        java.lang.Number r0 = (java.lang.Number) r0
                        int r0 = r0.intValue()
                        if (r2 == 0) goto L_0x0062
                        int r0 = r3.centerX()
                        goto L_0x0067
                    L_0x0062:
                        int r3 = r3.centerX()
                        int r0 = r0 - r3
                    L_0x0067:
                        android.content.res.Resources r3 = r1.getResources()
                        int r4 = com.oplus.gallery.photo_page.R$dimen.photopage_menu_texttips_min_anchor_center_x_end_margin
                        int r3 = r3.getDimensionPixelSize(r4)
                        if (r0 >= r3) goto L_0x007a
                        if (r2 == 0) goto L_0x0077
                        int r0 = r0 - r3
                        goto L_0x007b
                    L_0x0077:
                        int r3 = r3 - r0
                        r4 = r3
                        goto L_0x007c
                    L_0x007a:
                        r0 = 0
                    L_0x007b:
                        r4 = r0
                    L_0x007c:
                        com.oplus.aiunit.vision.teg r0 = new com.oplus.aiunit.vision.teg
                        r0.<init>(r4)
                        r2 = 2
                        java.lang.String r3 = "PhotoMenuTextTips"
                        com.oplus.aiunit.vision.kg8.i(r3, r0, r2)
                        com.coui.appcompat.tooltips.COUIToolTips r0 = r7.c
                        if (r0 == 0) goto L_0x0091
                        r2 = 4
                        r3 = 1
                        r5 = 0
                        r0.showWithDirection(r1, r2, r3, r4, r5)
                    L_0x0091:
                        kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r6.c
                        r0.invoke()
                        com.coui.appcompat.tooltips.COUIToolTips r0 = r7.c
                        if (r0 == 0) goto L_0x00a2
                        com.oplus.aiunit.vision.reg r1 = new com.oplus.aiunit.vision.reg
                        r1.<init>(r7, r6)
                        r0.setOnDismissListener(r1)
                    L_0x00a2:
                        com.coui.appcompat.tooltips.COUIToolTips r7 = r7.c
                        if (r7 == 0) goto L_0x00ae
                        com.oplus.aiunit.vision.gok r0 = new com.oplus.aiunit.vision.gok
                        r0.<init>(r6)
                        r7.setOnCloseIconClickListener(r0)
                    L_0x00ae:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qeg.run():void");
                }
            });
        }
    }

    public final void h() {
        COUIToolTips cOUIToolTips = this.c;
        boolean z = false;
        if (cOUIToolTips != null && cOUIToolTips.isShowing()) {
            z = true;
        }
        if (z) {
            COUIToolTips cOUIToolTips2 = this.c;
            if (cOUIToolTips2 != null) {
                cOUIToolTips2.setOnDismissListener(null);
            }
            COUIToolTips cOUIToolTips3 = this.c;
            if (cOUIToolTips3 != null) {
                cOUIToolTips3.dismissImmediately();
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x006d A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void i() {
        /*
            r6 = this;
            java.util.LinkedHashSet r0 = r6.d
            java.util.List r0 = kotlin.collections.CollectionsKt.toList(r0)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            com.oplus.aiunit.vision.seg$c r1 = new com.oplus.aiunit.vision.seg$c
            r1.<init>()
            java.util.List r0 = kotlin.collections.CollectionsKt.sortedWith(r0, r1)
            java.util.Iterator r0 = r0.iterator()
        L_0x0015:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x006d
            java.lang.Object r1 = r0.next()
            com.oplus.aiunit.vision.seg$a r1 = (com.oplus.aiunit.vision.seg.a) r1
            kotlin.jvm.functions.Function1<java.lang.Integer, android.view.View> r2 = r1.c
            android.view.MenuItem r3 = r1.f9876a
            int r3 = r3.getItemId()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r2 = r2.invoke(r3)
            android.view.View r2 = (android.view.View) r2
            r3 = 0
            if (r2 == 0) goto L_0x006a
            com.coui.appcompat.tooltips.COUIToolTips r4 = r6.c
            if (r4 != 0) goto L_0x0048
            com.coui.appcompat.tooltips.COUIToolTips r4 = new com.coui.appcompat.tooltips.COUIToolTips
            android.content.Context r5 = r6.f9875a
            r4.<init>(r5)
            r4.setDismissOnTouchOutside(r3)
            r6.c = r4
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
        L_0x0048:
            com.coui.appcompat.tooltips.COUIToolTips r4 = r6.c
            r5 = 1
            if (r4 == 0) goto L_0x0054
            boolean r4 = r4.isShowing()
            if (r4 != r5) goto L_0x0054
            r3 = r5
        L_0x0054:
            if (r3 == 0) goto L_0x005f
            com.oplus.aiunit.vision.seg$a r3 = r6.e
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r3 == 0) goto L_0x005f
            goto L_0x006b
        L_0x005f:
            r6.h()
            r6.e = r1
            com.oplus.gallery.photo_page.viewmodel.menucontrol.e$d r1 = r1.b
            r6.g(r2, r1)
            r3 = r5
        L_0x006a:
            r5 = r3
        L_0x006b:
            if (r5 == 0) goto L_0x0015
        L_0x006d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.seg.i():void");
    }
}
