package com.oplus.gallery.photo_page.viewmodel.liftandshift;

import android.graphics.Bitmap;
import android.util.Size;
import com.oplus.aiunit.vision.edo;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mpb;
import com.oplus.aiunit.vision.mqa;
import com.oplus.aiunit.vision.npb;
import com.oplus.aiunit.vision.opb;
import com.oplus.aiunit.vision.prb;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.t65;
import com.oplus.aiunit.vision.umb;
import com.oplus.aiunit.vision.vlc;
import com.oplus.gallery.foundation.liftandshift.common.ThumbImageType;
import com.oplus.gallery.foundation.liftandshift.data.LnSDetectStatus;
import com.oplus.gallery.photo_page.viewmodel.liftandshift.f;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: LnSOperator.kt */
/* loaded from: classes8.dex */
public abstract class LnSOperator {
    public static final Size c = new Size(-1, -1);

    /* renamed from: a  reason: collision with root package name */
    public final mpb f14614a;
    public final umb b;

    /* compiled from: LnSOperator.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/liftandshift/LnSOperator$LnSActuatorType;", "", "(Ljava/lang/String;I)V", "isRender", "", "RENDER", "CONTENT", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class LnSActuatorType extends Enum<LnSActuatorType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ LnSActuatorType[] $VALUES;
        public static final LnSActuatorType RENDER = new LnSActuatorType("RENDER", 0);
        public static final LnSActuatorType CONTENT = new LnSActuatorType("CONTENT", 1);

        private static final /* synthetic */ LnSActuatorType[] $values() {
            return new LnSActuatorType[]{RENDER, CONTENT};
        }

        static {
            LnSActuatorType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private LnSActuatorType(String str, int i) {
        }

        public static EnumEntries<LnSActuatorType> getEntries() {
            return $ENTRIES;
        }

        public static LnSActuatorType valueOf(String str) {
            return (LnSActuatorType) Enum.valueOf(LnSActuatorType.class, str);
        }

        public static LnSActuatorType[] values() {
            return (LnSActuatorType[]) $VALUES.clone();
        }

        public final boolean isRender() {
            if (this == RENDER) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: LnSOperator.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator", f = "LnSOperator.kt", i = {0}, l = {164}, m = "doContentLns", n = {"result"}, s = {"L$0"})
    /* loaded from: classes8.dex */
    public static final class a extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ LnSOperator this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(LnSOperator lnSOperator, Continuation<? super a> continuation) {
            super(continuation);
            this.this$0 = lnSOperator;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            LnSOperator lnSOperator = this.this$0;
            Size size = LnSOperator.c;
            return lnSOperator.b(null, null, this);
        }
    }

    /* compiled from: LnSOperator.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[doContentLns] canDoContentLns is false.";
        }
    }

    /* compiled from: LnSOperator.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function3<qlc, Size, Size, Pair<? extends opb, ? extends Size>> {
        final /* synthetic */ LnSOperator this$0;

        /* compiled from: LnSOperator.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ Size $baseContentSize;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Size size) {
                super(0);
                this.$baseContentSize = size;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[doContentLns] checkResultFromCache getResultFromDiskCache has no value, baseContentSize=" + this.$baseContentSize;
            }
        }

        /* compiled from: LnSOperator.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ Size $baseContentSize;
            final /* synthetic */ opb $detectResult;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(Size size, opb opb) {
                super(0);
                this.$baseContentSize = size;
                this.$detectResult = opb;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[doContentLns] checkResultFromCache packedResultData has value, baseContentSize=" + this.$baseContentSize + " detectResult=" + this.$detectResult;
            }
        }

        /* compiled from: LnSOperator.kt */
        /* renamed from: com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator$c$c  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0888c extends Lambda implements Function0<String> {
            public static final C0888c INSTANCE = new C0888c();

            public C0888c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[doContentLns] checkResultFromCache has no value, canOperateCacheResultToDisk is false";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(LnSOperator lnSOperator) {
            super(3);
            this.this$0 = lnSOperator;
        }

        public final Pair<opb, Size> invoke(qlc qlc, Size size, Size size2) {
            Intrinsics.checkNotNullParameter(qlc, "mediaItem");
            Intrinsics.checkNotNullParameter(size, "<anonymous parameter 1>");
            Intrinsics.checkNotNullParameter(size2, "baseContentSize");
            LnSOperator lnSOperator = this.this$0;
            Size size3 = LnSOperator.c;
            lnSOperator.getClass();
            if (!vlc.x(qlc)) {
                ArrayList b2 = this.this$0.f14614a.b(qlc, size2);
                if (t65.b(b2)) {
                    kg8.P("LnSOperator", null, new a(size2), 2);
                    return new Pair<>(null, size2);
                }
                opb a2 = this.this$0.b.a(LnSDetectStatus.DETECT_SUCCESS, size2, b2);
                kg8.i("LnSOperator", new b(size2, a2), 2);
                return new Pair<>(a2, size2);
            }
            kg8.P("LnSOperator", null, C0888c.INSTANCE, 2);
            return new Pair<>(null, LnSOperator.c);
        }
    }

    /* compiled from: LnSOperator.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function3<opb, Size, Size, Unit> {
        final /* synthetic */ Ref.ObjectRef<opb> $result;

        /* compiled from: LnSOperator.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ Size $baseResCacheSize;
            final /* synthetic */ opb $lnSDetectResult;
            final /* synthetic */ Size $originBitmapSize;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Size size, Size size2, opb opb) {
                super(0);
                this.$originBitmapSize = size;
                this.$baseResCacheSize = size2;
                this.$lnSDetectResult = opb;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[doContentLns] resultCallback originBitmapSize=" + this.$originBitmapSize + " baseResCacheSize=" + this.$baseResCacheSize + " lnSDetectResult=" + this.$lnSDetectResult;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Ref.ObjectRef<opb> objectRef) {
            super(3);
            this.$result = objectRef;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(opb opb, Size size, Size size2) {
            invoke(opb, size, size2);
            return Unit.INSTANCE;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.oplus.aiunit.vision.opb */
        /* JADX WARN: Multi-variable type inference failed */
        public final void invoke(opb opb, Size size, Size size2) {
            Intrinsics.checkNotNullParameter(size, "originBitmapSize");
            Intrinsics.checkNotNullParameter(size2, "baseResCacheSize");
            kg8.i("LnSOperator", new a(size, size2, opb), 2);
            this.$result.element = opb;
        }
    }

    /* compiled from: LnSOperator.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator", f = "LnSOperator.kt", i = {0}, l = {106}, m = "doRenderLns", n = {"result"}, s = {"L$0"})
    /* loaded from: classes8.dex */
    public static final class e extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ LnSOperator this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(LnSOperator lnSOperator, Continuation<? super e> continuation) {
            super(continuation);
            this.this$0 = lnSOperator;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            LnSOperator lnSOperator = this.this$0;
            Size size = LnSOperator.c;
            return lnSOperator.d(null, null, this);
        }
    }

    /* compiled from: LnSOperator.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function3<qlc, Size, Size, Pair<? extends opb, ? extends Size>> {
        final /* synthetic */ LnSOperator this$0;

        /* compiled from: LnSOperator.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ Size $baseRenderSize;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Size size) {
                super(0);
                this.$baseRenderSize = size;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[doRenderLns] lnSResultItems.isNullOrEmpty baseRenderSize=" + this.$baseRenderSize + " baseResCacheSize=" + this.$baseRenderSize;
            }
        }

        /* compiled from: LnSOperator.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ Size $baseRenderSize;
            final /* synthetic */ opb $detectResult;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(Size size, opb opb) {
                super(0);
                this.$baseRenderSize = size;
                this.$detectResult = opb;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[doRenderLns] lnSResultItems has value baseRenderSize=" + this.$baseRenderSize + " detectResult=" + this.$detectResult;
            }
        }

        /* compiled from: LnSOperator.kt */
        /* loaded from: classes8.dex */
        public static final class c extends Lambda implements Function0<String> {
            public static final c INSTANCE = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[doRenderLns] canOperateCacheResultToDisk is false";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(LnSOperator lnSOperator) {
            super(3);
            this.this$0 = lnSOperator;
        }

        public final Pair<opb, Size> invoke(qlc qlc, Size size, Size size2) {
            Intrinsics.checkNotNullParameter(qlc, "mediaItem");
            Intrinsics.checkNotNullParameter(size, "baseRenderSize");
            Intrinsics.checkNotNullParameter(size2, "<anonymous parameter 2>");
            LnSOperator lnSOperator = this.this$0;
            Size size3 = LnSOperator.c;
            lnSOperator.getClass();
            if (!vlc.x(qlc)) {
                ArrayList b2 = this.this$0.f14614a.b(qlc, size);
                if (t65.b(b2)) {
                    kg8.P("LnSOperator", null, new a(size), 2);
                    return new Pair<>(null, size);
                }
                opb a2 = this.this$0.b.a(LnSDetectStatus.DETECT_SUCCESS, size, b2);
                kg8.i("LnSOperator", new b(size, a2), 2);
                return new Pair<>(a2, size);
            }
            kg8.P("LnSOperator", null, c.INSTANCE, 2);
            return new Pair<>(null, LnSOperator.c);
        }
    }

    /* compiled from: LnSOperator.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function3<opb, Size, Size, Unit> {
        final /* synthetic */ Function4<Size, Size, Long, opb, Unit> $needShowResultCallback;
        final /* synthetic */ Ref.ObjectRef<opb> $result;
        final /* synthetic */ long $startLnsTime;

        /* compiled from: LnSOperator.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ Size $baseResCacheSize;
            final /* synthetic */ opb $lnSDetectResult;
            final /* synthetic */ Size $originBitmapSize;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Size size, Size size2, opb opb) {
                super(0);
                this.$originBitmapSize = size;
                this.$baseResCacheSize = size2;
                this.$lnSDetectResult = opb;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[doRenderLns] resultCallback originBitmapSize=" + this.$originBitmapSize + " baseResCacheSize=" + this.$baseResCacheSize + " lnSDetectResult=" + this.$lnSDetectResult;
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function4<? super android.util.Size, ? super android.util.Size, ? super java.lang.Long, ? super com.oplus.aiunit.vision.opb, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(Ref.ObjectRef<opb> objectRef, Function4<? super Size, ? super Size, ? super Long, ? super opb, Unit> function4, long j) {
            super(3);
            this.$result = objectRef;
            this.$needShowResultCallback = function4;
            this.$startLnsTime = j;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(opb opb, Size size, Size size2) {
            invoke(opb, size, size2);
            return Unit.INSTANCE;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: com.oplus.aiunit.vision.opb */
        /* JADX WARN: Multi-variable type inference failed */
        public final void invoke(opb opb, Size size, Size size2) {
            Intrinsics.checkNotNullParameter(size, "originBitmapSize");
            Intrinsics.checkNotNullParameter(size2, "baseResCacheSize");
            kg8.i("LnSOperator", new a(size, size2, opb), 2);
            if (opb != 0) {
                Function4<Size, Size, Long, opb, Unit> function4 = this.$needShowResultCallback;
                long j = this.$startLnsTime;
                if (function4 != null) {
                    function4.invoke(size, size2, Long.valueOf(j), opb);
                }
            }
            this.$result.element = opb;
        }
    }

    /* compiled from: LnSOperator.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator", f = "LnSOperator.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {264, 266}, m = "processCommonLns", n = {"this", "type", "lnSRenderResults", "resultCallback", "mediaItem", "originBitmapSize", "baseRenderSize", "baseResCacheSize", "bitmap", "this", "type", "resultCallback", "mediaItem", "originBitmapSize", "baseResCacheSize", "bitmap", "startDetectTime"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "J$0"})
    /* loaded from: classes8.dex */
    public static final class h extends ContinuationImpl {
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
        final /* synthetic */ LnSOperator this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(LnSOperator lnSOperator, Continuation<? super h> continuation) {
            super(continuation);
            this.this$0 = lnSOperator;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            LnSOperator lnSOperator = this.this$0;
            Size size = LnSOperator.c;
            return lnSOperator.f(null, null, null, null, null, this);
        }
    }

    /* compiled from: LnSOperator.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ Pair<opb, Size> $cacheResultPair;
        final /* synthetic */ LnSActuatorType $type;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(LnSActuatorType lnSActuatorType, Pair<opb, Size> pair) {
            super(0);
            this.$type = lnSActuatorType;
            this.$cacheResultPair = pair;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[processCommonLns] type=" + this.$type + " checkResultFromCache cacheResultPair=" + this.$cacheResultPair;
        }
    }

    /* compiled from: LnSOperator.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ long $startLnsTime;
        final /* synthetic */ LnSActuatorType $type;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(LnSActuatorType lnSActuatorType, long j, Bitmap bitmap) {
            super(0);
            this.$type = lnSActuatorType;
            this.$startLnsTime = j;
            this.$bitmap = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[processCommonLns] type=");
            sb.append(this.$type);
            sb.append(" extractFrame cost time = ");
            long j = this.$startLnsTime;
            kg8 kg8 = kg8.f6299a;
            edo.a(j, sb, " bitmap.width = ");
            mqa.a(this.$bitmap, sb, "  bitmap.height = ");
            sb.append(this.$bitmap.getHeight());
            return sb.toString();
        }
    }

    /* compiled from: LnSOperator.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ LnSActuatorType $type;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(LnSActuatorType lnSActuatorType) {
            super(0);
            this.$type = lnSActuatorType;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[processCommonLns] type=" + this.$type + " canResBeLnsDetected is false";
        }
    }

    /* compiled from: LnSOperator.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator$processCommonLns$3$3", f = "LnSOperator.kt", i = {}, l = {267}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class l extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super opb>, Object> {
        final /* synthetic */ Size $baseRenderSize;
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ List<prb> $lnSRenderResults;
        final /* synthetic */ qlc $mediaItem;
        final /* synthetic */ LnSActuatorType $type;
        int label;
        final /* synthetic */ LnSOperator this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(LnSOperator lnSOperator, Bitmap bitmap, LnSActuatorType lnSActuatorType, List<prb> list, qlc qlc, Size size, Continuation<? super l> continuation) {
            super(2, continuation);
            this.this$0 = lnSOperator;
            this.$bitmap = bitmap;
            this.$type = lnSActuatorType;
            this.$lnSRenderResults = list;
            this.$mediaItem = qlc;
            this.$baseRenderSize = size;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new l(this.this$0, this.$bitmap, this.$type, this.$lnSRenderResults, this.$mediaItem, this.$baseRenderSize, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ThumbImageType thumbImageType;
            List<prb> list;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                umb umb = this.this$0.b;
                npb.a aVar = new npb.a();
                Bitmap bitmap = this.$bitmap;
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                aVar.f7697a = bitmap;
                if (this.$type.isRender()) {
                    this.this$0.b.f10882a.getClass();
                    thumbImageType = ThumbImageType.STANDARD_DEFINITION;
                } else {
                    this.this$0.b.f10882a.getClass();
                    thumbImageType = ThumbImageType.HIGH_DEFINITION;
                }
                Intrinsics.checkNotNullParameter(thumbImageType, "thumbImageType");
                Intrinsics.checkNotNullParameter(thumbImageType, "<set-?>");
                aVar.b = thumbImageType;
                if (this.$type.isRender()) {
                    list = null;
                } else {
                    list = this.$lnSRenderResults;
                    if (list == null) {
                        list = this.this$0.f14614a.b(this.$mediaItem, this.$baseRenderSize);
                    }
                }
                aVar.c = list;
                npb npb = new npb(aVar);
                this.label = 1;
                obj = umb.f10882a.a(npb, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super opb> continuation) {
            return ((l) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: LnSOperator.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ opb $lnsResult;
        final /* synthetic */ long $startDetectTime;
        final /* synthetic */ LnSActuatorType $type;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(LnSActuatorType lnSActuatorType, long j, opb opb) {
            super(0);
            this.$type = lnSActuatorType;
            this.$startDetectTime = j;
            this.$lnsResult = opb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[processCommonLns] type=");
            sb.append(this.$type);
            sb.append(" detect cost time = ");
            long j = this.$startDetectTime;
            kg8 kg8 = kg8.f6299a;
            edo.a(j, sb, " lnsResult = ");
            sb.append(this.$lnsResult);
            return sb.toString();
        }
    }

    public LnSOperator(mpb mpb, umb umb) {
        Intrinsics.checkNotNullParameter(mpb, "lnSCacheManager");
        Intrinsics.checkNotNullParameter(umb, "liftAndShift");
        this.f14614a = mpb;
        this.b = umb;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator */
    /* JADX WARN: Multi-variable type inference failed */
    public static Object c(LnSOperator lnSOperator, LnSActuatorType lnSActuatorType, Function0 function0, List list, f.a aVar, Continuation continuation, int i2) {
        if ((i2 & 4) != 0) {
            list = null;
        }
        if ((i2 & 8) != 0) {
            aVar = null;
        }
        lnSOperator.getClass();
        kg8.i("LnSOperator", new a(lnSActuatorType, aVar, list), 2);
        if (lnSActuatorType == LnSActuatorType.RENDER) {
            return lnSOperator.d(function0, aVar, continuation);
        }
        return lnSOperator.b(function0, list, continuation);
    }

    public abstract boolean a(Bitmap bitmap, qlc qlc);

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0093  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(kotlin.jvm.functions.Function0<? extends kotlin.Pair<? extends com.oplus.aiunit.vision.qlc, com.oplus.aiunit.vision.isb>> r10, java.util.List<com.oplus.aiunit.vision.prb> r11, kotlin.coroutines.Continuation<? super com.oplus.aiunit.vision.opb> r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator.a
            if (r0 == 0) goto L_0x0013
            r0 = r12
            com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator$a r0 = (com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator.a) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator$a r0 = new com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator$a
            r0.<init>(r9, r12)
        L_0x0018:
            r7 = r0
            java.lang.Object r12 = r7.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 1
            if (r1 == 0) goto L_0x0037
            if (r1 != r2) goto L_0x002f
            java.lang.Object r9 = r7.L$0
            kotlin.jvm.internal.Ref$ObjectRef r9 = (kotlin.jvm.internal.Ref.ObjectRef) r9
            kotlin.ResultKt.throwOnFailure(r12)
            goto L_0x00af
        L_0x002f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x0037:
            kotlin.jvm.internal.Ref$ObjectRef r12 = com.oplus.aiunit.vision.ou8.b(r12)
            java.lang.Object r1 = r10.invoke()
            kotlin.Pair r1 = (kotlin.Pair) r1
            java.lang.Object r3 = r1.component1()
            com.oplus.aiunit.vision.qlc r3 = (com.oplus.aiunit.vision.qlc) r3
            java.lang.Object r1 = r1.component2()
            com.oplus.aiunit.vision.isb r1 = (com.oplus.aiunit.vision.isb) r1
            com.oplus.aiunit.vision.umb r1 = r9.b
            com.oplus.aiunit.vision.wmb r4 = r1.f10882a
            r4.getClass()
            com.oplus.gallery.foundation.liftandshift.common.ThumbImageType r4 = com.oplus.gallery.foundation.liftandshift.common.ThumbImageType.STANDARD_DEFINITION
            com.oplus.aiunit.vision.wmb r1 = r1.f10882a
            r1.getClass()
            com.oplus.gallery.foundation.liftandshift.common.ThumbImageType r5 = com.oplus.gallery.foundation.liftandshift.common.ThumbImageType.HIGH_DEFINITION
            java.lang.String r6 = "LnSOperator"
            r8 = 2
            if (r4 != r5) goto L_0x0068
            com.oplus.aiunit.vision.nrb r1 = com.oplus.aiunit.vision.nrb.INSTANCE
            com.oplus.aiunit.vision.kg8.i(r6, r1, r8)
            goto L_0x0085
        L_0x0068:
            android.util.Size r3 = com.oplus.aiunit.vision.vlc.e(r3)
            r1.getClass()
            android.util.Size r4 = r9.e(r4, r3)
            r1.getClass()
            android.util.Size r1 = r9.e(r5, r3)
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 == 0) goto L_0x0087
            com.oplus.aiunit.vision.orb r1 = com.oplus.aiunit.vision.orb.INSTANCE
            com.oplus.aiunit.vision.kg8.i(r6, r1, r8)
        L_0x0085:
            r1 = 0
            goto L_0x0088
        L_0x0087:
            r1 = r2
        L_0x0088:
            if (r1 != 0) goto L_0x0093
            com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator$b r9 = com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator.b.INSTANCE
            r10 = 0
            com.oplus.aiunit.vision.kg8.P(r6, r10, r9, r8)
            T r9 = r12.element
            return r9
        L_0x0093:
            com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator$LnSActuatorType r3 = com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator.LnSActuatorType.CONTENT
            com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator$c r4 = new com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator$c
            r4.<init>(r9)
            com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator$d r6 = new com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator$d
            r6.<init>(r12)
            r7.L$0 = r12
            r7.label = r2
            r1 = r9
            r2 = r3
            r3 = r10
            r5 = r11
            java.lang.Object r9 = r1.f(r2, r3, r4, r5, r6, r7)
            if (r9 != r0) goto L_0x00ae
            return r0
        L_0x00ae:
            r9 = r12
        L_0x00af:
            T r9 = r9.element
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator.b(kotlin.jvm.functions.Function0, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0036  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object d(kotlin.jvm.functions.Function0<? extends kotlin.Pair<? extends com.oplus.aiunit.vision.qlc, com.oplus.aiunit.vision.isb>> r11, kotlin.jvm.functions.Function4<? super android.util.Size, ? super android.util.Size, ? super java.lang.Long, ? super com.oplus.aiunit.vision.opb, kotlin.Unit> r12, kotlin.coroutines.Continuation<? super com.oplus.aiunit.vision.opb> r13) {
        /*
            r10 = this;
            boolean r0 = r13 instanceof com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator.e
            if (r0 == 0) goto L_0x0013
            r0 = r13
            com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator$e r0 = (com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator.e) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator$e r0 = new com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator$e
            r0.<init>(r10, r13)
        L_0x0018:
            r7 = r0
            java.lang.Object r13 = r7.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 1
            if (r1 == 0) goto L_0x0036
            if (r1 != r2) goto L_0x002e
            java.lang.Object r10 = r7.L$0
            kotlin.jvm.internal.Ref$ObjectRef r10 = (kotlin.jvm.internal.Ref.ObjectRef) r10
            kotlin.ResultKt.throwOnFailure(r13)
            goto L_0x0061
        L_0x002e:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L_0x0036:
            kotlin.ResultKt.throwOnFailure(r13)
            long r3 = java.lang.System.currentTimeMillis()
            kotlin.jvm.internal.Ref$ObjectRef r13 = new kotlin.jvm.internal.Ref$ObjectRef
            r13.<init>()
            com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator$LnSActuatorType r5 = com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator.LnSActuatorType.RENDER
            com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator$f r6 = new com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator$f
            r6.<init>(r10)
            r8 = 0
            com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator$g r9 = new com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator$g
            r9.<init>(r13, r12, r3)
            r7.L$0 = r13
            r7.label = r2
            r1 = r10
            r2 = r5
            r3 = r11
            r4 = r6
            r5 = r8
            r6 = r9
            java.lang.Object r10 = r1.f(r2, r3, r4, r5, r6, r7)
            if (r10 != r0) goto L_0x0060
            return r0
        L_0x0060:
            r10 = r13
        L_0x0061:
            T r10 = r10.element
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator.d(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function4, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public abstract Size e(ThumbImageType thumbImageType, Size size);

    /* JADX WARNING: Code restructure failed: missing block: B:98:0x0383, code lost:
        if (r3 != null) goto L_0x03a4;
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x00aa  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0303 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x0304  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0311  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x037a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object f(com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator.LnSActuatorType r37, kotlin.jvm.functions.Function0<? extends kotlin.Pair<? extends com.oplus.aiunit.vision.qlc, com.oplus.aiunit.vision.isb>> r38, kotlin.jvm.functions.Function3<? super com.oplus.aiunit.vision.qlc, ? super android.util.Size, ? super android.util.Size, kotlin.Pair<com.oplus.aiunit.vision.opb, android.util.Size>> r39, java.util.List<com.oplus.aiunit.vision.prb> r40, kotlin.jvm.functions.Function3<? super com.oplus.aiunit.vision.opb, ? super android.util.Size, ? super android.util.Size, kotlin.Unit> r41, kotlin.coroutines.Continuation<? super kotlin.Unit> r42) {
        /*
        // Method dump skipped, instructions count: 935
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator.f(com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator$LnSActuatorType, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function3, java.util.List, kotlin.jvm.functions.Function3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public abstract void g();
}
