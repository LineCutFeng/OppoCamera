package com.oplus.aiunit.vision;

import android.app.Application;
import com.oplus.aiunit.vision.sz;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.bean.AiCompositionErrorType;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.bean.AiCompositionProgressStage;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: AiCompositionVM.kt */
/* loaded from: classes10.dex */
public final class yz extends Lambda implements Function2<Boolean, AiCompositionErrorType, Unit> {
    final /* synthetic */ sz this$0;

    /* compiled from: AiCompositionVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ AiCompositionErrorType $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(AiCompositionErrorType aiCompositionErrorType) {
            super(0);
            this.$it = aiCompositionErrorType;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkAiCompositionLegality] illegalState: " + this.$it;
        }
    }

    /* compiled from: AiCompositionVM.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f12774a;

        static {
            int[] iArr = new int[AiCompositionErrorType.values().length];
            try {
                iArr[AiCompositionErrorType.CONTENT_REFUSE_PUNISH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AiCompositionErrorType.COMPOSITION_OFFLINE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f12774a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yz(sz szVar) {
        super(2);
        this.this$0 = szVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, AiCompositionErrorType aiCompositionErrorType) {
        invoke(bool.booleanValue(), aiCompositionErrorType);
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z, AiCompositionErrorType aiCompositionErrorType) {
        String str;
        sz szVar = this.this$0;
        if (!szVar.e) {
            if (z) {
                kg8.b("AiCompositionVM", 3, "checkAndExecute, real execute");
                sz szVar2 = this.this$0;
                px pxVar = szVar2.l;
                pxVar.getClass();
                sz.p pVar = szVar2.h;
                Intrinsics.checkNotNullParameter(pVar, "startListener");
                sz.o oVar = szVar2.j;
                Intrinsics.checkNotNullParameter(oVar, "sourceBitmapListener");
                sz.n nVar = szVar2.i;
                Intrinsics.checkNotNullParameter(nVar, "processListener");
                sz.f fVar = szVar2.k;
                Intrinsics.checkNotNullParameter(fVar, "doneListener");
                kg8.c("AiCompositionProxy", 3, ux.INSTANCE);
                pxVar.i = false;
                pxVar.u = 0;
                pVar.invoke();
                nVar.invoke((sz.n) CollectionsKt.listOf((Object[]) new AiCompositionProgressStage[]{AiCompositionProgressStage.STAGE_FILTER, AiCompositionProgressStage.STAGE_COMPOSITION}));
                pxVar.x = fVar;
                pxVar.y = nVar;
                Job unused = BuildersKt__Builders_commonKt.launch$default(pxVar.f8725a, null, null, new vx(pxVar, oVar, null), 3, null);
            } else if (aiCompositionErrorType != null) {
                int i = b.f12774a[aiCompositionErrorType.ordinal()];
                xpa xpa = szVar.c;
                if (i == 1) {
                    String a2 = uam.a(bq4.g("ai_composition_banned_time", 0));
                    Intrinsics.checkNotNullExpressionValue(a2, "getAccurateTime(...)");
                    boolean e = bq4.e("is_region_cn", false, 6);
                    Application application = szVar.d;
                    if (e) {
                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                        String string = application.getString(R$string.picture3d_editor_text_banned_use_dialog_content);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        str = gg8.b(new Object[]{a2}, 1, string, "format(...)");
                    } else {
                        str = application.getString(R$string.picture3d_editor_text_unified_show_refuse_copywriting_oversea);
                        Intrinsics.checkNotNull(str);
                    }
                    xf6 xf6 = new xf6(null, application.getString(R$string.picture3d_editor_text_banned_use_dialog_title), str, null, null, false, Integer.valueOf(com.oplus.gallery.basebiz.R$string.common_ok), null, null, null, new s00(szVar), 8051);
                    if (xpa != null) {
                        han.e(xpa, "NotificationVM/NotificationAction", xf6);
                    }
                } else if (i != 2) {
                    kg8.c("AiCompositionVM", 3, new a(aiCompositionErrorType));
                } else {
                    xf6 xf62 = new xf6(null, null, null, Integer.valueOf(R$string.picture3d_editor_text_ai_composition_offline_title), Integer.valueOf(R$string.picture3d_editor_text_image_quality_enhance_offline_desc), false, Integer.valueOf(com.oplus.gallery.basebiz.R$string.common_ok), null, null, null, new n00(szVar), 8015);
                    if (xpa != null) {
                        han.e(xpa, "NotificationVM/NotificationAction", xf62);
                    }
                }
            }
        }
    }
}
