package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.google.gson.annotations.SerializedName;
import com.oplus.backup.sdk.common.utils.Constants;

/* compiled from: StreamPlaySyncCacheCmd.java */
/* loaded from: classes7.dex */
public final class sdl extends jdl {
    @SerializedName("cmd_type")
    protected String c = "action.heycast.crossscreen.EXECUTE";
    @SerializedName("cmd_body")
    protected b d;

    /* compiled from: StreamPlaySyncCacheCmd.java */
    /* loaded from: classes7.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public String f9862a;
        public e[] b = null;
    }

    /* compiled from: StreamPlaySyncCacheCmd.java */
    /* loaded from: classes7.dex */
    public class b {
        @SerializedName(Constants.MessagerConstants.INTENT_KEY)

        /* renamed from: a  reason: collision with root package name */
        public String f9863a = null;
        @SerializedName("params")
        public d b = null;
    }

    /* compiled from: StreamPlaySyncCacheCmd.java */
    /* loaded from: classes7.dex */
    public static class c {
        @SerializedName("previousCache")

        /* renamed from: a  reason: collision with root package name */
        public e[] f9864a;
        @SerializedName("nextCache")
        public e[] b;
    }

    /* compiled from: StreamPlaySyncCacheCmd.java */
    /* loaded from: classes7.dex */
    public class d {
        @SerializedName("metaData")

        /* renamed from: a  reason: collision with root package name */
        public c f9865a = null;
    }

    /* compiled from: StreamPlaySyncCacheCmd.java */
    /* loaded from: classes7.dex */
    public static class e {
        @SerializedName(MapBundleKey.MapObjKey.OBJ_SRC)

        /* renamed from: a  reason: collision with root package name */
        public String f9866a = null;
        @SerializedName("orientation")
        public int b = 0;
    }

    public sdl(a aVar) {
        b bVar = new b();
        this.d = bVar;
        bVar.f9863a = "action.devices.commands.mediaSyncCache";
        this.f5852a = aVar.f9862a;
        this.b = sdl.class.getSimpleName();
        d dVar = new d();
        c cVar = new c();
        cVar.f9864a = aVar.b;
        cVar.b = null;
        dVar.f9865a = cVar;
        this.d.b = dVar;
    }

    @Override // com.oplus.aiunit.vision.jdl
    public final String toString() {
        StringBuilder sb = new StringBuilder("StreamPlaySyncCacheCmd{mCallerAppName='");
        sb.append(this.f5852a);
        sb.append("', mStreamPlayCmdType='");
        return vdo.a(sb, this.b, "'}");
    }
}
