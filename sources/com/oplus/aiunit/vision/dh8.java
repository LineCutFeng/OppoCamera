package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.Rect;
import com.oplus.aiuint.open.bestface.GroupPhotoBestFaceClient;
import com.oplus.aiuint.open.bestface.GroupPhotoOrientation;
import com.oplus.aiuint.open.bestface.plugin.GroupPhotoBestFace;
import com.oplus.aiuint.open.bestface.plugin.GroupPhotoFace;
import com.oplus.aiuint.open.bestface.plugin.GroupPhotoFeature;
import com.oplus.aiunit.core.utils.AILog;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.Job;

/* compiled from: GPExpressionOptEngine.kt */
@SourceDebugExtension({"SMAP\nGPExpressionOptEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GPExpressionOptEngine.kt\ncom/oplus/gallery/framework/abilities/groupphoto/engine/face/GPExpressionOptEngine\n+ 2 Timing.kt\nkotlin/system/TimingKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 -JvmPlatform.kt\nokio/_JvmPlatformKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,414:1\n17#2,6:415\n1855#3,2:421\n1855#3:424\n1856#3:426\n33#4:423\n1#5:425\n*S KotlinDebug\n*F\n+ 1 GPExpressionOptEngine.kt\ncom/oplus/gallery/framework/abilities/groupphoto/engine/face/GPExpressionOptEngine\n*L\n88#1:415,6\n203#1:421,2\n350#1:424\n350#1:426\n295#1:423\n*E\n"})
/* loaded from: classes9.dex */
public final class dh8 implements aba {

    /* renamed from: a  reason: collision with root package name */
    public GroupPhotoBestFaceClient f3269a;
    public final ReentrantLock b = new ReentrantLock();
    public Deferred<? extends List<GroupPhotoBestFace>> c;

    /* compiled from: GPExpressionOptEngine.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.groupphoto.engine.face.GPExpressionOptEngine$initBestFaceClient$1$1", f = "GPExpressionOptEngine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $appContext;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$appContext = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$appContext, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AILog.init(this.$appContext, bi8.f2380a);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: GPExpressionOptEngine.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ long $this_apply;
        final /* synthetic */ dh8 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j, dh8 dh8) {
            super(0);
            this.$this_apply = j;
            this.this$0 = dh8;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("<initBestFaceClient> cost time=");
            sb.append(this.$this_apply);
            sb.append(", bestFaceClient=");
            GroupPhotoBestFaceClient groupPhotoBestFaceClient = this.this$0.f3269a;
            sb.append(groupPhotoBestFaceClient != null ? groupPhotoBestFaceClient.hashCode() : 0);
            return sb.toString();
        }
    }

    public static ArrayList f(Bitmap bitmap, Map map, ykh ykh) {
        List<GroupPhotoFeature> list;
        Bitmap bitmap2;
        long currentTimeMillis = System.currentTimeMillis();
        if (bitmap.isRecycled()) {
            kg8.H("GPExpressionOptEngine", 3, sg8.INSTANCE);
            return null;
        } else if (ykh == null || (list = ykh.f12589a) == null) {
            kg8.H("GPExpressionOptEngine", 3, ah8.INSTANCE);
            return null;
        } else if (list.size() < 1) {
            kg8.H("GPExpressionOptEngine", 3, tg8.INSTANCE);
            return null;
        } else {
            ArrayList arrayList = new ArrayList();
            for (GroupPhotoFeature groupPhotoFeature : list) {
                Bitmap l = w52.l(bitmap, groupPhotoFeature.getFaceRect());
                if (l == null) {
                    kg8.s("GPExpressionOptEngine", 3, null, xg8.INSTANCE, 4);
                } else {
                    Intrinsics.checkNotNull(l);
                    GroupPhotoFeature bestFaceFeature = groupPhotoFeature.getBestFaceFeature();
                    if (bestFaceFeature == null) {
                        kg8.c("GPExpressionOptEngine", 3, ug8.INSTANCE);
                    } else if (map == null || (bitmap2 = (Bitmap) map.get(bestFaceFeature.getImageTag())) == null) {
                        kg8.H("GPExpressionOptEngine", 3, new yg8(groupPhotoFeature));
                    } else if (bitmap2.isRecycled()) {
                        kg8.H("GPExpressionOptEngine", 3, new vg8(groupPhotoFeature));
                    } else {
                        Bitmap l2 = w52.l(bitmap2, bestFaceFeature.getFaceRect());
                        int groupId = groupPhotoFeature.getGroupId();
                        Rect faceRect = groupPhotoFeature.getFaceRect();
                        PointF[] facePoints = groupPhotoFeature.getFacePoints();
                        PointF[] facePoints2 = bestFaceFeature.getFacePoints();
                        Integer valueOf = Integer.valueOf(e8k.j(bestFaceFeature.getImageTag()));
                        kg8.c("GPExpressionOptEngine", 3, new wg8(valueOf.intValue()));
                        Unit unit = Unit.INSTANCE;
                        arrayList.add(new GroupPhotoFace(groupId, l, faceRect, facePoints, l2, facePoints2, "", "", valueOf));
                    }
                }
            }
            kg8.c("GPExpressionOptEngine", 3, new zg8(currentTimeMillis, arrayList));
            return arrayList;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v17, types: [com.oplus.aiunit.vision.fl7] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v19, types: [com.oplus.aiunit.vision.fl7] */
    /* JADX WARNING: Can't wrap try/catch for region: R(10:2|(2:4|(7:6|8|114|(1:(1:(3:12|13|46)(2:14|15))(3:16|17|37))(4:18|115|19|(2:21|(2:23|(2:25|26)(2:27|(2:29|30)(2:31|(2:33|(1:35)(2:36|37))(3:39|40|(2:42|(1:44)(2:45|46))(2:48|(2:50|51)(2:52|(2:54|55)(5:56|(4:59|(2:61|62)(1:120)|72|57)|118|73|(2:75|76)(4:77|(2:82|(2:84|85)(2:86|(2:88|89)(4:90|(1:92)(1:93)|94|(2:101|102)(6:103|105|109|(1:111)|112|113))))|97|98))))))))(2:99|(0)(0)))(6:104|105|109|(0)|112|113))|38|47|(0)(0)))|7|8|114|(0)(0)|38|47|(0)(0)|(1:(0))) */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x028d, code lost:
        r0 = th;
     */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x02a4 A[Catch: all -> 0x028d, TryCatch #0 {all -> 0x028d, blocks: (B:13:0x0052, B:17:0x007b, B:37:0x012e, B:46:0x016a, B:50:0x017d, B:52:0x018d, B:54:0x0191, B:56:0x0199, B:57:0x01b7, B:59:0x01bd, B:61:0x01c5, B:62:0x01c9, B:63:0x01cc, B:64:0x01cf, B:66:0x01df, B:67:0x01e9, B:69:0x01f9, B:70:0x0203, B:71:0x0206, B:72:0x020d, B:73:0x0218, B:75:0x0225, B:77:0x022d, B:79:0x0233, B:82:0x0238, B:84:0x023c, B:86:0x024d, B:88:0x025a, B:90:0x0263, B:92:0x0278, B:93:0x0287, B:94:0x028a, B:97:0x028f, B:101:0x02a4, B:103:0x02b5, B:105:0x02ba), top: B:114:0x0030 }] */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x02b5 A[Catch: all -> 0x028d, TryCatch #0 {all -> 0x028d, blocks: (B:13:0x0052, B:17:0x007b, B:37:0x012e, B:46:0x016a, B:50:0x017d, B:52:0x018d, B:54:0x0191, B:56:0x0199, B:57:0x01b7, B:59:0x01bd, B:61:0x01c5, B:62:0x01c9, B:63:0x01cc, B:64:0x01cf, B:66:0x01df, B:67:0x01e9, B:69:0x01f9, B:70:0x0203, B:71:0x0206, B:72:0x020d, B:73:0x0218, B:75:0x0225, B:77:0x022d, B:79:0x0233, B:82:0x0238, B:84:0x023c, B:86:0x024d, B:88:0x025a, B:90:0x0263, B:92:0x0278, B:93:0x0287, B:94:0x028a, B:97:0x028f, B:101:0x02a4, B:103:0x02b5, B:105:0x02ba), top: B:114:0x0030 }] */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0032  */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x02d1  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0080  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x017d A[Catch: all -> 0x028d, TryCatch #0 {all -> 0x028d, blocks: (B:13:0x0052, B:17:0x007b, B:37:0x012e, B:46:0x016a, B:50:0x017d, B:52:0x018d, B:54:0x0191, B:56:0x0199, B:57:0x01b7, B:59:0x01bd, B:61:0x01c5, B:62:0x01c9, B:63:0x01cc, B:64:0x01cf, B:66:0x01df, B:67:0x01e9, B:69:0x01f9, B:70:0x0203, B:71:0x0206, B:72:0x020d, B:73:0x0218, B:75:0x0225, B:77:0x022d, B:79:0x0233, B:82:0x0238, B:84:0x023c, B:86:0x024d, B:88:0x025a, B:90:0x0263, B:92:0x0278, B:93:0x0287, B:94:0x028a, B:97:0x028f, B:101:0x02a4, B:103:0x02b5, B:105:0x02ba), top: B:114:0x0030 }] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x018d A[Catch: all -> 0x028d, TryCatch #0 {all -> 0x028d, blocks: (B:13:0x0052, B:17:0x007b, B:37:0x012e, B:46:0x016a, B:50:0x017d, B:52:0x018d, B:54:0x0191, B:56:0x0199, B:57:0x01b7, B:59:0x01bd, B:61:0x01c5, B:62:0x01c9, B:63:0x01cc, B:64:0x01cf, B:66:0x01df, B:67:0x01e9, B:69:0x01f9, B:70:0x0203, B:71:0x0206, B:72:0x020d, B:73:0x0218, B:75:0x0225, B:77:0x022d, B:79:0x0233, B:82:0x0238, B:84:0x023c, B:86:0x024d, B:88:0x025a, B:90:0x0263, B:92:0x0278, B:93:0x0287, B:94:0x028a, B:97:0x028f, B:101:0x02a4, B:103:0x02b5, B:105:0x02ba), top: B:114:0x0030 }] */
    /* JADX WARNING: Unknown variable types count: 4 */
    @Override // com.oplus.aiunit.vision.aba
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(android.graphics.Bitmap r31, java.util.Map r32, com.oplus.aiunit.vision.ykh r33, com.oplus.aiunit.vision.ua9 r34, com.oplus.aiunit.vision.og8 r35, kotlin.coroutines.Continuation r36) {
        /*
        // Method dump skipped, instructions count: 776
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.dh8.a(android.graphics.Bitmap, java.util.Map, com.oplus.aiunit.vision.ykh, com.oplus.aiunit.vision.ua9, com.oplus.aiunit.vision.og8, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.oplus.aiunit.vision.aba
    public final void b(Context context) {
        Intrinsics.checkNotNullParameter(context, "appContext");
        long currentTimeMillis = System.currentTimeMillis();
        if (this.f3269a == null) {
            this.f3269a = new GroupPhotoBestFaceClient(context);
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new a(context, null), 3, null);
            kg8.c("GPExpressionOptEngine", 3, new b(System.currentTimeMillis() - currentTimeMillis, this));
        }
    }

    @Override // com.oplus.aiunit.vision.aba
    public final Object c(Bitmap bitmap, String str, String str2, int i) {
        Object obj;
        long currentTimeMillis;
        GroupPhotoBestFaceClient groupPhotoBestFaceClient;
        GroupPhotoOrientation groupPhotoOrientation;
        try {
            Result.Companion companion = Result.Companion;
            currentTimeMillis = System.currentTimeMillis();
            groupPhotoBestFaceClient = this.f3269a;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (groupPhotoBestFaceClient != null) {
            int i2 = i % 360;
            if (i2 < 0) {
                i2 += 360;
            }
            if (i2 < 90) {
                groupPhotoOrientation = GroupPhotoOrientation.UP;
            } else if (i2 < 180) {
                groupPhotoOrientation = GroupPhotoOrientation.LEFT;
            } else if (i2 < 270) {
                groupPhotoOrientation = GroupPhotoOrientation.DOWN;
            } else {
                groupPhotoOrientation = GroupPhotoOrientation.RIGHT;
            }
            List<GroupPhotoFeature> faceDetector = groupPhotoBestFaceClient.faceDetector(bitmap, str, str2, groupPhotoOrientation);
            Intrinsics.checkNotNullExpressionValue(faceDetector, "faceDetector(...)");
            ykh ykh = new ykh(faceDetector, null);
            kg8.c("GPExpressionOptEngine", 3, new bh8(currentTimeMillis, ykh));
            return ykh;
        }
        obj = Result.m99constructorimpl(null);
        Throwable r7 = Result.m102exceptionOrNullimpl(obj);
        if (r7 != null) {
            kg8.H("GPExpressionOptEngine", 3, new ch8(r7));
        }
        if (Result.m105isFailureimpl(obj)) {
            return null;
        }
        return obj;
    }

    @Override // com.oplus.aiunit.vision.aba
    public final Unit d() {
        kg8.c("GPExpressionOptEngine", 5, pg8.INSTANCE);
        GroupPhotoBestFaceClient groupPhotoBestFaceClient = this.f3269a;
        if (groupPhotoBestFaceClient != null) {
            groupPhotoBestFaceClient.stop();
        }
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.aba
    public final Object e(ykh ykh) {
        Object obj;
        long currentTimeMillis;
        GroupPhotoBestFaceClient groupPhotoBestFaceClient;
        try {
            Result.Companion companion = Result.Companion;
            currentTimeMillis = System.currentTimeMillis();
            groupPhotoBestFaceClient = this.f3269a;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (groupPhotoBestFaceClient != null) {
            List<GroupPhotoFeature> cluster = groupPhotoBestFaceClient.cluster(ykh.f12589a, false);
            Intrinsics.checkNotNullExpressionValue(cluster, "cluster(...)");
            kg8 kg8 = kg8.f6299a;
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            ykh ykh2 = new ykh(cluster, Boxing.boxLong(currentTimeMillis2));
            kg8.c("GPExpressionOptEngine", 3, new qg8(currentTimeMillis2, ykh2));
            return ykh2;
        }
        obj = Result.m99constructorimpl(null);
        Throwable r8 = Result.m102exceptionOrNullimpl(obj);
        if (r8 != null) {
            kg8.H("GPExpressionOptEngine", 3, new rg8(r8));
        }
        if (Result.m105isFailureimpl(obj)) {
            return null;
        }
        return obj;
    }

    public final void g(GroupPhotoBestFaceClient groupPhotoBestFaceClient, ArrayList arrayList) {
        if (this.c == null) {
            ReentrantLock reentrantLock = this.b;
            reentrantLock.lock();
            try {
                if (this.c == null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    yd9 yd9 = new yd9();
                    Dispatchers dispatchers = Dispatchers.INSTANCE;
                    Lazy lazy = oba.f7967a;
                    Intrinsics.checkNotNullParameter(dispatchers, "<this>");
                    this.c = BuildersKt__Builders_commonKt.async$default(yd9, (ExecutorCoroutineDispatcher) oba.f7967a.getValue(), null, new eh8(groupPhotoBestFaceClient, arrayList, currentTimeMillis, null), 2, null);
                }
                Unit unit = Unit.INSTANCE;
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.aba
    public final Unit release() {
        kg8.c("GPExpressionOptEngine", 3, yh8.INSTANCE);
        GroupPhotoBestFaceClient groupPhotoBestFaceClient = this.f3269a;
        if (groupPhotoBestFaceClient != null) {
            groupPhotoBestFaceClient.stop();
        }
        this.f3269a = null;
        this.c = null;
        return Unit.INSTANCE;
    }
}
