package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import com.oplus.aiunit.slowmotion.callback.SlowMotionCallback;
import com.oplus.aiunit.slowmotion.client.AILivePhotoSlowMotionClient;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import com.oplus.aiunit.slowmotion.data.AvailableRspData;
import com.oplus.aiunit.slowmotion.data.ProcessRspData;
import com.oplus.aiunit.slowmotion.request.CancelRequest;
import com.oplus.aiunit.slowmotion.request.SlowMotionRequest;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.io.FilenameUtils;

/* compiled from: AlgoRequester.kt */
@SourceDebugExtension({"SMAP\nAlgoRequester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlgoRequester.kt\ncom/oplus/gallery/plugins/slowmotion/algo/AlgoRequester\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,348:1\n1559#2:349\n1590#2,4:350\n1559#2:354\n1590#2,4:355\n1549#2:359\n1620#2,3:360\n1549#2:363\n1620#2,3:364\n1549#2:367\n1620#2,3:368\n1549#2:372\n1620#2,3:373\n1855#2:376\n1856#2:380\n1#3:371\n29#4:377\n29#4:378\n29#4:379\n*S KotlinDebug\n*F\n+ 1 AlgoRequester.kt\ncom/oplus/gallery/plugins/slowmotion/algo/AlgoRequester\n*L\n193#1:349\n193#1:350,4\n207#1:354\n207#1:355,4\n232#1:359\n232#1:360,3\n245#1:363\n245#1:364,3\n258#1:367\n258#1:368,3\n265#1:372\n265#1:373,3\n302#1:376\n302#1:380\n303#1:377\n304#1:378\n305#1:379\n*E\n"})
/* loaded from: classes10.dex */
public final class go0 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f4672a;
    public final IPluginArgumentsAccessor b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final boolean h;
    public final Float i;
    public final float j;
    public final AILivePhotoSlowMotionClient k;
    public int m;
    public final qyk l = new qyk(0);
    public final ArrayList n = new ArrayList();
    public final c o = new c(this);

    /* compiled from: AlgoRequester.kt */
    /* loaded from: classes10.dex */
    public static final class a extends IllegalStateException {
        public a() {
            this(null, 1, null);
        }

        public a(String str) {
            super(str);
        }

        public /* synthetic */ a(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }
    }

    /* compiled from: AlgoRequester.kt */
    /* loaded from: classes10.dex */
    public static final class b extends CancellationException {
        public b() {
            this(null, 1, null);
        }

        public b(String str) {
            super(str);
        }

        public /* synthetic */ b(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }
    }

    /* compiled from: AlgoRequester.kt */
    @SourceDebugExtension({"SMAP\nAlgoRequester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlgoRequester.kt\ncom/oplus/gallery/plugins/slowmotion/algo/AlgoRequester$callback$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,348:1\n1726#2,3:349\n1726#2,3:352\n*S KotlinDebug\n*F\n+ 1 AlgoRequester.kt\ncom/oplus/gallery/plugins/slowmotion/algo/AlgoRequester$callback$1\n*L\n101#1:349,3\n104#1:352,3\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class c implements SlowMotionCallback {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ go0 f4673a;

        public c(go0 go0) {
            this.f4673a = go0;
        }

        @Override // com.oplus.aiunit.slowmotion.callback.SlowMotionCallback
        public final void onDataAvailable(AvailableRspData availableRspData) {
            boolean z;
            Intrinsics.checkNotNullParameter(availableRspData, "rspData");
            cj0.c("AlgoRequester", "onDataAvailable, rspData=" + availableRspData);
            boolean areEqual = Intrinsics.areEqual(availableRspData.getResultType(), "LowType");
            go0 go0 = this.f4673a;
            boolean z2 = true;
            if (areEqual) {
                ((do0) go0.n.get(availableRspData.getClipIndex())).i = true;
            } else if (Intrinsics.areEqual(availableRspData.getResultType(), "HightType")) {
                ((do0) go0.n.get(availableRspData.getClipIndex())).j = true;
            }
            int i = go0.m & 1;
            ArrayList arrayList = go0.n;
            if (i == 0) {
                if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (!((do0) it.next()).i) {
                            z = false;
                            break;
                        }
                    }
                }
                z = true;
                if (z) {
                    go0.f(go0, 1);
                }
            }
            if ((go0.m & 2) == 0) {
                if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                    Iterator it2 = arrayList.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (!((do0) it2.next()).j) {
                                z2 = false;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                }
                if (z2) {
                    go0.f(go0, 2);
                }
            }
        }

        @Override // com.oplus.aiunit.aikit.base.callback.BaseCallback
        public final void onError(int i, String str, String str2) {
            StringBuilder b = s13.b("doError, errorCode=", i, ", errorMsg=", str, ", expends=");
            b.append(str2);
            cj0.c("AlgoRequester", b.toString());
            go0.d(this.f4673a, i, str);
        }

        @Override // com.oplus.aiunit.slowmotion.callback.SlowMotionCallback
        public final void onProcess(ProcessRspData processRspData) {
            Intrinsics.checkNotNullParameter(processRspData, "rspData");
            go0 go0 = this.f4673a;
            if (go0.m != 0) {
                cj0.c("AlgoRequester", "onProcess, already successed one, do not need process.");
                return;
            }
            cj0.c("AlgoRequester", "onProcess, " + processRspData);
            boolean areEqual = Intrinsics.areEqual(processRspData.getType(), "uploading");
            ArrayList arrayList = go0.n;
            if (areEqual) {
                ((do0) arrayList.get(processRspData.getClipIndex())).g = processRspData.getProcess();
            } else if (Intrinsics.areEqual(processRspData.getType(), "LowDownloading")) {
                ((do0) arrayList.get(processRspData.getClipIndex())).h = processRspData.getProcess();
            }
            go0.e(go0);
        }
    }

    public go0(Context context, IPluginArgumentsAccessor iPluginArgumentsAccessor, String str, String str2, String str3, String str4, String str5, boolean z, Float f, float f2) {
        Intrinsics.checkNotNullParameter(context, "ctx");
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        Intrinsics.checkNotNullParameter(str, "inputSplitDirPath");
        Intrinsics.checkNotNullParameter(str2, "outputSplitDirPath");
        Intrinsics.checkNotNullParameter(str3, "outputResolution");
        Intrinsics.checkNotNullParameter(str4, "fpAuthority");
        Intrinsics.checkNotNullParameter(str5, "outputFileDirPath");
        this.f4672a = context;
        this.b = iPluginArgumentsAccessor;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = z;
        this.i = f;
        this.j = f2;
        this.k = new AILivePhotoSlowMotionClient(context, context.getPackageName());
    }

    public static final void a(go0 go0, List list, File file) {
        ArrayList arrayList = go0.n;
        arrayList.clear();
        List list2 = list;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        int i = 0;
        for (Object obj : list2) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            File file2 = (File) obj;
            arrayList2.add(new do0(i, file2, go0.e, new File(file, "output_low_" + i + FilenameUtils.EXTENSION_SEPARATOR + FilesKt.getExtension(file2)), new File(file, "output_high_" + i + FilenameUtils.EXTENSION_SEPARATOR + FilesKt.getExtension(file2))));
            i = i2;
        }
        arrayList.addAll(arrayList2);
        cj0.c("AlgoRequester", "buildAlgoDatas, " + CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null));
    }

    public static final ArrayList b(go0 go0, List list) {
        List<SlowMotionRequest> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (SlowMotionRequest slowMotionRequest : list2) {
            CancelRequest cancelRequest = new CancelRequest();
            cancelRequest.setRequestId(slowMotionRequest.getRequestId());
            cancelRequest.setTimeout(slowMotionRequest.getTimeout());
            arrayList.add(cancelRequest);
        }
        return arrayList;
    }

    public static final ArrayList c(go0 go0, long j) {
        boolean z;
        ArrayList arrayList = go0.n;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            do0 do0 = (do0) next;
            Integer valueOf = Integer.valueOf(i);
            Float valueOf2 = Float.valueOf(4.0f);
            if (i == CollectionsKt.getLastIndex(arrayList)) {
                z = true;
            } else {
                z = false;
            }
            Boolean valueOf3 = Boolean.valueOf(z);
            File file = do0.b;
            Context context = go0.f4672a;
            String str = go0.f;
            SlowMotionRequest slowMotionRequest = new SlowMotionRequest(valueOf, valueOf2, valueOf3, h19.m(context, str, file).toString(), go0.i, h19.m(context, str, do0.e).toString(), h19.m(context, str, do0.f).toString(), Boolean.valueOf(go0.h), "720p", do0.d);
            slowMotionRequest.setRequestId(UUID.randomUUID().toString());
            slowMotionRequest.setTimeout((int) j);
            arrayList2.add(slowMotionRequest);
            i = i2;
        }
        return arrayList2;
    }

    public static final void d(go0 go0, int i, String str) {
        qyk qyk = go0.l;
        qyk.c = 0;
        qyk.f9217a = i;
        qyk.b = str;
        go0.b.setImmediateArg("slow_motion_result", qyk.a());
    }

    public static final void e(go0 go0) {
        qyk qyk = go0.l;
        qyk.c = 1;
        ArrayList arrayList = go0.n;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            do0 do0 = (do0) it.next();
            arrayList2.add(Float.valueOf(do0.g + do0.h));
        }
        qyk.d = CollectionsKt___CollectionsKt.sumOfFloat(arrayList2) / ((float) (arrayList.size() * 2));
        go0.b.setImmediateArg("slow_motion_result", qyk.a());
    }

    /* JADX INFO: finally extract failed */
    public static final void f(go0 go0, int i) {
        Pair pair;
        go0.getClass();
        cj0.c("AlgoRequester", "doSuccess, type=" + i);
        ArrayList arrayList = go0.n;
        String str = go0.g;
        if (i == 1) {
            go0.m |= 1;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((do0) it.next()).e);
            }
            File file = new File(str, "slowmotion_low.mp4");
            file.delete();
            pair = TuplesKt.to(arrayList2, file);
        } else if (i == 2) {
            go0.m = 2 | go0.m;
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((do0) it2.next()).f);
            }
            File file2 = new File(str, "slowmotion_high.mp4");
            file2.delete();
            pair = TuplesKt.to(arrayList3, file2);
        } else {
            return;
        }
        icn icn = new icn(new jcn((File) pair.getSecond(), (List) pair.getFirst()));
        Intrinsics.checkNotNullParameter("VideoSplitWorker", TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter("doCombine", "method");
        Intrinsics.checkNotNullParameter(icn, "block");
        long currentTimeMillis = System.currentTimeMillis();
        try {
            Boolean invoke = icn.invoke();
            long currentTimeMillis2 = System.currentTimeMillis();
            cj0.c("VideoSplitWorker", "doCombine: cost time: " + (currentTimeMillis2 - currentTimeMillis) + "ms");
            boolean booleanValue = invoke.booleanValue();
            qyk qyk = go0.l;
            if (booleanValue) {
                if (i == 1) {
                    qyk.f = (File) pair.getSecond();
                } else {
                    qyk.g = (File) pair.getSecond();
                }
            }
            qyk.c = 0;
            go0.b.setImmediateArg("slow_motion_result", qyk.a());
        } catch (Throwable th) {
            long currentTimeMillis3 = System.currentTimeMillis();
            cj0.c("VideoSplitWorker", "doCombine: cost time: " + (currentTimeMillis3 - currentTimeMillis) + "ms");
            throw th;
        }
    }

    public static final void g(go0 go0, List list) {
        go0.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            SlowMotionRequest slowMotionRequest = (SlowMotionRequest) it.next();
            String uri = slowMotionRequest.getUri();
            Context context = go0.f4672a;
            if (uri != null) {
                Intrinsics.checkNotNullExpressionValue(uri, "uri");
                Uri parse = Uri.parse(uri);
                if (parse != null) {
                    Intrinsics.checkNotNullParameter(parse, "<this>");
                    Intrinsics.checkNotNullParameter(context, "context");
                    context.revokeUriPermission(parse, 3);
                }
            }
            String backUriLow = slowMotionRequest.getBackUriLow();
            if (backUriLow != null) {
                Intrinsics.checkNotNullExpressionValue(backUriLow, RequestParamConstant.PARAM_KEY_BACK_URI_LOW);
                Uri parse2 = Uri.parse(backUriLow);
                if (parse2 != null) {
                    Intrinsics.checkNotNullParameter(parse2, "<this>");
                    Intrinsics.checkNotNullParameter(context, "context");
                    context.revokeUriPermission(parse2, 3);
                }
            }
            String backUriHight = slowMotionRequest.getBackUriHight();
            if (backUriHight != null) {
                Intrinsics.checkNotNullExpressionValue(backUriHight, "backUriHight");
                Uri parse3 = Uri.parse(backUriHight);
                if (parse3 != null) {
                    Intrinsics.checkNotNullParameter(parse3, "<this>");
                    Intrinsics.checkNotNullParameter(context, "context");
                    context.revokeUriPermission(parse3, 3);
                }
            }
        }
    }
}
