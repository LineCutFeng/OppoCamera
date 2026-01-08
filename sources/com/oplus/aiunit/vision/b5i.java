package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: ProcessProperties.kt */
/* loaded from: classes6.dex */
public final class b5i {
    public final Lazy c;
    public final Context e;
    public final j0c f;

    /* renamed from: a  reason: collision with root package name */
    public final String f2221a = "properties";
    public final String b = "pref_net_okhttp_v2";
    public final Lazy d = LazyKt.lazy(new b(this));

    /* compiled from: ProcessProperties.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $appIdSuffix;
        final /* synthetic */ b5i this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(b5i b5i, String str) {
            super(0);
            this.this$0 = b5i;
            this.$appIdSuffix = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            if (this.this$0.a() != null) {
                return this.this$0.b + this.$appIdSuffix + '_' + this.this$0.a();
            }
            return this.this$0.b + this.$appIdSuffix;
        }
    }

    /* compiled from: ProcessProperties.kt */
    /* loaded from: classes6.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ b5i this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(b5i b5i) {
            super(0);
            this.this$0 = b5i;
        }

        /* JADX WARNING: Removed duplicated region for block: B:13:0x0047  */
        /* JADX WARNING: Removed duplicated region for block: B:63:0x0107  */
        /* JADX WARNING: Removed duplicated region for block: B:80:0x004a A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.String invoke() {
            /*
            // Method dump skipped, instructions count: 291
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.b5i.b.invoke():java.lang.String");
        }
    }

    public b5i(Context context, j0c j0c, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "appIdSuffix");
        this.e = context;
        this.f = j0c;
        this.c = LazyKt.lazy(new a(this, str));
    }

    public final String a() {
        Integer num;
        Lazy lazy = this.d;
        String str = (String) lazy.getValue();
        if (str != null) {
            num = Integer.valueOf(StringsKt__StringsKt.indexOf$default((CharSequence) str, EventType.EventAssociationExtra.JOINT, 0, false, 6, (Object) null));
        } else {
            num = null;
        }
        int c = s6o.c(num);
        if (c <= 0) {
            return null;
        }
        String str2 = (String) lazy.getValue();
        Intrinsics.checkNotNull(str2);
        int i = c + 1;
        if (str2 != null) {
            String substring = str2.substring(i);
            Intrinsics.checkNotNullExpressionValue(substring, "(this as java.lang.String).substring(startIndex)");
            String replace = new Regex(EventType.EventAssociationExtra.JOINT).replace(substring, "_");
            j0c j0c = this.f;
            if (j0c != null) {
                j0c.f(this.f2221a, gc7.a("buildProperties processFlag (", replace, ')'), null, new Object[0]);
            }
            return replace;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }
}
