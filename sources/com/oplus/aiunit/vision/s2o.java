package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import com.oplus.dmp.sdk.BusinessConstants;
import java.util.Hashtable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WidgetImageFileLoader.kt */
@SourceDebugExtension({"SMAP\nWidgetImageFileLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WidgetImageFileLoader.kt\ncom/oplus/gallery/widgetpage/image/WidgetImageFileLoader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,302:1\n1#2:303\n*E\n"})
/* loaded from: classes11.dex */
public final class s2o {

    /* renamed from: a  reason: collision with root package name */
    public static final s2o f9741a = new s2o();
    public static final Hashtable<String, List<a>> b = new Hashtable<>();

    /* compiled from: WidgetImageFileLoader.kt */
    /* loaded from: classes11.dex */
    public interface a {
        void a(Uri uri);
    }

    /* compiled from: WidgetImageFileLoader.kt */
    /* loaded from: classes11.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final qlc f9742a;
        public final int b;
        public final int c;
        public final a d;
        public final String e;
        public final boolean f;

        public b(qlc qlc, int i, int i2, n3o n3o, String str, boolean z) {
            Intrinsics.checkNotNullParameter(qlc, "mediaItem");
            Intrinsics.checkNotNullParameter(str, "key");
            this.f9742a = qlc;
            this.b = i;
            this.c = i2;
            this.d = n3o;
            this.e = str;
            this.f = z;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f9742a, bVar.f9742a) && this.b == bVar.b && this.c == bVar.c && Intrinsics.areEqual(this.d, bVar.d) && Intrinsics.areEqual(this.e, bVar.e) && this.f == bVar.f) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int a2 = l65.a(this.c, l65.a(this.b, this.f9742a.hashCode() * 31, 31), 31);
            a aVar = this.d;
            if (aVar == null) {
                i = 0;
            } else {
                i = aVar.hashCode();
            }
            return Boolean.hashCode(this.f) + nl.b(this.e, (a2 + i) * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("SaveImageParam(mediaItem=");
            sb.append(this.f9742a);
            sb.append(", targetWidth=");
            sb.append(this.b);
            sb.append(", targetHeight=");
            sb.append(this.c);
            sb.append(", callback=");
            sb.append(this.d);
            sb.append(", key=");
            sb.append(this.e);
            sb.append(", needAutoCrop=");
            return lg2.c(sb, this.f, ')');
        }
    }

    public static Uri a(Context context, String str) {
        r2o r2o = r2o.b;
        r2o.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "key");
        kg8.e("BaseFileCacheService", "getCache", null);
        r2o.f5983a.put(str, Long.valueOf(System.currentTimeMillis()));
        tt7 tt7 = new tt7(r2o.b(context).b, str);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tt7, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        if (tt7.e()) {
            return r2o.c(tt7);
        }
        return null;
    }

    public static void b(Context context, iwh iwh, b bVar) {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        Hashtable<String, List<a>> hashtable = b;
        s35 s35 = new s35(new t2o(booleanRef), 2);
        String str = bVar.e;
        List<a> computeIfAbsent = hashtable.computeIfAbsent(str, s35);
        a aVar = bVar.d;
        if (aVar != null) {
            Intrinsics.checkNotNull(computeIfAbsent);
            computeIfAbsent.add(aVar);
        }
        al2.b(new StringBuilder("loadImageWhenNoCache: taskExists="), booleanRef.element, "WidgetImageFileLoader", 3);
        if (!booleanRef.element) {
            iwh.i(new u2o(context, bVar), new v2o(str));
        }
    }

    public static String c(int i, int i2, qlc qlc, boolean z) {
        String d = mhc.d(qlc.w() + "-" + qlc.x() + "-" + qlc.p() + "-" + qlc.K() + "-" + i + "-" + i2 + "-" + z);
        Intrinsics.checkNotNullExpressionValue(d, "let(...)");
        return d;
    }
}
