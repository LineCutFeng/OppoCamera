package com.oplus.aiunit.vision;

import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: SolutionDecoder.kt */
/* loaded from: classes8.dex */
public final class xzk extends Lambda implements Function1<XmlPullParser, yn4<?>> {
    final /* synthetic */ uzk this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xzk(uzk uzk) {
        super(1);
        this.this$0 = uzk;
    }

    public final yn4<?> invoke(XmlPullParser xmlPullParser) {
        Intrinsics.checkNotNullParameter(xmlPullParser, "solutionParser");
        int attributeCount = xmlPullParser.getAttributeCount();
        uzk uzk = this.this$0;
        yn4<?> yn4 = null;
        for (int i = 0; i < attributeCount; i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            Intrinsics.checkNotNullExpressionValue(attributeName, "getAttributeName(...)");
            String lowerCase = StringsKt.trim((CharSequence) attributeName).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, uzk.f11042a.d.g)) {
                Function0<yn4<?>> function0 = uzk.b.get(xmlPullParser.getAttributeValue(i));
                yn4 = function0 != null ? function0.invoke() : null;
            }
        }
        return yn4;
    }
}
