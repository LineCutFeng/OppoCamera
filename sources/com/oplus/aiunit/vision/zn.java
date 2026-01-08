package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.metadata.helper.CloudBackupRequestSource;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudBackupResponseError;
import com.oplus.cloudkitlib.metadata.BackupDataResult;
import com.oplus.cloudkitlib.metadata.b;
import com.oplus.cloudkitlib.util.CloudDebugUtil;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.framework.abilities.basecloudability.base.EnvConfig;
import com.oplus.gallery.framework.abilities.ocloudsync.statistics.CloudSyncTrackHelper;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;

/* compiled from: AbsMetadataFlow.kt */
@SourceDebugExtension({"SMAP\nAbsMetadataFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbsMetadataFlow.kt\ncom/oplus/cloudkitlib/metadata/AbsMetadataFlow$backup$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,476:1\n1#2:477\n*E\n"})
/* loaded from: classes7.dex */
public final class zn extends mz1<wn<?>> {
    public final /* synthetic */ com.oplus.cloudkitlib.metadata.a<wn<?>> d;
    public final /* synthetic */ Ref.ObjectRef<lnl> e;
    public final /* synthetic */ int f;
    public final /* synthetic */ Ref.BooleanRef g;
    public final /* synthetic */ boolean h;

    /* compiled from: AbsMetadataFlow.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ BackupDataResult<wn<?>> $backupResult;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(BackupDataResult<wn<?>> backupDataResult) {
            super(0);
            this.$backupResult = backupDataResult;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "backup: backupResult=" + this.$backupResult.c;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zn(ArrayList arrayList, com.oplus.cloudkitlib.metadata.a aVar, Ref.ObjectRef objectRef, int i, Ref.BooleanRef booleanRef, boolean z) {
        super(arrayList, 500);
        this.d = aVar;
        this.e = objectRef;
        this.f = i;
        this.g = booleanRef;
        this.h = z;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.List<com.oplus.aiunit.vision.wn<?>>] */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:94:0x0222 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:86:0x02fe */
    /* JADX DEBUG: Multi-variable search result rejected for r1v7, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r9v1, resolved type: com.oplus.cloudkitlib.metadata.BackupDataResult$BackupError[] */
    /* JADX DEBUG: Multi-variable search result rejected for r15v0, resolved type: com.oplus.cloudkitlib.metadata.BackupDataResult$BackupError */
    /* JADX DEBUG: Multi-variable search result rejected for r15v1, resolved type: com.oplus.cloudkitlib.metadata.BackupDataResult$BackupError */
    /* JADX DEBUG: Multi-variable search result rejected for r15v3, resolved type: com.oplus.cloudkitlib.metadata.BackupDataResult$BackupError */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.oplus.aiunit.vision.lnl] */
    /* JADX WARN: Type inference failed for: r1v13, types: [com.oplus.aiunit.vision.lnl] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    @Override // com.oplus.aiunit.vision.mz1
    public final List<wn<?>> b(List<? extends wn<?>> list) {
        T t;
        Unit unit;
        boolean z;
        Iterator it;
        BackupDataResult.BackupError backupError;
        String str;
        Object obj;
        g4a g4a;
        int i;
        long j;
        Intrinsics.checkNotNullParameter(list, "items");
        Throwable th = null;
        if (this.d.d) {
            kg8.e(this.d.v(), "backup, processOneBatch, stopAll", null);
            this.c = true;
            return CollectionsKt.emptyList();
        }
        kg8.e(this.d.v(), "backup, processOneBatch items.size=" + list.size(), null);
        Ref.ObjectRef<lnl> objectRef = this.e;
        com.oplus.cloudkitlib.metadata.a<wn<?>> aVar = this.d;
        int i2 = this.f;
        aVar.getClass();
        boolean z2 = false;
        if (list.isEmpty()) {
            t = new lnl(true, 0);
        } else {
            lnl a2 = aVar.b.a(i2);
            if (a2.b) {
                if (aVar.r() == EnvConfig.PROCESS_TEST) {
                    Iterator<T> it2 = list.iterator();
                    while (it2.hasNext()) {
                        kg8.e(aVar.v(), "startBackupMetaData " + ((wn) it2.next()), null);
                    }
                }
                jnl jnl = new jnl();
                EnvConfig r = aVar.r();
                Intrinsics.checkNotNullParameter(r, "envConfig");
                Intrinsics.checkNotNullParameter(list, "backupList");
                Intrinsics.checkNotNullParameter(aVar, "iMetaDataListener");
                if (CloudDebugUtil.d(r, 201)) {
                    jnl jnl2 = new jnl();
                    CloudDebugUtil.b(new xpk(1, aVar, jnl2));
                    a2 = jnl2.b(0);
                } else if (CloudDebugUtil.d(r, 202)) {
                    jnl jnl3 = new jnl();
                    CloudDebugUtil.b(new gf3(0, aVar, jnl3));
                    a2 = jnl3.b(0);
                } else if (CloudDebugUtil.d(r, EventType.SCENE_MODE_AUDIO_IN)) {
                    jnl jnl4 = new jnl();
                    CloudDebugUtil.b(new Runnable(list, aVar, jnl4) { // from class: com.oplus.aiunit.vision.hf3

                        /* renamed from: a  reason: collision with root package name */
                        public final /* synthetic */ List f5042a;
                        public final /* synthetic */ b b;
                        public final /* synthetic */ jnl c;

                        {
                            this.f5042a = r1;
                            this.b = r2;
                            this.c = r3;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            List<wn> list2 = this.f5042a;
                            Intrinsics.checkNotNullParameter(list2, "$backupList");
                            b bVar = this.b;
                            Intrinsics.checkNotNullParameter(bVar, "$iMetaDataListener");
                            jnl jnl5 = this.c;
                            Intrinsics.checkNotNullParameter(jnl5, "$syncLock");
                            kg8.e("CloudDebugUtil", "backupMetaData debug on error", null);
                            ArrayList arrayList = new ArrayList();
                            for (wn wnVar : list2) {
                                CloudBackupResponseError cloudBackupResponseError = new CloudBackupResponseError();
                                cloudBackupResponseError.setSysRecordId(wnVar.getSysRecordId());
                                cloudBackupResponseError.setCloudKitError(CloudKitError.ERROR_BACKUP_RESPONSE_NULL);
                                arrayList.add(cloudBackupResponseError);
                            }
                            BackupDataResult backupDataResult = new BackupDataResult(list2, CollectionsKt.emptyList(), arrayList);
                            bVar.c(list2);
                            jnl5.a(new lnl(backupDataResult));
                        }
                    });
                    a2 = jnl4.b(0);
                } else {
                    a2 = null;
                }
                if (a2 == null) {
                    if (bi8.f2380a) {
                        j = ((Number) ci8.I.getValue()).longValue();
                    } else {
                        j = 0;
                    }
                    long j2 = j * ((long) 1000);
                    if (j2 > 0) {
                        kg8.e(aVar.v(), "startBackupMetaData: delay=" + j2, null);
                        Thread.sleep(j2);
                    }
                    com.oplus.gallery.framework.abilities.ocloudsync.a.a().startBackupMetaData(aVar.t(), aVar.w(), CloudBackupRequestSource.DATA_CHANGE, aVar.p(), 0, list, new bo(aVar, jnl, list));
                    t = jnl.b(180000);
                }
            }
            t = a2;
        }
        com.oplus.cloudkitlib.metadata.a<wn<?>> aVar2 = this.d;
        Ref.BooleanRef booleanRef = this.g;
        boolean z3 = this.h;
        BackupDataResult<?> backupDataResult = t.e;
        if (!(backupDataResult instanceof BackupDataResult)) {
            backupDataResult = null;
        }
        if (backupDataResult != null) {
            kg8.e(aVar2.v(), "backup: backupResult=" + backupDataResult, null);
            aVar2.c(backupDataResult.b);
            if (!backupDataResult.c.isEmpty()) {
                kg8.H(aVar2.v(), 3, new a(backupDataResult));
                booleanRef.element = true;
            }
            if (bi8.f2380a) {
                z = ((Boolean) ci8.H0.getValue()).booleanValue();
            } else {
                z = false;
            }
            if (z) {
                String t2 = aVar2.t();
                int code = BackupDataResult.BackupError.NEED_FETCH.getCode();
                int nextInt = Random.Default.nextInt();
                SimpleDateFormat simpleDateFormat = CloudSyncTrackHelper.f14198a;
                Intrinsics.checkNotNullParameter(t2, "module");
                do1.b("2006014028", new lu3(t2, false, code, nextInt, false, 6));
            }
            Iterator it3 = backupDataResult.c.entrySet().iterator();
            int i3 = 0;
            while (it3.hasNext()) {
                Map.Entry entry = (Map.Entry) it3.next();
                int intValue = ((Number) entry.getKey()).intValue();
                List list2 = (List) entry.getValue();
                BackupDataResult.BackupError[] values = BackupDataResult.BackupError.values();
                int length = values.length;
                int i4 = i3;
                while (true) {
                    if (i4 >= length) {
                        it = it3;
                        backupError = th;
                        break;
                    }
                    backupError = values[i4];
                    it = it3;
                    if (backupError.getCode() == intValue) {
                        i = 1;
                    } else {
                        i = i3;
                    }
                    if (i != 0) {
                        break;
                    }
                    i4++;
                    it3 = it;
                }
                if (backupError == 0 || (str = backupError.toString()) == null) {
                    str = ghc.a("UNKNOWN(", intValue, ')');
                }
                String v = aVar2.v();
                StringBuilder a3 = yxh.a("processBackupFailed, error=", str, ", size=");
                a3.append(list2.size());
                kg8.e(v, a3.toString(), th);
                e5i e5i = new e5i(false, 0);
                if (backupError == 0 || (g4a = (g4a) aVar2.e.get(backupError)) == null) {
                    obj = th;
                } else {
                    e5i = g4a.a(list2);
                    if (!e5i.f3550a) {
                        z2 = true;
                    }
                    obj = Unit.INSTANCE;
                }
                if (obj == null) {
                    kg8.K(aVar2.v(), "processBackupFailed, no errorProcessor for this error", th);
                    z2 = true;
                }
                String t3 = aVar2.t();
                int size = list2.size();
                boolean z4 = e5i.f3550a;
                int i5 = e5i.b;
                SimpleDateFormat simpleDateFormat2 = CloudSyncTrackHelper.f14198a;
                Intrinsics.checkNotNullParameter(t3, "module");
                do1.b("2006014028", new lu3(t3, z3, intValue, size, z4, i5));
                boolean z5 = anl.f2006a;
                anl.e(list2.size(), "cmdbc");
                th = null;
                i3 = 0;
                it3 = it;
            }
            kg8.e(aVar2.v(), "backup, remainUnprocessedError=" + z2, null);
            t = new lnl(true, 0);
            if (!backupDataResult.c.isEmpty()) {
                t.d = (Integer) CollectionsKt.first(backupDataResult.c.keySet());
                yn.c(new StringBuilder("processOneBatch, trackResultCode="), t.d, aVar2.v(), null);
            }
        } else {
            this.c = true;
            CloudKitError cloudKitError = t.g;
            if (cloudKitError != null) {
                aVar2.h(cloudKitError);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.o(aVar2.v(), "backup timeout!", null);
            }
        }
        objectRef.element = t;
        return CollectionsKt.emptyList();
    }
}
