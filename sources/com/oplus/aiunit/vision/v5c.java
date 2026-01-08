package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.view.ViewGroup;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.map.MapView;
import com.baidu.mapapi.map.TextureMapView;
import com.heytap.nearx.cloudconfig.AreaHostServiceKt;
import com.oplus.aiunit.vision.e6c;
import com.oplus.aiunit.vision.fx8;
import com.oplus.aiunit.vision.r7c;
import com.oplus.aiunit.vision.y11;
import com.oplus.appability.impl.AppAbilityBrokerImpl;
import com.oplus.channel.client.data.Action;
import com.oplus.dmp.sdk.search.SearchProtocol;
import com.oplus.gallery.albumsetpage.maptravel.ui.MapTravelTabFragment;
import com.oplus.gallery.framework.abilities.download.IDownloadAbility;
import com.oplus.gallery.framework.abilities.map.IMapAbility;
import com.oplus.gallery.framework.abilities.map.LatLng;
import com.oplus.gallery.framework.mapability.IMapSdkInit$MapType;
import com.oplus.gallery.framework.mapability.config.CountryLocationsConfig;
import com.oplus.gallery.framework.mapability.location.LocationController;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: MapAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class v5c extends fl implements IMapAbility {
    public dka g;
    public IDownloadAbility h;
    public h7a i;
    public pba j;
    public pw4 k;
    public IMapAbility.a l;
    public boolean m;
    public final c8c b = new c8c();
    public final LinkedHashMap c = new LinkedHashMap();
    public final LinkedHashMap d = new LinkedHashMap();
    public final LinkedHashMap e = new LinkedHashMap();
    public final Lazy f = LazyKt.lazy(new h(this));
    public final Lazy n = LazyKt.lazy(new c(this));
    public final Lazy o = LazyKt.lazy(new d(this));
    public final Lazy p = LazyKt.lazy(new e(this));
    public final Lazy q = LazyKt.lazy(new f(this));
    public final Lazy r = LazyKt.lazy(new g(this));
    public final Lazy s = LazyKt.lazy(new i(this));
    public final Lazy t = LazyKt.lazy(new b(this));
    public final v5c u = this;

    /* compiled from: MapAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends r42 {
        public final dka d;
        public final iwh e;
        public final IMapAbility.j f;
        public final Map<String, a> g;
        public Bitmap h;

        /* compiled from: MapAbilityImpl.kt */
        /* renamed from: com.oplus.aiunit.vision.v5c$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0507a extends Lambda implements Function0<Unit> {
            final /* synthetic */ IMapAbility.i $bitmapCallback;
            final /* synthetic */ IMapAbility.j $request;
            final /* synthetic */ a this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0507a(IMapAbility.i iVar, IMapAbility.j jVar, a aVar) {
                super(0);
                this.$bitmapCallback = iVar;
                this.$request = jVar;
                this.this$0 = aVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                IMapAbility.i iVar = this.$bitmapCallback;
                if (iVar != null) {
                    iVar.a(this.$request, this.this$0.h, 0);
                }
            }
        }

        public a(dka dka, iwh iwh, IMapAbility.j jVar, LinkedHashMap linkedHashMap) {
            Intrinsics.checkNotNullParameter(iwh, "session");
            Intrinsics.checkNotNullParameter(jVar, "bitmapRequest");
            Intrinsics.checkNotNullParameter(linkedHashMap, "loaderMaps");
            this.d = dka;
            this.e = iwh;
            this.f = jVar;
            this.g = linkedHashMap;
        }

        @Override // com.oplus.aiunit.vision.r42
        public final void i(Bitmap bitmap) {
            int i;
            IMapAbility.j jVar = this.f;
            IMapAbility.i iVar = jVar.e;
            Map<String, a> map = this.g;
            String str = jVar.d;
            if (bitmap == null) {
                kg8.G(3, "MapAbilityImpl", "MarkerLoader onLoadComplete, bitmap is null");
                if (iVar != null) {
                    iVar.a(jVar, null, 2);
                }
                map.remove(str);
                return;
            }
            Context context = jVar.f14165a;
            if (context == null) {
                kg8.G(3, "MapAbilityImpl", "MarkerLoader onLoadComplete, bitmap is null");
                if (iVar != null) {
                    iVar.a(jVar, null, 2);
                }
                map.remove(str);
                return;
            }
            qwb qwb = jVar.b;
            if (qwb instanceof lxb) {
                i = 0;
            } else {
                i = qwb.K();
            }
            Bitmap C = w52.C(bitmap, i, true);
            if ((context instanceof Activity) && !((Activity) context).isFinishing()) {
                this.h = new bkb(context).a(C, "", jVar.c);
                fw4.b(y41.f12395a, new C0507a(iVar, jVar, this));
            }
            map.remove(str);
        }

        @Override // com.oplus.aiunit.vision.r42
        public final void k(Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            kg8.b("MapAbilityImpl", 3, "MarkerLoader recycleBitmap, bitmap: " + bitmap + ", isRecycled: " + bitmap.isRecycled());
            if (!bitmap.isRecycled()) {
                bitmap.recycle();
            }
        }

        @Override // com.oplus.aiunit.vision.r42
        public final o5o n(wd8 wd8) {
            Intrinsics.checkNotNullParameter(wd8, "l");
            kg8.b("MapAbilityImpl", 3, "MarkerLoader submitBitmapTask:$, this: " + this);
            qwb qwb = this.f.b;
            return this.e.i(new q9c(r7c.a.a(qwb), m6m.d(0), this.d), this);
        }
    }

    /* compiled from: MapAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        final /* synthetic */ v5c this$0;

        /* compiled from: MapAbilityImpl.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $result;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z) {
                super(0);
                this.$result = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "canShowInDetailOuter " + this.$result;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(v5c v5c) {
            super(0);
            this.this$0 = v5c;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            kg8.c("MapAbilityImpl", 3, new a(this.this$0.a1()));
            return Boolean.FALSE;
        }
    }

    /* compiled from: MapAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        final /* synthetic */ v5c this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(v5c v5c) {
            super(0);
            this.this$0 = v5c;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            h7a h7a = this.this$0.i;
            boolean z = false;
            if (h7a != null) {
                Boolean l6 = h7a.l6("is_region_cn", false);
                if (l6 != null) {
                    z = l6.booleanValue();
                }
            } else {
                kg8.l("MapAbilityImpl", 3, "getBoolean configAbility is null, configId:is_region_cn", null);
            }
            kg8.b("MapAbilityImpl", 3, "isDomestic " + z);
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: MapAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        final /* synthetic */ v5c this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(v5c v5c) {
            super(0);
            this.this$0 = v5c;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            h7a h7a = this.this$0.i;
            boolean z = false;
            if (h7a != null) {
                Boolean l6 = h7a.l6("is_product_light", false);
                if (l6 != null) {
                    z = l6.booleanValue();
                }
            } else {
                kg8.l("MapAbilityImpl", 3, "getBoolean configAbility is null, configId:is_product_light", null);
            }
            kg8.b("MapAbilityImpl", 3, "isLightOs " + z);
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: MapAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<Boolean> {
        final /* synthetic */ v5c this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(v5c v5c) {
            super(0);
            this.this$0 = v5c;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean a2 = y11.i.a();
            boolean z = !this.this$0.m2() && a2;
            StringBuilder a3 = ddo.a("isOnePlusExport ", z, ", isDomestic ");
            a3.append(this.this$0.m2());
            a3.append(", isOnePlus ");
            a3.append(a2);
            kg8.b("MapAbilityImpl", 3, a3.toString());
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: MapAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<Boolean> {
        final /* synthetic */ v5c this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(v5c v5c) {
            super(0);
            this.this$0 = v5c;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            h7a h7a = this.this$0.i;
            boolean z = false;
            if (h7a != null) {
                Boolean l6 = h7a.l6("feature_is_support_map_page", false);
                if (l6 != null) {
                    z = l6.booleanValue();
                }
            } else {
                kg8.l("MapAbilityImpl", 3, "getBoolean configAbility is null, configId:feature_is_support_map_page", null);
            }
            kg8.b("MapAbilityImpl", 3, "mapPageFeatureSupported " + z);
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: MapAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<Boolean> {
        final /* synthetic */ v5c this$0;

        /* compiled from: MapAbilityImpl.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $osTypeMeets;
            final /* synthetic */ boolean $result;
            final /* synthetic */ v5c this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(v5c v5c, boolean z, boolean z2) {
                super(0);
                this.this$0 = v5c;
                this.$osTypeMeets = z;
                this.$result = z2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "supportMap, supportMapPage: " + ((Boolean) this.this$0.q.getValue()).booleanValue() + ", osTypeMeets: " + this.$osTypeMeets + ", result " + this.$result;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(v5c v5c) {
            super(0);
            this.this$0 = v5c;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = true;
            boolean z2 = !((Boolean) this.this$0.o.getValue()).booleanValue();
            if (!((Boolean) this.this$0.q.getValue()).booleanValue() || !z2) {
                z = false;
            }
            kg8.c("MapAbilityImpl", 3, new a(this.this$0, z2, z));
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: MapAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<iwh> {
        final /* synthetic */ v5c this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(v5c v5c) {
            super(0);
            this.this$0 = v5c;
        }

        @Override // kotlin.jvm.functions.Function0
        public final iwh invoke() {
            return hwh.d(tb5.f10271a, 0, this.this$0.getClass().getSimpleName(), 1);
        }
    }

    /* compiled from: MapAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<Boolean> {
        final /* synthetic */ v5c this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(v5c v5c) {
            super(0);
            this.this$0 = v5c;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(this.this$0.a1());
        }
    }

    @Override // com.oplus.gallery.framework.abilities.map.IMapAbility
    public final void B5(IMapAbility.j jVar) {
        Intrinsics.checkNotNullParameter(jVar, SearchProtocol.ARG_REQUEST);
        LinkedHashMap linkedHashMap = this.d;
        String str = jVar.d;
        a aVar = (a) linkedHashMap.get(str);
        if (aVar == null) {
            a aVar2 = new a(this.g, (iwh) this.f.getValue(), jVar, linkedHashMap);
            aVar2.l();
            linkedHashMap.put(str, aVar2);
            return;
        }
        aVar.l();
        kg8.b("MapAbilityImpl", 3, "excuteMarkerBitmapJob ");
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void G0(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.G0(z1a, a2a);
        AppAbilityBrokerImpl appAbilityBrokerImpl = (AppAbilityBrokerImpl) z1a;
        this.g = (dka) appAbilityBrokerImpl.c(dka.class);
        this.i = (h7a) appAbilityBrokerImpl.c(h7a.class);
        IDownloadAbility iDownloadAbility = (IDownloadAbility) appAbilityBrokerImpl.c(IDownloadAbility.class);
        this.h = iDownloadAbility;
        if (iDownloadAbility != null) {
            this.k = new pw4(iDownloadAbility, ((Boolean) this.p.getValue()).booleanValue());
        }
        this.j = (pba) appAbilityBrokerImpl.c(pba.class);
        kg8.b("MapAbilityImpl", 3, "onLoad resourceAbility " + this.g);
    }

    @Override // com.oplus.gallery.framework.abilities.map.IMapAbility
    public final boolean J5() {
        return this.m;
    }

    @Override // com.oplus.gallery.framework.abilities.map.IMapAbility
    public final boolean J6(String str) {
        fx8 fx8;
        Intrinsics.checkNotNullParameter(str, "mapInstanceId");
        m9c m9c = (m9c) this.c.get(str);
        if (m9c == null || (fx8 = m9c.c) == null) {
            return false;
        }
        fx8.f4323a.getClass();
        al2.b(new StringBuilder("getSingleMode:false, mSingleMode: "), fx8.r, "GeocodeClustering", 3);
        return fx8.r;
    }

    public final Float L1(Context context, IMapAbility.e eVar) {
        Float f2;
        float f3;
        IMapAbility.f fVar = eVar.d;
        Float f4 = null;
        if (fVar != null) {
            f2 = fVar.b;
        } else {
            f2 = null;
        }
        if (eVar.f14162a == IMapAbility.EntranceType.MAP_PAGE_NORMAL) {
            String country = context.getResources().getConfiguration().locale.getCountry();
            pw4 pw4 = this.k;
            if (pw4 != null) {
                Intrinsics.checkNotNull(country);
                Intrinsics.checkNotNullParameter(country, AreaHostServiceKt.COUNTRY_CODE);
                CountryLocationsConfig countryLocationsConfig = pw4.c;
                if (countryLocationsConfig != null) {
                    f4 = Float.valueOf(countryLocationsConfig.getZoomLevelByCountryCode(country));
                }
                if (f4 != null) {
                    f3 = f4.floatValue();
                } else {
                    f3 = 3.0f;
                }
                kg8.b("CountryCodePositionDecoder", 3, "getZoomLevelByCountryCode countryCode " + country + ", result " + f3 + ", resultFromConfig: " + f4 + ", config: " + pw4.c);
                f4 = Float.valueOf(f3);
            }
        } else {
            f4 = f2;
        }
        kg8.b("MapAbilityImpl", 3, "getZoomLevel " + f4 + ", initZoom: " + f2);
        return f4;
    }

    @Override // com.oplus.gallery.framework.abilities.map.IMapAbility
    public final void N5() {
        pw4 pw4 = this.k;
        if (pw4 != null) {
            pw4.a(true);
        }
    }

    @Override // com.oplus.gallery.framework.abilities.map.IMapAbility
    public final void P7(IMapAbility.j jVar) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(jVar, SearchProtocol.ARG_REQUEST);
        LinkedHashMap linkedHashMap = this.d;
        String str = jVar.d;
        a aVar = (a) linkedHashMap.get(str);
        if (aVar != null) {
            aVar.j();
            StringBuilder sb = new StringBuilder("MarkerLoader recycleMarkerView, bitmap: ");
            sb.append(aVar.h);
            sb.append(", isRecycled: ");
            Bitmap bitmap = aVar.h;
            if (bitmap != null) {
                bool = Boolean.valueOf(bitmap.isRecycled());
            } else {
                bool = null;
            }
            sb.append(bool);
            kg8.b("MapAbilityImpl", 3, sb.toString());
            Bitmap bitmap2 = aVar.h;
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                bitmap2.recycle();
            }
            aVar.h = null;
            IMapAbility.j jVar2 = aVar.f;
            jVar2.f14165a = null;
            jVar2.e = null;
            aVar.g.remove(jVar2.d);
        }
        linkedHashMap.remove(str);
    }

    @Override // com.oplus.gallery.framework.abilities.map.IMapAbility
    public final String S6(ViewGroup viewGroup, Bundle bundle, IMapAbility.e eVar) {
        String str;
        boolean z;
        boolean z2;
        String str2;
        boolean z3;
        int i2;
        IMapAbility.h hVar;
        int i3;
        g7c g7c;
        boolean z4;
        IMapAbility.h hVar2;
        Intrinsics.checkNotNullParameter(viewGroup, "mapViewContainer");
        Intrinsics.checkNotNullParameter(eVar, "initMapConfig");
        boolean z5 = eVar.c;
        kg8.b("MapAbilityImpl", 3, "initMapView mapViewContainer " + viewGroup + ", initMapConfig " + eVar + ", showMarker: " + z5);
        m9c m9c = new m9c();
        Context context = viewGroup.getContext();
        IMapAbility.EntranceType entranceType = eVar.f14162a;
        if (z5) {
            Intrinsics.checkNotNull(context);
            IMapAbility.g q1 = q1(context, bundle, eVar);
            dka dka = this.g;
            iwh iwh = (iwh) this.f.getValue();
            h7a h7a = this.i;
            str = "MapAbilityImpl";
            pba pba = this.j;
            Intrinsics.checkNotNullParameter(viewGroup, "mapViewContainer");
            Intrinsics.checkNotNullParameter(eVar, "initMapConfig");
            Intrinsics.checkNotNullParameter(iwh, "session");
            Intrinsics.checkNotNullParameter(q1, "positionInfo");
            Context context2 = viewGroup.getContext();
            Context context3 = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            v8c v8c = new v8c(context3);
            m9c.b = v8c;
            if (entranceType == IMapAbility.EntranceType.MAP_PAGE_NORMAL && (hVar2 = eVar.h) != null) {
                m9c.i = hVar2;
                v8c.f = hVar2;
            }
            if (entranceType == IMapAbility.EntranceType.IMAGE_DETAIL_OUTER) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            v8c.c(viewGroup, q1, bundle, eVar, i3);
            v8c v8c2 = m9c.b;
            if (v8c2 != null) {
                k9c k9c = new k9c(m9c);
                Intrinsics.checkNotNullParameter(k9c, "listener");
                v8c2.c = k9c;
            }
            z = true;
            tne tne = new tne(context2, iwh, m9c.b, !eVar.f);
            m9c.f = eVar.e;
            tne.o = m9c;
            m9c.d = tne;
            if (dka != null) {
                tne.q = dka;
            }
            fue b2 = fue.b(eVar.b);
            Intrinsics.checkNotNullExpressionValue(b2, "fromString(...)");
            wmc h2 = j45.h(b2);
            if (h2 instanceof g7c) {
                g7c = (g7c) h2;
            } else {
                g7c = null;
            }
            m9c.e = g7c;
            m9c.d(eVar, context2, h7a, pba);
            Context applicationContext = context2.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            m9c.g = new LocationController(applicationContext);
            if (h7a != null) {
                z2 = false;
                Boolean l6 = h7a.l6("is_region_cn", false);
                if (l6 != null) {
                    z4 = l6.booleanValue();
                    m9c.l = z4;
                    str2 = m9c.c(eVar);
                }
            } else {
                z2 = false;
            }
            z4 = z2;
            m9c.l = z4;
            str2 = m9c.c(eVar);
        } else {
            str = "MapAbilityImpl";
            IMapAbility.EntranceType entranceType2 = IMapAbility.EntranceType.EXPLORER_MAP_ENTRANCE;
            if (entranceType == entranceType2) {
                m9c.h = this.l;
            }
            Intrinsics.checkNotNull(context);
            IMapAbility.g q12 = q1(context, bundle, eVar);
            Intrinsics.checkNotNullParameter(viewGroup, "mapViewContainer");
            Intrinsics.checkNotNullParameter(eVar, "initMapConfig");
            Intrinsics.checkNotNullParameter(q12, "positionInfo");
            if (entranceType == entranceType2) {
                z3 = true;
            } else {
                z3 = false;
            }
            m9c.j = z3;
            Context context4 = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            v8c v8c3 = new v8c(context4);
            m9c.b = v8c3;
            if (m9c.j) {
                v8c3.d = m9c.h;
            }
            if (entranceType == IMapAbility.EntranceType.MAP_PAGE_NORMAL && (hVar = eVar.h) != null) {
                m9c.i = hVar;
                v8c3.f = hVar;
            }
            if (entranceType == IMapAbility.EntranceType.IMAGE_DETAIL_OUTER) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            v8c3.c(viewGroup, q12, bundle, eVar, i2);
            Context applicationContext2 = viewGroup.getContext().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
            m9c.g = new LocationController(applicationContext2);
            str2 = m9c.c(eVar);
            z2 = false;
            z = true;
        }
        LinkedHashMap linkedHashMap = this.c;
        linkedHashMap.put(str2, m9c);
        if (!((Boolean) this.e.getOrDefault(str2, Boolean.FALSE)).booleanValue()) {
            if (str2.length() > 0) {
                z2 = z;
            }
            if (z2) {
                l1(str2);
            }
        }
        StringBuilder a2 = yxh.a("initMapView mapWrapperId ", str2, ", mapSize ");
        a2.append(linkedHashMap.size());
        kg8.b(str, 3, a2.toString());
        return str2;
    }

    @Override // com.oplus.gallery.framework.abilities.map.IMapAbility
    public final boolean T7() {
        return a1();
    }

    @Override // com.oplus.gallery.framework.abilities.map.IMapAbility
    public final void V0(String str, boolean z) {
        Unit unit;
        Intrinsics.checkNotNullParameter(str, "mapInstanceId");
        m9c m9c = (m9c) this.c.get(str);
        if (m9c != null) {
            fx8 fx8 = m9c.c;
            if (fx8 != null) {
                fx8.b(z);
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.l("MapAbilityImpl", 3, "switchShowNearbyImage error not found mapId: " + str, null);
        }
    }

    @Override // com.oplus.gallery.framework.abilities.map.IMapAbility
    public final void W1(String str, MapTravelTabFragment.a aVar) {
        Unit unit;
        e6c e6c;
        Object obj;
        IMapAbility.a aVar2 = aVar;
        Intrinsics.checkNotNullParameter(str, "mapInstanceId");
        m9c m9c = (m9c) this.c.get(str);
        if (m9c != null) {
            kg8.b("MapWrapper", 5, "trigerCapture this " + m9c + " listener " + aVar2);
            v8c v8c = m9c.b;
            if (!(v8c == null || (e6c = v8c.b) == null)) {
                if (e6c.r) {
                    obj = e6c.c;
                } else {
                    obj = e6c.b;
                }
                if (obj == null) {
                    kg8.c("BaiduMapImpl", 3, new m6c(e6c));
                } else {
                    if (aVar2 == null) {
                        aVar2 = e6c.g;
                    }
                    if (aVar2 != null) {
                        e6c.p = false;
                        CoroutineScope coroutineScope = e6c.w;
                        if (coroutineScope == null) {
                            coroutineScope = y41.f12395a;
                        }
                        Job unused = BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getIO(), null, new o6c(true, e6c, false, aVar2, null), 2, null);
                    }
                }
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.l("MapAbilityImpl", 3, "justTriggerMapCapture error not found mapId: " + str, null);
        }
    }

    public final LatLng Y0(Context context, IMapAbility.e eVar) {
        LatLng latLng;
        LatLng latLng2;
        IMapAbility.f fVar = eVar.d;
        if (fVar == null || (latLng = fVar.f14163a) == null) {
            latLng = new LatLng(Double.NaN, Double.NaN);
        }
        if (eVar.f14162a != IMapAbility.EntranceType.MAP_PAGE_NORMAL) {
            return latLng;
        }
        String country = context.getResources().getConfiguration().locale.getCountry();
        StringBuilder a2 = yxh.a("getLatLng ", country, ", countryCodeDecoder ");
        a2.append(this.k);
        kg8.b("MapAbilityImpl", 3, a2.toString());
        pw4 pw4 = this.k;
        if (pw4 != null) {
            Intrinsics.checkNotNull(country);
            Intrinsics.checkNotNullParameter(country, AreaHostServiceKt.COUNTRY_CODE);
            CountryLocationsConfig countryLocationsConfig = pw4.c;
            if (countryLocationsConfig != null) {
                latLng2 = countryLocationsConfig.getLatLngByCountryCode(country);
            } else {
                latLng2 = null;
            }
            kg8.b("CountryCodePositionDecoder", 3, "getPositionByCountryCode countryCode " + country + ", result " + latLng2 + ", config: " + pw4.c);
            if (latLng2 != null) {
                return latLng2;
            }
        }
        return new LatLng(Double.NaN, Double.NaN);
    }

    @Override // com.oplus.gallery.framework.abilities.map.IMapAbility
    public final void Y5(IMapAbility.a aVar) {
        this.l = aVar;
    }

    public final boolean a1() {
        return ((Boolean) this.r.getValue()).booleanValue();
    }

    @Override // com.oplus.gallery.framework.abilities.map.IMapAbility
    public final void h3(String str) {
        Unit unit;
        boolean z;
        Intrinsics.checkNotNullParameter(str, "mapInstanceId");
        m9c m9c = (m9c) this.c.get(str);
        if (m9c != null) {
            t58.c(new StringBuilder("onPause: "), m9c.f7091a, "MapWrapper", 3);
            v8c v8c = m9c.b;
            if (v8c != null) {
                kg8.b("MapViewController", 3, "onPause mMapViewAdapter :" + v8c.b);
                e6c e6c = v8c.b;
                if (e6c != null) {
                    kg8.c("BaiduMapImpl", 3, i6c.INSTANCE);
                    e6c.v = true;
                    e6c.e eVar = e6c.x;
                    if (eVar == null || !eVar.hasMessages(1)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        e6c.e eVar2 = e6c.x;
                        if (eVar2 != null) {
                            eVar2.removeMessages(1);
                        }
                        kg8.c("BaiduMapImpl", 3, j6c.INSTANCE);
                        IMapAbility.a aVar = e6c.g;
                        if (aVar != null) {
                            aVar.a(new LatLng(Double.NaN, Double.NaN), null, 1);
                        }
                    }
                    if (e6c.r) {
                        TextureMapView textureMapView = e6c.c;
                        if (textureMapView != null) {
                            textureMapView.onPause();
                        }
                    } else {
                        MapView mapView = e6c.b;
                        if (mapView != null) {
                            mapView.onPause();
                        }
                    }
                }
            }
            tne tne = m9c.d;
            if (tne != null) {
                tne.d();
                o5o o5o = tne.g;
                if (o5o != null) {
                    o5o.cancel(false);
                    tne.g = null;
                }
                o5o o5o2 = tne.h;
                if (o5o2 != null) {
                    o5o2.cancel(false);
                    tne.h = null;
                }
            }
            fx8 fx8 = m9c.c;
            if (fx8 != null) {
                fx8.d dVar = fx8.f;
                if (dVar != null) {
                    synchronized (dVar) {
                        dVar.b = false;
                        dVar.notifyAll();
                    }
                    fx8.f = null;
                }
                fx8.f4323a.g0(fx8.j);
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.l("MapAbilityImpl", 3, if3.a("onPause error map ", str, " not found"), null);
        }
    }

    @Override // com.oplus.gallery.framework.abilities.map.IMapAbility
    public final IMapAbility.b j2(Context context, IMapAbility.e eVar) {
        IMapAbility.b bVar;
        boolean z;
        boolean z2;
        int i2;
        int i3;
        g7c g7c;
        boolean z3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eVar, "initMapConfig");
        boolean z4 = eVar.c;
        kg8.b("MapAbilityImpl", 3, "createMapView , initMapConfig " + eVar + ", showMarker: " + z4);
        m9c m9c = new m9c();
        boolean z5 = true;
        IMapAbility.EntranceType entranceType = eVar.f14162a;
        if (z4) {
            IMapAbility.g q1 = q1(context, null, eVar);
            dka dka = this.g;
            iwh iwh = (iwh) this.f.getValue();
            h7a h7a = this.i;
            pba pba = this.j;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(eVar, "initMapConfig");
            Intrinsics.checkNotNullParameter(iwh, "session");
            Intrinsics.checkNotNullParameter(q1, "positionInfo");
            v8c v8c = new v8c(context);
            m9c.b = v8c;
            if (entranceType == IMapAbility.EntranceType.IMAGE_DETAIL_OUTER) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            ViewGroup b2 = v8c.b(q1, eVar, i3);
            v8c v8c2 = m9c.b;
            if (v8c2 != null) {
                l9c l9c = new l9c(m9c);
                Intrinsics.checkNotNullParameter(l9c, "listener");
                v8c2.c = l9c;
            }
            tne tne = new tne(context, iwh, m9c.b, !eVar.f);
            m9c.f = eVar.e;
            tne.o = m9c;
            m9c.d = tne;
            if (dka != null) {
                tne.q = dka;
            }
            fue b3 = fue.b(eVar.b);
            Intrinsics.checkNotNullExpressionValue(b3, "fromString(...)");
            wmc h2 = j45.h(b3);
            if (h2 instanceof g7c) {
                g7c = (g7c) h2;
            } else {
                g7c = null;
            }
            m9c.e = g7c;
            m9c.d(eVar, context, h7a, pba);
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            m9c.g = new LocationController(applicationContext);
            if (h7a != null) {
                z = false;
                Boolean l6 = h7a.l6("is_region_cn", false);
                if (l6 != null) {
                    z3 = l6.booleanValue();
                    m9c.l = z3;
                    bVar = new IMapAbility.b(b2, m9c.c(eVar));
                }
            } else {
                z = false;
            }
            z3 = z;
            m9c.l = z3;
            bVar = new IMapAbility.b(b2, m9c.c(eVar));
        } else {
            IMapAbility.EntranceType entranceType2 = IMapAbility.EntranceType.EXPLORER_MAP_ENTRANCE;
            if (entranceType == entranceType2) {
                m9c.h = this.l;
            }
            IMapAbility.g q12 = q1(context, null, eVar);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(eVar, "initMapConfig");
            Intrinsics.checkNotNullParameter(q12, "positionInfo");
            if (entranceType == entranceType2) {
                z2 = true;
            } else {
                z2 = false;
            }
            m9c.j = z2;
            v8c v8c3 = new v8c(context);
            m9c.b = v8c3;
            if (m9c.j) {
                v8c3.d = m9c.h;
            }
            if (entranceType == IMapAbility.EntranceType.IMAGE_DETAIL_OUTER) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            ViewGroup b4 = v8c3.b(q12, eVar, i2);
            Context applicationContext2 = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
            m9c.g = new LocationController(applicationContext2);
            bVar = new IMapAbility.b(b4, m9c.c(eVar));
            z = false;
        }
        LinkedHashMap linkedHashMap = this.c;
        String str = bVar.f14161a;
        linkedHashMap.put(str, m9c);
        if (!((Boolean) this.e.getOrDefault(str, Boolean.FALSE)).booleanValue()) {
            if (str.length() <= 0) {
                z5 = z;
            }
            if (z5) {
                l1(str);
            }
        }
        StringBuilder a2 = yxh.a("createMapView mapWrapperId ", str, ", mapSize ");
        a2.append(linkedHashMap.size());
        kg8.b("MapAbilityImpl", 3, a2.toString());
        return bVar;
    }

    @Override // com.oplus.gallery.framework.abilities.map.IMapAbility
    public final void l1(String str) {
        Unit unit;
        Intrinsics.checkNotNullParameter(str, "mapInstanceId");
        kg8.b("MapAbilityImpl", 3, "onResume " + str);
        m9c m9c = (m9c) this.c.get(str);
        if (m9c != null) {
            t58.c(new StringBuilder("onResume: "), m9c.f7091a, "MapWrapper", 3);
            v8c v8c = m9c.b;
            if (v8c != null) {
                kg8.b("MapViewController", 3, "onResume mMapViewAdapter :" + v8c.b);
                e6c e6c = v8c.b;
                if (e6c != null) {
                    e6c.k();
                }
            }
            if (m9c.d != null) {
                kg8.b("OverlayAdapter", 3, Action.LIFE_CIRCLE_VALUE_RESUME);
            }
            fx8 fx8 = m9c.c;
            if (fx8 != null) {
                fx8.d();
            }
            this.e.put(str, Boolean.TRUE);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.l("MapAbilityImpl", 3, if3.a("onResume error map ", str, " not found"), null);
        }
    }

    public final boolean m2() {
        return ((Boolean) this.n.getValue()).booleanValue();
    }

    @Override // com.oplus.aiunit.vision.m3a
    public final AutoCloseable n0() {
        return this.u;
    }

    @Override // com.oplus.gallery.framework.abilities.map.IMapAbility
    public final void o1(String str) {
        Unit unit;
        e6c e6c;
        Intrinsics.checkNotNullParameter(str, "mapInstanceId");
        m9c m9c = (m9c) this.c.get(str);
        if (m9c != null) {
            t58.c(new StringBuilder("onDestroy: "), m9c.f7091a, "MapWrapper", 3);
            v8c v8c = m9c.b;
            if (v8c != null) {
                kg8.b("MapViewController", 3, "onDestroy mMapViewAdapter :" + v8c.b);
                v8c.d = null;
                IMapAbility.h hVar = v8c.f;
                if (!(hVar == null || (e6c = v8c.b) == null)) {
                    e6c.b(hVar);
                }
                v8c.f = null;
                e6c e6c2 = v8c.b;
                if (e6c2 != null) {
                    e6c2.j();
                }
                v8c.b = null;
            }
            m9c.b = null;
            tne tne = m9c.d;
            if (tne != null) {
                tne.c.g = null;
            }
            m9c.d = null;
            fx8 fx8 = m9c.c;
            if (fx8 != null) {
                fx8.b(false);
            }
            fx8 fx82 = m9c.c;
            if (fx82 != null) {
                fx82.o = null;
            }
            if (fx82 != null) {
                fx82.b.b(fx82);
            }
            fx8 fx83 = m9c.c;
            if (fx83 != null) {
                fx8.d dVar = fx83.f;
                if (dVar != null) {
                    synchronized (dVar) {
                        dVar.b = false;
                        dVar.notifyAll();
                    }
                    fx83.f = null;
                }
                fx83.f4323a.g0(fx83.j);
            }
            m9c.c = null;
            m9c.e = null;
            LocationController locationController = m9c.g;
            if (locationController != null) {
                kg8.b("LocationHelper", 3, "stopAndClear");
                locationController.f = false;
                bwb bwb = locationController.c;
                if (bwb != null) {
                    bwb.b();
                }
                Handler handler = locationController.d;
                if (handler != null) {
                    handler.removeMessages(2);
                }
                Handler handler2 = locationController.d;
                if (handler2 != null) {
                    handler2.removeMessages(1);
                }
                locationController.d = null;
            }
            m9c.g = null;
            m9c.f = null;
            m9c.m.clear();
            m9c.i = null;
            m9c.h = null;
            m9c.k = false;
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.l("MapAbilityImpl", 3, if3.a("onDestroy error map ", str, " not found"), null);
        }
        this.c.remove(str);
        this.e.remove(str);
        kg8.b("MapAbilityImpl", 3, "onDestroy mapWrapperMap size " + this.c.size() + ", remove " + str + ", mapWrapper " + m9c);
    }

    @Override // com.oplus.gallery.framework.abilities.map.IMapAbility
    public final void p5(String str, IMapAbility.f fVar) {
        Unit unit;
        float f2;
        Intrinsics.checkNotNullParameter(str, "mapInstanceId");
        Intrinsics.checkNotNullParameter(fVar, "mapDataInfo");
        StringBuilder sb = new StringBuilder("updateMapView, ");
        sb.append(str);
        sb.append(", mapSize ");
        LinkedHashMap linkedHashMap = this.c;
        sb.append(linkedHashMap.size());
        kg8.b("MapAbilityImpl", 3, sb.toString());
        m9c m9c = (m9c) linkedHashMap.get(str);
        if (m9c != null) {
            Intrinsics.checkNotNullParameter(fVar, "mapDataInfo");
            v8c v8c = m9c.b;
            if (v8c != null) {
                LatLng latLng = fVar.f14163a;
                Float f3 = fVar.b;
                if (f3 != null) {
                    f2 = f3.floatValue();
                } else {
                    f2 = 12.0f;
                }
                v8c.d(latLng, f2, 0.0f, false, false);
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.l("MapAbilityImpl", 3, if3.a("updateMapView error, map ", str, " not found"), null);
        }
    }

    public final IMapAbility.g q1(Context context, Bundle bundle, IMapAbility.e eVar) {
        LatLng latLng;
        Float f2;
        float f3;
        float f4;
        if (bundle != null) {
            latLng = (LatLng) bundle.getParcelable("map_state_config_center_target");
            if (latLng == null) {
                latLng = Y0(context, eVar);
            }
        } else {
            latLng = Y0(context, eVar);
        }
        Intrinsics.checkNotNull(latLng);
        if (bundle != null) {
            Float L1 = L1(context, eVar);
            if (L1 != null) {
                f4 = L1.floatValue();
            } else {
                f4 = 14.0f;
            }
            f2 = Float.valueOf(bundle.getFloat("map_state_config_zoom", f4));
        } else {
            f2 = L1(context, eVar);
        }
        float f5 = 0.0f;
        if (bundle != null) {
            f3 = bundle.getFloat("map_state_config_overlook", 0.0f);
        } else {
            f3 = 0.0f;
        }
        if (bundle != null) {
            f5 = bundle.getFloat("map_state_config_rotate", 0.0f);
        }
        return new IMapAbility.g(Float.valueOf(f5), latLng, f2, Float.valueOf(f3));
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x004d  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x005b  */
    @Override // com.oplus.gallery.framework.abilities.map.IMapAbility
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.gallery.framework.abilities.map.IMapAbility.g q5(java.lang.String r5) {
        /*
            r4 = this;
            java.lang.String r0 = "mapInstanceId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.util.LinkedHashMap r4 = r4.c
            java.lang.Object r4 = r4.get(r5)
            com.oplus.aiunit.vision.m9c r4 = (com.oplus.aiunit.vision.m9c) r4
            r0 = 3
            java.lang.String r1 = "MapAbilityImpl"
            r2 = 0
            if (r4 == 0) goto L_0x0061
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r3 = "getCurrentMapStateStatus resultCode "
            r5.<init>(r3)
            com.oplus.aiunit.vision.v8c r3 = r4.b
            r5.append(r3)
            java.lang.String r5 = r5.toString()
            java.lang.String r3 = "MapWrapper"
            com.oplus.aiunit.vision.kg8.b(r3, r0, r5)
            com.oplus.aiunit.vision.v8c r4 = r4.b
            if (r4 == 0) goto L_0x004a
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r3 = "getCurrentMapStateConfig mMapViewAdapter :"
            r5.<init>(r3)
            com.oplus.aiunit.vision.e6c r3 = r4.b
            r5.append(r3)
            java.lang.String r5 = r5.toString()
            java.lang.String r3 = "MapViewController"
            com.oplus.aiunit.vision.kg8.b(r3, r0, r5)
            com.oplus.aiunit.vision.e6c r4 = r4.b
            if (r4 == 0) goto L_0x004a
            com.oplus.aiunit.vision.dda$c r4 = r4.g()
            goto L_0x004b
        L_0x004a:
            r4 = r2
        L_0x004b:
            if (r4 == 0) goto L_0x005b
            com.oplus.gallery.framework.abilities.map.IMapAbility$g r5 = new com.oplus.gallery.framework.abilities.map.IMapAbility$g
            java.lang.Float r0 = r4.c
            java.lang.Float r1 = r4.d
            java.lang.Float r2 = r4.f3207a
            com.oplus.gallery.framework.abilities.map.LatLng r4 = r4.b
            r5.<init>(r2, r4, r0, r1)
            return r5
        L_0x005b:
            java.lang.String r4 = "mapStatusConfig is null"
            com.oplus.aiunit.vision.kg8.G(r0, r1, r4)
            return r2
        L_0x0061:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r3 = "getCurrentMapStateConfig error not found mapId: "
            r4.<init>(r3)
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            com.oplus.aiunit.vision.kg8.l(r1, r0, r4, r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.v5c.q5(java.lang.String):com.oplus.gallery.framework.abilities.map.IMapAbility$g");
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void s(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.s(z1a, a2a);
        kg8.b("MapAbilityImpl", 3, "onUnload resourceAbility " + this.g);
        dka dka = this.g;
        if (dka != null) {
            dka.close();
        }
        this.g = null;
        IDownloadAbility iDownloadAbility = this.h;
        if (iDownloadAbility != null) {
            iDownloadAbility.close();
        }
        this.h = null;
        h7a h7a = this.i;
        if (h7a != null) {
            h7a.close();
        }
        this.i = null;
        pba pba = this.j;
        if (pba != null) {
            pba.close();
        }
        this.j = null;
        this.k = null;
        this.l = null;
    }

    @Override // com.oplus.gallery.framework.abilities.map.IMapAbility
    public final void u4(Context context) {
        IMapSdkInit$MapType iMapSdkInit$MapType;
        Boolean bool;
        boolean booleanValue;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!this.m) {
            if (m2()) {
                iMapSdkInit$MapType = IMapSdkInit$MapType.BAIDU_MAP;
            } else {
                iMapSdkInit$MapType = IMapSdkInit$MapType.GOOGLE_MAP;
            }
            kg8.b("MapAbilityImpl", 3, "initMapSdk, this: " + this + ", mapType " + iMapSdkInit$MapType);
            qi8.d("initMapSdk");
            this.b.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(iMapSdkInit$MapType, "mapType");
            if (iMapSdkInit$MapType == IMapSdkInit$MapType.BAIDU_MAP) {
                try {
                    Result.Companion companion = Result.Companion;
                    SDKInitializer.setAgreePrivacy(context.getApplicationContext(), true);
                    SDKInitializer.initialize(context.getApplicationContext());
                    bool = Result.m99constructorimpl(Boolean.TRUE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    bool = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r0 = Result.m102exceptionOrNullimpl(bool);
                if (r0 != null) {
                    kg8.s("MapSdkInitImplDomestic", 3, null, new b8c(r0), 4);
                }
                Boolean bool2 = Boolean.FALSE;
                if (Result.m105isFailureimpl(bool)) {
                    bool = bool2;
                }
                booleanValue = ((Boolean) bool).booleanValue();
            } else {
                kg8.s("MapSdkInitImplDomestic", 3, null, new a8c(iMapSdkInit$MapType), 4);
                booleanValue = false;
            }
            this.m = booleanValue;
            qi8.g();
            return;
        }
        kg8.b("MapAbilityImpl", 3, "initMapSdk, mapSdk already inited, no need to init again this: " + this);
    }

    @Override // com.oplus.gallery.framework.abilities.map.IMapAbility
    public final boolean x6() {
        return ((Boolean) this.s.getValue()).booleanValue();
    }

    @Override // com.oplus.gallery.framework.abilities.map.IMapAbility
    public final void z3(String str, boolean z, IMapAbility.d dVar) {
        Unit unit;
        Intrinsics.checkNotNullParameter(str, "mapInstanceId");
        m9c m9c = (m9c) this.c.get(str);
        if (m9c != null) {
            m9c.k = z;
            LinkedHashMap linkedHashMap = m9c.m;
            if (dVar != null) {
                linkedHashMap.putIfAbsent(Integer.valueOf(dVar.hashCode()), dVar);
            }
            kg8.b("MapWrapper", 5, "locateInCurrentPosition callback " + dVar + ", callbackMapSize " + linkedHashMap.size() + ", isCaptureMap " + z);
            LocationController locationController = m9c.g;
            if (locationController != null) {
                locationController.c(m9c);
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.l("MapAbilityImpl", 3, "locateInCurrentPosition error not found mapId: " + str, null);
        }
    }

    @Override // com.oplus.gallery.framework.abilities.map.IMapAbility
    public final boolean z8() {
        return ((Boolean) this.t.getValue()).booleanValue();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
