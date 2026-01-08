package com.oplus.aiunit.vision;

import android.util.Size;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.videoeditor.utils.VideoResolutionType;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SlowMotionPipelineImpl.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.edit.vm.slowmotion.SlowMotionPipelineImpl$buildRecord$2", f = "SlowMotionPipelineImpl.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {237}, m = "invokeSuspend", n = {"olivePhotoDataSource", BusinessConstants.AI_RECALL_RESOURCE_FILE, "size", "originResolutionType", "isSuccess", "currentResolutionType", "lastTime"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0"})
@SourceDebugExtension({"SMAP\nSlowMotionPipelineImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlowMotionPipelineImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/vm/slowmotion/SlowMotionPipelineImpl$buildRecord$2\n+ 2 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,371:1\n46#2,3:372\n46#2,3:375\n46#2,3:378\n46#2,3:382\n1#3:381\n*S KotlinDebug\n*F\n+ 1 SlowMotionPipelineImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/vm/slowmotion/SlowMotionPipelineImpl$buildRecord$2\n*L\n216#1:372,3\n221#1:375,3\n222#1:378,3\n235#1:382,3\n*E\n"})
/* loaded from: classes10.dex */
public final class hyk extends SuspendLambda implements Function1<Continuation<? super pyk>, Object> {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    final /* synthetic */ gyk this$0;

    /* compiled from: SlowMotionPipelineImpl.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ VideoResolutionType $originResolutionType;
        final /* synthetic */ Size $size;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Size size, VideoResolutionType videoResolutionType) {
            super(0);
            this.$size = size;
            this.$originResolutionType = videoResolutionType;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "buildRecord: size:" + this.$size + ", resolutionType:" + this.$originResolutionType;
        }
    }

    /* compiled from: SlowMotionPipelineImpl.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ long $lastTime;
        final /* synthetic */ VideoResolutionType $originResolutionType;
        final /* synthetic */ Size $size;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j, Size size, VideoResolutionType videoResolutionType) {
            super(0);
            this.$lastTime = j;
            this.$size = size;
            this.$originResolutionType = videoResolutionType;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("buildRecord: call export edit video cost:");
            long j = this.$lastTime;
            kg8 kg8 = kg8.f6299a;
            edo.a(j, sb, ". size:");
            sb.append(this.$size);
            sb.append(", resolutionType:");
            sb.append(this.$originResolutionType);
            return sb.toString();
        }
    }

    /* compiled from: SlowMotionPipelineImpl.kt */
    @SourceDebugExtension({"SMAP\nSlowMotionPipelineImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlowMotionPipelineImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/vm/slowmotion/SlowMotionPipelineImpl$buildRecord$2$5\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,371:1\n1#2:372\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ File $file;
        final /* synthetic */ Ref.BooleanRef $isSuccess;
        final /* synthetic */ opd $olivePhotoDataSource;

        /* compiled from: SlowMotionPipelineImpl.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "buildRecord: call export olive video";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Ref.BooleanRef booleanRef, File file, opd opd) {
            super(0);
            this.$isSuccess = booleanRef;
            this.$file = file;
            this.$olivePhotoDataSource = opd;
        }

        /* JADX INFO: finally extract failed */
        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.c("SlowMotionPipelineImpl", 3, a.INSTANCE);
            Ref.BooleanRef booleanRef = this.$isSuccess;
            FileOutputStream fileOutputStream = new FileOutputStream(this.$file);
            opd opd = this.$olivePhotoDataSource;
            try {
                wod wod = opd.b;
                if (wod == null) {
                    wod = opd.e;
                }
                boolean j = wod.j(fileOutputStream);
                CloseableKt.closeFinally(fileOutputStream, null);
                booleanRef.element = j;
            } finally {
                try {
                    throw th;
                } catch (Throwable th) {
                }
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hyk(gyk gyk, Continuation<? super hyk> continuation) {
        super(1, continuation);
        this.this$0 = gyk;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new hyk(this.this$0, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:65:0x01e3  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0204  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0212  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x0274  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
        // Method dump skipped, instructions count: 630
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hyk.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(Continuation<? super pyk> continuation) {
        return ((hyk) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
