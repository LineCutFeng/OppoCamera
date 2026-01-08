package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.photo_page.ui.section.castingsection.PhotoCastingDeviceListDialog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PhotoCastingDeviceListDialog.kt */
/* loaded from: classes9.dex */
public final class bbf implements ica {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoCastingDeviceListDialog f2290a;

    /* compiled from: PhotoCastingDeviceListDialog.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.castingsection.PhotoCastingDeviceListDialog$castStateListener$1$onCastStateChanged$1", f = "PhotoCastingDeviceListDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ t5a $device;
        int label;
        final /* synthetic */ PhotoCastingDeviceListDialog this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoCastingDeviceListDialog photoCastingDeviceListDialog, t5a t5a, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = photoCastingDeviceListDialog;
            this.$device = t5a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$device, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                kg8.e("CastListDialog", "castStateListener STATE_CONNECTING", null);
                PhotoCastingDeviceListDialog photoCastingDeviceListDialog = this.this$0;
                PhotoCastingDeviceListDialog.g(photoCastingDeviceListDialog, photoCastingDeviceListDialog.e, this.$device, null, 4);
                this.this$0.k("STATE_CONNECTING");
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: PhotoCastingDeviceListDialog.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.castingsection.PhotoCastingDeviceListDialog$castStateListener$1$onCastStateChanged$2", f = "PhotoCastingDeviceListDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ t5a $device;
        int label;
        final /* synthetic */ PhotoCastingDeviceListDialog this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(t5a t5a, PhotoCastingDeviceListDialog photoCastingDeviceListDialog, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$device = t5a;
            this.this$0 = photoCastingDeviceListDialog;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$device, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                StringBuilder b = kj1.b(obj, "castStateListener onConnected device=");
                b.append(this.$device);
                kg8.e("CastListDialog", b.toString(), null);
                String b2 = this.$device.b();
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                r8j.l(context, null, "sp_key_last_device_unique_key", b2);
                PhotoCastingDeviceListDialog photoCastingDeviceListDialog = this.this$0;
                PhotoCastingDeviceListDialog.g(photoCastingDeviceListDialog, photoCastingDeviceListDialog.e, null, null, 6);
                this.this$0.k("STATE_CAST_START");
                this.this$0.dismiss();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: PhotoCastingDeviceListDialog.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.castingsection.PhotoCastingDeviceListDialog$castStateListener$1$onCastStateChanged$3", f = "PhotoCastingDeviceListDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ t5a $device;
        final /* synthetic */ int $errorCode;
        int label;
        final /* synthetic */ PhotoCastingDeviceListDialog this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i, PhotoCastingDeviceListDialog photoCastingDeviceListDialog, t5a t5a, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$errorCode = i;
            this.this$0 = photoCastingDeviceListDialog;
            this.$device = t5a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.$errorCode, this.this$0, this.$device, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                d3c.a(kj1.b(obj, "castStateListener STATE_ERROR errorCode="), this.$errorCode, "CastListDialog", null);
                PhotoCastingDeviceListDialog photoCastingDeviceListDialog = this.this$0;
                PhotoCastingDeviceListDialog.g(photoCastingDeviceListDialog, photoCastingDeviceListDialog.e, null, this.$device, 2);
                this.this$0.k("STATE_ERROR");
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public bbf(PhotoCastingDeviceListDialog photoCastingDeviceListDialog) {
        this.f2290a = photoCastingDeviceListDialog;
    }

    @Override // com.oplus.aiunit.vision.ica
    public final void a(int i, t5a t5a, int i2) {
        Intrinsics.checkNotNullParameter(t5a, "device");
        PhotoCastingDeviceListDialog photoCastingDeviceListDialog = this.f2290a;
        photoCastingDeviceListDialog.d = i;
        y41 y41 = y41.f12395a;
        if (i == 0) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41, tfj.i(Dispatchers.INSTANCE), null, new a(photoCastingDeviceListDialog, t5a, null), 2, null);
        } else if (i == 1) {
            kg8.e("CastListDialog", "castStateListener STATE_CONNECTING", null);
        } else if (i == 2) {
            Job unused2 = BuildersKt__Builders_commonKt.launch$default(y41, tfj.i(Dispatchers.INSTANCE), null, new b(t5a, photoCastingDeviceListDialog, null), 2, null);
        } else if (i == 3) {
            kg8.e("CastListDialog", "castStateListener STATE_CAST_END", null);
        } else if (i == 4) {
            Job unused3 = BuildersKt__Builders_commonKt.launch$default(y41, tfj.i(Dispatchers.INSTANCE), null, new c(i2, photoCastingDeviceListDialog, t5a, null), 2, null);
        }
    }

    @Override // com.oplus.aiunit.vision.z5a
    public final void b(int i) {
    }
}
