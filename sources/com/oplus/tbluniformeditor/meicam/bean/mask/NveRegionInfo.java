package com.oplus.tbluniformeditor.meicam.bean.mask;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public class NveRegionInfo {
    private int mType;
    private List<NvePosition2D> mPoints = new ArrayList();
    private NveMirror mMirror = new NveMirror();
    private NveEllipse2D mEllipse2D = new NveEllipse2D();
    private NveTransform2D mTransform2D = new NveTransform2D();

    public NveRegionInfo(int i) {
        this.mType = i;
    }

    public NveEllipse2D getEllipse2D() {
        return this.mEllipse2D;
    }

    public NveMirror getMirror() {
        return this.mMirror;
    }

    public List<NvePosition2D> getPoints() {
        return this.mPoints;
    }

    public NveTransform2D getTransform2D() {
        return this.mTransform2D;
    }

    public int getType() {
        return this.mType;
    }

    public void setEllipse2D(NveEllipse2D nveEllipse2D) {
        this.mEllipse2D = nveEllipse2D;
    }

    public void setMirror(NveMirror nveMirror) {
        this.mMirror = nveMirror;
    }

    public void setPoints(List<NvePosition2D> list) {
        this.mPoints = list;
    }

    public void setTransform2D(NveTransform2D nveTransform2D) {
        this.mTransform2D = nveTransform2D;
    }

    public void setType(int i) {
        this.mType = i;
    }
}
