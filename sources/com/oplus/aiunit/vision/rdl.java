package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.jdl;

/* compiled from: StreamPlaySubVolCmd.java */
/* loaded from: classes7.dex */
public final class rdl extends jdl {
    @SerializedName("cmd_type")
    protected String c = "action.heycast.crossscreen.EXECUTE";
    @SerializedName("cmd_body")
    protected jdl.a d;

    /* compiled from: StreamPlaySubVolCmd.java */
    /* loaded from: classes7.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public String f9389a;
    }

    public rdl(a aVar) {
        jdl.a aVar2 = new jdl.a();
        this.d = aVar2;
        aVar2.f5853a = "action.devices.commands.mediaSubVolume";
        this.f5852a = aVar.f9389a;
        this.b = rdl.class.getSimpleName();
    }

    @Override // com.oplus.aiunit.vision.jdl
    public final String toString() {
        StringBuilder sb = new StringBuilder("StreamPlaySubVolCmd{mCallerAppName='");
        sb.append(this.f5852a);
        sb.append("', mStreamPlayCmdType='");
        return vdo.a(sb, this.b, "'}");
    }
}
