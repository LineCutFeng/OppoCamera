package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.jdl;

/* compiled from: StreamPlayPauseCmd.java */
/* loaded from: classes7.dex */
public final class mdl extends jdl {
    @SerializedName("cmd_type")
    protected String c = "action.heycast.crossscreen.EXECUTE";
    @SerializedName("cmd_body")
    protected jdl.a d;

    /* compiled from: StreamPlayPauseCmd.java */
    /* loaded from: classes7.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public String f7144a;
    }

    public mdl(a aVar) {
        jdl.a aVar2 = new jdl.a();
        this.d = aVar2;
        aVar2.f5853a = "action.devices.commands.mediaPause";
        this.f5852a = aVar.f7144a;
        this.b = mdl.class.getSimpleName();
    }

    @Override // com.oplus.aiunit.vision.jdl
    public final String toString() {
        StringBuilder sb = new StringBuilder("StreamPlayPauseCmd{mCallerAppName='");
        sb.append(this.f5852a);
        sb.append("', mStreamPlayCmdType='");
        return vdo.a(sb, this.b, "'}");
    }
}
