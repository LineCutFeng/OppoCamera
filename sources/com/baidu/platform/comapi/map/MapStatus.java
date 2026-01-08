package com.baidu.platform.comapi.map;

import com.oplus.aiunit.vision.tue;
import java.io.Serializable;

/* loaded from: classes.dex */
public class MapStatus implements Serializable {
    public float adapterZoomUnits;
    public int animationTime;
    public int animationType;
    public boolean bOverlookSpringback;
    public boolean bfpp;
    public double centerPtX;
    public double centerPtY;
    public double centerPtZ;
    public GeoBound geoRound;
    public int hasAnimation;
    public boolean isBirdEye;
    public float level;
    public int minOverlooking;
    public double overlooking;
    public String panoId;
    public float roadOffsetX;
    public float roadOffsetY;
    public int rotation;
    public int streetExt;
    public float streetIndicateAngle;
    public WinRound winRound;
    public float xOffset;
    public float xScreenOffset;
    public float yOffset;
    public float yScreenOffset;

    /* loaded from: classes.dex */
    public static class GeoBound implements Serializable {
        public long left = 0;
        public long right = 0;
        public long top = 0;
        public long bottom = 0;

        @Override // java.lang.Object
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof GeoBound)) {
                return false;
            }
            GeoBound geoBound = (GeoBound) obj;
            if (this.bottom == geoBound.bottom && this.left == geoBound.left && this.right == geoBound.right && this.top == geoBound.top) {
                return true;
            }
            return false;
        }

        @Override // java.lang.Object
        public int hashCode() {
            long j = this.bottom;
            long j2 = this.left;
            long j3 = this.right;
            long j4 = this.top;
            return ((((((((int) (j ^ (j >>> 32))) + 31) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31) + ((int) ((j4 >>> 32) ^ j4));
        }
    }

    /* loaded from: classes.dex */
    public static class WinRound implements Serializable {
        public int left = 0;
        public int right = 0;
        public int top = 0;
        public int bottom = 0;

        @Override // java.lang.Object
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof WinRound)) {
                return false;
            }
            WinRound winRound = (WinRound) obj;
            if (this.bottom == winRound.bottom && this.left == winRound.left && this.right == winRound.right && this.top == winRound.top) {
                return true;
            }
            return false;
        }

        @Override // java.lang.Object
        public int hashCode() {
            return ((((((this.bottom + 31) * 31) + this.left) * 31) + this.right) * 31) + this.top;
        }
    }

    public MapStatus() {
        this.animationType = 0;
        this.level = -1.0f;
        this.rotation = -1;
        this.overlooking = -1.0d;
        this.centerPtX = -1.0d;
        this.centerPtY = -1.0d;
        this.centerPtZ = 0.0d;
        this.xOffset = 0.0f;
        this.yOffset = 0.0f;
        this.winRound = new WinRound();
        this.geoRound = new GeoBound();
        this.bfpp = false;
        this.panoId = "";
        this.streetIndicateAngle = 0.0f;
        this.isBirdEye = false;
        this.streetExt = 0;
        this.roadOffsetX = 0.0f;
        this.roadOffsetY = 0.0f;
        this.bOverlookSpringback = false;
        this.minOverlooking = -1;
        this.xScreenOffset = 0.0f;
        this.yScreenOffset = 0.0f;
        this.adapterZoomUnits = 0.0f;
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        if (!(obj instanceof MapStatus)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        MapStatus mapStatus = (MapStatus) obj;
        if (this.centerPtX != mapStatus.centerPtX || this.centerPtY != mapStatus.centerPtY || this.centerPtZ != mapStatus.centerPtZ || this.bfpp != mapStatus.bfpp) {
            return false;
        }
        GeoBound geoBound = this.geoRound;
        if (geoBound == null) {
            if (mapStatus.geoRound != null) {
                return false;
            }
        } else if (!geoBound.equals(mapStatus.geoRound)) {
            return false;
        }
        if (Float.floatToIntBits(this.level) != Float.floatToIntBits(mapStatus.level) || Double.doubleToLongBits(this.overlooking) != Double.doubleToLongBits(mapStatus.overlooking) || this.rotation != mapStatus.rotation || this.yOffset != mapStatus.yOffset || this.xOffset != mapStatus.xOffset || this.xScreenOffset != mapStatus.xScreenOffset || this.yScreenOffset != mapStatus.yScreenOffset || this.adapterZoomUnits != mapStatus.adapterZoomUnits) {
            return false;
        }
        WinRound winRound = this.winRound;
        if (winRound == null) {
            if (mapStatus.winRound != null) {
                return false;
            }
        } else if (!winRound.equals(mapStatus.winRound)) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        double d = (((((((this.centerPtX + 31.0d) * 31.0d) + this.centerPtY) * 31.0d) + this.centerPtZ) * 31.0d) + (this.bfpp ? 1.0d : 0.0d)) * 31.0d;
        GeoBound geoBound = this.geoRound;
        int i2 = 0;
        if (geoBound == null) {
            i = 0;
        } else {
            i = geoBound.hashCode();
        }
        double floatToIntBits = (((((((d + ((double) i)) * 31.0d) + ((double) Float.floatToIntBits(this.level))) * 31.0d) + this.overlooking) * 31.0d) + ((double) this.rotation)) * 31.0d;
        WinRound winRound = this.winRound;
        if (winRound != null) {
            i2 = winRound.hashCode();
        }
        return (int) (floatToIntBits + ((double) i2));
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("MapStatus{level=");
        sb.append(this.level);
        sb.append(", rotation=");
        sb.append(this.rotation);
        sb.append(", overlooking=");
        sb.append(this.overlooking);
        sb.append(", centerPtX=");
        sb.append(this.centerPtX);
        sb.append(", centerPtY=");
        sb.append(this.centerPtY);
        sb.append(", centerPtZ=");
        sb.append(this.centerPtZ);
        sb.append(", winRound=");
        sb.append(this.winRound);
        sb.append(", geoRound=");
        sb.append(this.geoRound);
        sb.append(", xOffset=");
        sb.append(this.xOffset);
        sb.append(", yOffset=");
        sb.append(this.yOffset);
        sb.append(", bfpp=");
        sb.append(this.bfpp);
        sb.append(", panoId='");
        sb.append(this.panoId);
        sb.append("', streetIndicateAngle=");
        sb.append(this.streetIndicateAngle);
        sb.append(", isBirdEye=");
        sb.append(this.isBirdEye);
        sb.append(", streetExt=");
        sb.append(this.streetExt);
        sb.append(", roadOffsetX=");
        sb.append(this.roadOffsetX);
        sb.append(", roadOffsetY=");
        sb.append(this.roadOffsetY);
        sb.append(", xScreenOffset=");
        sb.append(this.xScreenOffset);
        sb.append(", yScreenOffset=");
        sb.append(this.yScreenOffset);
        sb.append(", adapterZoomUnits=");
        return tue.b(sb, this.adapterZoomUnits, '}');
    }

    public MapStatus(MapStatus mapStatus) {
        this.animationType = 0;
        this.level = mapStatus.level;
        this.rotation = mapStatus.rotation;
        this.overlooking = mapStatus.overlooking;
        this.centerPtX = mapStatus.centerPtX;
        this.centerPtY = mapStatus.centerPtY;
        this.centerPtZ = mapStatus.centerPtZ;
        this.xOffset = mapStatus.xOffset;
        this.yOffset = mapStatus.yOffset;
        this.winRound = mapStatus.winRound;
        this.geoRound = mapStatus.geoRound;
        this.bfpp = mapStatus.bfpp;
        this.panoId = mapStatus.panoId;
        this.streetIndicateAngle = mapStatus.streetIndicateAngle;
        this.isBirdEye = mapStatus.isBirdEye;
        this.streetExt = mapStatus.streetExt;
        this.roadOffsetX = mapStatus.roadOffsetX;
        this.roadOffsetY = mapStatus.roadOffsetY;
        this.bOverlookSpringback = mapStatus.bOverlookSpringback;
        this.minOverlooking = mapStatus.minOverlooking;
        this.xScreenOffset = mapStatus.xScreenOffset;
        this.yScreenOffset = mapStatus.yScreenOffset;
        this.adapterZoomUnits = mapStatus.adapterZoomUnits;
    }
}
