package com.oplus.aiunit.vision;

import android.content.Context;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;

/* compiled from: MigrateManager.kt */
@SourceDebugExtension({"SMAP\nMigrateManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MigrateManager.kt\ncom/oplus/gallery/framework/abilities/config/migrate/MigrateManager\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,298:1\n215#2:299\n215#2,2:300\n216#2:302\n*S KotlinDebug\n*F\n+ 1 MigrateManager.kt\ncom/oplus/gallery/framework/abilities/config/migrate/MigrateManager\n*L\n52#1:299\n54#1:300,2\n52#1:302\n*E\n"})
/* loaded from: classes9.dex */
public final class o0d {
    public static final Map<a, a> c;
    public static final Map<a, a> d;
    public static final Map<a, a> e;
    public static final Map<a, a> f;
    public static final Map<a, a> g;
    public static final Map<a, a> h;
    public static final Map<Integer, Map<a, a>> i;

    /* renamed from: a  reason: collision with root package name */
    public final Context f7859a;
    public int b;

    /* compiled from: MigrateManager.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f7860a;
        public final String b;
        public final KClass<?> c;

        public a(String str, String str2, KClass<?> kClass) {
            Intrinsics.checkNotNullParameter(str, "spName");
            Intrinsics.checkNotNullParameter(str2, "key");
            Intrinsics.checkNotNullParameter(kClass, "dataType");
            this.f7860a = str;
            this.b = str2;
            this.c = kClass;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f7860a, aVar.f7860a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.c.hashCode() + nl.b(this.b, this.f7860a.hashCode() * 31, 31);
        }

        public final String toString() {
            return "SpData(spName=" + this.f7860a + ", key=" + this.b + ", dataType=" + this.c + ')';
        }
    }

    static {
        Class cls = Integer.TYPE;
        Map<a, a> mutableMapOf = MapsKt.mutableMapOf(TuplesKt.to(new a("layer_type_sp", "layer_type", Reflection.getOrCreateKotlinClass(cls)), new a("business_colorManagement_config", "business_colorManagement_is_wide_color_gamut_enabled", Reflection.getOrCreateKotlinClass(cls))));
        c = mutableMapOf;
        Class cls2 = Boolean.TYPE;
        Map<a, a> mutableMapOf2 = MapsKt.mutableMapOf(TuplesKt.to(new a("com.coloros.gallery3d_preferences", "pref_art_show_switch_state", Reflection.getOrCreateKotlinClass(cls2)), new a("common_userProfile_config", "common_userProfile_viewBehavior_art_show_switch", Reflection.getOrCreateKotlinClass(cls2))));
        d = mutableMapOf2;
        Map<a, a> mutableMapOf3 = MapsKt.mutableMapOf(TuplesKt.to(new a("pref_component", "first_using_hdr_transform", Reflection.getOrCreateKotlinClass(cls2)), new a("business_pages_config", "business_pages_photoPage_menu_first_using_hdr_transform", Reflection.getOrCreateKotlinClass(cls2))), TuplesKt.to(new a("pref_component", "first_using_rename_file", Reflection.getOrCreateKotlinClass(cls2)), new a("business_pages_config", "business_pages_photoPage_menu_first_using_rename_file", Reflection.getOrCreateKotlinClass(cls2))), TuplesKt.to(new a("pref_component", "first_using_sensitive_mosaic", Reflection.getOrCreateKotlinClass(cls2)), new a("business_editor_config", "business_editor_photoEditor_first_using_sensitive_mosaic", Reflection.getOrCreateKotlinClass(cls2))), TuplesKt.to(new a("pref_component", "pref_video_auto_play_key", Reflection.getOrCreateKotlinClass(cls2)), new a("common_userProfile_config", "common_userProfile_viewBehavior_video_auto_play", Reflection.getOrCreateKotlinClass(cls2))));
        e = mutableMapOf3;
        Map<a, a> mutableMapOf4 = MapsKt.mutableMapOf(TuplesKt.to(new a("com.coloros.gallery3d_preferences", "privacy_statement_version", Reflection.getOrCreateKotlinClass(cls)), new a("common_userProfile_config", "common_userProfile_privacy_privacy_statement_version", Reflection.getOrCreateKotlinClass(cls))));
        f = mutableMapOf4;
        Map<a, a> mutableMapOf5 = MapsKt.mutableMapOf(TuplesKt.to(new a("cloudkit_account_sp", "cloudkit_sdk_version", Reflection.getOrCreateKotlinClass(cls)), new a("business_cloudSync_config", "business_cloudSync_albumSyncing_cloud_data_version", Reflection.getOrCreateKotlinClass(cls))));
        g = mutableMapOf5;
        Class cls3 = Long.TYPE;
        Map<a, a> mutableMapOf6 = MapsKt.mutableMapOf(TuplesKt.to(new a("business_cloudSync_config", "business_cloudSync_albumSyncing_key_ignore_time_for_pay", Reflection.getOrCreateKotlinClass(cls3)), new a("business_cloudSync_config", "business_cloudSync_albumSyncing_key_ignore_time_for_pay_new", Reflection.getOrCreateKotlinClass(String.class))), TuplesKt.to(new a("business_cloudSync_config", "business_cloudSync_albumSyncing_key_ignore_time_for_sw", Reflection.getOrCreateKotlinClass(cls3)), new a("business_cloudSync_config", "business_cloudSync_albumSyncing_key_ignore_time_for_sw_new", Reflection.getOrCreateKotlinClass(String.class))));
        h = mutableMapOf6;
        i = MapsKt.mutableMapOf(TuplesKt.to(1, mutableMapOf), TuplesKt.to(2, mutableMapOf2), TuplesKt.to(3, mutableMapOf3), TuplesKt.to(4, mutableMapOf4), TuplesKt.to(5, mutableMapOf5), TuplesKt.to(6, mutableMapOf6));
    }

    public o0d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f7859a = context;
    }
}
