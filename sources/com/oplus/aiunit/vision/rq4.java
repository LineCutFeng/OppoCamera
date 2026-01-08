package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: ConfigNode.kt */
/* loaded from: classes9.dex */
public final class rq4 {

    /* renamed from: a  reason: collision with root package name */
    public final String f9574a;
    public final String b;
    public final mkd c;
    public List<rq4> d;
    public final Lazy e = LazyKt.lazy(new a(this));
    public String f;
    public rq4 g;

    /* compiled from: ConfigNode.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ rq4 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(rq4 rq4) {
            super(0);
            this.this$0 = rq4;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            rq4 rq4 = this.this$0;
            StringBuilder sb = new StringBuilder();
            String str = rq4.f;
            if (str != null) {
                int i = StringsKt__StringsKt.indexOf$default((CharSequence) str, "_", 0, false, 6, (Object) null);
                if (i != -1) {
                    i = StringsKt__StringsKt.indexOf$default((CharSequence) str, "_", i + 1, false, 4, (Object) null);
                }
                if (i == -1) {
                    sb.append(str);
                    sb.append("_config");
                    String sb2 = sb.toString();
                    Intrinsics.checkNotNull(sb2);
                    return sb2;
                }
                String substring = str.substring(0, i);
                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                sb.append(substring);
                sb.append("_config");
                String sb3 = sb.toString();
                Intrinsics.checkNotNull(sb3);
                return sb3;
            }
            String sb4 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(sb4, "toString(...)");
            return sb4;
        }
    }

    public rq4(String str, String str2, mkd mkd) {
        Intrinsics.checkNotNullParameter(str, "id");
        this.f9574a = str;
        this.b = str2;
        this.c = mkd;
    }

    public final String a() {
        return this.f9574a;
    }

    public final String b() {
        return (String) this.e.getValue();
    }

    public final void c(ArrayList arrayList) {
        this.d = arrayList;
    }

    public final String toString() {
        String str = this.f;
        String b = b();
        List<rq4> list = this.d;
        StringBuilder sb = new StringBuilder("{id='");
        sb.append(this.f9574a);
        sb.append("', parentId ='");
        ydo.a(sb, this.b, "', qualifiedKey='", str, "', spName ='");
        sb.append(b);
        sb.append("', children=");
        sb.append(list);
        sb.append("}");
        return sb.toString();
    }
}
