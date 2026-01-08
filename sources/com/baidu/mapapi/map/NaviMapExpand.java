package com.baidu.mapapi.map;

import com.baidu.mapsdkplatform.comapi.map.b;
import com.baidu.mapsdkplatform.comapi.map.r;
import com.baidu.platform.comapi.map.MapSurfaceView;
import com.baidu.platform.comapi.map.MapTextureView;

/* loaded from: classes.dex */
public final class NaviMapExpand {

    /* renamed from: a  reason: collision with root package name */
    private final b f689a;
    private final r b;
    private final MapView c;
    private final MapSurfaceView d;
    private final TextureMapView e;
    private final MapTextureView f;

    public NaviMapExpand(b bVar, r rVar, MapView mapView, MapSurfaceView mapSurfaceView, TextureMapView textureMapView, MapTextureView mapTextureView) {
        this.f689a = bVar;
        this.b = rVar;
        this.c = mapView;
        this.d = mapSurfaceView;
        this.e = textureMapView;
        this.f = mapTextureView;
    }

    public void setMapLanguage(MapLanguage mapLanguage, boolean z) {
        boolean z2;
        TextureMapView textureMapView;
        MapTextureView mapTextureView;
        MapView mapView;
        MapSurfaceView mapSurfaceView;
        b bVar = this.f689a;
        if (bVar != null) {
            bVar.a(mapLanguage.ordinal(), z);
            b bVar2 = this.f689a;
            MapLanguage mapLanguage2 = MapLanguage.ENGLISH;
            if (mapLanguage != mapLanguage2) {
                z2 = true;
            } else {
                z2 = false;
            }
            bVar2.G(z2);
            r rVar = this.b;
            if (rVar == r.GLSurfaceView && (mapView = this.c) != null && (mapSurfaceView = this.d) != null) {
                mapView.updateScaleUI(mapSurfaceView.getZoomLevel());
            } else if (!(rVar != r.TextureView || (textureMapView = this.e) == null || (mapTextureView = this.f) == null)) {
                textureMapView.updateScaleUI(mapTextureView.getZoomLevel());
            }
            if (mapLanguage != mapLanguage2 && !this.f689a.v()) {
                this.f689a.r(false);
            }
        }
    }
}
