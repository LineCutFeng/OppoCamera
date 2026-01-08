package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.meowai.client.AIGraffitiClient;
import com.oplus.aiunit.meowai.result.AIGraffitiResult;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiSection;
import com.oplus.tbluniformeditor.plugins.aigraffiti.Constant;
import java.util.List;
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
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.json.JSONObject;

/* compiled from: AIGraffitiSection.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiSection$checkAdmit$1", f = "AIGraffitiSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nAIGraffitiSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIGraffitiSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/aigraffiti/AIGraffitiSection$checkAdmit$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,1463:1\n1#2:1464\n29#3:1465\n81#4:1466\n*S KotlinDebug\n*F\n+ 1 AIGraffitiSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/aigraffiti/AIGraffitiSection$checkAdmit$1\n*L\n372#1:1465\n372#1:1466\n*E\n"})
/* loaded from: classes10.dex */
public final class sc extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ AIGraffitiSection this$0;

    /* compiled from: AIGraffitiSection.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ AIGraffitiResult $queryResult;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(AIGraffitiResult aIGraffitiResult) {
            super(0);
            this.$queryResult = aIGraffitiResult;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "queryResult:=" + this.$queryResult;
        }
    }

    /* compiled from: AIGraffitiSection.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ AIGraffitiSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(AIGraffitiSection aIGraffitiSection) {
            super(0);
            this.this$0 = aIGraffitiSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "queryResult:=" + this.this$0.X + ", use=" + this.this$0.Y + ", total=" + this.this$0.Z;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sc(AIGraffitiSection aIGraffitiSection, Continuation<? super sc> continuation) {
        super(2, continuation);
        this.this$0 = aIGraffitiSection;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new sc(this.this$0, continuation);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable, kotlin.coroutines.Continuation] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AIGraffitiClient aIGraffitiClient;
        AIGraffitiResult aIGraffitiResult;
        int i;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AIGraffitiSection aIGraffitiSection = this.this$0;
            doj doj = AIGraffitiSection.e0;
            Context context = aIGraffitiSection.h;
            th = 0;
            if (context != null) {
                aIGraffitiClient = new AIGraffitiClient(context);
            } else {
                aIGraffitiClient = th;
            }
            aIGraffitiSection.P = aIGraffitiClient;
            AIGraffitiClient aIGraffitiClient2 = this.this$0.P;
            if (aIGraffitiClient2 != null) {
                aIGraffitiResult = aIGraffitiClient2.queryInfo();
            } else {
                aIGraffitiResult = th;
            }
            kg8.c("AIGraffitiSection", 3, new a(aIGraffitiResult));
            if (aIGraffitiResult != null) {
                JSONObject jSONObject = new JSONObject(aIGraffitiResult.getJsonStr());
                AIGraffitiSection aIGraffitiSection2 = this.this$0;
                int optInt = jSONObject.optInt("code");
                if (jSONObject.optInt("specificCode") == 404) {
                    AIGraffitiSection.y0(aIGraffitiSection2);
                }
                if (optInt == 0) {
                    String optString = jSONObject.optString(Constant.PHOTO_USED);
                    Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
                    aIGraffitiSection2.X = optString;
                    Context context2 = aIGraffitiSection2.h;
                    if (context2 != null) {
                        Context applicationContext = context2.getApplicationContext();
                        if (applicationContext instanceof GalleryApplication) {
                            galleryApplication = (GalleryApplication) applicationContext;
                        } else {
                            galleryApplication = th;
                        }
                        if (galleryApplication != null) {
                            autoCloseable = galleryApplication.a(yla.class);
                        } else {
                            autoCloseable = th;
                        }
                        yla yla = (yla) autoCloseable;
                        if (yla != null) {
                            try {
                                yla.A4(aIGraffitiSection2.X);
                                Unit unit = Unit.INSTANCE;
                            } finally {
                                try {
                                    throw th;
                                } finally {
                                }
                            }
                        }
                    }
                }
                List list = StringsKt__StringsKt.split$default(this.this$0.X, new String[]{","}, false, 0, 6, (Object) null);
                AIGraffitiSection aIGraffitiSection3 = this.this$0;
                int i2 = 0;
                if (list.size() == 2) {
                    i2 = Integer.parseInt((String) list.get(0));
                }
                aIGraffitiSection3.Y = i2;
                AIGraffitiSection aIGraffitiSection4 = this.this$0;
                if (list.size() == 2) {
                    i = Integer.parseInt((String) list.get(1));
                } else {
                    i = 10;
                }
                aIGraffitiSection4.Z = i;
                AIGraffitiSection aIGraffitiSection5 = this.this$0;
                aIGraffitiSection5.getClass();
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getMain(), null, new rd(aIGraffitiSection5, th), 2, null);
                kg8.c("AIGraffitiSection", 3, new b(this.this$0));
                AIGraffitiSection aIGraffitiSection6 = this.this$0;
                if (aIGraffitiSection6.Y >= aIGraffitiSection6.Z) {
                    aIGraffitiSection6.I0();
                }
            } else {
                AIGraffitiSection.y0(this.this$0);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((sc) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
