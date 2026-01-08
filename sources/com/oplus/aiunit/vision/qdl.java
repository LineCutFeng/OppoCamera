package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.jdl;

/* compiled from: StreamPlayStopCmd.java */
/* loaded from: classes7.dex */
public final class qdl extends jdl {
    @SerializedName("cmd_type")
    protected String c = "action.heycast.crossscreen.EXECUTE";
    @SerializedName("cmd_body")
    protected jdl.a d;

    /* compiled from: StreamPlayStopCmd.java */
    /* loaded from: classes7.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public String f8939a;
    }

    public qdl(a aVar) {
        jdl.a aVar2 = new jdl.a();
        this.d = aVar2;
        aVar2.f5853a = "action.devices.commands.mediaStop";
        this.f5852a = aVar.f8939a;
        this.b = qdl.class.getSimpleName();
    }

    @Override // com.oplus.aiunit.vision.jdl
    public final String toString() {
        StringBuilder sb = new StringBuilder("StreamPlayStopCmd{mCallerAppName='");
        sb.append(this.f5852a);
        sb.append("', mStreamPlayCmdType='");
        return vdo.a(sb, this.b, "'}");
    }
}
