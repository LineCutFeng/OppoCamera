package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.abilities.download.utils.ConfigChecker;
import java.io.File;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AiFilterModelConfig.kt */
@SourceDebugExtension({"SMAP\nAiFilterModelConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiFilterModelConfig.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/aifilter/AiFilterModelConfig\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,93:1\n12271#2,2:94\n*S KotlinDebug\n*F\n+ 1 AiFilterModelConfig.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/aifilter/AiFilterModelConfig\n*L\n51#1:94,2\n*E\n"})
/* loaded from: classes10.dex */
public final class t30 extends y1d {
    @JvmField
    public static final String l;
    @JvmField
    public static final String m;
    public static final String[] n = {"libColorTrans.so", "libColorTransJni.so", "libancbase_segbase.so", "libAncSegBaseSdk.so", "libSegBaseSdkJni.so"};
    public final Context j;
    public final boolean k = true;

    static {
        StringBuilder sb = new StringBuilder("segment");
        String str = File.separator;
        l = vdo.a(sb, str, "cache");
        m = if3.a("segment", str, "lib");
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t30(Context context) {
        super("AiFilterSource");
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = context;
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final String d() {
        String g = r8j.g(this.j, "pref_component", "ai_filter_component_current_component_dir", f().f());
        Intrinsics.checkNotNullExpressionValue(g, "getStringPref(...)");
        return g;
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final int e() {
        return zn4.c(this.j, "ai_filter_component_version", 0);
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final boolean k() {
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final boolean m() {
        String d = d();
        for (String str : n) {
            if (!y1d.b(d, str)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final boolean n() {
        boolean z;
        tt7 tt7 = new tt7(d());
        tt7[] u = tt7.u();
        boolean z2 = true;
        if (u != null) {
            if (u.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                z2 = false;
            }
        }
        if (z2) {
            return false;
        }
        ConfigChecker configChecker = ConfigChecker.f14091a;
        tt7 h = h();
        configChecker.getClass();
        return ConfigChecker.a(h, tt7);
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final void p(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        r8j.l(this.j, "pref_component", "ai_filter_component_current_component_dir", str);
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final void q(int i) {
        zn4.f(this.j, "ai_filter_component_version", i);
    }
}
