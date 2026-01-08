package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.h6n;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.foundation.database.album.entry.CoverItem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: TravelAlbum.kt */
/* loaded from: classes8.dex */
public final class wvm extends shc {
    public static final Uri[] D = {jt8.b, Uri.parse("content://com.oplus.gallery.database.provider.gallery/scan_travel"), j45.c};
    public long A;
    public long B;
    public int C;
    public final String y;
    public String z;

    /* compiled from: TravelAlbum.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getSubMediaItem, travelId is empty";
        }
    }

    /* compiled from: TravelAlbum.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $count;
        final /* synthetic */ boolean $needRevert;
        final /* synthetic */ int $start;
        final /* synthetic */ wvm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(wvm wvm, int i, int i2, boolean z) {
            super(0);
            this.this$0 = wvm;
            this.$start = i;
            this.$count = i2;
            this.$needRevert = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getPaths, travelId:" + this.this$0.y + ", cacheCount:" + this.this$0.s + ", revertLimit:2000, start:" + this.$start + ", count:" + this.$count + ", order type:" + this.this$0.C + ", needRevert:" + this.$needRevert;
        }
    }

    /* compiled from: TravelAlbum.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getSubMediaItem, travelId is empty";
        }
    }

    /* compiled from: TravelAlbum.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ int $count;
        final /* synthetic */ boolean $needRevert;
        final /* synthetic */ int $start;
        final /* synthetic */ wvm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(wvm wvm, int i, int i2, boolean z) {
            super(0);
            this.this$0 = wvm;
            this.$start = i;
            this.$count = i2;
            this.$needRevert = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getSubMediaItem, travelId:" + this.this$0.y + ", cacheCount:" + this.this$0.s + ", revertLimit:2000, start:" + this.$start + ", count:" + this.$count + ", order type:" + this.this$0.C + ", needRevert:" + this.$needRevert;
        }
    }

    /* compiled from: TravelAlbum.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.BooleanRef $result;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Ref.BooleanRef booleanRef) {
            super(0);
            this.$result = booleanRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setCoverItems, result:" + this.$result.element;
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public wvm(com.oplus.aiunit.vision.fue r3) {
        /*
            r2 = this;
            java.lang.String r0 = "path"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            android.content.Context r0 = com.oplus.aiunit.vision.zt4.f13129a
            if (r0 == 0) goto L_0x000b
            goto L_0x0011
        L_0x000b:
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        L_0x0011:
            r2.<init>(r0)
            java.lang.String r0 = ""
            r2.y = r0
            r2.z = r0
            java.lang.String r0 = r3.b
            java.lang.String r1 = "getSuffix(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            r2.y = r0
            r3.j(r2)
            r2.b = r3
            android.net.Uri[] r3 = com.oplus.aiunit.vision.wvm.D
            r2.Z(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.wvm.<init>(com.oplus.aiunit.vision.fue):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0078  */
    @Override // com.oplus.aiunit.vision.wmc
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String E() {
        /*
            r9 = this;
            java.lang.String r0 = r9.z
            java.lang.String r1 = ""
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L_0x000d
            java.lang.String r9 = r9.z
            return r9
        L_0x000d:
            com.oplus.aiunit.vision.mxm r0 = com.oplus.aiunit.vision.mxm.f7372a
            r0.getClass()
            java.lang.String r0 = "travel_destination"
            java.lang.String r2 = r9.y
            java.lang.String r3 = "travelId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r3)
            long r3 = java.lang.System.currentTimeMillis()
            java.lang.String r5 = "travel_id = '"
            r6 = 39
            java.lang.String r2 = com.oplus.aiunit.vision.gc7.a(r5, r2, r6)
            kotlin.Result$Companion r5 = kotlin.Result.Companion     // Catch: all -> 0x0061
            com.oplus.aiunit.vision.j35 r5 = com.oplus.aiunit.vision.j35.b     // Catch: all -> 0x0061
            com.oplus.aiunit.vision.ebi$a r6 = new com.oplus.aiunit.vision.ebi$a     // Catch: all -> 0x0061
            r6.<init>()     // Catch: all -> 0x0061
            r7 = 0
            r6.f6623a = r7     // Catch: all -> 0x0061
            r7 = 41
            r6.b = r7     // Catch: all -> 0x0061
            java.lang.String[] r7 = new java.lang.String[]{r0}     // Catch: all -> 0x0061
            r6.f = r7     // Catch: all -> 0x0061
            r6.g = r2     // Catch: all -> 0x0061
            com.oplus.aiunit.vision.bel r2 = new com.oplus.aiunit.vision.bel     // Catch: all -> 0x0061
            r2.<init>(r0)     // Catch: all -> 0x0061
            r6.m = r2     // Catch: all -> 0x0061
            com.oplus.aiunit.vision.ebi r0 = new com.oplus.aiunit.vision.ebi     // Catch: all -> 0x0061
            r0.<init>(r6)     // Catch: all -> 0x0061
            java.lang.Object r0 = r5.c(r0)     // Catch: all -> 0x0061
            java.lang.String r2 = "query(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)     // Catch: all -> 0x0061
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: all -> 0x005f
            java.lang.Object r1 = kotlin.Result.m99constructorimpl(r1)     // Catch: all -> 0x005f
            goto L_0x006f
        L_0x005f:
            r1 = move-exception
            goto L_0x0065
        L_0x0061:
            r0 = move-exception
            r8 = r1
            r1 = r0
            r0 = r8
        L_0x0065:
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r1)
            java.lang.Object r1 = kotlin.Result.m99constructorimpl(r1)
        L_0x006f:
            java.lang.Throwable r1 = kotlin.Result.m102exceptionOrNullimpl(r1)
            r2 = 3
            java.lang.String r5 = "TravelDBTableHelper"
            if (r1 == 0) goto L_0x0082
            com.oplus.aiunit.vision.vym r6 = new com.oplus.aiunit.vision.vym
            r6.<init>(r1)
            r1 = 4
            r7 = 0
            com.oplus.aiunit.vision.kg8.s(r5, r2, r7, r6, r1)
        L_0x0082:
            com.oplus.aiunit.vision.wym r1 = new com.oplus.aiunit.vision.wym
            r1.<init>(r3)
            com.oplus.aiunit.vision.kg8.c(r5, r2, r1)
            java.lang.String r0 = (java.lang.String) r0
            r9.z = r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.wvm.E():java.lang.String");
    }

    public final HashMap<String, Long> G0() {
        Object obj;
        Unit unit;
        HashMap<String, Long> hashMap = new HashMap<>();
        long j = this.A;
        if (j != 0) {
            long j2 = this.B;
            if (j2 != 0 && j2 > j) {
                hashMap.put("travel_start_time", Long.valueOf(j));
                hashMap.put("travel_end_time", Long.valueOf(this.B));
                return hashMap;
            }
        }
        mxm.f7372a.getClass();
        String str = this.y;
        Intrinsics.checkNotNullParameter(str, "travelId");
        long currentTimeMillis = System.currentTimeMillis();
        HashMap<String, Long> hashMap2 = new HashMap<>();
        String a2 = gc7.a("travel_id = '", str, '\'');
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 41;
            aVar.f = new String[]{"travel_start_time", "travel_end_time"};
            aVar.g = a2;
            aVar.m = new e93();
            Cursor cursor = (Cursor) new ebi(aVar).a();
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                int columnIndex = cursor3.getColumnIndex("travel_start_time");
                int columnIndex2 = cursor3.getColumnIndex("travel_end_time");
                if (cursor3.moveToFirst()) {
                    hashMap2.put("travel_start_time", Long.valueOf(cursor3.getLong(columnIndex)));
                    hashMap2.put("travel_end_time", Long.valueOf(cursor3.getLong(columnIndex2)));
                }
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor2, null);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r11 = Result.m102exceptionOrNullimpl(obj);
        if (r11 != null) {
            kg8.s("TravelDBTableHelper", 3, null, new zym(r11), 4);
        }
        kg8.c("TravelDBTableHelper", 3, new azm(currentTimeMillis));
        return hashMap2;
    }

    public final String H0(boolean z) {
        String str;
        int i = this.C;
        boolean z2 = true;
        if (!(i == 1 || i == 3 || i == 5)) {
            z2 = false;
        }
        if (z ^ z2) {
            str = " ASC";
        } else {
            str = " DESC";
        }
        switch (i) {
            case 0:
            case 1:
            case 2:
                return "scan_travel_view.datetaken".concat(str);
            case 3:
            case 4:
                return "scan_travel_view.date_modified".concat(str);
            case 5:
            case 6:
                return "scan_travel_view.title".concat(str);
            default:
                return "scan_travel_view.datetaken".concat(str);
        }
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(r3v1 int), (wrap: char : ?: SGET   com.oplus.dmp.sdk.search.bean.v2.FileHighlighter.PARAMS_DIVIDER char), (r6v0 int)] */
    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final List<fue> I(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        Object obj;
        Unit unit;
        if (Intrinsics.areEqual(this.y, "")) {
            kg8.c("TravelAlbum", 3, a.INSTANCE);
            return new ArrayList();
        }
        int i5 = this.s;
        if (i5 < 2000 || i <= i5 / 2) {
            z = false;
        } else {
            z = true;
        }
        String H0 = H0(z);
        if (z) {
            i4 = Math.max(0, (this.s - i) - i2);
            i3 = Math.min(this.s - i, i2);
        } else {
            i4 = i;
            i3 = i2;
        }
        kg8.c("TravelAlbum", 3, new b(this, i, i2, z));
        StringBuilder sb = new StringBuilder();
        sb.append(i4);
        sb.append(FileHighlighter.PARAMS_DIVIDER);
        sb.append(i3);
        String sb2 = sb.toString();
        mxm mxm = mxm.f7372a;
        String str = this.y;
        mxm.getClass();
        Intrinsics.checkNotNullParameter(str, "travelId");
        Intrinsics.checkNotNullParameter(sb2, "limit");
        Intrinsics.checkNotNullParameter(H0, "order");
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        String a2 = gc7.a("travel_id = '", str, '\'');
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 41;
            aVar.f = new String[]{"_id", "media_type"};
            aVar.g = a2;
            aVar.k = H0;
            aVar.l = sb2;
            aVar.m = new e93();
            Cursor cursor = (Cursor) new ebi(aVar).a();
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                int columnIndex = cursor3.getColumnIndex("_id");
                int columnIndex2 = cursor3.getColumnIndex("media_type");
                while (cursor3.moveToNext()) {
                    int i6 = cursor3.getInt(columnIndex);
                    int i7 = cursor3.getInt(columnIndex2);
                    if (i7 == 1) {
                        fue c2 = c2l.d.c(i6);
                        Intrinsics.checkNotNullExpressionValue(c2, "getChild(...)");
                        arrayList.add(c2);
                    } else if (i7 == 3) {
                        fue c3 = c2l.e.c(i6);
                        Intrinsics.checkNotNullExpressionValue(c3, "getChild(...)");
                        arrayList.add(c3);
                    }
                }
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor2, null);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r13 = Result.m102exceptionOrNullimpl(obj);
        if (r13 != null) {
            kg8.s("TravelDBTableHelper", 3, null, new xym(r13), 4);
        }
        kg8.c("TravelDBTableHelper", 3, new yym(str, sb2, H0, arrayList, currentTimeMillis));
        if (z && (!arrayList.isEmpty())) {
            CollectionsKt.reverse(arrayList);
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final int K() {
        return this.C;
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(r7v1 int), (wrap: char : ?: SGET   com.oplus.dmp.sdk.search.bean.v2.FileHighlighter.PARAMS_DIVIDER char), (r9v0 int)] */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x01ce  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x01da  */
    @Override // com.oplus.aiunit.vision.wmc
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<com.oplus.aiunit.vision.qlc> M(int r20, int r21) {
        /*
        // Method dump skipped, instructions count: 501
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.wvm.M(int, int):java.util.List");
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "TravelAlbum";
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final boolean V() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final boolean b0(List<CoverItem> list) {
        String filePath;
        Object obj;
        int i;
        boolean z;
        Intrinsics.checkNotNullParameter(list, "covers");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if ((!((ArrayList) s()).isEmpty()) && (!list.isEmpty()) && (filePath = list.get(0).getFilePath()) != null) {
            nwm nwm = nwm.f7818a;
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            nwm.getClass();
            String str = this.y;
            if (nwm.c(context, str, filePath)) {
                mxm mxm = mxm.f7372a;
                String w = ((qlc) ((ArrayList) s()).get(0)).w();
                Intrinsics.checkNotNullExpressionValue(w, "getFilePath(...)");
                mxm.getClass();
                Intrinsics.checkNotNullParameter(w, "oldPath");
                Intrinsics.checkNotNullParameter(filePath, "newPath");
                Ref.IntRef intRef = new Ref.IntRef();
                Ref.IntRef intRef2 = new Ref.IntRef();
                long currentTimeMillis = System.currentTimeMillis();
                String a2 = gc7.a("_data = '", w, '\'');
                String a3 = gc7.a("_data = '", filePath, '\'');
                try {
                    Result.Companion companion = Result.Companion;
                    h6n.a aVar = new h6n.a();
                    aVar.f6623a = 0;
                    aVar.b = 40;
                    aVar.g = a2;
                    aVar.f = new vr7(1);
                    Integer a4 = new h6n(aVar).a();
                    Intrinsics.checkNotNullExpressionValue(a4, "exec(...)");
                    intRef.element = a4.intValue();
                    h6n.a aVar2 = new h6n.a();
                    aVar2.f6623a = 0;
                    aVar2.b = 40;
                    aVar2.g = a3;
                    aVar2.f = new wr7(1);
                    Integer a5 = new h6n(aVar2).a();
                    Intrinsics.checkNotNullExpressionValue(a5, "exec(...)");
                    intRef2.element = a5.intValue();
                    obj = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r0 = Result.m102exceptionOrNullimpl(obj);
                if (r0 != null) {
                    mzm mzm = new mzm(r0);
                    i = 3;
                    kg8.c("TravelDBTableHelper", 3, mzm);
                } else {
                    i = 3;
                }
                kg8.c("TravelDBTableHelper", i, new nzm(w, filePath, intRef, intRef2, currentTimeMillis));
                if (intRef.element <= 0 || intRef2.element <= 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    booleanRef.element = true;
                } else {
                    nwm nwm2 = nwm.f7818a;
                    Context context2 = zt4.f13129a;
                    if (context2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context2 = null;
                    }
                    String w2 = ((qlc) ((ArrayList) s()).get(0)).w();
                    Intrinsics.checkNotNullExpressionValue(w2, "getFilePath(...)");
                    nwm2.getClass();
                    nwm.c(context2, str, w2);
                }
                mxm mxm2 = mxm.f7372a;
                List listOf = CollectionsKt.listOf(str);
                fue fue = c2l.c;
                mxm2.getClass();
                mxm.g(fue, listOf);
            }
        }
        kg8.c("TravelAlbum", 3, new e(booleanRef));
        return booleanRef.element;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final void c0(String str) {
        this.k = str;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final void e0(String str) {
        if (str != null) {
            this.z = str;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0076  */
    @Override // com.oplus.aiunit.vision.wmc
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean f0(int r10) {
        /*
            r9 = this;
            com.oplus.aiunit.vision.mxm r0 = com.oplus.aiunit.vision.mxm.f7372a
            r0.getClass()
            java.lang.String r0 = "travelId"
            java.lang.String r1 = r9.y
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            long r2 = java.lang.System.currentTimeMillis()
            java.lang.String r0 = "travel_id = '"
            r4 = 39
            java.lang.String r0 = com.oplus.aiunit.vision.gc7.a(r0, r1, r4)
            r4 = 0
            kotlin.Result$Companion r5 = kotlin.Result.Companion     // Catch: all -> 0x004b
            com.oplus.aiunit.vision.h6n$a r5 = new com.oplus.aiunit.vision.h6n$a     // Catch: all -> 0x004b
            r5.<init>()     // Catch: all -> 0x004b
            r5.f6623a = r4     // Catch: all -> 0x004b
            r6 = 40
            r5.b = r6     // Catch: all -> 0x004b
            r5.g = r0     // Catch: all -> 0x004b
            com.oplus.aiunit.vision.lxm r0 = new com.oplus.aiunit.vision.lxm     // Catch: all -> 0x004b
            r0.<init>(r10)     // Catch: all -> 0x004b
            r5.f = r0     // Catch: all -> 0x004b
            com.oplus.aiunit.vision.h6n r0 = r5.a()     // Catch: all -> 0x004b
            java.lang.Integer r0 = r0.a()     // Catch: all -> 0x004b
            java.lang.String r5 = "exec(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)     // Catch: all -> 0x004b
            int r0 = r0.intValue()     // Catch: all -> 0x004b
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0049
            java.lang.Object r5 = kotlin.Result.m99constructorimpl(r5)     // Catch: all -> 0x0049
            goto L_0x0058
        L_0x0049:
            r5 = move-exception
            goto L_0x004e
        L_0x004b:
            r0 = move-exception
            r5 = r0
            r0 = r4
        L_0x004e:
            kotlin.Result$Companion r6 = kotlin.Result.Companion
            java.lang.Object r5 = kotlin.ResultKt.createFailure(r5)
            java.lang.Object r5 = kotlin.Result.m99constructorimpl(r5)
        L_0x0058:
            java.lang.Throwable r5 = kotlin.Result.m102exceptionOrNullimpl(r5)
            r6 = 3
            java.lang.String r7 = "TravelDBTableHelper"
            if (r5 == 0) goto L_0x0069
            com.oplus.aiunit.vision.ozm r8 = new com.oplus.aiunit.vision.ozm
            r8.<init>(r5)
            com.oplus.aiunit.vision.kg8.c(r7, r6, r8)
        L_0x0069:
            com.oplus.aiunit.vision.pzm r5 = new com.oplus.aiunit.vision.pzm
            r5.<init>(r1, r10, r2)
            com.oplus.aiunit.vision.kg8.c(r7, r6, r5)
            if (r0 <= 0) goto L_0x0074
            r4 = 1
        L_0x0074:
            if (r4 == 0) goto L_0x0078
            r9.C = r10
        L_0x0078:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.wvm.f0(int):boolean");
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc, com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final long h() {
        return super.h() | 36028797018963968L | 18014398509481984L | 68719476736L;
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final List<qlc> s() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.e;
        Intrinsics.checkNotNullExpressionValue(copyOnWriteArrayList, "mCoverItems");
        if (!copyOnWriteArrayList.isEmpty()) {
            return new ArrayList(copyOnWriteArrayList);
        }
        mxm mxm = mxm.f7372a;
        List listOf = CollectionsKt.listOf(this.y);
        fue fue = c2l.c;
        mxm.getClass();
        mxm.g(fue, listOf);
        return new ArrayList(copyOnWriteArrayList);
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String u(boolean z) {
        String y = m65.y(false);
        Intrinsics.checkNotNullExpressionValue(y, "getOrderClauseDateTaken(...)");
        return y;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [int[], T] */
    /* JADX WARN: Type inference failed for: r7v14, types: [T, java.lang.Object] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.shc
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int[] z0() {
        /*
            r7 = this;
            com.oplus.aiunit.vision.mxm r0 = com.oplus.aiunit.vision.mxm.f7372a
            r0.getClass()
            java.lang.String r7 = r7.y
            java.lang.String r0 = "travelId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            long r0 = java.lang.System.currentTimeMillis()
            kotlin.jvm.internal.Ref$ObjectRef r2 = new kotlin.jvm.internal.Ref$ObjectRef
            r2.<init>()
            r3 = 0
            int[] r4 = new int[]{r3, r3, r3}
            r2.element = r4
            java.lang.String r4 = "travel_id = '"
            r5 = 39
            java.lang.String r7 = com.oplus.aiunit.vision.gc7.a(r4, r7, r5)
            kotlin.Result$Companion r4 = kotlin.Result.Companion     // Catch: all -> 0x0057
            com.oplus.aiunit.vision.ebi$a r4 = new com.oplus.aiunit.vision.ebi$a     // Catch: all -> 0x0057
            r4.<init>()     // Catch: all -> 0x0057
            r4.f6623a = r3     // Catch: all -> 0x0057
            r3 = 41
            r4.b = r3     // Catch: all -> 0x0057
            java.lang.String[] r3 = com.oplus.aiunit.vision.mxm.d     // Catch: all -> 0x0057
            r4.f = r3     // Catch: all -> 0x0057
            r4.g = r7     // Catch: all -> 0x0057
            com.oplus.aiunit.vision.lwm r7 = new com.oplus.aiunit.vision.lwm     // Catch: all -> 0x0057
            r7.<init>()     // Catch: all -> 0x0057
            r4.m = r7     // Catch: all -> 0x0057
            com.oplus.aiunit.vision.ebi r7 = new com.oplus.aiunit.vision.ebi     // Catch: all -> 0x0057
            r7.<init>(r4)     // Catch: all -> 0x0057
            java.lang.Object r7 = r7.a()     // Catch: all -> 0x0057
            java.lang.String r3 = "exec(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r3)     // Catch: all -> 0x0057
            r2.element = r7     // Catch: all -> 0x0057
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0057
            java.lang.Object r7 = kotlin.Result.m99constructorimpl(r7)     // Catch: all -> 0x0057
            goto L_0x0062
        L_0x0057:
            r7 = move-exception
            kotlin.Result$Companion r3 = kotlin.Result.Companion
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r7)
            java.lang.Object r7 = kotlin.Result.m99constructorimpl(r7)
        L_0x0062:
            java.lang.Throwable r7 = kotlin.Result.m102exceptionOrNullimpl(r7)
            r3 = 3
            java.lang.String r4 = "TravelDBTableHelper"
            if (r7 == 0) goto L_0x0075
            com.oplus.aiunit.vision.qym r5 = new com.oplus.aiunit.vision.qym
            r5.<init>(r7)
            r7 = 4
            r6 = 0
            com.oplus.aiunit.vision.kg8.s(r4, r3, r6, r5, r7)
        L_0x0075:
            com.oplus.aiunit.vision.rym r7 = new com.oplus.aiunit.vision.rym
            r7.<init>(r2, r0)
            com.oplus.aiunit.vision.kg8.c(r4, r3, r7)
            T r7 = r2.element
            int[] r7 = (int[]) r7
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.wvm.z0():int[]");
    }
}
