package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.R$string;
import java.text.NumberFormat;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: TalkBackHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.helper.TalkBackHelper$setItemDescriptionForAlbumSet$1", f = "TalkBackHelper.kt", i = {}, l = {175}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class msl extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isChecked;
    final /* synthetic */ boolean $isEditMode;
    final /* synthetic */ boolean $isEnable;
    final /* synthetic */ View $itemLayout;
    final /* synthetic */ boolean $needUnit;
    final /* synthetic */ TextView $subTitle;
    final /* synthetic */ TextView $title;
    int label;

    /* compiled from: TalkBackHelper.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.helper.TalkBackHelper$setItemDescriptionForAlbumSet$1$1", f = "TalkBackHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ StringBuilder $content;
        final /* synthetic */ View $itemLayout;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view, StringBuilder sb, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$itemLayout = view;
            this.$content = sb;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$itemLayout, this.$content, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                View view = this.$itemLayout;
                if (view != null) {
                    view.setContentDescription(this.$content);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public msl(TextView textView, boolean z, TextView textView2, boolean z2, boolean z3, boolean z4, View view, Continuation<? super msl> continuation) {
        super(2, continuation);
        this.$title = textView;
        this.$needUnit = z;
        this.$subTitle = textView2;
        this.$isEnable = z2;
        this.$isChecked = z3;
        this.$isEditMode = z4;
        this.$itemLayout = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new msl(this.$title, this.$needUnit, this.$subTitle, this.$isEnable, this.$isChecked, this.$isEditMode, this.$itemLayout, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CharSequence charSequence;
        String str;
        int i;
        CharSequence charSequence2;
        Integer num;
        int i2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb = new StringBuilder();
            TextView textView = this.$title;
            if (textView != null) {
                charSequence = textView.getText();
            } else {
                charSequence = null;
            }
            String str2 = "";
            if (charSequence == null) {
                charSequence = str2;
            }
            int i4 = 0;
            if (this.$needUnit) {
                TextView textView2 = this.$subTitle;
                if (textView2 != null) {
                    charSequence2 = textView2.getText();
                } else {
                    charSequence2 = null;
                }
                String valueOf = String.valueOf(charSequence2);
                Pattern pattern = xxb.f12312a;
                Intrinsics.checkNotNullParameter(valueOf, "number");
                try {
                    Result.Companion companion = Result.Companion;
                    if (!(!StringsKt.isBlank(valueOf)) || Intrinsics.areEqual(valueOf, "null")) {
                        i2 = 0;
                    } else {
                        i2 = NumberFormat.getNumberInstance().parse(valueOf);
                        if (i2 == null) {
                            i2 = 0;
                        } else {
                            Intrinsics.checkNotNull(i2);
                        }
                    }
                    num = Result.m99constructorimpl(i2);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    num = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r7 = Result.m102exceptionOrNullimpl(num);
                if (r7 != null) {
                    kg8.u("parseLocaleFormattedNumber error", r7, null, 4);
                }
                if (Result.m105isFailureimpl(num)) {
                    num = 0;
                }
                i4 = ((Number) num).intValue();
            }
            if (this.$needUnit) {
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                str = context.getResources().getQuantityString(R$plurals.base_item_count, i4, Boxing.boxInt(i4));
                Intrinsics.checkNotNull(str);
            } else {
                TextView textView3 = this.$subTitle;
                if (textView3 != null) {
                    str = textView3.getText();
                } else {
                    str = null;
                }
                if (str == null) {
                    str = str2;
                }
            }
            if (!this.$isEnable) {
                i = R$string.base_item_disable;
            } else if (this.$isChecked) {
                i = R$string.base_item_selected;
            } else {
                i = R$string.base_item_unselect;
            }
            if (this.$isEditMode) {
                Context context2 = zt4.f13129a;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context2 = null;
                }
                str2 = context2.getResources().getString(i);
            }
            Intrinsics.checkNotNull(str2);
            Context context3 = zt4.f13129a;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context3 = null;
            }
            String string = context3.getResources().getString(R$string.hint_button_talkback);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            sb.append(charSequence);
            sb.append(",");
            sb.append(str);
            sb.append(",");
            sb.append(str2);
            sb.append(string);
            MainCoroutineDispatcher i5 = tfj.i(Dispatchers.INSTANCE);
            a aVar = new a(this.$itemLayout, sb, null);
            this.label = 1;
            if (BuildersKt.withContext(i5, aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i3 == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((msl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
