package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.nn4;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: ComponentParser.kt */
@SourceDebugExtension({"SMAP\nComponentParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComponentParser.kt\ncom/oplus/gallery/cobox/codec/solutions/v2/componentparser/AbsComponentParser\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,250:1\n13309#2,2:251\n*S KotlinDebug\n*F\n+ 1 ComponentParser.kt\ncom/oplus/gallery/cobox/codec/solutions/v2/componentparser/AbsComponentParser\n*L\n214#1:251,2\n*E\n"})
/* loaded from: classes8.dex */
public abstract class il<R extends nn4<?>> implements yn4<R> {

    /* renamed from: a  reason: collision with root package name */
    public final c0l f5536a;
    public final a b = new a(null);

    /* compiled from: ComponentParser.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public String f5537a;
        public final List<String> b;
        public boolean c;
        public boolean d;
        public boolean e;
        public boolean f;

        public a() {
            this(null);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f5537a, aVar.f5537a) && Intrinsics.areEqual(this.b, aVar.b) && this.c == aVar.c && this.d == aVar.d && this.e == aVar.e && this.f == aVar.f) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            String str = this.f5537a;
            if (str == null) {
                i = 0;
            } else {
                i = str.hashCode();
            }
            return Boolean.hashCode(this.f) + rd5.a(this.e, rd5.a(this.d, rd5.a(this.c, ra3.a(this.b, i * 31, 31), 31), 31), 31);
        }

        public final String toString() {
            String str = this.f5537a;
            boolean z = this.c;
            boolean z2 = this.d;
            boolean z3 = this.e;
            boolean z4 = this.f;
            StringBuilder a2 = yxh.a("Cursor(valueId=", str, ", values=");
            a2.append(this.b);
            a2.append(", isArray=");
            a2.append(z);
            a2.append(", isUnderComponent=");
            cm0.b(a2, z2, ", isUnderValue=", z3, ", isUnderValueItem=");
            return c21.b(a2, z4, ")");
        }

        public a(Object obj) {
            ArrayList arrayList = new ArrayList();
            Intrinsics.checkNotNullParameter(arrayList, "values");
            this.f5537a = null;
            this.b = arrayList;
            this.c = false;
            this.d = false;
            this.e = false;
            this.f = false;
        }
    }

    public il(c0l c0l) {
        Intrinsics.checkNotNullParameter(c0l, "spec");
        this.f5536a = c0l;
    }

    public static pan g(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "value");
        pan pan = new pan(str);
        pan.b(new b2n(str2, Reflection.getOrCreateKotlinClass(str2.getClass()), true));
        return pan;
    }

    @Override // com.oplus.aiunit.vision.yn4
    public final void a(XmlPullParser xmlPullParser) {
        boolean z;
        Intrinsics.checkNotNullParameter(xmlPullParser, "parser");
        a aVar = this.b;
        boolean z2 = aVar.c;
        boolean z3 = true;
        if (z2 || !aVar.e) {
            z = false;
        } else {
            z = true;
        }
        if (!z2 || !aVar.e || !aVar.f) {
            z3 = false;
        }
        if (z || z3) {
            List<String> list = aVar.b;
            String text = xmlPullParser.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            list.add(StringsKt.trim((CharSequence) text).toString());
        }
    }

    @Override // com.oplus.aiunit.vision.yn4
    public final void c(XmlPullParser xmlPullParser) {
        Intrinsics.checkNotNullParameter(xmlPullParser, "parser");
        String name = xmlPullParser.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        String lowerCase = StringsKt.trim((CharSequence) name).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        c0l c0l = this.f5536a;
        boolean areEqual = Intrinsics.areEqual(lowerCase, c0l.c.e);
        a aVar = this.b;
        if (areEqual) {
            aVar.d = true;
            aVar.e = false;
            aVar.f = false;
        } else if (Intrinsics.areEqual(lowerCase, c0l.c.f)) {
            if (aVar.d) {
                aVar.e = true;
                aVar.f = false;
                String h = h(xmlPullParser);
                if (h != null) {
                    aVar.f5537a = h;
                    aVar.b.clear();
                    aVar.c = false;
                }
            }
        } else if (Intrinsics.areEqual(lowerCase, c0l.c.g)) {
            if (aVar.d) {
                aVar.e = true;
                aVar.f = false;
                String h2 = h(xmlPullParser);
                if (h2 != null) {
                    aVar.f5537a = h2;
                    aVar.b.clear();
                    aVar.c = true;
                }
            }
        } else if (Intrinsics.areEqual(lowerCase, c0l.c.h) && aVar.d && aVar.e) {
            aVar.f = true;
        }
    }

    @Override // com.oplus.aiunit.vision.yn4
    public void d(rz9 rz9) {
        Intrinsics.checkNotNullParameter(rz9, EventType.ResidenceFenceExtra.TYPE_HOME);
    }

    @Override // com.oplus.aiunit.vision.yn4
    public final void e(XmlPullParser xmlPullParser) {
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(xmlPullParser, "parser");
        String name = xmlPullParser.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        String lowerCase = StringsKt.trim((CharSequence) name).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        c0l c0l = this.f5536a;
        boolean areEqual = Intrinsics.areEqual(lowerCase, c0l.c.e);
        a aVar = this.b;
        if (areEqual) {
            aVar.d = false;
            aVar.e = false;
            aVar.f = false;
            return;
        }
        if (Intrinsics.areEqual(lowerCase, c0l.c.f)) {
            z = true;
        } else {
            z = Intrinsics.areEqual(lowerCase, c0l.c.g);
        }
        if (z) {
            if (aVar.d && aVar.e && (str = aVar.f5537a) != null) {
                if (aVar.c) {
                    j(str, aVar.b);
                } else {
                    String str2 = (String) CollectionsKt.firstOrNull((List<? extends Object>) aVar.b);
                    if (str2 == null) {
                        str2 = "";
                    }
                    i(str, str2);
                }
            }
            aVar.f5537a = null;
            aVar.b.clear();
            aVar.e = false;
            aVar.f = false;
        } else if (Intrinsics.areEqual(lowerCase, c0l.c.h)) {
            aVar.f = false;
        }
    }

    public final String h(XmlPullParser xmlPullParser) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            Intrinsics.checkNotNullExpressionValue(attributeName, "getAttributeName(...)");
            if (Intrinsics.areEqual(StringsKt.trim((CharSequence) attributeName).toString(), this.f5536a.d.f)) {
                return xmlPullParser.getAttributeValue(i);
            }
        }
        return null;
    }

    public abstract void i(String str, String str2);

    public abstract void j(String str, List<String> list);
}
