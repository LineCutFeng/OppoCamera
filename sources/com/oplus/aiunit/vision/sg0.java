package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.i4a;
import com.oplus.aiunit.vision.nz1;
import com.oplus.aiunit.vision.pdb;
import com.oplus.aiunit.vision.x2b;
import com.oplus.backup.sdk.component.plugin.AbstractPlugin;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.json.JSONException;

/* compiled from: AlbumHideOnTimeLinePageBRComponent.kt */
@SourceDebugExtension({"SMAP\nAlbumHideOnTimeLinePageBRComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumHideOnTimeLinePageBRComponent.kt\ncom/oplus/gallery/phoneclonepage/br/AlbumHideOnTimeLinePageBRComponent\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,230:1\n1855#2,2:231\n*S KotlinDebug\n*F\n+ 1 AlbumHideOnTimeLinePageBRComponent.kt\ncom/oplus/gallery/phoneclonepage/br/AlbumHideOnTimeLinePageBRComponent\n*L\n156#1:231,2\n*E\n"})
/* loaded from: classes9.dex */
public final class sg0 implements i4a {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f9912a = {"album_id", "relative_path"};

    /* compiled from: AlbumHideOnTimeLinePageBRComponent.kt */
    /* loaded from: classes9.dex */
    public static final class a extends pdb.a {
        @SerializedName("album_id")

        /* renamed from: a  reason: collision with root package name */
        private final int f9913a;
        @SerializedName("relative_path")
        private final String b;

        public a(int i, String str) {
            Intrinsics.checkNotNullParameter(str, "relativePath");
            this.f9913a = i;
            this.b = str;
        }

        public final int a() {
            return this.f9913a;
        }

        public final String b() {
            return this.b;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f9913a == aVar.f9913a && Intrinsics.areEqual(this.b, aVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode() + (Integer.hashCode(this.f9913a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("AlbumHideOnTimeLinePageItem(albumId=");
            sb.append(this.f9913a);
            sb.append(", relativePath=");
            return q15.a(sb, this.b, ')');
        }
    }

    /* compiled from: AlbumHideOnTimeLinePageBRComponent.kt */
    /* loaded from: classes9.dex */
    public static final class b {
        @SerializedName("AlbumHideOnTimeLinePageTable")

        /* renamed from: a  reason: collision with root package name */
        private List<a> f9914a;

        public final List<a> a() {
            return this.f9914a;
        }

        public final void b(ArrayList arrayList) {
            this.f9914a = arrayList;
        }
    }

    public static void e(List list) {
        Object obj;
        if (list.isEmpty()) {
            kg8.b("AlbumHideOnTimeLinePageBRComponent", 3, "albumHideOnTimeLinePageItems is empty.");
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            x2b.a aVar = new x2b.a();
            aVar.f6623a = 0;
            aVar.b = 49;
            aVar.e.put("no-notify", "1");
            aVar.f = new rg0((a) it.next(), 0);
            x2b x2b = new x2b(aVar);
            Intrinsics.checkNotNull(x2b);
            arrayList.add(x2b);
        }
        try {
            Result.Companion companion = Result.Companion;
            nz1.a aVar2 = new nz1.a();
            aVar2.f6623a = 0;
            aVar2.b(arrayList);
            obj = Result.m99constructorimpl(new nz1(aVar2).a());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r9 = Result.m102exceptionOrNullimpl(obj);
        if (r9 != null) {
            kg8.l("AlbumHideOnTimeLinePageBRComponent", 3, "insertToTable, error:", r9);
        }
    }

    public static String f(b bVar) {
        try {
            ArrayList arrayList = new ArrayList();
            List<a> a2 = bVar.a();
            if (a2 != null) {
                arrayList.addAll(a2);
            }
            if (arrayList.size() > 0) {
                arrayList.subList(0, RangesKt.coerceAtMost(arrayList.size(), 100));
            }
            String h = ydb.h(arrayList);
            Intrinsics.checkNotNullExpressionValue(h, "toJson(...)");
            return h;
        } catch (JSONException e) {
            kg8.l("AlbumHideOnTimeLinePageBRComponent", 3, "trackAlbumHideData, error: ", e);
            return String.valueOf(e.getMessage());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x00f6 A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00fa A[ORIG_RETURN, RETURN] */
    @Override // com.oplus.aiunit.vision.i4a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String a(android.content.Context r13, com.oplus.backup.sdk.component.plugin.AbstractPlugin r14, java.lang.String r15) {
        /*
        // Method dump skipped, instructions count: 253
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.sg0.a(android.content.Context, com.oplus.backup.sdk.component.plugin.AbstractPlugin, java.lang.String):java.lang.String");
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0080 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.i4a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String b(android.content.Context r2, com.oplus.backup.sdk.component.plugin.AbstractPlugin r3, java.lang.String r4) {
        /*
            r1 = this;
            java.lang.String r1 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r1)
            java.lang.String r1 = "rootPath"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            java.lang.String r1 = "plugin"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r4)
            java.lang.String r2 = com.oplus.aiunit.vision.tt7.c
            r1.append(r2)
            java.lang.String r2 = "/Gallery/Albums/AlbumHideOnTimeLinePageTable.json"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.io.FileDescriptor r1 = r3.getFileDescriptor(r1)
            java.lang.String r1 = com.oplus.aiunit.vision.ehc.j(r1)
            if (r1 == 0) goto L_0x0084
            java.lang.String r2 = "AlbumHideOnTimeLinePageBRComponent"
            r3 = 1
            kotlin.Result$Companion r4 = kotlin.Result.Companion     // Catch: all -> 0x005d
            java.lang.Class<com.oplus.aiunit.vision.sg0$b> r4 = com.oplus.aiunit.vision.sg0.b.class
            java.lang.Object r1 = com.oplus.aiunit.vision.ydb.c(r1, r4)     // Catch: all -> 0x005d
            com.oplus.aiunit.vision.sg0$b r1 = (com.oplus.aiunit.vision.sg0.b) r1     // Catch: all -> 0x005d
            if (r1 != 0) goto L_0x0041
            goto L_0x007e
        L_0x0041:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: all -> 0x005d
            java.util.List r4 = r1.a()     // Catch: all -> 0x005d
            if (r4 == 0) goto L_0x004d
            e(r4)     // Catch: all -> 0x005d
        L_0x004d:
            com.oplus.aiunit.vision.v8n r4 = com.oplus.aiunit.vision.v8n.f11143a     // Catch: all -> 0x005d
            java.lang.String r1 = f(r1)     // Catch: all -> 0x005d
            r4.C(r3, r2, r1, r3)     // Catch: all -> 0x005d
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: all -> 0x005d
            java.lang.Object r1 = kotlin.Result.m99constructorimpl(r1)     // Catch: all -> 0x005d
            goto L_0x0068
        L_0x005d:
            r1 = move-exception
            kotlin.Result$Companion r4 = kotlin.Result.Companion
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r1)
            java.lang.Object r1 = kotlin.Result.m99constructorimpl(r1)
        L_0x0068:
            java.lang.Throwable r1 = kotlin.Result.m102exceptionOrNullimpl(r1)
            if (r1 == 0) goto L_0x007e
            r4 = 3
            java.lang.String r0 = "restoreAlbumHideOnTimeLinePageTableData, error:"
            com.oplus.aiunit.vision.kg8.l(r2, r4, r0, r1)
            com.oplus.aiunit.vision.v8n r1 = com.oplus.aiunit.vision.v8n.f11143a
            java.lang.String r4 = "cause is fail"
            r0 = 0
            r1.C(r3, r2, r4, r0)
            r3 = r0
        L_0x007e:
            if (r3 == 0) goto L_0x0084
            java.lang.String r1 = "success"
            return r1
        L_0x0084:
            java.lang.String r1 = "io_exception"
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.sg0.b(android.content.Context, com.oplus.backup.sdk.component.plugin.AbstractPlugin, java.lang.String):java.lang.String");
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
