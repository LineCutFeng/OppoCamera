package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.util.Xml;
import com.oplus.channel.client.utils.Constants;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: SolutionsFactory.kt */
@SourceDebugExtension({"SMAP\nSolutionsFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolutionsFactory.kt\ncom/oplus/gallery/cobox/codec/solutions/SolutionsVersionDetector\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,144:1\n288#2,2:145\n1#3:147\n*S KotlinDebug\n*F\n+ 1 SolutionsFactory.kt\ncom/oplus/gallery/cobox/codec/solutions/SolutionsVersionDetector\n*L\n116#1:145,2\n*E\n"})
/* loaded from: classes8.dex */
public final class l0l {

    /* renamed from: a  reason: collision with root package name */
    public final k0l f6571a = new k0l();

    /* compiled from: SolutionsFactory.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f6572a;
        public final int b;

        public a() {
            this(0, 0);
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f6572a == (aVar = (a) obj).f6572a && this.b == aVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b) + (Integer.hashCode(this.f6572a) * 31);
        }

        public final String toString() {
            return "v" + this.f6572a + "." + this.b;
        }

        public a(int i, int i2) {
            this.f6572a = i;
            this.b = i2;
        }
    }

    public final <R> R a(Context context, Uri uri, Function2<? super a, ? super XmlPullParser, ? extends R> function2) {
        Integer num;
        String attributeValue;
        int i;
        Integer intOrNull;
        Integer intOrNull2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(function2, Constants.METHOD_CALLBACK);
        XmlPullParser newPullParser = Xml.newPullParser();
        newPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
        newPullParser.setInput(new o7n(context, uri), Charsets.UTF_8.name());
        while (true) {
            int eventType = newPullParser.getEventType();
            a aVar = null;
            if (eventType == 1) {
                return null;
            }
            if (eventType == 2) {
                Intrinsics.checkNotNull(newPullParser);
                String name = newPullParser.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                String lowerCase = name.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                k0l k0l = this.f6571a;
                if (Intrinsics.areEqual(lowerCase, k0l.f6114a.f6116a)) {
                    int i2 = 0;
                    Iterator<Integer> it = RangesKt.until(0, newPullParser.getAttributeCount()).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            num = null;
                            break;
                        }
                        num = it.next();
                        String attributeName = newPullParser.getAttributeName(num.intValue());
                        Intrinsics.checkNotNullExpressionValue(attributeName, "getAttributeName(...)");
                        String lowerCase2 = attributeName.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        if (Intrinsics.areEqual(lowerCase2, k0l.b.f6115a)) {
                            break;
                        }
                    }
                    Integer num2 = num;
                    if (!(num2 == null || (attributeValue = newPullParser.getAttributeValue(num2.intValue())) == null)) {
                        List list = StringsKt__StringsKt.split$default(attributeValue, new String[]{"."}, false, 0, 6, (Object) null);
                        if (list.size() == 2) {
                            String str = (String) CollectionsKt.firstOrNull((List<? extends Object>) list);
                            if (str == null || (intOrNull2 = StringsKt.toIntOrNull(str)) == null) {
                                i = 0;
                            } else {
                                i = intOrNull2.intValue();
                            }
                            String str2 = (String) CollectionsKt.lastOrNull((List<? extends Object>) list);
                            if (!(str2 == null || (intOrNull = StringsKt.toIntOrNull(str2)) == null)) {
                                i2 = intOrNull.intValue();
                            }
                            aVar = new a(i, i2);
                        }
                    }
                }
                if (aVar != null) {
                    return (R) function2.invoke(aVar, newPullParser);
                }
            }
            newPullParser.next();
        }
    }
}
