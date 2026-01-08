package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: WatermarkMasterInfoUtils.kt */
/* loaded from: classes9.dex */
public final class atn {

    /* renamed from: a  reason: collision with root package name */
    public static final ArrayList<String> f2080a = CollectionsKt.arrayListOf(BaseDrawConfig.PREMIUM_EDITION_TEXT);
    public static final Lazy b = LazyKt.lazy(a.INSTANCE);

    /* compiled from: WatermarkMasterInfoUtils.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return Integer.valueOf(atn.a(context));
        }
    }

    /* compiled from: WatermarkMasterInfoUtils.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.IntRef $version;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Ref.IntRef intRef) {
            super(0);
            this.$version = intRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "cameraIpuWatermarkMasterVersion: " + this.$version.element;
        }
    }

    @JvmStatic
    public static final int a(Context context) {
        Object obj;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        PackageManager packageManager;
        Ref.IntRef intRef = new Ref.IntRef();
        int i = 1;
        intRef.element = 1;
        try {
            Result.Companion companion = Result.Companion;
            if (context == null || (packageManager = context.getPackageManager()) == null) {
                applicationInfo = null;
            } else {
                applicationInfo = packageManager.getApplicationInfo("com.oplus.camera", 128);
            }
            if (!(applicationInfo == null || (bundle = applicationInfo.metaData) == null)) {
                i = bundle.getInt("ai.master.watermark.version", 1);
            }
            intRef.element = i;
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            kg8.l("WatermarkMasterInfoUtil", 3, "get cameraIpuWatermarkMasterVersion metadata failed", r4);
        }
        kg8.c("WatermarkMasterInfoUtil", 3, new b(intRef));
        return intRef.element;
    }

    @JvmStatic
    public static final String b(String str) {
        Intrinsics.checkNotNullParameter(str, "deviceName");
        Iterator<String> it = f2080a.iterator();
        while (it.hasNext()) {
            String next = it.next();
            Intrinsics.checkNotNull(next);
            if (StringsKt__StringsJVMKt.endsWith$default(str, next, false, 2, null)) {
                return next;
            }
        }
        return null;
    }
}
