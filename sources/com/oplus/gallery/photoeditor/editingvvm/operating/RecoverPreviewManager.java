package com.oplus.gallery.photoeditor.editingvvm.operating;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.ai1;
import com.oplus.aiunit.vision.bee;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.c9a;
import com.oplus.aiunit.vision.gg8;
import com.oplus.aiunit.vision.jsn;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lee;
import com.oplus.aiunit.vision.mqa;
import com.oplus.aiunit.vision.mse;
import com.oplus.aiunit.vision.oa3;
import com.oplus.aiunit.vision.oab;
import com.oplus.aiunit.vision.qhi;
import com.oplus.aiunit.vision.r52;
import com.oplus.aiunit.vision.rpb;
import com.oplus.aiunit.vision.xi1;
import com.oplus.aiunit.vision.yde;
import com.oplus.aiunit.vision.z8a;
import com.oplus.aiunit.vision.zg1;
import com.oplus.gallery.business_lib.model.config.PhotoEditorType;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.inputarguments.InputsEditFrom;
import com.oplus.gallery.photoeditor.editingvvm.operating.f;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* compiled from: RecoverPreviewManager.kt */
@SourceDebugExtension({"SMAP\nRecoverPreviewManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecoverPreviewManager.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/RecoverPreviewManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 5 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 6 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,998:1\n1#2:999\n1054#3:1000\n350#3,7:1001\n800#3,11:1008\n800#3,11:1019\n800#3,11:1030\n45#4,4:1041\n29#5:1045\n29#5:1047\n81#6:1046\n81#6:1048\n*S KotlinDebug\n*F\n+ 1 RecoverPreviewManager.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/RecoverPreviewManager\n*L\n473#1:1000\n592#1:1001,7\n593#1:1008,11\n612#1:1019,11\n616#1:1030,11\n671#1:1041,4\n720#1:1045\n806#1:1047\n720#1:1046\n806#1:1048\n*E\n"})
/* loaded from: classes10.dex */
public final class RecoverPreviewManager implements CoroutineScope {

    /* renamed from: a  reason: collision with root package name */
    public final lee f14924a;
    public final EditingVM b;
    public final Application c;
    public final b d;
    public c9a h;
    public f.b i;
    public mse j;
    public oa3 k;
    public com.oplus.gallery.framework.abilities.editing.sink.g l;
    public jsn m;
    public Job o;
    public long r;
    public boolean s;
    public final oab e = new oab();
    public int f = 1;
    public int g = 1;
    public boolean p = true;
    public final MutableSharedFlow<Integer> q = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
    public final xi1 t = new xi1(this, new a0(this), new b0(this));
    public final Job n = BuildersKt__Builders_commonKt.launch$default(this, null, null, new r(this, null), 3, null);

    /* compiled from: RecoverPreviewManager.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/operating/RecoverPreviewManager$ProcessType;", "", "type", "", "(Ljava/lang/String;II)V", "getType", "()I", "ProcessIpu", "ProcessParametric", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes10.dex */
    public static final class ProcessType extends Enum<ProcessType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ProcessType[] $VALUES;
        public static final ProcessType ProcessIpu = new ProcessType("ProcessIpu", 0, 0);
        public static final ProcessType ProcessParametric = new ProcessType("ProcessParametric", 1, 1);
        private final int type;

        private static final /* synthetic */ ProcessType[] $values() {
            return new ProcessType[]{ProcessIpu, ProcessParametric};
        }

        static {
            ProcessType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private ProcessType(String str, int i, int i2) {
            this.type = i2;
        }

        public static EnumEntries<ProcessType> getEntries() {
            return $ENTRIES;
        }

        public static ProcessType valueOf(String str) {
            return (ProcessType) Enum.valueOf(ProcessType.class, str);
        }

        public static ProcessType[] values() {
            return (ProcessType[]) $VALUES.clone();
        }

        public final int getType() {
            return this.type;
        }
    }

    /* compiled from: RecoverPreviewManager.kt */
    /* loaded from: classes10.dex */
    public static final class a {
        public static boolean a(String str, InputsEditFrom inputsEditFrom, boolean z) {
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            boolean z7;
            boolean z8;
            boolean z9;
            boolean z10;
            boolean z11;
            if (!bq4.e("feature_is_support_project_save", false, 4)) {
                return false;
            }
            kg8.c("InputArgumentsVM", 3, new s(str));
            if (Intrinsics.areEqual(str, PhotoEditorType.OLIVE_SLOW_MOTION.getTag())) {
                z2 = true;
            } else {
                z2 = Intrinsics.areEqual(str, PhotoEditorType.NORMAL.getTag());
            }
            if (z2) {
                z3 = true;
            } else {
                z3 = Intrinsics.areEqual(str, PhotoEditorType.PRIVACY_WATERMARK.getTag());
            }
            if (z3) {
                z4 = true;
            } else {
                z4 = Intrinsics.areEqual(str, PhotoEditorType.PORTRAIT_BLUR.getTag());
            }
            if (z4) {
                z = true;
            } else {
                if (Intrinsics.areEqual(str, PhotoEditorType.AI_LIGHTING.getTag())) {
                    z5 = true;
                } else {
                    z5 = Intrinsics.areEqual(str, PhotoEditorType.IMAGE_QUALITY_ENHANCE.getTag());
                }
                if (z5) {
                    z6 = true;
                } else {
                    z6 = Intrinsics.areEqual(str, PhotoEditorType.PASSERBY_ELIMINATE.getTag());
                }
                if (z6) {
                    z7 = true;
                } else {
                    z7 = Intrinsics.areEqual(str, PhotoEditorType.AI_ELIMINATE.getTag());
                }
                if (z7) {
                    z8 = true;
                } else {
                    z8 = Intrinsics.areEqual(str, PhotoEditorType.AI_REPAIR_DEBLUR.getTag());
                }
                if (z8) {
                    z9 = true;
                } else {
                    z9 = Intrinsics.areEqual(str, PhotoEditorType.AI_COMPOSITION.getTag());
                }
                if (z9) {
                    z10 = true;
                } else {
                    z10 = Intrinsics.areEqual(str, PhotoEditorType.AI_REPAIR_DEREFLECTION.getTag());
                }
                if (z10) {
                    z11 = true;
                } else {
                    z11 = Intrinsics.areEqual(str, PhotoEditorType.AI_BESTTAKE.getTag());
                }
                if (!z11) {
                    z = false;
                }
            }
            if (z || inputsEditFrom == InputsEditFrom.SCREENSHOT) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: RecoverPreviewManager.kt */
    /* loaded from: classes10.dex */
    public interface b {
        void a(oa3 oa3);

        void b(mse mse);
    }

    /* compiled from: RecoverPreviewManager.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14927a;

        static {
            int[] iArr = new int[ProcessType.values().length];
            try {
                iArr[ProcessType.ProcessParametric.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProcessType.ProcessIpu.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f14927a = iArr;
        }
    }

    /* compiled from: RecoverPreviewManager.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager", f = "RecoverPreviewManager.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {529, 536}, m = "createImageReplaceRecord", n = {"this", "srcBitmap", "hdrImageContent", "startTime", "methodStartTime", "srcBitmap", "startTime", "recoverSrcBitmapTexture", "gainBitmap", "hdrInfoMap", "methodStartTime"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0"})
    /* loaded from: classes10.dex */
    public static final class d extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ RecoverPreviewManager this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(RecoverPreviewManager recoverPreviewManager, Continuation<? super d> continuation) {
            super(continuation);
            this.this$0 = recoverPreviewManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.e(null, this);
        }
    }

    /* compiled from: RecoverPreviewManager.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.LongRef $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Ref.LongRef longRef) {
            super(0);
            this.$startTime = longRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return gg8.a(System.currentTimeMillis(), this.$startTime.element, new StringBuilder("[createImageReplaceRecord] srcBitmap uploadTexture costTime = "));
        }
    }

    /* compiled from: RecoverPreviewManager.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.LongRef $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(Ref.LongRef longRef) {
            super(0);
            this.$startTime = longRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return gg8.a(System.currentTimeMillis(), this.$startTime.element, new StringBuilder("[createImageReplaceRecord] gainBitmap uploadTexture costTime = "));
        }
    }

    /* compiled from: RecoverPreviewManager.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $gainBitmap;
        final /* synthetic */ long $methodStartTime;
        final /* synthetic */ r52 $recoverGainBitmapTexture;
        final /* synthetic */ r52 $recoverSrcBitmapTexture;
        final /* synthetic */ Bitmap $srcBitmap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(Bitmap bitmap, Bitmap bitmap2, r52 r52, r52 r522, long j) {
            super(0);
            this.$srcBitmap = bitmap;
            this.$gainBitmap = bitmap2;
            this.$recoverSrcBitmapTexture = r52;
            this.$recoverGainBitmapTexture = r522;
            this.$methodStartTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[createImageReplaceRecord] bitmap = ");
            mqa.a(this.$srcBitmap, sb, " x ");
            rpb.a(this.$srcBitmap, sb, " gainBitmap = ");
            Bitmap bitmap = this.$gainBitmap;
            Integer num = null;
            sb.append(bitmap != null ? Integer.valueOf(bitmap.getWidth()) : null);
            sb.append(" x ");
            Bitmap bitmap2 = this.$gainBitmap;
            sb.append(bitmap2 != null ? Integer.valueOf(bitmap2.getHeight()) : null);
            sb.append(" recoverSrcBitmapTexture = ");
            r52 r52 = this.$recoverSrcBitmapTexture;
            sb.append(r52 != null ? Integer.valueOf(r52.getTextureId()) : null);
            sb.append(" recoverGainBitmapTexture = ");
            r52 r522 = this.$recoverGainBitmapTexture;
            if (r522 != null) {
                num = Integer.valueOf(r522.getTextureId());
            }
            sb.append(num);
            sb.append(" costTime = ");
            return gg8.a(System.currentTimeMillis(), this.$methodStartTime, sb);
        }
    }

    /* compiled from: Comparisons.kt */
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 RecoverPreviewManager.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/RecoverPreviewManager\n*L\n1#1,328:1\n473#2:329\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class h<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(bee.a((yde) t2, true)), Integer.valueOf(bee.a((yde) t, true)));
        }
    }

    /* compiled from: RecoverPreviewManager.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager", f = "RecoverPreviewManager.kt", i = {0}, l = {461}, m = "createRecoverRecordList", n = {"this"}, s = {"L$0"})
    /* loaded from: classes10.dex */
    public static final class i extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ RecoverPreviewManager this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(RecoverPreviewManager recoverPreviewManager, Continuation<? super i> continuation) {
            super(continuation);
            this.this$0 = recoverPreviewManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.f(null, this);
        }
    }

    /* compiled from: RecoverPreviewManager.kt */
    @SourceDebugExtension({"SMAP\nRecoverPreviewManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecoverPreviewManager.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/RecoverPreviewManager$createRecoverRecordList$4$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,998:1\n1549#2:999\n1620#2,3:1000\n*S KotlinDebug\n*F\n+ 1 RecoverPreviewManager.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/RecoverPreviewManager$createRecoverRecordList$4$1\n*L\n474#1:999\n474#1:1000,3\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ List<yde> $it;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.yde> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(List<? extends yde> list) {
            super(0);
            this.$it = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[createRecordList] recordList = ");
            List<yde> list = this.$it;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (yde yde : list) {
                arrayList.add(yde.e());
            }
            sb.append(arrayList);
            return sb.toString();
        }
    }

    public RecoverPreviewManager(lee lee, EditingVM editingVM, Application application, f.p0 p0Var) {
        Intrinsics.checkNotNullParameter(lee, "operatingStack");
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        Intrinsics.checkNotNullParameter(application, "app");
        Intrinsics.checkNotNullParameter(p0Var, "iTaskFinishCallback");
        this.f14924a = lee;
        this.b = editingVM;
        this.c = application;
        this.d = p0Var;
        kg8.c("RecoverPreviewManager", 3, q.INSTANCE);
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x005d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object a(com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager r6, com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager.ProcessType r7, kotlin.coroutines.Continuation r8) {
        /*
            r6.getClass()
            boolean r0 = r8 instanceof com.oplus.gallery.photoeditor.editingvvm.operating.y
            if (r0 == 0) goto L_0x0016
            r0 = r8
            com.oplus.gallery.photoeditor.editingvvm.operating.y r0 = (com.oplus.gallery.photoeditor.editingvvm.operating.y) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x001b
        L_0x0016:
            com.oplus.gallery.photoeditor.editingvvm.operating.y r0 = new com.oplus.gallery.photoeditor.editingvvm.operating.y
            r0.<init>(r6, r8)
        L_0x001b:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0045
            if (r2 == r4) goto L_0x003d
            if (r2 != r3) goto L_0x0035
            long r6 = r0.J$0
            java.lang.Object r0 = r0.L$0
            com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager r0 = (com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L_0x0076
        L_0x0035:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x003d:
            java.lang.Object r6 = r0.L$0
            com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager r6 = (com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L_0x0053
        L_0x0045:
            kotlin.ResultKt.throwOnFailure(r8)
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r8 = r6.f(r7, r0)
            if (r8 != r1) goto L_0x0053
            goto L_0x0086
        L_0x0053:
            java.util.List r8 = (java.util.List) r8
            long r4 = java.lang.System.currentTimeMillis()
            boolean r7 = r6.p
            if (r7 == 0) goto L_0x0084
            com.oplus.aiunit.vision.hii r7 = new com.oplus.aiunit.vision.hii
            r2 = 0
            r7.<init>(r6, r8, r2)
            kotlinx.coroutines.flow.Flow r7 = kotlinx.coroutines.flow.FlowKt.callbackFlow(r7)
            r0.L$0 = r6
            r0.J$0 = r4
            r0.label = r3
            java.lang.Object r7 = kotlinx.coroutines.flow.FlowKt.single(r7, r0)
            if (r7 != r1) goto L_0x0074
            goto L_0x0086
        L_0x0074:
            r0 = r6
            r6 = r4
        L_0x0076:
            r0.g()
            com.oplus.gallery.photoeditor.editingvvm.operating.z r8 = new com.oplus.gallery.photoeditor.editingvvm.operating.z
            r8.<init>(r6)
            java.lang.String r6 = "RecoverPreviewManager"
            r7 = 3
            com.oplus.aiunit.vision.kg8.c(r6, r7, r8)
        L_0x0084:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L_0x0086:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager.a(com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager, com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager$ProcessType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0023  */
    /* JADX WARNING: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b() {
        /*
            r5 = this;
            com.oplus.gallery.photoeditor.editingvvm.EditingVM r0 = r5.b
            com.oplus.aiunit.vision.xpa r0 = r0.x
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x001d
            java.lang.String r3 = "PageManagementVM/StrategyID"
            java.lang.Object r3 = com.oplus.aiunit.vision.han.b(r0, r3)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r4 = com.oplus.gallery.photoeditor.R$id.strategy_specific_portrait_blur
            if (r3 != 0) goto L_0x0015
            goto L_0x001d
        L_0x0015:
            int r3 = r3.intValue()
            if (r3 != r4) goto L_0x001d
            r3 = r1
            goto L_0x001e
        L_0x001d:
            r3 = r2
        L_0x001e:
            r5.s = r3
            if (r3 == 0) goto L_0x0023
            goto L_0x0032
        L_0x0023:
            if (r0 == 0) goto L_0x002d
            boolean r5 = com.oplus.aiunit.vision.i4f.a(r0)
            if (r5 != r1) goto L_0x002d
            r5 = r1
            goto L_0x002e
        L_0x002d:
            r5 = r2
        L_0x002e:
            if (r5 != 0) goto L_0x0031
            goto L_0x0032
        L_0x0031:
            r1 = r2
        L_0x0032:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager.b():boolean");
    }

    public final void d() {
        boolean z;
        Job job;
        Job job2 = this.o;
        boolean z2 = false;
        if (job2 == null || !job2.isActive()) {
            z = false;
        } else {
            z = true;
        }
        if (z && (job = this.o) != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job3 = this.n;
        if (job3 != null && job3.isActive()) {
            z2 = true;
        }
        if (z2) {
            if (job3 != null) {
                Job.DefaultImpls.cancel$default(job3, (CancellationException) null, 1, (Object) null);
            }
            this.d.a(this.k);
        }
        kg8.c("RecoverPreviewManager", 3, new qhi(this));
    }

    /* JADX WARNING: Removed duplicated region for block: B:100:0x027d  */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x028c  */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x02a7  */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x02b2  */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x02b6  */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x02c1  */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0071  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x01d8  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x01dd  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x01e0  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x01f9  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x021c A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x021d  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0236  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x023f  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x024b  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x0254  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x025c  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x026e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object e(com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager.ProcessType r34, kotlin.coroutines.Continuation<? super com.oplus.aiunit.vision.jxa> r35) {
        /*
        // Method dump skipped, instructions count: 717
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager.e(com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager$ProcessType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0071  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00ab  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00ae  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object f(com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager.ProcessType r21, kotlin.coroutines.Continuation<? super java.util.List<? extends com.oplus.aiunit.vision.yde>> r22) {
        /*
        // Method dump skipped, instructions count: 208
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager.f(com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager$ProcessType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void g() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        zg1 X;
        ai1 ai1;
        com.oplus.gallery.framework.abilities.editing.sink.g gVar = this.l;
        if (gVar != null) {
            c9a c9a = this.h;
            if (!(c9a == null || (X = c9a.X()) == null || (ai1 = X.f12982a) == null)) {
                ai1.d(IAvSink.AvSinkType.OUTPUT, gVar);
            }
            this.l = null;
        }
        c9a c9a2 = this.h;
        if (c9a2 != null) {
            int intValue = Integer.valueOf(c9a2.m()).intValue();
            Context applicationContext = this.c.getApplicationContext();
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = null;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(z8a.class);
            } else {
                autoCloseable = null;
            }
            z8a z8a = (z8a) autoCloseable;
            if (z8a != null) {
                z8a.r2(intValue);
            }
            this.h = null;
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.b.getCoroutineContext();
    }
}
