package com.oplus.tbluniformeditor.meicam.bean.mask;

import com.meicam.sdk.NvsMaskRegionInfo;
import com.meicam.sdk.NvsPosition2D;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public class NveMaskRegionInfo {
    private List<NveRegionInfo> mRegionInfoArray = new ArrayList();

    private void fillRegionInfoArray(NvsMaskRegionInfo nvsMaskRegionInfo) {
        NveMirror mirror2;
        for (NveRegionInfo nveRegionInfo : this.mRegionInfoArray) {
            NvsMaskRegionInfo.RegionInfo regionInfo = new NvsMaskRegionInfo.RegionInfo(nveRegionInfo.getType());
            List<NvsPosition2D> points = regionInfo.getPoints();
            if (points.size() != 0) {
                points.clear();
            }
            for (NvePosition2D nvePosition2D : nveRegionInfo.getPoints()) {
                points.add(new NvsPosition2D(nvePosition2D.getX(), nvePosition2D.getY()));
            }
            NvsMaskRegionInfo.Ellipse2D ellipse2D = regionInfo.getEllipse2D();
            NveEllipse2D ellipse2D2 = nveRegionInfo.getEllipse2D();
            ellipse2D.setA(ellipse2D2.getA());
            ellipse2D.setB(ellipse2D2.getB());
            ellipse2D.setTheta(ellipse2D2.getTheta());
            ellipse2D.setCenter(new NvsPosition2D(ellipse2D2.getCenter().getX(), ellipse2D2.getCenter().getY()));
            NvsMaskRegionInfo.Transform2D transform2D = regionInfo.getTransform2D();
            NveTransform2D transform2D2 = nveRegionInfo.getTransform2D();
            transform2D.setAnchor(new NvsPosition2D(transform2D2.getAnchor().getX(), transform2D2.getAnchor().getY()));
            transform2D.setScale(new NvsPosition2D(transform2D2.getScale().getX(), transform2D2.getScale().getY()));
            transform2D.setTranslation(new NvsPosition2D(transform2D2.getTranslation().getX(), transform2D2.getTranslation().getY()));
            transform2D.setRotation(transform2D2.getRotation());
            NvsMaskRegionInfo.Mirror mirror3 = regionInfo.getMirror();
            if (!(mirror3 == null || (mirror2 = nveRegionInfo.getMirror()) == null)) {
                mirror3.setTheta(mirror2.getTheta());
                mirror3.setDistance(mirror2.getDistance());
                NvePosition2D center = mirror2.getCenter();
                if (center != null) {
                    mirror3.setCenter(new NvsPosition2D(center.getX(), center.getY()));
                }
            }
            nvsMaskRegionInfo.addRegionInfo(regionInfo);
        }
    }

    public void addRegionInfo(NveRegionInfo nveRegionInfo) {
        this.mRegionInfoArray.add(nveRegionInfo);
    }

    public NvsMaskRegionInfo getNvsMaskRegionInfo() {
        NvsMaskRegionInfo nvsMaskRegionInfo = new NvsMaskRegionInfo();
        List<NveRegionInfo> list = this.mRegionInfoArray;
        if (list != null && list.size() > 0) {
            fillRegionInfoArray(nvsMaskRegionInfo);
        }
        return nvsMaskRegionInfo;
    }

    public List<NveRegionInfo> getRegionInfoArray() {
        return this.mRegionInfoArray;
    }

    public void removeRegionInfoByIndex(int i) {
        if (i >= 0 && i < this.mRegionInfoArray.size()) {
            this.mRegionInfoArray.remove(i);
        }
    }

    public void setRegionInfoArray(List<NveRegionInfo> list) {
        this.mRegionInfoArray = list;
    }
}
