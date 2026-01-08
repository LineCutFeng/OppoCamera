package com.oplus.aiunit.vision;

import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.coloros.gallery3d.app.sidepane.SidePaneAccessor;
import com.coloros.gallery3d.app.sidepane.SidePaneEventType;
import com.coloros.gallery3d.app.sidepane.ui.SidePaneFragment;
import com.coloros.gallery3d.app.sidepane.ui.SidePaneLayout;
import com.coloros.gallery3d.app.tab.TabFragment;
import com.oplus.aiunit.vision.uaa;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.basebiz.uikit.fragment.base.StackEntry;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SidePaneController.kt */
/* loaded from: classes5.dex */
public final class klk implements jma, pla {

    /* renamed from: a  reason: collision with root package name */
    public final SidePaneLayout f6373a;
    public final ImageView b;
    public final BaseActivity c;
    public final fma d;
    public TabFragment e;
    public SidePaneFragment f;
    public BaseFragment g;
    public int h = -1;
    public int i = -1;

    /* compiled from: SidePaneController.kt */
    /* loaded from: classes5.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f6374a;

        static {
            int[] iArr = new int[SidePaneEventType.values().length];
            try {
                iArr[SidePaneEventType.HEADER_CLICK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SidePaneEventType.ITEM_CLICK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SidePaneEventType.EXIT_EDIT_MODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f6374a = iArr;
        }
    }

    /* compiled from: SidePaneController.kt */
    /* loaded from: classes5.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.TRUE;
        }
    }

    /* compiled from: SidePaneController.kt */
    /* loaded from: classes5.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        final /* synthetic */ klk this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(klk klk) {
            super(0);
            this.this$0 = klk;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(!hma.k(this.this$0.d));
        }
    }

    public klk(SidePaneLayout sidePaneLayout, ImageView imageView, BaseActivity baseActivity, SidePaneAccessor sidePaneAccessor) {
        Intrinsics.checkNotNullParameter(sidePaneLayout, "sidePaneLayout");
        Intrinsics.checkNotNullParameter(imageView, "ivExpand");
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        Intrinsics.checkNotNullParameter(sidePaneAccessor, "sidePaneAccessor");
        this.f6373a = sidePaneLayout;
        this.b = imageView;
        this.c = baseActivity;
        this.d = sidePaneAccessor;
    }

    @Override // com.oplus.aiunit.vision.pla
    public final int a() {
        SidePaneFragment sidePaneFragment = this.f;
        if (sidePaneFragment != null) {
            return sidePaneFragment.U0;
        }
        return 0;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0016  */
    /* JADX WARNING: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.pla
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(int r4) {
        /*
            r3 = this;
            r0 = 1
            if (r4 == 0) goto L_0x0011
            if (r4 == r0) goto L_0x000f
            r4 = 0
            java.lang.String r1 = "SidePaneController"
            java.lang.String r2 = "setSelectedPosition, pos unknown"
            com.oplus.aiunit.vision.kg8.e(r1, r2, r4)
            goto L_0x0011
        L_0x000f:
            r4 = -2
            goto L_0x0012
        L_0x0011:
            r4 = -1
        L_0x0012:
            com.coloros.gallery3d.app.sidepane.ui.SidePaneFragment r3 = r3.f
            if (r3 == 0) goto L_0x001b
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = com.oplus.gallery.business_lib.ui.fragment.BaseListFragment.B0
            r3.t4(r4, r0)
        L_0x001b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.klk.b(int):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:76:0x010c, code lost:
        if (r1 != false) goto L_0x0110;
     */
    @Override // com.oplus.aiunit.vision.jma
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(com.coloros.gallery3d.app.sidepane.SidePaneEventType r10, android.os.Bundle r11) {
        /*
        // Method dump skipped, instructions count: 325
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.klk.c(com.coloros.gallery3d.app.sidepane.SidePaneEventType, android.os.Bundle):void");
    }

    public final void d(String str, boolean z) {
        View view;
        BaseActivity baseActivity = this.c;
        int j = baseActivity.j();
        for (int i = 0; i < j; i++) {
            StackEntry c2 = baseActivity.c(i);
            if (c2 == null || Intrinsics.areEqual(c2.getTag(), str)) {
                break;
            }
            FragmentManager supportFragmentManager = baseActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            BaseFragment fragment = c2.getFragment(supportFragmentManager);
            if (!(fragment == null || (view = fragment.getView()) == null)) {
                view.clearAnimation();
            }
            FragmentManager supportFragmentManager2 = baseActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
            BaseFragment fragment2 = c2.getFragment(supportFragmentManager2);
            if (fragment2 != null) {
                fragment2.y2(llk.INSTANCE);
            }
        }
        if (str != null) {
            uaa.a.b(this.c, str, 0, false, z, 4);
        }
    }

    public final Fragment e() {
        return this.c.getSupportFragmentManager().findFragmentById(2131427770);
    }

    /* JADX WARNING: Removed duplicated region for block: B:38:0x00c7  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00cc  */
    /* JADX WARNING: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f(com.oplus.gallery.basebiz.uikit.AlbumViewData r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            com.oplus.gallery.basebiz.uikit.fragment.BaseFragment r2 = r0.g
            boolean r3 = r2 instanceof com.oplus.aiunit.vision.saa
            r4 = 0
            if (r3 == 0) goto L_0x000e
            com.oplus.aiunit.vision.saa r2 = (com.oplus.aiunit.vision.saa) r2
            goto L_0x000f
        L_0x000e:
            r2 = r4
        L_0x000f:
            if (r2 == 0) goto L_0x0014
            r2.z0()
        L_0x0014:
            com.oplus.gallery.basebiz.uikit.fragment.BaseFragment r2 = r0.g
            boolean r2 = r2 instanceof com.coloros.gallery3d.app.sidepane.ui.SidePaneAlbumContainerFragment
            if (r2 != 0) goto L_0x0028
            com.coloros.gallery3d.app.tab.TabFragment r2 = r0.e
            if (r2 == 0) goto L_0x0023
            java.lang.String r2 = r2.getTag()
            goto L_0x0024
        L_0x0023:
            r2 = r4
        L_0x0024:
            r3 = 0
            r0.d(r2, r3)
        L_0x0028:
            com.oplus.gallery.basebiz.uikit.fragment.BaseFragment r2 = r0.g
            boolean r3 = r2 instanceof com.coloros.gallery3d.app.sidepane.ui.SidePaneAlbumContainerFragment
            if (r3 == 0) goto L_0x0031
            com.coloros.gallery3d.app.sidepane.ui.SidePaneAlbumContainerFragment r2 = (com.coloros.gallery3d.app.sidepane.ui.SidePaneAlbumContainerFragment) r2
            goto L_0x0032
        L_0x0031:
            r2 = r4
        L_0x0032:
            java.lang.String r3 = "SidePaneController"
            if (r2 == 0) goto L_0x0072
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "startAlbumFragment: start Album directly if current isResumed="
            r5.<init>(r6)
            boolean r6 = r2.isResumed()
            r5.append(r6)
            r6 = 32
            r5.append(r6)
            r5.append(r1)
            java.lang.String r5 = r5.toString()
            com.oplus.aiunit.vision.kg8.e(r3, r5, r4)
            boolean r5 = r2.isResumed()
            if (r5 != 0) goto L_0x0068
            com.oplus.gallery.basebiz.uikit.fragment.BaseFragment r5 = r0.g
            if (r5 == 0) goto L_0x0063
            java.lang.String r5 = r5.getTag()
            goto L_0x0064
        L_0x0063:
            r5 = r4
        L_0x0064:
            r6 = 1
            r0.d(r5, r6)
        L_0x0068:
            java.lang.Object r5 = r2.getHost()
            if (r5 == 0) goto L_0x0072
            r2.B3(r1)
            goto L_0x00c1
        L_0x0072:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r5 = "startAlbumFragment: start Album indirectly "
            r2.<init>(r5)
            r2.append(r1)
            java.lang.String r2 = r2.toString()
            com.oplus.aiunit.vision.kg8.e(r3, r2, r4)
            com.oplus.gallery.basebiz.uikit.activity.BaseActivity r2 = r0.c
            androidx.fragment.app.FragmentManager r5 = r2.getSupportFragmentManager()
            com.oplus.aiunit.vision.pkh r8 = new com.oplus.aiunit.vision.pkh
            java.lang.String r2 = "router://main/side_pane_album_container_fragment"
            r8.<init>(r2)
            com.oplus.gallery.basebiz.uikit.activity.BaseActivity r12 = r0.c
            int[] r14 = com.oplus.gallery.basebiz.uikit.fragment.BaseFragment.B
            android.os.Bundle r11 = new android.os.Bundle
            r11.<init>()
            java.lang.String r2 = "viewData"
            r11.putParcelable(r2, r1)
            java.lang.String r1 = "from_page"
            r2 = 4
            r11.putInt(r1, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            r6 = 0
            r7 = 2131427770(0x7f0b01ba, float:1.8477166E38)
            r9 = 0
            r10 = 0
            r13 = 1
            r15 = 0
            r16 = 537(0x219, float:7.52E-43)
            androidx.fragment.app.Fragment r1 = com.oplus.aiunit.vision.i58.e(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            boolean r2 = r1 instanceof com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
            if (r2 == 0) goto L_0x00be
            com.oplus.gallery.basebiz.uikit.fragment.BaseFragment r1 = (com.oplus.gallery.basebiz.uikit.fragment.BaseFragment) r1
            goto L_0x00bf
        L_0x00be:
            r1 = r4
        L_0x00bf:
            r0.g = r1
        L_0x00c1:
            com.oplus.gallery.basebiz.uikit.fragment.BaseFragment r0 = r0.g
            boolean r1 = r0 instanceof com.oplus.aiunit.vision.saa
            if (r1 == 0) goto L_0x00ca
            r4 = r0
            com.oplus.aiunit.vision.saa r4 = (com.oplus.aiunit.vision.saa) r4
        L_0x00ca:
            if (r4 == 0) goto L_0x00cf
            r4.S()
        L_0x00cf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.klk.f(com.oplus.gallery.basebiz.uikit.AlbumViewData):void");
    }
}
