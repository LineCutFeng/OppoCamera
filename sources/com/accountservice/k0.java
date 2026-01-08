package com.accountservice;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.MasterKey;
import com.platform.usercenter.common.constants.AcConstants;
import com.platform.usercenter.common.util.AcLogUtil;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AcSpUtils.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u0010\u0011\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0018\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0018\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0007R7\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006`\u00078BX\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/platform/usercenter/common/util/AcSpUtils;", "", "()V", "spMap", "Ljava/util/HashMap;", "", "Lcom/platform/usercenter/common/util/AcSpHelper;", "Lkotlin/collections/HashMap;", "getSpMap", "()Ljava/util/HashMap;", "spMap$delegate", "Lkotlin/Lazy;", "getCommonSp", "context", "Landroid/content/Context;", "getEncryptedSp", "fileName", "getLoggedSp", "getSp", "getUnreliableEncryptedSp", "account-service-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class k0 {

    /* renamed from: a  reason: collision with root package name */
    public static final k0 f432a = new k0();
    public static final Lazy b = LazyKt.lazy(a.INSTANCE);

    /* compiled from: AcSpUtils.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003`\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Ljava/util/HashMap;", "", "Lcom/platform/usercenter/common/util/AcSpHelper;", "Lkotlin/collections/HashMap;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class a extends Lambda implements Function0<HashMap<String, j0>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HashMap<String, j0> invoke() {
            return new HashMap<>();
        }
    }

    @JvmStatic
    public static final j0 a(String str, Context context) {
        Intrinsics.checkNotNullParameter(str, "fileName");
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy lazy = b;
        j0 j0Var = (j0) ((HashMap) lazy.getValue()).get(str);
        if (j0Var != null) {
            return j0Var;
        }
        try {
            MasterKey build = new MasterKey.Builder(context).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build();
            Intrinsics.checkNotNullExpressionValue(build, "Builder(context)\n       …                 .build()");
            SharedPreferences create = EncryptedSharedPreferences.create(context, str, build, EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
            AcLogUtil.i("AcSpUtils", "create EncryptedSharedPreferences for " + str);
            Intrinsics.checkNotNullExpressionValue(create, "it");
            j0 j0Var2 = new j0(create, true, str);
            ((HashMap) lazy.getValue()).put(str, j0Var2);
            return j0Var2;
        } catch (Throwable th) {
            AcLogUtil.e("AcSpUtils", "getEncryptedSp error! " + th);
            return null;
        }
    }

    @JvmStatic
    public static final j0 b(String str, Context context) {
        Intrinsics.checkNotNullParameter(str, "fileName");
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy lazy = b;
        j0 j0Var = (j0) ((HashMap) lazy.getValue()).get(str);
        if (j0Var != null) {
            return j0Var;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "newSp");
        j0 j0Var2 = new j0(sharedPreferences, false, str);
        ((HashMap) lazy.getValue()).put(str, j0Var2);
        return j0Var2;
    }

    @JvmStatic
    public static final j0 c(String str, Context context) {
        Intrinsics.checkNotNullParameter(str, "fileName");
        Intrinsics.checkNotNullParameter(context, "context");
        j0 a2 = a(str, context);
        if (a2 == null) {
            return b(str, context);
        }
        return a2;
    }

    @JvmStatic
    public static final j0 b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return b(AcConstants.SP_LOGGED, context);
    }

    @JvmStatic
    public static final j0 a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return b(AcConstants.SP_COMMON, context);
    }
}
