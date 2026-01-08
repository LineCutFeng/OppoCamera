package com.oplus.aiunit.vision;

import android.content.SharedPreferences;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: StatRateHelper.kt */
/* loaded from: classes6.dex */
public final class h7l {
    public final j0c b;
    public final Lazy d;
    public int e;
    public final k1a f;
    public final SharedPreferences g;

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f4949a = LazyKt.lazy(a.INSTANCE);
    public final Lazy c = LazyKt.lazy(c.INSTANCE);

    /* compiled from: StatRateHelper.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function0<Random> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Random invoke() {
            return new Random();
        }
    }

    /* compiled from: StatRateHelper.kt */
    /* loaded from: classes6.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ h7l this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(h7l h7l) {
            super(0);
            this.this$0 = h7l;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            SharedPreferences.Editor edit;
            SharedPreferences.Editor remove;
            SharedPreferences sharedPreferences = this.this$0.g;
            if (!(sharedPreferences == null || (edit = sharedPreferences.edit()) == null || (remove = edit.remove((String) this.this$0.c.getValue())) == null)) {
                remove.apply();
            }
            return lda.b("records_nums_", new SimpleDateFormat("yyyyMMdd").format(new Date()).toString());
        }
    }

    /* compiled from: StatRateHelper.kt */
    /* loaded from: classes6.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return lda.b("records_nums_", new SimpleDateFormat("yyyyMMdd").format(new Date(new Date().getTime() - ((long) 86400000))).toString());
        }
    }

    public h7l(qx9 qx9, k1a k1a, SharedPreferences sharedPreferences) {
        Integer num;
        Intrinsics.checkNotNullParameter(qx9, "heyCenter");
        Intrinsics.checkNotNullParameter(k1a, "heyConfig");
        this.f = k1a;
        this.g = sharedPreferences;
        this.b = qx9.h;
        Lazy lazy = LazyKt.lazy(new b(this));
        this.d = lazy;
        if (sharedPreferences != null) {
            num = Integer.valueOf(sharedPreferences.getInt((String) lazy.getValue(), 0));
        } else {
            num = null;
        }
        this.e = s6o.c(num);
    }

    public final boolean a() {
        int i;
        k1a k1a = this.f;
        if (!k1a.f6122a) {
            return false;
        }
        int i2 = k1a.c;
        if (i2 > 100) {
            i = 100;
        } else {
            i = i2;
        }
        int nextInt = ((Random) this.f4949a.getValue()).nextInt(100) + 1;
        j0c j0c = this.b;
        if (nextInt > i) {
            j0c.i("StatRateHelper", "ignore record by sample ratio is " + i2, null, new Object[0]);
            return false;
        }
        int i3 = this.e;
        if (i3 >= 200000) {
            j0c.i("StatRateHelper", "ignore record by today record", null, new Object[0]);
            return false;
        }
        this.e = i3 + 1;
        return true;
    }
}
