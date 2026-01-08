package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.ViewGroup;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.MapStatusUpdate;
import com.baidu.mapapi.map.MapView;
import com.baidu.mapapi.map.TextureMapView;
import com.oplus.aiunit.vision.dda;
import com.oplus.gallery.framework.abilities.map.IMapAbility;
import com.oplus.gallery.framework.abilities.map.LatLng;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MapViewController.kt */
@SourceDebugExtension({"SMAP\nMapViewController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapViewController.kt\ncom/oplus/gallery/framework/mapability/MapViewController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,209:1\n1#2:210\n*E\n"})
/* loaded from: classes9.dex */
public final class v8c implements dda.f {

    /* renamed from: a  reason: collision with root package name */
    public final Context f11137a;
    public e6c b = new e6c();
    public a c;
    public IMapAbility.a d;
    public IMapAbility.EntranceType e;
    public IMapAbility.h f;

    /* compiled from: MapViewController.kt */
    /* loaded from: classes9.dex */
    public interface a {
        void a(Rect rect);
    }

    public v8c(Context context) {
        Intrinsics.checkNotNullParameter(context, "mContext");
        this.f11137a = context;
        new Rect();
    }

    @Override // com.oplus.aiunit.vision.dda.f
    public final void a(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        kg8.b("MapViewController", 3, "onRectChange rect :" + rect);
        a aVar = this.c;
        if (aVar != null) {
            aVar.a(rect);
        }
    }

    public final ViewGroup b(IMapAbility.g gVar, IMapAbility.e eVar, int i) {
        float f;
        float f2;
        e6c e6c;
        Intrinsics.checkNotNullParameter(gVar, "positionInfo");
        Intrinsics.checkNotNullParameter(eVar, "initMapConfig");
        IMapAbility.EntranceType entranceType = eVar.f14162a;
        this.e = entranceType;
        boolean z = eVar.f;
        boolean z2 = eVar.i;
        Float f3 = gVar.c;
        if (f3 != null) {
            f = f3.floatValue();
        } else {
            f = 3.0f;
        }
        float f4 = 0.0f;
        Float f5 = gVar.d;
        if (f5 != null) {
            f2 = f5.floatValue();
        } else {
            f2 = 0.0f;
        }
        Float f6 = gVar.f14164a;
        if (f6 != null) {
            f4 = f6.floatValue();
        }
        LatLng latLng = gVar.b;
        dda.c cVar = new dda.c(Float.valueOf(f4), latLng, Float.valueOf(f), Float.valueOf(f2), false, false, false, 0, 992);
        cVar.e = z;
        boolean z3 = true;
        cVar.f = true;
        cVar.g = z2;
        cVar.h = i;
        if (entranceType == IMapAbility.EntranceType.IMAGE_DETAIL_OUTER) {
            z3 = false;
        }
        cVar.i = z3;
        IMapAbility.a aVar = this.d;
        if (!(aVar == null || (e6c = this.b) == null)) {
            Intrinsics.checkNotNullParameter(aVar, "captureMapRegionListener");
            kg8.c("BaiduMapImpl", 3, new k6c(aVar));
            e6c.g = aVar;
        }
        qi8.d("createMapView");
        e6c e6c2 = this.b;
        ViewGroup viewGroup = null;
        if (e6c2 != null) {
            CoroutineScope coroutineScope = eVar.j;
            Context context = this.f11137a;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(cVar, "cameraConfig");
            kg8.c("BaiduMapImpl", 3, new f6c(e6c2, cVar));
            e6c2.r = cVar.g;
            e6c2.s = cVar.h;
            e6c2.w = coroutineScope;
            Context applicationContext = context.getApplicationContext();
            if (e6c2.r) {
                if (e6c2.c == null) {
                    qi8.d("newTextureMapView");
                    e6c2.c = new TextureMapView(applicationContext);
                    qi8.g();
                }
                TextureMapView textureMapView = e6c2.c;
                if (textureMapView != null) {
                    textureMapView.onCreate(applicationContext, null);
                    e6c2.e(cVar);
                    e6c2.i(cVar);
                }
                kg8.c("BaiduMapImpl", 3, new g6c(e6c2, cVar));
                viewGroup = e6c2.c;
            } else {
                if (e6c2.b == null) {
                    e6c2.b = new MapView(applicationContext);
                }
                MapView mapView = e6c2.b;
                if (mapView != null) {
                    mapView.onCreate(applicationContext, null);
                    e6c2.e(cVar);
                    e6c2.i(cVar);
                }
                kg8.c("BaiduMapImpl", 3, new h6c(e6c2, cVar));
                viewGroup = e6c2.b;
            }
        }
        qi8.g();
        e6c e6c3 = this.b;
        if (e6c3 != null) {
            Intrinsics.checkNotNullParameter(this, "rectChangeListener");
            e6c3.e = this;
        }
        kg8.b("MapViewController", 3, "initView centerTarget：" + latLng);
        return viewGroup;
    }

    public final void c(ViewGroup viewGroup, IMapAbility.g gVar, Bundle bundle, IMapAbility.e eVar, int i) {
        float f;
        float f2;
        boolean z;
        e6c e6c;
        e6c e6c2;
        Intrinsics.checkNotNullParameter(gVar, "positionInfo");
        Intrinsics.checkNotNullParameter(eVar, "initMapConfig");
        this.e = eVar.f14162a;
        boolean z2 = eVar.f;
        boolean z3 = eVar.i;
        Float f3 = gVar.c;
        if (f3 != null) {
            f = f3.floatValue();
        } else {
            f = 3.0f;
        }
        float f4 = 0.0f;
        Float f5 = gVar.d;
        if (f5 != null) {
            f2 = f5.floatValue();
        } else {
            f2 = 0.0f;
        }
        Float f6 = gVar.f14164a;
        if (f6 != null) {
            f4 = f6.floatValue();
        }
        LatLng latLng = gVar.b;
        Float valueOf = Float.valueOf(f4);
        Float valueOf2 = Float.valueOf(f);
        Float valueOf3 = Float.valueOf(f2);
        if (bundle == null) {
            z = true;
        } else {
            z = false;
        }
        dda.c cVar = new dda.c(valueOf, latLng, valueOf2, valueOf3, z2, z, z3, i, 512);
        if (viewGroup != null) {
            IMapAbility.a aVar = this.d;
            if (!(aVar == null || (e6c2 = this.b) == null)) {
                Intrinsics.checkNotNullParameter(aVar, "captureMapRegionListener");
                kg8.c("BaiduMapImpl", 3, new k6c(aVar));
                e6c2.g = aVar;
            }
            IMapAbility.h hVar = this.f;
            if (!(hVar == null || (e6c = this.b) == null)) {
                e6c.l(hVar);
            }
            qi8.d("addMapViewToGroup");
            e6c e6c3 = this.b;
            if (e6c3 != null) {
                CoroutineScope coroutineScope = eVar.j;
                Context context = this.f11137a;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(viewGroup, "viewContainer");
                Intrinsics.checkNotNullParameter(cVar, "cameraConfig");
                kg8.c("BaiduMapImpl", 3, new w5c(viewGroup, cVar));
                e6c3.f3563a = viewGroup;
                e6c3.r = cVar.g;
                e6c3.s = cVar.h;
                e6c3.w = coroutineScope;
                Context applicationContext = context.getApplicationContext();
                if (e6c3.r) {
                    if (e6c3.c == null) {
                        e6c3.c = new TextureMapView(applicationContext);
                    }
                    TextureMapView textureMapView = e6c3.c;
                    if (textureMapView != null) {
                        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                        ViewGroup viewGroup2 = e6c3.f3563a;
                        if (viewGroup2 != null) {
                            viewGroup2.addView(textureMapView, 0, layoutParams);
                        }
                        textureMapView.onCreate(applicationContext, bundle);
                        e6c3.e(cVar);
                        e6c3.i(cVar);
                    }
                } else {
                    if (e6c3.b == null) {
                        e6c3.b = new MapView(applicationContext);
                    }
                    MapView mapView = e6c3.b;
                    if (mapView != null) {
                        ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(-1, -1);
                        ViewGroup viewGroup3 = e6c3.f3563a;
                        if (viewGroup3 != null) {
                            viewGroup3.addView(mapView, 0, layoutParams2);
                        }
                        mapView.onCreate(applicationContext, bundle);
                        e6c3.e(cVar);
                        e6c3.i(cVar);
                    }
                }
                kg8.c("BaiduMapImpl", 3, new x5c(viewGroup, cVar));
            }
            qi8.g();
            e6c e6c4 = this.b;
            if (e6c4 != null) {
                Intrinsics.checkNotNullParameter(this, "rectChangeListener");
                e6c4.e = this;
            }
            kg8.b("MapViewController", 3, "initView entranceType：" + this.e);
        }
    }

    public final void d(LatLng latLng, float f, float f2, boolean z, boolean z2) {
        boolean z3;
        dda.c cVar = new dda.c(Float.valueOf(f2), latLng, Float.valueOf(f), null, false, false, false, 0, 1016);
        if (this.e != IMapAbility.EntranceType.IMAGE_DETAIL_OUTER) {
            z3 = true;
        } else {
            z3 = false;
        }
        cVar.i = z3;
        kg8.b("MapViewController", 3, "moveToLocation MapViewAdapter " + this.b + " convertCoordOffset " + cVar.i);
        dda.a aVar = new dda.a(0);
        aVar.f3206a = z;
        e6c e6c = this.b;
        if (e6c != null) {
            Intrinsics.checkNotNullParameter(cVar, "cameraConfig");
            Intrinsics.checkNotNullParameter(aVar, "ainimateConfig");
            kg8.c("BaiduMapImpl", 3, new p6c(e6c, cVar, aVar, z2));
            e6c.l = z2;
            MapStatusUpdate f3 = e6c.f(cVar);
            if (aVar.f3206a) {
                BaiduMap baiduMap = e6c.d;
                if (baiduMap != null) {
                    baiduMap.animateMapStatus(f3);
                    return;
                }
                return;
            }
            BaiduMap baiduMap2 = e6c.d;
            if (baiduMap2 != null) {
                baiduMap2.setMapStatus(f3);
            }
        }
    }
}
