package com.oplus.aiunit.vision;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringBuilderJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: BaseSqlSimplifier.kt */
/* loaded from: classes9.dex */
public abstract class iw1 {

    /* renamed from: a  reason: collision with root package name */
    public final String f5652a;
    public final int b;
    public final StringBuilder c;
    public final Lazy d;

    /* compiled from: BaseSqlSimplifier.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ iw1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(iw1 iw1) {
            super(0);
            this.this$0 = iw1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "@" + this.this$0.hashCode() + '@';
        }
    }

    public iw1() {
        this(null);
    }

    public int a(int i) {
        StringsKt__StringBuilderJVMKt.clear(this.c);
        int max = Math.max(0, i);
        while (true) {
            int i2 = this.b;
            if (max >= i2) {
                return i2;
            }
            String str = this.f5652a;
            if (str != null) {
                char charAt = str.charAt(max);
                if (!b(charAt)) {
                    return max;
                }
                max = c(charAt, max);
            }
            max++;
        }
    }

    public abstract boolean b(char c);

    public abstract int c(char c, int i);

    public final String d(String str, String str2) {
        int i;
        Lazy lazy = this.d;
        if (str != null) {
            i = StringsKt__StringsKt.indexOf$default((CharSequence) str, (String) lazy.getValue(), 0, false, 6, (Object) null);
        } else {
            i = -1;
        }
        if (i < 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        Intrinsics.checkNotNull(str);
        String substring = str.substring(0, i);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        sb.append(substring);
        sb.append(str2);
        String substring2 = str.substring(((String) lazy.getValue()).length() + i);
        Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
        sb.append(substring2);
        return sb.toString();
    }

    public final String e(String str) {
        String sb = this.c.toString();
        Intrinsics.checkNotNullExpressionValue(sb, "toString(...)");
        return f(str, sb);
    }

    public String f(String str, String str2) {
        return d(str, str2);
    }

    public final String toString() {
        return ((String) this.d.getValue()) + " => " + ((Object) this.c);
    }

    public iw1(String str) {
        this.f5652a = str;
        this.c = new StringBuilder();
        this.d = LazyKt.lazy(new a(this));
        this.b = str != null ? str.length() : 0;
    }
}
