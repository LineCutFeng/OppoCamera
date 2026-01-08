package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pqi;
import com.oplus.aiunit.vision.prk;
import com.oplus.gallery.basebiz.R$string;
import java.util.Calendar;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* compiled from: RenameAlbumHelper.kt */
/* loaded from: classes8.dex */
public final class sqi implements prk.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ pqi f10040a;
    public final /* synthetic */ k16 b;

    /* compiled from: RenameAlbumHelper.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.helper.RenameAlbumHelper$createDialog$1$onSaved$1", f = "RenameAlbumHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ k16 $editorListener;
        final /* synthetic */ String $text;
        int label;
        final /* synthetic */ pqi this$0;

        /* compiled from: RenameAlbumHelper.kt */
        @DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.helper.RenameAlbumHelper$createDialog$1$onSaved$1$1", f = "RenameAlbumHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.sqi$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0460a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;

            public C0460a(Continuation<? super C0460a> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0460a(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    kim.g(R$string.base_rename_fail);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0460a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(pqi pqi, String str, k16 k16, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = pqi;
            this.$text = str;
            this.$editorListener = k16;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$text, this.$editorListener, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<Integer> list;
            String str;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                pqi.a aVar = this.this$0.b;
                if (aVar == null || (list = aVar.c) == null) {
                    list = CollectionsKt.emptyList();
                }
                pqi.a aVar2 = this.this$0.b;
                String str2 = "";
                if (aVar2 == null || (str = aVar2.b) == null) {
                    str = str2;
                }
                if (pqi.b.a(list, str, this.$text, Calendar.getInstance().getTimeInMillis())) {
                    k16 k16 = this.$editorListener;
                    if (k16 != null) {
                        String str3 = this.$text;
                        if (str3 != null) {
                            str2 = str3;
                        }
                        k16.b(str2);
                    }
                } else {
                    k16 k162 = this.$editorListener;
                    if (k162 != null) {
                        k162.a();
                    }
                    BuildersKt.launch(y41.f12395a, Dispatchers.getMain(), CoroutineStart.DEFAULT, new C0460a(null));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public sqi(pqi pqi, tqi tqi) {
        this.f10040a = pqi;
        this.b = tqi;
    }

    @Override // com.oplus.aiunit.vision.prk.b
    public final void a() {
        pqi pqi = this.f10040a;
        prk prk = pqi.f8616a;
        if (prk != null) {
            k16 k16 = this.b;
            if (k16 != null) {
                k16.a();
            }
            pqi.f8616a = null;
            prk.a();
        }
    }

    @Override // com.oplus.aiunit.vision.prk.b
    public final void b(String str) {
        y41 y41 = y41.f12395a;
        CoroutineDispatcher io2 = Dispatchers.getIO();
        CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
        pqi pqi = this.f10040a;
        BuildersKt.launch(y41, io2, coroutineStart, new a(pqi, str, this.b, null));
        prk prk = pqi.f8616a;
        if (prk != null) {
            pqi.f8616a = null;
            prk.a();
        }
    }
}
