package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import com.android.providers.downloads.Downloads;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.gfi;
import com.oplus.aiunit.vision.ld5;
import com.oplus.aiunit.vision.nz1;
import com.oplus.aiunit.vision.tg2;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.foundation.database.album.entry.CoverItem;
import com.oplus.gallery.foundation.database.trigger.operator.OperationType;
import com.oplus.gallery.foundation.database.trigger.operator.entry.CShotAlbum;
import com.oplus.gallery.foundation.database.trigger.operator.entry.UseType;
import com.oplus.gallery.framework.abilities.album.FullSyncFrom;
import com.oplus.gallery.framework.abilities.album.MigrateStatus;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.io.Closeable;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: AlbumSetSyncManager.kt */
@SourceDebugExtension({"SMAP\nAlbumSetSyncManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumSetSyncManager.kt\ncom/oplus/gallery/framework/abilities/album/AlbumSetSyncManager\n+ 2 Timing.kt\nkotlin/system/TimingKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2472:1\n17#2,6:2473\n17#2,6:2499\n17#2,6:2505\n17#2,6:2511\n17#2,6:2517\n17#2,6:2523\n1#3:2479\n1855#4,2:2480\n1855#4,2:2482\n1855#4:2484\n1855#4,2:2485\n1856#4:2487\n1864#4,3:2488\n1855#4,2:2491\n1864#4,3:2493\n1864#4,3:2496\n1855#4,2:2529\n1855#4,2:2531\n1855#4,2:2533\n1855#4,2:2535\n1855#4,2:2537\n1855#4,2:2539\n1855#4,2:2541\n1855#4,2:2543\n1864#4,3:2545\n1855#4,2:2548\n1855#4:2550\n1855#4,2:2551\n1856#4:2553\n1855#4,2:2554\n1855#4,2:2556\n*S KotlinDebug\n*F\n+ 1 AlbumSetSyncManager.kt\ncom/oplus/gallery/framework/abilities/album/AlbumSetSyncManager\n*L\n491#1:2473,6\n1396#1:2499,6\n1413#1:2505,6\n1428#1:2511,6\n1500#1:2517,6\n1503#1:2523,6\n661#1:2480,2\n676#1:2482,2\n684#1:2484\n685#1:2485,2\n684#1:2487\n806#1:2488,3\n856#1:2491,2\n902#1:2493,3\n929#1:2496,3\n1537#1:2529,2\n1540#1:2531,2\n1551#1:2533,2\n1585#1:2535,2\n1605#1:2537,2\n1805#1:2539,2\n1907#1:2541,2\n1914#1:2543,2\n1937#1:2545,3\n2011#1:2548,2\n2067#1:2550\n2077#1:2551,2\n2067#1:2553\n2133#1:2554,2\n2153#1:2556,2\n*E\n"})
/* loaded from: classes9.dex */
public final class fk0 {
    public static boolean c;
    public static boolean d;
    public static boolean f;
    public static boolean i;

    /* renamed from: a  reason: collision with root package name */
    public static final fk0 f4173a = new fk0();
    public static final String[] b = {"album_id", "total_count", "album_path", "bucket_paths"};
    public static final Lazy e = LazyKt.lazy(r.INSTANCE);
    public static final Lazy g = LazyKt.lazy(l.INSTANCE);
    public static boolean h = true;
    public static MigrateStatus j = MigrateStatus.START;

    /* compiled from: AlbumSetSyncManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<com.oplus.gallery.foundation.database.album.entry.b, Boolean> {
        final /* synthetic */ List<dge> $newOperationBuckets;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<dge> list) {
            super(1);
            this.$newOperationBuckets = list;
        }

        public final Boolean invoke(com.oplus.gallery.foundation.database.album.entry.b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "it");
            this.$newOperationBuckets.add(new dge(bVar.f13971a, UseType.INSERT, bVar));
            return Boolean.TRUE;
        }
    }

    /* compiled from: AlbumSetSyncManager.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ FullSyncFrom $from;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(FullSyncFrom fullSyncFrom) {
            super(0);
            this.$from = fullSyncFrom;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "fullSyncAlbumSetAsync: had sync msg,jump " + this.$from;
        }
    }

    /* compiled from: AlbumSetSyncManager.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "fullSyncAlbumSetSync:start";
        }
    }

    /* compiled from: AlbumSetSyncManager.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(long j) {
            super(0);
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("fullSyncAlbumSetSync:local table is empty, no sync!,cost=");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: AlbumSetSyncManager.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ long $mediaTypeCost;
        final /* synthetic */ long $myVirtualAlbumCost;
        final /* synthetic */ long $queryCacheCost;
        final /* synthetic */ long $resetCost;
        final /* synthetic */ long $startTime;
        final /* synthetic */ long $updateTableCost;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(long j, long j2, long j3, long j4, long j5, long j6) {
            super(0);
            this.$startTime = j;
            this.$updateTableCost = j2;
            this.$resetCost = j3;
            this.$mediaTypeCost = j4;
            this.$myVirtualAlbumCost = j5;
            this.$queryCacheCost = j6;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("fullSyncAlbumSetSync: end totalCost=");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            edo.a(j, sb, ",tableCost=");
            sb.append(this.$updateTableCost);
            sb.append(",resetCost=");
            sb.append(this.$resetCost);
            sb.append(",mtCost=");
            sb.append(this.$mediaTypeCost);
            sb.append(",myVirtualCost=");
            sb.append(this.$myVirtualAlbumCost);
            sb.append(",cacheCost=");
            sb.append(this.$queryCacheCost);
            return sb.toString();
        }
    }

    /* compiled from: AlbumSetSyncManager.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function1<Long, Unit> {
        final /* synthetic */ Ref.LongRef $maxModifiedTime;
        final /* synthetic */ Ref.LongRef $maxQueryTime;

        /* compiled from: AlbumSetSyncManager.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ long $currentMaxModifiedTime;
            final /* synthetic */ Ref.LongRef $maxModifiedTime;
            final /* synthetic */ Ref.LongRef $maxQueryTime;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Ref.LongRef longRef, long j, Ref.LongRef longRef2) {
                super(0);
                this.$maxModifiedTime = longRef;
                this.$currentMaxModifiedTime = j;
                this.$maxQueryTime = longRef2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("fullSyncAlbumSetSync:max=");
                sb.append(this.$maxModifiedTime.element);
                sb.append("->min(");
                sb.append(this.$currentMaxModifiedTime);
                sb.append(FileHighlighter.PARAMS_DIVIDER);
                return mu7.a(sb, this.$maxQueryTime.element, ')');
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(Ref.LongRef longRef, Ref.LongRef longRef2) {
            super(1);
            this.$maxQueryTime = longRef;
            this.$maxModifiedTime = longRef2;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Long l) {
            invoke(l.longValue());
            return Unit.INSTANCE;
        }

        public final void invoke(long j) {
            this.$maxQueryTime.element = System.currentTimeMillis();
            kg8.c("AlbumSetSyncManager", 3, new a(this.$maxModifiedTime, j, this.$maxQueryTime));
            this.$maxModifiedTime.element = Math.min(this.$maxQueryTime.element, j);
        }
    }

    /* compiled from: AlbumSetSyncManager.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "insertAlbumsToTable: albums is empty";
        }
    }

    /* compiled from: AlbumSetSyncManager.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "insertAlbumsToTable,err";
        }
    }

    /* compiled from: AlbumSetSyncManager.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "loadAndSaveCShot local is empty or open db fail!";
        }
    }

    /* compiled from: AlbumSetSyncManager.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "loadAndSaveCShot query Exception";
        }
    }

    /* compiled from: AlbumSetSyncManager.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.IntRef $albumCount;
        final /* synthetic */ long $queryTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(long j, Ref.IntRef intRef) {
            super(0);
            this.$queryTime = j;
            this.$albumCount = intRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("loadAndSaveCShot cost=");
            long j = this.$queryTime;
            kg8 kg8 = kg8.f6299a;
            edo.a(j, sb, ",count=");
            return kj1.a(sb, this.$albumCount.element, ' ');
        }
    }

    /* compiled from: AlbumSetSyncManager.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<b> {
        public static final l INSTANCE = new l();

        /* compiled from: AlbumSetSyncManager.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "initMediaSyncListener ";
            }
        }

        /* compiled from: AlbumSetSyncManager.kt */
        /* loaded from: classes9.dex */
        public static final class b implements sae {
            @Override // com.oplus.aiunit.vision.sae
            public final void a() {
                fk0.f = false;
            }

            @Override // com.oplus.aiunit.vision.sae
            public final void b() {
                fk0.f = true;
            }
        }

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final b invoke() {
            kg8.c("AlbumSetSyncManager", 3, a.INSTANCE);
            return new b();
        }
    }

    /* compiled from: AlbumSetSyncManager.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<String> {
        public static final m INSTANCE = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "migrateDependencyTable:setupAlbumGroupTable failed ";
        }
    }

    /* compiled from: AlbumSetSyncManager.kt */
    /* loaded from: classes9.dex */
    public static final class n extends Lambda implements Function0<String> {
        public static final n INSTANCE = new n();

        public n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "migrateDependencyTable:setupShortcutTable failed ";
        }
    }

    /* compiled from: AlbumSetSyncManager.kt */
    /* loaded from: classes9.dex */
    public static final class o extends Lambda implements Function0<String> {
        final /* synthetic */ long $timeMillis;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(long j) {
            super(0);
            this.$timeMillis = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("setupBucketEntryTime: once cost=");
            long j = this.$timeMillis;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: AlbumSetSyncManager.kt */
    /* loaded from: classes9.dex */
    public static final class p extends Lambda implements Function0<String> {
        final /* synthetic */ long $timeMillis;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(long j) {
            super(0);
            this.$timeMillis = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("setupBucketEntryTime:total cost=");
            long j = this.$timeMillis;
            kg8 kg8 = kg8.f6299a;
            sb.append(System.currentTimeMillis() - j);
            sb.append(' ');
            return sb.toString();
        }
    }

    /* compiled from: AlbumSetSyncManager.kt */
    /* loaded from: classes9.dex */
    public static final class q extends Lambda implements Function0<String> {
        final /* synthetic */ long $timeMillis;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(long j) {
            super(0);
            this.$timeMillis = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("setupBucketEntryTime: getFileAttributeView cost=");
            long j = this.$timeMillis;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: AlbumSetSyncManager.kt */
    /* loaded from: classes9.dex */
    public static final class r extends Lambda implements Function0<a> {
        public static final r INSTANCE = new r();

        /* compiled from: AlbumSetSyncManager.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Handler {

            /* compiled from: AlbumSetSyncManager.kt */
            /* renamed from: com.oplus.aiunit.vision.fk0$r$a$a  reason: collision with other inner class name */
            /* loaded from: classes9.dex */
            public static final class C0188a extends Lambda implements Function0<Unit> {
                public static final C0188a INSTANCE = new C0188a();

                public C0188a() {
                    super(0);
                }

                /* JADX DEBUG: Multi-variable search result rejected for r0v26, resolved type: T */
                /* JADX DEBUG: Multi-variable search result rejected for r0v48, resolved type: T */
                /* JADX DEBUG: Multi-variable search result rejected for r0v49, resolved type: T */
                /* JADX DEBUG: Multi-variable search result rejected for r0v59, resolved type: T */
                /* JADX DEBUG: Multi-variable search result rejected for r0v70, resolved type: T */
                /* JADX DEBUG: Multi-variable search result rejected for r0v71, resolved type: T */
                /* JADX DEBUG: Multi-variable search result rejected for r0v72, resolved type: T */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r4v18, types: [T, java.lang.StringBuilder] */
                /* JADX WARN: Type inference failed for: r4v22, types: [T, java.lang.StringBuilder] */
                /* JADX WARN: Type inference failed for: r7v9, types: [T, java.lang.StringBuilder] */
                /* JADX WARN: Type inference failed for: r4v41, types: [T, java.lang.StringBuilder] */
                /* JADX WARN: Type inference failed for: r4v59, types: [T, java.lang.StringBuilder] */
                /* JADX WARN: Type inference failed for: r4v72, types: [T, java.lang.StringBuilder] */
                /* JADX WARN: Type inference failed for: r0v40, types: [T, com.oplus.gallery.foundation.database.album.entry.a] */
                /* JADX WARN: Type inference failed for: r8v9, types: [T, com.oplus.gallery.foundation.database.album.entry.a] */
                /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(r13v10 com.oplus.gallery.foundation.database.album.entry.a), (' ' char)] */
                /* JADX WARNING: Removed duplicated region for block: B:122:0x03d9  */
                /* JADX WARNING: Removed duplicated region for block: B:146:0x0487  */
                /* JADX WARNING: Removed duplicated region for block: B:215:0x068d  */
                /* JADX WARNING: Removed duplicated region for block: B:322:0x0690 A[SYNTHETIC] */
                /* JADX WARNING: Removed duplicated region for block: B:329:0x0646 A[SYNTHETIC] */
                /* JADX WARNING: Unknown variable types count: 1 */
                @Override // kotlin.jvm.functions.Function0
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public final void invoke() {
                    /*
                    // Method dump skipped, instructions count: 2056
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fk0.r.a.C0188a.invoke():void");
                }
            }

            /* compiled from: AlbumSetSyncManager.kt */
            /* loaded from: classes9.dex */
            public static final class b extends Lambda implements Function0<String> {
                final /* synthetic */ Message $msg;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public b(Message message) {
                    super(0);
                    this.$msg = message;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "handleMessage:no need full sync,canSync=" + fk0.c + "||" + fk0.t() + ",from:" + this.$msg.obj;
                }
            }

            /* compiled from: AlbumSetSyncManager.kt */
            /* loaded from: classes9.dex */
            public static final class c extends Lambda implements Function0<String> {
                final /* synthetic */ Message $msg;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public c(Message message) {
                    super(0);
                    this.$msg = message;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "handleMessage: start full Sync,from:" + this.$msg.obj;
                }
            }

            /* compiled from: AlbumSetSyncManager.kt */
            /* loaded from: classes9.dex */
            public static final class d extends Lambda implements Function0<Unit> {
                public static final d INSTANCE = new d();

                public d() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    fk0.f4173a.getClass();
                    fk0.m();
                }
            }

            /* compiled from: AlbumSetSyncManager.kt */
            /* loaded from: classes9.dex */
            public static final class e extends Lambda implements Function0<String> {
                final /* synthetic */ Message $msg;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public e(Message message) {
                    super(0);
                    this.$msg = message;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "handleMessage: what=" + this.$msg.what;
                }
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
                int i = message.what;
                FullSyncFrom fullSyncFrom = null;
                boolean z = false;
                if (i != 1) {
                    if (i == 2) {
                        fk0.f4173a.getClass();
                        if (fk0.c || fk0.t()) {
                            z = true;
                        }
                        if (!z) {
                            kg8.c("AlbumSetSyncManager", 3, new b(message));
                            return;
                        }
                        kg8.c("AlbumSetSyncManager", 3, new c(message));
                        fk0.c = true;
                        qi8.b("fullSyncAlbumSetSync", d.INSTANCE);
                    } else if (i != 3) {
                        kg8.c("AlbumSetSyncManager", 3, new e(message));
                    } else {
                        fk0 fk0 = fk0.f4173a;
                        Object obj = message.obj;
                        if (obj instanceof FullSyncFrom) {
                            fullSyncFrom = (FullSyncFrom) obj;
                        }
                        if (fullSyncFrom == null) {
                            fullSyncFrom = FullSyncFrom.FROM_LAUNCH_APP;
                        }
                        fk0.getClass();
                        fk0.l(fullSyncFrom);
                    }
                } else if (fk0.t()) {
                    fk0.d = true;
                    fk0 fk02 = fk0.f4173a;
                    fk02.getClass();
                    if (!fk0.s()) {
                        if (fk0.w()) {
                            fk0.m();
                            z = true;
                        }
                        fk0.C(z);
                        fk0.d(fk02, fk0.s());
                        return;
                    }
                    fk0.d(fk02, true);
                    Lazy lazy = dm0.f3326a;
                    Context context = zt4.f13129a;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context = null;
                    }
                    if (r8j.b(context, "albumCacheSync", "interruptAlbumsSync", false)) {
                        fk0.l(FullSyncFrom.FROM_LAUNCH_APP);
                    } else {
                        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new wj0(null), 2, null);
                    }
                } else {
                    qi8.b("migrateAlbumSetSync", C0188a.INSTANCE);
                }
            }
        }

        public r() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(((HandlerThread) dm0.f3326a.getValue()).getLooper());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:72:0x01ab A[Catch: all -> 0x01ff, TRY_LEAVE, TryCatch #4 {all -> 0x01ff, blocks: (B:65:0x019b, B:67:0x01a0, B:72:0x01ab, B:76:0x01bb, B:78:0x01c3, B:79:0x01d8), top: B:109:0x019b }] */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x01bb A[Catch: all -> 0x01ff, TRY_ENTER, TryCatch #4 {all -> 0x01ff, blocks: (B:65:0x019b, B:67:0x01a0, B:72:0x01ab, B:76:0x01bb, B:78:0x01c3, B:79:0x01d8), top: B:109:0x019b }] */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x0217  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x021e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.gallery.foundation.database.album.entry.a B(com.oplus.aiunit.vision.fk0 r27, int r28, int r29, kotlin.jvm.functions.Function1 r30, int r31) {
        /*
        // Method dump skipped, instructions count: 622
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fk0.B(com.oplus.aiunit.vision.fk0, int, int, kotlin.jvm.functions.Function1, int):com.oplus.gallery.foundation.database.album.entry.a");
    }

    public static void C(boolean z) {
        boolean z2 = i;
        i = z;
        if (z2 != z) {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            zn4.e(context, "isSyncAlbumTabTable", z);
            if (z) {
                u7n.b(null, 1, 4);
                u7n.b(null, 40, 0);
                u7n.b(null, 6, 0);
                u7n.b(null, 3, 0);
                u7n.b(null, 10, 0);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x00b3  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0026  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void D(com.oplus.gallery.foundation.database.album.entry.a r9, java.util.List r10) {
        /*
            long r0 = java.lang.System.currentTimeMillis()
            int r2 = r9.d
            r3 = 1
            r2 = r2 & r3
            r4 = 0
            if (r2 != r3) goto L_0x0023
            com.oplus.aiunit.vision.zb0 r2 = com.oplus.aiunit.vision.zb0.q()
            r2.getClass()
            java.util.HashMap r5 = new java.util.HashMap
            java.util.HashMap<java.lang.String, java.util.ArrayList<java.lang.Integer>> r2 = r2.j
            r5.<init>(r2)
            java.lang.String r2 = r9.c
            java.lang.Object r2 = r5.get(r2)
            if (r2 == 0) goto L_0x0023
            r2 = r3
            goto L_0x0024
        L_0x0023:
            r2 = r4
        L_0x0024:
            if (r2 == 0) goto L_0x00b3
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.Iterator r10 = r10.iterator()
        L_0x002c:
            boolean r2 = r10.hasNext()
            if (r2 == 0) goto L_0x00b7
            java.lang.Object r2 = r10.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.StringBuilder r2 = com.oplus.aiunit.vision.wdo.a(r2)
            java.lang.String r5 = r9.c
            r2.append(r5)
            java.lang.String r2 = r2.toString()
            java.lang.String[] r5 = new java.lang.String[r4]
            java.nio.file.Path r2 = java.nio.file.Paths.get(r2, r5)
            java.nio.file.LinkOption[] r5 = new java.nio.file.LinkOption[r3]
            java.nio.file.LinkOption r6 = java.nio.file.LinkOption.NOFOLLOW_LINKS
            r5[r4] = r6
            java.lang.Class<java.nio.file.attribute.BasicFileAttributeView> r6 = java.nio.file.attribute.BasicFileAttributeView.class
            java.nio.file.attribute.FileAttributeView r2 = java.nio.file.Files.getFileAttributeView(r2, r6, r5)
            java.nio.file.attribute.BasicFileAttributeView r2 = (java.nio.file.attribute.BasicFileAttributeView) r2
            r5 = 3
            java.lang.String r6 = "AlbumSetSyncManager"
            if (r2 == 0) goto L_0x00a9
            kotlin.Result$Companion r7 = kotlin.Result.Companion     // Catch: all -> 0x007f
            java.nio.file.attribute.BasicFileAttributes r2 = r2.readAttributes()     // Catch: all -> 0x007f
            java.nio.file.attribute.FileTime r7 = r2.lastAccessTime()     // Catch: all -> 0x007f
            long r7 = r7.toMillis()     // Catch: all -> 0x007f
            r9.l = r7     // Catch: all -> 0x007f
            java.nio.file.attribute.FileTime r2 = r2.lastModifiedTime()     // Catch: all -> 0x007f
            long r7 = r2.toMillis()     // Catch: all -> 0x007f
            r9.m = r7     // Catch: all -> 0x007f
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: all -> 0x007f
            java.lang.Object r2 = kotlin.Result.m99constructorimpl(r2)     // Catch: all -> 0x007f
            goto L_0x008a
        L_0x007f:
            r2 = move-exception
            kotlin.Result$Companion r7 = kotlin.Result.Companion
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r2)
            java.lang.Object r2 = kotlin.Result.m99constructorimpl(r2)
        L_0x008a:
            java.lang.Throwable r7 = kotlin.Result.m102exceptionOrNullimpl(r2)
            if (r7 == 0) goto L_0x0098
            com.oplus.aiunit.vision.fk0$o r7 = new com.oplus.aiunit.vision.fk0$o
            r7.<init>(r0)
            com.oplus.aiunit.vision.kg8.c(r6, r5, r7)
        L_0x0098:
            boolean r7 = kotlin.Result.m106isSuccessimpl(r2)
            if (r7 == 0) goto L_0x002c
            kotlin.Unit r2 = (kotlin.Unit) r2
            com.oplus.aiunit.vision.fk0$p r9 = new com.oplus.aiunit.vision.fk0$p
            r9.<init>(r0)
            com.oplus.aiunit.vision.kg8.c(r6, r5, r9)
            return
        L_0x00a9:
            com.oplus.aiunit.vision.fk0$q r2 = new com.oplus.aiunit.vision.fk0$q
            r2.<init>(r0)
            com.oplus.aiunit.vision.kg8.c(r6, r5, r2)
            goto L_0x002c
        L_0x00b3:
            r9.m = r0
            r9.l = r0
        L_0x00b7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fk0.D(com.oplus.gallery.foundation.database.album.entry.a, java.util.List):void");
    }

    public static void E(com.oplus.gallery.foundation.database.album.entry.a aVar, com.oplus.gallery.foundation.database.album.entry.a aVar2) {
        boolean z;
        aVar.d = aVar2.d & -5;
        aVar.p = aVar2.p;
        if (!TextUtils.isEmpty(aVar2.b)) {
            aVar.b = aVar2.b;
        }
        if (TextUtils.isEmpty(aVar.c)) {
            aVar.c = aVar2.c;
        }
        if (aVar.l == 0) {
            aVar.l = aVar2.l;
        }
        if (aVar.m == 0) {
            aVar.m = aVar2.m;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList<com.oplus.gallery.foundation.database.album.entry.b> arrayList2 = aVar2.g;
        ArrayList arrayList3 = aVar.g;
        boolean z2 = false;
        arrayList2.removeIf(new lj0(new xl0(arrayList3, arrayList), 0));
        for (com.oplus.gallery.foundation.database.album.entry.b bVar : arrayList2) {
            arrayList.add(new dge(bVar.f13971a, null, null, UseType.DELETE, 6));
        }
        arrayList3.removeIf(new mj0(new yl0(arrayList), 0));
        arrayList3.addAll(arrayList);
        CoverItem coverItem = aVar2.n;
        if (coverItem == null || !coverItem.isCustom()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            aVar.n = aVar2.n;
            return;
        }
        CoverItem coverItem2 = aVar.n;
        if (coverItem2 != null && dm0.q(coverItem2, aVar2.n, aVar2.p, aVar2.f13970a)) {
            z2 = true;
        }
        if (z2) {
            aVar.n = aVar2.n;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x003f A[EDGE_INSN: B:21:0x003f->B:19:0x003f ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean a(com.oplus.aiunit.vision.fk0 r5, java.util.ArrayList r6, java.lang.String r7) {
        /*
            java.util.Iterator r5 = r6.iterator()
            r6 = 0
            r0 = r6
        L_0x0006:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L_0x003f
            java.lang.Object r0 = r5.next()
            java.lang.String r0 = (java.lang.String) r0
            com.oplus.aiunit.vision.tt7 r1 = new com.oplus.aiunit.vision.tt7
            java.lang.String r0 = com.oplus.aiunit.vision.eq.a(r0, r7)
            r1.<init>(r0)
            boolean r0 = r1.e()
            if (r0 == 0) goto L_0x003c
            com.oplus.aiunit.vision.tt7[] r0 = r1.u()
            if (r0 == 0) goto L_0x0037
            int r1 = r0.length
            r2 = r6
        L_0x0029:
            if (r2 >= r1) goto L_0x0037
            r3 = r0[r2]
            boolean r4 = r3.q()
            if (r4 == 0) goto L_0x0034
            goto L_0x0038
        L_0x0034:
            int r2 = r2 + 1
            goto L_0x0029
        L_0x0037:
            r3 = 0
        L_0x0038:
            if (r3 == 0) goto L_0x003c
            r0 = 1
            goto L_0x003d
        L_0x003c:
            r0 = r6
        L_0x003d:
            if (r0 == 0) goto L_0x0006
        L_0x003f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fk0.a(com.oplus.aiunit.vision.fk0, java.util.ArrayList, java.lang.String):boolean");
    }

    public static final ArrayList b(fk0 fk0, String str) {
        boolean z;
        String str2;
        Object obj;
        fk0.getClass();
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            if (str.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            Boolean bool = null;
            if (z) {
                str2 = str;
            } else {
                str2 = null;
            }
            if (str2 != null) {
                try {
                    Result.Companion companion = Result.Companion;
                    Type type = new TypeToken<List<? extends String>>() { // from class: com.oplus.gallery.framework.abilities.album.AlbumSetSyncManager$jsonToBucketPathList$2$1$listType$1
                    }.getType();
                    Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                    List list = (List) ydb.d(str2, type);
                    if (list != null) {
                        Intrinsics.checkNotNull(list);
                        bool = Boolean.valueOf(arrayList.addAll(list));
                    }
                    obj = Result.m99constructorimpl(bool);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m102exceptionOrNullimpl(obj) != null) {
                    kg8.c("AlbumSetSyncManager", 3, new rk0(str));
                }
                Result.m98boximpl(obj);
            }
        }
        return arrayList;
    }

    public static final void c(fk0 fk0, Cursor cursor, int i2, int i3, int i4, String str, String str2) {
        boolean z;
        Integer num;
        boolean z2;
        String str3;
        Integer valueOf = Integer.valueOf(i2);
        boolean z3 = true;
        if (valueOf.intValue() != -1) {
            z = true;
        } else {
            z = false;
        }
        Integer num2 = null;
        if (!z) {
            valueOf = null;
        }
        if (valueOf != null) {
            num = Integer.valueOf(cursor.getInt(valueOf.intValue()));
        } else {
            num = null;
        }
        Integer valueOf2 = Integer.valueOf(i3);
        if (valueOf2.intValue() != -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            valueOf2 = null;
        }
        if (valueOf2 != null) {
            str3 = cursor.getString(valueOf2.intValue());
        } else {
            str3 = null;
        }
        Integer valueOf3 = Integer.valueOf(i4);
        if (valueOf3.intValue() == -1) {
            z3 = false;
        }
        if (!z3) {
            valueOf3 = null;
        }
        if (valueOf3 != null) {
            num2 = Integer.valueOf(cursor.getInt(valueOf3.intValue()));
        }
        l(FullSyncFrom.FROM_LAUNCH_APP);
        kg8.c("AlbumSetSyncManager", 3, new tl0(str2, num, num2, str3, str));
    }

    public static final void d(fk0 fk0, boolean z) {
        MigrateStatus migrateStatus;
        fk0.getClass();
        if (z) {
            migrateStatus = MigrateStatus.FINISHED;
        } else {
            migrateStatus = MigrateStatus.START;
        }
        j = migrateStatus;
        kg8.c("AlbumSetSyncManager", 3, zl0.INSTANCE);
    }

    public static void e(ArrayList arrayList, nz1.a aVar) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ld5.a aVar2 = new ld5.a();
            aVar2.f6623a = 4;
            aVar2.b = 2;
            aVar2.e.put("no-notify", "1");
            aVar2.f = "bucket_id  =  " + ((com.oplus.gallery.foundation.database.album.entry.b) it.next()).f13971a;
            aVar.a(new ld5(aVar2));
        }
    }

    public static com.oplus.gallery.foundation.database.album.entry.a f(Cursor cursor, LinkedHashMap linkedHashMap) {
        int B = m65.B((Integer) linkedHashMap.get("album_id"), cursor);
        String u = m65.u((Integer) linkedHashMap.get(GalleryOpenProvider.COLUMN_DISPLAY_NAME), cursor);
        String u2 = m65.u((Integer) linkedHashMap.get("album_path"), cursor);
        Intrinsics.checkNotNullExpressionValue(u2, "getNotNullString(...)");
        com.oplus.gallery.foundation.database.album.entry.a aVar = new com.oplus.gallery.foundation.database.album.entry.a(B, m65.B((Integer) linkedHashMap.get(Downloads.Impl.COLUMN_FLAGS), cursor), u, u2);
        aVar.h(cursor, linkedHashMap);
        return aVar;
    }

    public static void g(LinkedHashMap linkedHashMap, Cursor cursor, com.oplus.gallery.foundation.database.album.entry.a aVar) {
        if (m65.J((Integer) linkedHashMap.get("bucket_id"))) {
            String u = m65.u((Integer) linkedHashMap.get("bucket_path"), cursor);
            Intrinsics.checkNotNullExpressionValue(u, "getNotNullString(...)");
            int B = m65.B((Integer) linkedHashMap.get("bucket_id"), cursor);
            String i2 = com.oplus.gallery.standard_lib.file.utils.a.i(u);
            Intrinsics.checkNotNullExpressionValue(i2, "getBucketNameByBucketPath(...)");
            com.oplus.gallery.foundation.database.album.entry.b bVar = new com.oplus.gallery.foundation.database.album.entry.b(i2, u, B);
            bVar.d(cursor, linkedHashMap);
            aVar.a(bVar);
            aVar.b(bVar.f13971a);
        }
    }

    public static com.oplus.gallery.foundation.database.album.entry.a h() {
        ArrayList arrayList = new ArrayList(eg2.c());
        if (arrayList.isEmpty()) {
            arrayList.addAll(com.oplus.gallery.standard_lib.file.utils.a.f(or4.a().c()));
            arrayList.addAll(com.oplus.gallery.standard_lib.file.utils.a.f(((oj5) or4.c.getValue()).c()));
        }
        com.oplus.gallery.foundation.database.album.entry.a aVar = new com.oplus.gallery.foundation.database.album.entry.a(pr4.e(), 1, "卡证档案", ".SortMergePath/CardCase");
        aVar.c(arrayList);
        aVar.d(or4.a().c());
        aVar.d(((oj5) or4.c.getValue()).c());
        return aVar;
    }

    public static com.oplus.gallery.foundation.database.album.entry.a i() {
        int n2 = pr4.n();
        String str = pr4.o;
        String substring = str.substring(2);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        com.oplus.gallery.foundation.database.album.entry.a aVar = new com.oplus.gallery.foundation.database.album.entry.a(n2, 2, substring, str);
        aVar.b(aVar.f13970a);
        aVar.d(aVar.c);
        return aVar;
    }

    public static cge j(com.oplus.gallery.foundation.database.album.entry.a aVar) {
        int i2 = aVar.f13970a;
        UseType useType = UseType.INSERT;
        Intrinsics.checkNotNullParameter(useType, "useType");
        Intrinsics.checkNotNullParameter(aVar, FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM);
        cge cge = new cge(i2, null, null, 0, useType, 14);
        cge.b = aVar.b;
        cge.c = aVar.c;
        cge.d = aVar.d;
        cge.e.addAll(aVar.e);
        cge.f.addAll(aVar.f);
        ArrayList arrayList = cge.g;
        arrayList.addAll(aVar.g);
        cge.g(aVar.h);
        cge.f(aVar.i);
        cge.p = aVar.p;
        cge.j = aVar.j;
        cge.k = aVar.k;
        cge.l = aVar.l;
        cge.m = aVar.m;
        cge.n = aVar.n;
        cge.o = aVar.o;
        ArrayList arrayList2 = new ArrayList();
        arrayList.removeIf(new azj(new a(arrayList2), 2));
        arrayList.addAll(arrayList2);
        return cge;
    }

    public static com.oplus.gallery.foundation.database.album.entry.a k(List list) {
        Object obj;
        boolean z;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((com.oplus.gallery.foundation.database.album.entry.a) obj).f13970a == pr4.e()) {
                z = true;
                continue;
            } else {
                z = false;
                continue;
            }
            if (z) {
                break;
            }
        }
        return (com.oplus.gallery.foundation.database.album.entry.a) obj;
    }

    public static void l(FullSyncFrom fullSyncFrom) {
        Intrinsics.checkNotNullParameter(fullSyncFrom, TypedValues.TransitionType.S_FROM);
        if (f) {
            n().removeMessages(2);
            if (!n().hasMessages(3)) {
                Handler n2 = n();
                Message obtain = Message.obtain();
                obtain.what = 3;
                obtain.obj = fullSyncFrom;
                n2.sendMessageDelayed(obtain, 500);
            }
        } else if (n().hasMessages(2)) {
            kg8.c("AlbumSetSyncManager", 3, new b(fullSyncFrom));
        } else {
            Handler n3 = n();
            Message obtain2 = Message.obtain();
            obtain2.what = 2;
            obtain2.obj = fullSyncFrom;
            n3.sendMessage(obtain2);
        }
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [T, com.oplus.gallery.foundation.database.album.entry.a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r2v46, types: [T, java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r5v19, types: [T, java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r5v36, types: [T, java.lang.StringBuilder] */
    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(r6v12 com.oplus.gallery.foundation.database.album.entry.a), (' ' char)] */
    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(r9v6 com.oplus.gallery.foundation.database.album.entry.a), (';' char)] */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x030d  */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x03a5  */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x03b3  */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x03bd  */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x0403  */
    /* JADX WARNING: Removed duplicated region for block: B:146:0x0423 A[LOOP:5: B:144:0x041d->B:146:0x0423, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:150:0x0448 A[LOOP:6: B:148:0x0442->B:150:0x0448, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:154:0x045f  */
    /* JADX WARNING: Removed duplicated region for block: B:155:0x046a  */
    /* JADX WARNING: Removed duplicated region for block: B:163:0x04bb  */
    /* JADX WARNING: Removed duplicated region for block: B:169:0x0512  */
    /* JADX WARNING: Removed duplicated region for block: B:170:0x0518  */
    /* JADX WARNING: Removed duplicated region for block: B:176:0x0551  */
    /* JADX WARNING: Removed duplicated region for block: B:182:0x057f  */
    /* JADX WARNING: Removed duplicated region for block: B:190:0x060f A[Catch: all -> 0x061f, TRY_LEAVE, TryCatch #10 {all -> 0x061f, blocks: (B:188:0x05ff, B:190:0x060f), top: B:259:0x05ff }] */
    /* JADX WARNING: Removed duplicated region for block: B:192:0x0616  */
    /* JADX WARNING: Removed duplicated region for block: B:200:0x0631  */
    /* JADX WARNING: Removed duplicated region for block: B:201:0x063a  */
    /* JADX WARNING: Removed duplicated region for block: B:206:0x065c  */
    /* JADX WARNING: Removed duplicated region for block: B:217:0x073d A[Catch: all -> 0x074d, TRY_LEAVE, TryCatch #7 {all -> 0x074d, blocks: (B:215:0x072d, B:217:0x073d), top: B:253:0x072d }] */
    /* JADX WARNING: Removed duplicated region for block: B:219:0x0744  */
    /* JADX WARNING: Removed duplicated region for block: B:227:0x0760  */
    /* JADX WARNING: Removed duplicated region for block: B:228:0x0767  */
    /* JADX WARNING: Removed duplicated region for block: B:231:0x077a A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:238:0x07bc  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0254  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0267  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0269  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x02de  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x02f7  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void m() {
        /*
        // Method dump skipped, instructions count: 2055
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fk0.m():void");
    }

    public static Handler n() {
        return (Handler) e.getValue();
    }

    public static String o(int i2) {
        switch (i2) {
            case 1:
                Intrinsics.checkNotNullExpressionValue("AllPicture", "substring(...)");
                return "AllPicture";
            case 2:
                Intrinsics.checkNotNullExpressionValue("Favorites", "substring(...)");
                return "Favorites";
            case 3:
                Intrinsics.checkNotNullExpressionValue("AllVideos", "substring(...)");
                return "AllVideos";
            case 4:
                Intrinsics.checkNotNullExpressionValue("EnhanceText", "substring(...)");
                return "EnhanceText";
            case 5:
                Intrinsics.checkNotNullExpressionValue("AllDolbySet", "substring(...)");
                return "AllDolbySet";
            case 6:
                Intrinsics.checkNotNullExpressionValue("AllOliveSet", "substring(...)");
                return "AllOliveSet";
            case 7:
                Intrinsics.checkNotNullExpressionValue("AllGifSet", "substring(...)");
                return "AllGifSet";
            case 8:
                Intrinsics.checkNotNullExpressionValue("PortraitBlur", "substring(...)");
                return "PortraitBlur";
            case 9:
                Intrinsics.checkNotNullExpressionValue("AllRawSet", "substring(...)");
                return "AllRawSet";
            case 10:
                Intrinsics.checkNotNullExpressionValue("AllCShotSet", "substring(...)");
                return "AllCShotSet";
            case 11:
                Intrinsics.checkNotNullExpressionValue("AllPanorama", "substring(...)");
                return "AllPanorama";
            case 12:
                Intrinsics.checkNotNullExpressionValue("AllFastVideo", "substring(...)");
                return "AllFastVideo";
            case 13:
                Intrinsics.checkNotNullExpressionValue("AllSlowMotion", "substring(...)");
                return "AllSlowMotion";
            case 14:
                String substring = pr4.w.substring(2);
                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                return substring;
            case 15:
                Intrinsics.checkNotNullExpressionValue("AllLogVideo", "substring(...)");
                return "AllLogVideo";
            default:
                return "";
        }
    }

    public static String p(int i2) {
        boolean z;
        StringBuilder sb = new StringBuilder();
        String str = "((cshot_id = 0 ) OR local_media._id IN ( SELECT local_media._id FROM local_media WHERE (cshot_id != 0 ) GROUP BY cshot_id HAVING _data =  MIN (_data)))";
        switch (i2) {
            case 1:
                Pattern pattern = m65.f7057a;
                Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
                break;
            case 2:
                str = "is_favorite = 1 ";
                break;
            case 3:
                Pattern pattern2 = m65.f7057a;
                Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
                str = "((cshot_id = 0 ) OR local_media._id IN ( SELECT local_media._id FROM local_media WHERE (cshot_id != 0 ) GROUP BY cshot_id HAVING _data =  MIN (_data))) AND media_type = 3";
                Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
                break;
            case 4:
                str = "tagflags > 0  AND media_type = 1 AND tagflags&4096 = 4096";
                break;
            case 5:
                str = "(codec_type = 'video/dolby-vision')";
                break;
            case 6:
                str = "(tagflags > 0  AND media_type = 1 AND tagflags&8388608 = 8388608)";
                break;
            case 7:
                str = "(media_type = 1 AND mime_type = 'image/gif')";
                break;
            case 8:
                str = "(tagflags > 0  AND media_type = 1 AND tagflags&65536 = 65536 AND ext_tag_flags&2 = 2)";
                break;
            case 9:
                str = "(mime_type = 'image/x-adobe-dng' OR _data like '%.dng')";
                break;
            case 10:
                str = (String) pr4.F.getValue();
                break;
            case 11:
                str = "(tagflags > 0  AND media_type = 1 AND tagflags&4=4)";
                break;
            case 12:
                str = "(media_type = 3 AND tagflags&8=8)";
                break;
            case 13:
                str = "(media_type = 3 AND title LIKE '%0slow_motion_%')";
                break;
            case 14:
                str = (String) pr4.y.getValue();
                break;
            case 15:
                str = "(media_type = 3 AND title LIKE '%0master_video_log_%')";
                break;
            default:
                str = "";
                break;
        }
        sb.append(str);
        if (str.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            sb.append(" AND (invalid IN (0,4))");
            Pattern pattern3 = m65.f7057a;
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    public static int q(List list) {
        Object obj;
        Unit unit;
        int i2 = 0;
        if (list.isEmpty()) {
            kg8.c("AlbumSetSyncManager", 3, g.INSTANCE);
            return 0;
        }
        ContentValues[] contentValuesArr = new ContentValues[list.size()];
        int i3 = 0;
        for (Object obj2 : list) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            contentValuesArr[i3] = dm0.a((com.oplus.gallery.foundation.database.album.entry.a) obj2, true);
            i3 = i4;
        }
        try {
            Result.Companion companion = Result.Companion;
            tg2.a aVar = new tg2.a();
            aVar.f6623a = 4;
            aVar.b = 1;
            aVar.e.put("no-notify", "1");
            aVar.f = new s7a(contentValuesArr) { // from class: com.oplus.aiunit.vision.pj0

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ ContentValues[] f8521a;

                {
                    this.f8521a = r1;
                }

                @Override // com.oplus.aiunit.vision.s7a
                public final Object convert(Object obj3) {
                    Void r1 = (Void) obj3;
                    ContentValues[] contentValuesArr2 = this.f8521a;
                    Intrinsics.checkNotNullParameter(contentValuesArr2, "$values");
                    return contentValuesArr2;
                }
            };
            Integer a2 = new tg2(aVar).a();
            if (a2 != null) {
                Intrinsics.checkNotNull(a2);
                i2 = a2.intValue();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r8 = Result.m102exceptionOrNullimpl(obj);
        if (r8 != null) {
            kg8.L("", "AlbumSetSyncManager", r8, 3, h.INSTANCE);
        }
        return i2;
    }

    public static int r(ArrayList arrayList) {
        Object obj;
        Unit unit;
        int i2 = 0;
        if (arrayList.isEmpty()) {
            kg8.c("AlbumSetSyncManager", 3, nk0.INSTANCE);
            return 0;
        }
        ContentValues[] contentValuesArr = new ContentValues[arrayList.size()];
        int i3 = 0;
        for (Object obj2 : arrayList) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            contentValuesArr[i3] = dm0.b((com.oplus.gallery.foundation.database.album.entry.b) obj2);
            i3 = i4;
        }
        try {
            Result.Companion companion = Result.Companion;
            tg2.a aVar = new tg2.a();
            aVar.f6623a = 4;
            aVar.b = 2;
            aVar.e.put("no-notify", "1");
            aVar.f = new s7a(contentValuesArr) { // from class: com.oplus.aiunit.vision.rj0

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ ContentValues[] f9499a;

                {
                    this.f9499a = r1;
                }

                @Override // com.oplus.aiunit.vision.s7a
                public final Object convert(Object obj3) {
                    Void r1 = (Void) obj3;
                    ContentValues[] contentValuesArr2 = this.f9499a;
                    Intrinsics.checkNotNullParameter(contentValuesArr2, "$values");
                    return contentValuesArr2;
                }
            };
            Integer a2 = new tg2(aVar).a();
            if (a2 != null) {
                Intrinsics.checkNotNull(a2);
                i2 = a2.intValue();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r7 = Result.m102exceptionOrNullimpl(obj);
        if (r7 != null) {
            kg8.L("", "AlbumSetSyncManager", r7, 3, ok0.INSTANCE);
        }
        return i2;
    }

    public static boolean s() {
        if (i) {
            return true;
        }
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        boolean b2 = zn4.b(context, "isSyncAlbumTabTable", false);
        i = b2;
        return b2;
    }

    @JvmStatic
    public static final boolean t() {
        if (!d) {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            if (!zn4.b(context, "isSyncAlbumToTable", false)) {
                return false;
            }
        }
        return true;
    }

    public static boolean u(com.oplus.gallery.foundation.database.album.entry.a aVar) {
        if (aVar.i > 0 || aVar.h > 0) {
            return true;
        }
        return false;
    }

    public static void v() {
        Object obj;
        Closeable closeable;
        Cursor cursor;
        boolean z;
        int i2;
        t8j t8j = new t8j();
        t8j.i("cshot_id , bucket_id , media_id");
        t8j.b("local_media");
        Pattern pattern = m65.f7057a;
        Intrinsics.checkNotNullExpressionValue("(cshot_id != 0 )", "getWhereIsCShot(...)");
        t8j.k("(cshot_id != 0 )");
        t8j.a(" AND ");
        String q2 = m65.q(null);
        Intrinsics.checkNotNullExpressionValue(q2, "getFilterOutTrashedWhere(...)");
        t8j.a(q2);
        t8j.a(" AND ");
        Intrinsics.checkNotNullExpressionValue("(invalid IN (0,4))", "getDataValidWhere(...)");
        t8j.a("(invalid IN (0,4))");
        t8j t8j2 = new t8j();
        t8j2.i("count(*) , cshot_id , bucket_id , media_id");
        t8j2.b(w07.d(t8j.toString()));
        t8j2.d("cshot_id");
        String t8j3 = t8j2.toString();
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.f = t8j3;
        aVar.h = new e93();
        gfi gfi = new gfi(aVar);
        long currentTimeMillis = System.currentTimeMillis();
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -1;
        try {
            Result.Companion companion = Result.Companion;
            closeable = (Closeable) j35.b.d(gfi);
            cursor = (Cursor) closeable;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (cursor == null) {
            kg8.c("AlbumSetSyncManager", 3, i.INSTANCE);
            CloseableKt.closeFinally(closeable, null);
            return;
        }
        intRef.element = cursor.getCount();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (cursor.moveToNext()) {
            int i3 = cursor.getInt(2);
            long j2 = cursor.getLong(1);
            Integer valueOf = Integer.valueOf(i3);
            CShotAlbum cShotAlbum = new CShotAlbum(j2, i3, OperationType.INSERT_LOCAL, null, 8, null);
            cShotAlbum.setTotalCount(cursor.getInt(0));
            cShotAlbum.setUpdateCount(0);
            Integer valueOf2 = Integer.valueOf(cursor.getInt(3));
            if (valueOf2.intValue() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (!Boolean.valueOf(z).booleanValue()) {
                valueOf2 = null;
            }
            if (valueOf2 != null) {
                valueOf2.intValue();
                Integer num = 1;
                i2 = num.intValue();
            } else {
                i2 = 0;
            }
            cShotAlbum.setLocalCount(i2);
            Unit unit = Unit.INSTANCE;
            linkedHashMap.put(valueOf, cShotAlbum);
        }
        if (!linkedHashMap.isEmpty()) {
            dm0.p(linkedHashMap);
        }
        Unit unit2 = Unit.INSTANCE;
        CloseableKt.closeFinally(closeable, null);
        obj = Result.m99constructorimpl(Unit.INSTANCE);
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.p("", "AlbumSetSyncManager", r0, 3, j.INSTANCE);
        }
        kg8.c("AlbumSetSyncManager", 3, new k(currentTimeMillis, intRef));
    }

    /* JADX WARNING: Removed duplicated region for block: B:104:0x0236  */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x023e  */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x0240  */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x0245  */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x0257  */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x0268  */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x0271 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00ad  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00b4  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00b6  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00bb  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00cd  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00e6  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean w() {
        /*
        // Method dump skipped, instructions count: 626
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fk0.w():boolean");
    }

    public static void x(long j2, long j3, String str) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            Bundle bundle = new Bundle();
            bundle.putLong("maxGenTime", j2);
            bundle.putLong("maxQueryTime", j3);
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            obj = Result.m99constructorimpl(context.getContentResolver().call("com.oplus.gallery.database.provider.gallery", str, (String) null, bundle));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 != null) {
            kg8.p(null, "AlbumSetSyncManager", r3, 3, new cl0(r3));
        }
    }

    public final com.oplus.gallery.foundation.database.album.entry.a A() {
        com.oplus.gallery.foundation.database.album.entry.a B = B(this, 14, 258, null, 4);
        if (B != null) {
            return B;
        }
        com.oplus.gallery.foundation.database.album.entry.a aVar = new com.oplus.gallery.foundation.database.album.entry.a(pr4.s(), 258, o(14), pr4.w);
        aVar.b(aVar.f13970a);
        aVar.d(aVar.c);
        return aVar;
    }

    public final ArrayList y() {
        ArrayList arrayList = new ArrayList();
        com.oplus.gallery.foundation.database.album.entry.a aVar = null;
        com.oplus.gallery.foundation.database.album.entry.a B = B(this, 5, 34, null, 4);
        fk0 fk0 = f4173a;
        if (B != null) {
            fk0.getClass();
            if (!u(B)) {
                B = null;
            }
            if (B != null) {
                arrayList.add(B);
            }
        }
        com.oplus.gallery.foundation.database.album.entry.a B2 = B(this, 6, 34, null, 4);
        if (B2 != null) {
            fk0.getClass();
            if (!u(B2)) {
                B2 = null;
            }
            if (B2 != null) {
                arrayList.add(B2);
            }
        }
        com.oplus.gallery.foundation.database.album.entry.a B3 = B(this, 7, 34, null, 4);
        if (B3 != null) {
            fk0.getClass();
            if (!u(B3)) {
                B3 = null;
            }
            if (B3 != null) {
                arrayList.add(B3);
            }
        }
        com.oplus.gallery.foundation.database.album.entry.a B4 = B(this, 8, 34, null, 4);
        if (B4 != null) {
            fk0.getClass();
            if (!u(B4)) {
                B4 = null;
            }
            if (B4 != null) {
                arrayList.add(B4);
            }
        }
        com.oplus.gallery.foundation.database.album.entry.a B5 = B(this, 9, 34, null, 4);
        if (B5 != null) {
            fk0.getClass();
            if (!u(B5)) {
                B5 = null;
            }
            if (B5 != null) {
                arrayList.add(B5);
            }
        }
        com.oplus.gallery.foundation.database.album.entry.a B6 = B(this, 10, 34, null, 4);
        if (B6 != null) {
            fk0.getClass();
            if (!u(B6)) {
                B6 = null;
            }
            if (B6 != null) {
                arrayList.add(B6);
            }
        }
        com.oplus.gallery.foundation.database.album.entry.a B7 = B(this, 11, 34, null, 4);
        if (B7 != null) {
            fk0.getClass();
            if (!u(B7)) {
                B7 = null;
            }
            if (B7 != null) {
                arrayList.add(B7);
            }
        }
        com.oplus.gallery.foundation.database.album.entry.a B8 = B(this, 12, 34, null, 4);
        if (B8 != null) {
            fk0.getClass();
            if (!u(B8)) {
                B8 = null;
            }
            if (B8 != null) {
                arrayList.add(B8);
            }
        }
        com.oplus.gallery.foundation.database.album.entry.a B9 = B(this, 13, 34, null, 4);
        if (B9 != null) {
            fk0.getClass();
            if (!u(B9)) {
                B9 = null;
            }
            if (B9 != null) {
                arrayList.add(B9);
            }
        }
        com.oplus.gallery.foundation.database.album.entry.a B10 = B(this, 15, 34, null, 4);
        if (B10 != null) {
            fk0.getClass();
            if (u(B10)) {
                aVar = B10;
            }
            if (aVar != null) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    public final ArrayList z(Function1 function1) {
        ArrayList arrayList = new ArrayList();
        com.oplus.gallery.foundation.database.album.entry.a aVar = null;
        com.oplus.gallery.foundation.database.album.entry.a B = B(this, 2, 0, null, 6);
        fk0 fk0 = f4173a;
        if (B != null) {
            fk0.getClass();
            if (!u(B)) {
                B = null;
            }
            if (B != null) {
                arrayList.add(B);
            }
        }
        com.oplus.gallery.foundation.database.album.entry.a B2 = B(this, 3, 0, null, 6);
        if (B2 != null) {
            fk0.getClass();
            if (!u(B2)) {
                B2 = null;
            }
            if (B2 != null) {
                arrayList.add(B2);
            }
        }
        com.oplus.gallery.foundation.database.album.entry.a B3 = B(this, 4, 0, null, 6);
        if (B3 != null) {
            fk0.getClass();
            if (u(B3)) {
                aVar = B3;
            }
            if (aVar != null) {
                arrayList.add(aVar);
            }
        }
        com.oplus.gallery.foundation.database.album.entry.a B4 = B(this, 1, 0, function1, 2);
        if (B4 != null) {
            arrayList.add(B4);
        }
        return arrayList;
    }
}
