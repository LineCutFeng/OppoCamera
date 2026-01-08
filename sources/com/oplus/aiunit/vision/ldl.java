package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;

/* compiled from: StreamPlayDisconnCmd.java */
/* loaded from: classes7.dex */
public final class ldl extends jdl {
    @SerializedName("cmd_type")
    protected String c = "action.heycast.crossscreen.DISCONNECT";
    @SerializedName("cmd_body")
    protected b d;

    /* compiled from: StreamPlayDisconnCmd.java */
    /* loaded from: classes7.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public String f6723a;
    }

    /* compiled from: StreamPlayDisconnCmd.java */
    /* loaded from: classes7.dex */
    public class b {
        @SerializedName("status")

        /* renamed from: a  reason: collision with root package name */
        protected String f6724a = null;
        @SerializedName("reason")
        protected String b = null;
    }

    public ldl(a aVar) {
        this.d = null;
        this.f5852a = aVar.f6723a;
        this.b = ldl.class.getSimpleName();
        b bVar = new b();
        this.d = bVar;
        bVar.f6724a = "NORMAL";
        bVar.b = "event.exit.CMD";
    }

    @Override // com.oplus.aiunit.vision.jdl
    public final String toString() {
        StringBuilder sb = new StringBuilder("StreamPlayDisconnCmd{mCallerAppName='");
        sb.append(this.f5852a);
        sb.append("', mStreamPlayCmdType='");
        return vdo.a(sb, this.b, "'}");
    }
}
