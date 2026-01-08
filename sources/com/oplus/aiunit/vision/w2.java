package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import com.oplus.gallery.business_lib.api.IScanDM;
import com.oplus.tbluniformeditor.plugins.transform.Const;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.io.FilenameUtils;

/* compiled from: AIBestTakeProcessor.kt */
@SourceDebugExtension({"SMAP\nAIBestTakeProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIBestTakeProcessor.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeProcessor\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 Timing.kt\nkotlin/system/TimingKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 8 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,961:1\n29#2:962\n81#3:963\n17#4,6:964\n17#4,6:973\n17#4,6:979\n17#4,6:987\n17#4,6:993\n17#4,6:1002\n17#4,6:1009\n17#4,6:1033\n17#4,5:1039\n22#4:1050\n17#4,6:1052\n17#4,5:1061\n22#4:1070\n17#4,6:1072\n17#4,5:1083\n22#4:1096\n17#4,6:1097\n17#4,6:1111\n17#4,5:1117\n22#4:1130\n17#4,6:1131\n17#4,6:1137\n17#4,6:1145\n2624#5,3:970\n1855#5,2:985\n1747#5,3:999\n1855#5:1008\n766#5:1015\n857#5,2:1016\n1940#5,14:1019\n766#5:1044\n857#5:1045\n1726#5,3:1046\n858#5:1049\n1856#5:1051\n1855#5,2:1067\n1855#5,2:1078\n2634#5:1081\n1655#5,8:1088\n1855#5:1103\n1747#5,3:1104\n1726#5,3:1107\n1856#5:1110\n1655#5,8:1122\n1855#5,2:1143\n1855#5,2:1151\n1477#5:1153\n1502#5,3:1154\n1505#5,3:1164\n766#5:1173\n857#5,2:1174\n1054#5:1176\n1#6:1018\n1#6:1082\n167#7,3:1058\n215#7:1066\n216#7:1069\n215#7:1071\n216#7:1080\n76#7:1167\n96#7,5:1168\n372#8,7:1157\n*S KotlinDebug\n*F\n+ 1 AIBestTakeProcessor.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeProcessor\n*L\n108#1:962\n108#1:963\n174#1:964,6\n199#1:973,6\n211#1:979,6\n285#1:987,6\n305#1:993,6\n384#1:1002,6\n411#1:1009,6\n438#1:1033,6\n444#1:1039,5\n444#1:1050\n486#1:1052,6\n505#1:1061,5\n505#1:1070\n552#1:1072,6\n601#1:1083,5\n601#1:1096\n655#1:1097,6\n716#1:1111,6\n746#1:1117,5\n746#1:1130\n770#1:1131,6\n804#1:1137,6\n817#1:1145,6\n193#1:970,3\n220#1:985,2\n380#1:999,3\n399#1:1008\n422#1:1015\n422#1:1016,2\n422#1:1019,14\n453#1:1044\n453#1:1045\n453#1:1046,3\n453#1:1049\n399#1:1051\n509#1:1067,2\n560#1:1078,2\n568#1:1081\n621#1:1088,8\n678#1:1103\n680#1:1104,3\n690#1:1107,3\n678#1:1110\n754#1:1122,8\n812#1:1143,2\n825#1:1151,2\n844#1:1153\n844#1:1154,3\n844#1:1164,3\n856#1:1173\n856#1:1174,2\n858#1:1176\n568#1:1082\n491#1:1058,3\n507#1:1066\n507#1:1069\n549#1:1071\n549#1:1080\n845#1:1167\n845#1:1168,5\n844#1:1157,7\n*E\n"})
/* loaded from: classes10.dex */
public final class w2 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f11527a;
    public faa b;
    public baa c;
    public boolean d;
    public zan e;
    public ColorSpace f;
    public n3 g;
    public final Lazy h = LazyKt.lazy(o3.INSTANCE);
    public final Lazy i = LazyKt.lazy(u3.INSTANCE);

    /* compiled from: AIBestTakeProcessor.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeProcessor", f = "AIBestTakeProcessor.kt", i = {0, 0, 0}, l = {487}, m = "batchVerify", n = {"refFacesMap", "verifiedFacesMap", "start$iv"}, s = {"L$0", "L$1", "J$0"})
    /* loaded from: classes10.dex */
    public static final class a extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ w2 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(w2 w2Var, Continuation<? super a> continuation) {
            super(continuation);
            this.this$0 = w2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.a(null, this);
        }
    }

    /* compiled from: AIBestTakeProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ long $it;
        final /* synthetic */ Map<w15, List<w15>> $refFacesMap;

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.Map<com.oplus.aiunit.vision.w15, ? extends java.util.List<com.oplus.aiunit.vision.w15>> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j, Map<w15, ? extends List<w15>> map) {
            super(0);
            this.$it = j;
            this.$refFacesMap = map;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[BestTakeTimeCosting] batchVerify, executeVerifying cost time:");
            sb.append(this.$it);
            sb.append(" , refFacesMap's size = ");
            return nl.c(this.$refFacesMap, sb);
        }
    }

    /* compiled from: AIBestTakeProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "batchVerify: Cannot find any verified face.";
        }
    }

    /* compiled from: AIBestTakeProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.ObjectRef<Map<w15, List<w15>>> $verifiedFacesMap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Ref.ObjectRef<Map<w15, List<w15>>> objectRef) {
            super(0);
            this.$verifiedFacesMap = objectRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "batchVerify: verifiedFacesMap = " + this.$verifiedFacesMap.element;
        }
    }

    /* compiled from: AIBestTakeProcessor.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeProcessor", f = "AIBestTakeProcessor.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {403, Const.TRANSFORM_CODE_INPUT_MAP_WIDTH_INVALID, 454}, m = "getRefFacesMap", n = {"this", "currentFaces", "mediaItem", "hasScanAndGroupNearbyImages", "refFacesMap", "multipleFrameResultList", "face", "infoList", "this", "currentFaces", "mediaItem", "hasScanAndGroupNearbyImages", "refFacesMap", "multipleFrameResultList", "face", "refFaces", "infoList", "start$iv", "this", "currentFaces", "mediaItem", "hasScanAndGroupNearbyImages", "refFacesMap", "multipleFrameResultList", "face", "refFaces", "start$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "L$8", "L$9", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "L$8", "J$0"})
    /* loaded from: classes10.dex */
    public static final class e extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ w2 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(w2 w2Var, Continuation<? super e> continuation) {
            super(continuation);
            this.this$0 = w2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.b(null, null, this);
        }
    }

    /* compiled from: AIBestTakeProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ List<w15> $currentFaces;
        final /* synthetic */ w2 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(w2 w2Var, List<w15> list) {
            super(0);
            this.this$0 = w2Var;
            this.$currentFaces = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getRefFacesMap, isInitialized is " + this.this$0.d + " currentFaces' size = " + this.$currentFaces.size() + FilenameUtils.EXTENSION_SEPARATOR;
        }
    }

    /* compiled from: AIBestTakeProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isAnyFaceGrouped;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z) {
            super(0);
            this.$isAnyFaceGrouped = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getRefFacesMap: isAnyFaceGrouped = " + this.$isAnyFaceGrouped;
        }
    }

    /* compiled from: AIBestTakeProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ List<w15> $currentFaces;
        final /* synthetic */ long $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(long j, List<w15> list) {
            super(0);
            this.$it = j;
            this.$currentFaces = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[BestTakeTimeCosting] getRefFacesMap, groupFace with current faces cost time:" + this.$it + " , currentFaces' size = " + this.$currentFaces.size() + FilenameUtils.EXTENSION_SEPARATOR;
        }
    }

    /* compiled from: AIBestTakeProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.ObjectRef<List<w15>> $multipleFrameResultList;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(Ref.ObjectRef<List<w15>> objectRef) {
            super(0);
            this.$multipleFrameResultList = objectRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("getRefFacesMap, parseExtraFrame multipleFrameResultList.size:");
            List<w15> list = this.$multipleFrameResultList.element;
            sb.append(list != null ? Integer.valueOf(list.size()) : null);
            return sb.toString();
        }
    }

    /* compiled from: AIBestTakeProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ long $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(long j) {
            super(0);
            this.$it = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[BestTakeTimeCosting] getRefFacesMap, queryFaceInfoListByGroupId cost time:" + this.$it;
        }
    }

    /* compiled from: AIBestTakeProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ long $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(long j) {
            super(0);
            this.$it = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[BestTakeTimeCosting] getRefFacesMap, processMultiFramePhoto cost time:" + this.$it;
        }
    }

    /* compiled from: AIBestTakeProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ long $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(long j) {
            super(0);
            this.$it = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[BestTakeTimeCosting] getRefFacesMap, scanAndGroupNearbyImages cost time:" + this.$it;
        }
    }

    /* compiled from: AIBestTakeProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ Map<w15, List<w15>> $refFacesMap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(Map<w15, List<w15>> map) {
            super(0);
            this.$refFacesMap = map;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return nl.c(this.$refFacesMap, new StringBuilder("getRefFacesMap, end, refFacesMap: "));
        }
    }

    /* compiled from: AIBestTakeProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.BooleanRef $result;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(Ref.BooleanRef booleanRef) {
            super(0);
            this.$result = booleanRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "initAbility end, init result = " + this.$result.element;
        }
    }

    /* compiled from: AIBestTakeProcessor.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeProcessor", f = "AIBestTakeProcessor.kt", i = {0, 0, 0}, l = {476}, m = "pickVerifyAndCrop", n = {"this", "face", "requireSize"}, s = {"L$0", "L$1", "I$0"})
    /* loaded from: classes10.dex */
    public static final class o extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ w2 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(w2 w2Var, Continuation<? super o> continuation) {
            super(continuation);
            this.this$0 = w2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.f(null, null, 0, this);
        }
    }

    /* compiled from: AIBestTakeProcessor.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeProcessor", f = "AIBestTakeProcessor.kt", i = {0, 0, 0, 0}, l = {568}, m = "processMultiFramePhoto", n = {"this", "face", "bitmapMap", "multiFrameMap"}, s = {"L$0", "L$1", "L$3", "L$4"})
    /* loaded from: classes10.dex */
    public static final class p extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ w2 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(w2 w2Var, Continuation<? super p> continuation) {
            super(continuation);
            this.this$0 = w2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.g(null, null, null, this);
        }
    }

    /* compiled from: AIBestTakeProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class q extends Lambda implements Function0<String> {
        public static final q INSTANCE = new q();

        public q() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "processMultiFramePhoto, parseExtraFrame bitmapMap isEmpty";
        }
    }

    /* compiled from: AIBestTakeProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class r extends Lambda implements Function0<String> {
        final /* synthetic */ Map<Integer, Bitmap> $bitmapMap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(Map<Integer, Bitmap> map) {
            super(0);
            this.$bitmapMap = map;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return nl.c(this.$bitmapMap, new StringBuilder("processMultiFramePhoto, parseExtraFrame bitmapMap.size:"));
        }
    }

    /* compiled from: AIBestTakeProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class s extends Lambda implements Function0<String> {
        final /* synthetic */ long $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(long j) {
            super(0);
            this.$it = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[BestTakeTimeCosting] processMultiFramePhoto, scanImage cost time:" + this.$it;
        }
    }

    /* compiled from: AIBestTakeProcessor.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeProcessor", f = "AIBestTakeProcessor.kt", i = {}, l = {143}, m = "verify", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class t extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ w2 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(w2 w2Var, Continuation<? super t> continuation) {
            super(continuation);
            this.this$0 = w2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.i(null, this);
        }
    }

    public w2(Application application) {
        Intrinsics.checkNotNullParameter(application, "context");
        this.f11527a = application;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r8v2, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r8v5, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r8v6, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0079  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(java.util.Map<com.oplus.aiunit.vision.w15, ? extends java.util.List<com.oplus.aiunit.vision.w15>> r7, kotlin.coroutines.Continuation<? super java.util.Map<com.oplus.aiunit.vision.w15, ? extends java.util.List<com.oplus.aiunit.vision.w15>>> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.oplus.aiunit.vision.w2.a
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.oplus.aiunit.vision.w2$a r0 = (com.oplus.aiunit.vision.w2.a) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.oplus.aiunit.vision.w2$a r0 = new com.oplus.aiunit.vision.w2$a
            r0.<init>(r6, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x003f
            if (r2 != r3) goto L_0x0037
            long r6 = r0.J$0
            java.lang.Object r1 = r0.L$2
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
            java.lang.Object r2 = r0.L$1
            kotlin.jvm.internal.Ref$ObjectRef r2 = (kotlin.jvm.internal.Ref.ObjectRef) r2
            java.lang.Object r0 = r0.L$0
            java.util.Map r0 = (java.util.Map) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L_0x005d
        L_0x0037:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x003f:
            kotlin.jvm.internal.Ref$ObjectRef r8 = com.oplus.aiunit.vision.ou8.b(r8)
            long r4 = java.lang.System.currentTimeMillis()
            r0.L$0 = r7
            r0.L$1 = r8
            r0.L$2 = r8
            r0.J$0 = r4
            r0.label = r3
            java.lang.Object r6 = r6.i(r7, r0)
            if (r6 != r1) goto L_0x0058
            return r1
        L_0x0058:
            r0 = r7
            r1 = r8
            r2 = r1
            r8 = r6
            r6 = r4
        L_0x005d:
            r1.element = r8
            long r4 = java.lang.System.currentTimeMillis()
            long r4 = r4 - r6
            com.oplus.aiunit.vision.w2$b r6 = new com.oplus.aiunit.vision.w2$b
            r6.<init>(r4, r0)
            java.lang.String r7 = "AIBestTakeProcessor"
            r8 = 3
            com.oplus.aiunit.vision.kg8.c(r7, r8, r6)
            T r6 = r2.element
            java.util.Map r6 = (java.util.Map) r6
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L_0x00b3
            T r6 = r2.element
            java.util.Map r6 = (java.util.Map) r6
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L_0x0084
            goto L_0x00a5
        L_0x0084:
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L_0x008c:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L_0x00a5
            java.lang.Object r0 = r6.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x008c
            r3 = 0
        L_0x00a5:
            if (r3 == 0) goto L_0x00a8
            goto L_0x00b3
        L_0x00a8:
            com.oplus.aiunit.vision.w2$d r6 = new com.oplus.aiunit.vision.w2$d
            r6.<init>(r2)
            com.oplus.aiunit.vision.kg8.c(r7, r8, r6)
            T r6 = r2.element
            return r6
        L_0x00b3:
            com.oplus.aiunit.vision.w2$c r6 = com.oplus.aiunit.vision.w2.c.INSTANCE
            com.oplus.aiunit.vision.kg8.H(r7, r8, r6)
            java.util.Map r6 = kotlin.collections.MapsKt.emptyMap()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.w2.a(java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v25, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r2v45, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r2v46, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v58, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v23, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v27, types: [java.util.List, T] */
    /* JADX WARNING: Code restructure failed: missing block: B:178:0x04ad, code lost:
        if (r4 != false) goto L_0x04b2;
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x002d  */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x0368  */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x0380  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x0389  */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x038d  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x00cc  */
    /* JADX WARNING: Removed duplicated region for block: B:241:0x0627  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0150  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x027c  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x0294  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x02c6  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x02f1  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(java.util.List<com.oplus.aiunit.vision.w15> r24, com.oplus.aiunit.vision.qlc r25, kotlin.coroutines.Continuation<? super java.util.Map<com.oplus.aiunit.vision.w15, ? extends java.util.List<com.oplus.aiunit.vision.w15>>> r26) {
        /*
        // Method dump skipped, instructions count: 1600
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.w2.b(java.util.List, com.oplus.aiunit.vision.qlc, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final IScanDM c() {
        return (IScanDM) this.i.getValue();
    }

    /* JADX WARN: Type inference failed for: r5v6, types: [java.util.List, T] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.ArrayList d(java.util.List r17, java.util.List r18, boolean r19) {
        /*
        // Method dump skipped, instructions count: 637
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.w2.d(java.util.List, java.util.List, boolean):java.util.ArrayList");
    }

    public final boolean e(y1d y1d, qpi qpi) {
        x15 x15;
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        faa faa = this.b;
        if (faa == null || (x15 = faa.Y1(this.f11527a)) == null) {
            x15 = null;
        } else {
            booleanRef.element = x15.x5(true, y1d, qpi);
            kg8.c("AIBestTakeProcessor", 3, new n(booleanRef));
        }
        this.c = x15;
        return booleanRef.element;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0092  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object f(com.oplus.aiunit.vision.w15 r8, java.util.List<com.oplus.aiunit.vision.w15> r9, int r10, kotlin.coroutines.Continuation<? super java.util.List<com.oplus.aiunit.vision.w15>> r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof com.oplus.aiunit.vision.w2.o
            if (r0 == 0) goto L_0x0013
            r0 = r11
            com.oplus.aiunit.vision.w2$o r0 = (com.oplus.aiunit.vision.w2.o) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.oplus.aiunit.vision.w2$o r0 = new com.oplus.aiunit.vision.w2$o
            r0.<init>(r7, r11)
        L_0x0018:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x003c
            if (r2 != r3) goto L_0x0034
            int r10 = r0.I$0
            java.lang.Object r7 = r0.L$1
            r8 = r7
            com.oplus.aiunit.vision.w15 r8 = (com.oplus.aiunit.vision.w15) r8
            java.lang.Object r7 = r0.L$0
            com.oplus.aiunit.vision.w2 r7 = (com.oplus.aiunit.vision.w2) r7
            kotlin.ResultKt.throwOnFailure(r11)
            goto L_0x0057
        L_0x0034:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x003c:
            kotlin.ResultKt.throwOnFailure(r11)
            kotlin.Pair r11 = new kotlin.Pair
            r11.<init>(r8, r9)
            java.util.Map r9 = kotlin.collections.MapsKt.mapOf(r11)
            r0.L$0 = r7
            r0.L$1 = r8
            r0.I$0 = r10
            r0.label = r3
            java.lang.Object r11 = r7.a(r9, r0)
            if (r11 != r1) goto L_0x0057
            return r1
        L_0x0057:
            java.util.Map r11 = (java.util.Map) r11
            java.lang.Object r9 = r11.get(r8)
            java.util.List r9 = (java.util.List) r9
            if (r9 != 0) goto L_0x0065
            java.util.List r9 = kotlin.collections.CollectionsKt.emptyList()
        L_0x0065:
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.List r9 = kotlin.collections.CollectionsKt.take(r9, r10)
            java.util.Collection r9 = (java.util.Collection) r9
            java.util.List r9 = kotlin.collections.CollectionsKt.toMutableList(r9)
            kotlin.Pair r10 = new kotlin.Pair
            r10.<init>(r8, r9)
            java.util.Map r8 = kotlin.collections.MapsKt.mapOf(r10)
            r7.getClass()
            long r10 = java.lang.System.currentTimeMillis()
            java.util.Set r0 = r8.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x0089:
            boolean r1 = r0.hasNext()
            r2 = 3
            java.lang.String r3 = "AIBestTakeProcessor"
            if (r1 == 0) goto L_0x00c8
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r1 = r1.getValue()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L_0x00a2:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L_0x0089
            java.lang.Object r4 = r1.next()
            com.oplus.aiunit.vision.w15 r4 = (com.oplus.aiunit.vision.w15) r4
            android.graphics.ColorSpace r5 = r7.f
            if (r5 != 0) goto L_0x00b6
            android.graphics.ColorSpace r5 = com.oplus.aiunit.vision.yk4.c()
        L_0x00b6:
            android.graphics.Bitmap r5 = com.oplus.aiunit.vision.r6.d(r4, r5)
            com.oplus.aiunit.vision.u2 r6 = new com.oplus.aiunit.vision.u2
            r6.<init>(r5, r4)
            com.oplus.aiunit.vision.kg8.c(r3, r2, r6)
            if (r5 == 0) goto L_0x00a2
            com.oplus.aiunit.vision.p1.j(r5, r4)
            goto L_0x00a2
        L_0x00c8:
            long r0 = java.lang.System.currentTimeMillis()
            long r0 = r0 - r10
            com.oplus.aiunit.vision.v2 r7 = new com.oplus.aiunit.vision.v2
            r7.<init>(r0, r8)
            com.oplus.aiunit.vision.kg8.c(r3, r2, r7)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.w2.f(com.oplus.aiunit.vision.w15, java.util.List, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0107 A[Catch: all -> 0x01c1, TryCatch #0 {all -> 0x01c1, blocks: (B:18:0x006d, B:20:0x0073, B:25:0x0087, B:28:0x0099, B:31:0x00a2, B:32:0x00c0, B:34:0x00c6, B:36:0x00fb, B:42:0x0107, B:43:0x010e, B:45:0x0114, B:47:0x0138, B:49:0x0141), top: B:83:0x006d }] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x016a A[Catch: all -> 0x004c, TryCatch #2 {all -> 0x004c, blocks: (B:12:0x0040, B:53:0x0160, B:55:0x016a, B:56:0x0170, B:58:0x0176, B:60:0x018a, B:62:0x019a, B:64:0x019e, B:65:0x01a2, B:67:0x01a8, B:68:0x01ac), top: B:86:0x0040 }] */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x01af  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x0131 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object g(com.oplus.aiunit.vision.w15 r25, com.oplus.aiunit.vision.qlc r26, java.util.List<com.oplus.aiunit.vision.w15> r27, kotlin.coroutines.Continuation<? super java.util.List<com.oplus.aiunit.vision.w15>> r28) {
        /*
        // Method dump skipped, instructions count: 458
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.w2.g(com.oplus.aiunit.vision.w15, com.oplus.aiunit.vision.qlc, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0048  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.ArrayList h(android.graphics.Bitmap r9, com.oplus.aiunit.vision.qlc r10, boolean r11) {
        /*
        // Method dump skipped, instructions count: 233
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.w2.h(android.graphics.Bitmap, com.oplus.aiunit.vision.qlc, boolean):java.util.ArrayList");
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object i(java.util.Map<com.oplus.aiunit.vision.w15, ? extends java.util.List<com.oplus.aiunit.vision.w15>> r5, kotlin.coroutines.Continuation<? super java.util.Map<com.oplus.aiunit.vision.w15, ? extends java.util.List<com.oplus.aiunit.vision.w15>>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.oplus.aiunit.vision.w2.t
            if (r0 == 0) goto L_0x0013
            r0 = r6
            com.oplus.aiunit.vision.w2$t r0 = (com.oplus.aiunit.vision.w2.t) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.oplus.aiunit.vision.w2$t r0 = new com.oplus.aiunit.vision.w2$t
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            kotlin.ResultKt.throwOnFailure(r6)
            goto L_0x0041
        L_0x0029:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0031:
            kotlin.ResultKt.throwOnFailure(r6)
            com.oplus.aiunit.vision.zan r4 = r4.e
            if (r4 == 0) goto L_0x0045
            r0.label = r3
            java.lang.Object r6 = r4.a(r5, r0)
            if (r6 != r1) goto L_0x0041
            return r1
        L_0x0041:
            java.util.Map r6 = (java.util.Map) r6
            if (r6 != 0) goto L_0x0049
        L_0x0045:
            java.util.Map r6 = kotlin.collections.MapsKt.emptyMap()
        L_0x0049:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.w2.i(java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
