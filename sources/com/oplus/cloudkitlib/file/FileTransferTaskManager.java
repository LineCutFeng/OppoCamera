package com.oplus.cloudkitlib.file;

import android.content.Context;
import android.os.SystemClock;
import com.heytap.cloudkit.libcommon.bean.io.CloudIOType;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudBizError;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.ext.CloudSyncManager;
import com.heytap.cloudkit.libsync.io.CloudIOFileListener;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.aiunit.vision.ag3;
import com.oplus.aiunit.vision.al2;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.cg3;
import com.oplus.aiunit.vision.ci8;
import com.oplus.aiunit.vision.ij8;
import com.oplus.aiunit.vision.jnl;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lnl;
import com.oplus.aiunit.vision.lwh;
import com.oplus.aiunit.vision.mu7;
import com.oplus.aiunit.vision.mw7;
import com.oplus.aiunit.vision.q05;
import com.oplus.aiunit.vision.que;
import com.oplus.aiunit.vision.sna;
import com.oplus.aiunit.vision.sre;
import com.oplus.aiunit.vision.ws5;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.zt4;
import com.oplus.channel.client.utils.Constants;
import com.oplus.cloudkitlib.util.CloudDebugUtil;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.addon.osense.LongBgTaskQuotaManager;
import com.oplus.gallery.business_lib.cloud.TransferPriority;
import com.oplus.gallery.framework.abilities.basecloudability.base.EnvConfig;
import com.oplus.tblplayer.misc.IMediaFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.debug.internal.DebugCoroutineInfoImplKt;

/* compiled from: FileTransferTaskManager.kt */
@SourceDebugExtension({"SMAP\nFileTransferTaskManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileTransferTaskManager.kt\ncom/oplus/cloudkitlib/file/FileTransferTaskManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1187:1\n1855#2,2:1188\n1855#2,2:1190\n1855#2,2:1192\n1855#2,2:1194\n766#2:1196\n857#2,2:1197\n1855#2,2:1199\n1855#2,2:1210\n766#2:1212\n857#2,2:1213\n1855#2,2:1216\n1549#2:1218\n1620#2,3:1219\n1855#2,2:1222\n1549#2:1224\n1620#2,3:1225\n1855#2,2:1263\n494#3,7:1201\n494#3,7:1228\n494#3,7:1269\n494#3,7:1276\n215#4,2:1208\n135#4,9:1235\n215#4:1244\n216#4:1246\n144#4:1247\n135#4,9:1248\n215#4:1257\n216#4:1259\n144#4:1260\n215#4,2:1261\n215#4,2:1265\n215#4,2:1267\n1#5:1215\n1#5:1245\n1#5:1258\n*S KotlinDebug\n*F\n+ 1 FileTransferTaskManager.kt\ncom/oplus/cloudkitlib/file/FileTransferTaskManager\n*L\n195#1:1188,2\n204#1:1190,2\n225#1:1192,2\n272#1:1194,2\n356#1:1196\n356#1:1197,2\n358#1:1199,2\n471#1:1210,2\n496#1:1212\n496#1:1213,2\n507#1:1216,2\n512#1:1218\n512#1:1219,3\n517#1:1222,2\n523#1:1224\n523#1:1225,3\n642#1:1263,2\n462#1:1201,7\n530#1:1228,7\n819#1:1269,7\n825#1:1276,7\n465#1:1208,2\n549#1:1235,9\n549#1:1244\n549#1:1246\n549#1:1247\n593#1:1248,9\n593#1:1257\n593#1:1259\n593#1:1260\n620#1:1261,2\n670#1:1265,2\n676#1:1267,2\n549#1:1245\n593#1:1258\n*E\n"})
/* loaded from: classes7.dex */
public final class FileTransferTaskManager {

    /* renamed from: a  reason: collision with root package name */
    public final EnvConfig f13272a;
    public final int b;
    public final sna c;
    public final sre d = new sre();
    public final HashMap e = new HashMap();
    public final HashMap f = new HashMap();
    public final PriorityQueue<d> g = new PriorityQueue<>();
    public final HashMap h = new HashMap();
    public final ConcurrentHashMap i = new ConcurrentHashMap();
    public final LinkedHashMap j = new LinkedHashMap();
    public final Object k = new Object();
    public final Lazy l = LazyKt.lazy(i.INSTANCE);
    public volatile boolean m;

    /* compiled from: FileTransferTaskManager.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/cloudkitlib/file/FileTransferTaskManager$TaskState;", "", "(Ljava/lang/String;I)V", "INIT", DebugCoroutineInfoImplKt.RUNNING, "CANCELED", "FINISH", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class TaskState extends Enum<TaskState> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ TaskState[] $VALUES;
        public static final TaskState INIT = new TaskState("INIT", 0);
        public static final TaskState RUNNING = new TaskState(DebugCoroutineInfoImplKt.RUNNING, 1);
        public static final TaskState CANCELED = new TaskState("CANCELED", 2);
        public static final TaskState FINISH = new TaskState("FINISH", 3);

        private static final /* synthetic */ TaskState[] $values() {
            return new TaskState[]{INIT, RUNNING, CANCELED, FINISH};
        }

        static {
            TaskState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private TaskState(String str, int i) {
        }

        public static EnumEntries<TaskState> getEntries() {
            return $ENTRIES;
        }

        public static TaskState valueOf(String str) {
            return (TaskState) Enum.valueOf(TaskState.class, str);
        }

        public static TaskState[] values() {
            return (TaskState[]) $VALUES.clone();
        }
    }

    /* compiled from: FileTransferTaskManager.kt */
    /* loaded from: classes7.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final CloudIOFile f13273a;
        public final long b;

        public a(long j, CloudIOFile cloudIOFile) {
            Intrinsics.checkNotNullParameter(cloudIOFile, BusinessConstants.AI_RECALL_RESOURCE_FILE);
            this.f13273a = cloudIOFile;
            this.b = j;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f13273a, aVar.f13273a) && this.b == aVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Long.hashCode(this.b) + (this.f13273a.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("DownloadedRecord(file=");
            sb.append(this.f13273a);
            sb.append(", downloadFinishTime=");
            return mu7.a(sb, this.b, ')');
        }
    }

    /* compiled from: FileTransferTaskManager.kt */
    /* loaded from: classes7.dex */
    public interface b<T extends CloudIOFile> {
        void a(CloudDataType cloudDataType, List list, List list2);

        void b(T t, CloudDataType cloudDataType, q05 q05);

        void onProgress(T t, CloudDataType cloudDataType, double d);
    }

    /* compiled from: FileTransferTaskManager.kt */
    @SourceDebugExtension({"SMAP\nFileTransferTaskManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileTransferTaskManager.kt\ncom/oplus/cloudkitlib/file/FileTransferTaskManager$TransferCallback\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,1187:1\n125#2:1188\n152#2,3:1189\n*S KotlinDebug\n*F\n+ 1 FileTransferTaskManager.kt\ncom/oplus/cloudkitlib/file/FileTransferTaskManager$TransferCallback\n*L\n1124#1:1188\n1124#1:1189,3\n*E\n"})
    /* loaded from: classes7.dex */
    public final class c<T extends CloudIOFile> {

        /* renamed from: a  reason: collision with root package name */
        public final b<T> f13274a;
        public final Map<String, CloudKitError> b;
        public final T c;
        public final List<T> d;
        public final List<ag3<T>> e;
        public final int f = hashCode();
        public jnl g;
        public final /* synthetic */ FileTransferTaskManager h;

        /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: com.heytap.cloudkit.libsync.service.CloudIOFile */
        /* JADX WARN: Multi-variable type inference failed */
        public c(FileTransferTaskManager fileTransferTaskManager, b bVar, HashMap hashMap, CloudIOFile cloudIOFile, ArrayList arrayList, ArrayList arrayList2) {
            Intrinsics.checkNotNullParameter(bVar, Constants.METHOD_CALLBACK);
            Intrinsics.checkNotNullParameter(hashMap, "batchResultCheckMap");
            Intrinsics.checkNotNullParameter(cloudIOFile, BusinessConstants.AI_RECALL_RESOURCE_FILE);
            Intrinsics.checkNotNullParameter(arrayList, "successList");
            Intrinsics.checkNotNullParameter(arrayList2, "failedList");
            this.h = fileTransferTaskManager;
            this.f13274a = bVar;
            this.b = hashMap;
            this.c = cloudIOFile;
            this.d = arrayList;
            this.e = arrayList2;
        }

        public final void a(CloudIOFile cloudIOFile, CloudDataType cloudDataType, q05 q05, boolean z) {
            FileTransferTaskManager fileTransferTaskManager;
            lnl lnl;
            Intrinsics.checkNotNullParameter(cloudIOFile, "cloudIOFile");
            Intrinsics.checkNotNullParameter(cloudDataType, "cloudDateType");
            Intrinsics.checkNotNullParameter(q05, "customCloudKitError");
            kg8.b("FileTransferTaskManager", 3, "[onFinish] path:" + que.b.a(cloudIOFile.getFilePath()) + " cacheUri:" + cloudIOFile.getCacheUri());
            String cacheUri = cloudIOFile.getCacheUri();
            T t = this.c;
            t.setCacheUri(cacheUri);
            t.setCloudId(cloudIOFile.getCloudId());
            t.setCheckPayload(cloudIOFile.getCheckPayload());
            b<T> bVar = this.f13274a;
            if (z) {
                bVar.b(t, cloudDataType, q05);
            }
            CloudKitError cloudKitError = q05.f8766a;
            boolean isSuccess = cloudKitError.isSuccess();
            List<T> list = this.d;
            List<ag3<T>> list2 = this.e;
            if (isSuccess) {
                list.add(t);
            } else {
                list2.add(new ag3<>(t, q05));
            }
            String key = t.getKey(cloudDataType);
            Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
            Map<String, CloudKitError> map = this.b;
            map.put(key, cloudKitError);
            ArrayList arrayList = new ArrayList(map.size());
            Iterator<Map.Entry<String, CloudKitError>> it = map.entrySet().iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                fileTransferTaskManager = this.h;
                if (hasNext) {
                    if (it.next().getValue() == null) {
                        kg8.b("FileTransferTaskManager", 3, "[callBatchList] callBatchCallBack wait batch callback");
                        break;
                    }
                    arrayList.add(Unit.INSTANCE);
                } else if (!CloudDebugUtil.d(fileTransferTaskManager.f13272a, 306)) {
                    kg8.b("FileTransferTaskManager", 3, "[callBatchList] successList size:" + list.size() + " failedList size:" + list2.size());
                    if (z) {
                        bVar.a(cloudDataType, list, list2);
                    }
                    if (list2.isEmpty()) {
                        lnl = new lnl(true, 0);
                    } else {
                        lnl = new lnl(list2);
                    }
                    ij8.b(new StringBuilder("[callBatchList] syncLock.notifyFinish:"), lnl.c, "FileTransferTaskManager", 3);
                    jnl jnl = this.g;
                    if (jnl != null) {
                        jnl.a(lnl);
                    }
                } else {
                    kg8.b("FileTransferTaskManager", 3, "[callBatchList] execute debug on DOWNLOAD_INTERRUPT_BATCH");
                    throw new InterruptedException("DOWNLOAD_INTERRUPT_BEFORE");
                }
            }
            fileTransferTaskManager.i.remove(Integer.valueOf(this.f));
        }
    }

    /* compiled from: FileTransferTaskManager.kt */
    @SourceDebugExtension({"SMAP\nFileTransferTaskManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileTransferTaskManager.kt\ncom/oplus/cloudkitlib/file/FileTransferTaskManager$TransferTask\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1187:1\n1864#2,3:1188\n1864#2,3:1191\n1864#2,3:1194\n*S KotlinDebug\n*F\n+ 1 FileTransferTaskManager.kt\ncom/oplus/cloudkitlib/file/FileTransferTaskManager$TransferTask\n*L\n966#1:1188,3\n983#1:1191,3\n1038#1:1194,3\n*E\n"})
    /* loaded from: classes7.dex */
    public class d implements CloudIOFileListener, Comparable<d> {

        /* renamed from: a  reason: collision with root package name */
        public final String f13275a;
        public final CloudIOFile b;
        public TransferPriority c;
        public long d;
        public final int e;
        public TaskState f;
        public final CopyOnWriteArrayList g;
        public final int h;
        public final /* synthetic */ FileTransferTaskManager i;

        /* compiled from: FileTransferTaskManager.kt */
        /* loaded from: classes7.dex */
        public static final class a extends Lambda implements Function1<c<?>, Boolean> {
            final /* synthetic */ int $callbackId;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i) {
                super(1);
                this.$callbackId = i;
            }

            public final Boolean invoke(c<?> cVar) {
                Intrinsics.checkNotNullParameter(cVar, "it");
                return Boolean.valueOf(cVar.f == this.$callbackId);
            }
        }

        public d() {
            throw null;
        }

        public d(FileTransferTaskManager fileTransferTaskManager, String str, CloudIOFile cloudIOFile, TransferPriority transferPriority, long j, c cVar, int i) {
            TaskState taskState = TaskState.INIT;
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(cloudIOFile, "cloudIOFile");
            Intrinsics.checkNotNullParameter(transferPriority, IMediaFormat.KEY_PRIORITY);
            Intrinsics.checkNotNullParameter(cVar, Constants.METHOD_CALLBACK);
            Intrinsics.checkNotNullParameter(taskState, "taskState");
            this.i = fileTransferTaskManager;
            this.f13275a = str;
            this.b = cloudIOFile;
            this.c = transferPriority;
            this.d = j;
            this.e = i;
            this.f = taskState;
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
            this.g = copyOnWriteArrayList;
            this.h = cloudIOFile.getType();
            copyOnWriteArrayList.add(cVar);
        }

        public final boolean a(int i, CloudDataType cloudDataType, q05 q05) {
            Object obj;
            boolean z;
            Intrinsics.checkNotNullParameter(cloudDataType, "dataType");
            Intrinsics.checkNotNullParameter(q05, "cloudKitError");
            CopyOnWriteArrayList copyOnWriteArrayList = this.g;
            if (copyOnWriteArrayList.isEmpty()) {
                kg8.b("FileTransferTaskManager", 3, "[cancelCallback] callbacks is empty");
                return false;
            } else if (copyOnWriteArrayList.size() <= 1) {
                return true;
            } else {
                Iterator it = copyOnWriteArrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (((c) obj).f == i) {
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
                c cVar = (c) obj;
                StringBuilder a2 = be8.a("[cancelCallback] callbackId:", i, " path: ");
                que que = que.b;
                CloudIOFile cloudIOFile = this.b;
                a2.append(que.a(cloudIOFile.getFilePath()));
                a2.append(" cloudKitError:");
                a2.append(q05);
                kg8.b("FileTransferTaskManager", 3, a2.toString());
                if (cVar != null) {
                    cVar.a(cloudIOFile, cloudDataType, q05, true);
                }
                copyOnWriteArrayList.removeIf(new mw7(new a(i), 0));
                return false;
            }
        }

        public final void b(CloudIOFile cloudIOFile, CloudDataType cloudDataType, q05 q05) {
            boolean z;
            Intrinsics.checkNotNullParameter(cloudIOFile, BusinessConstants.AI_RECALL_RESOURCE_FILE);
            Intrinsics.checkNotNullParameter(cloudDataType, "cloudDateType");
            Intrinsics.checkNotNullParameter(q05, "cloudKitError");
            StringBuilder sb = new StringBuilder("[onFinishFromWait] syncType:");
            int type = cloudIOFile.getType();
            this.i.getClass();
            sb.append(FileTransferTaskManager.m(type));
            sb.append(" path: ");
            sb.append(que.b.a(this.b.getFilePath()));
            kg8.b("FileTransferTaskManager", 3, sb.toString());
            Iterator it = this.g.iterator();
            int i = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                c cVar = (c) next;
                if (i == 0) {
                    z = true;
                } else {
                    z = false;
                }
                cVar.a(cloudIOFile, cloudDataType, q05, z);
                i = i2;
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // java.lang.Comparable
        public final int compareTo(d dVar) {
            d dVar2 = dVar;
            Intrinsics.checkNotNullParameter(dVar2, "other");
            return d.a(this, dVar2);
        }

        @Override // java.lang.Object
        public final boolean equals(Object obj) {
            Class<?> cls;
            if (this == obj) {
                return true;
            }
            Class<?> cls2 = getClass();
            if (obj != null) {
                cls = obj.getClass();
            } else {
                cls = null;
            }
            if (!Intrinsics.areEqual(cls2, cls)) {
                return false;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.cloudkitlib.file.FileTransferTaskManager.TransferTask");
            if (!Intrinsics.areEqual(this.f13275a, ((d) obj).f13275a)) {
                return false;
            }
            return true;
        }

        @Override // java.lang.Object
        public final int hashCode() {
            return this.f13275a.hashCode();
        }

        @Override // com.heytap.cloudkit.libsync.io.CloudIOFileListener
        public void onFinish(CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudKitError cloudKitError) {
            int i;
            boolean z;
            Intrinsics.checkNotNullParameter(cloudIOFile, BusinessConstants.AI_RECALL_RESOURCE_FILE);
            Intrinsics.checkNotNullParameter(cloudDataType, "cloudDateType");
            Intrinsics.checkNotNullParameter(cloudKitError, "cloudKitError");
            kg8.b("FileTransferTaskManager", 3, "[onFinish] file=" + que.b.a(cloudIOFile.getFilePath()) + " cloudKitError=" + cloudKitError);
            if (bi8.f2380a) {
                i = ((Number) ci8.F1.getValue()).intValue();
            } else {
                i = 0;
            }
            if (i != 0) {
                String filePath = cloudIOFile.getFilePath();
                Intrinsics.checkNotNullExpressionValue(filePath, "getFilePath(...)");
                if (StringsKt__StringsKt.contains$default(filePath, "test", false, 2, (Object) null)) {
                    cloudKitError = new CloudKitError(-1015, "test error", CloudBizError.FAIL);
                    cloudKitError.setSubServerErrorCode(i);
                }
            }
            Iterator it = this.g.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                c cVar = (c) next;
                q05 q05 = new q05(cloudKitError, cloudKitError.getBizSubErrorCode());
                if (i2 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                cVar.a(cloudIOFile, cloudDataType, q05, z);
                i2 = i3;
            }
            this.f = TaskState.FINISH;
        }

        @Override // com.heytap.cloudkit.libsync.io.CloudIOFileListener
        public final void onProgress(CloudIOFile cloudIOFile, CloudDataType cloudDataType, double d) {
            boolean z;
            Intrinsics.checkNotNullParameter(cloudIOFile, BusinessConstants.AI_RECALL_RESOURCE_FILE);
            Intrinsics.checkNotNullParameter(cloudDataType, "cloudDateType");
            Iterator it = this.g.iterator();
            int i = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                c cVar = (c) next;
                if (i == 0) {
                    z = true;
                } else {
                    z = false;
                }
                cVar.getClass();
                Intrinsics.checkNotNullParameter(cloudIOFile, "cloudIOFile");
                Intrinsics.checkNotNullParameter(cloudDataType, "cloudDateType");
                if (z) {
                    cVar.f13274a.onProgress(cVar.c, cloudDataType, d);
                }
                i = i2;
            }
        }
    }

    /* compiled from: FileTransferTaskManager.kt */
    /* JADX WARN: Incorrect field signature: TT; */
    /* loaded from: classes7.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ CloudIOFile $cloudIOFile;
        final /* synthetic */ TransferPriority $priority;
        final /* synthetic */ FileTransferTaskManager this$0;

        /* JADX WARN: Incorrect types in method signature: (Lcom/oplus/cloudkitlib/file/FileTransferTaskManager;TT;Lcom/oplus/gallery/business_lib/cloud/TransferPriority;)V */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(FileTransferTaskManager fileTransferTaskManager, CloudIOFile cloudIOFile, TransferPriority transferPriority) {
            super(0);
            this.this$0 = fileTransferTaskManager;
            this.$cloudIOFile = cloudIOFile;
            this.$priority = transferPriority;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[addTask] waitMap contains key file syncType:");
            FileTransferTaskManager fileTransferTaskManager = this.this$0;
            int type = this.$cloudIOFile.getType();
            fileTransferTaskManager.getClass();
            sb.append(FileTransferTaskManager.m(type));
            sb.append(" priority:");
            sb.append(this.$priority);
            sb.append(" path: ");
            sb.append(que.b.a(this.$cloudIOFile.getFilePath()));
            return sb.toString();
        }
    }

    /* compiled from: FileTransferTaskManager.kt */
    /* JADX WARN: Incorrect field signature: TT; */
    /* loaded from: classes7.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ CloudIOFile $cloudIOFile;

        /* JADX WARN: Incorrect types in method signature: (TT;)V */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(CloudIOFile cloudIOFile) {
            super(0);
            this.$cloudIOFile = cloudIOFile;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[addTask] runningMapByCloudFileKey contains key file path:" + que.b.a(this.$cloudIOFile.getFilePath());
        }
    }

    /* compiled from: FileTransferTaskManager.kt */
    /* JADX WARN: Incorrect field signature: TT; */
    /* loaded from: classes7.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ CloudIOFile $cloudIOFile;

        /* JADX WARN: Incorrect types in method signature: (TT;)V */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(CloudIOFile cloudIOFile) {
            super(0);
            this.$cloudIOFile = cloudIOFile;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[addTask] runningMapByFilePath contains key file path:" + que.b.a(this.$cloudIOFile.getFilePath());
        }
    }

    /* compiled from: FileTransferTaskManager.kt */
    /* loaded from: classes7.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.BooleanRef $canParallel;
        final /* synthetic */ boolean $canStart;
        final /* synthetic */ Ref.IntRef $runningDownloadLowCount;
        final /* synthetic */ FileTransferTaskManager this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(Ref.BooleanRef booleanRef, FileTransferTaskManager fileTransferTaskManager, boolean z, Ref.IntRef intRef) {
            super(0);
            this.$canParallel = booleanRef;
            this.this$0 = fileTransferTaskManager;
            this.$canStart = z;
            this.$runningDownloadLowCount = intRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[canStart] canParallel=" + this.$canParallel.element + " runningCount:" + this.this$0.e.size() + " parallelFileCount:" + this.this$0.b + " canStart:" + this.$canStart + "  runningDownLowCount: " + this.$runningDownloadLowCount.element;
        }
    }

    /* compiled from: FileTransferTaskManager.kt */
    /* loaded from: classes7.dex */
    public static final class i extends Lambda implements Function0<ExecutorCoroutineDispatcher> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ExecutorCoroutineDispatcher invoke() {
            ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new lwh("singleInvokeSDK", 0));
            Intrinsics.checkNotNullExpressionValue(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
            return ExecutorsKt.from(newSingleThreadExecutor);
        }
    }

    /* compiled from: FileTransferTaskManager.kt */
    @DebugMetadata(c = "com.oplus.cloudkitlib.file.FileTransferTaskManager$startTransferFile$1", f = "FileTransferTaskManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes7.dex */
    public static final class j extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ d $transferTask;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(d dVar, Continuation<? super j> continuation) {
            super(2, continuation);
            this.$transferTask = dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.$transferTask, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Object obj2 = LongBgTaskQuotaManager.f13303a;
                Context context = zt4.f13129a;
                Context context2 = null;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                LongBgTaskQuotaManager.a(context, "FileTransferTaskManager.startTransferFile");
                CloudSyncManager a2 = com.oplus.gallery.framework.abilities.ocloudsync.a.a();
                CloudIOFile cloudIOFile = this.$transferTask.b;
                a2.transferFile(cloudIOFile, cg3.a(cloudIOFile), this.$transferTask);
                Context context3 = zt4.f13129a;
                if (context3 != null) {
                    context2 = context3;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                LongBgTaskQuotaManager.d(context2, "FileTransferTaskManager.startTransferFile");
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((j) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: FileTransferTaskManager.kt */
    @DebugMetadata(c = "com.oplus.cloudkitlib.file.FileTransferTaskManager$stopTransferFile$1", f = "FileTransferTaskManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes7.dex */
    public static final class k extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CloudDataType $cloudDataType;
        final /* synthetic */ int $limitErrorCode;
        final /* synthetic */ int $stopType;
        final /* synthetic */ d $transferTask;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(d dVar, CloudDataType cloudDataType, int i, int i2, Continuation<? super k> continuation) {
            super(2, continuation);
            this.$transferTask = dVar;
            this.$cloudDataType = cloudDataType;
            this.$stopType = i;
            this.$limitErrorCode = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new k(this.$transferTask, this.$cloudDataType, this.$stopType, this.$limitErrorCode, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Object obj2 = LongBgTaskQuotaManager.f13303a;
                Context context = zt4.f13129a;
                Context context2 = null;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                LongBgTaskQuotaManager.a(context, "FileTransferTaskManager.stopTransferFile");
                com.oplus.gallery.framework.abilities.ocloudsync.a.a().stopTransferFile(this.$transferTask.b, this.$cloudDataType, this.$stopType, this.$limitErrorCode);
                Context context3 = zt4.f13129a;
                if (context3 != null) {
                    context2 = context3;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                LongBgTaskQuotaManager.d(context2, "FileTransferTaskManager.stopTransferFile");
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((k) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public FileTransferTaskManager(EnvConfig envConfig, int i2, sna sna) {
        Intrinsics.checkNotNullParameter(envConfig, "envConfig");
        Intrinsics.checkNotNullParameter(sna, "syncAllow");
        this.f13272a = envConfig;
        this.b = i2;
        this.c = sna;
    }

    public static final void a(FileTransferTaskManager fileTransferTaskManager, CloudIOFile cloudIOFile) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = fileTransferTaskManager.h;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : hashMap.entrySet()) {
            d dVar = (d) entry.getValue();
            if (!Intrinsics.areEqual(dVar.b.getFilePath(), cloudIOFile.getFilePath()) || ws5.a(dVar.b, cloudIOFile) >= 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            kg8.b("FileTransferTaskManager", 3, "[stopSmallerSizeDownloadTask] " + que.b.a(cloudIOFile.getFilePath()));
            hashMap.remove(entry2.getKey());
            fileTransferTaskManager.g.remove(entry2.getValue());
            arrayList.add(entry2.getValue());
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            k(fileTransferTaskManager, (d) it.next());
        }
    }

    public static q05 e(CloudIOFile cloudIOFile, Integer num) {
        if (cloudIOFile.getType() == CloudIOType.UPLOAD.getType()) {
            if (num == null) {
                CloudKitError cloudKitError = CloudKitError.STOP_UPLOAD_MANUAL;
                Intrinsics.checkNotNullExpressionValue(cloudKitError, "STOP_UPLOAD_MANUAL");
                return new q05(cloudKitError, 0);
            }
            CloudKitError cloudKitError2 = CloudKitError.STOP_UPLOAD_LIMIT;
            Intrinsics.checkNotNullExpressionValue(cloudKitError2, "STOP_UPLOAD_LIMIT");
            return new q05(cloudKitError2, num.intValue());
        } else if (num == null) {
            CloudKitError cloudKitError3 = CloudKitError.STOP_DOWNLOAD_MANUAL;
            Intrinsics.checkNotNullExpressionValue(cloudKitError3, "STOP_DOWNLOAD_MANUAL");
            return new q05(cloudKitError3, 0);
        } else {
            CloudKitError cloudKitError4 = CloudKitError.STOP_DOWNLOAD_LIMIT;
            Intrinsics.checkNotNullExpressionValue(cloudKitError4, "STOP_DOWNLOAD_LIMIT");
            return new q05(cloudKitError4, num.intValue());
        }
    }

    public static void g(d dVar, TransferPriority transferPriority, c cVar) {
        if (transferPriority.getValue() > dVar.c.getValue()) {
            Intrinsics.checkNotNullParameter(transferPriority, "<set-?>");
            dVar.c = transferPriority;
            dVar.d = System.currentTimeMillis();
        }
        Intrinsics.checkNotNullParameter(cVar, "transferCallBack");
        dVar.g.add(cVar);
        dVar.f = TaskState.RUNNING;
    }

    public static void k(FileTransferTaskManager fileTransferTaskManager, d dVar) {
        fileTransferTaskManager.getClass();
        q05 e2 = e(dVar.b, null);
        CloudIOFile cloudIOFile = dVar.b;
        dVar.b(cloudIOFile, cg3.a(cloudIOFile), e2);
    }

    public static String m(int i2) {
        if (i2 == CloudIOType.UPLOAD.getType()) {
            return "upload";
        }
        if (i2 == CloudIOType.DOWNLOAD.getType()) {
            return "download";
        }
        return "unknown";
    }

    public final <T extends CloudIOFile> boolean b(int i2, TransferPriority transferPriority, T t, c<T> cVar, jnl jnl) {
        boolean z;
        boolean z2;
        boolean z3;
        d dVar;
        cVar.g = jnl;
        String key = t.getKey(cg3.a(t));
        HashMap hashMap = this.h;
        boolean containsKey = hashMap.containsKey(key);
        PriorityQueue<d> priorityQueue = this.g;
        if (containsKey) {
            kg8.c("FileTransferTaskManager", 3, new e(this, t, transferPriority));
            d dVar2 = (d) hashMap.get(key);
            if (dVar2 != null) {
                Intrinsics.checkNotNullParameter(cVar, "transferCallBack");
                dVar2.g.add(cVar);
            }
            if (dVar2 != null && (transferPriority.getValue() > dVar2.c.getValue() || transferPriority == TransferPriority.MAX)) {
                Intrinsics.checkNotNullParameter(transferPriority, "<set-?>");
                dVar2.c = transferPriority;
                dVar2.d = System.currentTimeMillis();
                priorityQueue.remove(dVar2);
                priorityQueue.add(dVar2);
            }
        } else {
            HashMap hashMap2 = this.e;
            if (hashMap2.containsKey(key)) {
                d dVar3 = (d) hashMap2.get(key);
                if (dVar3 != null) {
                    kg8.c("FileTransferTaskManager", 3, new f(t));
                    g(dVar3, transferPriority, cVar);
                }
            } else {
                HashMap hashMap3 = this.f;
                if (hashMap3.containsKey(t.getFilePath())) {
                    d dVar4 = (d) hashMap3.get(t.getFilePath());
                    if (dVar4 != null) {
                        if (dVar4.h != CloudIOType.DOWNLOAD.getType() || ws5.a(dVar4.b, t) <= 0) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        if (z3) {
                            dVar = dVar4;
                        } else {
                            dVar = null;
                        }
                        if (dVar != null) {
                            kg8.c("FileTransferTaskManager", 3, new g(t));
                            g(dVar, transferPriority, cVar);
                        }
                    }
                } else {
                    if (t.getType() == CloudIOType.DOWNLOAD.getType()) {
                        LinkedHashMap linkedHashMap = this.j;
                        Set entrySet = linkedHashMap.entrySet();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : entrySet) {
                            if (SystemClock.elapsedRealtime() - ((a) ((Map.Entry) obj).getValue()).b > 5000) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                arrayList.add(obj);
                            }
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            linkedHashMap.remove(((Map.Entry) it.next()).getKey());
                        }
                        a aVar = (a) linkedHashMap.get(t.getFilePath());
                        if (aVar != null) {
                            if (SystemClock.elapsedRealtime() - aVar.b > 5000 || ws5.a(aVar.f13273a, t) < 0) {
                                z = false;
                            } else {
                                z = true;
                            }
                            if (!z) {
                                aVar = null;
                            }
                            if (aVar != null) {
                                kg8.l("FileTransferTaskManager", 3, "[addTask] skip, path:" + que.b.a(t.getFilePath()) + ", same or bigger size file just been downloaded, please check request size", null);
                                return false;
                            }
                        }
                    }
                    Intrinsics.checkNotNull(key);
                    a aVar2 = new a(this, key, t, transferPriority, cVar, i2, System.currentTimeMillis());
                    priorityQueue.add(aVar2);
                    hashMap.put(aVar2.f13275a, aVar2);
                    kg8.b("FileTransferTaskManager", 3, "[addNewTaskToWaitQueue] add to waitQueue size=" + priorityQueue.size());
                }
            }
        }
        this.i.put(Integer.valueOf(cVar.f), t);
        return true;
    }

    public final boolean c(d dVar) {
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        boolean z4 = true;
        booleanRef.element = true;
        HashMap hashMap = this.e;
        Iterator it = hashMap.values().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            i2 = dVar.h;
            if (!hasNext) {
                break;
            }
            d dVar2 = (d) it.next();
            CloudIOType cloudIOType = CloudIOType.UPLOAD;
            if (i2 == cloudIOType.getType() && dVar2.h == cloudIOType.getType()) {
                int value = dVar.c.getValue();
                TransferPriority transferPriority = TransferPriority.LOW;
                if (value <= transferPriority.getValue() && dVar2.c.getValue() <= transferPriority.getValue()) {
                    kg8.b("FileTransferTaskManager", 3, "[canStart] running low priority task, not parallel for new low priority task");
                    booleanRef.element = false;
                    break;
                }
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : hashMap.entrySet()) {
            if (((d) entry.getValue()).h == i2) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        int size = linkedHashMap.size();
        Ref.IntRef intRef = new Ref.IntRef();
        if (i2 == CloudIOType.DOWNLOAD.getType() && dVar.c.getValue() <= TransferPriority.LOW.getValue()) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry2 : hashMap.entrySet()) {
                d dVar3 = (d) entry2.getValue();
                if (dVar3.h != CloudIOType.DOWNLOAD.getType() || dVar3.c.getValue() > TransferPriority.LOW.getValue()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                }
            }
            int size2 = linkedHashMap2.size();
            intRef.element = size2;
            if (size2 > this.d.f10049a) {
                z = false;
                if (booleanRef.element || size >= this.b || !z) {
                    z4 = false;
                }
                kg8.c("FileTransferTaskManager", 3, new h(booleanRef, this, z4, intRef));
                return z4;
            }
        }
        z = true;
        if (booleanRef.element) {
        }
        z4 = false;
        kg8.c("FileTransferTaskManager", 3, new h(booleanRef, this, z4, intRef));
        return z4;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r23v0, resolved type: com.oplus.cloudkitlib.file.FileTransferTaskManager */
    /* JADX WARN: Multi-variable type inference failed */
    public final <T extends CloudIOFile> lnl d(int i2, TransferPriority transferPriority, List<? extends T> list, b<T> bVar) {
        Object obj;
        Throwable th;
        List<d> list2;
        Intrinsics.checkNotNullParameter(transferPriority, IMediaFormat.KEY_PRIORITY);
        Intrinsics.checkNotNullParameter(list, "files");
        Intrinsics.checkNotNullParameter(bVar, Constants.METHOD_CALLBACK);
        if (list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            CloudDataType cloudDataType = CloudDataType.PRIVATE;
            Intrinsics.checkNotNullExpressionValue(cloudDataType, "PRIVATE");
            bVar.a(cloudDataType, list, arrayList);
            return new lnl(true, 0);
        }
        jnl jnl = new jnl();
        HashMap hashMap = new HashMap();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            CloudIOFile cloudIOFile = (CloudIOFile) it.next();
            String key = cloudIOFile.getKey(cg3.a(cloudIOFile));
            Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
            hashMap.put(key, null);
        }
        int i3 = 3;
        kg8.b("FileTransferTaskManager", 3, "[execute] insert " + list.size() + " data priority:" + transferPriority + ' ');
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Object obj2 = this.k;
        synchronized (obj2) {
            try {
                Iterator<T> it2 = list.iterator();
                int i4 = 0;
                while (it2.hasNext()) {
                    CloudIOFile cloudIOFile2 = (CloudIOFile) it2.next();
                    obj = obj2;
                    try {
                        if (b(i2, transferPriority, cloudIOFile2, new c(this, bVar, hashMap, cloudIOFile2, arrayList2, arrayList3), jnl)) {
                            i4++;
                        } else {
                            hashMap.remove(cloudIOFile2.getKey(cg3.a(cloudIOFile2)));
                        }
                        i3 = i3;
                        obj2 = obj;
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
                obj = obj2;
                if (i4 > 0) {
                    list2 = f(list.size(), transferPriority, list);
                } else {
                    list2 = null;
                }
                Unit unit = Unit.INSTANCE;
                if (i4 == 0) {
                    return new lnl(true, 0);
                }
                if (list2 != null) {
                    for (d dVar : list2) {
                        kg8.b("FileTransferTaskManager", i3, "[execute] need pause task file path: " + que.b.a(dVar.b.getFilePath()));
                        l(dVar, cg3.a(dVar.b), 2, 100);
                    }
                }
                n();
                return jnl.b(0);
            } catch (Throwable th3) {
                th = th3;
                obj = obj2;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0054, code lost:
        if (r10.c.getValue() < r19.getValue()) goto L_0x0058;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0057, code lost:
        r8 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x01e8, code lost:
        if (r13.contains(r8) != false) goto L_0x01ea;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x01ec, code lost:
        if (r19 == com.oplus.gallery.business_lib.cloud.TransferPriority.MAX) goto L_0x01ee;
     */
    /* JADX WARNING: Removed duplicated region for block: B:150:0x0205 A[EDGE_INSN: B:150:0x0205->B:94:0x0205 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x0202 A[LOOP:8: B:73:0x01b2->B:92:0x0202, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List f(int r18, com.oplus.gallery.business_lib.cloud.TransferPriority r19, java.util.List r20) {
        /*
        // Method dump skipped, instructions count: 731
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.cloudkitlib.file.FileTransferTaskManager.f(int, com.oplus.gallery.business_lib.cloud.TransferPriority, java.util.List):java.util.List");
    }

    public final void h(d dVar) {
        StringBuilder sb = new StringBuilder("[startTransferFile] type: ");
        sb.append(m(dVar.h));
        sb.append(" path: ");
        sb.append(que.b.a(dVar.b.getFilePath()));
        sb.append(" priority: ");
        sb.append(dVar.c);
        sb.append(" cloudThumbInfo: ");
        sb.append(dVar.b.getCloudThumbInfo());
        sb.append(" isServiceStarted: ");
        al2.b(sb, this.m, "FileTransferTaskManager", 3);
        dVar.f = TaskState.RUNNING;
        if (!this.m) {
            this.m = com.oplus.gallery.framework.abilities.ocloudsync.a.e();
        }
        if (dVar.c == TransferPriority.MAX) {
            com.oplus.gallery.framework.abilities.ocloudsync.a.a().setForceSyncMark(true);
            com.oplus.gallery.framework.abilities.ocloudsync.a.a().cancelIOSpeedLimiter();
        }
        y41 y41 = y41.f12395a;
        Dispatchers dispatchers = Dispatchers.INSTANCE;
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41, (ExecutorCoroutineDispatcher) this.l.getValue(), null, new j(dVar, null), 2, null);
    }

    public final void i(List<? extends CloudIOFile> list) {
        Intrinsics.checkNotNullParameter(list, "files");
        if (list.isEmpty()) {
            kg8.b("FileTransferTaskManager", 3, "[stopFiles] file list is empty");
            return;
        }
        synchronized (this.k) {
            for (CloudIOFile cloudIOFile : list) {
                String key = cloudIOFile.getKey(cg3.a(cloudIOFile));
                if (this.e.containsKey(key)) {
                    d dVar = (d) this.e.get(key);
                    kg8.b("FileTransferTaskManager", 3, "[stopFiles] runningMap remove " + que.b.a(cloudIOFile.getFilePath()));
                    if (dVar != null) {
                        l(dVar, cg3.a(cloudIOFile), 1, 0);
                    }
                } else if (this.h.containsKey(key)) {
                    d dVar2 = (d) this.h.get(key);
                    if (dVar2 != null) {
                        kg8.b("FileTransferTaskManager", 3, "[stopFiles] waitMap remove  " + que.b.a(cloudIOFile.getFilePath()));
                        k(this, dVar2);
                    }
                    this.g.remove(dVar2);
                    this.h.remove(key);
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void j() {
        kg8.b("FileTransferTaskManager", 3, "[stopAll] stopAll");
        synchronized (this.k) {
            for (Map.Entry entry : this.h.entrySet()) {
                k(this, (d) entry.getValue());
            }
            this.g.clear();
            this.h.clear();
            kg8.b("FileTransferTaskManager", 3, "[stopAll] wait queue cleared");
            for (Map.Entry entry2 : this.e.entrySet()) {
                d dVar = (d) entry2.getValue();
                kg8.b("FileTransferTaskManager", 3, "[stopAll] runningMap stopTransferFile path:" + dVar.b.getFilePath());
                l(dVar, cg3.a(dVar.b), 1, 0);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void l(d dVar, CloudDataType cloudDataType, int i2, int i3) {
        StringBuilder sb = new StringBuilder("[stopTransferFile] path: ");
        que que = que.b;
        CloudIOFile cloudIOFile = dVar.b;
        sb.append(que.a(cloudIOFile.getFilePath()));
        sb.append(" stopType: ");
        sb.append(i2);
        sb.append("  priority: ");
        sb.append(dVar.c);
        sb.append(" cloudThumbInfo: ");
        sb.append(cloudIOFile.getCloudThumbInfo());
        kg8.b("FileTransferTaskManager", 3, sb.toString());
        dVar.f = TaskState.CANCELED;
        y41 y41 = y41.f12395a;
        Dispatchers dispatchers = Dispatchers.INSTANCE;
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41, (ExecutorCoroutineDispatcher) this.l.getValue(), null, new k(dVar, cloudDataType, i2, i3, null), 2, null);
    }

    public final void n() {
        o(CloudIOType.DOWNLOAD.getType());
        o(CloudIOType.UPLOAD.getType());
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:29:0x00a5 */
    /* JADX DEBUG: Multi-variable search result rejected for r16v0, resolved type: com.oplus.cloudkitlib.file.FileTransferTaskManager */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [com.oplus.cloudkitlib.file.FileTransferTaskManager$d, T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x008d A[SYNTHETIC] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void o(int r17) {
        /*
        // Method dump skipped, instructions count: 419
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.cloudkitlib.file.FileTransferTaskManager.o(int):void");
    }
}
