package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.gallery.foundation.database.trigger.operator.OperationType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.UnaryOperator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.LongRange;
import org.apache.commons.io.FilenameUtils;

/* compiled from: TableMonitor.kt */
@SourceDebugExtension({"SMAP\nTableMonitor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TableMonitor.kt\ncom/oplus/gallery/foundation/database/trigger/monitor/TableMonitor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,502:1\n1855#2,2:503\n1855#2,2:505\n1855#2:507\n1856#2:509\n1855#2,2:510\n1855#2,2:512\n1#3:508\n*S KotlinDebug\n*F\n+ 1 TableMonitor.kt\ncom/oplus/gallery/foundation/database/trigger/monitor/TableMonitor\n*L\n142#1:503,2\n273#1:505,2\n343#1:507\n343#1:509\n424#1:510,2\n451#1:512,2\n*E\n"})
/* loaded from: classes9.dex */
public abstract class mrl implements yna, boa {
    public static final boolean g = fo7.h("debug.gallery.DataDiffProcessor", false);

    /* renamed from: a  reason: collision with root package name */
    public final v35 f7306a = new v35();
    public final Lazy b = LazyKt.lazy(new h(this));
    public final Lazy c = LazyKt.lazy(new e(this));
    public final Lazy d = LazyKt.lazy(new d(this));
    public final Lazy e = LazyKt.lazy(new f(this));
    public final Lazy f = LazyKt.lazy(new g(this));

    /* compiled from: TableMonitor.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f7307a;

        static {
            int[] iArr = new int[OperationType.values().length];
            try {
                iArr[OperationType.INSERT_LOCAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OperationType.DELETE_LOCAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OperationType.UPDATE_LOCAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f7307a = iArr;
        }
    }

    /* compiled from: TableMonitor.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[createCustomFunction]";
        }
    }

    /* compiled from: TableMonitor.kt */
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
            StringBuilder sb = new StringBuilder("createTrigger, cost time=");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: TableMonitor.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ mrl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(mrl mrl) {
            super(0);
            this.this$0 = mrl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return mrl.d(this.this$0, EventType.CityFenceExtra.BUNDLE_KEY_OLD);
        }
    }

    /* compiled from: TableMonitor.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ mrl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(mrl mrl) {
            super(0);
            this.this$0 = mrl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return mrl.d(this.this$0, EventType.CityFenceExtra.BUNDLE_KEY_NEW);
        }
    }

    /* compiled from: TableMonitor.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ mrl this$0;

        /* compiled from: TableMonitor.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ String $this_apply;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str) {
                super(0);
                this.$this_apply = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "customRowFieldsDelete debug only, custom row fields: " + this.$this_apply;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(mrl mrl) {
            super(0);
            this.this$0 = mrl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder();
            mrl mrl = this.this$0;
            boolean z = mrl.g;
            sb.append((String) mrl.c.getValue());
            sb.append("||'::'||");
            sb.append((String) this.this$0.d.getValue());
            String sb2 = sb.toString();
            mrl mrl2 = this.this$0;
            if (mrl.g) {
                kg8.c(mrl2.k(), 3, new a(sb2));
            }
            return sb2;
        }
    }

    /* compiled from: TableMonitor.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<a> {
        final /* synthetic */ mrl this$0;

        /* compiled from: TableMonitor.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Handler {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ mrl f7308a;

            /* compiled from: TableMonitor.kt */
            /* renamed from: com.oplus.aiunit.vision.mrl$g$a$a  reason: collision with other inner class name */
            /* loaded from: classes9.dex */
            public static final class C0336a extends Lambda implements Function0<String> {
                final /* synthetic */ Triple<Long, Long, List<Triple<OperationType, String, Long>>> $diffs;

                /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.Triple<java.lang.Long, java.lang.Long, ? extends java.util.List<kotlin.Triple<com.oplus.gallery.foundation.database.trigger.operator.OperationType, java.lang.String, java.lang.Long>>> */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0336a(Triple<Long, Long, ? extends List<Triple<OperationType, String, Long>>> triple) {
                    super(0);
                    this.$diffs = triple;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[handleMessage] process,diffsCost=" + (this.$diffs.getSecond().longValue() - this.$diffs.getFirst().longValue()) + ",createT=" + this.$diffs.getFirst().longValue();
                }
            }

            /* compiled from: TableMonitor.kt */
            @SourceDebugExtension({"SMAP\nTableMonitor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TableMonitor.kt\ncom/oplus/gallery/foundation/database/trigger/monitor/TableMonitor$diffParseHandler$2$1$handleMessage$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,502:1\n1855#2,2:503\n*S KotlinDebug\n*F\n+ 1 TableMonitor.kt\ncom/oplus/gallery/foundation/database/trigger/monitor/TableMonitor$diffParseHandler$2$1$handleMessage$2\n*L\n91#1:503,2\n*E\n"})
            /* loaded from: classes9.dex */
            public static final class b extends Lambda implements Function0<Unit> {
                final /* synthetic */ w35 $values;
                final /* synthetic */ mrl this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public b(mrl mrl, w35 w35) {
                    super(0);
                    this.this$0 = mrl;
                    this.$values = w35;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    ArrayList<zna> g = this.this$0.g();
                    w35 w35 = this.$values;
                    for (zna zna : g) {
                        zna.a(w35);
                    }
                }
            }

            /* compiled from: TableMonitor.kt */
            /* loaded from: classes9.dex */
            public static final class c extends Lambda implements Function0<w35> {
                final /* synthetic */ Triple<Long, Long, List<Triple<OperationType, String, Long>>> $diffs;
                final /* synthetic */ mrl this$0;

                /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.Triple<java.lang.Long, java.lang.Long, ? extends java.util.List<kotlin.Triple<com.oplus.gallery.foundation.database.trigger.operator.OperationType, java.lang.String, java.lang.Long>>> */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public c(mrl mrl, Triple<Long, Long, ? extends List<Triple<OperationType, String, Long>>> triple) {
                    super(0);
                    this.this$0 = mrl;
                    this.$diffs = triple;
                }

                @Override // kotlin.jvm.functions.Function0
                public final w35 invoke() {
                    mrl mrl = this.this$0;
                    Triple<Long, Long, List<Triple<OperationType, String, Long>>> triple = this.$diffs;
                    int f = mrl.f();
                    List<Pair<String, String>> h = this.this$0.h();
                    Intrinsics.checkNotNullParameter(triple, "diffInfo");
                    Intrinsics.checkNotNullParameter(h, "projections");
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = triple.getThird().iterator();
                    while (it.hasNext()) {
                        Triple triple2 = (Triple) it.next();
                        int i = a.f7307a[((OperationType) triple2.getFirst()).ordinal()];
                        boolean z = mrl.g;
                        Pair pair = null;
                        boolean z2 = false;
                        if (i == 1) {
                            String str = (String) triple2.getSecond();
                            List b = yj3.b("::", str, f);
                            if (b.size() != f) {
                                kg8.s(mrl.k(), 3, null, new rrl(b), 4);
                            } else {
                                ContentValues m = mrl.m(0, "insert", b, h);
                                if (m != null) {
                                    if (z) {
                                        kg8.c(mrl.k(), 3, new srl(m));
                                    }
                                    pair = new Pair(OperationType.INSERT_LOCAL, new Pair(m, null));
                                } else {
                                    kg8.s(mrl.k(), 3, null, new trl(b, str), 4);
                                }
                            }
                            if (pair != null) {
                                arrayList.add(pair);
                            }
                        } else if (i == 2) {
                            String str2 = (String) triple2.getSecond();
                            Long l = (Long) triple2.getThird();
                            List b2 = yj3.b("::", str2, f);
                            if (b2.size() != f) {
                                kg8.s(mrl.k(), 3, null, new orl(b2), 4);
                            } else {
                                ContentValues m2 = mrl.m(0, IndexProtocol.METHOD_DELETE, b2, h);
                                if (m2 != null) {
                                    if (l != null) {
                                        m2.put("opRowTime", Long.valueOf(l.longValue()));
                                    }
                                    if (z) {
                                        kg8.c(mrl.k(), 3, new prl(m2));
                                    }
                                    pair = new Pair(OperationType.DELETE_LOCAL, new Pair(m2, null));
                                } else {
                                    kg8.s(mrl.k(), 3, null, new qrl(b2, str2), 4);
                                }
                            }
                            if (pair != null) {
                                arrayList.add(pair);
                            }
                        } else if (i == 3) {
                            String str3 = (String) triple2.getSecond();
                            int i2 = f + f;
                            List b3 = yj3.b("::", str3, i2);
                            if (b3.size() != i2) {
                                kg8.s(mrl.k(), 3, null, new url(b3), 4);
                            } else {
                                ContentValues m3 = mrl.m(0, EventType.CityFenceExtra.BUNDLE_KEY_NEW, b3, h);
                                if (m3 == null) {
                                    kg8.s(mrl.k(), 3, null, new yrl(b3, str3), 4);
                                } else {
                                    ContentValues m4 = mrl.m(i2 / 2, EventType.CityFenceExtra.BUNDLE_KEY_OLD, b3, h);
                                    if (m4 == null) {
                                        kg8.s(mrl.k(), 3, null, new zrl(b3, str3), 4);
                                    } else {
                                        Iterator<T> it2 = h.iterator();
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                z2 = true;
                                                break;
                                            }
                                            String str4 = (String) ((Pair) it2.next()).component1();
                                            if (!Intrinsics.areEqual(m3.get(str4), m4.get(str4))) {
                                                if (z) {
                                                    kg8.c(mrl.k(), 3, new nrl(str4, m3, m4));
                                                }
                                            }
                                        }
                                        if (!z2) {
                                            if (z) {
                                                kg8.c(mrl.k(), 3, new wrl(m3));
                                                kg8.c(mrl.k(), 3, new xrl(m4));
                                            }
                                            pair = new Pair(OperationType.UPDATE_LOCAL, new Pair(m3, m4));
                                        } else if (z) {
                                            kg8.c(mrl.k(), 3, vrl.INSTANCE);
                                        }
                                    }
                                }
                            }
                            if (pair != null) {
                                arrayList.add(pair);
                            }
                        }
                    }
                    return new w35(arrayList, new LongRange(triple.getFirst().longValue(), triple.getSecond().longValue()));
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(mrl mrl, Looper looper) {
                super(looper);
                this.f7308a = mrl;
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                Triple triple;
                Triple triple2;
                Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
                v35 v35 = this.f7308a.f7306a;
                if (v35.f11080a.isEmpty()) {
                    triple = null;
                } else {
                    synchronized (v35.b) {
                        triple2 = new Triple(Long.valueOf(v35.c), Long.valueOf(System.currentTimeMillis()), v35.f11080a);
                        v35.f11080a = new ArrayList();
                        v35.c = 0;
                    }
                    triple = triple2;
                }
                if (triple != null) {
                    kg8.c(this.f7308a.k(), 3, new C0336a(triple));
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.f7308a.k());
                    sb.append(".getDiff.");
                    qi8.b(this.f7308a.k() + ".processDiff", new b(this.f7308a, (w35) qi8.b(dic.a((List) triple.getThird(), sb), new c(this.f7308a, triple))));
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(mrl mrl) {
            super(0);
            this.this$0 = mrl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0, ((HandlerThread) this.this$0.b.getValue()).getLooper());
        }
    }

    /* compiled from: TableMonitor.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<HandlerThread> {
        final /* synthetic */ mrl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(mrl mrl) {
            super(0);
            this.this$0 = mrl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final HandlerThread invoke() {
            HandlerThread handlerThread = new HandlerThread(this.this$0.k(), -19);
            handlerThread.start();
            return handlerThread;
        }
    }

    public mrl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        u7n u7n = u7n.f10691a;
        Uri uri = jt8.b;
        Intrinsics.checkNotNullExpressionValue(uri, "getLocalContentUri(...)");
        fsl fsl = new fsl(this);
        u7n.getClass();
        u7n.d(uri, fsl);
        et4.a(context, j(), true, new gsl(new Handler(context.getMainLooper()), this));
    }

    public static final String d(mrl mrl, String str) {
        StringBuilder sb = new StringBuilder();
        Iterator<T> it = mrl.h().iterator();
        boolean z = true;
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            String str2 = (String) pair.component1();
            String str3 = (String) pair.component2();
            if (!z) {
                sb.append("||'::'||");
            } else {
                z = false;
            }
            switch (str3.hashCode()) {
                case -845781408:
                    if (str3.equals("ifLongNull")) {
                        String str4 = str + FilenameUtils.EXTENSION_SEPARATOR + str2;
                        Intrinsics.checkNotNullParameter(str4, "column");
                        sb.append("ifnull(" + str4 + ", 0)");
                        break;
                    } else {
                        sb.append(str + FilenameUtils.EXTENSION_SEPARATOR + str2);
                        break;
                    }
                case 195904057:
                    if (str3.equals("ifIntNull")) {
                        String str4 = str + FilenameUtils.EXTENSION_SEPARATOR + str2;
                        Intrinsics.checkNotNullParameter(str4, "column");
                        sb.append("ifnull(" + str4 + ", 0)");
                        break;
                    } else {
                        sb.append(str + FilenameUtils.EXTENSION_SEPARATOR + str2);
                        break;
                    }
                case 224994449:
                    if (str3.equals("ifTextNull")) {
                        String str5 = str + FilenameUtils.EXTENSION_SEPARATOR + str2;
                        Intrinsics.checkNotNullParameter(str5, "column");
                        sb.append("ifnull(" + str5 + ", '')");
                        break;
                    } else {
                        sb.append(str + FilenameUtils.EXTENSION_SEPARATOR + str2);
                        break;
                    }
                case 540429813:
                    if (str3.equals("ifDoubleNull")) {
                        String str6 = str + FilenameUtils.EXTENSION_SEPARATOR + str2;
                        Intrinsics.checkNotNullParameter(str6, "column");
                        sb.append("ifnull(" + str6 + ", 0.0)");
                        break;
                    } else {
                        sb.append(str + FilenameUtils.EXTENSION_SEPARATOR + str2);
                        break;
                    }
                default:
                    sb.append(str + FilenameUtils.EXTENSION_SEPARATOR + str2);
                    break;
            }
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    @Override // com.oplus.aiunit.vision.yna
    public final void a(SQLiteDatabase sQLiteDatabase) {
        Intrinsics.checkNotNullParameter(sQLiteDatabase, "db");
        kg8.c(k(), 3, b.INSTANCE);
        sQLiteDatabase.setCustomScalarFunction(e(0), new UnaryOperator() { // from class: com.oplus.aiunit.vision.krl
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                String str = (String) obj;
                mrl mrl = mrl.this;
                Intrinsics.checkNotNullParameter(mrl, "this$0");
                if (str == null) {
                    kg8.H(mrl.k(), 3, dsl.INSTANCE);
                    return null;
                }
                mrl.f7306a.a(OperationType.INSERT_LOCAL, str);
                return null;
            }
        });
        sQLiteDatabase.setCustomScalarFunction(e(1), new UnaryOperator() { // from class: com.oplus.aiunit.vision.jrl
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                String str = (String) obj;
                mrl mrl = mrl.this;
                Intrinsics.checkNotNullParameter(mrl, "this$0");
                if (str == null) {
                    kg8.H(mrl.k(), 3, csl.INSTANCE);
                    return null;
                }
                mrl.f7306a.a(OperationType.DELETE_LOCAL, str);
                return null;
            }
        });
        sQLiteDatabase.setCustomScalarFunction(e(2), new UnaryOperator() { // from class: com.oplus.aiunit.vision.lrl
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                String str = (String) obj;
                mrl mrl = mrl.this;
                Intrinsics.checkNotNullParameter(mrl, "this$0");
                if (str == null) {
                    kg8.H(mrl.k(), 3, esl.INSTANCE);
                    return null;
                }
                mrl.f7306a.a(OperationType.UPDATE_LOCAL, str);
                return null;
            }
        });
    }

    @Override // com.oplus.aiunit.vision.yna
    public final void b(SQLiteDatabase sQLiteDatabase) {
        Intrinsics.checkNotNullParameter(sQLiteDatabase, "db");
        long currentTimeMillis = System.currentTimeMillis();
        sQLiteDatabase.execSQL("DROP TRIGGER IF EXISTS  " + l(0) + ' ');
        sQLiteDatabase.execSQL("DROP TRIGGER IF EXISTS  " + l(1) + ' ');
        sQLiteDatabase.execSQL("DROP TRIGGER IF EXISTS  " + l(2) + ' ');
        sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS  " + l(0) + "  AFTER INSERT ON " + i() + " FOR EACH ROW  BEGIN  SELECT " + e(0) + '(' + ((String) this.c.getValue()) + "); END");
        sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS  " + l(1) + "  AFTER DELETE ON " + i() + " FOR EACH ROW  BEGIN  SELECT " + e(1) + '(' + ((String) this.d.getValue()) + "); END");
        sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS  " + l(2) + "  AFTER UPDATE ON " + i() + " FOR EACH ROW  BEGIN  SELECT " + e(2) + '(' + ((String) this.e.getValue()) + "); END");
        kg8.c(k(), 3, new c(currentTimeMillis));
    }

    @Override // com.oplus.aiunit.vision.boa
    public final void c(int i, Bundle bundle) {
        for (zna zna : g()) {
            if (zna instanceof aoa) {
                ((aoa) zna).b(i, bundle);
            }
        }
    }

    public abstract String e(int i);

    public abstract int f();

    public abstract ArrayList g();

    public abstract List<Pair<String, String>> h();

    public abstract String i();

    public abstract Uri j();

    public abstract String k();

    public abstract String l(int i);

    /* JADX WARNING: Removed duplicated region for block: B:26:0x0081 A[Catch: all -> 0x011e, TryCatch #0 {all -> 0x011e, blocks: (B:3:0x0014, B:4:0x0021, B:6:0x0027, B:7:0x003e, B:9:0x0043, B:12:0x004d, B:15:0x0057, B:18:0x0061, B:21:0x006b, B:24:0x0075, B:26:0x0081, B:29:0x0092, B:30:0x009b, B:33:0x00a5, B:35:0x00b1, B:38:0x00c2, B:39:0x00ca, B:42:0x00d3, B:43:0x00dd, B:46:0x00e6, B:48:0x00f2, B:51:0x0103, B:52:0x010d), top: B:60:0x0014 }] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x008f  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0092 A[Catch: all -> 0x011e, TryCatch #0 {all -> 0x011e, blocks: (B:3:0x0014, B:4:0x0021, B:6:0x0027, B:7:0x003e, B:9:0x0043, B:12:0x004d, B:15:0x0057, B:18:0x0061, B:21:0x006b, B:24:0x0075, B:26:0x0081, B:29:0x0092, B:30:0x009b, B:33:0x00a5, B:35:0x00b1, B:38:0x00c2, B:39:0x00ca, B:42:0x00d3, B:43:0x00dd, B:46:0x00e6, B:48:0x00f2, B:51:0x0103, B:52:0x010d), top: B:60:0x0014 }] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00b1 A[Catch: all -> 0x011e, TryCatch #0 {all -> 0x011e, blocks: (B:3:0x0014, B:4:0x0021, B:6:0x0027, B:7:0x003e, B:9:0x0043, B:12:0x004d, B:15:0x0057, B:18:0x0061, B:21:0x006b, B:24:0x0075, B:26:0x0081, B:29:0x0092, B:30:0x009b, B:33:0x00a5, B:35:0x00b1, B:38:0x00c2, B:39:0x00ca, B:42:0x00d3, B:43:0x00dd, B:46:0x00e6, B:48:0x00f2, B:51:0x0103, B:52:0x010d), top: B:60:0x0014 }] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00bf  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00c2 A[Catch: all -> 0x011e, TryCatch #0 {all -> 0x011e, blocks: (B:3:0x0014, B:4:0x0021, B:6:0x0027, B:7:0x003e, B:9:0x0043, B:12:0x004d, B:15:0x0057, B:18:0x0061, B:21:0x006b, B:24:0x0075, B:26:0x0081, B:29:0x0092, B:30:0x009b, B:33:0x00a5, B:35:0x00b1, B:38:0x00c2, B:39:0x00ca, B:42:0x00d3, B:43:0x00dd, B:46:0x00e6, B:48:0x00f2, B:51:0x0103, B:52:0x010d), top: B:60:0x0014 }] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00f2 A[Catch: all -> 0x011e, TryCatch #0 {all -> 0x011e, blocks: (B:3:0x0014, B:4:0x0021, B:6:0x0027, B:7:0x003e, B:9:0x0043, B:12:0x004d, B:15:0x0057, B:18:0x0061, B:21:0x006b, B:24:0x0075, B:26:0x0081, B:29:0x0092, B:30:0x009b, B:33:0x00a5, B:35:0x00b1, B:38:0x00c2, B:39:0x00ca, B:42:0x00d3, B:43:0x00dd, B:46:0x00e6, B:48:0x00f2, B:51:0x0103, B:52:0x010d), top: B:60:0x0014 }] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0100  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0103 A[Catch: all -> 0x011e, TryCatch #0 {all -> 0x011e, blocks: (B:3:0x0014, B:4:0x0021, B:6:0x0027, B:7:0x003e, B:9:0x0043, B:12:0x004d, B:15:0x0057, B:18:0x0061, B:21:0x006b, B:24:0x0075, B:26:0x0081, B:29:0x0092, B:30:0x009b, B:33:0x00a5, B:35:0x00b1, B:38:0x00c2, B:39:0x00ca, B:42:0x00d3, B:43:0x00dd, B:46:0x00e6, B:48:0x00f2, B:51:0x0103, B:52:0x010d), top: B:60:0x0014 }] */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0119 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0119 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0119 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.content.ContentValues m(int r10, java.lang.String r11, java.util.List r12, java.util.List r13) {
        /*
        // Method dump skipped, instructions count: 342
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.mrl.m(int, java.lang.String, java.util.List, java.util.List):android.content.ContentValues");
    }
}
