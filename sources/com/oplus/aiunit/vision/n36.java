package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplus.gallery.albumsetpage.shortcutedit.ui.EditShortcutAlbumSetFragment;
import com.oplus.gallery.basebiz.R$drawable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EditShortcutAlbumSetFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.shortcutedit.ui.EditShortcutAlbumSetFragment$changeStatusViewIconWithAnim$1", f = "EditShortcutAlbumSetFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class n36 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $animEndCallback;
    final /* synthetic */ boolean $newState;
    final /* synthetic */ View $statusView;
    int label;
    final /* synthetic */ EditShortcutAlbumSetFragment this$0;

    /* compiled from: EditShortcutAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "badge anim execute end";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n36(boolean z, EditShortcutAlbumSetFragment editShortcutAlbumSetFragment, View view, Function0<Unit> function0, Continuation<? super n36> continuation) {
        super(2, continuation);
        this.$newState = z;
        this.this$0 = editShortcutAlbumSetFragment;
        this.$statusView = view;
        this.$animEndCallback = function0;
    }

    /* access modifiers changed from: private */
    public static final void invokeSuspend$lambda$4$lambda$3$lambda$1(View view, COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        float f3 = f / 1000.0f;
        Drawable foreground = view.getForeground();
        if (foreground != null) {
            foreground.setAlpha(MathKt.roundToInt(f3 * ((float) 255)));
        }
    }

    /* access modifiers changed from: private */
    public static final void invokeSuspend$lambda$4$lambda$3$lambda$2(View view, int i, Function0 function0, COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        ImageView imageView;
        if (view instanceof ImageView) {
            imageView = (ImageView) view;
        } else {
            imageView = null;
        }
        if (imageView != null) {
            imageView.setImageResource(i);
        }
        view.setForeground(null);
        kg8.s("EditShortcutAlbumSetFragment", 3, null, a.INSTANCE, 4);
        function0.invoke();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new n36(this.$newState, this.this$0, this.$statusView, this.$animEndCallback, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$newState) {
                i = R$drawable.common_icon_edit_added_successfully;
            } else {
                i = R$drawable.common_icon_edit_add;
            }
            Drawable f = qxi.f(i, this.this$0.getContext());
            if (f != null) {
                View view = this.$statusView;
                Function0<Unit> function0 = this.$animEndCallback;
                view.setForeground(f);
                COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder());
                COUISpringForce cOUISpringForce = new COUISpringForce();
                cOUISpringForce.setResponse(0.3f);
                cOUISpringForce.setBounce(0.0f);
                cOUISpringAnimation.setSpring(cOUISpringForce);
                cOUISpringAnimation.setMinimumVisibleChange(1.0f);
                cOUISpringAnimation.setStartValue(0.0f);
                cOUISpringAnimation.addUpdateListener(new COUIDynamicAnimation.OnAnimationUpdateListener(view) { // from class: com.oplus.aiunit.vision.l36

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ View f6598a;

                    {
                        this.f6598a = r1;
                    }

                    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
                    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f2, float f3) {
                        n36.invokeSuspend$lambda$4$lambda$3$lambda$1(this.f6598a, cOUIDynamicAnimation, f2, f3);
                    }
                });
                cOUISpringAnimation.addEndListener(new COUIDynamicAnimation.OnAnimationEndListener(view, i, function0) { // from class: com.oplus.aiunit.vision.m36

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ View f7024a;
                    public final /* synthetic */ int b;
                    public final /* synthetic */ Function0 c;

                    {
                        this.f7024a = r1;
                        this.b = r2;
                        this.c = r3;
                    }

                    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
                    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f2, float f3) {
                        n36.invokeSuspend$lambda$4$lambda$3$lambda$2(this.f7024a, this.b, this.c, cOUIDynamicAnimation, z, f2, f3);
                    }
                });
                cOUISpringAnimation.animateToFinalPosition(1000.0f);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((n36) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
