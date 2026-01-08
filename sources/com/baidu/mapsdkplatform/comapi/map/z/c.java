package com.baidu.mapsdkplatform.comapi.map.z;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import com.baidu.mapapi.map.BM3DModelOptions;
import com.baidu.mapapi.map.track.TraceAnimationListener;
import com.baidu.mapapi.map.track.TraceOptions;
import com.baidu.mapapi.map.track.TraceOverlay;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.platform.comapi.UIMsg;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.map.MapSurfaceView;
import com.baidu.platform.comapi.map.MapTextureView;
import com.baidu.platform.comapi.map.a0;
import com.baidu.platform.comapi.map.q;
import com.baidu.platform.comapi.map.z;
import com.baidu.platform.comapi.util.MapTaskManager;
import com.baidu.platform.comapi.util.i;
import com.baidu.platform.comjni.engine.MessageProxy;
import com.oplus.aiunit.vision.uic;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* compiled from: TraceOverlayManager.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private a f934a;
    private com.baidu.mapsdkplatform.comapi.map.b b;
    private int c;
    private TraceAnimationListener d;
    private b f;
    private MapSurfaceView g;
    private MapTextureView h;
    private e e = new e();
    private volatile boolean i = false;

    /* compiled from: TraceOverlayManager.java */
    /* loaded from: classes.dex */
    public class a implements b {
        public a() {
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.z.b
        public void a(TraceOverlay traceOverlay) {
            c.this.e(traceOverlay);
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.z.b
        public void b(TraceOverlay traceOverlay) {
            c.this.a();
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.z.b
        public void c(TraceOverlay traceOverlay) {
            c.this.c(traceOverlay);
        }
    }

    /* compiled from: TraceOverlayManager.java */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TraceOverlay f936a;

        public b(TraceOverlay traceOverlay) {
            this.f936a = traceOverlay;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.this.f934a != null && c.this.b != null) {
                c.this.d(this.f936a);
                c.this.f934a.a();
            }
        }
    }

    /* compiled from: TraceOverlayManager.java */
    /* renamed from: com.baidu.mapsdkplatform.comapi.map.z.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class RunnableC0032c implements Runnable {
        public RunnableC0032c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.f934a.a();
        }
    }

    /* compiled from: TraceOverlayManager.java */
    /* loaded from: classes.dex */
    public class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TraceOverlay f938a;

        public d(TraceOverlay traceOverlay) {
            this.f938a = traceOverlay;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.d(this.f938a);
            c.this.f934a.a();
        }
    }

    /* compiled from: TraceOverlayManager.java */
    @SuppressLint({"HandlerLeak"})
    /* loaded from: classes.dex */
    public class e extends i {
        public e() {
            super(Looper.getMainLooper());
        }

        @Override // com.baidu.platform.comapi.util.i
        public void a(Message message) {
            int i = message.what;
            if (i == 65302) {
                int i2 = message.arg1;
                if (i2 > 0 && i2 <= 1000 && c.this.d != null) {
                    c.this.d.onTraceAnimationUpdate(((float) message.arg1) / 10.0f);
                }
                if (message.arg2 == 1 && c.this.d != null) {
                    c.this.d.onTraceAnimationFinish();
                }
            } else if (i == 65303 && c.this.d != null) {
                c.this.d.onTraceUpdatePosition(CoordUtil.mc2ll(new GeoPoint((double) (((float) message.arg2) / 100.0f), (double) (((float) message.arg1) / 100.0f))));
            }
        }
    }

    public c(MapSurfaceView mapSurfaceView) {
        this.c = 1;
        if (mapSurfaceView != null) {
            this.f934a = new a();
            this.g = mapSurfaceView;
            this.b = mapSurfaceView.getBaseMap();
            mapSurfaceView.addOverlay(this.f934a);
            this.f934a.SetOverlayShow(true);
            this.c = 1;
        }
    }

    private Bundle a(BM3DModelOptions bM3DModelOptions) {
        if (bM3DModelOptions == null) {
            return null;
        }
        Bundle a2 = uic.a("icon_3D", 1);
        a2.putInt("modelType", bM3DModelOptions.getBM3DModelType().ordinal());
        a2.putString("modelPath", bM3DModelOptions.getModelPath());
        a2.putString("modelName", bM3DModelOptions.getModelName());
        a2.putFloat("scale", bM3DModelOptions.getScale());
        a2.putBoolean("zoomFixed", bM3DModelOptions.isZoomFixed());
        a2.putInt("yawAxis", bM3DModelOptions.getYawAxis());
        a2.putFloat("rotateX", bM3DModelOptions.getRotateX());
        a2.putFloat("rotateY", bM3DModelOptions.getRotateY());
        a2.putFloat("rotateZ", bM3DModelOptions.getRotateZ());
        a2.putFloat("offsetX", bM3DModelOptions.getOffsetX());
        a2.putFloat("offsetY", bM3DModelOptions.getOffsetY());
        a2.putFloat("offsetZ", bM3DModelOptions.getOffsetZ());
        if (bM3DModelOptions.isSkeletonAnimationEnable()) {
            a2.putInt("animationIndex", bM3DModelOptions.getAnimationIndex());
            a2.putBoolean("animationIsEnable", bM3DModelOptions.isSkeletonAnimationEnable());
            a2.putInt("animationRepeatCount", bM3DModelOptions.getAnimationRepeatCount());
            a2.putFloat("animationSpeed", bM3DModelOptions.getAnimationSpeed());
        }
        return a2;
    }

    /* access modifiers changed from: private */
    public void d(TraceOverlay traceOverlay) {
        if (!(this.f934a == null || traceOverlay == null)) {
            boolean isAnimate = traceOverlay.isAnimate();
            this.f934a.a(isAnimate, traceOverlay.getAnimationTime(), traceOverlay.getAnimationDuration(), traceOverlay.getAnimationType());
            this.f934a.b(traceOverlay.isRotateWhenTrack());
            q qVar = new q(new z().a(-15794282).b(14));
            qVar.a(b(traceOverlay));
            if (traceOverlay.isUseColorArray()) {
                qVar.a(traceOverlay.isUseColorArray());
                int[] a2 = a(traceOverlay);
                for (int i = 0; i < a2.length; i++) {
                    int i2 = a2[i];
                    a2[i] = ((i2 >> 16) & 255) | (-16777216 & i2) | ((i2 & 255) << 16) | (65280 & i2);
                }
                qVar.a(a2);
            }
            qVar.a(new a0().d(-1).a(traceOverlay.getColor()).b(traceOverlay.getWidth()));
            qVar.c = traceOverlay.isTrackMove();
            qVar.d = traceOverlay.isPointMove();
            qVar.e = !traceOverlay.isDataReduction();
            qVar.f = !traceOverlay.isDataSmooth();
            qVar.j = traceOverlay.isTrackBloom();
            qVar.k = traceOverlay.getBloomSpeed();
            qVar.a(isAnimate, traceOverlay.getAnimationTime(), traceOverlay.getAnimationType());
            if (traceOverlay.getIcon() != null) {
                qVar.h = false;
                this.f934a.setParam(a(traceOverlay.getIcon().getBitmap()));
            }
            BM3DModelOptions icon3D = traceOverlay.getIcon3D();
            if (icon3D != null) {
                qVar.h = true;
                this.f934a.setParam(a(icon3D));
            }
            this.f934a.a(qVar);
        }
    }

    /* access modifiers changed from: private */
    public void e(TraceOverlay traceOverlay) {
        if (traceOverlay != null && this.f934a != null) {
            if (traceOverlay.isStatusChanged()) {
                this.f934a.a(traceOverlay.isOnPause());
                this.f934a.c(true);
                MapTaskManager.getDefaultThreadPool().execute(new RunnableC0032c());
                return;
            }
            this.f934a.clear();
            MapTaskManager.getDefaultThreadPool().execute(new d(traceOverlay));
        }
    }

    private List<GeoPoint> b(TraceOverlay traceOverlay) {
        if (traceOverlay == null || traceOverlay.getPoints() == null) {
            return null;
        }
        LatLngBounds.Builder builder = new LatLngBounds.Builder();
        ArrayList arrayList = new ArrayList();
        for (LatLng latLng : traceOverlay.getPoints()) {
            arrayList.add(CoordUtil.ll2mc(latLng));
            builder.include(latLng);
        }
        return arrayList;
    }

    public void c() {
        this.f = new a();
        MessageProxy.registerMessageHandler(UIMsg.MsgDefine.V_WM_TRACK_MOVE_PROGRESS, this.e);
        MessageProxy.registerMessageHandler(UIMsg.MsgDefine.V_WM_TRACK_MOVE_POSITION, this.e);
    }

    /* access modifiers changed from: private */
    public boolean c(TraceOverlay traceOverlay) {
        if (!(traceOverlay == null || this.f934a == null)) {
            e();
        }
        return false;
    }

    public void e() {
        MapTextureView mapTextureView;
        MapSurfaceView mapSurfaceView;
        MessageProxy.unRegisterMessageHandler(UIMsg.MsgDefine.V_WM_TRACK_MOVE_PROGRESS, this.e);
        MessageProxy.unRegisterMessageHandler(UIMsg.MsgDefine.V_WM_TRACK_MOVE_POSITION, this.e);
        int i = this.c;
        if (i == 1 && (mapSurfaceView = this.g) != null) {
            mapSurfaceView.removeOverlay(this.f934a);
        } else if (i == 2 && (mapTextureView = this.h) != null) {
            mapTextureView.removeOverlay(this.f934a);
        }
        if (this.d != null) {
            this.d = null;
        }
        this.i = true;
    }

    public a b() {
        return this.f934a;
    }

    public c(MapTextureView mapTextureView) {
        this.c = 1;
        if (mapTextureView != null) {
            this.f934a = new a();
            this.h = mapTextureView;
            this.b = mapTextureView.getBaseMap();
            mapTextureView.addOverlay(this.f934a);
            this.f934a.SetOverlayShow(true);
            this.c = 2;
        }
    }

    public boolean d() {
        return this.i;
    }

    public TraceOverlay a(TraceOptions traceOptions) {
        if (traceOptions == null) {
            return null;
        }
        TraceOverlay overlay = traceOptions.getOverlay();
        overlay.mListener = this.f;
        MapTaskManager.getDefaultThreadPool().execute(new b(overlay));
        return overlay;
    }

    public void a() {
        a aVar = this.f934a;
        if (aVar != null) {
            aVar.clear();
            this.f934a.a();
        }
    }

    private int[] a(TraceOverlay traceOverlay) {
        if (traceOverlay == null || traceOverlay.getColors() == null) {
            return null;
        }
        return traceOverlay.getColors();
    }

    public void a(TraceAnimationListener traceAnimationListener) {
        this.d = traceAnimationListener;
    }

    private Bundle a(Bitmap bitmap) {
        MessageDigest messageDigest = null;
        if (bitmap == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("image_width", bitmap.getWidth());
        bundle.putInt("image_height", bitmap.getHeight());
        ByteBuffer allocate = ByteBuffer.allocate(bitmap.getHeight() * bitmap.getWidth() * 4);
        bitmap.copyPixelsToBuffer(allocate);
        byte[] array = allocate.array();
        bundle.putByteArray("image_data", array);
        try {
            messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
        } catch (NoSuchAlgorithmException e2) {
            e2.printStackTrace();
        }
        if (messageDigest != null) {
            messageDigest.update(array, 0, array.length);
            byte[] digest = messageDigest.digest();
            StringBuilder sb = new StringBuilder("");
            for (byte b2 : digest) {
                sb.append(Integer.toString((b2 & 255) + 256, 16).substring(1));
            }
            bundle.putString("image_hashcode", sb.toString());
        }
        return bundle;
    }
}
