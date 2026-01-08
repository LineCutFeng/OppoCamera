package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.Xml;
import com.oplus.aiunit.vision.y11;
import com.videoeditor.requestconverter.utils.UriUtils;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import kotlin.jvm.functions.Function0;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: AbsAllowListParser.java */
/* loaded from: classes8.dex */
public abstract class rk {
    public static final String h = vdo.a(new StringBuilder(UriUtils.CONTENT_PREFIX), (String) y11.c.f12349a.getValue(), "/update_list");
    public static final String[] i = {"version", "xml"};

    /* renamed from: a  reason: collision with root package name */
    public final String f9514a;
    public final String b;
    public final String c;
    public String d;
    public int e = -1;
    public int f = -1;
    public int g = -1;

    public rk(String str, String str2, String str3) {
        kg8.f("AbsAllowListParser", null, new Function0(str, str2, str3) { // from class: com.oplus.aiunit.vision.qk

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String f9027a;
            public final /* synthetic */ String b;
            public final /* synthetic */ String c;

            {
                this.f9027a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return "AbsAllowListParser, remoteXmlName=" + this.f9027a + ", defaultXmlName=" + this.b + ", currentVersionKey=" + this.c;
            }
        });
        this.c = str;
        this.b = str2;
        this.f9514a = str3;
    }

    public final InputStream a() {
        try {
            return zt4.f13129a.getAssets().open(this.b);
        } catch (Exception e) {
            kg8.K(this.c(), "getInputStreamFromAsset, error: ", e);
            return null;
        }
    }

    public final ByteArrayInputStream b() {
        if (TextUtils.isEmpty(this.d)) {
            kg8.K(c(), "getInputStreamFromRemote, xml is null", null);
            return null;
        }
        try {
            return new ByteArrayInputStream(this.d.getBytes(StandardCharsets.UTF_8));
        } catch (Exception e) {
            kg8.K(c(), "getInputStreamFromRemote, error: ", e);
            return null;
        }
    }

    public String c() {
        return "AbsAllowListParser";
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x005f, code lost:
        if (r5 != null) goto L_0x0061;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0061, code lost:
        r5.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x007a, code lost:
        if (r5 == null) goto L_0x008a;
     */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0077  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0081  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0086  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void d() {
        /*
        // Method dump skipped, instructions count: 262
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rk.d():void");
    }

    public final void e() {
        boolean z;
        d();
        if (!i()) {
            l();
        } else if (g()) {
            kg8.e(c(), "loadConfig, local config loaded.", null);
            return;
        } else {
            kg8.K(c(), "loadConfig, local config load failed, reset local version!", null);
            this.g = -1;
            n(-1);
        }
        if (!j() || !h()) {
            if (this.f > this.g) {
                z = true;
            } else {
                z = false;
            }
            if (!z || !f()) {
                kg8.e(c(), "loadConfig, other config loaded null", null);
                return;
            }
            kg8.e(c(), "loadConfig, default config loaded.", null);
            if (m()) {
                n(this.f);
                g();
                return;
            }
            return;
        }
        kg8.e(c(), "loadConfig, remote config loaded.", null);
        if (m()) {
            n(this.e);
            g();
        }
    }

    public abstract boolean f();

    public boolean g() {
        return this instanceof ovb;
    }

    public abstract boolean h();

    public boolean i() {
        int i2 = this.g;
        if (i2 < this.e || i2 < this.f) {
            return false;
        }
        return true;
    }

    public boolean j() {
        int i2 = this.e;
        if (i2 <= this.g || i2 <= this.f) {
            return false;
        }
        return true;
    }

    public int k(InputStream inputStream) {
        try {
            try {
                XmlPullParser newPullParser = Xml.newPullParser();
                newPullParser.setInput(inputStream, null);
                boolean z = false;
                for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.next()) {
                    if (2 == eventType) {
                        if ("version".equals(newPullParser.getName())) {
                            z = true;
                        }
                    } else if (z && 4 == eventType) {
                        return Integer.parseInt(newPullParser.getText());
                    }
                }
            } catch (Exception e) {
                kg8.K("AbsAllowListParser", "parserVersion, error:", e);
            }
            yfa.a(inputStream);
            return -1;
        } finally {
            yfa.a(inputStream);
        }
    }

    public boolean m() {
        return this instanceof iw8;
    }

    public final void n(int i2) {
        String str = this.f9514a;
        if (!TextUtils.isEmpty(str)) {
            this.g = i2;
            r8j.j(zt4.f13129a, null, str, i2);
            String c = c();
            kg8.B(c, "setCurrentVersion, version=" + i2);
        }
    }

    public void l() {
    }
}
