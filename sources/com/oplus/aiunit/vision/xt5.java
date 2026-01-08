package com.oplus.aiunit.vision;

import android.text.TextUtils;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* compiled from: DownloadStrategyParamManager.kt */
/* loaded from: classes7.dex */
public final class xt5 {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f12258a = LazyKt.lazy(b.INSTANCE);
    public static final Lazy b = LazyKt.lazy(a.INSTANCE);

    /* compiled from: DownloadStrategyParamManager.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            int i;
            po3.f8587a.getClass();
            Object b = po3.b("down_strategy_parameter", "readjust_parallel_count_time_threshold", "", "cloud_service");
            if ((b instanceof String) && !TextUtils.isEmpty((CharSequence) b)) {
                kg8.e("DownloadStrategyParamManager", " init, adjustParallelCountTimeThreshold is " + b, null);
                Float floatOrNull = StringsKt.toFloatOrNull((String) b);
                if (floatOrNull != null) {
                    i = (int) floatOrNull.floatValue();
                    return Integer.valueOf(i);
                }
            }
            i = 1800000;
            return Integer.valueOf(i);
        }
    }

    /* compiled from: DownloadStrategyParamManager.kt */
    /* loaded from: classes7.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            int i;
            po3.f8587a.getClass();
            Object b = po3.b("down_strategy_parameter", "max_parallel_download_count", "", "cloud_service");
            if ((b instanceof String) && !TextUtils.isEmpty((CharSequence) b)) {
                kg8.e("DownloadStrategyParamManager", " init, maxParallelCount is " + b, null);
                Float floatOrNull = StringsKt.toFloatOrNull((String) b);
                if (floatOrNull != null) {
                    i = (int) floatOrNull.floatValue();
                    return Integer.valueOf(i);
                }
            }
            i = 3;
            return Integer.valueOf(i);
        }
    }
}
