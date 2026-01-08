package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.Context;
import com.oplus.coreapp.appfeature.AppFeatureProviderUtils;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FeatureGetter.kt */
/* loaded from: classes9.dex */
public final class u21 implements iaa {

    /* renamed from: a  reason: collision with root package name */
    public final Context f10624a;
    public final String b;
    public final boolean c;

    public u21(Context context, String str, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f10624a = context;
        this.b = str;
        this.c = z;
    }

    @Override // com.oplus.aiunit.vision.iaa
    public final Boolean get() {
        Context context = this.f10624a;
        ContentResolver contentResolver = context.getContentResolver();
        String str = this.b;
        if (!AppFeatureProviderUtils.e(contentResolver, str)) {
            return Boolean.valueOf(this.c);
        }
        return Boolean.valueOf(AppFeatureProviderUtils.a(context.getContentResolver(), str, false));
    }

    public final String toString() {
        String str = this.b;
        if (str == null) {
            return "";
        }
        return str;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public u21(Context context, String str, Function0<Boolean> function0) {
        this(context, str, function0.invoke().booleanValue());
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function0, "defaultValueFunc");
    }
}
