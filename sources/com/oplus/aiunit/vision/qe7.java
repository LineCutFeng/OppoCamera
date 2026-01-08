package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.jwb;
import com.oplus.gallery.addon.osense.LongBgTaskQuotaManager;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ExpandParseManager.kt */
@SourceDebugExtension({"SMAP\nExpandParseManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExpandParseManager.kt\ncom/oplus/gallery/framework/abilities/mediadbsync/parse/ExpandParseManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,955:1\n1#2:956\n1194#3,2:957\n1222#3,4:959\n1855#3,2:963\n*S KotlinDebug\n*F\n+ 1 ExpandParseManager.kt\ncom/oplus/gallery/framework/abilities/mediadbsync/parse/ExpandParseManager\n*L\n630#1:957,2\n630#1:959,4\n632#1:963,2\n*E\n"})
/* loaded from: classes9.dex */
public final class qe7 {

    /* renamed from: a  reason: collision with root package name */
    public static final qe7 f8943a = new qe7();
    public static final String b = "(sync_status & 1 = 1) and invalid=0 and " + m65.q("local_media") + " and media_id > 0 ";
    public static final Lazy c = LazyKt.lazy(j.INSTANCE);
    public static final ContentResolver d;
    public static final Object e;
    public static boolean f;
    public static int g;
    public static int h;
    public static boolean i;
    public static final a<Long> j;

    /* compiled from: ExpandParseManager.kt */
    @SourceDebugExtension({"SMAP\nExpandParseManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExpandParseManager.kt\ncom/oplus/gallery/framework/abilities/mediadbsync/parse/ExpandParseManager$FIFOConcurrentList\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,955:1\n1855#2,2:956\n1855#2,2:958\n*S KotlinDebug\n*F\n+ 1 ExpandParseManager.kt\ncom/oplus/gallery/framework/abilities/mediadbsync/parse/ExpandParseManager$FIFOConcurrentList\n*L\n912#1:956,2\n940#1:958,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a<T> {

        /* renamed from: a  reason: collision with root package name */
        public final ArrayList f8944a = new ArrayList();
    }

    /* compiled from: ExpandParseManager.kt */
    /* loaded from: classes9.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f8945a;
        public final List<jwb.a> b;

        public b(int i, List<jwb.a> list) {
            Intrinsics.checkNotNullParameter(list, "entries");
            this.f8945a = i;
            this.b = list;
        }

        public final String toString() {
            return "task[type=" + this.f8945a + ",size=" + this.b.size() + ']';
        }
    }

    /* compiled from: ExpandParseManager.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "batchParseAndSaveDb isStopParseTask so return";
        }
    }

    /* compiled from: ExpandParseManager.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getEntriesFromCursor, cursor is empty";
        }
    }

    /* compiled from: ExpandParseManager.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(long j) {
            super(0);
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("getEntriesFromCursor, build entry cost time:");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: ExpandParseManager.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getEntriesFromCursor, cursor is null";
        }
    }

    /* compiled from: ExpandParseManager.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isRunningForeground;
        final /* synthetic */ float $temperature;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z, float f) {
            super(0);
            this.$isRunningForeground = z;
            this.$temperature = f;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isStopParseTask isRunningForeground = " + this.$isRunningForeground + ", temperature = " + this.$temperature;
        }
    }

    /* compiled from: ExpandParseManager.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "notifyParse isStopParseTask";
        }
    }

    /* compiled from: ExpandParseManager.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "notifyParse";
        }
    }

    /* compiled from: ExpandParseManager.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<a> {
        public static final j INSTANCE = new j();

        /* compiled from: ExpandParseManager.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Handler {
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
                if (message.what == 1) {
                    Object obj = LongBgTaskQuotaManager.f13303a;
                    Context context = zt4.f13129a;
                    Context context2 = null;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context = null;
                    }
                    LongBgTaskQuotaManager.a(context, "ExpandParseManager.handleMessage");
                    qe7.f8943a.getClass();
                    Context context3 = zt4.f13129a;
                    if (context3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context3 = null;
                    }
                    if (!owe.d(context3)) {
                        kg8.H("ExpandParseManager", 3, te7.INSTANCE);
                    } else if (qe7.d == null) {
                        kg8.H("ExpandParseManager", 3, ue7.INSTANCE);
                    } else if (qe7.c()) {
                        kg8.H("ExpandParseManager", 3, ve7.INSTANCE);
                    } else {
                        if (qe7.f) {
                            Context context4 = zt4.f13129a;
                            if (context4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("context");
                                context4 = null;
                            }
                            int d = r8j.d(context4, null, "media_parse_version", 0);
                            if (d != 15) {
                                if (bi8.f2380a) {
                                    kg8.c("ExpandParseManager", 3, new se7(d, 15));
                                }
                                if (d < 4) {
                                    qe7.f("invalid = 0");
                                }
                                if (d < 5) {
                                    qe7.f("(tagflags&(1<<17) != 0 || tagflags&(1<<16) != 0)");
                                }
                                if (d < 6) {
                                    qe7.f("(tagflags&(1<<16) != 0)");
                                }
                                if (d < 8) {
                                    qe7.f("(tagflags&262144 != 0)");
                                }
                                if (d < 9) {
                                    qe7.f("(tagflags&8388608 != 0 and ext_tag_flags&128 == 0)");
                                }
                                if (d < 10) {
                                    qe7.f("(tagflags == 7)");
                                }
                                if (d < 11) {
                                    Pattern pattern = m65.f7057a;
                                    Intrinsics.checkNotNullExpressionValue("media_type = 3", "getWhereIsVideo(...)");
                                    qe7.f("media_type = 3");
                                }
                                if (d < 12) {
                                    qe7.f("tagflags & 8388608  != 0 ");
                                }
                                if (d < 13) {
                                    qe7.f("tagflags & 8388608  = 0   AND  _file_sync_time  >  1745328552000  AND  mime_type  =  'image/jpeg'  AND  local_file_status  =  8");
                                }
                                if (d < 14) {
                                    qe7.f("tagflags & 8388608  != 0 ");
                                }
                                if (d < 15) {
                                    qe7.f("tagflags & 8192  != 0   AND  mime_type  LIKE  'image/'  ||  '%'");
                                }
                                Context context5 = zt4.f13129a;
                                if (context5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("context");
                                    context5 = null;
                                }
                                r8j.j(context5, null, "media_parse_version", 15);
                                qe7.f = false;
                            }
                        }
                        long currentTimeMillis = System.currentTimeMillis();
                        int a2 = qe7.a();
                        kg8.c("ExpandParseManager", 3, new we7(currentTimeMillis, a2));
                        if (a2 > 0) {
                            qe7.d();
                            Context context6 = zt4.f13129a;
                            if (context6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("context");
                                context6 = null;
                            }
                            hw8.d(context6);
                        }
                    }
                    Context context7 = zt4.f13129a;
                    if (context7 != null) {
                        context2 = context7;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                    }
                    LongBgTaskQuotaManager.d(context2, "ExpandParseManager.handleMessage");
                }
            }
        }

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            HandlerThread handlerThread = new HandlerThread("ParseHandlerThread", 10);
            handlerThread.start();
            Looper looper = handlerThread.getLooper();
            if (looper != null) {
                return new a(looper);
            }
            throw new NullPointerException("looper is null");
        }
    }

    static {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        d = context.getContentResolver();
        e = new Object();
        f = true;
        j = new a<>();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v22, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r2v7, resolved type: com.oplus.aiunit.vision.ou4 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v10, resolved type: com.oplus.aiunit.vision.ou4 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v11, resolved type: com.oplus.aiunit.vision.ou4 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Can't wrap try/catch for region: R(17:84|(2:433|85)|(13:90|97|98|(1:100)(1:101)|102|429|103|104|431|105|(1:107)|108|126)|91|(13:(1:94)(1:95)|96|98|(0)(0)|102|429|103|104|431|105|(0)|108|126)|97|98|(0)(0)|102|429|103|104|431|105|(0)|108|126) */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x02f2, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x02f4, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x02f5, code lost:
        r6 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x02f8, code lost:
        r6 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:357:0x07fb, code lost:
        if (r7.f8945a == 1) goto L_0x07ff;
     */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x02bf A[Catch: Exception -> 0x02fe, all -> 0x02fb, TryCatch #28 {Exception -> 0x02fe, all -> 0x02fb, blocks: (B:85:0x0281, B:87:0x028e, B:91:0x0298, B:96:0x02ae, B:98:0x02b3, B:100:0x02bf, B:101:0x02c5), top: B:433:0x0281 }] */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x02c5 A[Catch: Exception -> 0x02fe, all -> 0x02fb, TRY_LEAVE, TryCatch #28 {Exception -> 0x02fe, all -> 0x02fb, blocks: (B:85:0x0281, B:87:0x028e, B:91:0x0298, B:96:0x02ae, B:98:0x02b3, B:100:0x02bf, B:101:0x02c5), top: B:433:0x0281 }] */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x02ec A[Catch: Exception -> 0x0319, all -> 0x02f2, TryCatch #29 {Exception -> 0x0319, all -> 0x02f2, blocks: (B:105:0x02e6, B:107:0x02ec, B:108:0x02ee), top: B:431:0x02e6 }] */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x0320  */
    /* JADX WARNING: Removed duplicated region for block: B:189:0x048a  */
    /* JADX WARNING: Removed duplicated region for block: B:220:0x056b  */
    /* JADX WARNING: Removed duplicated region for block: B:225:0x0575  */
    /* JADX WARNING: Removed duplicated region for block: B:226:0x057c  */
    /* JADX WARNING: Removed duplicated region for block: B:247:0x05b0  */
    /* JADX WARNING: Removed duplicated region for block: B:395:0x089b  */
    /* JADX WARNING: Removed duplicated region for block: B:396:0x08a2  */
    /* JADX WARNING: Removed duplicated region for block: B:403:0x08b8 A[LOOP:0: B:6:0x0019->B:403:0x08b8, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:437:0x041e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:446:0x08b7 A[EDGE_INSN: B:446:0x08b7->B:402:0x08b7 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0241  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int a() {
        /*
        // Method dump skipped, instructions count: 2239
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qe7.a():int");
    }

    public static List b(Cursor cursor) {
        Object obj;
        Unit unit;
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        h = 0;
        g = 0;
        try {
            Result.Companion companion = Result.Companion;
            if (cursor != null) {
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                if (cursor3.getCount() <= 0) {
                    kg8.c("ExpandParseManager", 3, d.INSTANCE);
                    CloseableKt.closeFinally(cursor2, null);
                    return arrayList;
                }
                while (cursor3.moveToNext()) {
                    jwb.a a2 = jwb.a.a(cursor3);
                    if (a2.d == 1) {
                        h++;
                    } else {
                        g++;
                    }
                    Intrinsics.checkNotNull(a2);
                    arrayList.add(a2);
                }
                kg8.c("ExpandParseManager", 3, new e(currentTimeMillis));
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor2, null);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.s("ExpandParseManager", 3, null, f.INSTANCE, 4);
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r10 = Result.m102exceptionOrNullimpl(obj);
        if (r10 == null) {
            return arrayList;
        }
        kg8.l("ExpandParseManager", 3, "getEntriesFromCursor error, return empty  ", r10);
        return CollectionsKt.emptyList();
    }

    public static boolean c() {
        boolean c2 = nt.c();
        float a2 = uul.a();
        kg8.H("ExpandParseManager", 3, new g(c2, a2));
        if (c2 || a2 < 36.0f) {
            return false;
        }
        return true;
    }

    @SuppressLint({"WrongConstant"})
    public static void d() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            ContentResolver contentResolver = d;
            Unit unit = null;
            if (contentResolver != null) {
                contentResolver.notifyChange(jt8.b, (ContentObserver) null, 32768);
                unit = Unit.INSTANCE;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.l("ExpandParseManager", 3, "notifyChange error:", r0);
        }
    }

    public static void e() {
        if (c()) {
            kg8.H("ExpandParseManager", 3, h.INSTANCE);
            return;
        }
        kg8.c("ExpandParseManager", 3, i.INSTANCE);
        Lazy lazy = c;
        ((Handler) lazy.getValue()).removeMessages(1);
        ((Handler) lazy.getValue()).sendEmptyMessage(1);
    }

    public static void f(String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("sync_status", (Integer) 1);
        h6n.a aVar = new h6n.a();
        aVar.g = str;
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.e.put("no-notify", "1");
        aVar.f = new ut4(contentValues);
        new h6n(aVar).a();
    }
}
