package com.baidu.platform.comapi.map;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.map.OverlayItem;
import com.baidu.platform.comapi.util.c;
import com.baidu.platform.comjni.tools.ParcelItem;
import com.oplus.dmp.sdk.index.IndexProtocol;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class ItemizedOverlay<Item extends OverlayItem> extends Overlay implements Comparator<Integer> {
    protected Drawable c;
    protected MapSurfaceView d;
    protected MapTextureView e;
    protected boolean f;
    protected Drawable g;
    protected OverlayItem h;
    protected int j;
    protected int i = 0;

    /* renamed from: a  reason: collision with root package name */
    protected ArrayList<OverlayItem> f1090a = new ArrayList<>();
    protected ArrayList<Integer> b = new ArrayList<>();

    public ItemizedOverlay(Drawable drawable, MapSurfaceView mapSurfaceView) {
        this.mType = 27;
        this.c = drawable;
        this.d = mapSurfaceView;
        this.mLayerID = 0;
    }

    private void a(List<OverlayItem> list, boolean z) {
        a(list, z, false);
    }

    public void addItem(OverlayItem overlayItem) {
        if (overlayItem != null) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(overlayItem);
            addItem(arrayList);
        }
    }

    public void addItemsByReplace(List<OverlayItem> list) {
        a(list, false, true);
    }

    public synchronized void b(boolean z) {
        this.f = z;
    }

    public void c() {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f1090a);
        }
        removeAll();
        addItem(arrayList);
    }

    public ArrayList<OverlayItem> getAllItem() {
        return this.f1090a;
    }

    public GeoPoint getCenter() {
        int a2 = a(0);
        if (a2 == -1) {
            return null;
        }
        return getItem(a2).getPoint();
    }

    public final OverlayItem getItem(int i) {
        ArrayList arrayList;
        if (this.f1090a == null) {
            return null;
        }
        synchronized (this) {
            arrayList = new ArrayList(this.f1090a);
        }
        if (arrayList.size() <= i || i < 0) {
            return null;
        }
        return (OverlayItem) arrayList.get(i);
    }

    public int getLatSpanE6() {
        return a(true);
    }

    public int getLonSpanE6() {
        return a(false);
    }

    public int getUpdateType() {
        return this.i;
    }

    public void initLayer() {
        long AddLayer = this.d.getController().getBaseMap().AddLayer(0, 0, MapController.ITEM_LAYER_TAG);
        this.mLayerID = AddLayer;
        if (AddLayer == 0) {
            throw new RuntimeException("can not add new layer");
        }
    }

    public boolean onTap(int i) {
        return false;
    }

    public boolean removeAll() {
        synchronized (this) {
            if (this.f1090a.isEmpty()) {
                return false;
            }
            if (!(this.d.getController() == null || this.d.getController().getBaseMap() == null)) {
                this.d.getController().getBaseMap().ClearLayer(this.mLayerID);
            }
            synchronized (this) {
                this.f1090a.clear();
                this.f = true;
            }
            return true;
        }
    }

    public boolean removeItem(OverlayItem overlayItem) {
        if (this.mLayerID == 0) {
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("itemaddr", this.mLayerID);
        if (overlayItem.getId().equals("")) {
            return false;
        }
        bundle.putString("id", overlayItem.getId());
        if (!this.d.getController().getBaseMap().RemoveItemData(bundle)) {
            return false;
        }
        synchronized (this) {
            this.f1090a.remove(overlayItem);
            this.f = true;
        }
        return true;
    }

    public boolean removeOneItem(Iterator<OverlayItem> it, OverlayItem overlayItem) {
        if (this.mLayerID == 0) {
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("itemaddr", this.mLayerID);
        if (overlayItem.getId().equals("")) {
            return false;
        }
        bundle.putString("id", overlayItem.getId());
        if (!this.d.getController().getBaseMap().RemoveItemData(bundle)) {
            return false;
        }
        it.remove();
        synchronized (this) {
            this.f = true;
        }
        return true;
    }

    public void setFocus(int i, boolean z) {
        OverlayItem item;
        ArrayList arrayList;
        if (this.h != null && (item = getItem(i)) != null) {
            if (z) {
                this.h.setGeoPoint(new GeoPoint(item.getPoint().getLatitude(), item.getPoint().getLongitude()));
                synchronized (this) {
                    arrayList = new ArrayList(this.f1090a);
                }
                if (arrayList.contains(this.h)) {
                    updateItem(this.h);
                } else {
                    addItem(this.h);
                }
            } else {
                removeItem(this.h);
            }
            MapSurfaceView mapSurfaceView = this.d;
            if (mapSurfaceView != null) {
                mapSurfaceView.refresh(this);
            }
        }
    }

    public void setFocusMarker(Drawable drawable) {
        this.g = drawable;
        if (this.h == null) {
            this.h = new OverlayItem(null, "", "");
        }
        this.h.setMarker(this.g);
    }

    public void setUpdateType(int i) {
        this.i = i;
    }

    public void setmMarker(Drawable drawable) {
        this.c = drawable;
    }

    public synchronized int size() {
        int i;
        ArrayList<OverlayItem> arrayList = this.f1090a;
        if (arrayList == null) {
            i = 0;
        } else {
            i = arrayList.size();
        }
        return i;
    }

    public boolean updateItem(OverlayItem overlayItem) {
        ArrayList arrayList;
        boolean z;
        if (overlayItem == null || overlayItem.getId().equals("")) {
            return false;
        }
        synchronized (this) {
            arrayList = new ArrayList(this.f1090a);
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                if (overlayItem.getId().equals(((OverlayItem) it.next()).getId())) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        if (!z) {
            return false;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(overlayItem);
        a(arrayList2, true);
        return true;
    }

    private void a(List<OverlayItem> list, boolean z, boolean z2) {
        GeoPoint geoPoint;
        if (z2) {
            synchronized (this) {
                ArrayList<OverlayItem> arrayList = this.f1090a;
                if (arrayList != null) {
                    arrayList.clear();
                }
            }
        }
        if (this.mLayerID != 0) {
            Bundle bundle = new Bundle();
            bundle.clear();
            ArrayList arrayList2 = new ArrayList();
            bundle.putLong("itemaddr", this.mLayerID);
            bundle.putInt("bshow", 1);
            if (z) {
                bundle.putString("extparam", IndexProtocol.METHOD_UPDATE);
            }
            for (int i = 0; i < list.size(); i++) {
                OverlayItem overlayItem = list.get(i);
                if (overlayItem.getMarker() == null) {
                    overlayItem.setMarker(this.c);
                }
                if (TextUtils.isEmpty(overlayItem.getId())) {
                    overlayItem.setId(o.a());
                }
                ParcelItem parcelItem = new ParcelItem();
                Drawable marker = overlayItem.getMarker();
                byte[] gifData = overlayItem.getGifData();
                if (marker != null || gifData != null) {
                    Bundle bundle2 = new Bundle();
                    if (overlayItem.getCoordType() == OverlayItem.CoordType.CoordType_BD09LL) {
                        geoPoint = l.a(overlayItem.getPoint());
                    } else {
                        geoPoint = overlayItem.getPoint();
                    }
                    bundle2.putDouble("x", geoPoint.getLongitude());
                    bundle2.putDouble("y", geoPoint.getLatitude());
                    bundle2.putFloat(MapBundleKey.MapObjKey.OBJ_GEO_Z, overlayItem.getGeoZ());
                    bundle2.putInt(MapBundleKey.MapObjKey.OBJ_INDOOR_POI, overlayItem.getIndoorPoi());
                    bundle2.putInt("showLR", 1);
                    bundle2.putInt("iconwidth", 0);
                    bundle2.putInt("iconlayer", 1);
                    bundle2.putFloat("ax", overlayItem.getAnchorX());
                    bundle2.putFloat("ay", overlayItem.getAnchorY());
                    bundle2.putInt("bound", overlayItem.getBound());
                    bundle2.putInt("level", overlayItem.getLevel());
                    bundle2.putInt("mask", overlayItem.getMask());
                    bundle2.putString("popname", "" + overlayItem.getId());
                    if (gifData != null) {
                        bundle2.putFloat("gifscale", overlayItem.getScale());
                        bundle2.putInt("gifsize", gifData.length);
                        bundle2.putByteArray("imgdata", gifData);
                        bundle2.putInt("imgindex", a());
                    } else {
                        Bitmap a2 = c.a(marker);
                        if (a2 != null) {
                            bundle2.putInt("imgindex", overlayItem.getResId());
                            bundle2.putInt("imgW", a2.getWidth());
                            bundle2.putInt("imgH", a2.getHeight());
                            if (z || !a(overlayItem)) {
                                ByteBuffer allocate = ByteBuffer.allocate(a2.getHeight() * a2.getWidth() * 4);
                                a2.copyPixelsToBuffer(allocate);
                                bundle2.putByteArray("imgdata", allocate.array());
                            } else {
                                bundle2.putByteArray("imgdata", null);
                            }
                        }
                    }
                    String[] a3 = a(overlayItem.getClickRect());
                    if (a3 != null && a3.length > 0) {
                        bundle2.putStringArray("clickrect", a3);
                    }
                    bundle2.putBundle("animate", overlayItem.getAnimate());
                    bundle2.putBundle("delay", overlayItem.getDelay());
                    parcelItem.setBundle(bundle2);
                    arrayList2.add(parcelItem);
                    if (!z) {
                        this.f1090a.add(overlayItem);
                    }
                }
            }
            if (arrayList2.size() > 0) {
                ParcelItem[] parcelItemArr = new ParcelItem[arrayList2.size()];
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    parcelItemArr[i2] = (ParcelItem) arrayList2.get(i2);
                }
                bundle.putParcelableArray("itemdatas", parcelItemArr);
                this.d.getController().getBaseMap().AddItemData(bundle, z2);
            }
            synchronized (this) {
                this.f = true;
            }
        } else if (!z) {
            synchronized (this) {
                ArrayList<OverlayItem> arrayList3 = this.f1090a;
                if (!(arrayList3 == null || list == null)) {
                    arrayList3.addAll(list);
                }
            }
        }
    }

    public boolean b() {
        return this.f;
    }

    public int compare(Integer num, Integer num2) {
        GeoPoint point;
        GeoPoint point2;
        synchronized (this) {
            point = this.f1090a.get(num.intValue()).getPoint();
            point2 = this.f1090a.get(num2.intValue()).getPoint();
        }
        if (point.getLatitude() > point2.getLatitude()) {
            return -1;
        }
        if (point.getLatitude() < point2.getLatitude()) {
            return 1;
        }
        if (point.getLongitude() < point2.getLongitude()) {
            return -1;
        }
        if (point.getLongitude() == point2.getLongitude()) {
            return 0;
        }
        return 1;
    }

    public boolean onTap(int i, int i2, GeoPoint geoPoint) {
        return false;
    }

    public boolean onTap(GeoPoint geoPoint, MapSurfaceView mapSurfaceView) {
        return false;
    }

    public void addItem(List<OverlayItem> list) {
        a(list, false, false);
    }

    public void setFocusMarker(Drawable drawable, float f, float f2) {
        this.g = drawable;
        if (this.h == null) {
            OverlayItem overlayItem = new OverlayItem(null, "", "");
            this.h = overlayItem;
            overlayItem.setAnchor(f, f2);
        }
        this.h.setMarker(this.g);
    }

    public ItemizedOverlay(Drawable drawable, MapTextureView mapTextureView) {
        this.mType = 27;
        this.c = drawable;
        this.e = mapTextureView;
        this.mLayerID = 0;
    }

    public boolean updateItem(List<OverlayItem> list) {
        if (list == null) {
            return false;
        }
        a(list, true);
        return true;
    }

    public String[] a(ArrayList<Bundle> arrayList) {
        if (arrayList == null || arrayList.size() <= 0) {
            return null;
        }
        int size = arrayList.size();
        String[] strArr = new String[size];
        for (int i = 0; i < size; i++) {
            JSONObject jSONObject = new JSONObject();
            Bundle bundle = arrayList.get(i);
            for (String str : bundle.keySet()) {
                try {
                    jSONObject.put(str, bundle.get(str));
                } catch (JSONException unused) {
                }
            }
            strArr[i] = jSONObject.toString();
        }
        return strArr;
    }

    private int a(boolean z) {
        ArrayList arrayList;
        if (this.f1090a == null) {
            return 0;
        }
        synchronized (this) {
            if (this.f1090a.size() == 0) {
                return 0;
            }
            synchronized (this) {
                arrayList = new ArrayList(this.f1090a);
            }
            Iterator it = arrayList.iterator();
            int i = Integer.MIN_VALUE;
            int i2 = Integer.MAX_VALUE;
            while (it.hasNext()) {
                GeoPoint point = ((OverlayItem) it.next()).getPoint();
                int latitude = (int) (z ? point.getLatitude() : point.getLongitude());
                if (latitude > i) {
                    i = latitude;
                }
                if (latitude < i2) {
                    i2 = latitude;
                }
            }
            return i - i2;
        }
    }

    public int a(int i) {
        synchronized (this) {
            ArrayList<OverlayItem> arrayList = this.f1090a;
            if (!(arrayList == null || arrayList.size() == 0)) {
                return i;
            }
            return -1;
        }
    }

    public boolean a(OverlayItem overlayItem) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f1090a);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            OverlayItem overlayItem2 = (OverlayItem) it.next();
            if (overlayItem.getResId() == -1) {
                return false;
            }
            if (overlayItem2.getResId() != -1 && overlayItem.getResId() == overlayItem2.getResId()) {
                return true;
            }
        }
        return false;
    }

    private int a() {
        int i = this.j;
        if (i >= Integer.MAX_VALUE) {
            return 0;
        }
        int i2 = i + 1;
        this.j = i2;
        return i2;
    }
}
