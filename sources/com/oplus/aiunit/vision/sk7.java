package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.impl.ExportImpl;
import com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.timeline.PlayType;
import java.util.Hashtable;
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
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ExportVideoToInternalDirTask.kt */
@SourceDebugExtension({"SMAP\nExportVideoToInternalDirTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExportVideoToInternalDirTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/olive/ExportVideoToInternalDirTask\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,223:1\n1#2:224\n1747#3,3:225\n29#4:228\n*S KotlinDebug\n*F\n+ 1 ExportVideoToInternalDirTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/olive/ExportVideoToInternalDirTask\n*L\n126#1:225,3\n138#1:228\n*E\n"})
/* loaded from: classes10.dex */
public final class sk7 extends jv1 {
    public static final long c = DurationKt.toDuration(30L, DurationUnit.SECONDS);
    public final String b = "ExportVideoToExternalDirTask";

    /* compiled from: ExportVideoToInternalDirTask.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $targetFilePath;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(0);
            this.$targetFilePath = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "run, targetFilePath=" + que.b.a(this.$targetFilePath) + '}';
        }
    }

    /* compiled from: ExportVideoToInternalDirTask.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.output.task.olive.ExportVideoToInternalDirTask$doRun$isSuccess$1", f = "ExportVideoToInternalDirTask.kt", i = {}, l = {96}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Hashtable<String, Object> $config;
        final /* synthetic */ boolean $slowMotionEnable;
        final /* synthetic */ String $targetFilePath;
        final /* synthetic */ mpa $videoEngine;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(mpa mpa, String str, Hashtable<String, Object> hashtable, boolean z, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$videoEngine = mpa;
            this.$targetFilePath = str;
            this.$config = hashtable;
            this.$slowMotionEnable = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$videoEngine, this.$targetFilePath, this.$config, this.$slowMotionEnable, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PlayType playType;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ExportImpl c = this.$videoEngine.c();
                if (c == null) {
                    return null;
                }
                String str = this.$targetFilePath;
                Hashtable<String, ?> hashtable = this.$config;
                if (this.$slowMotionEnable) {
                    playType = PlayType.SLOW;
                } else {
                    playType = PlayType.SOURCE;
                }
                long j = sk7.c;
                this.label = 1;
                obj = c.c(str, hashtable, playType, j, null, new qj7(0), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return (Boolean) obj;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        Duration.Companion companion = Duration.Companion;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sk7(laj laj) {
        super(laj);
        Intrinsics.checkNotNullParameter(laj, "saveData");
    }

    /* JADX WARN: Type inference failed for: r0v34, types: [T, java.lang.String] */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x02e1  */
    /* JADX WARNING: Removed duplicated region for block: B:136:0x0306  */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x030b  */
    /* JADX WARNING: Removed duplicated region for block: B:139:0x030e  */
    /* JADX WARNING: Removed duplicated region for block: B:141:0x0323  */
    @Override // com.oplus.aiunit.vision.jv1
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a() {
        /*
        // Method dump skipped, instructions count: 813
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.sk7.a():void");
    }

    @Override // com.oplus.aiunit.vision.tka
    public final String getName() {
        return this.b;
    }
}
