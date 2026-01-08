package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.abn;
import com.oplus.aiunit.vision.nt5;
import com.oplus.gallery.addon.osense.LongBgTaskQuotaManager;
import com.oplus.gallery.framework.abilities.download.ProcessResultCode;
import com.oplus.gallery.framework.mapability.network.MapConfigVO;
import java.io.File;
import java.io.FileFilter;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.MatchResult;
import kotlin.text.Regex;

/* compiled from: MapConfigLoadingTemplate.kt */
/* loaded from: classes9.dex */
public final class v6c extends rn {
    public final Context c;
    public final MapConfigVO d;
    public final f7c e;
    public final String f = "MapConfigLoadingTemplate";
    public final String g;
    public final Lazy h;
    public final Lazy i;

    /* compiled from: MapConfigLoadingTemplate.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        public static abn a(String str) {
            Intrinsics.checkNotNullParameter(str, "fileName");
            MatchResult find$default = Regex.find$default(new Regex("^mapconfig_(\\S+)_\\[(\\S+)\\].json"), str, 0, 2, null);
            if (find$default == null || find$default.getGroupValues().size() < 3) {
                return null;
            }
            abn b = abn.a.b(find$default.getGroupValues().get(2));
            kg8.b("MapConfigLoadingTemplate", 3, "getVersionFromFileName matchResults " + find$default + " fileName " + str + ", version " + b);
            return b;
        }
    }

    /* compiled from: MapConfigLoadingTemplate.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<nt5> {
        final /* synthetic */ v6c this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(v6c v6c) {
            super(0);
            this.this$0 = v6c;
        }

        /* access modifiers changed from: private */
        public static final void invoke$lambda$0(v6c v6c, long j, long j2, boolean z) {
            int i;
            Intrinsics.checkNotNullParameter(v6c, "this$0");
            if (j2 > 0) {
                i = (int) ((j * ((long) 100)) / j2);
            } else {
                i = 0;
            }
            v6c.getClass();
            v6c.g(new tn(i));
        }

        /* access modifiers changed from: private */
        public static final void invoke$lambda$1(v6c v6c, c5i c5i) {
            Intrinsics.checkNotNullParameter(v6c, "this$0");
            Intrinsics.checkNotNullParameter(c5i, "result");
            if (c5i.b) {
                v6c.getClass();
                v6c.g(new z6c(v6c));
                return;
            }
            v6c.getClass();
            v6c.g(new y6c(v6c, c5i));
        }

        @Override // kotlin.jvm.functions.Function0
        public final nt5 invoke() {
            v6c v6c = this.this$0;
            Context context = v6c.c;
            nt5.a aVar = new nt5.a(this.this$0.i(), v6c.g, v6c.d.getMapConfigUrl());
            v6c v6c2 = this.this$0;
            return new nt5(context, aVar, true, new w6c(v6c2), new x6c(v6c2), v6c2.h());
        }
    }

    /* compiled from: MapConfigLoadingTemplate.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<pt5> {
        final /* synthetic */ v6c this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(v6c v6c) {
            super(0);
            this.this$0 = v6c;
        }

        @Override // kotlin.jvm.functions.Function0
        public final pt5 invoke() {
            return new pt5(this.this$0.i(), this.this$0.d.getMapConfigMd5(), this.this$0.h());
        }
    }

    public v6c(Context context, MapConfigVO mapConfigVO, f7c f7c) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mapConfigVO, "remoteMapConfigVO");
        Intrinsics.checkNotNullParameter(f7c, "mapFileEvn");
        this.c = context;
        this.d = mapConfigVO;
        this.e = f7c;
        String mapConfigId = mapConfigVO.getMapConfigId();
        this.g = mapConfigId == null ? "" : mapConfigId;
        this.h = LazyKt.lazy(new b(this));
        this.i = LazyKt.lazy(new c(this));
    }

    @Override // com.oplus.aiunit.vision.rn
    public final String b() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.rn
    public final String c() {
        throw null;
    }

    @Override // com.oplus.aiunit.vision.rn
    public final c5i d() {
        c5i c5i;
        boolean z;
        kg8.b("MapConfigLoadingTemplate", 3, "load START");
        g(un.INSTANCE);
        tt7 tt7 = this.e.f4021a;
        StringBuilder sb = new StringBuilder("^mapconfig_");
        MapConfigVO mapConfigVO = this.d;
        sb.append(mapConfigVO.getMapConfigId());
        sb.append("_\\[(\\S+)\\].json");
        Regex regex = new Regex(sb.toString());
        String version = mapConfigVO.getVersion();
        if (version == null) {
            version = "";
        }
        tt7[] v = tt7.v(new FileFilter(abn.a.a(version)) { // from class: com.oplus.aiunit.vision.t6c
            public final /* synthetic */ abn b;

            {
                this.b = r2;
            }

            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                boolean z2;
                Regex regex2 = Regex.this;
                Intrinsics.checkNotNullParameter(regex2, "$filterRegex");
                abn abn = this.b;
                Intrinsics.checkNotNullParameter(abn, "$versionFromVO");
                String name = file.getName();
                Intrinsics.checkNotNull(name);
                MatchResult find$default = Regex.find$default(regex2, name, 0, 2, null);
                if (find$default != null && find$default.getGroupValues().size() >= 2) {
                    String str = find$default.getGroupValues().get(1);
                    abn b2 = abn.a.b(str);
                    StringBuilder a2 = xdo.a("checkNeedUpdate fileName ", name, ", versionString ", str, ", versionFromVO: ");
                    a2.append(abn);
                    kg8.b("MapConfigLoadingTemplate", 3, a2.toString());
                    if (b2.compareTo(abn) >= 0) {
                        z2 = true;
                        if (z2 || !file.isFile() || !file.exists()) {
                            return false;
                        }
                        return true;
                    }
                }
                z2 = false;
                return z2 ? false : false;
            }
        });
        boolean z2 = true;
        if (v != null) {
            if (v.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                z2 = false;
            }
        }
        StringBuilder a2 = ddo.a("checkNeedUpdate result ", z2, ", fileList ");
        Intrinsics.checkNotNull(v);
        a2.append(ArraysKt.toList(v));
        a2.append(", vo: ");
        a2.append(mapConfigVO);
        kg8.b("MapConfigLoadingTemplate", 3, a2.toString());
        if (!z2) {
            return new c5i(ProcessResultCode.NO_NEED_PROCESS);
        }
        Object obj = LongBgTaskQuotaManager.f13303a;
        StringBuilder sb2 = new StringBuilder();
        String str = this.f;
        String a3 = vdo.a(sb2, str, ".load");
        Context context = this.c;
        LongBgTaskQuotaManager.a(context, a3);
        kg8.b(str, 3, "load, businessName=" + h());
        try {
            Result.Companion companion = Result.Companion;
            c5i = Result.m99constructorimpl(j());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            c5i = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(c5i);
        if (r2 != null) {
            v83.f("load, failed! error=", r2, str, 3, null);
        }
        c5i c5i2 = new c5i(ProcessResultCode.FAIL);
        if (Result.m105isFailureimpl(c5i)) {
            c5i = c5i2;
        }
        c5i c5i3 = (c5i) c5i;
        kg8.b(str, 3, "load, result=" + c5i3);
        Object obj2 = LongBgTaskQuotaManager.f13303a;
        LongBgTaskQuotaManager.d(context, str + ".load");
        kg8.b("MapConfigLoadingTemplate", 3, "load END");
        return c5i3;
    }

    public final String h() {
        return "mapConfig" + this.g;
    }

    public final tt7 i() {
        String str;
        MapConfigVO mapConfigVO = this.d;
        String version = mapConfigVO.getVersion();
        if (version != null) {
            abn a2 = abn.a.a(version);
            str = "[" + a2.f1856a + "_" + a2.b + "]";
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        } else {
            str = null;
        }
        tt7 tt7 = new tt7(this.e.f4021a, "mapconfig_" + mapConfigVO.getMapConfigId() + '_' + str + ".json");
        StringBuilder sb = new StringBuilder("getDownloadFile path ");
        sb.append(tt7.g());
        kg8.b("MapConfigLoadingTemplate", 3, sb.toString());
        return tt7;
    }

    public final c5i j() {
        c5i b2 = new w4i(CollectionsKt.arrayListOf((nt5) this.h.getValue(), (pt5) this.i.getValue()), h()).b();
        if (b2.b) {
            g(vn.INSTANCE);
        } else {
            Intrinsics.checkNotNullParameter(b2, "result");
            e(b2);
        }
        this.f9541a = false;
        return b2;
    }
}
