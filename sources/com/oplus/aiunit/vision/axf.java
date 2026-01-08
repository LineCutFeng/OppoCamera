package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.Menu;
import android.view.View;
import android.widget.FrameLayout;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.ui.isolatedlayer.PhotoIsolationFragment;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoIsolationTopMenu.kt */
@SourceDebugExtension({"SMAP\nPhotoIsolationTopMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoIsolationTopMenu.kt\ncom/oplus/gallery/photo_page/ui/isolatedlayer/PhotoIsolationTopMenu\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,457:1\n262#2,2:458\n262#2,2:460\n260#2:462\n*S KotlinDebug\n*F\n+ 1 PhotoIsolationTopMenu.kt\ncom/oplus/gallery/photo_page/ui/isolatedlayer/PhotoIsolationTopMenu\n*L\n204#1:458,2\n208#1:460,2\n213#1:462\n*E\n"})
/* loaded from: classes9.dex */
public final class axf implements j1h {

    /* renamed from: a  reason: collision with root package name */
    public final PhotoIsolationFragment f2135a;
    public FrameLayout d;
    public pia b = null;
    public final ekm c = new ekm();
    public List<Integer> e = CollectionsKt.listOf(0);
    public oa1<COUIToolbar> f = d();
    public final AtomicBoolean g = new AtomicBoolean(false);

    /* compiled from: PhotoIsolationTopMenu.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ oa1<COUIToolbar> $toolbarAsyncObj;
        final /* synthetic */ axf this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(oa1<COUIToolbar> oa1, axf axf) {
            super(0);
            this.$toolbarAsyncObj = oa1;
            this.this$0 = axf;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[createMenuViewAsync] use asyncObj : " + this.$toolbarAsyncObj + " , resId :" + this.this$0.e;
        }
    }

    /* compiled from: PhotoIsolationTopMenu.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[invalidateMenu] wait, topMenuView not ready now.";
        }
    }

    public axf(PhotoIsolationFragment photoIsolationFragment) {
        Intrinsics.checkNotNullParameter(photoIsolationFragment, "fragment");
        this.f2135a = photoIsolationFragment;
    }

    @Override // com.oplus.aiunit.vision.j1h
    public final void a(pia pia) {
        this.b = pia;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0018  */
    @Override // com.oplus.aiunit.vision.j1h
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b() {
        /*
            r3 = this;
            android.widget.FrameLayout r0 = r3.e()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0015
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L_0x0010
            r0 = r1
            goto L_0x0011
        L_0x0010:
            r0 = r2
        L_0x0011:
            if (r0 != r1) goto L_0x0015
            r0 = r1
            goto L_0x0016
        L_0x0015:
            r0 = r2
        L_0x0016:
            if (r0 == 0) goto L_0x0030
            android.widget.FrameLayout r3 = r3.e()
            if (r3 == 0) goto L_0x0027
            float r3 = r3.getAlpha()
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            goto L_0x0028
        L_0x0027:
            r3 = 0
        L_0x0028:
            r0 = 0
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r3 != 0) goto L_0x0030
            goto L_0x0031
        L_0x0030:
            r1 = r2
        L_0x0031:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.axf.b():boolean");
    }

    @Override // com.oplus.aiunit.vision.j1h
    public final ekm c() {
        return this.c;
    }

    public final oa1<COUIToolbar> d() {
        Context context = this.f2135a.getContext();
        if (context == null && (context = zt4.f13129a) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        Intrinsics.checkNotNull(context);
        oa1<COUIToolbar> c = this.c.c(context, this.e);
        kg8.z("PhotoIsolationTopMenu", null, new a(c, this));
        return c;
    }

    public final FrameLayout e() {
        FrameLayout frameLayout;
        if (this.d == null) {
            View view = this.f2135a.getView();
            if (view != null) {
                frameLayout = (FrameLayout) view.findViewById(R$id.tool_bar_container);
            } else {
                frameLayout = null;
            }
            this.d = frameLayout;
        }
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.j1h
    public final void hide() {
        FrameLayout e = e();
        if (e != null) {
            e.setVisibility(8);
        }
    }

    @Override // com.oplus.aiunit.vision.j1h
    public final void invalidateMenu() {
        Unit unit;
        COUIToolbar cOUIToolbar;
        pia pia = this.b;
        if (pia != null) {
            List<Integer> h = pia.h();
            if (!Intrinsics.areEqual(h, this.e)) {
                this.e = h;
                pia pia2 = this.b;
                if (!(pia2 == null || (cOUIToolbar = this.f.e) == null)) {
                    pia2.a(cOUIToolbar);
                    Menu menu = cOUIToolbar.getMenu();
                    if (menu != null) {
                        menu.clear();
                        pia pia3 = this.b;
                        if (pia3 != null) {
                            pia3.f();
                        }
                    }
                }
                this.f = d();
                this.g.compareAndSet(true, false);
            }
            COUIToolbar cOUIToolbar2 = this.f.e;
            if (cOUIToolbar2 != null) {
                pia.d(cOUIToolbar2);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.i("PhotoIsolationTopMenu", b.INSTANCE, 2);
            }
        }
        List<Integer> list = this.e;
        if (this.g.compareAndSet(false, true)) {
            this.f.b(new bxf(this, list));
        }
    }

    @Override // com.oplus.aiunit.vision.j1h
    public final void show() {
        FrameLayout e = e();
        if (e != null) {
            e.setVisibility(0);
        }
    }
}
