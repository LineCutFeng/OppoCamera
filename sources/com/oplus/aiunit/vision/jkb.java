package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Log;
import com.oplus.orms.OplusResourceManager;
import com.oplus.orms.info.OrmsSaParam;
import com.oplus.osense.OsenseResClient;
import com.oplus.osense.info.OsenseSaRequest;
import com.oplus.uah.UAHResClient;
import com.oplus.uah.info.UAHEventRequest;
import com.oplusos.vfxsdk.doodleengine.util.PaintInstance;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LatencyReduceUtils.kt */
/* loaded from: classes4.dex */
public final class jkb {

    /* renamed from: a  reason: collision with root package name */
    public final Context f5931a;
    public OplusResourceManager b;
    public OsenseResClient d;
    public UAHResClient f;
    public int g;
    public Long c = 0L;
    public final Long e = 0L;

    public jkb(Context context) {
        this.f5931a = context;
    }

    public final void a(int i) {
        Long l;
        if (i == 0) {
            try {
                try {
                    if (this.d == null) {
                        this.d = OsenseResClient.get(PaintInstance.class);
                    }
                    OsenseResClient osenseResClient = this.d;
                    if (osenseResClient != null) {
                        osenseResClient.osenseSetSceneAction(new OsenseSaRequest("", "OSENSE_ACTION_STYLUS_OPERATE", 10000));
                    }
                    Log.i("PAINT:LatencyReduceUtils", "OSense SetSceneAction OSENSE_ACTION_STYLUS_OPERATE");
                } catch (Exception unused) {
                    Log.e("PAINT:LatencyReduceUtils", "ORMS Exception");
                } catch (NoClassDefFoundError unused2) {
                    Log.e("PAINT:LatencyReduceUtils", "ORMS NoClassDefFoundError Exception");
                }
            } catch (Exception unused3) {
                Log.e("PAINT:LatencyReduceUtils", "Osense Exception");
            } catch (NoClassDefFoundError unused4) {
                OplusResourceManager instance = OplusResourceManager.getInstance(PaintInstance.class);
                this.b = instance;
                if (instance != null) {
                    l = Long.valueOf(instance.ormsSetSceneAction(new OrmsSaParam("", "ORMS_ACTION_STYLUS_OPERATE", 10000)));
                } else {
                    l = null;
                }
                this.c = l;
                Log.i("PAINT:LatencyReduceUtils", "Orms SetSceneAction ORMS_ACTION_STYLUS_OPERATE");
            }
        } else if (1 == i || 3 == i) {
            OsenseResClient osenseResClient2 = this.d;
            if (osenseResClient2 != null) {
                if (osenseResClient2 != null) {
                    Long l2 = this.e;
                    Intrinsics.checkNotNull(l2);
                    osenseResClient2.osenseClrSceneAction(l2.longValue());
                }
                Log.i("PAINT:LatencyReduceUtils", "OSense clsSceneAction OSENSE_ACTION_STYLUS_OPERATE");
                return;
            }
            OplusResourceManager oplusResourceManager = this.b;
            if (oplusResourceManager != null && oplusResourceManager != null) {
                Long l3 = this.c;
                Intrinsics.checkNotNull(l3);
                oplusResourceManager.ormsClrSceneAction(l3.longValue());
            }
        }
    }

    public final void b(int i) {
        UAHResClient uAHResClient;
        Context context = this.f5931a;
        if (context == null) {
            Log.e("PAINT:LatencyReduceUtils", "context is null");
        } else if (i == 0) {
            UAHResClient uAHResClient2 = this.f;
            if (uAHResClient2 != null && this.g > 0) {
                Intrinsics.checkNotNull(uAHResClient2);
                uAHResClient2.release(this.g);
                Log.i("PAINT:LatencyReduceUtils", "uah handle is released");
            }
            this.g = -1;
            if (this.f == null) {
                this.f = UAHResClient.get(PaintInstance.class);
            }
            if (this.f != null) {
                Intrinsics.checkNotNull(context);
                UAHEventRequest uAHEventRequest = new UAHEventRequest(157, context.getPackageName(), 10000, (ArrayList) null);
                UAHResClient uAHResClient3 = this.f;
                Intrinsics.checkNotNull(uAHResClient3);
                int acquireEvent = uAHResClient3.acquireEvent(uAHEventRequest);
                this.g = acquireEvent;
                if (acquireEvent > 0) {
                    Log.i("PAINT:LatencyReduceUtils", "send event acquire success");
                }
            }
        } else if ((1 == i || 3 == i) && (uAHResClient = this.f) != null && this.g > 0) {
            Intrinsics.checkNotNull(uAHResClient);
            uAHResClient.release(this.g);
            this.g = -1;
            Log.i("PAINT:LatencyReduceUtils", "uah handle is released");
        }
    }
}
