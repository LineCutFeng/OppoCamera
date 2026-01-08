package com.oplus.aiunit.vision;

import androidx.viewpager2.widget.ViewPager2;
import com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerViewPagerAdapter;
import com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem;
import com.oplus.gallery.pictureeditorpage.app.sticker.EditorStickerUIController;
import com.oplus.gallery.pictureeditorpage.app.sticker.viewmodel.StickerViewModel;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EditorStickerUIController.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.sticker.EditorStickerUIController$initData$1", f = "EditorStickerUIController.kt", i = {}, l = {281}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class ts6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ EditorStickerUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ts6(EditorStickerUIController editorStickerUIController, Continuation<? super ts6> continuation) {
        super(2, continuation);
        this.this$0 = editorStickerUIController;
    }

    /* access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(EditorStickerUIController editorStickerUIController, List list) {
        StickerViewPagerAdapter stickerViewPagerAdapter = editorStickerUIController.R;
        StickerViewPagerAdapter stickerViewPagerAdapter2 = null;
        if (stickerViewPagerAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpagerAdapter");
            stickerViewPagerAdapter = null;
        }
        Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.collections.MutableList<com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem>>");
        List<List<StickerItem>> asMutableList = TypeIntrinsics.asMutableList(list);
        stickerViewPagerAdapter.getClass();
        Intrinsics.checkNotNullParameter(asMutableList, "<set-?>");
        stickerViewPagerAdapter.d = asMutableList;
        ViewPager2 viewPager2 = editorStickerUIController.P;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
            viewPager2 = null;
        }
        viewPager2.setCurrentItem(editorStickerUIController.F, false);
        StickerViewPagerAdapter stickerViewPagerAdapter3 = editorStickerUIController.R;
        if (stickerViewPagerAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpagerAdapter");
        } else {
            stickerViewPagerAdapter2 = stickerViewPagerAdapter3;
        }
        stickerViewPagerAdapter2.notifyDataSetChanged();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ts6(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StickerViewModel stickerViewModel = this.this$0.T;
            if (stickerViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerViewModel");
                stickerViewModel = null;
            }
            this.label = 1;
            obj = stickerViewModel.C(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        v0m.b(new fq1(1, this.this$0, (List) obj));
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ts6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
