package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.google.gson.annotations.SerializedName;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.tbluniformeditor.plugins.pool.meta.profile.PluginConfig;

/* compiled from: StreamPlaySetUriCmd.java */
/* loaded from: classes7.dex */
public final class pdl extends jdl {
    @SerializedName("cmd_type")
    protected String c = "action.heycast.crossscreen.EXECUTE";
    @SerializedName("cmd_body")
    protected d d;

    /* compiled from: StreamPlaySetUriCmd.java */
    /* loaded from: classes7.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public String f8451a;
        public String b;
        public int c;
        public String d;
        public String e;
        public String f;
        public String g;
        public Boolean h;
        public String i;
        public c[] j;
        public c[] k;

        public final void a(b bVar) {
            this.d = bVar.e();
            this.e = bVar.i();
            this.f = bVar.d();
            this.g = bVar.b();
            this.h = bVar.c();
            this.i = bVar.h();
            this.j = bVar.g();
            this.k = bVar.f();
        }
    }

    /* compiled from: StreamPlaySetUriCmd.java */
    /* loaded from: classes7.dex */
    public static class b {
        @SerializedName("mediaType")

        /* renamed from: a  reason: collision with root package name */
        private String f8452a;
        @SerializedName("title")
        private String b;
        @SerializedName(PluginConfig.XML_ATTR_CREATOR)
        private String c;
        @SerializedName("albumArtUri")
        private String d;
        @SerializedName("autoExit")
        private Boolean e;
        @SerializedName("slideMode")
        private String f;
        @SerializedName("previousCache")
        private c[] g;
        @SerializedName("nextCache")
        private c[] h;

        public b(String str, String str2, String str3, String str4, Boolean bool, String str5, i83[] i83Arr, i83[] i83Arr2) {
            this.f8452a = str;
            this.b = str2;
            this.c = str3;
            this.d = str4;
            this.e = bool;
            this.f = str5;
            this.g = a(i83Arr);
            this.h = a(i83Arr2);
        }

        public static c[] a(i83[] i83Arr) {
            if (i83Arr == null || i83Arr.length <= 0) {
                return null;
            }
            c[] cVarArr = new c[i83Arr.length];
            for (int i = 0; i < i83Arr.length; i++) {
                c cVar = new c();
                cVarArr[i] = cVar;
                i83 i83 = i83Arr[i];
                cVar.f8453a = i83.f5380a;
                cVar.b = i83.b;
            }
            return cVarArr;
        }

        public final String b() {
            return this.d;
        }

        public final Boolean c() {
            return this.e;
        }

        public final String d() {
            return this.c;
        }

        public final String e() {
            return this.f8452a;
        }

        public final c[] f() {
            return this.h;
        }

        public final c[] g() {
            return this.g;
        }

        public final String h() {
            return this.f;
        }

        public final String i() {
            return this.b;
        }

        public final void j(c[] cVarArr) {
            this.h = cVarArr;
        }

        public final void k(c[] cVarArr) {
            this.g = cVarArr;
        }
    }

    /* compiled from: StreamPlaySetUriCmd.java */
    /* loaded from: classes7.dex */
    public static class c {
        @SerializedName(MapBundleKey.MapObjKey.OBJ_SRC)

        /* renamed from: a  reason: collision with root package name */
        public String f8453a = null;
        @SerializedName("orientation")
        public int b = 0;
    }

    /* compiled from: StreamPlaySetUriCmd.java */
    /* loaded from: classes7.dex */
    public class d {
        @SerializedName(Constants.MessagerConstants.INTENT_KEY)

        /* renamed from: a  reason: collision with root package name */
        public String f8454a = null;
        @SerializedName("params")
        public e b = null;
    }

    /* compiled from: StreamPlaySetUriCmd.java */
    /* loaded from: classes7.dex */
    public class e {
        @SerializedName("uri")

        /* renamed from: a  reason: collision with root package name */
        public String f8455a = null;
        @SerializedName("startPosition")
        public int b = 0;
        @SerializedName("orientation")
        public int c = 0;
        @SerializedName("metaData")
        public b d = null;
    }

    public pdl(a aVar) {
        d dVar = new d();
        this.d = dVar;
        dVar.f8454a = "action.devices.commands.mediaSeturi";
        this.f5852a = aVar.f8451a;
        this.b = pdl.class.getSimpleName();
        e eVar = new e();
        eVar.f8455a = aVar.b;
        eVar.b = aVar.c;
        eVar.c = 0;
        b bVar = new b(aVar.d, aVar.e, aVar.f, aVar.g, aVar.h, aVar.i, null, null);
        bVar.k(aVar.j);
        bVar.j(aVar.k);
        eVar.d = bVar;
        this.d.b = eVar;
    }

    @Override // com.oplus.aiunit.vision.jdl
    public final String toString() {
        StringBuilder sb = new StringBuilder("StreamPlaySetUriCmd{mCallerAppName='");
        sb.append(this.f5852a);
        sb.append("', mStreamPlayCmdType='");
        return vdo.a(sb, this.b, "'}");
    }
}
