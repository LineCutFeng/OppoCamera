package com.oplus.aiunit.vision;

import android.content.Context;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.i4a;
import com.oplus.backup.sdk.component.plugin.AbstractPlugin;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.json.JSONException;

/* compiled from: AlbumSetSortBRComponent.kt */
/* loaded from: classes9.dex */
public final class gj0 implements i4a {

    /* compiled from: AlbumSetSortBRComponent.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        @SerializedName("allAlbumSetOrder")

        /* renamed from: a  reason: collision with root package name */
        private List<hh0> f4601a;
        @SerializedName("otherAlbumSetOrder")
        private List<hh0> b;

        public final List<hh0> a() {
            return this.f4601a;
        }

        public final List<hh0> b() {
            return this.b;
        }

        public final void c(List<hh0> list) {
            this.f4601a = list;
        }

        public final void d(List<hh0> list) {
            this.b = list;
        }
    }

    public static String e(a aVar) {
        try {
            ArrayList arrayList = new ArrayList();
            List<hh0> a2 = aVar.a();
            if (a2 != null) {
                arrayList.addAll(a2);
            }
            List<hh0> b = aVar.b();
            if (b != null) {
                arrayList.addAll(b);
            }
            if (arrayList.size() > 0) {
                arrayList.subList(0, RangesKt.coerceAtMost(arrayList.size(), 100));
            }
            String h = ydb.h(arrayList);
            Intrinsics.checkNotNullExpressionValue(h, "toJson(...)");
            return h;
        } catch (JSONException e) {
            kg8.l("AlbumSetSortBRComponent", 3, "trackAlbumsData, error: ", e);
            return String.valueOf(e.getMessage());
        }
    }

    @Override // com.oplus.aiunit.vision.i4a
    public final String a(Context context, AbstractPlugin abstractPlugin, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "rootPath");
        Intrinsics.checkNotNullParameter(abstractPlugin, "plugin");
        a aVar = new a();
        hj0 hj0 = hj0.f5100a;
        aVar.c(hj0.c());
        aVar.d(hj0.d());
        boolean o = ehc.o(abstractPlugin.getFileDescriptor(str + "/Gallery/Albums/UserSort.json"), ydb.h(aVar));
        v8n.f11143a.C(0, "AlbumSetSortBRComponent", e(aVar), o);
        if (o) {
            return "success";
        }
        return "io_exception";
    }

    @Override // com.oplus.aiunit.vision.i4a
    public final String b(Context context, AbstractPlugin abstractPlugin, String str) {
        Object obj;
        a aVar;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "rootPath");
        Intrinsics.checkNotNullParameter(abstractPlugin, "plugin");
        String j = ehc.j(abstractPlugin.getFileDescriptor(str + File.separator + "/Gallery/Albums/UserSort.json"));
        if (j == null) {
            return "io_exception";
        }
        try {
            Result.Companion companion = Result.Companion;
            aVar = (a) ydb.c(j, a.class);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (aVar == null) {
            return "success";
        }
        Intrinsics.checkNotNull(aVar);
        ns2 ns2 = new ns2("AlbumSetSortBRComponent");
        List<hh0> a2 = aVar.a();
        if (a2 != null) {
            ns2.h(a2);
        }
        List<hh0> b = aVar.b();
        if (b != null) {
            ns2.i(b);
        }
        v8n.f11143a.C(1, "AlbumSetSortBRComponent", e(aVar), true);
        obj = Result.m99constructorimpl(Unit.INSTANCE);
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 == null) {
            return "success";
        }
        kg8.l("AlbumSetSortBRComponent", 3, "restoreAlbumsSortData, error:", r1);
        v8n.f11143a.C(1, "AlbumSetSortBRComponent", "cause is fail", false);
        return "success";
    }

    @Override // com.oplus.aiunit.vision.i4a
    public final aj1 c(AbstractPlugin abstractPlugin, String str) {
        return i4a.a.b(str, abstractPlugin);
    }

    @Override // com.oplus.aiunit.vision.i4a
    public final aj1 d() {
        return i4a.a.a();
    }

    @Override // com.oplus.aiunit.vision.i4a
    public final void onCancel() {
    }
}
