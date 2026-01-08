package com.baidu.platform.comapi.basestruct;

/* loaded from: classes.dex */
public class GeoPoint {

    /* renamed from: a  reason: collision with root package name */
    private double f1041a;
    private double b;

    public GeoPoint(int i, int i2) {
        this.f1041a = (double) i;
        this.b = (double) i2;
    }

    public boolean equals(Object obj) {
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        GeoPoint geoPoint = (GeoPoint) obj;
        if (Math.abs(this.f1041a - geoPoint.f1041a) > 1.0E-6d || Math.abs(this.b - geoPoint.b) > 1.0E-6d) {
            return false;
        }
        return true;
    }

    public double getLatitude() {
        return this.f1041a;
    }

    public double getLatitudeE6() {
        return this.f1041a;
    }

    public double getLongitude() {
        return this.b;
    }

    public double getLongitudeE6() {
        return this.b;
    }

    public int hashCode() {
        return toString().hashCode();
    }

    public void setLatitude(double d) {
        this.f1041a = d;
    }

    public void setLatitudeE6(double d) {
        this.f1041a = d;
    }

    public void setLongitude(double d) {
        this.b = d;
    }

    public void setLongitudeE6(double d) {
        this.b = d;
    }

    public String toString() {
        return "GeoPoint: Latitude: " + this.f1041a + ", Longitude: " + this.b;
    }

    public void setLatitude(int i) {
        this.f1041a = (double) i;
    }

    public void setLongitude(int i) {
        this.b = (double) i;
    }

    public GeoPoint(double d, double d2) {
        this.f1041a = d;
        this.b = d2;
    }
}
