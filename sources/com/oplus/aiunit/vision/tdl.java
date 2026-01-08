package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.gson.annotations.SerializedName;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;

/* compiled from: StreamPlayTransformCmd.java */
/* loaded from: classes7.dex */
public final class tdl extends jdl {
    @SerializedName("cmd_type")
    protected String c = "action.heycast.crossscreen.EXECUTE";
    @SerializedName("cmd_body")
    protected b d;

    /* compiled from: StreamPlayTransformCmd.java */
    /* loaded from: classes7.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public String f10305a;
        public float d;
        public float e;
        public float f;
        public float g;
        public float h;
        public float i;
        public float k;
        public int b = 0;
        public int c = 0;
        public boolean j = false;
        public boolean l = false;
    }

    /* compiled from: StreamPlayTransformCmd.java */
    /* loaded from: classes7.dex */
    public class b {
        @SerializedName(Constants.MessagerConstants.INTENT_KEY)

        /* renamed from: a  reason: collision with root package name */
        public String f10306a = null;
        @SerializedName("params")
        public c b = null;
    }

    /* compiled from: StreamPlayTransformCmd.java */
    /* loaded from: classes7.dex */
    public class c {
        @SerializedName(TypedValues.TransitionType.S_FROM)

        /* renamed from: a  reason: collision with root package name */
        public int f10307a = 0;
        @SerializedName(TypedValues.TransitionType.S_TO)
        public int b = 0;
        @SerializedName(MasterWatermarkJsonReader.OffsetChild.START_X)
        public float c = 0.0f;
        @SerializedName(MasterWatermarkJsonReader.OffsetChild.START_Y)
        public float d = 0.0f;
        @SerializedName("scale")
        public float e = 1.0f;
        @SerializedName("deltaX")
        public float f = 0.0f;
        @SerializedName("deltaY")
        public float g = 0.0f;
        @SerializedName("gestureX")
        public float h = 0.0f;
        @SerializedName("enableGestureX")
        public boolean i = false;
        @SerializedName("gestureY")
        public float j = 0.0f;
        @SerializedName("enableGestureY")
        public boolean k = false;
    }

    public tdl(a aVar) {
        b bVar = new b();
        this.d = bVar;
        bVar.f10306a = "action.devices.commands.mediaTransform";
        c cVar = new c();
        bVar.b = cVar;
        cVar.f10307a = aVar.b;
        cVar.b = aVar.c;
        cVar.c = aVar.d;
        cVar.d = aVar.e;
        cVar.e = aVar.f;
        cVar.f = aVar.g;
        cVar.g = aVar.h;
        cVar.i = aVar.j;
        cVar.h = aVar.i;
        cVar.k = aVar.l;
        cVar.j = aVar.k;
        this.f5852a = aVar.f10305a;
        this.b = tdl.class.getSimpleName();
    }

    @Override // com.oplus.aiunit.vision.jdl
    public final String toString() {
        StringBuilder sb = new StringBuilder("StreamPlayTransformCmd{mCallerAppName='");
        sb.append(this.f5852a);
        sb.append("', mStreamPlayCmdType='");
        return vdo.a(sb, this.b, "'}");
    }
}
