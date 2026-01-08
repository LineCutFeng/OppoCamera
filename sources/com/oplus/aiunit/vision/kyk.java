package com.oplus.aiunit.vision;

import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.aiunit.vision.qlc;
import com.oplus.gallery.business_lib.model.config.PhotoEditorType;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.track.EditExceptionType;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: SlowMotionPipelineImpl.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.edit.vm.slowmotion.SlowMotionPipelineImpl$doAlgo$2", f = "SlowMotionPipelineImpl.kt", i = {0, 1}, l = {130, AIProtocol.PROTOCOL_VERSION_RECORD_SUMMARY}, m = "invokeSuspend", n = {"$this$launch", "lastTime"}, s = {"L$0", "J$0"})
@SourceDebugExtension({"SMAP\nSlowMotionPipelineImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlowMotionPipelineImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/vm/slowmotion/SlowMotionPipelineImpl$doAlgo$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,371:1\n1#2:372\n*E\n"})
/* loaded from: classes10.dex */
public final class kyk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    long J$0;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ gyk this$0;

    /* compiled from: SlowMotionPipelineImpl.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "doAlgo: request slow motion start.";
        }
    }

    /* compiled from: SlowMotionPipelineImpl.kt */
    @SourceDebugExtension({"SMAP\nSlowMotionPipelineImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlowMotionPipelineImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/vm/slowmotion/SlowMotionPipelineImpl$doAlgo$2$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,371:1\n1#2:372\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class b<T> implements FlowCollector {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gyk f6543a;

        public b(gyk gyk) {
            this.f6543a = gyk;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            qlc qlc;
            int i;
            Map<String, ?> map = (Map) obj;
            gyk gyk = this.f6543a;
            synchronized (gyk.e) {
                gyk.e.a(map);
                Unit unit = Unit.INSTANCE;
            }
            gyk gyk2 = this.f6543a;
            gyk2.getClass();
            String str = null;
            Job unused = BuildersKt__Builders_commonKt.launch$default(gyk2, tfj.i(Dispatchers.INSTANCE).getImmediate(), null, new oyk(gyk2, null), 2, null);
            gyk gyk3 = this.f6543a;
            ryk ryk = gyk3.e;
            if (!(ryk.f9697a == 0 || (qlc = gyk3.d) == null)) {
                int ordinal = EditExceptionType.PHOTO_EXCEPTION.ordinal();
                int i2 = ryk.f9697a;
                String str2 = ryk.b;
                if (str2 == null) {
                    str2 = "";
                }
                xpa xpa = gyk3.c;
                if (xpa != null) {
                    str = (String) han.b(xpa, "InputArgumentsVM/EditType");
                }
                Intrinsics.checkNotNullParameter(qlc, "mediaItem");
                Intrinsics.checkNotNullParameter(str2, "message");
                if (Intrinsics.areEqual(str, PhotoEditorType.OLIVE_SLOW_MOTION.getTag())) {
                    i = R$id.strategy_specific_olive_slow_motion;
                } else {
                    i = R$id.strategy_olive_slow_motion;
                }
                sh6.a(ordinal, i2, str2, i, qlc);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SlowMotionPipelineImpl.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ long $lastTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j) {
            super(0);
            this.$lastTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("doAlgo: request slow motion end. cost: ");
            long j = this.$lastTime;
            kg8 kg8 = kg8.f6299a;
            return i3c.a(j, sb, " ms");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kyk(gyk gyk, Continuation<? super kyk> continuation) {
        super(2, continuation);
        this.this$0 = gyk;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        kyk kyk = new kyk(this.this$0, continuation);
        kyk.L$0 = obj;
        return kyk;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j;
        Object obj2;
        int i;
        Long l;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            gyk gyk = this.this$0;
            this.L$0 = (CoroutineScope) this.L$0;
            this.label = 1;
            int i3 = gyk.i;
            gyk.getClass();
            obj2 = qi8.f9002a.h("SlowMotionPipelineImpl.buildRecord", new hyk(gyk, null), this);
            if (obj2 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i2 == 1) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            obj2 = obj;
        } else if (i2 == 2) {
            j = this.J$0;
            ResultKt.throwOnFailure(obj);
            kg8.c("SlowMotionPipelineImpl", 3, new c(j));
            return Unit.INSTANCE;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        pyk pyk = (pyk) obj2;
        if (pyk == null) {
            gyk gyk2 = this.this$0;
            synchronized (gyk2.e) {
                gyk2.e.a(ryk.h);
                Unit unit = Unit.INSTANCE;
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(gyk2, tfj.i(Dispatchers.INSTANCE).getImmediate(), null, new oyk(gyk2, null), 2, null);
            return Unit.INSTANCE;
        }
        long currentTimeMillis = System.currentTimeMillis();
        kg8.c("SlowMotionPipelineImpl", 3, a.INSTANCE);
        qlc qlc = this.this$0.d;
        if (qlc != null) {
            Intrinsics.checkNotNullParameter(qlc, "mediaItem");
            qlc.c v = qlc.v();
            if (v != null) {
                qlc.b bVar = (qlc.b) v;
                Integer c2 = bVar.c("4");
                if (c2 == null) {
                    c2 = 0;
                }
                int intValue = c2.intValue();
                Integer c3 = bVar.c(TrackHelper.VALUE_SOURCE_QQ_0);
                if (c3 == null) {
                    c3 = 0;
                }
                int intValue2 = c3.intValue();
                Float b2 = bVar.b(TrackHelper.VALUE_SOURCE_QQ_1);
                if (b2 != null) {
                    i = (int) b2.floatValue();
                } else {
                    i = 0;
                }
                String a2 = bVar.a(TrackHelper.VALUE_SOURCE_WHATSAPP);
                if (a2 == null) {
                    l = null;
                } else {
                    l = StringsKt.toLongOrNull(a2);
                }
                if (l == null) {
                    l = 0L;
                }
                long longValue = l.longValue();
                int h = vlc.h(qlc);
                if (h == 1) {
                    str = "sdr";
                } else if (h == 2) {
                    str = "hlg";
                } else if (h == 4) {
                    str = "dolbyVision";
                } else if (h == 8) {
                    str = "hdr10";
                } else if (h != 16) {
                    str = "";
                } else {
                    str = "hdr10plus";
                }
                ynm.c(kom.b, "2006025055", "2006025", null, false, new o3e(qlc, intValue, intValue2, i, longValue, str), 12);
            }
        }
        gyk gyk3 = this.this$0;
        gyk3.getClass();
        b bVar2 = new b(this.this$0);
        this.L$0 = null;
        this.J$0 = currentTimeMillis;
        this.label = 2;
        if (((Flow) qi8.b("SlowMotionPipelineImpl.request", new myk(gyk3, pyk))).collect(bVar2, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        j = currentTimeMillis;
        kg8.c("SlowMotionPipelineImpl", 3, new c(j));
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((kyk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
