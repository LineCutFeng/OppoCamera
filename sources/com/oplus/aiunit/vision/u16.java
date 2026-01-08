package com.oplus.aiunit.vision;

import android.content.Context;
import com.google.gson.reflect.TypeToken;
import com.oplus.backup.sdk.component.plugin.AbstractPlugin;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONObject;

/* compiled from: EditInfoBRComponent.kt */
@SourceDebugExtension({"SMAP\nEditInfoBRComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditInfoBRComponent.kt\ncom/oplus/gallery/phoneclonepage/br/EditInfoBRComponent\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,247:1\n29#2:248\n81#3:249\n766#4:250\n857#4:251\n858#4:253\n766#4:254\n857#4,2:255\n766#4:257\n857#4,2:258\n1549#4:260\n1620#4,3:261\n1360#4:264\n1446#4,5:265\n1603#4,9:270\n1855#4:279\n1856#4:281\n1612#4:282\n1360#4:283\n1446#4,5:284\n1603#4,9:289\n1855#4:298\n1856#4:300\n1612#4:301\n1#5:252\n1#5:280\n1#5:299\n*S KotlinDebug\n*F\n+ 1 EditInfoBRComponent.kt\ncom/oplus/gallery/phoneclonepage/br/EditInfoBRComponent\n*L\n87#1:248\n87#1:249\n88#1:250\n88#1:251\n88#1:253\n125#1:254\n125#1:255,2\n202#1:257\n202#1:258,2\n204#1:260\n204#1:261,3\n214#1:264\n214#1:265,5\n216#1:270,9\n216#1:279\n216#1:281\n216#1:282\n226#1:283\n226#1:284,5\n227#1:289,9\n227#1:298\n227#1:300\n227#1:301\n216#1:280\n227#1:299\n*E\n"})
/* loaded from: classes9.dex */
public final class u16 extends gn1 {
    public ArrayList b;
    public ArrayList c;
    public boolean d;
    public final a e = new a(this);

    /* compiled from: EditInfoBRComponent.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        final /* synthetic */ u16 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(u16 u16) {
            super(0);
            this.this$0 = u16;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(this.this$0.d);
        }
    }

    /* compiled from: EditInfoBRComponent.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ List<lse> $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<lse> list) {
            super(0);
            this.$it = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return dic.a(this.$it, new StringBuilder("getDataListForBackup, db valid data List = "));
        }
    }

    /* compiled from: EditInfoBRComponent.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ List<lse> $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(List<lse> list) {
            super(0);
            this.$it = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("getDataListForBackup, file valid data list = ");
            List<lse> list = this.$it;
            sb.append(list != null ? Integer.valueOf(list.size()) : null);
            return sb.toString();
        }
    }

    public static boolean e(AbstractPlugin abstractPlugin, String str) {
        Intrinsics.checkNotNullParameter(str, "rootPath");
        bj1 bj1 = (bj1) x16.j(abstractPlugin, str + "/GallerySysData/Edit/config.txt", new TypeToken<bj1>() { // from class: com.oplus.gallery.phoneclonepage.br.EditInfoBRComponent$checkConfigIfCanRestore$backupComponentVersion$1
        });
        if (bj1 != null) {
            int a2 = bj1.a();
            kg8.i("EditInfoBRComponent", new v16(a2), 2);
            if (a2 <= 1) {
                return true;
            }
            return false;
        }
        kg8.o("EditInfoBRComponent", "checkConfigIfCanRestore, parse config failed!", null);
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x009e  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x009f  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00a5 A[Catch: all -> 0x00b5, TryCatch #3 {all -> 0x01bf, blocks: (B:3:0x0022, B:5:0x002b, B:7:0x0031, B:9:0x003e, B:12:0x0044, B:14:0x004c, B:42:0x00b1, B:44:0x00bf, B:46:0x00cd, B:49:0x00f4, B:57:0x0101, B:60:0x0109, B:61:0x0110, B:62:0x0117, B:64:0x012d, B:73:0x0165, B:74:0x0169, B:75:0x0170, B:76:0x0179, B:77:0x0192, B:16:0x0050, B:17:0x005d, B:19:0x0063, B:21:0x0077, B:24:0x0086, B:26:0x008c, B:31:0x009a, B:38:0x00a5, B:40:0x00ac), top: B:86:0x0022 }] */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x01d0  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x01de A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x00a8 A[SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.i4a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String a(android.content.Context r25, com.oplus.backup.sdk.component.plugin.AbstractPlugin r26, java.lang.String r27) {
        /*
        // Method dump skipped, instructions count: 479
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.u16.a(android.content.Context, com.oplus.backup.sdk.component.plugin.AbstractPlugin, java.lang.String):java.lang.String");
    }

    @Override // com.oplus.aiunit.vision.i4a
    public final String b(Context context, AbstractPlugin abstractPlugin, String str) {
        Object obj;
        Integer num;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "rootPath");
        Intrinsics.checkNotNullParameter(abstractPlugin, "plugin");
        e01.i().R(false);
        try {
            Result.Companion companion = Result.Companion;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (!e(abstractPlugin, str)) {
            kg8.A("EditInfoBRComponent", "restore, checkConfigIfCanRestore backup data version larger than current, skip");
        } else {
            List g = g(abstractPlugin, str);
            if (g == null) {
                StringBuilder sb = new StringBuilder("restoreDatabase, restoreDataList = ");
                ArrayList arrayList = this.c;
                if (arrayList != null) {
                    num = Integer.valueOf(arrayList.size());
                } else {
                    num = null;
                }
                sb.append(num);
                kg8.e("EditInfoBRComponent", sb.toString(), null);
            } else {
                d5i a2 = new mzi(context, str, abstractPlugin, g, this.e, this.f4660a).a();
                int i = a2.f3120a;
                int i2 = a2.b;
                if (i == 1) {
                    v8n v8n = v8n.f11143a;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("track_restore_file_count", i2);
                    String jSONObject2 = jSONObject.toString();
                    Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
                    v8n.C(1, "EditInfoTrackHelper", jSONObject2, true);
                } else if (i == 2) {
                    v8n.f11143a.C(1, "EditInfoTrackHelper", "canceled progress", false);
                } else if (i != 4) {
                    v8n.f11143a.C(1, "EditInfoTrackHelper", "cause is fail", false);
                } else {
                    v8n.f11143a.C(1, "EditInfoTrackHelper", "no pending data", false);
                }
                obj = Result.m99constructorimpl(Unit.INSTANCE);
                Throwable r0 = Result.m102exceptionOrNullimpl(obj);
                if (r0 != null) {
                    v8n.f11143a.C(1, "EditInfoTrackHelper", "cause is fail", false);
                    v83.f("restore, failed! error= ", r0, "EditInfoBRComponent", 3, null);
                }
            }
        }
        e01.i().R(true);
        return "success";
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0067, code lost:
        if ((!r4.isEmpty()) != false) goto L_0x006b;
     */
    @Override // com.oplus.aiunit.vision.gn1, com.oplus.aiunit.vision.i4a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.aj1 c(com.oplus.backup.sdk.component.plugin.AbstractPlugin r5, java.lang.String r6) {
        /*
            r4 = this;
            java.lang.String r0 = "rootPath"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "plugin"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.util.List r4 = r4.g(r5, r6)
            r5 = 1
            r6 = 0
            if (r4 == 0) goto L_0x006a
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r4 = r4.iterator()
        L_0x001d:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L_0x0043
            java.lang.Object r1 = r4.next()
            com.oplus.aiunit.vision.lse r1 = (com.oplus.aiunit.vision.lse) r1
            java.lang.String r2 = r1.c()
            java.lang.String r3 = r1.a()
            java.lang.String r1 = r1.e()
            java.lang.String[] r1 = new java.lang.String[]{r2, r3, r1}
            java.util.List r1 = kotlin.collections.CollectionsKt.listOfNotNull(r1)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            kotlin.collections.CollectionsKt.a(r0, r1)
            goto L_0x001d
        L_0x0043:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r0 = r0.iterator()
        L_0x004c:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0062
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            com.oplus.aiunit.vision.tt7 r1 = com.oplus.aiunit.vision.x16.n(r1)
            if (r1 == 0) goto L_0x004c
            r4.add(r1)
            goto L_0x004c
        L_0x0062:
            boolean r0 = r4.isEmpty()
            r0 = r0 ^ r5
            if (r0 == 0) goto L_0x006a
            goto L_0x006b
        L_0x006a:
            r4 = r6
        L_0x006b:
            if (r4 == 0) goto L_0x0071
            int r5 = r4.size()
        L_0x0071:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "getRecoveryInfo, fileList.size = "
            r0.<init>(r1)
            if (r4 == 0) goto L_0x0082
            int r4 = r4.size()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r4)
        L_0x0082:
            r0.append(r6)
            java.lang.String r4 = ", count = "
            r0.append(r4)
            r0.append(r5)
            java.lang.String r4 = r0.toString()
            java.lang.String r6 = "EditInfoBRComponent"
            r0 = 3
            com.oplus.aiunit.vision.kg8.b(r6, r0, r4)
            com.oplus.aiunit.vision.aj1 r4 = new com.oplus.aiunit.vision.aj1
            r0 = 0
            r4.<init>(r0, r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.u16.c(com.oplus.backup.sdk.component.plugin.AbstractPlugin, java.lang.String):com.oplus.aiunit.vision.aj1");
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0062  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0089  */
    @Override // com.oplus.aiunit.vision.gn1, com.oplus.aiunit.vision.i4a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.aj1 d() {
        /*
            r6 = this;
            java.util.List r6 = r6.f()
            r0 = 0
            if (r6 == 0) goto L_0x005d
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r6 = r6.iterator()
        L_0x0012:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L_0x0038
            java.lang.Object r2 = r6.next()
            com.oplus.aiunit.vision.lse r2 = (com.oplus.aiunit.vision.lse) r2
            java.lang.String r3 = r2.c()
            java.lang.String r4 = r2.a()
            java.lang.String r2 = r2.e()
            java.lang.String[] r2 = new java.lang.String[]{r3, r4, r2}
            java.util.List r2 = kotlin.collections.CollectionsKt.listOfNotNull(r2)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            kotlin.collections.CollectionsKt.a(r1, r2)
            goto L_0x0012
        L_0x0038:
            java.util.Set r6 = kotlin.collections.CollectionsKt.toSet(r1)
            if (r6 == 0) goto L_0x005d
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r6 = r6.iterator()
        L_0x0047:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L_0x005e
            java.lang.Object r2 = r6.next()
            java.lang.String r2 = (java.lang.String) r2
            com.oplus.aiunit.vision.tt7 r2 = com.oplus.aiunit.vision.x16.n(r2)
            if (r2 == 0) goto L_0x0047
            r1.add(r2)
            goto L_0x0047
        L_0x005d:
            r1 = r0
        L_0x005e:
            r2 = 0
            if (r1 == 0) goto L_0x0078
            java.util.Iterator r6 = r1.iterator()
        L_0x0066:
            boolean r4 = r6.hasNext()
            if (r4 == 0) goto L_0x0078
            java.lang.Object r4 = r6.next()
            com.oplus.aiunit.vision.tt7 r4 = (com.oplus.aiunit.vision.tt7) r4
            long r4 = r4.t()
            long r2 = r2 + r4
            goto L_0x0066
        L_0x0078:
            if (r1 == 0) goto L_0x007f
            int r6 = r1.size()
            goto L_0x0080
        L_0x007f:
            r6 = 1
        L_0x0080:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "getBackupInfo, fileList.size = "
            r4.<init>(r5)
            if (r1 == 0) goto L_0x0091
            int r0 = r1.size()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L_0x0091:
            r4.append(r0)
            java.lang.String r0 = ", count = "
            r4.append(r0)
            r4.append(r6)
            java.lang.String r0 = r4.toString()
            java.lang.String r1 = "EditInfoBRComponent"
            r4 = 3
            com.oplus.aiunit.vision.kg8.b(r1, r4, r0)
            com.oplus.aiunit.vision.aj1 r0 = new com.oplus.aiunit.vision.aj1
            r0.<init>(r2, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.u16.d():com.oplus.aiunit.vision.aj1");
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable, java.util.List<com.oplus.aiunit.vision.lse>] */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x009f, code lost:
        if (com.oplus.aiunit.vision.tt7.a(r7.e()) == false) goto L_0x00a2;
     */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00a5 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0046 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<com.oplus.aiunit.vision.lse> f() {
        /*
            r10 = this;
            java.util.ArrayList r0 = r10.b
            if (r0 == 0) goto L_0x000a
            java.util.List r0 = kotlin.collections.CollectionsKt.toList(r0)
            if (r0 != 0) goto L_0x00c8
        L_0x000a:
            com.oplus.aiunit.vision.wse r0 = com.oplus.aiunit.vision.wse.f11839a
            r0.getClass()
            java.lang.String r0 = " SELECT  edit_info._data, \nedit_info._original_data,\nedit_info.content_edit_data,\nedit_info.invalid,\nedit_info.origin_res_dir\n FROM  edit_info \n INNER JOIN  local_media  ON  \nedit_info._data  =  local_media._data\n WHERE  local_media.is_trashed  =  0\n AND  edit_info.invalid  =  0"
            android.database.Cursor r0 = com.oplus.aiunit.vision.wse.k(r0)
            r1 = 0
            if (r0 == 0) goto L_0x002c
            java.io.Closeable r0 = (java.io.Closeable) r0
            r2 = r0
            android.database.Cursor r2 = (android.database.Cursor) r2     // Catch: all -> 0x0025
            java.util.ArrayList r2 = com.oplus.aiunit.vision.wse.c(r2)     // Catch: all -> 0x0025
            kotlin.io.CloseableKt.closeFinally(r0, r1)
            goto L_0x0030
        L_0x0025:
            r10 = move-exception
            throw r10     // Catch: all -> 0x0027
        L_0x0027:
            r1 = move-exception
            kotlin.io.CloseableKt.closeFinally(r0, r10)
            throw r1
        L_0x002c:
            java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()
        L_0x0030:
            com.oplus.aiunit.vision.u16$b r0 = new com.oplus.aiunit.vision.u16$b
            r0.<init>(r2)
            java.lang.String r3 = "EditInfoBRComponent"
            r4 = 2
            com.oplus.aiunit.vision.kg8.i(r3, r0, r4)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r2 = r2.iterator()
        L_0x0046:
            boolean r5 = r2.hasNext()
            r6 = 1
            if (r5 == 0) goto L_0x00a9
            java.lang.Object r5 = r2.next()
            r7 = r5
            com.oplus.aiunit.vision.lse r7 = (com.oplus.aiunit.vision.lse) r7
            java.lang.String r8 = r7.f6900a
            boolean r8 = com.oplus.aiunit.vision.tt7.a(r8)
            r9 = 0
            if (r8 == 0) goto L_0x00a2
            java.lang.String r8 = r7.c()
            boolean r8 = com.oplus.aiunit.vision.tt7.a(r8)
            if (r8 == 0) goto L_0x00a2
            java.lang.String r8 = r7.a()
            if (r8 == 0) goto L_0x0076
            int r8 = r8.length()
            if (r8 != 0) goto L_0x0074
            goto L_0x0076
        L_0x0074:
            r8 = r9
            goto L_0x0077
        L_0x0076:
            r8 = r6
        L_0x0077:
            r8 = r8 ^ r6
            if (r8 == 0) goto L_0x0084
            java.lang.String r8 = r7.a()
            boolean r8 = com.oplus.aiunit.vision.tt7.a(r8)
            if (r8 == 0) goto L_0x00a2
        L_0x0084:
            java.lang.String r8 = r7.e()
            if (r8 == 0) goto L_0x0093
            int r8 = r8.length()
            if (r8 != 0) goto L_0x0091
            goto L_0x0093
        L_0x0091:
            r8 = r9
            goto L_0x0094
        L_0x0093:
            r8 = r6
        L_0x0094:
            r8 = r8 ^ r6
            if (r8 == 0) goto L_0x00a3
            java.lang.String r7 = r7.e()
            boolean r7 = com.oplus.aiunit.vision.tt7.a(r7)
            if (r7 == 0) goto L_0x00a2
            goto L_0x00a3
        L_0x00a2:
            r6 = r9
        L_0x00a3:
            if (r6 == 0) goto L_0x0046
            r0.add(r5)
            goto L_0x0046
        L_0x00a9:
            boolean r2 = r0.isEmpty()
            r2 = r2 ^ r6
            if (r2 == 0) goto L_0x00b1
            goto L_0x00b2
        L_0x00b1:
            r0 = r1
        L_0x00b2:
            if (r0 == 0) goto L_0x00b7
            r10.b = r0
            goto L_0x00b8
        L_0x00b7:
            r0 = r1
        L_0x00b8:
            com.oplus.aiunit.vision.u16$c r10 = new com.oplus.aiunit.vision.u16$c
            r10.<init>(r0)
            com.oplus.aiunit.vision.kg8.i(r3, r10, r4)
            if (r0 == 0) goto L_0x00c7
            java.util.List r0 = kotlin.collections.CollectionsKt.toList(r0)
            goto L_0x00c8
        L_0x00c7:
            r0 = r1
        L_0x00c8:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.u16.f():java.util.List");
    }

    public final List g(AbstractPlugin abstractPlugin, String str) {
        List list;
        ArrayList arrayList;
        Integer num;
        lse lse;
        if (!e(abstractPlugin, str)) {
            kg8.A("EditInfoBRComponent", "getDataListForRestore, checkConfigIfCanRestore failed!");
            return null;
        }
        ArrayList arrayList2 = this.c;
        if (arrayList2 != null) {
            list = CollectionsKt.toList(arrayList2);
        } else {
            list = null;
        }
        if (t65.b(list)) {
            ArrayList arrayList3 = new ArrayList();
            Intrinsics.checkNotNullParameter(str, "rootPath");
            List list2 = (List) x16.j(abstractPlugin, eq.a(str, "/GallerySysData/Edit/edit_info_db.txt"), new TypeToken<List<? extends w16>>() { // from class: com.oplus.gallery.phoneclonepage.br.EditInfoBRComponent$getDataListForRestore$1
            });
            if (list2 != null) {
                arrayList3.addAll(list2);
            }
            if (bq4.e("feature_is_support_live_photo_slow_motion", false, 6)) {
                Intrinsics.checkNotNullParameter(str, "rootPath");
                List list3 = (List) x16.j(abstractPlugin, str.concat("/GallerySysData/Edit/edit_info_slow_motion_db.txt"), new TypeToken<List<? extends w16>>() { // from class: com.oplus.gallery.phoneclonepage.br.EditInfoBRComponent$getDataListForRestore$3
                });
                if (list3 != null) {
                    arrayList3.addAll(list3);
                }
            }
            kg8.e("EditInfoBRComponent", "getDataListForRestore, jsonDataList = " + arrayList3.size(), null);
            ArrayList<w16> arrayList4 = new ArrayList();
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (tt7.a(((w16) next).b())) {
                    arrayList4.add(next);
                }
            }
            if (!(!arrayList4.isEmpty())) {
                arrayList4 = null;
            }
            if (arrayList4 != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
                for (w16 w16 : arrayList4) {
                    Intrinsics.checkNotNullParameter(w16, "<this>");
                    Integer c2 = w16.c();
                    if (c2 != null) {
                        lse = new lse(c2.intValue(), w16.b(), w16.e(), w16.a(), w16.d());
                    } else {
                        lse = new lse(w16.b(), w16.e(), w16.a(), w16.d(), 8);
                    }
                    arrayList.add(lse);
                }
                this.c = arrayList;
            } else {
                arrayList = null;
            }
            StringBuilder sb = new StringBuilder("getDataListForRestore, restoreDataList = ");
            if (arrayList != null) {
                num = Integer.valueOf(arrayList.size());
            } else {
                num = null;
            }
            yn.c(sb, num, "EditInfoBRComponent", null);
            if (arrayList != null) {
                CollectionsKt.toList(arrayList);
            }
        }
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.i4a
    public final void onCancel() {
        this.d = true;
    }
}
