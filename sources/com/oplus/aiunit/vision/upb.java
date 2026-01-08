package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.Size;
import androidx.annotation.WorkerThread;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.internal.ProgressionUtilKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: LnSDrawableDataCodec.kt */
@SourceDebugExtension({"SMAP\nLnSDrawableDataCodec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LnSDrawableDataCodec.kt\ncom/oplus/gallery/photo_page/viewmodel/liftandshift/LnSDrawableDataCodec\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,302:1\n1855#2,2:303\n1855#2,2:305\n1855#2,2:307\n1855#2:309\n1856#2:311\n1864#2,3:318\n1#3:310\n17#4,6:312\n*S KotlinDebug\n*F\n+ 1 LnSDrawableDataCodec.kt\ncom/oplus/gallery/photo_page/viewmodel/liftandshift/LnSDrawableDataCodec\n*L\n88#1:303,2\n92#1:305,2\n119#1:307,2\n138#1:309\n138#1:311\n233#1:318,3\n214#1:312,6\n*E\n"})
/* loaded from: classes8.dex */
public final class upb {

    /* compiled from: LnSDrawableDataCodec.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $version;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(0);
            this.$version = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("[bytesBufferToLnSDrawableData] version="), this.$version, " in the buffer is not available for version:0");
        }
    }

    /* compiled from: LnSDrawableDataCodec.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSDrawableDataCodec$bytesBufferToLnSDrawableData$1$3", f = "LnSDrawableDataCodec.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nLnSDrawableDataCodec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LnSDrawableDataCodec.kt\ncom/oplus/gallery/photo_page/viewmodel/liftandshift/LnSDrawableDataCodec$bytesBufferToLnSDrawableData$1$3\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,302:1\n1864#2,3:303\n*S KotlinDebug\n*F\n+ 1 LnSDrawableDataCodec.kt\ncom/oplus/gallery/photo_page/viewmodel/liftandshift/LnSDrawableDataCodec$bytesBufferToLnSDrawableData$1$3\n*L\n126#1:303,3\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ DataInputStream $dis;
        final /* synthetic */ ConcurrentHashMap<Integer, zob> $lnSBitmapDrawableMaps;
        final /* synthetic */ ArrayList<Integer> $lnsBitmapDrawableByteCountList;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ upb this$0;

        /* compiled from: LnSDrawableDataCodec.kt */
        @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSDrawableDataCodec$bytesBufferToLnSDrawableData$1$3$1$1", f = "LnSDrawableDataCodec.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ byte[] $byteArr;
            final /* synthetic */ int $index;
            final /* synthetic */ ConcurrentHashMap<Integer, zob> $lnSBitmapDrawableMaps;
            int label;
            final /* synthetic */ upb this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(upb upb, byte[] bArr, ConcurrentHashMap<Integer, zob> concurrentHashMap, int i, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = upb;
                this.$byteArr = bArr;
                this.$lnSBitmapDrawableMaps = concurrentHashMap;
                this.$index = i;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$byteArr, this.$lnSBitmapDrawableMaps, this.$index, continuation);
            }

            /* JADX INFO: finally extract failed */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    qi8.d("LnSDrawableDataCodec.byteArrayToLnSBitmapDrawable");
                    upb upb = this.this$0;
                    byte[] bArr = this.$byteArr;
                    upb.getClass();
                    DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
                    try {
                        Rect rect = new Rect(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readInt());
                        int readInt = dataInputStream.readInt();
                        ArrayList b = upb.b(dataInputStream.readInt(), dataInputStream);
                        int available = dataInputStream.available();
                        byte[] bArr2 = new byte[available];
                        dataInputStream.read(bArr2);
                        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr2, 0, available);
                        Intrinsics.checkNotNullExpressionValue(decodeByteArray, "decodeByteArray(...)");
                        zob zob = new zob(decodeByteArray, rect, readInt, b);
                        CloseableKt.closeFinally(dataInputStream, null);
                        this.$lnSBitmapDrawableMaps.put(Boxing.boxInt(this.$index), zob);
                        qi8.g();
                        return Unit.INSTANCE;
                    } finally {
                        try {
                            throw th;
                        } catch (Throwable th) {
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ArrayList<Integer> arrayList, DataInputStream dataInputStream, upb upb, ConcurrentHashMap<Integer, zob> concurrentHashMap, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$lnsBitmapDrawableByteCountList = arrayList;
            this.$dis = dataInputStream;
            this.this$0 = upb;
            this.$lnSBitmapDrawableMaps = concurrentHashMap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.$lnsBitmapDrawableByteCountList, this.$dis, this.this$0, this.$lnSBitmapDrawableMaps, continuation);
            bVar.L$0 = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                ArrayList<Integer> arrayList = this.$lnsBitmapDrawableByteCountList;
                DataInputStream dataInputStream = this.$dis;
                upb upb = this.this$0;
                ConcurrentHashMap<Integer, zob> concurrentHashMap = this.$lnSBitmapDrawableMaps;
                int i = 0;
                for (Object obj2 : arrayList) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    byte[] bArr = new byte[((Number) obj2).intValue()];
                    dataInputStream.read(bArr);
                    Job unused = BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getIO(), null, new a(upb, bArr, concurrentHashMap, i, null), 2, null);
                    i = i2;
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static ArrayList b(int i, DataInputStream dataInputStream) {
        ArrayList arrayList = new ArrayList();
        long currentTimeMillis = System.currentTimeMillis();
        byte[] bArr = new byte[i * 2 * 4];
        dataInputStream.read(bArr);
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        wrap.clear();
        int capacity = wrap.capacity() / 4;
        int[] iArr = new int[capacity];
        wrap.asIntBuffer().get(iArr);
        int i2 = 0;
        int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, capacity - 1, 2);
        if (progressionLastElement >= 0) {
            while (true) {
                arrayList.add(new Point(iArr[i2], iArr[i2 + 1]));
                if (i2 == progressionLastElement) {
                    break;
                }
                i2 += 2;
            }
        }
        kg8.i("LnSDrawableDataCodec", new xpb(System.currentTimeMillis() - currentTimeMillis), 2);
        return arrayList;
    }

    public static void c(DataOutputStream dataOutputStream, List list) {
        int size = list.size() * 2;
        int[] iArr = new int[size];
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Point point = (Point) obj;
            int i3 = i * 2;
            iArr[i3] = point.x;
            iArr[i3 + 1] = point.y;
            i = i2;
        }
        ByteBuffer allocate = ByteBuffer.allocate(size * 4);
        allocate.clear();
        allocate.asIntBuffer().put(iArr);
        dataOutputStream.write(allocate.array());
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Throwable, com.oplus.aiunit.vision.tpb, java.lang.Object, kotlin.coroutines.CoroutineContext] */
    @WorkerThread
    public final tpb a(ai2 ai2) {
        Intrinsics.checkNotNullParameter(ai2, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER);
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(lh2.g(ai2.b, ai2.f1940a, ai2.c)));
        try {
            int readInt = dataInputStream.readInt();
            th = 0;
            if (readInt != 0) {
                kg8.u("LnSDrawableDataCodec", th, new a(readInt), 2);
                return th;
            }
            Size size = new Size(dataInputStream.readInt(), dataInputStream.readInt());
            int readInt2 = dataInputStream.readInt();
            ArrayList arrayList = new ArrayList();
            Iterator<Integer> it = new IntRange(1, readInt2).iterator();
            while (it.hasNext()) {
                ((IntIterator) it).nextInt();
                arrayList.add(Integer.valueOf(dataInputStream.readInt()));
            }
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            Object unused = BuildersKt__BuildersKt.runBlocking$default(th, new b(arrayList, dataInputStream, this, concurrentHashMap, null), 1, th);
            ArrayList arrayList2 = new ArrayList();
            Iterator<Integer> it2 = RangesKt.until(0, readInt2).iterator();
            while (it2.hasNext()) {
                zob zob = (zob) concurrentHashMap.get(Integer.valueOf(((IntIterator) it2).nextInt()));
                if (zob != null) {
                    arrayList2.add(zob);
                }
            }
            return new tpb(readInt, size, arrayList2);
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }
}
