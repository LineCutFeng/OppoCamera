package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: StickerBRComponent.kt */
@SourceDebugExtension({"SMAP\nStickerBRComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StickerBRComponent.kt\ncom/oplus/gallery/phoneclonepage/br/StickerBRComponent\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,309:1\n13309#2,2:310\n*S KotlinDebug\n*F\n+ 1 StickerBRComponent.kt\ncom/oplus/gallery/phoneclonepage/br/StickerBRComponent\n*L\n297#1:310,2\n*E\n"})
/* loaded from: classes9.dex */
public final class m9l extends gn1 {
    public boolean b;
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();

    /* compiled from: StickerBRComponent.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[restoreStickerFile] restorePath not MakeDirectory";
        }
    }

    /* compiled from: StickerBRComponent.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[restoreStickerFile] restore file names is null";
        }
    }

    /* compiled from: StickerBRComponent.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j) {
            super(0);
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[restoreStickerFile] restore files cost time = ");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: StickerBRComponent.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[restoreStickerFile] error: " + this.$it;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0063 A[Catch: all -> 0x00f0, TryCatch #0 {all -> 0x00f0, blocks: (B:6:0x0043, B:8:0x0057, B:14:0x0063, B:15:0x006c, B:16:0x0074, B:18:0x007a, B:20:0x0084, B:21:0x008d, B:23:0x0098, B:24:0x00a1, B:26:0x00a7, B:27:0x00b0, B:28:0x00c8), top: B:48:0x0043 }] */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x006c A[Catch: all -> 0x00f0, TryCatch #0 {all -> 0x00f0, blocks: (B:6:0x0043, B:8:0x0057, B:14:0x0063, B:15:0x006c, B:16:0x0074, B:18:0x007a, B:20:0x0084, B:21:0x008d, B:23:0x0098, B:24:0x00a1, B:26:0x00a7, B:27:0x00b0, B:28:0x00c8), top: B:48:0x0043 }] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0119 A[ADDED_TO_REGION, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x011a  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x012c A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x012d  */
    @Override // com.oplus.aiunit.vision.i4a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String a(android.content.Context r18, com.oplus.backup.sdk.component.plugin.AbstractPlugin r19, java.lang.String r20) {
        /*
        // Method dump skipped, instructions count: 331
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.m9l.a(android.content.Context, com.oplus.backup.sdk.component.plugin.AbstractPlugin, java.lang.String):java.lang.String");
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x00a1  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00b3  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00b7  */
    /* JADX WARNING: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.i4a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String b(android.content.Context r10, com.oplus.backup.sdk.component.plugin.AbstractPlugin r11, java.lang.String r12) {
        /*
            r9 = this;
            java.lang.String r0 = "success"
            java.lang.String r1 = "io_exception"
            java.lang.String r2 = "StickerBRComponent"
            java.lang.String r3 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r3)
            java.lang.String r3 = "rootPath"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r3)
            java.lang.String r3 = "plugin"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r3)
            r3 = 0
            r9.b = r3
            java.util.ArrayList r4 = r9.d
            r4.clear()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r12)
            java.lang.String r6 = com.oplus.aiunit.vision.tt7.c
            java.lang.String r7 = "/GallerySysData/db/sticker.json"
            java.lang.String r5 = com.oplus.aiunit.vision.vdo.a(r5, r6, r7)
            java.lang.String r7 = "/GallerySysData/sticker/"
            java.lang.String r12 = com.oplus.aiunit.vision.fq.a(r12, r6, r7)
            r6 = 3
            r7 = 1
            kotlin.Result$Companion r8 = kotlin.Result.Companion     // Catch: all -> 0x008f
            java.io.FileDescriptor r5 = r11.getFileDescriptor(r5)     // Catch: all -> 0x008f
            java.lang.String r5 = com.oplus.aiunit.vision.ehc.j(r5)     // Catch: all -> 0x008f
            if (r5 != 0) goto L_0x0045
            return r1
        L_0x0045:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)     // Catch: all -> 0x008f
            com.oplus.gallery.business_lib.api.IStickerDM r8 = com.oplus.aiunit.vision.e01.m()     // Catch: all -> 0x008f
            boolean r5 = r8.e(r5)     // Catch: all -> 0x008f
            if (r5 != 0) goto L_0x005b
            java.lang.String r9 = "[restore], restoreResult"
            com.oplus.aiunit.vision.kg8.G(r6, r2, r9)     // Catch: all -> 0x008d
            java.lang.String r9 = "string_parser_exception"
            return r9
        L_0x005b:
            com.oplus.gallery.business_lib.api.IStickerDM r8 = com.oplus.aiunit.vision.e01.m()     // Catch: all -> 0x008d
            boolean r8 = r8.a()     // Catch: all -> 0x008d
            if (r8 != 0) goto L_0x006b
            java.lang.String r9 = "[restore], is not support restore, ignore this!"
            com.oplus.aiunit.vision.kg8.G(r6, r2, r9)     // Catch: all -> 0x008d
            return r0
        L_0x006b:
            boolean r5 = r9.e(r10, r11, r12)     // Catch: all -> 0x008d
            if (r5 != 0) goto L_0x0072
            return r1
        L_0x0072:
            boolean r9 = r9.b     // Catch: all -> 0x008d
            if (r9 == 0) goto L_0x007e
            com.oplus.aiunit.vision.v8n r9 = com.oplus.aiunit.vision.v8n.f11143a     // Catch: all -> 0x008d
            java.lang.String r10 = "canceled progress"
            r9.C(r7, r2, r10, r5)     // Catch: all -> 0x008d
            return r0
        L_0x007e:
            com.oplus.gallery.business_lib.api.IStickerDM r9 = com.oplus.aiunit.vision.e01.m()     // Catch: all -> 0x008d
            boolean r5 = r9.f(r10, r4)     // Catch: all -> 0x008d
            kotlin.Unit r9 = kotlin.Unit.INSTANCE     // Catch: all -> 0x008d
            java.lang.Object r9 = kotlin.Result.m99constructorimpl(r9)     // Catch: all -> 0x008d
            goto L_0x009b
        L_0x008d:
            r9 = move-exception
            goto L_0x0091
        L_0x008f:
            r9 = move-exception
            r5 = r3
        L_0x0091:
            kotlin.Result$Companion r10 = kotlin.Result.Companion
            java.lang.Object r9 = kotlin.ResultKt.createFailure(r9)
            java.lang.Object r9 = kotlin.Result.m99constructorimpl(r9)
        L_0x009b:
            java.lang.Throwable r9 = kotlin.Result.m102exceptionOrNullimpl(r9)
            if (r9 == 0) goto L_0x00b3
            com.oplus.aiunit.vision.l9l r10 = new com.oplus.aiunit.vision.l9l
            r10.<init>(r9)
            r9 = 4
            r11 = 0
            com.oplus.aiunit.vision.kg8.s(r2, r6, r11, r10, r9)
            com.oplus.aiunit.vision.v8n r9 = com.oplus.aiunit.vision.v8n.f11143a
            java.lang.String r10 = "cause is fail"
            r9.C(r7, r2, r10, r3)
            goto L_0x00b4
        L_0x00b3:
            r3 = r5
        L_0x00b4:
            if (r3 == 0) goto L_0x00b7
            goto L_0x00b8
        L_0x00b7:
            r0 = r1
        L_0x00b8:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.m9l.b(android.content.Context, com.oplus.backup.sdk.component.plugin.AbstractPlugin, java.lang.String):java.lang.String");
    }

    @Override // com.oplus.aiunit.vision.gn1, com.oplus.aiunit.vision.i4a
    public final aj1 d() {
        boolean z;
        String str = (String) j21.e.getValue();
        long j = 0;
        if (!pv7.s(str)) {
            kg8.s("StickerBRComponent", 3, null, j9l.INSTANCE, 4);
        } else {
            tt7[] u = new tt7(str).u();
            Intrinsics.checkNotNullExpressionValue(u, "listFiles(...)");
            if (u.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                kg8.c("StickerBRComponent", 3, k9l.INSTANCE);
            } else {
                for (tt7 tt7 : u) {
                    j += tt7.t();
                }
            }
        }
        return new aj1(j, 1);
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x003e A[Catch: all -> 0x00c7, TryCatch #0 {all -> 0x00c7, blocks: (B:3:0x001a, B:5:0x0022, B:8:0x0032, B:14:0x003e, B:16:0x004b, B:17:0x0053, B:19:0x0059, B:21:0x0063, B:23:0x006b, B:25:0x0076, B:26:0x008c, B:28:0x009a, B:29:0x00a0), top: B:37:0x001a }] */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x004b A[Catch: all -> 0x00c7, TryCatch #0 {all -> 0x00c7, blocks: (B:3:0x001a, B:5:0x0022, B:8:0x0032, B:14:0x003e, B:16:0x004b, B:17:0x0053, B:19:0x0059, B:21:0x0063, B:23:0x006b, B:25:0x0076, B:26:0x008c, B:28:0x009a, B:29:0x00a0), top: B:37:0x001a }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean e(android.content.Context r17, com.oplus.backup.sdk.component.plugin.AbstractPlugin r18, java.lang.String r19) {
        /*
            r16 = this;
            r0 = r16
            java.lang.String r1 = "StickerBRComponent"
            kotlin.Lazy r2 = com.oplus.aiunit.vision.j21.e
            java.lang.Object r2 = r2.getValue()
            java.lang.String r2 = (java.lang.String) r2
            com.oplus.gallery.business_lib.api.IStickerDM r3 = com.oplus.aiunit.vision.e01.m()
            r4 = r17
            java.util.ArrayList r3 = r3.d(r4)
            r4 = 0
            r5 = 3
            r6 = 0
            r7 = 1
            kotlin.Result$Companion r8 = kotlin.Result.Companion     // Catch: all -> 0x00c7
            boolean r8 = com.oplus.aiunit.vision.pv7.s(r2)     // Catch: all -> 0x00c7
            if (r8 != 0) goto L_0x0030
            com.oplus.aiunit.vision.m9l$a r0 = com.oplus.aiunit.vision.m9l.a.INSTANCE     // Catch: all -> 0x00c7
            com.oplus.aiunit.vision.kg8.c(r1, r5, r0)     // Catch: all -> 0x00c7
            com.oplus.aiunit.vision.v8n r0 = com.oplus.aiunit.vision.v8n.f11143a     // Catch: all -> 0x00c7
            java.lang.String r2 = "restorePath not MakeDirectory"
            r0.C(r7, r1, r2, r6)     // Catch: all -> 0x00c7
            return r6
        L_0x0030:
            if (r3 == 0) goto L_0x003b
            boolean r8 = r3.isEmpty()     // Catch: all -> 0x00c7
            if (r8 == 0) goto L_0x0039
            goto L_0x003b
        L_0x0039:
            r8 = r6
            goto L_0x003c
        L_0x003b:
            r8 = r7
        L_0x003c:
            if (r8 == 0) goto L_0x004b
            com.oplus.aiunit.vision.m9l$b r0 = com.oplus.aiunit.vision.m9l.b.INSTANCE     // Catch: all -> 0x00c7
            com.oplus.aiunit.vision.kg8.c(r1, r5, r0)     // Catch: all -> 0x00c7
            com.oplus.aiunit.vision.v8n r0 = com.oplus.aiunit.vision.v8n.f11143a     // Catch: all -> 0x00c7
            java.lang.String r2 = "data is null"
            r0.C(r7, r1, r2, r7)     // Catch: all -> 0x00c7
            return r7
        L_0x004b:
            long r8 = java.lang.System.currentTimeMillis()     // Catch: all -> 0x00c7
            java.util.Iterator r10 = r3.iterator()     // Catch: all -> 0x00c7
        L_0x0053:
            boolean r11 = r10.hasNext()     // Catch: all -> 0x00c7
            if (r11 == 0) goto L_0x00a0
            java.lang.Object r11 = r10.next()     // Catch: all -> 0x00c7
            java.lang.String r11 = (java.lang.String) r11     // Catch: all -> 0x00c7
            boolean r12 = r0.b     // Catch: all -> 0x00c7
            if (r12 == 0) goto L_0x006b
            com.oplus.aiunit.vision.v8n r0 = com.oplus.aiunit.vision.v8n.f11143a     // Catch: all -> 0x00c7
            java.lang.String r2 = "canceled progress"
            r0.C(r7, r1, r2, r6)     // Catch: all -> 0x00c7
            return r6
        L_0x006b:
            com.oplus.aiunit.vision.tt7 r12 = new com.oplus.aiunit.vision.tt7     // Catch: all -> 0x00c7
            r12.<init>(r2, r11)     // Catch: all -> 0x00c7
            boolean r13 = android.text.TextUtils.isEmpty(r19)     // Catch: all -> 0x00c7
            if (r13 != 0) goto L_0x008c
            com.oplus.aiunit.vision.tt7 r13 = new com.oplus.aiunit.vision.tt7     // Catch: all -> 0x00c7
            java.lang.String r14 = r12.j()     // Catch: all -> 0x00c7
            r15 = r19
            r13.<init>(r15, r14)     // Catch: all -> 0x00c7
            java.lang.String r13 = r13.f()     // Catch: all -> 0x00c7
            r14 = r18
            boolean r12 = com.oplus.aiunit.vision.ehc.b(r14, r13, r12)     // Catch: all -> 0x00c7
            goto L_0x0098
        L_0x008c:
            r14 = r18
            r15 = r19
            java.lang.String r12 = "BRFileHelper"
            java.lang.String r13 = "copyFileForRestore, failed! input null"
            com.oplus.aiunit.vision.kg8.o(r12, r13, r4)     // Catch: all -> 0x00c7
            r12 = r6
        L_0x0098:
            if (r12 != 0) goto L_0x0053
            java.util.ArrayList r12 = r0.d     // Catch: all -> 0x00c7
            r12.add(r11)     // Catch: all -> 0x00c7
            goto L_0x0053
        L_0x00a0:
            com.oplus.aiunit.vision.m9l$c r0 = new com.oplus.aiunit.vision.m9l$c     // Catch: all -> 0x00c7
            r0.<init>(r8)     // Catch: all -> 0x00c7
            com.oplus.aiunit.vision.kg8.c(r1, r5, r0)     // Catch: all -> 0x00c7
            com.oplus.aiunit.vision.v8n r0 = com.oplus.aiunit.vision.v8n.f11143a     // Catch: all -> 0x00c7
            int r2 = r3.size()     // Catch: all -> 0x00c7
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: all -> 0x00c7
            r3.<init>()     // Catch: all -> 0x00c7
            java.lang.String r8 = "track_sticker_count"
            r3.put(r8, r2)     // Catch: all -> 0x00c7
            java.lang.String r2 = r3.toString()     // Catch: all -> 0x00c7
            r0.C(r7, r1, r2, r7)     // Catch: all -> 0x00c7
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: all -> 0x00c7
            java.lang.Object r0 = kotlin.Result.m99constructorimpl(r0)     // Catch: all -> 0x00c7
            goto L_0x00d2
        L_0x00c7:
            r0 = move-exception
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r0 = kotlin.Result.m99constructorimpl(r0)
        L_0x00d2:
            java.lang.Throwable r0 = kotlin.Result.m102exceptionOrNullimpl(r0)
            if (r0 == 0) goto L_0x00e9
            com.oplus.aiunit.vision.m9l$d r2 = new com.oplus.aiunit.vision.m9l$d
            r2.<init>(r0)
            r0 = 4
            com.oplus.aiunit.vision.kg8.s(r1, r5, r4, r2, r0)
            com.oplus.aiunit.vision.v8n r0 = com.oplus.aiunit.vision.v8n.f11143a
            java.lang.String r2 = "cause is fail"
            r0.C(r7, r1, r2, r6)
            return r6
        L_0x00e9:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.m9l.e(android.content.Context, com.oplus.backup.sdk.component.plugin.AbstractPlugin, java.lang.String):boolean");
    }

    @Override // com.oplus.aiunit.vision.i4a
    public final void onCancel() {
        this.b = true;
    }
}
