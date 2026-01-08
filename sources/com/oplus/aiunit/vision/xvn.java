package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: WatermarkMasterVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterVM$sendStyleDataToCameraIfNeed$1$1", f = "WatermarkMasterVM.kt", i = {0}, l = {3549, 3549}, m = "invokeSuspend", n = {"videoPair"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class xvn extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ hqa $loader;
    final /* synthetic */ boolean $needMergeUserConfig;
    final /* synthetic */ String $photoStyleId;
    final /* synthetic */ String $videoStyleId;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ g this$0;

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[sendStyleDataToCameraIfNeed] AppScope.launch";
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterVM$sendStyleDataToCameraIfNeed$1$1$photoPair$1", f = "WatermarkMasterVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nWatermarkMasterVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkMasterVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/WatermarkMasterVM$sendStyleDataToCameraIfNeed$1$1$photoPair$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3718:1\n1#2:3719\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends ArrayList<Uri>, ? extends ArrayList<String>>>, Object> {
        final /* synthetic */ hqa $loader;
        final /* synthetic */ boolean $needMergeUserConfig;
        final /* synthetic */ String $photoStyleId;
        int label;
        final /* synthetic */ g this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, g gVar, hqa hqa, boolean z, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$photoStyleId = str;
            this.this$0 = gVar;
            this.$loader = hqa;
            this.$needMergeUserConfig = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$photoStyleId, this.this$0, this.$loader, this.$needMergeUserConfig, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            zon t;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                String str = this.$photoStyleId;
                if (str == null || (t = g.t(this.this$0, str, this.$loader, this.$needMergeUserConfig)) == null) {
                    return null;
                }
                return t.d();
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends ArrayList<Uri>, ? extends ArrayList<String>>> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterVM$sendStyleDataToCameraIfNeed$1$1$videoPair$1", f = "WatermarkMasterVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nWatermarkMasterVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkMasterVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/WatermarkMasterVM$sendStyleDataToCameraIfNeed$1$1$videoPair$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3718:1\n1#2:3719\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends ArrayList<Uri>, ? extends ArrayList<String>>>, Object> {
        final /* synthetic */ hqa $loader;
        final /* synthetic */ boolean $needMergeUserConfig;
        final /* synthetic */ String $videoStyleId;
        int label;
        final /* synthetic */ g this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, g gVar, hqa hqa, boolean z, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$videoStyleId = str;
            this.this$0 = gVar;
            this.$loader = hqa;
            this.$needMergeUserConfig = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.$videoStyleId, this.this$0, this.$loader, this.$needMergeUserConfig, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            zon t;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                String str = this.$videoStyleId;
                if (str == null || (t = g.t(this.this$0, str, this.$loader, this.$needMergeUserConfig)) == null) {
                    return null;
                }
                return t.d();
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends ArrayList<Uri>, ? extends ArrayList<String>>> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xvn(g gVar, String str, String str2, hqa hqa, boolean z, Continuation<? super xvn> continuation) {
        super(2, continuation);
        this.this$0 = gVar;
        this.$photoStyleId = str;
        this.$videoStyleId = str2;
        this.$loader = hqa;
        this.$needMergeUserConfig = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        xvn xvn = new xvn(this.this$0, this.$photoStyleId, this.$videoStyleId, this.$loader, this.$needMergeUserConfig, continuation);
        xvn.L$0 = obj;
        return xvn;
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x00c7  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0156  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0159  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x01c3  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x01e2  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x01f6  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
        // Method dump skipped, instructions count: 529
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xvn.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((xvn) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
