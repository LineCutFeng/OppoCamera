package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.iq4;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.foundation.util.R$array;
import com.oplus.gallery.foundation.util.R$string;
import java.io.Serializable;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* compiled from: SystemPropStorage.kt */
/* loaded from: classes9.dex */
public final class zol implements dna {
    public static final c b = new c();
    public static volatile zol c;

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f13083a;

    /* compiled from: SystemPropStorage.kt */
    /* loaded from: classes9.dex */
    public static abstract class a<T> {

        /* renamed from: a  reason: collision with root package name */
        public final Object f13084a;

        public a(Serializable serializable) {
            Intrinsics.checkNotNullParameter(serializable, "systemProps");
            this.f13084a = serializable;
        }
    }

    /* compiled from: SystemPropStorage.kt */
    /* loaded from: classes9.dex */
    public static class b extends a<Boolean> {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Serializable serializable) {
            super(serializable);
            Intrinsics.checkNotNullParameter(serializable, "systemProps");
        }

        public Boolean a(Boolean bool) {
            boolean z;
            Object obj = this.f13084a;
            if (obj instanceof Object[]) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
                String g = fo7.g((String[]) obj, null);
                if (g != null) {
                    return Boolean.valueOf(Boolean.parseBoolean(g));
                }
                return null;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj;
            if (bool != null) {
                z = bool.booleanValue();
            } else {
                z = false;
            }
            return Boolean.valueOf(fo7.h(str, z));
        }
    }

    /* compiled from: SystemPropStorage.kt */
    /* loaded from: classes9.dex */
    public static final class c {
    }

    /* compiled from: SystemPropStorage.kt */
    /* loaded from: classes9.dex */
    public static final class d extends b {
        public final String b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Serializable serializable, String str) {
            super(serializable);
            Intrinsics.checkNotNullParameter(serializable, "systemProps");
            Intrinsics.checkNotNullParameter(str, "value");
            this.b = str;
        }

        @Override // com.oplus.aiunit.vision.zol.b
        public final Boolean a(Boolean bool) {
            Object obj = this.f13084a;
            boolean z = obj instanceof Object[];
            String str = this.b;
            if (z) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
                return Boolean.valueOf(Intrinsics.areEqual(fo7.g((String[]) obj, null), str));
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            return Boolean.valueOf(Intrinsics.areEqual(fo7.e((String) obj), str));
        }
    }

    /* compiled from: SystemPropStorage.kt */
    /* loaded from: classes9.dex */
    public static final class e extends a<Integer> {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Serializable serializable) {
            super(serializable);
            Intrinsics.checkNotNullParameter(serializable, "systemProps");
        }
    }

    /* compiled from: SystemPropStorage.kt */
    /* loaded from: classes9.dex */
    public static final class f extends a<Long> {
    }

    /* compiled from: SystemPropStorage.kt */
    /* loaded from: classes9.dex */
    public static final class g extends a<String> {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(Serializable serializable) {
            super(serializable);
            Intrinsics.checkNotNullParameter(serializable, "systemProps");
        }
    }

    /* compiled from: SystemPropStorage.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<Map<String, a<?>>> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.String[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.String[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.String[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r2v10, types: [java.lang.String[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.String[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r2v16, types: [java.lang.String[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r2v19, types: [java.lang.String[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r2v22, types: [java.lang.String[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r2v25, types: [java.lang.String[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r2v28, types: [java.lang.String[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r2v34, types: [java.lang.String[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r2v37, types: [java.lang.String[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r2v46, types: [java.lang.String[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r2v82, types: [java.lang.String[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r2v85, types: [java.lang.String[], java.io.Serializable] */
        @Override // kotlin.jvm.functions.Function0
        public final Map<String, a<?>> invoke() {
            Pair pair = TuplesKt.to("max_brightness", new e(qxi.i(R$array.property_multibrightness, this.$context)));
            Pair pair2 = TuplesKt.to("region", new g(qxi.i(R$array.property_region, this.$context)));
            Context context = this.$context;
            int i = R$array.property_regionmark;
            Pair pair3 = TuplesKt.to("is_region_india", new d(qxi.i(i, context), "IN"));
            Pair pair4 = TuplesKt.to("is_region_us", new d(qxi.i(i, this.$context), "US"));
            Pair pair5 = TuplesKt.to("is_region_vietnam", new d(qxi.i(i, this.$context), "VN"));
            Pair pair6 = TuplesKt.to("is_region_turkey", new d(qxi.i(i, this.$context), "TR"));
            Pair pair7 = TuplesKt.to("is_region_russia", new d(qxi.i(i, this.$context), "RU"));
            Pair pair8 = TuplesKt.to("is_region_belarus", new d(qxi.i(i, this.$context), "BY"));
            Pair pair9 = TuplesKt.to("region_mark", new g(qxi.i(i, this.$context)));
            Pair pair10 = TuplesKt.to("operator", new g(qxi.i(R$array.property_operator, this.$context)));
            Pair pair11 = TuplesKt.to("after_sale_region", new g(qxi.j(R$string.property_after_sale_region, this.$context)));
            Pair pair12 = TuplesKt.to("market_name", new g(qxi.i(R$array.property_market_name, this.$context)));
            Pair pair13 = TuplesKt.to("camera_watermark_preview_market_name", new g(qxi.i(R$array.camera_watermark_preview_market_name, this.$context)));
            Pair pair14 = TuplesKt.to("ota_version", new g(qxi.j(R$string.property_ro_build_version_ota, this.$context)));
            Pair pair15 = TuplesKt.to("rom_version", new g(qxi.j(R$string.property_ro_build_display_id, this.$context)));
            Pair pair16 = TuplesKt.to("os_version", new g(qxi.i(R$array.property_rom_version, this.$context)));
            Pair pair17 = TuplesKt.to("android_version", new g(qxi.j(R$string.property_ro_build_version_release, this.$context)));
            Context context2 = this.$context;
            int i2 = R$string.property_ro_product_brand;
            return MapsKt.mutableMapOf(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, pair14, pair15, pair16, pair17, TuplesKt.to("product_brand", new g(qxi.j(i2, context2))), TuplesKt.to("is_realme_brand", new d(qxi.j(i2, this.$context), "realme")), TuplesKt.to("is_oppo_brand", new d(qxi.j(i2, this.$context), "OPPO")), TuplesKt.to("is_oneplus_brand", new d(qxi.j(i2, this.$context), "OnePlus")), TuplesKt.to("board_platform", new g(qxi.j(R$string.property_board_platform, this.$context))), TuplesKt.to("cpu_info_part_number", new g(qxi.j(R$string.property_cpu_info_part_number, this.$context))), TuplesKt.to("cpu_info", new g(qxi.j(R$string.property_cpu_info, this.$context))), TuplesKt.to("product_name", new g(qxi.j(R$string.property_ro_product_name, this.$context))), TuplesKt.to("build_time", new g(qxi.j(R$string.property_ro_build_time_fix, this.$context))), TuplesKt.to("is_fbe_version", new d(qxi.j(R$string.property_ro_crypto_type, this.$context), BusinessConstants.AI_RECALL_RESOURCE_FILE)), TuplesKt.to("display_corner_radius", new g(qxi.i(R$array.property_ro_display_rc_size, this.$context))), TuplesKt.to("secondary_display_corner_radius", new g(qxi.i(R$array.property_ro_secondary_display_rc_size, this.$context))), TuplesKt.to("is_support_brightness_enhance", new b(qxi.j(R$string.property_ro_display_gallery_brightness_enhance_enable, this.$context))), TuplesKt.to("gallery_account_test", new b("debug.gallery.account.test")), TuplesKt.to("first_api_level", new e(qxi.j(R$string.property_ro_product_first_api_level, this.$context))), TuplesKt.to("product_series", new g(qxi.j(R$string.property_ro_oplus_product_series, this.$context))));
        }
    }

    public zol(Context context) {
        this.f13083a = LazyKt.lazy(new h(context));
    }

    @Override // com.oplus.aiunit.vision.dna
    public final void a(rq4 rq4, l7a l7a) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        Intrinsics.checkNotNullParameter(l7a, "listener");
    }

    @Override // com.oplus.aiunit.vision.dna
    public final Object b(Object obj, rq4 rq4) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        throw new UnsupportedOperationException("Not support to read object from system properties");
    }

    @Override // com.oplus.aiunit.vision.dna
    public final String c(rq4 rq4, String str) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        Object obj = ((Map) this.f13083a.getValue()).get(rq4.f9574a);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.config.storage.SystemPropStorage.StringSysPropReader");
        Object obj2 = ((g) obj).f13084a;
        if (obj2 instanceof Object[]) {
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
            return fo7.g((String[]) obj2, null);
        }
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
        return fo7.f((String) obj2, str);
    }

    @Override // com.oplus.aiunit.vision.dna
    public final Object d(rq4 rq4, iq4.a aVar, Object obj) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        Intrinsics.checkNotNullParameter(aVar, Constants.MessagerConstants.ARGS_KEY);
        throw new UnsupportedOperationException("SystemProp not support to read with param! config:" + rq4.f9574a);
    }

    @Override // com.oplus.aiunit.vision.dna
    public final void e(Set<rq4> set) {
        Intrinsics.checkNotNullParameter(set, "configNodeSet");
        throw new UnsupportedOperationException("App have no permission to delete system properties");
    }

    @Override // com.oplus.aiunit.vision.dna
    public final boolean f(rq4 rq4) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        throw new UnsupportedOperationException("No meaning to call contains for system prop type config:" + rq4.f9574a);
    }

    @Override // com.oplus.aiunit.vision.dna
    public final Boolean g(rq4 rq4, boolean z) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        Object obj = ((Map) this.f13083a.getValue()).get(rq4.f9574a);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.config.storage.SystemPropStorage.BooleanSysPropReader");
        return ((b) obj).a(Boolean.valueOf(z));
    }

    @Override // com.oplus.aiunit.vision.dna
    public final Long h(rq4 rq4, long j) {
        long j2;
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        Object obj = ((Map) this.f13083a.getValue()).get(rq4.f9574a);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.config.storage.SystemPropStorage.LongSysPropReader");
        Long valueOf = Long.valueOf(j);
        Object obj2 = ((f) obj).f13084a;
        if (obj2 instanceof Object[]) {
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
            String g2 = fo7.g((String[]) obj2, null);
            if (g2 != null) {
                return StringsKt.toLongOrNull(g2);
            }
            return null;
        }
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj2;
        if (valueOf != null) {
            j2 = valueOf.longValue();
        } else {
            j2 = 0;
        }
        return Long.valueOf(fo7.k(str, j2));
    }

    @Override // com.oplus.aiunit.vision.dna
    public final Integer i(rq4 rq4, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        Object obj = ((Map) this.f13083a.getValue()).get(rq4.f9574a);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.config.storage.SystemPropStorage.IntSysPropReader");
        Integer valueOf = Integer.valueOf(i);
        Object obj2 = ((e) obj).f13084a;
        if (obj2 instanceof Object[]) {
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
            String g2 = fo7.g((String[]) obj2, null);
            if (g2 != null) {
                return StringsKt.toIntOrNull(g2);
            }
            return null;
        }
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj2;
        if (valueOf != null) {
            i2 = valueOf.intValue();
        } else {
            i2 = 0;
        }
        return Integer.valueOf(fo7.j(str, i2));
    }

    @Override // com.oplus.aiunit.vision.dna
    public final void j(rq4 rq4, l7a l7a) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        Intrinsics.checkNotNullParameter(l7a, "listener");
    }

    @Override // com.oplus.aiunit.vision.dna
    public final void k(Object obj, rq4 rq4) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        throw new UnsupportedOperationException("App have no permission to write system properties");
    }
}
