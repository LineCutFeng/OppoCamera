package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.md8;
import com.oplus.aiunit.vision.rhe;
import com.oplus.aiunit.vision.y11;
import com.oplus.gallery.business_lib.http.cloudparameter.base.GroupResponseBean;
import com.oplus.gallery.framework.abilities.download.IDownloadAbility;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.HashMap;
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

/* compiled from: FunctionVariableRequestHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.basebiz.helper.variablerequest.FunctionVariableRequestHelper$request$1", f = "FunctionVariableRequestHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nFunctionVariableRequestHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FunctionVariableRequestHelper.kt\ncom/oplus/gallery/basebiz/helper/variablerequest/FunctionVariableRequestHelper$request$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,175:1\n29#2:176\n81#3:177\n1#4:178\n*S KotlinDebug\n*F\n+ 1 FunctionVariableRequestHelper.kt\ncom/oplus/gallery/basebiz/helper/variablerequest/FunctionVariableRequestHelper$request$1\n*L\n64#1:176\n64#1:177\n*E\n"})
/* loaded from: classes8.dex */
public final class pd8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $groupName;
    final /* synthetic */ md8.a $listener;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ md8 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pd8(String str, Context context, md8 md8, md8.a aVar, Continuation<? super pd8> continuation) {
        super(2, continuation);
        this.$groupName = str;
        this.$context = context;
        this.this$0 = md8;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        pd8 pd8 = new pd8(this.$groupName, this.$context, this.this$0, null, continuation);
        pd8.L$0 = obj;
        return pd8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v7, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r14v13 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GalleryApplication galleryApplication;
        Object obj2;
        boolean z;
        boolean z2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Throwable th = null;
            zr2.e(new StringBuilder("request, group="), this.$groupName, "FunctionVariableRequestHelper", th);
            Context applicationContext = this.$context.getApplicationContext();
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != 0) {
                obj2 = galleryApplication.a(IDownloadAbility.class);
            } else {
                obj2 = th;
            }
            IDownloadAbility iDownloadAbility = (IDownloadAbility) obj2;
            if (iDownloadAbility != null) {
                md8 md8 = this.this$0;
                Context context = this.$context;
                String str = this.$groupName;
                try {
                    boolean z3 = rhe.f9484a;
                    rhe.a.f9485a.getClass();
                    String b = rhe.b();
                    Intrinsics.checkNotNullExpressionValue(b, "getServerDataPubKey(...)");
                    x51 a2 = y51.a(b);
                    if (a2 == null) {
                        kg8.e("FunctionVariableRequestHelper", "request, appsSecurityData is null return", th);
                    } else {
                        HashMap hashMap = new HashMap();
                        String h = ydb.h(md8.f7141a.b());
                        if (bi8.H()) {
                            kg8.e("FunctionVariableRequestHelper", "request, source=" + h, th);
                        }
                        Intrinsics.checkNotNull(h);
                        String c = v51.c(h, "AES/CTR/NoPadding", a2.f11972a);
                        if (c != null) {
                            hashMap.put("data", c);
                        }
                        sdb sdb = new sdb(hashMap);
                        if (bq4.d("is_region_cn", false, true) || !y11.i.a()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        ghd ghd = new ghd();
                        if (z) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        iDownloadAbility.Y(context, new od8(str), new ld8(context, ghd, a2, z2, sdb, GroupResponseBean.SP_KEY_PRE + str));
                    }
                    Unit unit = Unit.INSTANCE;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            } else {
                kg8.e("FunctionVariableRequestHelper", "request, group=" + this.$groupName + ", no downloadAbility return", th);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((pd8) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
