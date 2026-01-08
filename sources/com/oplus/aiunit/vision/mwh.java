package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Xml;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.tool.trackinglib.GLog;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsJVMKt;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: PrivacyAllowList.kt */
/* loaded from: classes4.dex */
public final class mwh extends Lambda implements Function0<Set<? extends String>> {
    final /* synthetic */ nwh this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mwh(nwh nwh) {
        super(0);
        this.this$0 = nwh;
    }

    /* Return type fixed from 'java.util.Set<java.lang.String>' to match base method */
    /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: org.xmlpull.v1.XmlPullParser */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Throwable, java.lang.String, java.lang.Exception] */
    @Override // kotlin.jvm.functions.Function0
    public final Set<? extends String> invoke() {
        InputStream a2;
        owh owh = this.this$0.f7814a;
        if (owh.b == null) {
            Context context = owh.f8259a;
            zm1 tub = new tub(context);
            zm1 lpi = new lpi(context);
            if (tub.b() < lpi.b()) {
                tub = lpi;
            }
            owh.b = tub;
        }
        zm1 zm1 = owh.b;
        Intrinsics.checkNotNull(zm1);
        HashSet<String> hashSet = zm1.b;
        if (hashSet.isEmpty() && (a2 = zm1.a()) != null) {
            try {
                th = 0;
                try {
                    XmlPullParser newPullParser = Xml.newPullParser();
                    newPullParser.setInput(a2, th);
                    for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.next()) {
                        if (2 == eventType) {
                            Intrinsics.checkNotNullExpressionValue(newPullParser, "parser");
                            String attributeValue = StringsKt__StringsJVMKt.equals(MapController.ITEM_LAYER_TAG, newPullParser.getName(), true) ? newPullParser.getAttributeValue(th, MapBundleKey.MapObjKey.OBJ_DIR) : th;
                            if (attributeValue != null) {
                                String lowerCase = attributeValue.toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                                hashSet.add(lowerCase);
                            }
                        }
                    }
                } catch (Exception e) {
                    GLog.b(Intrinsics.stringPlus("parseContent, error: ", e), th);
                }
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return hashSet;
    }
}
