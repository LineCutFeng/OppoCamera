package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import com.oplus.backup.sdk.common.utils.Constants;

/* compiled from: StreamPlaySeekCmd.java */
/* loaded from: classes7.dex */
public final class odl extends jdl {
    @SerializedName("cmd_type")
    protected String c = "action.heycast.crossscreen.EXECUTE";
    @SerializedName("cmd_body")
    protected c d;

    /* compiled from: StreamPlaySeekCmd.java */
    /* loaded from: classes7.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public String f8002a;
        public int b;
    }

    /* compiled from: StreamPlaySeekCmd.java */
    /* loaded from: classes7.dex */
    public class b {
        @SerializedName("startPosition")

        /* renamed from: a  reason: collision with root package name */
        public int f8003a = 0;
    }

    /* compiled from: StreamPlaySeekCmd.java */
    /* loaded from: classes7.dex */
    public class c {
        @SerializedName(Constants.MessagerConstants.INTENT_KEY)

        /* renamed from: a  reason: collision with root package name */
        public String f8004a = null;
        @SerializedName("params")
        public b b = null;
    }

    public odl(a aVar) {
        c cVar = new c();
        this.d = cVar;
        cVar.f8004a = "action.devices.commands.mediaSeek";
        b bVar = new b();
        cVar.b = bVar;
        bVar.f8003a = aVar.b;
        this.f5852a = aVar.f8002a;
        this.b = odl.class.getSimpleName();
    }

    @Override // com.oplus.aiunit.vision.jdl
    public final String toString() {
        StringBuilder sb = new StringBuilder("StreamPlaySeekCmd{mCallerAppName='");
        sb.append(this.f5852a);
        sb.append("', mStreamPlayCmdType='");
        return vdo.a(sb, this.b, "'}");
    }
}
