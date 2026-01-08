package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.gallery.foundation.database.trigger.operator.OperationType;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* compiled from: AlbumDataCache.kt */
@SourceDebugExtension({"SMAP\nAlbumDataCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumDataCache.kt\ncom/oplus/gallery/business_lib/model/data/picture/set/AlbumDataCache\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,492:1\n1855#2,2:493\n1855#2,2:495\n350#2,7:497\n350#2,7:505\n350#2,7:512\n1855#2,2:519\n1#3:504\n*S KotlinDebug\n*F\n+ 1 AlbumDataCache.kt\ncom/oplus/gallery/business_lib/model/data/picture/set/AlbumDataCache\n*L\n153#1:493,2\n167#1:495,2\n233#1:497,7\n420#1:505,7\n435#1:512,7\n457#1:519,2\n*E\n"})
/* loaded from: classes8.dex */
public final class je0 implements v2a {
    public static final boolean g = fo7.h("debug.gallery.album.datacache", false);

    /* renamed from: a  reason: collision with root package name */
    public final w2a f5856a;
    public final int b = 1000;
    public final int c = (int) (((float) 1000) * 1.1f);
    public final gu2 d = new gu2(1000, "ExtUnlockCameraAlbum", 252);
    public final Lazy e = LazyKt.lazy(ne0.INSTANCE);
    public final LinkedHashMap f = new LinkedHashMap();

    /* compiled from: AlbumDataCache.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f5857a;

        static {
            int[] iArr = new int[OperationType.values().length];
            try {
                iArr[OperationType.DELETE_LOCAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OperationType.UPDATE_LOCAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OperationType.INSERT_LOCAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f5857a = iArr;
        }
    }

    /* compiled from: AlbumDataCache.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ je0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(je0 je0) {
            super(0);
            this.this$0 = je0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[deleteItem] cache invalid for " + this.this$0.d;
        }
    }

    /* compiled from: AlbumDataCache.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[deleteItem] ignore by not found delete index";
        }
    }

    /* compiled from: AlbumDataCache.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;
        final /* synthetic */ je0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(je0 je0, long j) {
            super(0);
            this.this$0 = je0;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[deleteItem] ");
            sb.append(this.this$0.d);
            sb.append(" cost time=");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: AlbumDataCache.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ int $index;
        final /* synthetic */ fue $path;
        final /* synthetic */ je0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(fue fue, int i, je0 je0) {
            super(0);
            this.$path = fue;
            this.$index = i;
            this.this$0 = je0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getIndexOfItem] hit cache for path:" + this.$path + " index:" + this.$index + ' ' + this.this$0.d;
        }
    }

    /* compiled from: AlbumDataCache.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ IntRange $range;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(IntRange intRange) {
            super(0);
            this.$range = intRange;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getItems] request range invalid! " + this.$range;
        }
    }

    /* compiled from: AlbumDataCache.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ je0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(je0 je0) {
            super(0);
            this.this$0 = je0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getItems] cache invalid for " + this.this$0.d;
        }
    }

    /* compiled from: AlbumDataCache.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ IntRange $range;
        final /* synthetic */ je0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(IntRange intRange, je0 je0) {
            super(0);
            this.$range = intRange;
            this.this$0 = je0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getItems] found range:" + this.$range + " for " + this.this$0.d;
        }
    }

    /* compiled from: AlbumDataCache.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ IntRange $range;
        final /* synthetic */ je0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(IntRange intRange, je0 je0) {
            super(0);
            this.$range = intRange;
            this.this$0 = je0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getItems] not found range:" + this.$range + " for " + this.this$0.d;
        }
    }

    /* compiled from: AlbumDataCache.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ je0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(je0 je0) {
            super(0);
            this.this$0 = je0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setItemCount] " + this.this$0.d;
        }
    }

    /* compiled from: AlbumDataCache.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ je0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(je0 je0) {
            super(0);
            this.this$0 = je0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setItems-values] cache invalid for " + this.this$0.d;
        }
    }

    /* compiled from: AlbumDataCache.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ Pair<ContentValues, ContentValues> $valueChangedPair;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(Pair<ContentValues, ContentValues> pair) {
            super(0);
            this.$valueChangedPair = pair;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setItems-values] decideOperation first: " + this.$valueChangedPair.getFirst() + " second: " + this.$valueChangedPair.getSecond();
        }
    }

    /* compiled from: AlbumDataCache.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ OperationType $opType;
        final /* synthetic */ long $startTime;
        final /* synthetic */ je0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(long j, OperationType operationType, je0 je0) {
            super(0);
            this.$startTime = j;
            this.$opType = operationType;
            this.this$0 = je0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[setItems-values] decideOperation cost time=");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            edo.a(j, sb, " opType: ");
            sb.append(this.$opType);
            sb.append(' ');
            sb.append(this.this$0.d);
            return sb.toString();
        }
    }

    /* compiled from: AlbumDataCache.kt */
    /* loaded from: classes8.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;
        final /* synthetic */ je0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(long j, je0 je0) {
            super(0);
            this.$startTime = j;
            this.this$0 = je0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[setItems-values] cost time=");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            sb.append(System.currentTimeMillis() - j);
            sb.append(' ');
            sb.append(this.this$0.d);
            return sb.toString();
        }
    }

    /* compiled from: AlbumDataCache.kt */
    /* loaded from: classes8.dex */
    public static final class o extends Lambda implements Function0<String> {
        public static final o INSTANCE = new o();

        public o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setItems-values] decideOperation Non-current album data!";
        }
    }

    /* compiled from: AlbumDataCache.kt */
    /* loaded from: classes8.dex */
    public static final class p extends Lambda implements Function0<String> {
        final /* synthetic */ int $removeCount;
        final /* synthetic */ je0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(int i, je0 je0) {
            super(0);
            this.$removeCount = i;
            this.this$0 = je0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[trimCache] remove last " + this.$removeCount + " items <<< " + this.this$0.d;
        }
    }

    /* compiled from: AlbumDataCache.kt */
    /* loaded from: classes8.dex */
    public static final class q extends Lambda implements Function0<String> {
        final /* synthetic */ long $cShotID;
        final /* synthetic */ je0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(long j, je0 je0) {
            super(0);
            this.$cShotID = j;
            this.this$0 = je0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateCShotCovers] cShotID:" + this.$cShotID + " cShotCovers:" + this.this$0.f.size() + ' ' + this.this$0.f.containsKey(Long.valueOf(this.$cShotID));
        }
    }

    /* compiled from: AlbumDataCache.kt */
    /* loaded from: classes8.dex */
    public static final class r extends Lambda implements Function0<String> {
        public static final r INSTANCE = new r();

        public r() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateCShotCovers] update cache item";
        }
    }

    /* compiled from: AlbumDataCache.kt */
    /* loaded from: classes8.dex */
    public static final class s extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $shouldFilter;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(boolean z) {
            super(0);
            this.$shouldFilter = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateOrInsertItem] return=" + this.$shouldFilter;
        }
    }

    /* compiled from: AlbumDataCache.kt */
    /* loaded from: classes8.dex */
    public static final class t extends Lambda implements Function0<String> {
        final /* synthetic */ je0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(je0 je0) {
            super(0);
            this.this$0 = je0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateOrInsertItem] " + this.this$0.d;
        }
    }

    /* compiled from: AlbumDataCache.kt */
    @SourceDebugExtension({"SMAP\nAlbumDataCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumDataCache.kt\ncom/oplus/gallery/business_lib/model/data/picture/set/AlbumDataCache$updateOrInsertItem$shouldFilter$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,492:1\n1#2:493\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class u extends Lambda implements Function0<qlc> {
        final /* synthetic */ Ref.ObjectRef<qlc> $mediaItem;
        final /* synthetic */ ContentValues $values;
        final /* synthetic */ je0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u(Ref.ObjectRef<qlc> objectRef, je0 je0, ContentValues contentValues) {
            super(0);
            this.$mediaItem = objectRef;
            this.this$0 = je0;
            this.$values = contentValues;
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [T, com.oplus.aiunit.vision.qlc, com.oplus.aiunit.vision.qwb] */
        /* JADX WARNING: Unknown variable types count: 1 */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.oplus.aiunit.vision.qlc invoke() {
            /*
                r2 = this;
                kotlin.jvm.internal.Ref$ObjectRef<com.oplus.aiunit.vision.qlc> r0 = r2.$mediaItem
                T r0 = r0.element
                com.oplus.aiunit.vision.qlc r0 = (com.oplus.aiunit.vision.qlc) r0
                if (r0 != 0) goto L_0x0016
                com.oplus.aiunit.vision.je0 r0 = r2.this$0
                com.oplus.aiunit.vision.w2a r0 = r0.f5856a
                android.content.ContentValues r1 = r2.$values
                com.oplus.aiunit.vision.qwb r0 = r0.a(r1)
                kotlin.jvm.internal.Ref$ObjectRef<com.oplus.aiunit.vision.qlc> r2 = r2.$mediaItem
                r2.element = r0
            L_0x0016:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.je0.u.invoke():com.oplus.aiunit.vision.qlc");
        }
    }

    public je0(w2a w2a) {
        Intrinsics.checkNotNullParameter("ExtUnlockCameraAlbum", TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(w2a, "syncStrategy");
        this.f5856a = w2a;
    }

    @Override // com.oplus.aiunit.vision.v2a
    public final int a() {
        ReentrantReadWriteLock.ReadLock readLock = m().readLock();
        Intrinsics.checkNotNullExpressionValue(readLock, "readLock(...)");
        readLock.lock();
        try {
            return this.d.g;
        } finally {
            readLock.unlock();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0051 A[Catch: all -> 0x009e, TryCatch #0 {all -> 0x009e, blocks: (B:3:0x0019, B:6:0x0022, B:9:0x0034, B:12:0x003a, B:14:0x0042, B:21:0x0051, B:24:0x005b, B:25:0x0063, B:27:0x007c, B:28:0x0084, B:32:0x008e, B:33:0x0096), top: B:39:0x0019 }] */
    @Override // com.oplus.aiunit.vision.v2a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<com.oplus.aiunit.vision.qlc> b(kotlin.ranges.IntRange r7) {
        /*
            r6 = this;
            com.oplus.aiunit.vision.gu2 r0 = r6.d
            java.lang.String r1 = "range"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r1)
            java.util.concurrent.locks.ReentrantReadWriteLock r1 = r6.m()
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r1 = r1.readLock()
            java.lang.String r2 = "readLock(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            r1.lock()
            boolean r2 = r7.isEmpty()     // Catch: all -> 0x009e
            r3 = 3
            java.lang.String r4 = "AlbumDataCache"
            if (r2 == 0) goto L_0x0034
            com.oplus.aiunit.vision.je0$f r6 = new com.oplus.aiunit.vision.je0$f     // Catch: all -> 0x009e
            r6.<init>(r7)     // Catch: all -> 0x009e
            r7 = 4
            r0 = 0
            com.oplus.aiunit.vision.kg8.s(r4, r3, r0, r6, r7)     // Catch: all -> 0x009e
            java.util.List r6 = kotlin.collections.CollectionsKt.emptyList()     // Catch: all -> 0x009e
            r1.unlock()
            return r6
        L_0x0034:
            boolean r2 = r0.c     // Catch: all -> 0x009e
            boolean r5 = com.oplus.aiunit.vision.je0.g
            if (r2 == 0) goto L_0x008c
            kotlin.ranges.IntRange r2 = r0.d     // Catch: all -> 0x009e
            boolean r2 = r2.isEmpty()     // Catch: all -> 0x009e
            if (r2 != 0) goto L_0x004d
            java.util.List<com.oplus.aiunit.vision.qlc> r2 = r0.e     // Catch: all -> 0x009e
            boolean r2 = r2.isEmpty()     // Catch: all -> 0x009e
            if (r2 == 0) goto L_0x004b
            goto L_0x004d
        L_0x004b:
            r2 = 0
            goto L_0x004e
        L_0x004d:
            r2 = 1
        L_0x004e:
            if (r2 == 0) goto L_0x0051
            goto L_0x008c
        L_0x0051:
            kotlin.ranges.IntRange r2 = r0.d     // Catch: all -> 0x009e
            boolean r2 = com.oplus.aiunit.vision.w65.f(r2, r7)     // Catch: all -> 0x009e
            if (r2 == 0) goto L_0x007a
            if (r5 == 0) goto L_0x0063
            com.oplus.aiunit.vision.je0$h r2 = new com.oplus.aiunit.vision.je0$h     // Catch: all -> 0x009e
            r2.<init>(r7, r6)     // Catch: all -> 0x009e
            com.oplus.aiunit.vision.kg8.c(r4, r3, r2)     // Catch: all -> 0x009e
        L_0x0063:
            int r6 = r7.getFirst()     // Catch: all -> 0x009e
            kotlin.ranges.IntRange r2 = r0.d     // Catch: all -> 0x009e
            int r2 = r2.getFirst()     // Catch: all -> 0x009e
            int r6 = r6 - r2
            java.util.List<com.oplus.aiunit.vision.qlc> r0 = r0.e     // Catch: all -> 0x009e
            int r7 = com.oplus.aiunit.vision.w65.k(r7)     // Catch: all -> 0x009e
            int r7 = r7 + r6
            java.util.List r6 = r0.subList(r6, r7)     // Catch: all -> 0x009e
            goto L_0x0088
        L_0x007a:
            if (r5 == 0) goto L_0x0084
            com.oplus.aiunit.vision.je0$i r0 = new com.oplus.aiunit.vision.je0$i     // Catch: all -> 0x009e
            r0.<init>(r7, r6)     // Catch: all -> 0x009e
            com.oplus.aiunit.vision.kg8.c(r4, r3, r0)     // Catch: all -> 0x009e
        L_0x0084:
            java.util.List r6 = kotlin.collections.CollectionsKt.emptyList()     // Catch: all -> 0x009e
        L_0x0088:
            r1.unlock()
            return r6
        L_0x008c:
            if (r5 == 0) goto L_0x0096
            com.oplus.aiunit.vision.je0$g r7 = new com.oplus.aiunit.vision.je0$g     // Catch: all -> 0x009e
            r7.<init>(r6)     // Catch: all -> 0x009e
            com.oplus.aiunit.vision.kg8.c(r4, r3, r7)     // Catch: all -> 0x009e
        L_0x0096:
            java.util.List r6 = kotlin.collections.CollectionsKt.emptyList()     // Catch: all -> 0x009e
            r1.unlock()
            return r6
        L_0x009e:
            r6 = move-exception
            r1.unlock()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.je0.b(kotlin.ranges.IntRange):java.util.List");
    }

    @Override // com.oplus.aiunit.vision.v2a
    public final int c() {
        ReentrantReadWriteLock.ReadLock readLock = m().readLock();
        Intrinsics.checkNotNullExpressionValue(readLock, "readLock(...)");
        readLock.lock();
        try {
            return this.d.h;
        } finally {
            readLock.unlock();
        }
    }

    @Override // com.oplus.aiunit.vision.v2a
    public final boolean d(Pair<? extends OperationType, Pair<ContentValues, ContentValues>> pair) {
        boolean z;
        Intrinsics.checkNotNullParameter(pair, "items");
        ReentrantReadWriteLock.WriteLock writeLock = m().writeLock();
        Intrinsics.checkNotNullExpressionValue(writeLock, "writeLock(...)");
        writeLock.lock();
        try {
            if (!this.d.c) {
                kg8.s("AlbumDataCache", 3, null, new k(this), 4);
                return false;
            }
            long currentTimeMillis = System.currentTimeMillis();
            OperationType operationType = (OperationType) pair.getFirst();
            Pair<ContentValues, ContentValues> second = pair.getSecond();
            boolean z2 = g;
            if (z2) {
                kg8.c("AlbumDataCache", 3, new l(second));
            }
            OperationType c2 = this.f5856a.c(operationType, second);
            if (c2 == null) {
                if (z2) {
                    kg8.c("AlbumDataCache", 3, o.INSTANCE);
                }
                return false;
            }
            if (z2) {
                kg8.c("AlbumDataCache", 3, new m(currentTimeMillis, c2, this));
            }
            int i2 = a.f5857a[c2.ordinal()];
            if (i2 == 1) {
                z = k(second.getFirst());
            } else if (i2 == 2) {
                z = p(second.getFirst(), false);
            } else if (i2 == 3) {
                z = p(second.getFirst(), true);
            } else {
                throw new NoWhenBranchMatchedException();
            }
            n();
            if (z2) {
                kg8.c("AlbumDataCache", 3, new n(currentTimeMillis, this));
            }
            return z;
        } finally {
            writeLock.unlock();
        }
    }

    @Override // com.oplus.aiunit.vision.v2a
    public final void e(List list, IntRange intRange) {
        Unit unit;
        gu2 gu2 = this.d;
        Intrinsics.checkNotNullParameter(intRange, "range");
        Intrinsics.checkNotNullParameter(list, "items");
        ReentrantReadWriteLock.WriteLock writeLock = m().writeLock();
        Intrinsics.checkNotNullExpressionValue(writeLock, "writeLock(...)");
        writeLock.lock();
        try {
            if (!list.isEmpty() && w65.k(intRange) == list.size()) {
                if (gu2.d.isEmpty()) {
                    Intrinsics.checkNotNullParameter(intRange, "<set-?>");
                    gu2.d = intRange;
                    gu2.e.clear();
                    gu2.e.addAll(list);
                    gu2.c = true;
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        o((qlc) it.next());
                    }
                    kg8.c("AlbumDataCache", 3, new pe0(this));
                    return;
                } else if (w65.k(gu2.d) >= this.b) {
                    kg8.c("AlbumDataCache", 3, new qe0(this));
                    return;
                } else {
                    long currentTimeMillis = System.currentTimeMillis();
                    IntRange a2 = f3b.a(gu2.d, intRange);
                    if (a2 != null) {
                        int first = intRange.getFirst();
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            qlc qlc = (qlc) it2.next();
                            if (gu2.d.contains(first)) {
                                gu2.e.set(first, qlc);
                            } else {
                                gu2.e.add(first, qlc);
                            }
                            first++;
                            o(qlc);
                        }
                        Intrinsics.checkNotNullParameter(a2, "<set-?>");
                        gu2.d = a2;
                        gu2.c = true;
                        kg8.c("AlbumDataCache", 3, new re0(currentTimeMillis, intRange, this));
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        kg8.s("AlbumDataCache", 3, null, new se0(currentTimeMillis, this), 4);
                    }
                    Unit unit2 = Unit.INSTANCE;
                    return;
                }
            }
            kg8.c("AlbumDataCache", 3, new oe0(intRange, list));
        } finally {
            writeLock.unlock();
        }
    }

    @Override // com.oplus.aiunit.vision.v2a
    public final void f(int i2) {
        ReentrantReadWriteLock.WriteLock writeLock = m().writeLock();
        Intrinsics.checkNotNullExpressionValue(writeLock, "writeLock(...)");
        writeLock.lock();
        try {
            this.d.g = i2;
            Unit unit = Unit.INSTANCE;
        } finally {
            writeLock.unlock();
        }
    }

    @Override // com.oplus.aiunit.vision.v2a
    public final boolean g() {
        return this.d.c;
    }

    @Override // com.oplus.aiunit.vision.v2a
    public final int getItemCount() {
        ReentrantReadWriteLock.ReadLock readLock = m().readLock();
        Intrinsics.checkNotNullExpressionValue(readLock, "readLock(...)");
        readLock.lock();
        try {
            return this.d.f;
        } finally {
            readLock.unlock();
        }
    }

    @Override // com.oplus.aiunit.vision.v2a
    public final int h(fue fue) {
        gu2 gu2 = this.d;
        Intrinsics.checkNotNullParameter(fue, "path");
        ReentrantReadWriteLock.ReadLock readLock = m().readLock();
        Intrinsics.checkNotNullExpressionValue(readLock, "readLock(...)");
        readLock.lock();
        try {
            Iterator<qlc> it = gu2.e.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                } else if (Intrinsics.areEqual(it.next().b, fue)) {
                    break;
                } else {
                    i2++;
                }
            }
            if (g && i2 >= 0) {
                kg8.c("AlbumDataCache", 3, new e(fue, i2, this));
            }
            return i2 + gu2.d.getFirst();
        } finally {
            readLock.unlock();
        }
    }

    @Override // com.oplus.aiunit.vision.v2a
    public final void i(int i2) {
        ReentrantReadWriteLock.WriteLock writeLock = m().writeLock();
        Intrinsics.checkNotNullExpressionValue(writeLock, "writeLock(...)");
        writeLock.lock();
        try {
            this.d.f = i2;
            kg8.c("AlbumDataCache", 3, new j(this));
            Unit unit = Unit.INSTANCE;
        } finally {
            writeLock.unlock();
        }
    }

    @Override // com.oplus.aiunit.vision.v2a
    public final void j(int i2) {
        ReentrantReadWriteLock.WriteLock writeLock = m().writeLock();
        Intrinsics.checkNotNullExpressionValue(writeLock, "writeLock(...)");
        writeLock.lock();
        try {
            this.d.h = i2;
            Unit unit = Unit.INSTANCE;
        } finally {
            writeLock.unlock();
        }
    }

    public final boolean k(ContentValues contentValues) {
        boolean z;
        boolean z2;
        gu2 gu2 = this.d;
        boolean z3 = gu2.c;
        boolean z4 = g;
        if (!z3) {
            if (z4) {
                kg8.c("AlbumDataCache", 3, new b(this));
            }
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        Integer asInteger = contentValues.getAsInteger("_id");
        Integer asInteger2 = contentValues.getAsInteger("media_type");
        if (asInteger2 != null && 3 == asInteger2.intValue()) {
            z = true;
        } else {
            z = false;
        }
        Long asLong = contentValues.getAsLong("cshot_id");
        Intrinsics.checkNotNull(asInteger);
        int l2 = l(asInteger.intValue());
        List<qlc> list = gu2.e;
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (l2 < 0 || l2 > list.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            kg8.c("AlbumDataCache", 3, c.INSTANCE);
            Intrinsics.checkNotNull(asLong);
            if (!m65.I(asLong.longValue())) {
                int i2 = gu2.f;
                if (i2 >= 0) {
                    gu2.f = i2 - 1;
                }
                if (z) {
                    int i3 = gu2.h;
                    if (i3 >= 0) {
                        gu2.h = i3 - 1;
                    }
                } else {
                    int i4 = gu2.g;
                    if (i4 >= 0) {
                        gu2.g = i4 - 1;
                    }
                }
            }
            return false;
        }
        int i5 = gu2.f;
        if (i5 >= 0) {
            gu2.f = i5 - 1;
        }
        if (z) {
            int i6 = gu2.h;
            if (i6 >= 0) {
                gu2.h = i6 - 1;
            }
        } else {
            int i7 = gu2.g;
            if (i7 >= 0) {
                gu2.g = i7 - 1;
            }
        }
        gu2.e.remove(l2);
        IntRange intRange = new IntRange(gu2.d.getFirst(), gu2.d.getLast() - 1);
        Intrinsics.checkNotNullParameter(intRange, "<set-?>");
        gu2.d = intRange;
        this.f.remove(asLong);
        if (z4) {
            kg8.c("AlbumDataCache", 3, new d(this, currentTimeMillis));
        }
        return true;
    }

    public final int l(int i2) {
        boolean z;
        int i3 = 0;
        for (qlc qlc : this.d.e) {
            if (qlc.z() == i2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return i3;
            }
            i3++;
        }
        return -1;
    }

    public final ReentrantReadWriteLock m() {
        return (ReentrantReadWriteLock) this.e.getValue();
    }

    public final void n() {
        boolean z;
        gu2 gu2 = this.d;
        int k2 = w65.k(gu2.d);
        Integer valueOf = Integer.valueOf(k2 - this.c);
        if (valueOf.intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            valueOf = null;
        }
        if (valueOf != null) {
            valueOf.intValue();
            int i2 = k2 - this.b;
            IntRange intRange = new IntRange(gu2.d.getFirst(), gu2.d.getLast() - i2);
            gu2.getClass();
            Intrinsics.checkNotNullParameter(intRange, "<set-?>");
            gu2.d = intRange;
            List<qlc> list = gu2.e;
            List<qlc> subList = list.subList(0, list.size() - i2);
            gu2.getClass();
            Intrinsics.checkNotNullParameter(subList, "<set-?>");
            gu2.e = subList;
            kg8.c("AlbumDataCache", 3, new p(i2, this));
        }
    }

    public final void o(qlc qlc) {
        long n2 = qlc.n();
        boolean z = g;
        if (z) {
            kg8.c("AlbumDataCache", 3, new q(n2, this));
        }
        if (m65.I(n2)) {
            LinkedHashMap linkedHashMap = this.f;
            qlc qlc2 = (qlc) linkedHashMap.get(Long.valueOf(n2));
            Unit unit = null;
            Integer num = null;
            if (qlc2 != null) {
                String w = qlc.w();
                String w2 = qlc2.w();
                Intrinsics.checkNotNullExpressionValue(w2, "getFilePath(...)");
                if (w.compareTo(w2) < 0) {
                    linkedHashMap.put(Long.valueOf(n2), qlc);
                    gu2 gu2 = this.d;
                    Iterator<qlc> it = gu2.e.iterator();
                    boolean z2 = false;
                    int i2 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i2 = -1;
                            break;
                        } else if (Intrinsics.areEqual(it.next().b, qlc2.b)) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                    Integer valueOf = Integer.valueOf(i2);
                    if (valueOf.intValue() >= 0) {
                        z2 = true;
                    }
                    if (z2) {
                        num = valueOf;
                    }
                    if (num != null) {
                        gu2.e.set(num.intValue(), qlc);
                    }
                    if (z) {
                        kg8.c("AlbumDataCache", 3, r.INSTANCE);
                    }
                }
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                linkedHashMap.put(Long.valueOf(n2), qlc);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r14v13, types: [T, com.oplus.aiunit.vision.qwb] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0095  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00a0  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean p(android.content.ContentValues r14, boolean r15) {
        /*
        // Method dump skipped, instructions count: 358
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.je0.p(android.content.ContentValues, boolean):boolean");
    }
}
