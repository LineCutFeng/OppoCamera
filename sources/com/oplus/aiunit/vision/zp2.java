package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CShotPageManagementViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.cshot_page.viewmodel.pagemanagement.CShotPageManagementViewModel$notifyCameraMethodImp$1", f = "CShotPageManagementViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class zp2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ArrayList<Integer> $adjacentMediaIdList;
    final /* synthetic */ int $focusMediaId;
    final /* synthetic */ boolean $isBrowsingFinal;
    final /* synthetic */ long $time;
    int label;
    final /* synthetic */ wp2 this$0;

    /* compiled from: CShotPageManagementViewModel.kt */
    @SourceDebugExtension({"SMAP\nCShotPageManagementViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CShotPageManagementViewModel.kt\ncom/oplus/gallery/cshot_page/viewmodel/pagemanagement/CShotPageManagementViewModel$notifyCameraMethodImp$1$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,284:1\n29#2:285\n81#3:286\n*S KotlinDebug\n*F\n+ 1 CShotPageManagementViewModel.kt\ncom/oplus/gallery/cshot_page/viewmodel/pagemanagement/CShotPageManagementViewModel$notifyCameraMethodImp$1$1\n*L\n266#1:285\n266#1:286\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ ArrayList<Integer> $adjacentMediaIdList;
        final /* synthetic */ int $focusMediaId;
        final /* synthetic */ boolean $isBrowsingFinal;
        final /* synthetic */ long $time;
        final /* synthetic */ wp2 this$0;

        /* compiled from: CShotPageManagementViewModel.kt */
        /* renamed from: com.oplus.aiunit.vision.zp2$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0611a extends Lambda implements Function0<String> {
            final /* synthetic */ ArrayList<Integer> $adjacentMediaIdList;
            final /* synthetic */ int $focusMediaId;
            final /* synthetic */ boolean $isBrowsingFinal;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0611a(int i, boolean z, ArrayList<Integer> arrayList) {
                super(0);
                this.$focusMediaId = i;
                this.$isBrowsingFinal = z;
                this.$adjacentMediaIdList = arrayList;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "<notifyBrowsingMedia> notify browsing media, focusMediaId: " + this.$focusMediaId + ", isBrowsingFinal: " + this.$isBrowsingFinal + ", adjacent: " + CollectionsKt.getOrNull(this.$adjacentMediaIdList, 0) + " & " + CollectionsKt.getOrNull(this.$adjacentMediaIdList, 1) + ", isBrowsing: true";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(wp2 wp2, int i, boolean z, ArrayList<Integer> arrayList, long j) {
            super(0);
            this.this$0 = wp2;
            this.$focusMediaId = i;
            this.$isBrowsingFinal = z;
            this.$adjacentMediaIdList = arrayList;
            this.$time = j;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v5, types: [com.oplus.gallery.framework.app.GalleryApplication] */
        /* JADX WARN: Type inference failed for: r0v10 */
        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.x("CShotPageManagementViewModel", 3, new C0611a(this.$focusMediaId, this.$isBrowsingFinal, this.$adjacentMediaIdList));
            Context applicationContext = this.this$0.c.getContext().getApplicationContext();
            Throwable th = null;
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : th;
            aca aca = (aca) (galleryApplication != 0 ? galleryApplication.a(aca.class) : th);
            if (aca != null) {
                try {
                    aca.J0().o7(this.this$0.c.getContext(), this.$focusMediaId, this.$isBrowsingFinal, this.$adjacentMediaIdList, true, this.$time);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } finally {
                        AutoCloseableKt.closeFinally(aca, th2);
                    }
                }
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zp2(wp2 wp2, int i, boolean z, ArrayList<Integer> arrayList, long j, Continuation<? super zp2> continuation) {
        super(2, continuation);
        this.this$0 = wp2;
        this.$focusMediaId = i;
        this.$isBrowsingFinal = z;
        this.$adjacentMediaIdList = arrayList;
        this.$time = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new zp2(this.this$0, this.$focusMediaId, this.$isBrowsingFinal, this.$adjacentMediaIdList, this.$time, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            qi8.b("CShotPageManagementViewModel.notifyBrowsingMedia", new a(this.this$0, this.$focusMediaId, this.$isBrowsingFinal, this.$adjacentMediaIdList, this.$time));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((zp2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
