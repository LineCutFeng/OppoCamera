package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.aca;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.ArrayList;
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
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CShotMenuActionExportCShotRule.kt */
@DebugMetadata(c = "com.oplus.gallery.cshot_page.viewmodel.menucontrol.menuactionrules.CShotMenuActionExportCShotRule$notifyCameraIfNeed$2", f = "CShotMenuActionExportCShotRule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nCShotMenuActionExportCShotRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CShotMenuActionExportCShotRule.kt\ncom/oplus/gallery/cshot_page/viewmodel/menucontrol/menuactionrules/CShotMenuActionExportCShotRule$notifyCameraIfNeed$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,280:1\n29#2:281\n81#3:282\n*S KotlinDebug\n*F\n+ 1 CShotMenuActionExportCShotRule.kt\ncom/oplus/gallery/cshot_page/viewmodel/menucontrol/menuactionrules/CShotMenuActionExportCShotRule$notifyCameraIfNeed$2\n*L\n212#1:281\n212#1:282\n*E\n"})
/* loaded from: classes8.dex */
public final class bp2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ArrayList<Integer> $quickMediaIdList;
    final /* synthetic */ long $time;
    int label;
    final /* synthetic */ xo2 this$0;

    /* compiled from: CShotMenuActionExportCShotRule.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ ArrayList<Integer> $quickMediaIdList;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ArrayList<Integer> arrayList) {
            super(0);
            this.$quickMediaIdList = arrayList;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("<notifyCameraIfNeed> focusMediaId=");
            x63.a(this.$quickMediaIdList.get(0), sb, " quickMediaIdList=");
            sb.append(this.$quickMediaIdList);
            return sb.toString();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bp2(xo2 xo2, ArrayList<Integer> arrayList, long j, Continuation<? super bp2> continuation) {
        super(2, continuation);
        this.this$0 = xo2;
        this.$quickMediaIdList = arrayList;
        this.$time = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new bp2(this.this$0, this.$quickMediaIdList, this.$time, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v6, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r11v11 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GalleryApplication galleryApplication;
        Object obj2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Context applicationContext = this.this$0.c.getContext().getApplicationContext();
            Throwable th = null;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != 0) {
                obj2 = galleryApplication.a(aca.class);
            } else {
                obj2 = th;
            }
            aca aca = (aca) obj2;
            if (aca != null) {
                xo2 xo2 = this.this$0;
                ArrayList<Integer> arrayList = this.$quickMediaIdList;
                long j = this.$time;
                try {
                    kg8.x("CShotMenuActionExportCShotRule", 3, new a(arrayList));
                    aca.a J0 = aca.J0();
                    Context context = xo2.c.getContext();
                    Integer num = arrayList.get(0);
                    Intrinsics.checkNotNullExpressionValue(num, "get(...)");
                    J0.o7(context, num.intValue(), false, arrayList, true, j);
                    Unit unit = Unit.INSTANCE;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((bp2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
