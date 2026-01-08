package com.oplus.aiunit.vision;

import android.content.Intent;
import com.heytap.httpdns.serverHost.ServerHostInfo;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: IntentFilter.kt */
@SourceDebugExtension({"SMAP\nIntentFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntentFilter.kt\ncom/oplus/gallery/foundation/uikit/intentrouter/IntentFilter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,299:1\n1726#2,3:300\n1726#2,3:303\n1864#2,3:306\n*S KotlinDebug\n*F\n+ 1 IntentFilter.kt\ncom/oplus/gallery/foundation/uikit/intentrouter/IntentFilter\n*L\n241#1:300,3\n272#1:303,3\n291#1:306,3\n*E\n"})
/* loaded from: classes9.dex */
public final class l6b {
    public boolean e;

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashSet f6642a = new LinkedHashSet();
    public final LinkedHashSet b = new LinkedHashSet();
    public final LinkedHashSet c = new LinkedHashSet();
    public final LinkedHashSet d = new LinkedHashSet();
    public Function2<? super ka7, ? super Intent, Boolean> f = b.INSTANCE;
    public final a g = new a(null);

    /* compiled from: IntentFilter.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public Function1<? super Integer, Unit> f6643a;
        public final Function1<? super String, Unit> b;
        public final Function1<? super String, Unit> c;
        public final Function1<? super String, Unit> d;
        public final Function1<? super String, Unit> e;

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
            if (Intrinsics.areEqual(this.f6643a, aVar.f6643a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c) && Intrinsics.areEqual(this.d, aVar.d) && Intrinsics.areEqual(this.e, aVar.e)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode = this.b.hashCode();
            int hashCode2 = this.c.hashCode();
            int hashCode3 = this.d.hashCode();
            return this.e.hashCode() + ((hashCode3 + ((hashCode2 + ((hashCode + (this.f6643a.hashCode() * 31)) * 31)) * 31)) * 31);
        }

        public final String toString() {
            return "OnIntentFilterChangedCallback(onOrderChanged=" + this.f6643a + ", onActionAdded=" + this.b + ", onCategoryAdded=" + this.c + ", onMimeTypeAdded=" + this.d + ", onSchemeAdded=" + this.e + ')';
        }

        public a(Object obj) {
            g6b g6b = g6b.INSTANCE;
            h6b h6b = h6b.INSTANCE;
            i6b i6b = i6b.INSTANCE;
            j6b j6b = j6b.INSTANCE;
            k6b k6b = k6b.INSTANCE;
            Intrinsics.checkNotNullParameter(g6b, "onOrderChanged");
            Intrinsics.checkNotNullParameter(h6b, "onActionAdded");
            Intrinsics.checkNotNullParameter(i6b, "onCategoryAdded");
            Intrinsics.checkNotNullParameter(j6b, "onMimeTypeAdded");
            Intrinsics.checkNotNullParameter(k6b, "onSchemeAdded");
            this.f6643a = g6b;
            this.b = h6b;
            this.c = i6b;
            this.d = j6b;
            this.e = k6b;
        }
    }

    /* compiled from: IntentFilter.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function2<ka7, Intent, Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(2);
        }

        public final Boolean invoke(ka7 ka7, Intent intent) {
            Intrinsics.checkNotNullParameter(ka7, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter(intent, "<anonymous parameter 1>");
            return Boolean.FALSE;
        }
    }

    public final void a(String str) {
        Intrinsics.checkNotNullParameter(str, TrackHelper.KEY_ACTION_NAME);
        this.f6642a.add(str);
        this.g.b.invoke(str);
    }

    public final void b(String str) {
        Intrinsics.checkNotNullParameter(str, "category");
        this.b.add(str);
        this.g.c.invoke(str);
    }

    public final void c(String str) {
        Intrinsics.checkNotNullParameter(str, "mimeType");
        this.c.add(str);
        this.g.d.invoke(str);
    }

    public final void d(String str) {
        Intrinsics.checkNotNullParameter(str, ServerHostInfo.COLUMN_SCHEMA);
        this.d.add(str);
        this.g.e.invoke(str);
    }
}
