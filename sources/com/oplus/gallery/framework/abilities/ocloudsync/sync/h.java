package com.oplus.gallery.framework.abilities.ocloudsync.sync;

import android.annotation.SuppressLint;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ContentValues;
import android.content.Context;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.WorkerThread;
import androidx.core.app.NotificationCompat;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudBizError;
import com.heytap.cloudkit.libsync.cloudswitch.bean.CloudSyncState;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudMetaDataServerCount;
import com.oplus.aiunit.vision.anl;
import com.oplus.aiunit.vision.au3;
import com.oplus.aiunit.vision.bnl;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.cg3;
import com.oplus.aiunit.vision.de3;
import com.oplus.aiunit.vision.du8;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.fo7;
import com.oplus.aiunit.vision.g2l;
import com.oplus.aiunit.vision.gg8;
import com.oplus.aiunit.vision.hs3;
import com.oplus.aiunit.vision.it1;
import com.oplus.aiunit.vision.ixb;
import com.oplus.aiunit.vision.jnl;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ll;
import com.oplus.aiunit.vision.lnl;
import com.oplus.aiunit.vision.ml;
import com.oplus.aiunit.vision.mml;
import com.oplus.aiunit.vision.mq1;
import com.oplus.aiunit.vision.nvk;
import com.oplus.aiunit.vision.o6n;
import com.oplus.aiunit.vision.ol;
import com.oplus.aiunit.vision.q05;
import com.oplus.aiunit.vision.que;
import com.oplus.aiunit.vision.r8j;
import com.oplus.aiunit.vision.rs5;
import com.oplus.aiunit.vision.sml;
import com.oplus.aiunit.vision.sna;
import com.oplus.aiunit.vision.tml;
import com.oplus.aiunit.vision.tr3;
import com.oplus.aiunit.vision.uml;
import com.oplus.aiunit.vision.us5;
import com.oplus.aiunit.vision.vp1;
import com.oplus.aiunit.vision.vs3;
import com.oplus.aiunit.vision.vt8;
import com.oplus.aiunit.vision.wn1;
import com.oplus.aiunit.vision.wt8;
import com.oplus.aiunit.vision.xt8;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.yla;
import com.oplus.aiunit.vision.zt4;
import com.oplus.channel.client.utils.Constants;
import com.oplus.cloudkitlib.file.FileTransferTaskManager;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.business_lib.api.CloudSyncChannelType;
import com.oplus.gallery.business_lib.cloud.DownloadSpec;
import com.oplus.gallery.business_lib.cloud.TransferPriority;
import com.oplus.gallery.foundation.util.ext.LazyObservable;
import com.oplus.gallery.framework.abilities.basecloudability.base.EnvConfig;
import com.oplus.gallery.framework.abilities.basecloudability.sync.BaseConditionManager;
import com.oplus.gallery.framework.abilities.ocloudsync.errorhandling.ErrorHandler;
import com.oplus.gallery.framework.abilities.ocloudsync.sync.MediaIOFile;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tblplayer.misc.IMediaFormat;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.Delegates;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: GallerySyncManager.kt */
@SourceDebugExtension({"SMAP\nGallerySyncManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GallerySyncManager.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/sync/GallerySyncManager\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1036:1\n37#2,2:1037\n1855#3,2:1039\n1855#3,2:1041\n1855#3,2:1043\n1855#3,2:1045\n1855#3,2:1047\n1855#3,2:1049\n*S KotlinDebug\n*F\n+ 1 GallerySyncManager.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/sync/GallerySyncManager\n*L\n378#1:1037,2\n394#1:1039,2\n423#1:1041,2\n476#1:1043,2\n499#1:1045,2\n592#1:1047,2\n604#1:1049,2\n*E\n"})
/* loaded from: classes9.dex */
public final class h {
    public static final boolean B;
    public static final Lazy<h> C;

    /* renamed from: a  reason: collision with root package name */
    public volatile Pair<Integer, lnl> f14205a;
    public volatile Pair<Integer, lnl> b;
    public volatile Pair<Integer, lnl> c;
    public volatile int e;
    public final HandlerC0805h g;
    public final i h;
    public final e i;
    public final d j;
    public final k k;
    public final d l;
    public final l m;
    public final f n;
    public final g o;
    public final List<com.oplus.cloudkitlib.metadata.a<?>> p;
    public final List<ol<?>> q;
    public final FileTransferTaskManager t;
    public final b u;
    public final LazyObservable v;
    public final p w;
    public final Lazy x;
    public final Object y;
    public static final /* synthetic */ KProperty<Object>[] A = {it1.a(h.class, "currentCloudDataVersion", "getCurrentCloudDataVersion()Ljava/lang/Integer;", 0)};
    public static final c z = new c();
    public final Object d = new Object();
    public final jnl f = new jnl();
    public final Object r = new Object();
    public volatile int s = -1;

    /* compiled from: GallerySyncManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        final /* synthetic */ h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(h hVar) {
            super(0);
            this.this$0 = hVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            b bVar = this.this$0.u;
            boolean z = false;
            if (Intrinsics.areEqual(bVar.h, Boolean.FALSE)) {
                BaseConditionManager.TemperatureState temperatureState = bVar.k;
                if ((temperatureState != null && temperatureState.getAllow()) && !bVar.h()) {
                    z = true;
                }
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: GallerySyncManager.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<h> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final h invoke() {
            return new h();
        }
    }

    /* compiled from: GallerySyncManager.kt */
    /* loaded from: classes9.dex */
    public static final class c {
        public static h a() {
            return h.C.getValue();
        }
    }

    /* compiled from: GallerySyncManager.kt */
    @SourceDebugExtension({"SMAP\nGallerySyncManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GallerySyncManager.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/sync/GallerySyncManager$DispatchFileSyncHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1036:1\n1855#2,2:1037\n*S KotlinDebug\n*F\n+ 1 GallerySyncManager.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/sync/GallerySyncManager$DispatchFileSyncHandler\n*L\n953#1:1037,2\n*E\n"})
    /* loaded from: classes9.dex */
    public final class d extends g {
        public final /* synthetic */ h b;

        /* compiled from: GallerySyncManager.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ int $source;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i) {
                super(0);
                this.$source = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "DispatchFileSyncHandler handleMessage source=" + this.$source;
            }
        }

        /* compiled from: GallerySyncManager.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ int $syncSource;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i) {
                super(0);
                this.$syncSource = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "DispatchFileSyncHandler sendSyncMessage source=" + this.$syncSource;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(h hVar, Looper looper) {
            super(looper);
            Intrinsics.checkNotNullParameter(looper, "looper");
            this.b = hVar;
        }

        @Override // com.oplus.gallery.framework.abilities.ocloudsync.sync.h.g, com.oplus.aiunit.vision.mml
        public final void a(int i) {
            kg8.c("GallerySyncManager", 3, new b(i));
            Iterator<T> it = this.b.q.iterator();
            while (it.hasNext()) {
                ol olVar = (ol) it.next();
                kg8.e(olVar.b(), "setStopSyncFlag, isStopSync=true", null);
                olVar.e = true;
            }
            super.a(i);
        }

        @Override // com.oplus.gallery.framework.abilities.ocloudsync.sync.h.g, android.os.Handler
        public final void handleMessage(Message message) {
            Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
            int i = message.what;
            kg8.c("GallerySyncManager", 3, new a(i));
            h hVar = this.b;
            hVar.h.a(i);
            hVar.i.a(i);
        }
    }

    /* compiled from: GallerySyncManager.kt */
    /* loaded from: classes9.dex */
    public final class e extends f<us5> {
        public final a e;
        public final /* synthetic */ h f;

        /* compiled from: GallerySyncManager.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function2<Integer, lnl, Unit> {
            final /* synthetic */ h this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(h hVar) {
                super(2);
                this.this$0 = hVar;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, lnl lnl) {
                invoke(num.intValue(), lnl);
                return Unit.INSTANCE;
            }

            public final void invoke(int i, lnl lnl) {
                Intrinsics.checkNotNullParameter(lnl, "result");
                this.this$0.c = new Pair<>(Integer.valueOf(i), lnl);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(h hVar, Looper looper) {
            super(hVar, looper, "GallerySyncManager.FileSyncHandler.Download");
            Intrinsics.checkNotNullParameter(looper, "looper");
            this.f = hVar;
            this.e = new a(hVar);
        }

        @Override // com.oplus.gallery.framework.abilities.ocloudsync.sync.h.f
        public final List<ol<MediaIOFile<us5>>> b() {
            h hVar = this.f;
            return CollectionsKt.listOf((Object[]) new ml[]{hVar.n, hVar.o});
        }

        @Override // com.oplus.gallery.framework.abilities.ocloudsync.sync.h.f
        public final Function2<Integer, lnl, Unit> c() {
            return this.e;
        }
    }

    /* compiled from: GallerySyncManager.kt */
    @SourceDebugExtension({"SMAP\nGallerySyncManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GallerySyncManager.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/sync/GallerySyncManager$FileSyncHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1036:1\n1855#2,2:1037\n1855#2,2:1039\n288#2,2:1041\n*S KotlinDebug\n*F\n+ 1 GallerySyncManager.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/sync/GallerySyncManager$FileSyncHandler\n*L\n900#1:1037,2\n905#1:1039,2\n941#1:1041,2\n*E\n"})
    /* loaded from: classes9.dex */
    public abstract class f<T> extends g {
        public final String b;
        public boolean c;
        public final /* synthetic */ h d;

        /* compiled from: GallerySyncManager.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ int $source;
            final /* synthetic */ f<T> this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(f<T> fVar, int i) {
                super(0);
                this.this$0 = fVar;
                this.$source = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return this.this$0.b + " handleMessage start source=" + this.$source;
            }
        }

        /* compiled from: GallerySyncManager.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ ol<MediaIOFile<T>> $it;
            final /* synthetic */ lnl $result;
            final /* synthetic */ long $startTime;
            final /* synthetic */ f<T> $this_run;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(f<T> fVar, ol<MediaIOFile<T>> olVar, lnl lnl, long j) {
                super(0);
                this.$this_run = fVar;
                this.$it = olVar;
                this.$result = lnl;
                this.$startTime = j;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder();
                sb.append(this.$this_run.b);
                sb.append(" handleMessage flow=");
                sb.append(this.$it.b());
                sb.append(" result=");
                sb.append(this.$result);
                sb.append(" cost=");
                return gg8.a(System.currentTimeMillis(), this.$startTime, sb);
            }
        }

        /* compiled from: GallerySyncManager.kt */
        /* loaded from: classes9.dex */
        public static final class c extends Lambda implements Function0<String> {
            final /* synthetic */ Ref.ObjectRef<lnl> $finalResult;
            final /* synthetic */ long $startTime;
            final /* synthetic */ f<T> this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(f<T> fVar, Ref.ObjectRef<lnl> objectRef, long j) {
                super(0);
                this.this$0 = fVar;
                this.$finalResult = objectRef;
                this.$startTime = j;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder();
                sb.append(this.this$0.b);
                sb.append(" handleMessage end ");
                sb.append(this.$finalResult.element.c);
                sb.append(" cost=");
                return gg8.a(System.currentTimeMillis(), this.$startTime, sb);
            }
        }

        /* compiled from: GallerySyncManager.kt */
        /* loaded from: classes9.dex */
        public static final class d extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $isFileFlowStopSync;
            final /* synthetic */ f<T> this$0;
            final /* synthetic */ h this$1;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(f<T> fVar, boolean z, h hVar) {
                super(0);
                this.this$0 = fVar;
                this.$isFileFlowStopSync = z;
                this.this$1 = hVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder();
                sb.append(this.this$0.b);
                sb.append(" handleMessage call onSyncFinish. hasMessages(lastSyncSource) = ");
                f<T> fVar = this.this$0;
                sb.append(fVar.hasMessages(fVar.f14206a));
                sb.append(", isFileFlowStopSync = ");
                sb.append(this.$isFileFlowStopSync);
                sb.append(", isSyncing() = ");
                sb.append(this.this$1.h());
                return sb.toString();
            }
        }

        /* compiled from: GallerySyncManager.kt */
        /* loaded from: classes9.dex */
        public static final class e extends Lambda implements Function0<String> {
            final /* synthetic */ int $syncSource;
            final /* synthetic */ f<T> this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public e(f<T> fVar, int i) {
                super(0);
                this.this$0 = fVar;
                this.$syncSource = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return this.this$0.b + " sendSyncMessage source=" + this.$syncSource;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(h hVar, Looper looper, String str) {
            super(looper);
            Intrinsics.checkNotNullParameter(looper, "looper");
            Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
            this.d = hVar;
            this.b = str;
        }

        @Override // com.oplus.gallery.framework.abilities.ocloudsync.sync.h.g, com.oplus.aiunit.vision.mml
        public final synchronized void a(int i) {
            kg8.c("GallerySyncManager", 3, new e(this, i));
            super.a(i);
        }

        public abstract List<ol<MediaIOFile<T>>> b();

        public abstract Function2<Integer, lnl, Unit> c();

        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:47:0x00a9 */
        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:18:0x00a9 */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v0 */
        /* JADX WARN: Type inference failed for: r4v1, types: [boolean] */
        /* JADX WARN: Type inference failed for: r2v0, types: [T, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object, com.oplus.aiunit.vision.lnl[]] */
        /* JADX WARN: Type inference failed for: r0v32 */
        /* JADX WARN: Type inference failed for: r0v33 */
        /* JADX WARN: Type inference failed for: r0v34, types: [T] */
        /* JADX WARN: Type inference failed for: r4v3 */
        /* JADX WARN: Type inference failed for: r0v38 */
        /* JADX WARN: Type inference failed for: r0v39, types: [com.oplus.aiunit.vision.lnl] */
        /* JADX WARN: Type inference failed for: r13v4 */
        /* JADX WARN: Type inference failed for: r0v43 */
        /* JADX WARN: Type inference failed for: r0v44 */
        /* JADX WARN: Type inference failed for: r4v5 */
        /* JADX WARN: Type inference failed for: r4v6 */
        /* JADX WARN: Type inference failed for: r4v7 */
        /* JADX WARN: Type inference failed for: r4v8 */
        /* JADX WARN: Type inference failed for: r4v9 */
        /* JADX WARNING: Unknown variable types count: 8 */
        @Override // com.oplus.gallery.framework.abilities.ocloudsync.sync.h.g, android.os.Handler
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void handleMessage(android.os.Message r21) {
            /*
            // Method dump skipped, instructions count: 346
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.ocloudsync.sync.h.f.handleMessage(android.os.Message):void");
        }
    }

    /* compiled from: GallerySyncManager.kt */
    /* loaded from: classes9.dex */
    public static abstract class g extends mml {

        /* renamed from: a  reason: collision with root package name */
        public int f14206a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(Looper looper) {
            super(looper);
            Intrinsics.checkNotNullParameter(looper, "looper");
        }

        @Override // com.oplus.aiunit.vision.mml
        public synchronized void a(int i) {
            int i2 = i | this.f14206a;
            this.f14206a = i2;
            removeCallbacksAndMessages(null);
            sendEmptyMessage(i2);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
            this.f14206a = 0;
            super.handleMessage(message);
        }
    }

    /* compiled from: GallerySyncManager.kt */
    @SourceDebugExtension({"SMAP\nGallerySyncManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GallerySyncManager.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/sync/GallerySyncManager$MetadataSyncHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1036:1\n1855#2,2:1037\n*S KotlinDebug\n*F\n+ 1 GallerySyncManager.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/sync/GallerySyncManager$MetadataSyncHandler\n*L\n770#1:1037,2\n*E\n"})
    /* renamed from: com.oplus.gallery.framework.abilities.ocloudsync.sync.h$h  reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public final class HandlerC0805h extends g {
        public boolean b;
        public final /* synthetic */ h c;

        /* compiled from: GallerySyncManager.kt */
        /* renamed from: com.oplus.gallery.framework.abilities.ocloudsync.sync.h$h$a */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ h this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(h hVar) {
                super(0);
                this.this$0 = hVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "MetadataSyncHandler handleMessage start source=" + this.this$0.s;
            }
        }

        /* compiled from: GallerySyncManager.kt */
        /* renamed from: com.oplus.gallery.framework.abilities.ocloudsync.sync.h$h$b */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "MetadataSyncHandler handleMessage skip sync";
            }
        }

        /* compiled from: GallerySyncManager.kt */
        /* renamed from: com.oplus.gallery.framework.abilities.ocloudsync.sync.h$h$c */
        /* loaded from: classes9.dex */
        public static final class c extends Lambda implements Function0<String> {
            final /* synthetic */ com.oplus.cloudkitlib.metadata.a<?> $it;
            final /* synthetic */ lnl $result;
            final /* synthetic */ long $startTime;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(com.oplus.cloudkitlib.metadata.a<?> aVar, lnl lnl, long j) {
                super(0);
                this.$it = aVar;
                this.$result = lnl;
                this.$startTime = j;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("MetadataSyncHandler handleMessage flow=");
                sb.append(this.$it.v());
                sb.append(" result=");
                sb.append(this.$result);
                sb.append(" cost=");
                return gg8.a(System.currentTimeMillis(), this.$startTime, sb);
            }
        }

        /* compiled from: GallerySyncManager.kt */
        /* renamed from: com.oplus.gallery.framework.abilities.ocloudsync.sync.h$h$d */
        /* loaded from: classes9.dex */
        public static final class d extends Lambda implements Function0<String> {
            final /* synthetic */ Ref.ObjectRef<lnl> $finalResult;
            final /* synthetic */ long $startTime;
            final /* synthetic */ h this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(h hVar, Ref.ObjectRef<lnl> objectRef, long j) {
                super(0);
                this.this$0 = hVar;
                this.$finalResult = objectRef;
                this.$startTime = j;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("MetadataSyncHandler handleMessage end source=");
                sb.append(this.this$0.s);
                sb.append(" metadataResult=");
                sb.append(this.$finalResult.element.c);
                sb.append(" cost=");
                return gg8.a(System.currentTimeMillis(), this.$startTime, sb);
            }
        }

        /* compiled from: GallerySyncManager.kt */
        /* renamed from: com.oplus.gallery.framework.abilities.ocloudsync.sync.h$h$e */
        /* loaded from: classes9.dex */
        public static final class e extends Lambda implements Function0<String> {
            final /* synthetic */ Ref.ObjectRef<lnl> $finalResult;
            final /* synthetic */ h this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public e(Ref.ObjectRef<lnl> objectRef, h hVar) {
                super(0);
                this.$finalResult = objectRef;
                this.this$0 = hVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "MetadataSyncHandler handleMessage call onSyncFinish. finalResult.isSuccess = " + this.$finalResult.element.b + ", isSyncing() = " + this.this$0.h();
            }
        }

        /* compiled from: GallerySyncManager.kt */
        /* renamed from: com.oplus.gallery.framework.abilities.ocloudsync.sync.h$h$f */
        /* loaded from: classes9.dex */
        public static final class f extends Lambda implements Function0<String> {
            public static final f INSTANCE = new f();

            public f() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "MetadataSyncHandler sendSyncMessage";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public HandlerC0805h(h hVar, Looper looper) {
            super(looper);
            Intrinsics.checkNotNullParameter(looper, "looper");
            this.c = hVar;
        }

        @Override // com.oplus.gallery.framework.abilities.ocloudsync.sync.h.g, com.oplus.aiunit.vision.mml
        public final synchronized void a(int i) {
            super.a(i);
            kg8.c("GallerySyncManager", 3, f.INSTANCE);
        }

        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:168:0x01fc */
        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:98:0x01fc */
        /* JADX DEBUG: Multi-variable search result rejected for r5v8, resolved type: com.oplus.aiunit.vision.lnl[] */
        /* JADX DEBUG: Multi-variable search result rejected for r15v2, resolved type: com.oplus.aiunit.vision.lnl */
        /* JADX DEBUG: Multi-variable search result rejected for r15v3, resolved type: T */
        /* JADX DEBUG: Multi-variable search result rejected for r15v4, resolved type: T */
        /* JADX DEBUG: Multi-variable search result rejected for r15v5, resolved type: T */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v0, types: [T, com.oplus.aiunit.vision.lnl] */
        /* JADX WARN: Type inference failed for: r15v6, types: [com.oplus.aiunit.vision.lnl] */
        /* JADX WARNING: Code restructure failed: missing block: B:27:0x0097, code lost:
            if (r4 != null) goto L_0x0099;
         */
        /* JADX WARNING: Removed duplicated region for block: B:133:0x02da  */
        /* JADX WARNING: Removed duplicated region for block: B:164:0x02f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:60:0x0115  */
        /* JADX WARNING: Removed duplicated region for block: B:62:0x011a  */
        /* JADX WARNING: Removed duplicated region for block: B:65:0x011f  */
        /* JADX WARNING: Removed duplicated region for block: B:68:0x0134  */
        /* JADX WARNING: Removed duplicated region for block: B:69:0x013e  */
        @Override // com.oplus.gallery.framework.abilities.ocloudsync.sync.h.g, android.os.Handler
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void handleMessage(android.os.Message r17) {
            /*
            // Method dump skipped, instructions count: 789
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.ocloudsync.sync.h.HandlerC0805h.handleMessage(android.os.Message):void");
        }
    }

    /* compiled from: GallerySyncManager.kt */
    /* loaded from: classes9.dex */
    public final class i extends f<o6n> {
        public final a e;
        public final /* synthetic */ h f;

        /* compiled from: GallerySyncManager.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function2<Integer, lnl, Unit> {
            final /* synthetic */ h this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(h hVar) {
                super(2);
                this.this$0 = hVar;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, lnl lnl) {
                invoke(num.intValue(), lnl);
                return Unit.INSTANCE;
            }

            public final void invoke(int i, lnl lnl) {
                Intrinsics.checkNotNullParameter(lnl, "result");
                this.this$0.b = new Pair<>(Integer.valueOf(i), lnl);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(h hVar, Looper looper) {
            super(hVar, looper, "GallerySyncManager.FileSyncHandler.Upload");
            Intrinsics.checkNotNullParameter(looper, "looper");
            this.f = hVar;
            this.e = new a(hVar);
        }

        @Override // com.oplus.gallery.framework.abilities.ocloudsync.sync.h.f
        public final List<ol<MediaIOFile<o6n>>> b() {
            return CollectionsKt.listOf(this.f.m);
        }

        @Override // com.oplus.gallery.framework.abilities.ocloudsync.sync.h.f
        public final Function2<Integer, lnl, Unit> c() {
            return this.e;
        }
    }

    /* compiled from: GallerySyncManager.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class j {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14207a;

        static {
            int[] iArr = new int[CloudSyncState.values().length];
            try {
                iArr[CloudSyncState.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CloudSyncState.FINISH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CloudSyncState.DEFAULT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f14207a = iArr;
        }
    }

    /* compiled from: GallerySyncManager.kt */
    /* loaded from: classes9.dex */
    public static final class k implements sna {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ h f14208a;

        public k(h hVar) {
            this.f14208a = hVar;
        }

        @Override // com.oplus.aiunit.vision.sna
        public final lnl a(int i) {
            h hVar = this.f14208a;
            hVar.u.c();
            return hVar.u.n(i);
        }
    }

    /* compiled from: GallerySyncManager.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<Integer> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(bq4.f("cloud_data_version", 0));
        }
    }

    /* compiled from: GallerySyncManager.kt */
    /* loaded from: classes9.dex */
    public static final class n implements FileTransferTaskManager.b<MediaIOFile<us5>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ us5 f14209a;
        public final /* synthetic */ rs5 b;
        public final /* synthetic */ h c;

        public n(us5 us5, rs5 rs5, h hVar) {
            this.f14209a = us5;
            this.b = rs5;
            this.c = hVar;
        }

        @Override // com.oplus.cloudkitlib.file.FileTransferTaskManager.b
        public final void a(CloudDataType cloudDataType, List list, List list2) {
            Intrinsics.checkNotNullParameter(list, "successFileList");
            Intrinsics.checkNotNullParameter(list2, "errorFileList");
            Intrinsics.checkNotNullParameter(cloudDataType, "cloudDateType");
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.heytap.cloudkit.libsync.service.CloudIOFile, com.heytap.cloudkit.libsync.service.CloudDataType, com.oplus.aiunit.vision.q05] */
        @Override // com.oplus.cloudkitlib.file.FileTransferTaskManager.b
        public final void b(MediaIOFile<us5> mediaIOFile, CloudDataType cloudDataType, q05 q05) {
            Intrinsics.checkNotNullParameter(mediaIOFile, BusinessConstants.AI_RECALL_RESOURCE_FILE);
            Intrinsics.checkNotNullParameter(cloudDataType, "cloudDateType");
            Intrinsics.checkNotNullParameter(q05, "customCloudKitError");
            if (q05.f8766a.getSubServerErrorCode() == 9400 && !this.f14209a.f10956a.isOrigin()) {
                DownloadSpec downloadSpec = DownloadSpec.ORIGIN;
                rs5 rs5 = this.b;
                rs5.getClass();
                Intrinsics.checkNotNullParameter(downloadSpec, "<set-?>");
                rs5.l = downloadSpec;
                this.c.f(rs5);
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.heytap.cloudkit.libsync.service.CloudIOFile, com.heytap.cloudkit.libsync.service.CloudDataType, double] */
        @Override // com.oplus.cloudkitlib.file.FileTransferTaskManager.b
        public final void onProgress(MediaIOFile<us5> mediaIOFile, CloudDataType cloudDataType, double d) {
            Intrinsics.checkNotNullParameter(mediaIOFile, BusinessConstants.AI_RECALL_RESOURCE_FILE);
            Intrinsics.checkNotNullParameter(cloudDataType, "cloudDateType");
        }
    }

    /* compiled from: GallerySyncManager.kt */
    /* loaded from: classes9.dex */
    public static final class o extends Lambda implements Function0<ErrorHandler> {
        public static final o INSTANCE = new o();

        public o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ErrorHandler invoke() {
            return new ErrorHandler();
        }
    }

    /* compiled from: GallerySyncManager.kt */
    /* loaded from: classes9.dex */
    public static final class p implements sna {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ h f14210a;

        public p(h hVar) {
            this.f14210a = hVar;
        }

        @Override // com.oplus.aiunit.vision.sna
        public final lnl a(int i) {
            h hVar = this.f14210a;
            hVar.u.c();
            b bVar = hVar.u;
            bVar.d(3, false);
            return bVar.m(i);
        }
    }

    /* compiled from: GallerySyncManager.kt */
    /* loaded from: classes9.dex */
    public static final class q extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(boolean z) {
            super(0);
            this.$it = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isSyncing, " + this.$it;
        }
    }

    /* compiled from: GallerySyncManager.kt */
    /* loaded from: classes9.dex */
    public static final class r implements sna {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ h f14211a;

        public r(h hVar) {
            this.f14211a = hVar;
        }

        @Override // com.oplus.aiunit.vision.sna
        public final lnl a(int i) {
            h hVar = this.f14211a;
            hVar.u.c();
            b bVar = hVar.u;
            bVar.d(3, false);
            return bVar.m(i | 8);
        }
    }

    /* compiled from: GallerySyncManager.kt */
    /* loaded from: classes9.dex */
    public static final class s extends Lambda implements Function0<String> {
        public static final s INSTANCE = new s();

        public s() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "stopAll";
        }
    }

    /* compiled from: GallerySyncManager.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.sync.GallerySyncManager$stopAll$2", f = "GallerySyncManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nGallerySyncManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GallerySyncManager.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/sync/GallerySyncManager$stopAll$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1036:1\n1855#2,2:1037\n1855#2,2:1039\n*S KotlinDebug\n*F\n+ 1 GallerySyncManager.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/sync/GallerySyncManager$stopAll$2\n*L\n447#1:1037,2\n451#1:1039,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class t extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ h this$0;

        /* compiled from: GallerySyncManager.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ h this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(h hVar) {
                super(0);
                this.this$0 = hVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "stopAll syncingMetadataSource=" + this.this$0.s;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(h hVar, Continuation<? super t> continuation) {
            super(2, continuation);
            this.this$0 = hVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new t(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                kg8.c("GallerySyncManager", 3, new a(this.this$0));
                if (this.this$0.s != -1) {
                    Iterator<T> it = this.this$0.p.iterator();
                    while (it.hasNext()) {
                        ((com.oplus.cloudkitlib.metadata.a) it.next()).z(null);
                    }
                }
                Iterator<T> it2 = this.this$0.q.iterator();
                while (it2.hasNext()) {
                    ol olVar = (ol) it2.next();
                    olVar.d = true;
                    olVar.c.j();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((t) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: GallerySyncManager.kt */
    /* loaded from: classes9.dex */
    public static final class u extends Lambda implements Function0<String> {
        public static final u INSTANCE = new u();

        public u() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "triggerSync, not start";
        }
    }

    /* compiled from: GallerySyncManager.kt */
    /* loaded from: classes9.dex */
    public static final class v extends Lambda implements Function0<String> {
        public static final v INSTANCE = new v();

        public v() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "triggerSync, is only download origin data";
        }
    }

    /* compiled from: GallerySyncManager.kt */
    /* loaded from: classes9.dex */
    public static final class w extends Lambda implements Function0<String> {
        final /* synthetic */ int $source;
        final /* synthetic */ int $sourceFlag;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public w(int i, int i2) {
            super(0);
            this.$sourceFlag = i;
            this.$source = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "triggerSync initSource:" + g2l.c(this.$sourceFlag) + ", finalSource:" + g2l.c(this.$source);
        }
    }

    static {
        boolean z2 = true;
        if (fo7.j("debug.gallery.cloudkit.test", 0) != 1) {
            z2 = false;
        }
        B = z2;
        C = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) b.INSTANCE);
    }

    public h() {
        EnvConfig envConfig;
        Context context = zt4.f13129a;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        this.u = new b(context);
        this.v = com.oplus.gallery.foundation.util.ext.a.a(Delegates.INSTANCE, l.INSTANCE, LazyObservable.Type.ATOMIC, m.INSTANCE);
        r rVar = new r(this);
        p pVar = new p(this);
        this.w = pVar;
        k kVar = new k(this);
        this.x = LazyKt.lazy(o.INSTANCE);
        this.y = new Object();
        HandlerThread a2 = de3.a("GallerySyncManager.Metadata");
        Unit unit = Unit.INSTANCE;
        Looper looper = a2.getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
        HandlerC0805h hVar = new HandlerC0805h(this, looper);
        this.g = hVar;
        HandlerThread handlerThread = new HandlerThread("GallerySyncManager.FileSyncHandler.Upload");
        handlerThread.start();
        Looper looper2 = handlerThread.getLooper();
        Intrinsics.checkNotNullExpressionValue(looper2, "getLooper(...)");
        this.h = new i(this, looper2);
        HandlerThread handlerThread2 = new HandlerThread("GallerySyncManager.FileSyncHandler.Download");
        handlerThread2.start();
        Looper looper3 = handlerThread2.getLooper();
        Intrinsics.checkNotNullExpressionValue(looper3, "getLooper(...)");
        this.i = new e(this, looper3);
        Looper mainLooper = Looper.getMainLooper();
        Intrinsics.checkNotNullExpressionValue(mainLooper, "getMainLooper(...)");
        this.j = new d(this, mainLooper);
        if (B) {
            envConfig = EnvConfig.PROCESS_TEST;
        } else {
            envConfig = EnvConfig.RELEASE;
        }
        FileTransferTaskManager fileTransferTaskManager = new FileTransferTaskManager(envConfig, 3, pVar);
        this.t = fileTransferTaskManager;
        Context context3 = zt4.f13129a;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context3 = null;
        }
        k kVar2 = new k(context3, rVar, hVar);
        this.k = kVar2;
        Context context4 = zt4.f13129a;
        if (context4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context4 = null;
        }
        e eVar = new e(context4, kVar);
        Context context5 = zt4.f13129a;
        if (context5 != null) {
            context2 = context5;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        d dVar = new d(context2, kVar, hVar);
        this.l = dVar;
        this.p = CollectionsKt.listOf((Object[]) new com.oplus.cloudkitlib.metadata.a[]{kVar2, eVar, dVar});
        l lVar = new l(pVar, hVar, fileTransferTaskManager);
        this.m = lVar;
        f fVar = new f(pVar, hVar, fileTransferTaskManager);
        this.n = fVar;
        g gVar = new g(pVar, hVar, fileTransferTaskManager);
        this.o = gVar;
        this.q = CollectionsKt.listOf((Object[]) new ol[]{lVar, fVar, gVar});
        boolean z2 = anl.f2006a;
        a aVar = new a(this);
        Intrinsics.checkNotNullParameter(aVar, TrackHelper.KEY_ACTION_NAME);
        anl.g = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Long, java.lang.Number] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void a(com.oplus.gallery.framework.abilities.ocloudsync.sync.h r10, com.oplus.aiunit.vision.lnl r11, int r12) {
        /*
        // Method dump skipped, instructions count: 497
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.ocloudsync.sync.h.a(com.oplus.gallery.framework.abilities.ocloudsync.sync.h, com.oplus.aiunit.vision.lnl, int):void");
    }

    public static final void b(h hVar, lnl lnl) {
        hVar.getClass();
        kg8.c("GallerySyncManager", 3, du8.INSTANCE);
        boolean z2 = anl.f2006a;
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter("file end", "entrance");
        Intrinsics.checkNotNullParameter(lnl, "syncResult");
        if (anl.f2006a) {
            synchronized (anl.e) {
                tml tml = anl.b;
                if (tml != null) {
                    anl.b = new tml();
                    boolean z3 = true;
                    anl.d = true;
                    Unit unit = Unit.INSTANCE;
                    kg8.i("SyncLinkTrackManager", new bnl("file end", lnl), 2);
                    anl.k(context, false);
                    if (lnl.b) {
                        int a2 = tml.a("cmdrc");
                        int a3 = tml.a("cmdbc");
                        int a4 = tml.a("carc");
                        int a5 = tml.a("cabc");
                        int a6 = tml.a("cuic");
                        int a7 = tml.a("cuvc");
                        int a8 = tml.a("cdtc");
                        int a9 = tml.a("cdcc");
                        int a10 = tml.a("cdioc");
                        int a11 = tml.a("cdvoc");
                        if (a2 + a3 + a4 + a5 + a6 + a7 + a8 + a9 + a10 + a11 <= 0) {
                            z3 = false;
                        }
                        if (sml.c()) {
                            kg8.i("SyncLinkTrackEntity", new uml(z3, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11), 2);
                        }
                        if (!z3) {
                            kg8.e("SyncLinkTrackManager", "trackFinish, success, isRedundantSync, return", null);
                        }
                    }
                    anl.c(context, tml, 0);
                }
            }
        }
        hVar.f.a(lnl);
        Context context2 = zt4.f13129a;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context2 = null;
        }
        Intrinsics.checkNotNullParameter(context2, "context");
        if (tr3.a(context2, "have_bulk_cloud_files_need_to_download", false) && ixb.h() < 100) {
            kg8.e("BackgroundDownloadStrategy", "checkDownloadInChargeStatus, no need BG Charge Download", null);
            kg8.b("CloudStatusPref", 3, "setHaveBulkFileNeedToDownload, haveBulkFileNeedToDownload = false");
            tr3.d(context2, "have_bulk_cloud_files_need_to_download", false);
        }
        hVar.g.f14206a = 0;
        hVar.i.f14206a = 0;
        hVar.h.f14206a = 0;
        hVar.j.f14206a = 0;
        au3.d().n = false;
        au3.d().o = false;
        au3 d2 = au3.d();
        d2.getClass();
        long longValue = ixb.p().getSecond().longValue();
        if (longValue == 0) {
            yla yla = (yla) ((GalleryApplication) d2.f2086a.getApplicationContext()).a(yla.class);
            if (yla != null) {
                try {
                    yla.E8(false);
                } catch (Throwable th) {
                    try {
                        yla.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            if (yla != null) {
                yla.close();
            }
        }
        vp1.d("checkAllOriginFilesDownloadComplete needToDownloadSize: ", longValue, "CloudSyncStatusManager", 3);
        if (lnl.b) {
            ErrorHandler.RetryScheduler retryScheduler = (ErrorHandler.RetryScheduler) ((ErrorHandler) hVar.x.getValue()).f14184a.getValue();
            PendingIntent pendingIntent = retryScheduler.c;
            if (pendingIntent != null) {
                kg8.c("ErrorHandler", 3, com.oplus.gallery.framework.abilities.ocloudsync.errorhandling.b.INSTANCE);
                Context context3 = zt4.f13129a;
                if (context3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context3 = null;
                }
                AlarmManager alarmManager = (AlarmManager) context3.getSystemService(AlarmManager.class);
                if (alarmManager != null) {
                    alarmManager.cancel(pendingIntent);
                }
            }
            retryScheduler.c = null;
            hVar.u.l();
        }
        if (ixb.p().getSecond().longValue() == 0 && e01.j().c() && bq4.e("heytap_downloading_origin_manually", false, 4)) {
            e01.c().q0(CloudSyncChannelType.OPLUS_CHANNEL).C(false);
        }
        e01.f().q();
    }

    public static final void c(h hVar) {
        int i2;
        hVar.getClass();
        KProperty<?>[] kPropertyArr = A;
        KProperty<?> kProperty = kPropertyArr[0];
        LazyObservable lazyObservable = hVar.v;
        Integer num = (Integer) lazyObservable.getValue(hVar, kProperty);
        if (num != null) {
            i2 = num.intValue();
        } else {
            i2 = 0;
        }
        if (i2 < 3) {
            kg8.c("GallerySyncManager", 3, new xt8(i2));
            hs3.b().a(false, true);
            lazyObservable.setValue(hVar, kPropertyArr[0], 3);
        }
        hs3 b2 = hs3.b();
        if (b2.d) {
            b2.d = false;
            kg8.e("CloudSyncDataManager", "clearErrorStatus, start.", null);
            try {
                vs3.j();
                vs3.i();
            } catch (Exception e2) {
                mq1.b("clearErrorStatus, e=", e2, "CloudSyncFileUtils", null);
            }
            kg8.e("CloudSyncDataManager", "clearErrorStatus, end.", null);
        }
        hVar.i(CloudSyncState.START);
    }

    public final void d(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "fileParams");
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            MediaIOFile.Companion.getClass();
            MediaIOFile a2 = MediaIOFile.a.a((us5) it.next());
            if (a2 != null) {
                arrayList2.add(a2);
            }
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new vt8(this, arrayList2, null), 2, null);
    }

    public final void e(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "fileParams");
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            MediaIOFile.Companion.getClass();
            MediaIOFile b2 = MediaIOFile.a.b((o6n) it.next());
            if (b2 != null) {
                arrayList2.add(b2);
            }
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new wt8(this, arrayList2, null), 2, null);
    }

    @SuppressLint({"VisibleForTests"})
    @WorkerThread
    public final int f(rs5 rs5) {
        boolean z2;
        Intrinsics.checkNotNullParameter(rs5, "downloadData");
        DownloadSpec downloadSpec = rs5.l;
        int i2 = rs5.h;
        if (i2 == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && downloadSpec == DownloadSpec.THUMB) {
            downloadSpec = DownloadSpec.COMPRESSED;
        }
        DownloadSpec a2 = nvk.a(downloadSpec, i2, rs5.k, rs5.i, rs5.d, rs5.j);
        Intrinsics.checkNotNullParameter(rs5, "downloadData");
        Intrinsics.checkNotNullParameter(a2, "downloadSpec");
        us5 us5 = new us5(a2, rs5.d, rs5.i, rs5.c, rs5.e, rs5.f9597a, rs5.h, rs5.f, rs5.g, VideoUtils.VIDEO_RESOLUTION_1920);
        ContentValues contentValues = new ContentValues();
        contentValues.put("_auto_download_origin", (Integer) 1);
        vs3.s(us5, contentValues);
        MediaIOFile.Companion.getClass();
        MediaIOFile a3 = MediaIOFile.a.a(us5);
        if (a3 == null) {
            return 0;
        }
        g gVar = this.o;
        TransferPriority transferPriority = rs5.m;
        n nVar = new n(us5, rs5, this);
        gVar.getClass();
        Intrinsics.checkNotNullParameter(transferPriority, IMediaFormat.KEY_PRIORITY);
        Intrinsics.checkNotNullParameter(a3, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        lnl a4 = gVar.f8098a.a(1046);
        if (!a4.b) {
            gVar.f(CollectionsKt.listOf(a3), a4, nVar);
            return 0;
        }
        FileTransferTaskManager fileTransferTaskManager = gVar.c;
        ll llVar = new ll(gVar, nVar, a4);
        fileTransferTaskManager.getClass();
        Intrinsics.checkNotNullParameter(transferPriority, IMediaFormat.KEY_PRIORITY);
        Intrinsics.checkNotNullParameter(a3, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        Intrinsics.checkNotNullParameter(llVar, Constants.METHOD_CALLBACK);
        kg8.c("FileTransferTaskManager", 3, new com.oplus.cloudkitlib.file.b(transferPriority, fileTransferTaskManager, a3));
        HashMap hashMap = new HashMap(1);
        String key = a3.getKey(cg3.a(a3));
        Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
        List<FileTransferTaskManager.d> list = null;
        hashMap.put(key, null);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(a3);
        FileTransferTaskManager.c cVar = new FileTransferTaskManager.c(fileTransferTaskManager, llVar, hashMap, a3, arrayList, arrayList2);
        synchronized (fileTransferTaskManager.k) {
            if (fileTransferTaskManager.b(1046, transferPriority, a3, cVar, null)) {
                list = fileTransferTaskManager.f(arrayList3.size(), transferPriority, CollectionsKt.listOf(a3));
                Unit unit = Unit.INSTANCE;
            } else {
                hashMap.remove(a3.getKey(cg3.a(a3)));
            }
        }
        if (list != null) {
            for (FileTransferTaskManager.d dVar : list) {
                kg8.b("FileTransferTaskManager", 3, "[enqueue] need pause task file path: " + que.b.a(dVar.b.getFilePath()) + " priority=" + dVar.c);
                fileTransferTaskManager.l(dVar, cg3.a(dVar.b), 2, 100);
            }
        }
        fileTransferTaskManager.n();
        return cVar.f;
    }

    public final Long g() {
        boolean z2;
        k kVar = this.k;
        kVar.getClass();
        boolean z3 = true;
        com.oplus.gallery.framework.abilities.ocloudsync.a.a().setEnableCtaRequest(true);
        CloudMetaDataServerCount metaDataServerCount = com.oplus.gallery.framework.abilities.ocloudsync.a.a().getMetaDataServerCount("albumMetadata", "albumMetadata", 0);
        kg8.e(kVar.k, "getMediaMetadataCount getMetaDataServerCount=" + metaDataServerCount, null);
        if (metaDataServerCount == null) {
            return null;
        }
        if (CloudBizError.getByCode(metaDataServerCount.getError().getBizErrorCode()) == CloudBizError.SUCCESS) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            metaDataServerCount = null;
        }
        if (metaDataServerCount == null) {
            return null;
        }
        Long valueOf = Long.valueOf(metaDataServerCount.getMetadataServerCount());
        if (valueOf.longValue() < 0) {
            z3 = false;
        }
        if (z3) {
            return valueOf;
        }
        return null;
    }

    public final boolean h() {
        boolean z2;
        if (this.g.b || this.h.c || this.i.c) {
            z2 = true;
        } else {
            z2 = false;
        }
        kg8.c("GallerySyncManager", 3, new q(z2));
        return z2;
    }

    @WorkerThread
    public final void i(CloudSyncState cloudSyncState) {
        synchronized (this.d) {
            int i2 = j.f14207a[cloudSyncState.ordinal()];
            if (i2 == 1) {
                this.e++;
                if (this.e == 1) {
                    com.oplus.gallery.framework.abilities.ocloudsync.a.a().setSyncState(cloudSyncState);
                } else {
                    Unit unit = Unit.INSTANCE;
                }
            } else if (i2 == 2) {
                this.e--;
                if (this.e == 0) {
                    com.oplus.gallery.framework.abilities.ocloudsync.a.a().setSyncState(cloudSyncState);
                } else {
                    Unit unit2 = Unit.INSTANCE;
                }
            } else if (i2 == 3) {
                com.oplus.gallery.framework.abilities.ocloudsync.a.a().setSyncState(cloudSyncState);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final void j() {
        kg8.c("GallerySyncManager", 3, s.INSTANCE);
        this.g.removeCallbacksAndMessages(null);
        this.h.removeCallbacksAndMessages(null);
        this.i.removeCallbacksAndMessages(null);
        this.j.removeCallbacksAndMessages(null);
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new t(this, null), 2, null);
    }

    public final void k() {
        String str = wn1.f11772a;
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        r8j.k(context, wn1.f11772a, "key_last_ignore_save_power_time", System.currentTimeMillis());
        l(22);
    }

    public final void l(int i2) {
        boolean z2;
        int i3;
        this.u.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        String str = wn1.f11772a;
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        long e2 = r8j.e(context, wn1.f11772a, "key_last_ignore_save_power_time", 0);
        if (currentTimeMillis <= e2 || currentTimeMillis - e2 >= 43200000) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            i3 = i2 | 4 | 16 | 2;
        } else {
            i3 = i2;
        }
        if (i3 == -1) {
            kg8.c("GallerySyncManager", 3, u.INSTANCE);
            return;
        }
        if (g2l.d(i3, 256)) {
            kg8.c("GallerySyncManager", 3, v.INSTANCE);
            this.i.a(i3);
        } else {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new j(this, null), 2, null);
            this.g.a(i3);
        }
        kg8.H("GallerySyncManager", 3, new w(i2, i3));
    }

    /* compiled from: GallerySyncManager.kt */
    @SourceDebugExtension({"SMAP\nGallerySyncManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GallerySyncManager.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/sync/GallerySyncManager$currentCloudDataVersion$3\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,1036:1\n29#2:1037\n81#3:1038\n*S KotlinDebug\n*F\n+ 1 GallerySyncManager.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/sync/GallerySyncManager$currentCloudDataVersion$3\n*L\n136#1:1037\n136#1:1038\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function2<Integer, Integer, Unit> {
        public static final m INSTANCE = new m();

        public m() {
            super(2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Throwable] */
        public final void invoke(Integer num, Integer num2) {
            if (num != null) {
                Context context = zt4.f13129a;
                th = 0;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = th;
                }
                Context applicationContext = context.getApplicationContext();
                GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : th;
                yla yla = (yla) (galleryApplication != null ? galleryApplication.a(yla.class) : th);
                if (yla != null) {
                    try {
                        yla.y4(num.intValue());
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } finally {
                            AutoCloseableKt.closeFinally(yla, th);
                        }
                    }
                }
            }
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
            invoke(num, num2);
            return Unit.INSTANCE;
        }
    }
}
