package com.oplus.aiunit.vision;

import android.os.Handler;
import com.oplus.gallery.business_lib.cloudsync.OnCloudSwitchListener;
import com.oplus.gallery.business_lib.ui.dialog.OldHiddenOfflineDialog;
import com.oplus.gallery.business_lib.ui.dialog.SafeBoxEntryTipsDialog;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: OPOldHiddenCollectionHelper.kt */
/* loaded from: classes8.dex */
public final class krd extends Lambda implements Function0<a> {
    final /* synthetic */ zrd this$0;

    /* compiled from: OPOldHiddenCollectionHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a implements OnCloudSwitchListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ zrd f6443a;

        /* compiled from: OPOldHiddenCollectionHelper.kt */
        @DebugMetadata(c = "com.oplus.gallery.business_lib.model.data.oldhidden.OPOldHiddenCollectionHelper$cloudSwitchListener$2$1$onCloudSwitchChange$1", f = "OPOldHiddenCollectionHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nOPOldHiddenCollectionHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OPOldHiddenCollectionHelper.kt\ncom/oplus/gallery/business_lib/model/data/oldhidden/OPOldHiddenCollectionHelper$cloudSwitchListener$2$1$onCloudSwitchChange$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,953:1\n1#2:954\n*E\n"})
        /* renamed from: com.oplus.aiunit.vision.krd$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0295a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ boolean $open;
            int label;
            final /* synthetic */ zrd this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0295a(zrd zrd, boolean z, Continuation<? super C0295a> continuation) {
                super(2, continuation);
                this.this$0 = zrd;
                this.$open = z;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0295a(this.this$0, this.$open, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    zrd zrd = this.this$0;
                    if (zrd.b) {
                        zrd.b = false;
                        if (!this.$open) {
                            OldHiddenOfflineDialog i = zrd.i();
                            if (!i.isShowing()) {
                                i.show();
                            }
                        } else if (e01.c().m()) {
                            kg8.e("OPOldHiddenCollectionHelper", "[cloudProcess] cloud sync is opened", null);
                            if (NetworkMonitor.d()) {
                                kg8.e("OPOldHiddenCollectionHelper", "[cloudProcess] wifi is connected", null);
                                zrd.k(zrd);
                                ((Job) zrd.l.getValue()).start();
                                SafeBoxEntryTipsDialog safeBoxEntryTipsDialog = (SafeBoxEntryTipsDialog) zrd.s.getValue();
                                if (!safeBoxEntryTipsDialog.isShowing()) {
                                    safeBoxEntryTipsDialog.show();
                                }
                            } else {
                                zrd.m();
                            }
                        } else {
                            kg8.e("OPOldHiddenCollectionHelper", "[cloudProcess] cloud sync is not opened", null);
                            zrd.o();
                        }
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0295a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public a(zrd zrd) {
            this.f6443a = zrd;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.OnCloudSwitchListener
        public final void a(OnCloudSwitchListener.SwitchType switchType, boolean z) {
            Intrinsics.checkNotNullParameter(switchType, "switchType");
            if (switchType == OnCloudSwitchListener.SwitchType.ALBUM_SYNC) {
                StringBuilder sb = new StringBuilder("[onCloudSwitchChange] isWaitCloudStatus : ");
                zrd zrd = this.f6443a;
                sb.append(zrd.b);
                sb.append(", enable : ");
                sb.append(z);
                kg8.e("OPOldHiddenCollectionHelper", sb.toString(), null);
                ((Handler) zrd.j.getValue()).removeCallbacks((Runnable) zrd.p.getValue());
                e01.c().E(this);
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getMain(), null, new C0295a(zrd, z, null), 2, null);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public krd(zrd zrd) {
        super(0);
        this.this$0 = zrd;
    }

    @Override // kotlin.jvm.functions.Function0
    public final a invoke() {
        return new a(this.this$0);
    }
}
