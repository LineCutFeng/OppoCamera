package com.oplus.aiunit.vision;

import android.app.Application;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: AiFilterModelLoader.kt */
/* loaded from: classes10.dex */
public final class v30 extends qu1 {
    public final t30 f;
    public final w30 g;
    public final int d = R$string.authorizing_request_network_ai_filter;
    public final int e = com.oplus.gallery.photoeditor.R$string.picture3d_ai_filter_mobile_dialog_title;
    public final int h = 2;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v30(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "context");
        t30 t30 = new t30(application);
        this.f = t30;
        this.g = new w30(application, t30);
    }

    @Override // com.oplus.aiunit.vision.sja
    public final Pair<Boolean, Boolean> a(boolean z) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            kg8.e("AiFilterModelLoader", "loadDynamically: emptyCall success return", null);
            return new Pair<>(Boolean.TRUE, Boolean.FALSE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                kg8.K("AiFilterModelLoader", "loadDynamically: has not loaded yet. error= " + c.getMessage(), null);
            }
            String l = l();
            if (!q(l)) {
                kg8.K("AiFilterModelLoader", "loadDynamically: currentPath is not exist, return", null);
                Boolean bool = Boolean.FALSE;
                return new Pair<>(bool, bool);
            }
            boolean z2 = false;
            try {
                for (String str : t30.n) {
                    System.load(l + tt7.c + str);
                }
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable r3 = Result.m102exceptionOrNullimpl(obj);
            if (r3 != null) {
                kg8.K("AiFilterModelLoader", "loadDynamically: error=" + r3.getMessage(), null);
                Boolean bool2 = Boolean.FALSE;
                return new Pair<>(bool2, bool2);
            }
            if (l == null || l.length() == 0) {
                z2 = true;
            }
            if (z2) {
                kg8.K("AiFilterModelLoader", "clearOldVersion: currentPath is null or empty, return", null);
            } else {
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new u30(this, l, null), 2, null);
            }
            kg8.e("AiFilterModelLoader", "loadDynamically: success", null);
            return new Pair<>(Boolean.TRUE, Boolean.FALSE);
        }
    }

    @Override // com.oplus.aiunit.vision.sja
    public final int c() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.sja
    public final int d() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.sja
    public final int i() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.qu1, com.oplus.aiunit.vision.sja
    public final boolean isReady() {
        if (m().e() < 17) {
            return false;
        }
        return super.isReady();
    }

    @Override // com.oplus.aiunit.vision.qu1
    public final String l() {
        return this.f.d();
    }

    @Override // com.oplus.aiunit.vision.qu1
    public final y1d m() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.qu1
    public final hm4 n() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.qu1
    public final String o() {
        String string = zn4.d(this.f9166a).getString("ai_filter_component_refuse_count", "");
        if (string == null) {
            return "";
        }
        return string;
    }

    @Override // com.oplus.aiunit.vision.qu1
    public final boolean q(String str) {
        boolean z;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return false;
        }
        String str2 = t30.l;
        for (String str3 : t30.n) {
            if (!new tt7(vdo.a(wdo.a(str), tt7.c, str3)).e()) {
                return false;
            }
        }
        return new tt7(vdo.a(wdo.a(str), tt7.c, "model.data")).e();
    }

    @Override // com.oplus.aiunit.vision.qu1
    public final void r(String str) {
        Intrinsics.checkNotNullParameter(str, GalleryOpenProvider.COLUMN_COUNT);
        zn4.d(this.f9166a).edit().putString("ai_filter_component_refuse_count", str).apply();
    }
}
