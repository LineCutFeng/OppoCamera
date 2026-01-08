package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.abilities.selection.ISelectionAbility;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CShotSelectionManager.kt */
@DebugMetadata(c = "com.oplus.gallery.cshot_page.viewmodel.pagemanagement.CShotSelectionManager$createSelectionData$1", f = "CShotSelectionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nCShotSelectionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CShotSelectionManager.kt\ncom/oplus/gallery/cshot_page/viewmodel/pagemanagement/CShotSelectionManager$createSelectionData$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,224:1\n29#2:225\n81#3:226\n*S KotlinDebug\n*F\n+ 1 CShotSelectionManager.kt\ncom/oplus/gallery/cshot_page/viewmodel/pagemanagement/CShotSelectionManager$createSelectionData$1\n*L\n189#1:225\n189#1:226\n*E\n"})
/* loaded from: classes8.dex */
public final class kr2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $selectionDataId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ mr2 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kr2(mr2 mr2, int i, Continuation<? super kr2> continuation) {
        super(2, continuation);
        this.this$0 = mr2;
        this.$selectionDataId = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        kr2 kr2 = new kr2(this.this$0, this.$selectionDataId, continuation);
        kr2.L$0 = obj;
        return kr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v9, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r4v14 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GalleryApplication galleryApplication;
        Object obj2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            qi8.d("CShotSelectionManager.createSelectionData");
            Context applicationContext = this.this$0.f7293a.u.getApplicationContext();
            Throwable th = null;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != 0) {
                obj2 = galleryApplication.a(ISelectionAbility.class);
            } else {
                obj2 = th;
            }
            ISelectionAbility iSelectionAbility = (ISelectionAbility) obj2;
            if (iSelectionAbility != null) {
                mr2 mr2 = this.this$0;
                try {
                    psj z5 = iSelectionAbility.z5(this.$selectionDataId);
                    if (z5 == null) {
                        z5 = iSelectionAbility.w0(ISelectionAbility.DataSourceType.TYPE_LOCAL_ALBUM);
                    }
                    if (!Intrinsics.areEqual(mr2.g, z5)) {
                        qla<fue> qla = mr2.g;
                        if (qla != null) {
                            qla.d(mr2);
                        }
                        mr2.g = z5;
                        if (z5 != null) {
                            z5.h(mr2);
                        }
                        mr2.c();
                    }
                    Unit unit = Unit.INSTANCE;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            qi8.g();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((kr2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
