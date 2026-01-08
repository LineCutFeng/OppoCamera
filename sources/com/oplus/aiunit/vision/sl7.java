package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.webkit.ProxyConfig;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.n8h;
import com.oplus.gallery.foundation.database.trigger.DataOperationProcessorType;
import com.oplus.gallery.foundation.database.trigger.operator.OperationType;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.framework.datatmp.R$array;
import com.oplus.gallery.framework.datatmp.R$string;
import com.oplus.tbluniformeditor.plugins.pool.meta.profile.PluginConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: ExtUnlockCameraAlbum.kt */
@SourceDebugExtension({"SMAP\nExtUnlockCameraAlbum.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtUnlockCameraAlbum.kt\ncom/oplus/gallery/business_lib/model/data/picture/set/ExtUnlockCameraAlbum\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,511:1\n1#2:512\n*E\n"})
/* loaded from: classes8.dex */
public final class sl7 extends n8h {
    public static final Uri G = Uri.parse("content://com.oplus.gallery.database.provider.gallery/ExtUnlockCameraAlbum/cache");
    public final String A;
    public v2a C;
    public long D;
    public final Lazy F;
    public final LinkedHashMap B = new LinkedHashMap();
    public final Lazy E = LazyKt.lazy(new g(this));

    /* compiled from: ExtUnlockCameraAlbum.kt */
    /* loaded from: classes8.dex */
    public static final class a implements n8h.a {

        /* renamed from: a  reason: collision with root package name */
        public final Context f9975a;
        public String b = "datetaken DESC, _id DESC";

        /* compiled from: ExtUnlockCameraAlbum.kt */
        /* renamed from: com.oplus.aiunit.vision.sl7$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0457a extends Lambda implements Function0<String> {
            final /* synthetic */ StringBuilder $builder;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0457a(StringBuilder sb) {
                super(0);
                this.$builder = sb;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[getExternalWhere] builder: " + ((Object) this.$builder);
            }
        }

        /* compiled from: ExtUnlockCameraAlbum.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ StringBuilder $builder;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(StringBuilder sb) {
                super(0);
                this.$builder = sb;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[getWhere] builder: " + ((Object) this.$builder);
            }
        }

        public a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.f9975a = context;
        }

        public static String c(boolean z) {
            boolean z2;
            if (z) {
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 3;
                aVar.b = 1;
                aVar.f = new String[]{"_id"};
                aVar.g = "relative_path REGEXP '" + m65.c.pattern() + '\'';
                aVar.m = new ukc();
                aVar.i = "bucket_id";
                aVar.j = "_data =  MIN (_data)";
                int[] iArr = (int[]) qci.a(aVar);
                if (iArr == null) {
                    return "";
                }
                if (iArr.length == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!(!z2)) {
                    return "";
                }
                String p = m65.p("_id", ArraysKt.asList(iArr));
                Intrinsics.checkNotNullExpressionValue(p, "getExternalWhereIn(...)");
                return p;
            }
            StringBuilder sb = new StringBuilder("_id IN ( SELECT _id FROM local_media WHERE ");
            StringBuilder sb2 = new StringBuilder("media_type = 1 AND (cshot_id != 0 ) AND ");
            Pattern pattern = m65.f7057a;
            sb2.append("relative_path REGEXP \"" + m65.c.pattern() + "\"");
            sb.append(sb2.toString());
            return uyj.a(sb, " GROUP BY bucket_id HAVING _data =  MIN (_data))", "toString(...)");
        }

        public static String h(Context context) {
            boolean z;
            String str;
            boolean z2;
            String[] stringArray = context.getResources().getStringArray(R$array.model_camera_folders);
            Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
            if (stringArray.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return "";
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (String str2 : stringArray) {
                Intrinsics.checkNotNull(str2);
                if (StringsKt__StringsJVMKt.endsWith$default(str2, ProxyConfig.MATCH_ALL_SCHEMES, false, 2, null)) {
                    arrayList.add(StringsKt__StringsJVMKt.replace$default(str2, ProxyConfig.MATCH_ALL_SCHEMES, "%", false, 4, (Object) null));
                } else {
                    arrayList2.add(str2);
                }
            }
            StringBuilder sb = new StringBuilder();
            if (!arrayList.isEmpty()) {
                if (arrayList.isEmpty()) {
                    str = null;
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String str3 = (String) it.next();
                        if (sb2.length() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            sb2.append(" OR ");
                        }
                        ydo.a(sb2, "relative_path", " LIKE ", "'", str3);
                        sb2.append("'");
                    }
                    str = sb2.toString();
                }
                sb.append(str);
            }
            if (!arrayList2.isEmpty()) {
                sb.append("bucket_id IN (");
                dg2.d(arrayList2, sb, OplusEnvironment.a());
                sb.append(")");
            }
            String sb3 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(sb3, "toString(...)");
            return sb3;
        }

        @Override // com.oplus.aiunit.vision.n8h.a
        public final String a() {
            return "datetaken DESC, _id DESC";
        }

        @Override // com.oplus.aiunit.vision.kda
        public final void b(String str) {
            Intrinsics.checkNotNullParameter(str, "order");
            this.b = str;
        }

        @Override // com.oplus.aiunit.vision.kda
        public final int d() {
            return 3;
        }

        @Override // com.oplus.aiunit.vision.kda
        public final String e() {
            boolean z;
            StringBuilder sb = new StringBuilder();
            String h = h(this.f9975a);
            if (h.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                sb.append(h);
            }
            String c = c(false);
            if (!TextUtils.isEmpty(c)) {
                sb.append(" OR ");
                sb.append(c);
            }
            if (bi8.j0()) {
                kg8.c("ExtUnlockCameraAlbum", 3, new b(sb));
            }
            String sb2 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
            return sb2;
        }

        @Override // com.oplus.aiunit.vision.kda
        public final kda f(kda kda) {
            a aVar = new a(this.f9975a);
            aVar.b = this.b;
            return aVar;
        }

        @Override // com.oplus.aiunit.vision.n8h.a
        public final String g() {
            boolean z;
            StringBuilder sb = new StringBuilder("(media_type IN (1,3))");
            String h = h(this.f9975a);
            if (h.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                sb.append(" AND ");
                sb.append(h);
            }
            String c = c(true);
            if (!TextUtils.isEmpty(c)) {
                sb.append(" OR ");
                sb.append(c);
            }
            if (bi8.j0()) {
                kg8.c("ExtUnlockCameraAlbum", 3, new C0457a(sb));
            }
            String sb2 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
            return sb2;
        }

        @Override // com.oplus.aiunit.vision.kda
        public final String getOrder() {
            return this.b;
        }

        @Override // com.oplus.aiunit.vision.kda
        public final String[] getProjection() {
            String[] h0 = qwb.h0();
            Intrinsics.checkNotNullExpressionValue(h0, "getProjection(...)");
            return h0;
        }
    }

    /* compiled from: ExtUnlockCameraAlbum.kt */
    @SourceDebugExtension({"SMAP\nExtUnlockCameraAlbum.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtUnlockCameraAlbum.kt\ncom/oplus/gallery/business_lib/model/data/picture/set/ExtUnlockCameraAlbum$getIndexOfItem$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,511:1\n1#2:512\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        final /* synthetic */ int $hint;
        final /* synthetic */ fue $path;
        final /* synthetic */ sl7 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(sl7 sl7, fue fue, int i) {
            super(0);
            this.this$0 = sl7;
            this.$path = fue;
            this.$hint = i;
        }

        /* JADX WARNING: Removed duplicated region for block: B:24:0x0040 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Integer invoke() {
            /*
                r4 = this;
                com.oplus.aiunit.vision.sl7 r0 = r4.this$0
                java.util.LinkedHashMap r0 = r0.B
                com.oplus.aiunit.vision.fue r1 = r4.$path
                java.lang.Object r0 = r0.get(r1)
                java.lang.Integer r0 = (java.lang.Integer) r0
                if (r0 == 0) goto L_0x0013
                int r4 = r0.intValue()
                goto L_0x004c
            L_0x0013:
                com.oplus.aiunit.vision.sl7 r0 = r4.this$0
                com.oplus.aiunit.vision.fue r1 = r4.$path
                int r4 = r4.$hint
                com.oplus.aiunit.vision.v2a r2 = r0.C
                if (r2 == 0) goto L_0x0039
                int r2 = r2.h(r1)
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                int r3 = r2.intValue()
                if (r3 < 0) goto L_0x002d
                r3 = 1
                goto L_0x002e
            L_0x002d:
                r3 = 0
            L_0x002e:
                if (r3 == 0) goto L_0x0031
                goto L_0x0032
            L_0x0031:
                r2 = 0
            L_0x0032:
                if (r2 == 0) goto L_0x0039
                int r4 = r2.intValue()
                goto L_0x003d
            L_0x0039:
                int r4 = com.oplus.aiunit.vision.sl7.I0(r0, r1, r4)
            L_0x003d:
                java.util.LinkedHashMap r2 = r0.B
                monitor-enter(r2)
                java.lang.Integer r3 = java.lang.Integer.valueOf(r4)     // Catch: all -> 0x0051
                java.util.LinkedHashMap r0 = r0.B     // Catch: all -> 0x0051
                r0.put(r1, r3)     // Catch: all -> 0x0051
                kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0051
                monitor-exit(r2)
            L_0x004c:
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                return r4
            L_0x0051:
                r4 = move-exception
                monitor-exit(r2)
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.sl7.b.invoke():java.lang.Integer");
        }
    }

    /* compiled from: ExtUnlockCameraAlbum.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ sl7 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(sl7 sl7) {
            super(0);
            this.this$0 = sl7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[getSubMediaItem] reset cacheTotalCount from ");
            sl7 sl7 = this.this$0;
            Uri uri = sl7.G;
            return cic.a(sb, sl7.s, " to -1");
        }
    }

    /* compiled from: ExtUnlockCameraAlbum.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ sl7 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(sl7 sl7) {
            super(0);
            this.this$0 = sl7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getSubMediaItem] diff changed when querying. diffChangeTime:" + this.this$0.D;
        }
    }

    /* compiled from: ExtUnlockCameraAlbum.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ sl7 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(sl7 sl7) {
            super(0);
            this.this$0 = sl7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getSubMediaItemCount] diff changed when querying. diffChangeTime:" + this.this$0.D;
        }
    }

    /* compiled from: ExtUnlockCameraAlbum.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<a> {
        final /* synthetic */ sl7 this$0;

        /* compiled from: ExtUnlockCameraAlbum.kt */
        /* loaded from: classes8.dex */
        public static final class a implements c8a {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ sl7 f9976a;

            /* compiled from: ExtUnlockCameraAlbum.kt */
            /* renamed from: com.oplus.aiunit.vision.sl7$f$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0458a extends Lambda implements Function0<String> {
                final /* synthetic */ sl7 this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0458a(sl7 sl7) {
                    super(0);
                    this.this$0 = sl7;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[onSingleChanged] diffChangeTimeWhenQuerying:" + this.this$0.D;
                }
            }

            /* compiled from: ExtUnlockCameraAlbum.kt */
            /* loaded from: classes8.dex */
            public static final class b extends Lambda implements Function0<String> {
                final /* synthetic */ sl7 this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public b(sl7 sl7) {
                    super(0);
                    this.this$0 = sl7;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[onSingleChanged] albumDataCache:" + this.this$0.C;
                }
            }

            /* compiled from: ExtUnlockCameraAlbum.kt */
            /* loaded from: classes8.dex */
            public static final class c extends Lambda implements Function0<String> {
                public static final c INSTANCE = new c();

                public c() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "ExtUnlockCameraAlbum.onSingleChanged.updateCache";
                }
            }

            /* compiled from: ExtUnlockCameraAlbum.kt */
            /* loaded from: classes8.dex */
            public static final class d extends Lambda implements Function0<Unit> {
                final /* synthetic */ v2a $cache;
                final /* synthetic */ w35 $diffValuesSnapshot;
                final /* synthetic */ sl7 this$0;

                /* compiled from: ExtUnlockCameraAlbum.kt */
                /* renamed from: com.oplus.aiunit.vision.sl7$f$a$d$a  reason: collision with other inner class name */
                /* loaded from: classes8.dex */
                public static final class C0459a extends Lambda implements Function0<Unit> {
                    final /* synthetic */ sl7 this$0;

                    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                    public C0459a(sl7 sl7) {
                        super(0);
                        this.this$0 = sl7;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final void invoke() {
                        sl7 sl7 = this.this$0;
                        Uri uri = sl7.G;
                        sl7.getClass();
                        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.b(Dispatchers.INSTANCE), null, new tl7(sl7, null), 2, null);
                    }
                }

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public d(sl7 sl7, v2a v2a, w35 w35) {
                    super(0);
                    this.this$0 = sl7;
                    this.$cache = v2a;
                    this.$diffValuesSnapshot = w35;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    sl7 sl7 = this.this$0;
                    v2a v2a = this.$cache;
                    List<Pair<OperationType, Pair<ContentValues, ContentValues>>> list = this.$diffValuesSnapshot.b;
                    C0459a aVar = new C0459a(sl7);
                    Uri uri = sl7.G;
                    sl7.getClass();
                    Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.b(Dispatchers.INSTANCE), null, new wl7(list, aVar, v2a, null), 2, null);
                }
            }

            public a(sl7 sl7) {
                this.f9976a = sl7;
            }

            @Override // com.oplus.aiunit.vision.c8a
            public final void a(w35 w35) {
                Intrinsics.checkNotNullParameter(w35, "diffValuesSnapshot");
                Uri uri = sl7.G;
                sl7 sl7 = this.f9976a;
                if (sl7.K0() || sl7.D != 0) {
                    kg8.c("ExtUnlockCameraAlbum", 3, new b(sl7));
                    v2a v2a = sl7.C;
                    if (v2a != null) {
                        qi8.c(c.INSTANCE, new d(sl7, v2a, w35));
                        return;
                    }
                    return;
                }
                sl7.D = w35.f11538a.getFirst();
                kg8.c("ExtUnlockCameraAlbum", 3, new C0458a(sl7));
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.b(Dispatchers.INSTANCE), null, new tl7(sl7, null), 2, null);
            }

            @Override // com.oplus.aiunit.vision.c8a
            public final void e(Map<OperationType, List<Pair<ContentValues, ContentValues>>> map, boolean z) {
                Intrinsics.checkNotNullParameter(map, "diffDataMap");
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(sl7 sl7) {
            super(0);
            this.this$0 = sl7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0);
        }
    }

    /* compiled from: ExtUnlockCameraAlbum.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<a> {
        final /* synthetic */ sl7 this$0;

        /* compiled from: ExtUnlockCameraAlbum.kt */
        /* loaded from: classes8.dex */
        public static final class a extends pub {
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(String[] strArr) {
                super(strArr);
                Intrinsics.checkNotNull(strArr);
            }

            @Override // com.oplus.aiunit.vision.w2a
            public final int b(qlc qlc, ContentValues contentValues) {
                long j;
                int i;
                Intrinsics.checkNotNullParameter(qlc, "item1");
                Intrinsics.checkNotNullParameter(contentValues, "item2");
                Long asLong = contentValues.getAsLong("datetaken");
                if (asLong == null) {
                    j = 0;
                } else {
                    j = asLong.longValue();
                }
                Integer asInteger = contentValues.getAsInteger("_id");
                if (asInteger == null) {
                    i = 0;
                } else {
                    i = asInteger.intValue();
                }
                if (j <= qlc.q()) {
                    if (j >= qlc.q()) {
                        if (i <= qlc.z()) {
                            if (i >= qlc.z()) {
                                return 0;
                            }
                        }
                    }
                    return -1;
                }
                return 1;
            }

            @Override // com.oplus.aiunit.vision.w2a
            public final int d(qlc qlc, qlc qlc2) {
                Intrinsics.checkNotNullParameter(qlc, "item1");
                Intrinsics.checkNotNullParameter(qlc2, "item2");
                if (qlc2.q() <= qlc.q()) {
                    if (qlc2.q() >= qlc.q()) {
                        if (qlc2.z() <= qlc.z()) {
                            if (qlc2.z() >= qlc.z()) {
                                return 0;
                            }
                        }
                    }
                    return -1;
                }
                return 1;
            }

            /* JADX WARNING: Removed duplicated region for block: B:16:0x0032  */
            /* JADX WARNING: Removed duplicated region for block: B:35:0x0071  */
            /* JADX WARNING: Removed duplicated region for block: B:38:0x0076  */
            /* JADX WARNING: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
            @Override // com.oplus.aiunit.vision.pub
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final boolean e(android.content.ContentValues r10) {
                /*
                    r9 = this;
                    r9 = 0
                    if (r10 == 0) goto L_0x0077
                    java.lang.String r0 = "<this>"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                    java.lang.String r1 = "_data"
                    java.lang.String r2 = r10.getAsString(r1)
                    r3 = 1
                    r4 = 0
                    if (r2 == 0) goto L_0x002f
                    int r5 = r2.length()
                    if (r5 <= 0) goto L_0x001d
                    r5 = r3
                    goto L_0x001e
                L_0x001d:
                    r5 = r9
                L_0x001e:
                    if (r5 == 0) goto L_0x0021
                    goto L_0x0022
                L_0x0021:
                    r2 = r4
                L_0x0022:
                    if (r2 == 0) goto L_0x002f
                    java.util.regex.Pattern r5 = com.oplus.aiunit.vision.m65.b
                    java.util.regex.Matcher r2 = r5.matcher(r2)
                    boolean r2 = r2.find()
                    goto L_0x0030
                L_0x002f:
                    r2 = r9
                L_0x0030:
                    if (r2 != 0) goto L_0x0073
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                    java.lang.String r0 = "cshot_id"
                    java.lang.Long r0 = r10.getAsLong(r0)
                    if (r0 != 0) goto L_0x003e
                    goto L_0x0048
                L_0x003e:
                    long r5 = r0.longValue()
                    r7 = 0
                    int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                    if (r0 == 0) goto L_0x004a
                L_0x0048:
                    r0 = r3
                    goto L_0x004b
                L_0x004a:
                    r0 = r9
                L_0x004b:
                    if (r0 != 0) goto L_0x004e
                    goto L_0x006d
                L_0x004e:
                    java.lang.String r10 = r10.getAsString(r1)
                    if (r10 == 0) goto L_0x006d
                    int r0 = r10.length()
                    if (r0 <= 0) goto L_0x005c
                    r0 = r3
                    goto L_0x005d
                L_0x005c:
                    r0 = r9
                L_0x005d:
                    if (r0 == 0) goto L_0x0060
                    r4 = r10
                L_0x0060:
                    if (r4 == 0) goto L_0x006d
                    java.util.regex.Pattern r10 = com.oplus.aiunit.vision.m65.c
                    java.util.regex.Matcher r10 = r10.matcher(r4)
                    boolean r10 = r10.find()
                    goto L_0x006e
                L_0x006d:
                    r10 = r9
                L_0x006e:
                    if (r10 == 0) goto L_0x0071
                    goto L_0x0073
                L_0x0071:
                    r10 = r9
                    goto L_0x0074
                L_0x0073:
                    r10 = r3
                L_0x0074:
                    if (r10 != r3) goto L_0x0077
                    r9 = r3
                L_0x0077:
                    return r9
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.sl7.g.a.e(android.content.ContentValues):boolean");
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(sl7 sl7) {
            super(0);
            this.this$0 = sl7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            String[] strArr;
            sl7 sl7 = this.this$0;
            Uri uri = sl7.G;
            if (sl7.B() == null) {
                strArr = null;
            } else {
                strArr = sl7.B().getProjection();
            }
            return new a(strArr);
        }
    }

    static {
        Uri uri = jt8.f6042a;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sl7(Context context) {
        super(context, t1l.u0);
        Intrinsics.checkNotNullParameter(context, "context");
        String string = this.c.getResources().getString(R$string.common_camera_image_folder);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.A = string;
        Lazy lazy = LazyKt.lazy(new f(this));
        this.F = lazy;
        Context context2 = this.c;
        Intrinsics.checkNotNullExpressionValue(context2, "mApplication");
        this.y = new a(context2);
        Z(new Uri[]{G});
        qi8.d("ExtUnlockCameraAlbum.initAlbumDataCache");
        ConcurrentHashMap<String, v2a> concurrentHashMap = we0.f11662a;
        vl7 vl7 = new vl7(this);
        Intrinsics.checkNotNullParameter("ExtUnlockCameraAlbum", "key");
        Intrinsics.checkNotNullParameter(vl7, PluginConfig.XML_ATTR_CREATOR);
        v2a computeIfAbsent = we0.f11662a.computeIfAbsent("ExtUnlockCameraAlbum", new ue0(new ve0(vl7), 0));
        Intrinsics.checkNotNullExpressionValue(computeIfAbsent, "computeIfAbsent(...)");
        this.C = computeIfAbsent;
        ConcurrentHashMap<DataOperationProcessorType, ksd> concurrentHashMap2 = u35.f10630a;
        u35.b(DataOperationProcessorType.LOCAL_MEDIA_DIFF, (f.a) lazy.getValue(), true);
        qi8.g();
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String E() {
        return this.A;
    }

    @Override // com.oplus.aiunit.vision.n8h, com.oplus.aiunit.vision.wmc
    public final Uri[] F(int i, int i2) {
        if (!hh2.c) {
            return null;
        }
        return super.F(i, i2);
    }

    public final boolean K0() {
        v2a v2a = this.C;
        if (v2a == null || !v2a.g()) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x002c, code lost:
        if (r2 == null) goto L_0x002e;
     */
    @Override // com.oplus.aiunit.vision.n8h, com.oplus.aiunit.vision.wmc
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<com.oplus.aiunit.vision.qlc> M(int r11, int r12) {
        /*
            r10 = this;
            if (r12 > 0) goto L_0x0007
            java.util.List r10 = kotlin.collections.CollectionsKt.emptyList()
            return r10
        L_0x0007:
            r0 = 0
            int r11 = kotlin.ranges.RangesKt.coerceAtLeast(r11, r0)
            kotlin.ranges.IntRange r1 = new kotlin.ranges.IntRange
            int r2 = r11 + r12
            r3 = -1
            int r2 = r2 + r3
            r1.<init>(r11, r2)
            com.oplus.aiunit.vision.v2a r2 = r10.C
            r4 = 1
            if (r2 == 0) goto L_0x002e
            java.util.List r2 = r2.b(r1)
            if (r2 == 0) goto L_0x002e
            r5 = r2
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            r5 = r5 ^ r4
            if (r5 == 0) goto L_0x002b
            goto L_0x002c
        L_0x002b:
            r2 = 0
        L_0x002c:
            if (r2 != 0) goto L_0x008f
        L_0x002e:
            r5 = 0
            r10.D = r5
            java.util.List r2 = super.M(r11, r12)
            java.lang.String r11 = "ExtUnlockCameraAlbum.getSubMediaItem.updateCache"
            com.oplus.aiunit.vision.qi8.d(r11)
            boolean r11 = r10.K0()
            r12 = 3
            java.lang.String r7 = "ExtUnlockCameraAlbum"
            if (r11 != 0) goto L_0x0061
            long r8 = r10.D
            int r11 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r11 <= 0) goto L_0x0055
            long r5 = java.lang.System.currentTimeMillis()
            long r8 = r10.D
            int r11 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r11 <= 0) goto L_0x0055
            r0 = r4
        L_0x0055:
            if (r0 != 0) goto L_0x0058
            goto L_0x0061
        L_0x0058:
            com.oplus.aiunit.vision.sl7$d r11 = new com.oplus.aiunit.vision.sl7$d
            r11.<init>(r10)
            com.oplus.aiunit.vision.kg8.c(r7, r12, r11)
            goto L_0x0087
        L_0x0061:
            com.oplus.aiunit.vision.v2a r11 = r10.C
            if (r11 == 0) goto L_0x006b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            r11.e(r2, r1)
        L_0x006b:
            int r11 = com.oplus.aiunit.vision.w65.k(r1)
            int r0 = r2.size()
            if (r11 == r0) goto L_0x0087
            com.oplus.aiunit.vision.sl7$c r11 = new com.oplus.aiunit.vision.sl7$c
            r11.<init>(r10)
            com.oplus.aiunit.vision.kg8.H(r7, r12, r11)
            r10.E0(r3, r3, r3)
            com.oplus.aiunit.vision.v2a r10 = r10.C
            if (r10 == 0) goto L_0x0087
            r10.i(r3)
        L_0x0087:
            com.oplus.aiunit.vision.qi8.g()
            java.lang.String r10 = "let(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r10)
        L_0x008f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.sl7.M(int, int):java.util.List");
    }

    @Override // com.oplus.aiunit.vision.n8h, com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "ExtUnlockCameraAlbum";
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc, com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final long h() {
        return 1029;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0021, code lost:
        if (r3 != false) goto L_0x0025;
     */
    @Override // com.oplus.aiunit.vision.shc
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int n0(boolean r8) {
        /*
            r7 = this;
            int r0 = r7.s
            r1 = 0
            if (r0 >= 0) goto L_0x008c
            boolean r0 = r7.K0()
            r2 = 1
            if (r0 == 0) goto L_0x0024
            com.oplus.aiunit.vision.v2a r0 = r7.C
            if (r0 == 0) goto L_0x0024
            int r0 = r0.getItemCount()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r3 = r0.intValue()
            if (r3 < 0) goto L_0x0020
            r3 = r2
            goto L_0x0021
        L_0x0020:
            r3 = r1
        L_0x0021:
            if (r3 == 0) goto L_0x0024
            goto L_0x0025
        L_0x0024:
            r0 = 0
        L_0x0025:
            if (r0 == 0) goto L_0x0043
            int r8 = r0.intValue()
            com.oplus.aiunit.vision.v2a r0 = r7.C
            if (r0 == 0) goto L_0x0034
            int r0 = r0.a()
            goto L_0x0035
        L_0x0034:
            r0 = r1
        L_0x0035:
            com.oplus.aiunit.vision.v2a r2 = r7.C
            if (r2 == 0) goto L_0x003e
            int r2 = r2.c()
            goto L_0x003f
        L_0x003e:
            r2 = r1
        L_0x003f:
            r7.E0(r8, r0, r2)
            goto L_0x008c
        L_0x0043:
            r3 = 0
            r7.D = r3
            super.n0(r8)
            boolean r8 = r7.K0()
            if (r8 != 0) goto L_0x0071
            long r5 = r7.D
            int r8 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r8 <= 0) goto L_0x0061
            long r3 = java.lang.System.currentTimeMillis()
            long r5 = r7.D
            int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r8 <= 0) goto L_0x0061
            goto L_0x0062
        L_0x0061:
            r2 = r1
        L_0x0062:
            if (r2 != 0) goto L_0x0065
            goto L_0x0071
        L_0x0065:
            com.oplus.aiunit.vision.sl7$e r8 = new com.oplus.aiunit.vision.sl7$e
            r8.<init>(r7)
            java.lang.String r0 = "ExtUnlockCameraAlbum"
            r2 = 3
            com.oplus.aiunit.vision.kg8.c(r0, r2, r8)
            goto L_0x008c
        L_0x0071:
            com.oplus.aiunit.vision.v2a r8 = r7.C
            if (r8 == 0) goto L_0x007a
            int r0 = r7.s
            r8.i(r0)
        L_0x007a:
            com.oplus.aiunit.vision.v2a r8 = r7.C
            if (r8 == 0) goto L_0x0083
            int r0 = r7.t
            r8.f(r0)
        L_0x0083:
            com.oplus.aiunit.vision.v2a r8 = r7.C
            if (r8 == 0) goto L_0x008c
            int r0 = r7.u
            r8.j(r0)
        L_0x008c:
            int r7 = r7.s
            int r7 = kotlin.ranges.RangesKt.coerceAtLeast(r7, r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.sl7.n0(boolean):int");
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String u(boolean z) {
        Pattern pattern = m65.f7057a;
        Intrinsics.checkNotNullExpressionValue(" CASE  WHEN (datetaken IS NOT NULL AND datetaken > 0 ) THEN datetaken ELSE date_modified * 1000 END DESC, local_media._id DESC", "getOrderClauseUnLockCamera(...)");
        return " CASE  WHEN (datetaken IS NOT NULL AND datetaken > 0 ) THEN datetaken ELSE date_modified * 1000 END DESC, local_media._id DESC";
    }

    @Override // com.oplus.aiunit.vision.shc
    public final void w0() {
        super.w0();
        synchronized (this.B) {
            this.B.clear();
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.n8h, com.oplus.aiunit.vision.wmc
    public final int x(fue fue, int i) {
        Intrinsics.checkNotNullParameter(fue, "path");
        return ((Number) qi8.b("ExtUnlockCameraAlbum.getIndexOfItem", new b(this, fue, i))).intValue();
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final int z(int i, fue fue) {
        Intrinsics.checkNotNullParameter(fue, "path");
        return ((Number) qi8.b("ExtUnlockCameraAlbum.getIndexOfItemHighPerformance", new ul7(this, fue, i))).intValue();
    }
}
