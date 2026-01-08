package com.baidu.platform.comapi.map;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;

/* loaded from: classes.dex */
public abstract class InnerOverlay extends Overlay {

    /* renamed from: a  reason: collision with root package name */
    protected String f1089a;
    protected Bundle b;
    private boolean c;
    public AppBaseMap mBaseMap;

    public InnerOverlay() {
        this.mBaseMap = null;
        this.f1089a = null;
        this.b = null;
        this.c = true;
    }

    public boolean IsOverlayShow() {
        AppBaseMap appBaseMap;
        if (this.mLayerID == 0 || (appBaseMap = this.mBaseMap) == null || appBaseMap.GetId() == 0 || !this.mBaseMap.LayersIsShow(this.mLayerID)) {
            return false;
        }
        return true;
    }

    public void SetMapParam(long j, AppBaseMap appBaseMap) {
        this.mLayerID = j;
        this.mBaseMap = appBaseMap;
    }

    public void SetOverlayShow(boolean z) {
        AppBaseMap appBaseMap;
        long j = 0;
        if (this.mLayerID != 0 && (appBaseMap = this.mBaseMap) != null && appBaseMap.GetId() != 0) {
            if (k.f1145a) {
                j = System.currentTimeMillis();
            }
            this.mBaseMap.ShowLayers(this.mLayerID, z);
            if (k.f1145a) {
                k.a("InnerOverlay", "ShowLayer:" + this.mLayerID + EventType.EventAssociationExtra.JOINT + z + " tag:" + getLayerTag() + " [" + (System.currentTimeMillis() - j) + "ms]");
            }
        }
    }

    public void UpdateOverlay() {
        AppBaseMap appBaseMap;
        long j = 0;
        if (this.mLayerID != 0 && (appBaseMap = this.mBaseMap) != null && appBaseMap.GetId() != 0) {
            if (k.f1145a) {
                j = System.currentTimeMillis();
            }
            this.mBaseMap.UpdateLayers(this.mLayerID);
            if (k.f1145a) {
                k.a("InnerOverlay", "UpdateLayer:" + this.mLayerID + " tag:" + getLayerTag() + " [" + (System.currentTimeMillis() - j) + "ms]");
            }
        }
    }

    public boolean addedToMapView() {
        long j;
        AppBaseMap appBaseMap = this.mBaseMap;
        if (!(appBaseMap == null || appBaseMap.GetId() == 0)) {
            if (k.f1145a) {
                j = System.currentTimeMillis();
            } else {
                j = 0;
            }
            this.mLayerID = this.mBaseMap.AddLayer(getUpdateType(), getUpdateTimeInterval(), getLayerTag());
            if (k.f1145a) {
                k.a("InnerOverlay", "AddLayer:" + this.mLayerID + " type:" + this.mType + " tag:" + getLayerTag() + " [" + (System.currentTimeMillis() - j) + "ms]");
            }
            long j2 = this.mLayerID;
            if (j2 != 0) {
                this.mBaseMap.SetLayersClickable(j2, this.c);
                SetOverlayShow(getDefaultShowStatus());
                return true;
            }
        }
        return false;
    }

    public void clear() {
        long j;
        if (k.f1145a) {
            j = System.currentTimeMillis();
        } else {
            j = 0;
        }
        if (!TextUtils.isEmpty(this.f1089a)) {
            this.f1089a = null;
            AppBaseMap appBaseMap = this.mBaseMap;
            if (appBaseMap != null) {
                appBaseMap.ClearLayer(this.mLayerID);
            }
        }
        if (k.f1145a) {
            k.a("InnerOverlay", "ClearLayer:" + this.mLayerID + " tag:" + getLayerTag() + " [" + (System.currentTimeMillis() - j) + "ms]");
        }
    }

    public String getData() {
        return this.f1089a;
    }

    public boolean getDefaultShowStatus() {
        return false;
    }

    public String getLayerTag() {
        return "default";
    }

    public Bundle getParam() {
        return this.b;
    }

    public int getType() {
        return this.mType;
    }

    public int getUpdateTimeInterval() {
        return 0;
    }

    public int getUpdateType() {
        return 0;
    }

    public void setClickAble(boolean z) {
        this.c = z;
        AppBaseMap appBaseMap = this.mBaseMap;
        if (appBaseMap != null && appBaseMap.GetId() != 0) {
            long j = this.mLayerID;
            if (j != 0) {
                this.mBaseMap.SetLayersClickable(j, z);
            }
        }
    }

    public void setData(String str) {
        if (str != null) {
            this.f1089a = str;
        }
    }

    public void setFocus(int i, boolean z, String str) {
        AppBaseMap appBaseMap = this.mBaseMap;
        if (appBaseMap != null && appBaseMap.GetId() != 0) {
            Bundle bundle = new Bundle();
            if (!TextUtils.isEmpty(str)) {
                bundle.putString("uid", str);
            }
            this.mBaseMap.SetFocus(this.mLayerID, (long) i, z, bundle);
        }
    }

    public void setParam(Bundle bundle) {
        this.b = bundle;
    }

    public void setType(int i) {
        this.mType = i;
    }

    public InnerOverlay(int i) {
        this.mBaseMap = null;
        this.f1089a = null;
        this.b = null;
        this.c = true;
        setType(i);
    }

    public void setFocus(int i, boolean z) {
        setFocus(i, z, null);
    }

    public InnerOverlay(int i, AppBaseMap appBaseMap) {
        this.mBaseMap = null;
        this.f1089a = null;
        this.b = null;
        this.c = true;
        setType(i);
        this.mBaseMap = appBaseMap;
    }
}
