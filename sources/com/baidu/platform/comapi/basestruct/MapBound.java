package com.baidu.platform.comapi.basestruct;

import java.io.Serializable;

/* loaded from: classes.dex */
public class MapBound implements Serializable {
    public Point leftBottomPt = new Point();
    public Point rightTopPt = new Point();

    public MapBound() {
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MapBound)) {
            return false;
        }
        MapBound mapBound = (MapBound) obj;
        Point point = this.leftBottomPt;
        if (point == null ? mapBound.leftBottomPt != null : !point.equals(mapBound.leftBottomPt)) {
            return false;
        }
        Point point2 = this.rightTopPt;
        if (point2 != null) {
            if (point2.equals(mapBound.rightTopPt)) {
                return true;
            }
        } else if (mapBound.rightTopPt == null) {
            return true;
        }
        return false;
    }

    public Point getCenterPt() {
        return new Point((this.rightTopPt.getIntX() + this.leftBottomPt.getIntX()) / 2, (this.rightTopPt.getIntY() + this.leftBottomPt.getIntY()) / 2);
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        Point point = this.leftBottomPt;
        int i2 = 0;
        if (point != null) {
            i = point.hashCode();
        } else {
            i = 0;
        }
        int i3 = i * 31;
        Point point2 = this.rightTopPt;
        if (point2 != null) {
            i2 = point2.hashCode();
        }
        return i3 + i2;
    }

    public void setLeftBottomPt(int i, int i2) {
        this.leftBottomPt.setTo((double) i, (double) i2);
    }

    public void setRightTopPt(int i, int i2) {
        this.rightTopPt.setTo((double) i, (double) i2);
    }

    public String toQuery() {
        return String.format("(%d,%d;%d,%d)", Integer.valueOf(this.leftBottomPt.getIntX()), Integer.valueOf(this.leftBottomPt.getIntY()), Integer.valueOf(this.rightTopPt.getIntX()), Integer.valueOf(this.rightTopPt.getIntY()));
    }

    @Override // java.lang.Object
    public String toString() {
        return "MapBound{leftBottomPt=" + this.leftBottomPt + ", rightTopPt=" + this.rightTopPt + '}';
    }

    public void setLeftBottomPt(Point point) {
        this.leftBottomPt.setTo(point);
    }

    public void setRightTopPt(Point point) {
        this.rightTopPt.setTo(point);
    }

    public MapBound(int i, int i2, int i3, int i4) {
        setLeftBottomPt(i, i2);
        setRightTopPt(i3, i4);
    }
}
