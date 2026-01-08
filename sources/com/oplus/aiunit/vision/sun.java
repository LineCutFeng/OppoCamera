package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.template.editor.data.ItemStatus;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: WatermarkMasterVM.kt */
@SourceDebugExtension({"SMAP\nWatermarkMasterVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkMasterVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/WatermarkMasterVM$checkDownloadAllSupportability$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,3718:1\n1855#2,2:3719\n*S KotlinDebug\n*F\n+ 1 WatermarkMasterVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/WatermarkMasterVM$checkDownloadAllSupportability$1$1\n*L\n1128#1:3719,2\n*E\n"})
/* loaded from: classes10.dex */
public final class sun extends Lambda implements Function1<Map<WatermarkMasterStyle, iqa>, Unit> {
    final /* synthetic */ Function1<Map<String, List<f3j>>, Unit> $callback;
    final /* synthetic */ g this$0;

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ Function1<Map<String, List<f3j>>, Unit> $callback;
        final /* synthetic */ Map<String, List<f3j>> $downloadMap;
        final /* synthetic */ g this$0;

        /* compiled from: WatermarkMasterVM.kt */
        /* renamed from: com.oplus.aiunit.vision.sun$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0463a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $isSupport;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0463a(boolean z) {
                super(0);
                this.$isSupport = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[checkDownloadAllSupportability] isSupport: " + this.$isSupport;
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super java.util.Map<java.lang.String, java.util.List<com.oplus.aiunit.vision.f3j>>, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(g gVar, Function1<? super Map<String, List<f3j>>, Unit> function1, Map<String, List<f3j>> map) {
            super(1);
            this.this$0 = gVar;
            this.$callback = function1;
            this.$downloadMap = map;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            kg8.x("WatermarkMasterVM", 3, new C0463a(z));
            this.this$0.u.destroy();
            if (z) {
                this.$callback.invoke(this.$downloadMap);
            }
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<NotificationAction, Unit> {
        final /* synthetic */ boolean $needSilence;
        final /* synthetic */ g this$0;

        /* compiled from: WatermarkMasterVM.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ NotificationAction $action;
            final /* synthetic */ boolean $needSilence;
            final /* synthetic */ g this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(NotificationAction notificationAction, boolean z, g gVar) {
                super(0);
                this.$action = notificationAction;
                this.$needSilence = z;
                this.this$0 = gVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[checkDownloadAllSupportability] action: ");
                sb.append(this.$action);
                sb.append(", needSilence: ");
                sb.append(this.$needSilence);
                sb.append(", isDestroyed: ");
                g gVar = this.this$0;
                int i = g.v0;
                sb.append(gVar.e);
                return sb.toString();
            }
        }

        /* compiled from: WatermarkMasterVM.kt */
        @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterVM$checkDownloadAllSupportability$1$1$3$2", f = "WatermarkMasterVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.sun$b$b  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0464b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ NotificationAction $action;
            int label;
            final /* synthetic */ g this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0464b(g gVar, NotificationAction notificationAction, Continuation<? super C0464b> continuation) {
                super(2, continuation);
                this.this$0 = gVar;
                this.$action = notificationAction;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0464b(this.this$0, this.$action, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    g gVar = this.this$0;
                    int i = g.v0;
                    xpa xpa = gVar.c;
                    if (xpa != null) {
                        han.e(xpa, "NotificationVM/NotificationAction", this.$action);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0464b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z, g gVar) {
            super(1);
            this.$needSilence = z;
            this.this$0 = gVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(NotificationAction notificationAction) {
            invoke(notificationAction);
            return Unit.INSTANCE;
        }

        public final void invoke(NotificationAction notificationAction) {
            Intrinsics.checkNotNullParameter(notificationAction, TrackHelper.KEY_ACTION_NAME);
            kg8.x("WatermarkMasterVM", 3, new a(notificationAction, this.$needSilence, this.this$0));
            if (!this.$needSilence) {
                g gVar = this.this$0;
                int i = g.v0;
                if (!gVar.e) {
                    Job unused = BuildersKt__Builders_commonKt.launch$default(gVar, tfj.i(Dispatchers.INSTANCE), null, new C0464b(this.this$0, notificationAction, null), 2, null);
                    return;
                }
            }
            this.this$0.u.destroy();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super java.util.Map<java.lang.String, java.util.List<com.oplus.aiunit.vision.f3j>>, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sun(g gVar, Function1<? super Map<String, List<f3j>>, Unit> function1) {
        super(1);
        this.this$0 = gVar;
        this.$callback = function1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Map<WatermarkMasterStyle, iqa> map) {
        invoke(map);
        return Unit.INSTANCE;
    }

    public final void invoke(Map<WatermarkMasterStyle, iqa> map) {
        boolean z;
        Intrinsics.checkNotNullParameter(map, "styleMap");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set<WatermarkMasterStyle> keySet = map.keySet();
        g gVar = this.this$0;
        Iterator<T> it = keySet.iterator();
        while (true) {
            z = false;
            if (!it.hasNext()) {
                break;
            }
            WatermarkMasterStyle watermarkMasterStyle = (WatermarkMasterStyle) it.next();
            LinkedHashMap linkedHashMap2 = gVar.f0;
            String styleId = watermarkMasterStyle.getStyleId();
            Boolean isNeedShootingInfo = watermarkMasterStyle.isNeedShootingInfo();
            if (isNeedShootingInfo != null) {
                z = isNeedShootingInfo.booleanValue();
            }
            linkedHashMap2.put(styleId, Boolean.valueOf(z));
            ArrayList J = gVar.J(watermarkMasterStyle.getStyleId());
            ItemStatus w = gVar.w(watermarkMasterStyle.getStyleId(), J);
            gVar.F0(watermarkMasterStyle.getStyleId(), w);
            if (w == ItemStatus.READY_LOAD) {
                linkedHashMap.put(watermarkMasterStyle.getStyleId(), J);
            }
        }
        if (linkedHashMap.isEmpty()) {
            g gVar2 = this.this$0;
            int i = g.v0;
            gVar2.getClass();
            if (tcd.a("is_restrict_watermark_downloaded", false)) {
                z = true;
            }
        }
        g gVar3 = this.this$0;
        gVar3.u.a(gVar3.d, new a(gVar3, this.$callback, linkedHashMap), new b(z, this.this$0));
    }
}
