package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.uh1;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.framework.abilities.editing.asset.IAvAsset;
import com.oplus.gallery.framework.abilities.editing.editor.EditorRequestResult;
import com.oplus.gallery.framework.abilities.editing.editor.PipelineEditMode;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.framework.editingability.pipeline.PipelineOutFrameType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FramePipelineAssembler.kt */
@SourceDebugExtension({"SMAP\nFramePipelineAssembler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FramePipelineAssembler.kt\ncom/oplus/gallery/framework/editingability/pipeline/FramePipelineAssembler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,541:1\n1#2:542\n46#3,3:543\n46#3,3:546\n*S KotlinDebug\n*F\n+ 1 FramePipelineAssembler.kt\ncom/oplus/gallery/framework/editingability/pipeline/FramePipelineAssembler\n*L\n245#1:543,3\n508#1:546,3\n*E\n"})
/* loaded from: classes9.dex */
public final class n68 {

    /* renamed from: a  reason: collision with root package name */
    public final j78 f7452a;
    public final ozj b;
    public final f71 c;
    public final o71 d;
    public final rg1 e;
    public final x58 f;
    public final jo0 g;
    public final k89 h;
    public final Lazy i = LazyKt.lazy(d.INSTANCE);
    public boolean j;
    public final PipelineEditMode k;

    /* compiled from: FramePipelineAssembler.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<Message, Unit> {
        final /* synthetic */ n68 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(n68 n68) {
            super(1);
            this.this$0 = n68;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Message message) {
            invoke(message);
            return Unit.INSTANCE;
        }

        public final void invoke(Message message) {
            Pair pair;
            uh1.b remove;
            Integer num;
            uh1.b remove2;
            j68 j68;
            Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
            n68 n68 = this.this$0;
            Object obj = message.obj;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.framework.editingability.pipeline.source.FrameSource");
            nb8 nb8 = (nb8) obj;
            n68.getClass();
            int i = 3;
            kg8.c("Editor#FramePipelineAssembler", 3, new o68(n68, nb8));
            int i2 = nb8.d;
            f96.c(i2, "Editor#FramePipelineAssembler", "[doAssemblePipeline]");
            int i3 = nb8.d;
            ArrayList arrayList = new ArrayList();
            List<pb8> list = nb8.c;
            if (!list.isEmpty()) {
                Iterator<pb8> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        pair = new Pair(new mp6(i3, EditorRequestResult.RESULT_REQUEST_PREPARED), arrayList);
                        break;
                    }
                    pb8 next = it.next();
                    vi1 vi1 = next.f8415a;
                    if (n68.j) {
                        kg8.c("Editor#FramePipelineAssembler", i, r68.INSTANCE);
                        pair = new Pair(new mp6(i3, EditorRequestResult.RESULT_FAILURE_BY_USER_CANCEL), CollectionsKt.emptyList());
                        break;
                    }
                    List<ob8> list2 = next.b;
                    if (list2.isEmpty()) {
                        kg8.s("Editor#FramePipelineAssembler", i, null, new s68(n68), 4);
                        pair = new Pair(new mp6(i3, EditorRequestResult.RESULT_FAILURE_BY_REQUEST_PARAM_INVALID), CollectionsKt.emptyList());
                        break;
                    }
                    IAvSink iAvSink = nb8.b;
                    Pair<mp6, j68> b = n68.b(list2.get(0), iAvSink, i3);
                    j68 second = b.getSecond();
                    if (second == null) {
                        kg8.s("Editor#FramePipelineAssembler", i, null, new u68(n68), 4);
                        pair = new Pair(b.getFirst(), CollectionsKt.emptyList());
                        break;
                    }
                    if (list2.size() == 2) {
                        Pair<mp6, j68> b2 = n68.b(list2.get(1), iAvSink, i3);
                        j68 = b2.getSecond();
                        if (j68 == null) {
                            kg8.s("Editor#FramePipelineAssembler", 3, null, t68.INSTANCE, 4);
                            pair = new Pair(b2.getFirst(), CollectionsKt.emptyList());
                            break;
                        } else if (vi1 != null) {
                            f96.b(kg8.f6299a, "Editor#FramePipelineAssemblerUtil", d88.INSTANCE);
                        }
                    } else {
                        j68 = null;
                    }
                    arrayList.add(new m68(second, j68));
                    i = 3;
                }
            } else {
                kg8.s("Editor#FramePipelineAssembler", 3, null, q68.INSTANCE, 4);
                pair = new Pair(new mp6(i3, EditorRequestResult.RESULT_FAILURE_BY_REQUEST_PARAM_INVALID), CollectionsKt.emptyList());
            }
            f96.d(i2);
            kg8.c("Editor#FramePipelineAssembler", 3, new p68(n68, nb8));
            mp6 mp6 = (mp6) pair.getFirst();
            int i4 = mp6.f7270a;
            if (((mp6) pair.getFirst()).b == EditorRequestResult.RESULT_REQUEST_PREPARED) {
                j78 j78 = this.this$0.f7452a;
                List list3 = (List) pair.getSecond();
                uh1 uh1 = (uh1) j78;
                uh1.getClass();
                StringBuilder sb = new StringBuilder("[onFramePipelineAssembleFinished] requestCode:");
                sb.append(i4);
                sb.append(", pipelines size:");
                if (list3 == null) {
                    num = null;
                } else {
                    num = Integer.valueOf(list3.size());
                }
                sb.append(num);
                kg8.b("Editor#AvPipelineScheduler", 3, sb.toString());
                uh1.n();
                synchronized (uh1.h) {
                    remove2 = uh1.h.remove(Integer.valueOf(i4));
                }
                if (remove2 == null) {
                    kg8.l("Editor#AvPipelineScheduler", 3, "[onFramePipelineAssembleFinished] Can not find frameRenderingRequest for requestCode:" + i4, null);
                    uh1.a(true);
                } else if (!uh1.r) {
                    IAvSink.AvSinkType c = remove2.b.c();
                    PipelineOutFrameType pipelineOutFrameType = PipelineOutFrameType.OUT_FRAME_FOR_SINK_PREVIEW;
                    if (c == IAvSink.AvSinkType.BITMAP) {
                        pipelineOutFrameType = PipelineOutFrameType.OUT_FRAME_FOR_SINK_GET_BITMAP;
                    } else if (c == IAvSink.AvSinkType.OUTPUT) {
                        pipelineOutFrameType = PipelineOutFrameType.OUT_FRAME_FOR_SINK_OUTPUT;
                    }
                    synchronized (uh1.i) {
                        uh1.i.put(Integer.valueOf(i4), remove2);
                    }
                    i88 i88 = uh1.e;
                    i88.getClass();
                    Intrinsics.checkNotNullParameter(list3, "pipelines");
                    Intrinsics.checkNotNullParameter(pipelineOutFrameType, "pipelineOutType");
                    kg8.c("Editor#FramePipelineDriver", 3, new s88(i4));
                    mn9.a(i88.g(), 2, list3, new t88(i4, pipelineOutFrameType), 4);
                    uh1.i(mp6, true);
                }
            } else {
                uh1 uh12 = (uh1) this.this$0.f7452a;
                uh12.getClass();
                kg8.b("Editor#AvPipelineScheduler", 3, "[onFramePipelineAssembleFailed] requestCode:" + i4);
                uh12.n();
                synchronized (uh12.h) {
                    remove = uh12.h.remove(Integer.valueOf(i4));
                }
                if (remove == null) {
                    kg8.l("Editor#AvPipelineScheduler", 3, "[onFramePipelineAssembleFailed] Can not find frameRenderingRequest for requestCode:" + i4, null);
                    uh12.a(true);
                    return;
                }
                EditorRequestResult editorRequestResult = mp6.b;
                remove.f10809a.G0(editorRequestResult.getResultCode(), editorRequestResult.getResultMsg());
                uh12.i(mp6, true);
                uh12.a(true);
            }
        }
    }

    /* compiled from: FramePipelineAssembler.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function1<Message, Unit> {
        final /* synthetic */ n68 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(n68 n68) {
            super(1);
            this.this$0 = n68;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Message message) {
            invoke(message);
            return Unit.INSTANCE;
        }

        public final void invoke(Message message) {
            Intrinsics.checkNotNullParameter(message, "it");
            uh1 uh1 = (uh1) this.this$0.f7452a;
            uh1.getClass();
            kg8.b("Editor#AvPipelineScheduler", 3, "[onFramePipelineAssembleReleased]");
            uh1.f();
        }
    }

    /* compiled from: FramePipelineAssembler.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f7453a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[IAvAsset.AvAssetType.values().length];
            try {
                iArr[IAvAsset.AvAssetType.VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IAvAsset.AvAssetType.BITMAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IAvAsset.AvAssetType.TEXTURE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f7453a = iArr;
            int[] iArr2 = new int[IAvSink.HdrFrameType.values().length];
            try {
                iArr2[IAvSink.HdrFrameType.TYPE_LOCAL_HDR.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[IAvSink.HdrFrameType.TYPE_ULTRA_HDR.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[IAvSink.HdrFrameType.SDR.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            b = iArr2;
        }
    }

    /* compiled from: FramePipelineAssembler.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<mn9> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final mn9 invoke() {
            return new mn9("AssemblePipelineHandler");
        }
    }

    /* compiled from: FramePipelineAssembler.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ ob8 $layerSource;
        final /* synthetic */ IAvSink $sink;
        final /* synthetic */ n68 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(n68 n68, ob8 ob8, IAvSink iAvSink) {
            super(0);
            this.this$0 = n68;
            this.$layerSource = ob8;
            this.$sink = iAvSink;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[prepareLayerPipeline], sessionName = " + this.this$0.b.f8285a + ", layerSource: " + this.$layerSource + ", resolution: " + this.$sink.g() + ", pipelineEditMode = $" + this.this$0.k.name();
        }
    }

    /* compiled from: FramePipelineAssembler.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ mp6 $editorResultState;
        final /* synthetic */ n68 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(n68 n68, mp6 mp6) {
            super(0);
            this.this$0 = n68;
            this.$editorResultState = mp6;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[prepareLayerPipeline], sessionName = " + this.this$0.b.f8285a + ", get input frame error editorResultState = " + this.$editorResultState;
        }
    }

    /* compiled from: FramePipelineAssembler.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ Pair<mp6, List<ow5>> $algoDataListPair;
        final /* synthetic */ n68 this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.Pair<com.oplus.aiunit.vision.mp6, ? extends java.util.List<com.oplus.aiunit.vision.ow5>> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(n68 n68, Pair<mp6, ? extends List<ow5>> pair) {
            super(0);
            this.this$0 = n68;
            this.$algoDataListPair = pair;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[prepareLayerPipeline], sessionName = " + this.this$0.b.f8285a + ", init algorithm list error editorResultState = " + this.$algoDataListPair.getFirst();
        }
    }

    public n68(j78 j78, ozj ozj, f71 f71, o71 o71, rg1 rg1, x58 x58, jo0 jo0, k89 k89) {
        Intrinsics.checkNotNullParameter(j78, Constants.METHOD_CALLBACK);
        Intrinsics.checkNotNullParameter(ozj, "sessionConfig");
        Intrinsics.checkNotNullParameter(f71, "assetFrameAccessor");
        Intrinsics.checkNotNullParameter(o71, "assetMetadataAccessor");
        Intrinsics.checkNotNullParameter(rg1, "avAlgoManager");
        Intrinsics.checkNotNullParameter(x58, "bitmapPool");
        Intrinsics.checkNotNullParameter(jo0, "algoSourcePool");
        Intrinsics.checkNotNullParameter(k89, "gpuFrameManager");
        this.f7452a = j78;
        this.b = ozj;
        this.c = f71;
        this.d = o71;
        this.e = rg1;
        this.f = x58;
        this.g = jo0;
        this.h = k89;
        this.k = ozj.c;
        a().b(1, new a(this));
        a().b(2, new b(this));
        mn9 a2 = a();
        HandlerThread handlerThread = a2.f7244a;
        handlerThread.start();
        a2.b = new Handler(handlerThread.getLooper(), new kn9(a2));
    }

    public final mn9 a() {
        return (mn9) this.i.getValue();
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:76:0x031c */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:248:0x0812 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r3v1. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r8v5. Raw type applied. Possible types: T */
    /* JADX DEBUG: Type inference failed for r12v1. Raw type applied. Possible types: T */
    /* JADX DEBUG: Type inference failed for r0v40. Raw type applied. Possible types: T */
    /* JADX DEBUG: Type inference failed for r0v56. Raw type applied. Possible types: T */
    /* JADX DEBUG: Type inference failed for r5v49. Raw type applied. Possible types: T, java.lang.Object */
    /* JADX DEBUG: Type inference failed for r0v64. Raw type applied. Possible types: T */
    /* JADX DEBUG: Type inference failed for r0v66. Raw type applied. Possible types: T */
    /* JADX DEBUG: Type inference failed for r3v44. Raw type applied. Possible types: T */
    /* JADX DEBUG: Type inference failed for r3v46. Raw type applied. Possible types: T */
    /* JADX DEBUG: Type inference failed for r0v69. Raw type applied. Possible types: T */
    /* JADX DEBUG: Type inference failed for r3v52. Raw type applied. Possible types: T, java.lang.Object */
    /* JADX WARN: Type inference failed for: r23v1, types: [T] */
    /* JADX WARN: Type inference failed for: r6v8, types: [int] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v3, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v30, types: [T, com.oplus.gallery.framework.editingability.pipeline.frame.b] */
    /* JADX WARN: Type inference failed for: r5v29, types: [T, com.oplus.gallery.framework.editingability.pipeline.frame.d] */
    /* JADX WARN: Type inference failed for: r7v33, types: [T, com.oplus.gallery.framework.editingability.pipeline.frame.b] */
    /* JADX WARN: Type inference failed for: r0v72, types: [T, com.oplus.gallery.framework.editingability.pipeline.frame.d] */
    /* JADX WARN: Type inference failed for: r3v64, types: [T] */
    /* JADX WARN: Type inference failed for: r6v54 */
    /* JADX WARN: Type inference failed for: r6v56 */
    /* JADX WARN: Type inference failed for: r6v57 */
    /* JADX WARN: Type inference failed for: r3v94 */
    /* JADX WARN: Type inference failed for: r3v95 */
    /* JADX WARN: Type inference failed for: r23v3 */
    /* JADX WARN: Type inference failed for: r23v4 */
    /* JADX WARN: Type inference failed for: r23v5 */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x0471  */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x047b  */
    /* JADX WARNING: Removed duplicated region for block: B:149:0x05f2  */
    /* JADX WARNING: Removed duplicated region for block: B:168:0x0660  */
    /* JADX WARNING: Removed duplicated region for block: B:256:0x026f A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0208  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0267  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x028b  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x02f6  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x032b  */
    /* JADX WARNING: Unknown variable types count: 9 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final kotlin.Pair<com.oplus.aiunit.vision.mp6, com.oplus.aiunit.vision.j68> b(com.oplus.aiunit.vision.ob8 r51, com.oplus.gallery.framework.abilities.editing.sink.IAvSink r52, int r53) {
        /*
        // Method dump skipped, instructions count: 2242
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.n68.b(com.oplus.aiunit.vision.ob8, com.oplus.gallery.framework.abilities.editing.sink.IAvSink, int):kotlin.Pair");
    }
}
