package com.oplus.gallery.mappage;

import android.content.Context;
import android.content.res.Resources;
import android.location.LocationManager;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.oplus.aiunit.vision.a9c;
import com.oplus.aiunit.vision.al2;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.bt7;
import com.oplus.aiunit.vision.eda;
import com.oplus.aiunit.vision.f9c;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.g7c;
import com.oplus.aiunit.vision.gda;
import com.oplus.aiunit.vision.h7a;
import com.oplus.aiunit.vision.hda;
import com.oplus.aiunit.vision.ij8;
import com.oplus.aiunit.vision.jda;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.n58;
import com.oplus.aiunit.vision.nj1;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.taa;
import com.oplus.aiunit.vision.ts7;
import com.oplus.aiunit.vision.u4c;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.y8c;
import com.oplus.aiunit.vision.z8c;
import com.oplus.aiunit.vision.zln;
import com.oplus.aiunit.vision.zt4;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.albumsetpage.maptravel.ui.MapTravelTabFragment;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.foundation.ui.systembar.SystemBarController;
import com.oplus.gallery.framework.abilities.map.IMapAbility;
import com.oplus.gallery.framework.abilities.map.LatLng;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.mappage.GpsDialogFragment;
import com.oplus.gallery.mappage.MapViewFragment;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: MapViewFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/mappage/MapViewFragment;", "Lcom/oplus/gallery/basebiz/uikit/fragment/TemplateFragment;", "Lcom/oplus/aiunit/vision/taa;", "Lcom/oplus/aiunit/vision/eda;", "Lcom/oplus/aiunit/vision/hda;", "Lcom/oplus/aiunit/vision/gda;", "<init>", "()V", "mappage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMapViewFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapViewFragment.kt\ncom/oplus/gallery/mappage/MapViewFragment\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,727:1\n29#2:728\n81#3:729\n1#4:730\n*S KotlinDebug\n*F\n+ 1 MapViewFragment.kt\ncom/oplus/gallery/mappage/MapViewFragment\n*L\n210#1:728\n210#1:729\n*E\n"})
/* loaded from: classes9.dex */
public final class MapViewFragment extends TemplateFragment implements taa, eda, hda, gda {
    public static final /* synthetic */ int I0 = 0;
    public ImageView D0;
    public ImageView E0;
    public FrameLayout F0;
    public Bundle G0;
    public int d0;
    public String e0;
    public g7c f0;
    public IMapAbility g0;
    public boolean i0;
    public boolean j0;
    public boolean l0;
    public boolean m0;
    public fue o0;
    public String p0;
    public Float q0;
    public ViewStub r0;
    public COUIButton s0;
    public IMapAbility.h u0;
    public final ActivityResultLauncher<String[]> x0;
    public final Lazy h0 = LazyKt.lazy(new m(this));
    public final Lazy k0 = LazyKt.lazy(new k(this));
    public final Lazy n0 = LazyKt.lazy(i.INSTANCE);
    public int t0 = -1;
    public final n v0 = new n(this);
    public String w0 = "";
    public final Lazy y0 = LazyKt.lazy(g.INSTANCE);
    public final j z0 = new j();
    public final Lazy A0 = LazyKt.lazy(new r(this));
    public final Lazy B0 = LazyKt.lazy(new b(this));
    public final Lazy C0 = LazyKt.lazy(new a(this));
    public final Lazy H0 = LazyKt.lazy(new q(this));

    /* compiled from: MapViewFragment.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<MapToolbar> {
        final /* synthetic */ MapViewFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(MapViewFragment mapViewFragment) {
            super(0);
            this.this$0 = mapViewFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final MapToolbar invoke() {
            View view = this.this$0.getView();
            if (view != null) {
                return (MapToolbar) view.findViewById(R$id.map_toolbar);
            }
            return null;
        }
    }

    /* compiled from: MapViewFragment.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<ImageView> {
        final /* synthetic */ MapViewFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(MapViewFragment mapViewFragment) {
            super(0);
            this.this$0 = mapViewFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            View view = this.this$0.getView();
            if (view != null) {
                return (ImageView) view.findViewById(R$id.bottom_Translucent_View);
            }
            return null;
        }
    }

    /* compiled from: MapViewFragment.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "doViewCreated, wait for onMapSetup";
        }
    }

    /* compiled from: MapViewFragment.kt */
    /* loaded from: classes9.dex */
    public static final class d extends n58 {
        public final /* synthetic */ MapViewFragment b;

        /* compiled from: MapViewFragment.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ MapViewFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(MapViewFragment mapViewFragment) {
                super(0);
                this.this$0 = mapViewFragment;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onUpdate, nearByShowButton is null, save marginBottom:" + this.this$0.t0;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(MapViewFragment mapViewFragment) {
            super(mapViewFragment);
            this.b = mapViewFragment;
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void a() {
            kg8.b("MapViewFragment", 3, "onInit windowInsets");
            MapViewFragment mapViewFragment = this.b;
            mapViewFragment.O1(true);
            if (mapViewFragment.isResumed() && mapViewFragment.getContext() != null) {
                mapViewFragment.N1(0);
            }
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void b(WindowInsetsCompat windowInsetsCompat, boolean z) {
            boolean z2;
            Float f;
            Resources resources;
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
            kg8.b("MapViewFragment", 3, "onUpdate windowInsets " + windowInsetsCompat + ", isForeground " + z);
            MapViewFragment mapViewFragment = this.b;
            mapViewFragment.y(0);
            SystemBarController.Impl impl = mapViewFragment.d.f14017a.b;
            SystemBarController systemBarController = SystemBarController.this;
            qol.a(impl, systemBarController.f14020a, "setStatusBarColor");
            Window window = systemBarController.f14020a;
            if (window != null) {
                window.setStatusBarColor(0);
                window.setStatusBarContrastEnforced(false);
            }
            if (z) {
                mapViewFragment.q(mapViewFragment.h3());
            }
            if (mapViewFragment.isResumed() && mapViewFragment.getContext() != null) {
                mapViewFragment.N1(0);
            }
            Insets d = qol.d(windowInsetsCompat, true);
            if (mapViewFragment.getParentFragment() == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                mapViewFragment.I0(d.left, 0, d.right, 0);
            }
            Context context = mapViewFragment.getContext();
            Unit unit = null;
            if (context == null || (resources = context.getResources()) == null) {
                f = null;
            } else {
                f = Float.valueOf(resources.getDimension(R$dimen.show_nearby_buttom_margin_buttom));
            }
            if (f != null) {
                float floatValue = ((float) d.bottom) + f.floatValue();
                StringBuilder sb = new StringBuilder("onUpdate marginBottom ");
                sb.append(floatValue);
                sb.append(", navigationBar.bottom: ");
                ij8.b(sb, d.bottom, "MapViewFragment", 3);
                COUIButton cOUIButton = mapViewFragment.s0;
                if (cOUIButton != null) {
                    zln.p(cOUIButton, 0, 0, 0, (int) floatValue, 7);
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    mapViewFragment.t0 = (int) floatValue;
                    kg8.c("MapViewFragment", 3, new a(mapViewFragment));
                }
            }
            int e = qol.e(windowInsetsCompat, true);
            Lazy lazy = mapViewFragment.C0;
            MapToolbar mapToolbar = (MapToolbar) lazy.getValue();
            if (mapToolbar != null) {
                zln.p(mapToolbar, 0, e, 0, 0, 13);
            }
            StringBuilder a2 = be8.a("onUpdate statusBarHeight ", e, ", appBarLayout ");
            a2.append((MapToolbar) lazy.getValue());
            kg8.b("MapViewFragment", 3, a2.toString());
        }
    }

    /* compiled from: MapViewFragment.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return " doViewCreated from map travel fragment, bundle from arguments";
        }
    }

    /* compiled from: MapViewFragment.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return " doViewCreated from map activity, bundle from arguments";
        }
    }

    /* compiled from: MapViewFragment.kt */
    @SourceDebugExtension({"SMAP\nMapViewFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapViewFragment.kt\ncom/oplus/gallery/mappage/MapViewFragment$isDomestic$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,727:1\n29#2:728\n81#3:729\n*S KotlinDebug\n*F\n+ 1 MapViewFragment.kt\ncom/oplus/gallery/mappage/MapViewFragment$isDomestic$2\n*L\n157#1:728\n157#1:729\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<Boolean> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Throwable] */
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Context context = zt4.f13129a;
            th = 0;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = th;
            }
            Context applicationContext = context.getApplicationContext();
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : th;
            h7a h7a = (h7a) (galleryApplication != null ? galleryApplication.a(h7a.class) : th);
            boolean z = false;
            if (h7a != null) {
                try {
                    Boolean l6 = h7a.l6("is_region_cn", false);
                    if (l6 != null) {
                        z = l6.booleanValue();
                    }
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            } else {
                kg8.l("MapViewFragment", 3, "getBoolean configAbility is null, configId:is_region_cn", th);
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: MapViewFragment.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<Unit> {
        final /* synthetic */ MapViewFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(MapViewFragment mapViewFragment) {
            super(0);
            this.this$0 = mapViewFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.m0 = true;
        }
    }

    /* compiled from: MapViewFragment.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<Boolean> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_region_cn", false, 6));
        }
    }

    /* compiled from: MapViewFragment.kt */
    /* loaded from: classes9.dex */
    public static final class j implements IMapAbility.d {
        @Override // com.oplus.gallery.framework.abilities.map.IMapAbility.d
        public final void b(int i, String str, LatLng latLng) {
            int i2;
            Intrinsics.checkNotNullParameter(str, "extra");
            kg8.b("MapViewFragment", 3, "onLocationResult resultCode: " + i + ", extra " + str);
            if (i == 4) {
                if (Intrinsics.areEqual(str, "network unavailable")) {
                    i2 = R$string.mappage_locate_error_type_network;
                } else {
                    i2 = R$string.mappage_locate_error_type_unknown;
                }
                kim.g(i2);
            }
        }
    }

    /* compiled from: MapViewFragment.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<LocationManager> {
        final /* synthetic */ MapViewFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(MapViewFragment mapViewFragment) {
            super(0);
            this.this$0 = mapViewFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final LocationManager invoke() {
            Context context = this.this$0.getContext();
            Object systemService = context != null ? context.getSystemService("location") : null;
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.location.LocationManager");
            return (LocationManager) systemService;
        }
    }

    /* compiled from: MapViewFragment.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<Unit> {
        final /* synthetic */ MapViewFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(MapViewFragment mapViewFragment) {
            super(0);
            this.this$0 = mapViewFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.m0 = true;
        }
    }

    /* compiled from: MapViewFragment.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<BaseActivity> {
        final /* synthetic */ MapViewFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(MapViewFragment mapViewFragment) {
            super(0);
            this.this$0 = mapViewFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final BaseActivity invoke() {
            FragmentActivity requireActivity = this.this$0.requireActivity();
            Intrinsics.checkNotNull(requireActivity, "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.activity.BaseActivity");
            return (BaseActivity) requireActivity;
        }
    }

    /* compiled from: MapViewFragment.kt */
    /* loaded from: classes9.dex */
    public static final class n implements IMapAbility.l {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ MapViewFragment f14260a;

        public n(MapViewFragment mapViewFragment) {
            this.f14260a = mapViewFragment;
        }

        @Override // com.oplus.gallery.framework.abilities.map.IMapAbility.l
        public final void a(boolean z) {
            int i;
            u4c.a("nearByModeChange nearByModeChange ", z, "MapViewFragment", 3);
            COUIButton cOUIButton = this.f14260a.s0;
            if (cOUIButton != null) {
                if (z) {
                    i = R$string.show_nearby_photo;
                } else {
                    i = R$string.hide_nearby_photo;
                }
                cOUIButton.setText(i);
            }
        }
    }

    /* compiled from: MapViewFragment.kt */
    /* loaded from: classes9.dex */
    public static final class o extends Lambda implements Function0<String> {
        public static final o INSTANCE = new o();

        public o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onMapSetup, start to initDataAndSetupMapView";
        }
    }

    /* compiled from: MapViewFragment.kt */
    /* loaded from: classes9.dex */
    public static final class p extends Lambda implements Function0<String> {
        public static final p INSTANCE = new p();

        public p() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onMapSetup, contentView is null, do nothing";
        }
    }

    /* compiled from: MapViewFragment.kt */
    /* loaded from: classes9.dex */
    public static final class q extends Lambda implements Function0<jda> {
        final /* synthetic */ MapViewFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(MapViewFragment mapViewFragment) {
            super(0);
            this.this$0 = mapViewFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final jda invoke() {
            Fragment parentFragment = this.this$0.getParentFragment();
            if (parentFragment instanceof jda) {
                return (jda) parentFragment;
            }
            return null;
        }
    }

    /* compiled from: MapViewFragment.kt */
    /* loaded from: classes9.dex */
    public static final class r extends Lambda implements Function0<ImageView> {
        final /* synthetic */ MapViewFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(MapViewFragment mapViewFragment) {
            super(0);
            this.this$0 = mapViewFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            View view = this.this$0.getView();
            if (view != null) {
                return (ImageView) view.findViewById(R$id.top_Translucent_View);
            }
            return null;
        }
    }

    public MapViewFragment() {
        ActivityResultLauncher<String[]> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.RequestMultiplePermissions(), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.x8c
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                Map map = (Map) obj;
                int i2 = MapViewFragment.I0;
                MapViewFragment mapViewFragment = MapViewFragment.this;
                Intrinsics.checkNotNullParameter(mapViewFragment, "this$0");
                Object obj2 = map.get("android.permission.ACCESS_FINE_LOCATION");
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.areEqual(obj2, bool)) {
                    mapViewFragment.C3();
                } else if (Intrinsics.areEqual(map.get("android.permission.ACCESS_COARSE_LOCATION"), bool)) {
                    mapViewFragment.C3();
                } else {
                    kg8.b("MapViewFragment", 3, "registerForActivityResult:denied all access");
                    MapViewFragment.l lVar = new MapViewFragment.l(mapViewFragment);
                    Intrinsics.checkNotNullParameter(lVar, Constants.METHOD_CALLBACK);
                    Intrinsics.checkNotNullParameter(mapViewFragment, "fragment");
                    FragmentActivity activity = mapViewFragment.getActivity();
                    if (activity != null && mapViewFragment.isAdded() && !activity.isFinishing()) {
                        GpsDialogFragment gpsDialogFragment = new GpsDialogFragment();
                        gpsDialogFragment.d = true;
                        gpsDialogFragment.e = lVar;
                        gpsDialogFragment.show(mapViewFragment.getParentFragmentManager(), "GpsDialogFragment");
                    }
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.x0 = registerForActivityResult;
    }

    public final void B3(Bundle bundle) {
        boolean z;
        Bundle bundle2;
        if (getParentFragment() == null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            kg8.c("MapViewFragment", 3, e.INSTANCE);
            bundle2 = getArguments();
        } else {
            kg8.c("MapViewFragment", 3, f.INSTANCE);
            bundle2 = ((BaseActivity) this.h0.getValue()).getIntent().getExtras();
        }
        if (bundle2 != null) {
            this.e0 = bundle2.getString("media-path");
            this.i0 = bundle2.getBoolean("from_image_detail", false);
            this.j0 = bundle2.getBoolean("from_time_line", false);
            this.p0 = bundle2.getString("image_detail_item_path", null);
            this.q0 = Float.valueOf(bundle2.getFloat("map_default_zoom"));
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new y8c(this, bundle, null), 2, null);
            StringBuilder sb = new StringBuilder("initData mediaSetPath ");
            sb.append(this.e0);
            sb.append(", mMediaAlbumMap ");
            sb.append(this.f0);
            sb.append(", lauchFromImageDetail ");
            al2.b(sb, this.i0, "MapViewFragment", 3);
        }
    }

    public final void C3() {
        StringBuilder sb = new StringBuilder("isGpsEnabled ");
        Lazy lazy = this.k0;
        sb.append(((LocationManager) lazy.getValue()).isLocationEnabled());
        kg8.b("MapViewFragment", 3, sb.toString());
        if (((LocationManager) lazy.getValue()).isLocationEnabled()) {
            IMapAbility iMapAbility = this.g0;
            if (iMapAbility != null) {
                IMapAbility.c.a(iMapAbility, this.w0, false, this.z0, 2);
                return;
            }
            return;
        }
        h hVar = new h(this);
        Intrinsics.checkNotNullParameter(hVar, Constants.METHOD_CALLBACK);
        Intrinsics.checkNotNullParameter(this, "fragment");
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded() && !activity.isFinishing()) {
            GpsDialogFragment gpsDialogFragment = new GpsDialogFragment();
            gpsDialogFragment.d = false;
            gpsDialogFragment.e = hVar;
            gpsDialogFragment.show(getParentFragmentManager(), "GpsDialogFragment");
        }
    }

    @Override // com.oplus.aiunit.vision.hda
    public final void F(IMapAbility.h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "listener");
        this.u0 = null;
    }

    @Override // com.oplus.aiunit.vision.hda
    public final void G0(IMapAbility.h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "listener");
        this.u0 = hVar;
    }

    @Override // com.oplus.aiunit.vision.taa
    public final boolean I1() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.hda
    public final void J0(MapTravelTabFragment.a aVar) {
        IMapAbility iMapAbility = this.g0;
        if (iMapAbility != null) {
            iMapAbility.W1(this.w0, aVar);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        kg8.b("MapViewFragment", 3, "doViewCreated " + view + " savedInstanceState " + bundle);
        super.W1(view, bundle);
        this.r0 = (ViewStub) view.findViewById(R$id.mode_switch_stub);
        this.D0 = (ImageView) view.findViewById(R$id.backIcon);
        this.E0 = (ImageView) view.findViewById(R$id.locationIcon);
        this.F0 = (FrameLayout) view.findViewById(R$id.mapContainer);
        ImageView imageView = this.D0;
        if (imageView != null) {
            imageView.setOnClickListener(new ts7(new z8c(this), 3));
            bt7.a(null, imageView, new COUIPressFeedbackHelper(imageView, 2));
        }
        ImageView imageView2 = this.E0;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new ts7(new a9c(this), 3));
            bt7.a(null, imageView2, new COUIPressFeedbackHelper(imageView2, 2));
        }
        if (getParentFragment() == null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            B3(bundle);
        } else {
            this.G0 = bundle;
            kg8.c("MapViewFragment", 3, c.INSTANCE);
        }
        kg8.b("MapViewFragment", 3, "setTopTranslucentViewBlure");
        ImageView imageView3 = (ImageView) this.A0.getValue();
        if (imageView3 != null) {
            Intrinsics.checkNotNullParameter(imageView3, "<this>");
            if (nj1.c()) {
                Intrinsics.checkNotNullParameter(imageView3, "targetView");
                if (nj1.c()) {
                    nj1.f(imageView3, 15.0f, 0.0f);
                }
            } else {
                Intrinsics.checkNotNullParameter(imageView3, "<this>");
                nj1.a(imageView3);
            }
            imageView3.requestLayout();
        }
        kg8.b("MapViewFragment", 3, "initBottomTranslucentView");
        ImageView imageView4 = (ImageView) this.B0.getValue();
        if (imageView4 != null) {
            imageView4.setVisibility(0);
        }
        StringBuilder sb = new StringBuilder("checkPageImmersiveState mainTabController ");
        Lazy lazy = this.H0;
        sb.append((jda) lazy.getValue());
        kg8.b("MapViewFragment", 3, sb.toString());
        jda jda = (jda) lazy.getValue();
        if (jda != null) {
            jda.g(0, false, true);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.map_fragment_mapview_layout;
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController.a
    public final n58 i() {
        return new d(this);
    }

    @Override // com.oplus.aiunit.vision.eda
    public final void k0() {
        kg8.e("MapViewFragment", "onMapAgreeStateChanged true", null);
        if (this.v != null) {
            B3(null);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        GalleryApplication galleryApplication;
        kg8.b("MapViewFragment", 3, "onCreate " + bundle);
        super.onCreate(bundle);
        Context context = getContext();
        IMapAbility iMapAbility = null;
        AutoCloseable autoCloseable = null;
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = null;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(IMapAbility.class);
            }
            iMapAbility = (IMapAbility) autoCloseable;
        }
        this.g0 = iMapAbility;
        if (iMapAbility != null) {
            iMapAbility.u4((BaseActivity) this.h0.getValue());
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        kg8.b("MapViewFragment", 3, "onDestroy");
        super.onDestroy();
        IMapAbility iMapAbility = this.g0;
        if (iMapAbility != null) {
            iMapAbility.o1(this.w0);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        View view;
        super.onResume();
        kg8.b("MapViewFragment", 3, "onResume");
        View view2 = getView();
        if (view2 != null) {
            view = view2.findViewById(R$id.divider);
        } else {
            view = null;
        }
        if (view != null) {
            view.setVisibility(8);
        }
        if (this.m0) {
            this.m0 = false;
            kg8.b("MapViewFragment", 3, "onResume check location permissions again");
            this.x0.launch(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"});
        }
        Context context = getContext();
        if (context != null) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new f9c(this, context, null), 2, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        IMapAbility.g gVar;
        float f2;
        float f3;
        Intrinsics.checkNotNullParameter(bundle, "outState");
        super.onSaveInstanceState(bundle);
        IMapAbility iMapAbility = this.g0;
        if (iMapAbility != null) {
            gVar = iMapAbility.q5(this.w0);
        } else {
            gVar = null;
        }
        if (gVar != null) {
            StringBuilder sb = new StringBuilder("onSaveInstanceState rotate:");
            Float f4 = gVar.f14164a;
            sb.append(f4);
            sb.append(", centerTarget:");
            LatLng latLng = gVar.b;
            sb.append(latLng);
            sb.append(", zoom:");
            Float f5 = gVar.c;
            sb.append(f5);
            sb.append(", overlook:");
            Float f6 = gVar.d;
            sb.append(f6);
            kg8.b("MapViewFragment", 3, sb.toString());
            float f7 = 0.0f;
            if (f4 != null) {
                f2 = f4.floatValue();
            } else {
                f2 = 0.0f;
            }
            bundle.putFloat("map_state_config_rotate", f2);
            bundle.putParcelable("map_state_config_center_target", latLng);
            if (f5 != null) {
                f3 = f5.floatValue();
            } else {
                f3 = 10.0f;
            }
            bundle.putFloat("map_state_config_zoom", f3);
            if (f6 != null) {
                f7 = f6.floatValue();
            }
            bundle.putFloat("map_state_config_overlook", f7);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        kg8.b("MapViewFragment", 3, "onStart");
        IMapAbility iMapAbility = this.g0;
        if (iMapAbility != null) {
            iMapAbility.l1(this.w0);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        kg8.b("MapViewFragment", 3, "onStop");
        super.onStop();
        IMapAbility iMapAbility = this.g0;
        if (iMapAbility != null) {
            iMapAbility.h3(this.w0);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean q2() {
        kg8.b("MapViewFragment", 3, "onBackPressed " + this);
        return true;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.aiunit.vision.taa
    public final boolean u() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.gda
    public final void y0() {
        Unit unit;
        kg8.c("MapViewFragment", 3, o.INSTANCE);
        if (this.v != null) {
            B3(this.G0);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.H("MapViewFragment", 3, p.INSTANCE);
        }
    }
}
