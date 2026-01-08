package com.baidu.mapapi.map;

import android.graphics.Point;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.map.b;

/* loaded from: classes.dex */
public final class UiSettings {

    /* renamed from: a  reason: collision with root package name */
    private b f734a;

    public UiSettings(b bVar) {
        this.f734a = bVar;
    }

    public boolean isCompassEnabled() {
        return this.f734a.k();
    }

    public boolean isOverlookingGesturesEnabled() {
        return this.f734a.N();
    }

    public boolean isRotateGesturesEnabled() {
        return this.f734a.O();
    }

    public boolean isScrollGesturesEnabled() {
        return this.f734a.Q();
    }

    public boolean isZoomGesturesEnabled() {
        return this.f734a.S();
    }

    public void setAllGesturesEnabled(boolean z) {
        setRotateGesturesEnabled(z);
        setScrollGesturesEnabled(z);
        setOverlookingGesturesEnabled(z);
        setZoomGesturesEnabled(z);
        setDoubleClickZoomEnabled(z);
        setTwoTouchClickZoomEnabled(z);
        setDoubleClickMoveZoomEnable(z);
    }

    public void setCompassEnabled(boolean z) {
        this.f734a.f(z);
    }

    public void setDoubleClickGesturesCenter(boolean z) {
        this.f734a.i(z);
    }

    public void setDoubleClickMoveZoomEnable(boolean z) {
        this.f734a.j(z);
    }

    public void setDoubleClickZoomEnabled(boolean z) {
        this.f734a.k(z);
    }

    public void setEnlargeCenterWithDoubleClickEnable(boolean z) {
        this.f734a.l(z);
    }

    public void setFlingEnable(boolean z) {
        this.f734a.m(z);
    }

    public void setInertialAnimation(boolean z) {
        this.f734a.p(z);
    }

    public void setLatLngGesturesCenter(LatLng latLng) {
        this.f734a.a(latLng);
    }

    public void setOverlookingGesturesEnabled(boolean z) {
        this.f734a.u(z);
    }

    public void setPointGesturesCenter(Point point) {
        this.f734a.b(point);
    }

    public void setRotateGesturesEnabled(boolean z) {
        this.f734a.v(z);
    }

    public void setScrollGesturesEnabled(boolean z) {
        this.f734a.y(z);
    }

    public void setTwoTouchClickZoomEnabled(boolean z) {
        this.f734a.A(z);
    }

    public void setZoomGesturesEnabled(boolean z) {
        this.f734a.B(z);
    }
}
