package com.oplus.aiunit.vision;

import android.content.Context;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: FilterEffectConverter.kt */
/* loaded from: classes10.dex */
public final class zy7 {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f13187a = LazyKt.lazy(b.INSTANCE);
    public final Lazy b = LazyKt.lazy(a.INSTANCE);
    public final efn c = new efn("", 0.0f, "");

    /* compiled from: FilterEffectConverter.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<List<? extends hz7>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        /* Return type fixed from 'java.util.List<com.oplus.aiunit.vision.hz7>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final List<? extends hz7> invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return ((iz7) ydb.c(k71.d(context, "tbluniformeditor/filter/tbl_uniform_editor_filter_information.json"), iz7.class)).a();
        }
    }

    /* compiled from: FilterEffectConverter.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_ipu_filter", false, 4));
        }
    }

    public final efn a(c08 c08) {
        String str;
        boolean booleanValue = ((Boolean) this.f13187a.getValue()).booleanValue();
        String str2 = c08.j;
        if (booleanValue) {
            str = lda.b("/odm/etc/camera/meishe_lut/", str2);
            boolean c = d61.c(str);
            if (bi8.J()) {
                kg8.b("FilterEffectConverter", 5, "findFilterFilePath " + str + " exists " + c);
            } else {
                u4c.a("findFilterFilePath exists ", c, "FilterEffectConverter", 5);
            }
            if (!c) {
                kg8.l("FilterEffectConverter", 5, "findFilterFilePath path is null", null);
                str = "";
            }
        } else {
            for (hz7 hz7 : (List) this.b.getValue()) {
                if (Intrinsics.areEqual(str2, hz7.a())) {
                    str = "assets:/tbluniformeditor/filter/" + hz7.b();
                    if (bi8.J()) {
                        w8k.a(" findFilterPath filterPath = ", str, "FilterEffectConverter", 5);
                    }
                }
            }
            str = "";
        }
        return new efn(str, c08.k, c08.i);
    }
}
