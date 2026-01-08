package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.aiunit.vision.l0l;
import com.oplus.aiunit.vision.rz9;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: SolutionsFactory.kt */
/* loaded from: classes8.dex */
public final class h0l extends Lambda implements Function2<l0l.a, XmlPullParser, List<? extends szk>> {
    final /* synthetic */ Uri $uri;

    /* compiled from: SolutionsFactory.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ l0l.a $version;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(l0l.a aVar) {
            super(0);
            this.$version = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            l0l.a aVar = this.$version;
            return "No matching Solutions decoder found for " + aVar + ", Solutions cannot be parsed";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h0l(Uri uri) {
        super(2);
        this.$uri = uri;
    }

    public final List<szk> invoke(l0l.a aVar, XmlPullParser xmlPullParser) {
        Intrinsics.checkNotNullParameter(aVar, "version");
        Intrinsics.checkNotNullParameter(xmlPullParser, "parser");
        Function0<e0l> function0 = i0l.f5310a.get(aVar);
        if (function0 != null) {
            ArrayList a2 = function0.invoke().a(rz9.a.a(this.$uri), xmlPullParser);
            if (a2 != null) {
                return a2;
            }
        }
        cj.d("SolutionsFactory", null, new a(aVar), 2);
        return null;
    }
}
