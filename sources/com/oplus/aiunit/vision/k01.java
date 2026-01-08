package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Build;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ApkInfo.kt */
/* loaded from: classes6.dex */
public final class k01 implements l3a {

    /* renamed from: a  reason: collision with root package name */
    public final String f6105a = "Util";
    public final Lazy b = LazyKt.lazy(new b(this));
    public final Lazy c = LazyKt.lazy(new a(this));
    public final Context d;
    public final j0c e;

    /* compiled from: ApkInfo.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        final /* synthetic */ k01 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(k01 k01) {
            super(0);
            this.this$0 = k01;
        }

        /* Return type fixed from 'int' to match base method */
        /* JADX WARN: Type inference failed for: r0v2, types: [int, java.lang.Integer] */
        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            try {
                return this.this$0.d.getPackageManager().getPackageInfo(this.this$0.d.getPackageName(), 0).versionCode;
            } catch (Throwable unused) {
                k01 k01 = this.this$0;
                j0c j0c = k01.e;
                if (j0c == null) {
                    return null;
                }
                j0c.d(j0c, k01.f6105a, "getVersionCode--Exception", null, 12);
                return null;
            }
        }
    }

    /* compiled from: ApkInfo.kt */
    /* loaded from: classes6.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ k01 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(k01 k01) {
            super(0);
            this.this$0 = k01;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            try {
                String str = this.this$0.d.getPackageManager().getPackageInfo(this.this$0.d.getPackageName(), 0).versionName;
                Intrinsics.checkNotNullExpressionValue(str, "info.versionName");
                return str;
            } catch (Throwable unused) {
                return "0";
            }
        }
    }

    public k01(Context context, j0c j0c) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = context;
        this.e = j0c;
    }

    @Override // com.oplus.aiunit.vision.l3a
    public final String a() {
        String str = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(str, "Build.MODEL");
        return str;
    }

    @Override // com.oplus.aiunit.vision.l3a
    public final String b() {
        String str = Build.BRAND;
        Intrinsics.checkNotNullExpressionValue(str, "Build.BRAND");
        return str;
    }

    @Override // com.oplus.aiunit.vision.l3a
    public final String c() {
        Context context = this.d;
        try {
            String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
            Intrinsics.checkNotNullExpressionValue(str, "info.packageName");
            return str;
        } catch (Throwable th) {
            j0c j0c = this.e;
            if (j0c != null) {
                j0c.d(j0c, this.f6105a, hbd.a("getPackageName:", th), null, 12);
            }
            return "0";
        }
    }

    @Override // com.oplus.aiunit.vision.l3a
    public final String d() {
        return (String) this.b.getValue();
    }
}
