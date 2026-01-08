package com.oplus.gallery.photo_page.ui.isolatedlayer;

import android.os.Bundle;
import androidx.core.view.WindowInsetsCompat;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.axf;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.cxf;
import com.oplus.aiunit.vision.dia;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.pia;
import com.oplus.aiunit.vision.ywf;
import com.oplus.aiunit.vision.zwf;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoIsolationFragment.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/isolatedlayer/PhotoIsolationFragment;", "Lcom/oplus/gallery/basebiz/uikit/fragment/TemplateFragment;", "<init>", "()V", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoIsolationFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoIsolationFragment.kt\ncom/oplus/gallery/photo_page/ui/isolatedlayer/PhotoIsolationFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,121:1\n1#2:122\n*E\n"})
/* loaded from: classes9.dex */
public abstract class PhotoIsolationFragment extends TemplateFragment {
    public final axf d0 = new axf(this);
    public final zwf e0 = new zwf(this);
    public final Lazy f0 = LazyKt.lazy(b.INSTANCE);
    public final Lazy g0 = LazyKt.lazy(a.INSTANCE);

    /* compiled from: PhotoIsolationFragment.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_fold", false, 6));
        }
    }

    /* compiled from: PhotoIsolationFragment.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_tablet", false, 6));
        }
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.aiunit.vision.obe
    public void Y0(WindowInsetsCompat windowInsetsCompat) {
        dia dia;
        pia pia;
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        axf axf = this.d0;
        axf.getClass();
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        kg8.c("PhotoIsolationTopMenu", 3, new cxf(windowInsetsCompat));
        COUIToolbar cOUIToolbar = axf.f.e;
        if (!(cOUIToolbar == null || (pia = axf.b) == null)) {
            pia.a(cOUIToolbar);
        }
        zwf zwf = this.e0;
        zwf.getClass();
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        kg8.c("PhotoIsolationBottomMenu", 3, new ywf(windowInsetsCompat));
        BottomNavigationView bottomNavigationView = zwf.c().e;
        if (bottomNavigationView != null && (dia = zwf.b) != null) {
            dia.b(bottomNavigationView);
        }
    }

    public final boolean isLandscape() {
        if (k().e.f14056a.intValue() >= 2) {
            return true;
        }
        return false;
    }

    public final boolean o1() {
        return k().i.f14056a.booleanValue();
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        axf axf = this.d0;
        pia pia = axf.b;
        if (pia != null) {
            pia.g();
        }
        axf.f.a();
        zwf zwf = this.e0;
        dia dia = zwf.b;
        if (dia != null) {
            dia.a();
        }
        BottomNavigationView bottomNavigationView = zwf.c().e;
        if (bottomNavigationView != null) {
            bottomNavigationView.setOnNavigationItemSelectedListener(null);
        }
        zwf.c().a();
    }
}
