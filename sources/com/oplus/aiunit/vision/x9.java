package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.gallery.basebiz.R$string;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIEliminateAvailableInterceptor.kt */
/* loaded from: classes10.dex */
public final class x9 extends um1<Bundle> {
    public final Context e;
    public final Lazy f = LazyKt.lazy(b.INSTANCE);
    public final Lazy g = LazyKt.lazy(a.INSTANCE);

    /* compiled from: AIEliminateAvailableInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(bq4.f("ai_eliminate_detect_state", 0));
        }
    }

    /* compiled from: AIEliminateAvailableInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Map<Integer, ? extends Integer>> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        /* Return type fixed from 'java.util.Map<java.lang.Integer, java.lang.Integer>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Map<Integer, ? extends Integer> invoke() {
            return MapsKt.mapOf(TuplesKt.to(5, Integer.valueOf(R$string.common_network_disconnected)), TuplesKt.to(900, Integer.valueOf(com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_eliminate_can_not_eliminate_because_low_memory)), TuplesKt.to(901, Integer.valueOf(com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_eliminate_can_not_eliminate_because_low_battery)), TuplesKt.to(904, Integer.valueOf(com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_eliminate_can_not_eliminate_because_height_temperate)), TuplesKt.to(902, Integer.valueOf(com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_eliminate_can_not_eliminate_because_power_save_model)), TuplesKt.to(903, Integer.valueOf(com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_eliminate_can_not_eliminate_because_overload)));
        }
    }

    public x9(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = context;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final boolean b(vn0<Bundle> vn0) {
        return ((Map) this.f.getValue()).containsKey(Integer.valueOf(((Number) this.g.getValue()).intValue()));
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final y2a c() {
        int i;
        Integer num = (Integer) ((Map) this.f.getValue()).get(Integer.valueOf(((Number) this.g.getValue()).intValue()));
        if (num != null) {
            i = num.intValue();
        } else {
            i = com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_eliminate_can_not_eliminate_for_the_moment;
        }
        Context context = this.e;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        return new fim(-1, context.getString(i), null);
    }
}
