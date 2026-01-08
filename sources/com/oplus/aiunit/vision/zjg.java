package com.oplus.aiunit.vision;

import android.content.Intent;
import android.graphics.Rect;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import com.oplus.gallery.basebiz.transition.AnimateStyle;
import com.oplus.gallery.basebiz.transition.InvokeFrom;
import com.oplus.gallery.basebiz.transition.PhotoPageTransitionManager;
import com.oplus.gallery.basebiz.transition.b;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

/* compiled from: PhotoPageManagementViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel$refreshExitTransitionBeforeExitTransitionStarting$1", f = "PhotoPageManagementViewModel.kt", i = {}, l = {1009}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class zjg extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PhotoPageTransitionManager.ExitTransitionFromType $exitTransitionFromType;
    final /* synthetic */ Rect $overrideEndPosition;
    final /* synthetic */ Rect $overrideStartPosition;
    final /* synthetic */ int $rotation;
    final /* synthetic */ PhotoPageTransitionManager.TransitionType $suggestingTransitionType;
    int label;
    final /* synthetic */ PhotoPageManagementViewModel this$0;

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoPageTransitionManager.TransitionType $correctedTransitionType;
        final /* synthetic */ PhotoPageTransitionManager.TransitionType $suggestingTransitionType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoPageTransitionManager.TransitionType transitionType, PhotoPageTransitionManager.TransitionType transitionType2) {
            super(0);
            this.$suggestingTransitionType = transitionType;
            this.$correctedTransitionType = transitionType2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[refreshExitTransitionBeforeExitTransitionStarting] transitionType=[" + this.$suggestingTransitionType + " -> " + this.$correctedTransitionType + ']';
        }
    }

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[refreshExitTransitionBeforeExitTransitionStarting] shouldInterceptExitTransition=true, will ignore exit transition.";
        }
    }

    /* compiled from: PhotoPageManagementViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel$refreshExitTransitionBeforeExitTransitionStarting$1$exitActivityTransition$1", f = "PhotoPageManagementViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super b.a>, Object> {
        final /* synthetic */ int $rotation;
        int label;
        final /* synthetic */ PhotoPageManagementViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(PhotoPageManagementViewModel photoPageManagementViewModel, int i, Continuation<? super c> continuation) {
            super(2, continuation);
            this.this$0 = photoPageManagementViewModel;
            this.$rotation = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.this$0, this.$rotation, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Rect rect;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                PhotoInputArgumentsViewModel.i value = this.this$0.c.J().u.getValue();
                if (value != null) {
                    int i = this.$rotation;
                    rect = value.f14612a;
                    if (i != 0) {
                        if (i == 1) {
                            rect = value.c;
                        } else if (i != 2 && i == 3) {
                            rect = value.b;
                        }
                    }
                } else {
                    rect = null;
                }
                com.oplus.gallery.basebiz.transition.b value2 = this.this$0.q.getValue();
                if (value2 != null) {
                    return value2.c(this.this$0.c.getContext(), this.$rotation, rect);
                }
                return null;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super b.a> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zjg(PhotoPageManagementViewModel photoPageManagementViewModel, PhotoPageTransitionManager.TransitionType transitionType, Rect rect, Rect rect2, PhotoPageTransitionManager.ExitTransitionFromType exitTransitionFromType, int i, Continuation<? super zjg> continuation) {
        super(2, continuation);
        this.this$0 = photoPageManagementViewModel;
        this.$suggestingTransitionType = transitionType;
        this.$overrideStartPosition = rect;
        this.$overrideEndPosition = rect2;
        this.$exitTransitionFromType = exitTransitionFromType;
        this.$rotation = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new zjg(this.this$0, this.$suggestingTransitionType, this.$overrideStartPosition, this.$overrideEndPosition, this.$exitTransitionFromType, this.$rotation, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        PhotoPageTransitionManager.TransitionType transitionType;
        boolean z;
        Boolean bool;
        String str;
        boolean z2;
        boolean z3;
        boolean z4;
        AnimateStyle animateStyle;
        boolean z5;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z6 = true;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            c cVar = new c(this.this$0, this.$rotation, null);
            this.label = 1;
            obj2 = TimeoutKt.withTimeoutOrNull(300, cVar, this);
            if (obj2 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
            obj2 = obj;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        b.a aVar = (b.a) obj2;
        if (this.this$0.q()) {
            transitionType = PhotoPageTransitionManager.TransitionType.NONE;
        } else {
            transitionType = this.$suggestingTransitionType;
        }
        kg8.c("PhotoPageManagementViewModel", 3, new a(this.$suggestingTransitionType, transitionType));
        int i2 = 0;
        if (this.this$0.c.getLifeEvent().getTargetState() == Lifecycle.State.RESUMED) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            kg8.H("PhotoPageManagementViewModel", 3, b.INSTANCE);
            bd2.f(this.this$0.Z, Boxing.boxBoolean(true));
            return Unit.INSTANCE;
        }
        PhotoPageManagementViewModel photoPageManagementViewModel = this.this$0;
        Rect rect = this.$overrideStartPosition;
        Rect rect2 = this.$overrideEndPosition;
        PhotoPageTransitionManager.ExitTransitionFromType exitTransitionFromType = this.$exitTransitionFromType;
        ajg ajg = (ajg) photoPageManagementViewModel.m.getValue();
        PhotoViewModel photoViewModel = ajg.f1956a;
        PhotoInputArgumentsViewModel.b value = photoViewModel.J().m.getValue();
        if (value != null) {
            bool = Boolean.valueOf(value.f14605a);
        } else {
            bool = null;
        }
        InvokeFrom value2 = photoViewModel.J().e.getValue();
        if (value2 != null) {
            str = value2.b;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            if (str == null || str.length() == 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (!z5 && Intrinsics.areEqual(str, "from_camera")) {
                ajg.b = ajg.c;
                qi8.f(ajg.b + "Test back to " + ajg.b + " from Gallery");
                kg8.o("PhotoPageDebugger", ajg.b + "Test back to " + ajg.b + " from Gallery", null);
            }
        }
        int i3 = PhotoPageManagementViewModel.b.f14633a[transitionType.ordinal()];
        MutableLiveData<PhotoPageTransitionManager.b> mutableLiveData = photoPageManagementViewModel.t;
        if (i3 != 1) {
            PhotoViewModel photoViewModel2 = photoPageManagementViewModel.c;
            if (i3 == 2) {
                PhotoInputArgumentsViewModel J = photoViewModel2.J();
                J.getClass();
                boolean areEqual = Intrinsics.areEqual("com.coloros.gallery.action.INNER_ALBUM", new Intent(J.o).getAction());
                if (aVar != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (aVar == null || aVar.b != 0) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (z2 || areEqual) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (!z2 || z3) {
                    animateStyle = AnimateStyle.NONE;
                } else {
                    animateStyle = AnimateStyle.FADE;
                }
                if (z2 && !z3) {
                    z6 = false;
                }
                bd2.f(mutableLiveData, new PhotoPageTransitionManager.b.C0640b(z4, animateStyle, photoPageManagementViewModel.o(z6), photoPageManagementViewModel.p(aVar, rect, rect2), exitTransitionFromType));
                kg8.c("PhotoPageManagementViewModel", 3, kjg.INSTANCE);
            } else if (i3 == 3) {
                if (aVar != null) {
                    i2 = aVar.b;
                }
                bd2.f(mutableLiveData, new PhotoPageTransitionManager.b.a(i2));
                kg8.c("PhotoPageManagementViewModel", 3, jjg.INSTANCE);
            } else if (i3 == 4) {
                if (aVar != null) {
                    int i4 = aVar.b;
                    if (i4 == 0) {
                        kg8.c("PhotoPageManagementViewModel", 3, fjg.INSTANCE);
                        bd2.f(mutableLiveData, new PhotoPageTransitionManager.b.C0640b(true, photoPageManagementViewModel.o(true), photoPageManagementViewModel.p(aVar, rect, rect2), exitTransitionFromType));
                    } else {
                        bd2.f(mutableLiveData, new PhotoPageTransitionManager.b.a(i4));
                    }
                    kg8.c("PhotoPageManagementViewModel", 3, gjg.INSTANCE);
                } else {
                    PhotoInputArgumentsViewModel J2 = photoViewModel2.J();
                    J2.getClass();
                    bd2.f(mutableLiveData, new PhotoPageTransitionManager.b.C0640b(Intrinsics.areEqual("com.coloros.gallery.action.INNER_ALBUM", new Intent(J2.o).getAction()), photoPageManagementViewModel.o(true), photoPageManagementViewModel.p(aVar, rect, rect2), exitTransitionFromType));
                    kg8.c("PhotoPageManagementViewModel", 3, hjg.INSTANCE);
                }
            }
        } else {
            bd2.f(mutableLiveData, new PhotoPageTransitionManager.b.a(0));
            kg8.c("PhotoPageManagementViewModel", 3, ijg.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((zjg) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
