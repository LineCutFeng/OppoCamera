package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.oplus.gallery.albumsetpage.R$color;
import com.oplus.gallery.albumsetpage.R$id;
import com.oplus.gallery.albumsetpage.travel.viewdata.TravelAlbumViewData;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.widget.SlotView;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: TravelAlbumSetViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class gwm extends lm0 {
    public static final /* synthetic */ int s = 0;
    public final int r;

    /* compiled from: TravelAlbumSetViewDataBinding.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.travel.viewdata.TravelAlbumSetViewDataBinding$onBindViewHolder$1$1", f = "TravelAlbumSetViewDataBinding.kt", i = {}, l = {93}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nTravelAlbumSetViewDataBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TravelAlbumSetViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/travel/viewdata/TravelAlbumSetViewDataBinding$onBindViewHolder$1$1\n+ 2 BitmapDrawable.kt\nandroidx/core/graphics/drawable/BitmapDrawableKt\n*L\n1#1,102:1\n28#2:103\n*S KotlinDebug\n*F\n+ 1 TravelAlbumSetViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/travel/viewdata/TravelAlbumSetViewDataBinding$onBindViewHolder$1$1\n*L\n89#1:103\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $filePath;
        int label;
        final /* synthetic */ gwm this$0;

        /* compiled from: TravelAlbumSetViewDataBinding.kt */
        @DebugMetadata(c = "com.oplus.gallery.albumsetpage.travel.viewdata.TravelAlbumSetViewDataBinding$onBindViewHolder$1$1$1", f = "TravelAlbumSetViewDataBinding.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.gwm$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0219a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ h6j $blurBg;
            int label;
            final /* synthetic */ gwm this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0219a(gwm gwm, h6j h6j, Continuation<? super C0219a> continuation) {
                super(2, continuation);
                this.this$0 = gwm;
                this.$blurBg = h6j;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0219a(this.this$0, this.$blurBg, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    View view = this.this$0.b;
                    if (view != null) {
                        view.setBackground(this.$blurBg);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0219a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, gwm gwm, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$filePath = str;
            this.this$0 = gwm;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$filePath, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            float f;
            StyleData style;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Bitmap decodeFile = BitmapFactory.decodeFile(this.$filePath);
                Intrinsics.checkNotNullExpressionValue(decodeFile, "decodeFile(...)");
                gwm gwm = this.this$0;
                int i2 = gwm.s;
                Resources resources = gwm.f4837a.getResources();
                Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, decodeFile);
                ina ina = this.this$0.f;
                if (ina == null || (style = ina.getStyle(StyleType.TYPE_THUMB_STYLE)) == null) {
                    f = 0.0f;
                } else {
                    f = StyleData.getFloat$default(style, StyleData.KEY_THUMB_LAYOUT_CORNER_RADIUS, 0.0f, 2, null);
                }
                h6j e = e93.e(bitmapDrawable, null, 0.0f, f, 0.0f, 0, null, 59);
                MainCoroutineDispatcher main = Dispatchers.getMain();
                C0219a aVar = new C0219a(this.this$0, e, null);
                this.label = 1;
                if (BuildersKt.withContext(main, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public gwm(android.content.Context r9, boolean r10, com.oplus.aiunit.vision.ina r11, kotlin.jvm.functions.Function0 r12, kotlin.jvm.functions.Function0 r13, int r14, int r15) {
        /*
            r8 = this;
            r0 = r15 & 2
            if (r0 == 0) goto L_0x0005
            r10 = 1
        L_0x0005:
            r2 = r10
            r10 = r15 & 32
            if (r10 == 0) goto L_0x000c
            int r14 = com.oplus.gallery.albumsetpage.R$layout.albumsetpage_item_travel_all
        L_0x000c:
            java.lang.String r10 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r10)
            java.lang.String r10 = "isMaskVisibleGet"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r10)
            java.lang.String r10 = "checkboxAnimEnableGet"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r10)
            r6 = 0
            r7 = 32
            r0 = r8
            r1 = r9
            r3 = r11
            r4 = r12
            r5 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.r = r14
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gwm.<init>(android.content.Context, boolean, com.oplus.aiunit.vision.ina, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, int, int):void");
    }

    @Override // com.oplus.aiunit.vision.lm0
    /* renamed from: B */
    public final void e(BaseListViewHolder<AlbumViewData> baseListViewHolder, int i, AlbumViewData albumViewData) {
        Bundle supportedAbilities;
        String string;
        Intrinsics.checkNotNullParameter(baseListViewHolder, "itemViewHolder");
        super.e(baseListViewHolder, i, albumViewData);
        TextView textView = this.m;
        Context context = this.f4837a;
        if (textView != null) {
            textView.setTextColor(COUIContextUtil.getColor(context, R$color.albumsetpage_travel_set_item_title_text_color));
        }
        TextView textView2 = this.n;
        if (textView2 != null) {
            textView2.setTextColor(COUIContextUtil.getColor(context, R$color.albumsetpage_travel_set_item_subtitle_text_color));
        }
        if (albumViewData != null && (supportedAbilities = albumViewData.getSupportedAbilities()) != null && (string = supportedAbilities.getString(AlbumViewData.SUPPORT_BLUR_BG)) != null) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new a(string, this, null), 2, null);
        }
    }

    @Override // com.oplus.aiunit.vision.lm0, com.oplus.aiunit.vision.gy1
    public final gy1 c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new gwm(context, this.g, this.f, this.h, this.i, 0, 32);
    }

    @Override // com.oplus.aiunit.vision.lm0, com.oplus.aiunit.vision.bob
    public final View j(ViewGroup viewGroup, int i) {
        View inflate = z63.a(viewGroup, "parent").inflate(this.r, viewGroup, false);
        this.l = (SlotView) inflate.findViewById(R$id.base_album_set_item);
        this.m = (TextView) inflate.findViewById(R$id.albumset_title);
        this.n = (TextView) inflate.findViewById(R$id.albumset_detail);
        t(null);
        bt7.a(null, inflate, new COUIPressFeedbackHelper(this.l, 0));
        Intrinsics.checkNotNullExpressionValue(inflate, "apply(...)");
        return inflate;
    }

    @Override // com.oplus.aiunit.vision.lm0
    public final bob v(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new gwm(context, this.g, this.f, this.h, this.i, 0, 32);
    }

    @Override // com.oplus.aiunit.vision.lm0
    public final String y(AlbumViewData albumViewData) {
        Intrinsics.checkNotNullParameter(albumViewData, "viewData");
        if (!(albumViewData instanceof TravelAlbumViewData)) {
            return null;
        }
        TravelAlbumViewData travelAlbumViewData = (TravelAlbumViewData) albumViewData;
        return uam.s(travelAlbumViewData.getDateRange().getFirst(), travelAlbumViewData.getDateRange().getLast());
    }
}
