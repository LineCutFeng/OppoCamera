package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.template.editor.data.ItemStatus;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.framework.abilities.download.ProcessResultCode;
import com.oplus.gallery.framework.abilities.watermark.conifg.RestrictWatermarkResourceType;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: WatermarkMasterVM.kt */
@SourceDebugExtension({"SMAP\nWatermarkMasterVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkMasterVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/WatermarkMasterVM$newMateriaDownloadListener$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,3718:1\n1855#2,2:3719\n*S KotlinDebug\n*F\n+ 1 WatermarkMasterVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/WatermarkMasterVM$newMateriaDownloadListener$1\n*L\n1223#1:3719,2\n*E\n"})
/* loaded from: classes10.dex */
public final class gvn extends zbc {
    public final /* synthetic */ g d;
    public final /* synthetic */ Map<String, ArrayList<String>> e;
    public final /* synthetic */ boolean f;

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Pair<? extends f3j, ? extends String>, Boolean> {
        final /* synthetic */ f3j $entity;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(f3j f3j) {
            super(1);
            this.$entity = f3j;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(Pair<? extends f3j, ? extends String> pair) {
            return invoke((Pair<f3j, String>) pair);
        }

        public final Boolean invoke(Pair<f3j, String> pair) {
            Intrinsics.checkNotNullParameter(pair, "it");
            boolean z = true;
            if ((!(!StringsKt.isBlank(this.$entity.e)) || !Intrinsics.areEqual(pair.getFirst().e, this.$entity.e)) && !Intrinsics.areEqual(pair.getFirst().f3952a, this.$entity.f3952a) && !Intrinsics.areEqual(pair.getFirst().d, this.$entity.d)) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterVM$newMateriaDownloadListener$1$onFailure$2", f = "WatermarkMasterVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ c5i $result;
        int label;
        final /* synthetic */ g this$0;

        /* compiled from: WatermarkMasterVM.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f4810a;

            static {
                int[] iArr = new int[ProcessResultCode.values().length];
                try {
                    iArr[ProcessResultCode.FAIL_DOWNLOAD_WIFI_ONLY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ProcessResultCode.FAIL_DOWNLOAD_RESULT_ERROR.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f4810a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(c5i c5i, g gVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$result = c5i;
            this.this$0 = gVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$result, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                int i2 = a.f4810a[this.$result.f2652a.ordinal()];
                if (i2 == 1 || i2 == 2) {
                    i = R$string.picture_editor_toast_download_fail_and_check_network;
                } else {
                    i = R$string.picture_editor_toast_download_fail;
                }
                g gVar = this.this$0;
                int i3 = g.v0;
                xpa xpa = gVar.c;
                if (xpa != null) {
                    han.e(xpa, "NotificationVM/NotificationAction", new NotificationAction.ToastAction(Boxing.boxInt(i), null, null, 6));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gvn(g gVar, String str, List list, Map map, boolean z) {
        super(str, list);
        this.d = gVar;
        this.e = map;
        this.f = z;
    }

    @Override // com.oplus.aiunit.vision.zbc
    public final void b(c5i c5i) {
        Intrinsics.checkNotNullParameter(c5i, "result");
        StringBuilder sb = new StringBuilder("[newMateriaDownloadListener][onFailure] styleId: ");
        String str = this.f12920a;
        sb.append(str);
        sb.append(", result: ");
        sb.append(c5i);
        kg8.l("WatermarkMasterVM", 3, sb.toString(), null);
        ItemStatus itemStatus = ItemStatus.READY_LOAD;
        g gVar = this.d;
        gVar.F0(str, itemStatus);
        g.A0(this.d, this.f12920a, this.e, itemStatus, null, 8);
        for (f3j f3j : this.b) {
            if (f3j.c == RestrictWatermarkResourceType.FONT.getValue()) {
                CollectionsKt.removeAll((List) gVar.U, (Function1) new a(f3j));
            }
        }
        if (!(this.f || gVar.e)) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(gVar, tfj.i(Dispatchers.INSTANCE), null, new b(c5i, gVar, null), 2, null);
        }
    }

    @Override // com.oplus.aiunit.vision.zbc
    public final void d(int i) {
        boolean H = bi8.H();
        String str = this.f12920a;
        if (H) {
            kg8.b("WatermarkMasterVM", 3, "[onProgress] styleId: " + str + ", progress: " + i);
        }
        g gVar = this.d;
        gVar.getClass();
        Job unused = BuildersKt__Builders_commonKt.launch$default(gVar, tfj.i(Dispatchers.INSTANCE), null, new bwn(gVar, str, i, null), 2, null);
        g.A0(this.d, this.f12920a, this.e, null, Integer.valueOf(i), 4);
    }

    @Override // com.oplus.aiunit.vision.zbc
    public final void e() {
        StringBuilder sb = new StringBuilder("[onSuccess] styleId: ");
        String str = this.f12920a;
        t58.c(sb, str, "WatermarkMasterVM", 3);
        ItemStatus itemStatus = ItemStatus.DEFAULT;
        this.d.F0(str, itemStatus);
        g.A0(this.d, this.f12920a, this.e, itemStatus, null, 8);
    }

    public final void f() {
        StringBuilder sb = new StringBuilder("[newMateriaDownloadListener][onStart] styleId: ");
        String str = this.f12920a;
        t58.c(sb, str, "WatermarkMasterVM", 3);
        ItemStatus itemStatus = ItemStatus.LOADING;
        this.d.F0(str, itemStatus);
        g.A0(this.d, this.f12920a, this.e, itemStatus, null, 8);
    }
}
