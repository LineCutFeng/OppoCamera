package com.oplus.aiunit.vision;

import android.util.Xml;
import com.oplus.tool.trackinglib.GLog;
import java.io.InputStream;
import java.util.HashSet;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: PrivacyAllowListParser.kt */
/* loaded from: classes4.dex */
public abstract class zm1 {

    /* renamed from: a  reason: collision with root package name */
    public int f13052a = -1;
    public final HashSet<String> b = new HashSet<>();

    public abstract InputStream a();

    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: com.oplus.tool.trackinglib.GLog$LogEnum */
    /* JADX DEBUG: Multi-variable search result rejected for r3v3, resolved type: org.xmlpull.v1.XmlPullParser */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable, java.lang.String] */
    public final int b() {
        th = 0;
        if (this.f13052a == -1) {
            InputStream a2 = a();
            int i = 0;
            try {
                if (a2 != null) {
                    try {
                        XmlPullParser newPullParser = Xml.newPullParser();
                        newPullParser.setInput(a2, th);
                        boolean z = false;
                        for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.next()) {
                            if (2 != eventType) {
                                if (z && 4 == eventType) {
                                    String text = newPullParser.getText();
                                    Intrinsics.checkNotNullExpressionValue(text, "version");
                                    i = Integer.parseInt(text);
                                    CloseableKt.closeFinally(a2, th);
                                    break;
                                }
                            } else if (Intrinsics.areEqual("version", newPullParser.getName())) {
                                z = true;
                            }
                        }
                    } catch (Exception e) {
                        GLog.b("parserVersion, error:", e);
                    }
                    Unit unit = Unit.INSTANCE;
                }
                this.f13052a = i;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        GLog.f16206a.d("PrivacyAllowListParser", Intrinsics.stringPlus("getVersion, versionCode=", Integer.valueOf(this.f13052a)), th);
        return this.f13052a;
    }
}
