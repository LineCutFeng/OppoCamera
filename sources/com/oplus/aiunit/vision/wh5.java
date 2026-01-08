package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DeviceResource.kt */
/* loaded from: classes6.dex */
public final class wh5 {

    /* renamed from: a  reason: collision with root package name */
    public final String f11695a = "DeviceResource";
    public final Lazy b;
    public final Context c;
    public final j0c d;
    public final SharedPreferences e;
    public final l8a f;
    public final ExecutorService g;

    /* compiled from: DeviceResource.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ wh5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(wh5 wh5) {
            super(0);
            this.this$0 = wh5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.b();
        }
    }

    /* compiled from: DeviceResource.kt */
    /* loaded from: classes6.dex */
    public static final class b extends Lambda implements Function0<sy9<String>> {
        final /* synthetic */ wh5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(wh5 wh5) {
            super(0);
            this.this$0 = wh5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final sy9<String> invoke() {
            ExecutorService executorService = this.this$0.g;
            Intrinsics.checkNotNullParameter(executorService, "executor");
            if (s0a.l == null) {
                synchronized (s0a.class) {
                    if (s0a.l == null) {
                        Intrinsics.checkNotNullParameter(executorService, "executor");
                        Intrinsics.checkNotNullParameter(executorService, "executor");
                        s0a.l = new i5n(executorService);
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
            return s0a.l;
        }
    }

    /* compiled from: DeviceResource.kt */
    /* loaded from: classes6.dex */
    public static final class c extends Lambda implements Function0<List<? extends String>> {
        final /* synthetic */ wh5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(wh5 wh5) {
            super(0);
            this.this$0 = wh5;
        }

        /* Return type fixed from 'java.util.List<java.lang.String>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final List<? extends String> invoke() {
            List<? extends String> listOf;
            String string = this.this$0.e.getString("TAP-GSLB-KEY", null);
            return (string == null || (listOf = CollectionsKt.listOf(string)) == null) ? CollectionsKt.emptyList() : listOf;
        }
    }

    public wh5(Context context, j0c j0c, SharedPreferences sharedPreferences, l8a l8a, ExecutorService executorService) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(j0c, "logger");
        Intrinsics.checkNotNullParameter(sharedPreferences, "spConfig");
        Intrinsics.checkNotNullParameter(l8a, "deviceInfo");
        Intrinsics.checkNotNullParameter(executorService, "ioExecutor");
        this.c = context;
        this.d = j0c;
        this.e = sharedPreferences;
        this.f = l8a;
        this.g = executorService;
        if (l8a != null) {
            l8a.e(new a(this));
        }
        this.b = LazyKt.lazy(new b(this));
    }

    public final void a(String str) {
        boolean z;
        h5n b2;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            j0c.b(this.d, this.f11695a, lda.b("saveTapGslbKey value:", str), null, 12);
            if (true ^ Intrinsics.areEqual(str, b())) {
                sy9 sy9 = (sy9) this.b.getValue();
                if (!(sy9 == null || (b2 = sy9.b()) == null)) {
                    b2.a("TAP-GSLB-KEY", CollectionsKt.listOf(str));
                }
                SharedPreferences.Editor edit = this.e.edit();
                if (edit != null) {
                    edit.putString("TAP-GSLB-KEY", str);
                    edit.commit();
                }
            }
        }
    }

    public final String b() {
        List list;
        boolean z;
        mmh a2;
        sy9 sy9 = (sy9) this.b.getValue();
        if (sy9 == null || (a2 = sy9.a(new c(this))) == null) {
            list = null;
        } else {
            a2.b();
            list = a2.a();
        }
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return "";
        }
        return (String) list.get(0);
    }
}
