package com.oplus.gallery.sharepage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.oplus.aiunit.vision.a7k;
import com.oplus.aiunit.vision.b7k;
import com.oplus.aiunit.vision.c2n;
import com.oplus.aiunit.vision.c7k;
import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.d1m;
import com.oplus.aiunit.vision.d7k;
import com.oplus.aiunit.vision.e7k;
import com.oplus.aiunit.vision.exk;
import com.oplus.aiunit.vision.f7k;
import com.oplus.aiunit.vision.h6j;
import com.oplus.aiunit.vision.i5m;
import com.oplus.aiunit.vision.i7k;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.lg2;
import com.oplus.aiunit.vision.npd;
import com.oplus.aiunit.vision.nrj;
import com.oplus.aiunit.vision.q15;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.ra3;
import com.oplus.aiunit.vision.rd5;
import com.oplus.aiunit.vision.t0d;
import com.oplus.aiunit.vision.t1c;
import com.oplus.aiunit.vision.tv7;
import com.oplus.aiunit.vision.u8b;
import com.oplus.aiunit.vision.vbb;
import com.oplus.aiunit.vision.vlc;
import com.oplus.aiunit.vision.vxd;
import com.oplus.aiunit.vision.w65;
import com.oplus.aiunit.vision.wod;
import com.oplus.aiunit.vision.wv5;
import com.oplus.aiunit.vision.xod;
import com.oplus.aiunit.vision.z6k;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.viewmodel.AlbumViewModel;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.sharepage.widget.ShareGalleryRecyclerAdapter;
import com.oplus.gallery.sharepage.widget.ShareGalleryRecyclerView;
import com.support.appcompat.R$attr;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: ShareGalleryAdapter.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0006\u0003\u0004\u0005\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/sharepage/ShareGalleryAdapter;", "Lcom/oplus/gallery/sharepage/widget/ShareGalleryRecyclerAdapter;", "Lcom/oplus/gallery/sharepage/ShareGalleryAdapter$ItemViewHolder;", com.baidu.mapauto.auth.net.a.b, "ItemViewHolder", "b", "OliveType", "c", "d", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nShareGalleryAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareGalleryAdapter.kt\ncom/oplus/gallery/sharepage/ShareGalleryAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1045:1\n1#2:1046\n1045#3:1047\n1855#3,2:1048\n*S KotlinDebug\n*F\n+ 1 ShareGalleryAdapter.kt\ncom/oplus/gallery/sharepage/ShareGalleryAdapter\n*L\n457#1:1047\n458#1:1048,2\n*E\n"})
/* loaded from: classes10.dex */
public final class ShareGalleryAdapter extends ShareGalleryRecyclerAdapter<ItemViewHolder> {
    public final LifecycleCoroutineScope c;
    public final nrj d;
    public final Function2<Integer, Integer, Unit> e;
    public final float f;
    public Drawable h;
    public i7k k;
    public int o;
    public final LinkedHashMap g = new LinkedHashMap();
    public final ArrayList i = new ArrayList();
    public c j = new lg2();
    public boolean l = true;
    public final Lazy m = LazyKt.lazy(e7k.INSTANCE);
    public final ArrayList n = new ArrayList();
    public final Lazy p = LazyKt.lazy(f7k.INSTANCE);
    public final ShareGalleryAdapter$scrollListener$1 q = new ShareGalleryAdapter$scrollListener$1(this);
    public final d r = new d(IntRange.Companion.getEMPTY(), CollectionsKt.emptyList());

    /* compiled from: ShareGalleryAdapter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/sharepage/ShareGalleryAdapter$ItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    @VisibleForTesting(otherwise = 2)
    @SourceDebugExtension({"SMAP\nShareGalleryAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareGalleryAdapter.kt\ncom/oplus/gallery/sharepage/ShareGalleryAdapter$ItemViewHolder\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n1#1,1045:1\n68#2,4:1046\n40#2:1050\n56#2:1051\n75#2:1052\n1#3:1053\n95#4,14:1054\n*S KotlinDebug\n*F\n+ 1 ShareGalleryAdapter.kt\ncom/oplus/gallery/sharepage/ShareGalleryAdapter$ItemViewHolder\n*L\n543#1:1046,4\n543#1:1050\n543#1:1051\n543#1:1052\n724#1:1054,14\n*E\n"})
    /* loaded from: classes10.dex */
    public final class ItemViewHolder extends RecyclerView.ViewHolder {
        public static final /* synthetic */ int i = 0;

        /* renamed from: a  reason: collision with root package name */
        public final ImageView f15465a;
        public final CheckBox b;
        public final ImageView c;
        public final AppCompatTextView d;
        public final LinearLayout e;
        public final ImageView f;
        public final TextView g;
        public final /* synthetic */ ShareGalleryAdapter h;

        /* compiled from: ShareGalleryAdapter.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f15466a;

            static {
                int[] iArr = new int[OliveType.values().length];
                try {
                    iArr[OliveType.OLIVE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[OliveType.OLIVE_4K.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f15466a = iArr;
            }
        }

        /* compiled from: ShareGalleryAdapter.kt */
        @DebugMetadata(c = "com.oplus.gallery.sharepage.ShareGalleryAdapter$ItemViewHolder$showOliveIcon$1$2$1", f = "ShareGalleryAdapter.kt", i = {}, l = {665}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $filePath;
            int label;
            final /* synthetic */ ShareGalleryAdapter this$0;
            final /* synthetic */ ItemViewHolder this$1;

            /* compiled from: ShareGalleryAdapter.kt */
            @DebugMetadata(c = "com.oplus.gallery.sharepage.ShareGalleryAdapter$ItemViewHolder$showOliveIcon$1$2$1$1", f = "ShareGalleryAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* loaded from: classes10.dex */
            public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ npd $decode;
                final /* synthetic */ String $filePath;
                final /* synthetic */ boolean $oliveEnable;
                int label;
                final /* synthetic */ ShareGalleryAdapter this$0;
                final /* synthetic */ ItemViewHolder this$1;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public a(ShareGalleryAdapter shareGalleryAdapter, String str, boolean z, npd npd, ItemViewHolder itemViewHolder, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.this$0 = shareGalleryAdapter;
                    this.$filePath = str;
                    this.$oliveEnable = z;
                    this.$decode = npd;
                    this.this$1 = itemViewHolder;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new a(this.this$0, this.$filePath, this.$oliveEnable, this.$decode, this.this$1, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.this$0.g.put(this.$filePath, new vxd(true, this.$oliveEnable));
                        Drawable drawable = null;
                        kg8.e("ShareGalleryAdapter", "getMediaTypeData:decode->" + this.$decode, null);
                        ImageView imageView = this.this$1.f;
                        boolean z = this.$oliveEnable;
                        ShareGalleryAdapter shareGalleryAdapter = this.this$0;
                        if (z) {
                            i7k i7k = shareGalleryAdapter.k;
                            if (i7k != null) {
                                drawable = i7k.b;
                            }
                        } else {
                            i7k i7k2 = shareGalleryAdapter.k;
                            if (i7k2 != null) {
                                drawable = i7k2.c;
                            }
                        }
                        imageView.setImageDrawable(drawable);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, ShareGalleryAdapter shareGalleryAdapter, ItemViewHolder itemViewHolder, Continuation<? super b> continuation) {
                super(2, continuation);
                this.$filePath = str;
                this.this$0 = shareGalleryAdapter;
                this.this$1 = itemViewHolder;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.$filePath, this.this$0, this.this$1, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                boolean z;
                Boolean bool;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    int i2 = wod.b;
                    String str = this.$filePath;
                    Intrinsics.checkNotNullParameter(str, "filePath");
                    npd b = new xod(new tv7(str)).b();
                    if (b == null || (bool = b.c) == null) {
                        z = true;
                    } else {
                        z = bool.booleanValue();
                    }
                    MainCoroutineDispatcher main = Dispatchers.getMain();
                    a aVar = new a(this.this$0, this.$filePath, z, b, this.this$1, null);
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
                return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public ItemViewHolder(ShareGalleryAdapter shareGalleryAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.h = shareGalleryAdapter;
            View findViewById = view.findViewById(R$id.picture);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            this.f15465a = (ImageView) findViewById;
            View findViewById2 = view.findViewById(R$id.checkbox);
            Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
            this.b = (CheckBox) findViewById2;
            View findViewById3 = view.findViewById(R$id.image_favorites);
            Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
            this.c = (ImageView) findViewById3;
            View findViewById4 = view.findViewById(R$id.tv_duration);
            Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
            this.d = (AppCompatTextView) findViewById4;
            View findViewById5 = view.findViewById(R$id.share_olive_layout);
            Intrinsics.checkNotNullExpressionValue(findViewById5, "findViewById(...)");
            this.e = (LinearLayout) findViewById5;
            View findViewById6 = view.findViewById(R$id.olive_photo_icon_tag);
            Intrinsics.checkNotNullExpressionValue(findViewById6, "findViewById(...)");
            this.f = (ImageView) findViewById6;
            View findViewById7 = view.findViewById(R$id.olive_photo_textview);
            Intrinsics.checkNotNullExpressionValue(findViewById7, "findViewById(...)");
            this.g = (TextView) findViewById7;
        }

        public static void E(ItemViewHolder itemViewHolder, Drawable drawable, float f, boolean z, int i2) {
            int i3;
            int i4;
            boolean z2;
            h6j h6j;
            h6j h6j2;
            Drawable drawable2;
            BitmapDrawable bitmapDrawable;
            Drawable drawable3;
            Drawable newDrawable;
            Bitmap bitmap;
            if ((i2 & 1) != 0) {
                drawable = itemViewHolder.h.h;
            }
            if ((i2 & 2) != 0) {
                f = 0.55744684f;
            }
            if ((i2 & 4) != 0) {
                z = false;
            }
            ViewGroup.LayoutParams layoutParams = itemViewHolder.itemView.getLayoutParams();
            ShareGalleryAdapter shareGalleryAdapter = itemViewHolder.h;
            ShareGalleryRecyclerView shareGalleryRecyclerView = shareGalleryAdapter.f15505a;
            if (shareGalleryRecyclerView != null) {
                i3 = shareGalleryRecyclerView.getHeight();
            } else {
                i3 = 0;
            }
            if (i3 == 0) {
                i4 = 360;
            } else {
                i4 = (int) (((float) i3) * f);
            }
            ImageView imageView = itemViewHolder.f15465a;
            int maxWidth = imageView.getMaxWidth();
            int minimumWidth = imageView.getMinimumWidth();
            if (i4 != layoutParams.width) {
                if (i4 >= maxWidth) {
                    layoutParams.width = maxWidth;
                } else if (i4 <= minimumWidth) {
                    layoutParams.width = minimumWidth;
                } else {
                    layoutParams.width = i4;
                }
                itemViewHolder.itemView.setLayoutParams(layoutParams);
            }
            View view = itemViewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            if (!ViewCompat.isLaidOut(view) || view.isLayoutRequested()) {
                view.addOnLayoutChangeListener(new a7k(itemViewHolder));
            } else {
                itemViewHolder.D();
            }
            Drawable drawable4 = null;
            if (z) {
                imageView.setImageDrawable(null);
                kg8.e("ShareGalleryAdapter", "[setImage] position: " + itemViewHolder.getLayoutPosition() + " isRecycle, reset drawable", null);
            } else if (!Intrinsics.areEqual(imageView.getDrawable(), drawable)) {
                boolean areEqual = Intrinsics.areEqual(imageView.getDrawable(), shareGalleryAdapter.h);
                boolean z3 = true;
                if (drawable == null || !wv5.c(drawable)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    kg8.s("ShareGalleryAdapter", 3, null, b.INSTANCE, 4);
                    return;
                }
                if (!Intrinsics.areEqual(drawable, shareGalleryAdapter.h)) {
                    boolean z4 = drawable instanceof h6j;
                    if (z4) {
                        h6j = (h6j) drawable;
                    } else {
                        h6j = null;
                    }
                    if (h6j != null) {
                        h6j.c(shareGalleryAdapter.f);
                    }
                    if (z4) {
                        h6j2 = (h6j) drawable;
                    } else {
                        h6j2 = null;
                    }
                    if (h6j2 != null) {
                        drawable2 = h6j2.h;
                    } else {
                        drawable2 = null;
                    }
                    if (drawable2 instanceof BitmapDrawable) {
                        bitmapDrawable = (BitmapDrawable) drawable2;
                    } else {
                        bitmapDrawable = null;
                    }
                    if (!(bitmapDrawable == null || (bitmap = bitmapDrawable.getBitmap()) == null)) {
                        if (!bitmap.isRecycled()) {
                            bitmap.prepareToDraw();
                        } else {
                            kg8.s("ShareGalleryAdapter", 3, null, c.INSTANCE, 4);
                        }
                    }
                    CheckBox checkBox = itemViewHolder.b;
                    checkBox.setVisibility(0);
                    i7k i7k = shareGalleryAdapter.k;
                    if (!(i7k == null || (drawable3 = i7k.d) == null)) {
                        if (shareGalleryAdapter.l) {
                            shareGalleryAdapter.l = false;
                        } else {
                            Drawable.ConstantState constantState = drawable3.getConstantState();
                            if (constantState == null || (newDrawable = constantState.newDrawable()) == null) {
                                drawable3 = null;
                            } else {
                                drawable3 = DrawableCompat.wrap(newDrawable).mutate();
                            }
                        }
                        checkBox.setBackground(drawable3);
                    }
                }
                imageView.setImageDrawable(drawable);
                if (!areEqual || Intrinsics.areEqual(drawable, shareGalleryAdapter.h)) {
                    z3 = false;
                }
                if (z3) {
                    drawable4 = drawable;
                }
                if (drawable4 != null && !((Boolean) shareGalleryAdapter.m.getValue()).booleanValue()) {
                    e eVar = new e(itemViewHolder, shareGalleryAdapter, drawable4);
                    ValueAnimator ofInt = ValueAnimator.ofInt(0, 255);
                    ofInt.setDuration(250L);
                    ofInt.setInterpolator(i5m.f5359a);
                    ofInt.addUpdateListener(new z6k(eVar, ofInt));
                    Intrinsics.checkNotNull(ofInt);
                    ofInt.addListener(new b7k(eVar));
                    ofInt.start();
                }
                kg8.i("ShareGalleryAdapter", new d(itemViewHolder, drawable, itemViewHolder.h, i3, i4), 2);
            }
        }

        public final void D() {
            int i2;
            ShareGalleryAdapter shareGalleryAdapter = this.h;
            ShareGalleryRecyclerView shareGalleryRecyclerView = shareGalleryAdapter.f15505a;
            if (shareGalleryRecyclerView != null) {
                CheckBox checkBox = this.b;
                ViewGroup.LayoutParams layoutParams = checkBox.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                ShareGalleryRecyclerView shareGalleryRecyclerView2 = shareGalleryAdapter.f15505a;
                int i3 = 0;
                if (shareGalleryRecyclerView2 != null) {
                    i2 = shareGalleryRecyclerView2.getScrollX();
                } else {
                    i2 = 0;
                }
                int width = (this.itemView.getWidth() - checkBox.getWidth()) - (marginLayoutParams.bottomMargin * 2);
                boolean z = true;
                if (checkBox.getLayoutDirection() != 1) {
                    z = false;
                }
                if (z && this.itemView.getLeft() < shareGalleryRecyclerView.getLeft()) {
                    i3 = RangesKt.coerceAtLeast((this.itemView.getLeft() - shareGalleryRecyclerView.getLeft()) - i2, -width);
                } else if (!z && this.itemView.getRight() > shareGalleryRecyclerView.getRight()) {
                    i3 = RangesKt.coerceAtMost((this.itemView.getRight() - shareGalleryRecyclerView.getRight()) - i2, width);
                }
                checkBox.setTranslationX(-((float) i3));
            }
        }

        public final void F(b bVar) {
            ImageView imageView = this.c;
            int i2 = 8;
            Drawable drawable = null;
            if (bVar == null) {
                G(null, null);
                imageView.setVisibility(8);
                H(false);
                return;
            }
            if (bVar.b) {
                i2 = 0;
            }
            imageView.setVisibility(i2);
            G(bVar.e, bVar.f);
            int i3 = bVar.c;
            if (i3 == 1) {
                H(false);
            } else if (i3 != 3) {
                H(false);
            } else {
                long j = bVar.d;
                if (j > 0) {
                    H(true);
                    String c = exk.c(j);
                    i7k i7k = this.h.k;
                    if (i7k != null) {
                        drawable = i7k.f5378a;
                    }
                    AppCompatTextView appCompatTextView = this.d;
                    appCompatTextView.setBackground(drawable);
                    appCompatTextView.setText(c);
                    return;
                }
                H(false);
            }
        }

        /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(wrap: java.lang.Object : ?: CAST (java.lang.Object) (wrap: java.lang.CharSequence : 0x002e: INVOKE  (r6v2 java.lang.CharSequence A[REMOVE]) = 
          (r12v8 android.content.Context)
          (wrap: int : 0x002c: SGET  (r6v1 int A[REMOVE]) =  com.oplus.gallery.basebiz.R$string.base_4k int)
         type: VIRTUAL call: android.content.Context.getText(int):java.lang.CharSequence)), (' ' char), (wrap: java.lang.Object : ?: CAST (java.lang.Object) (wrap: java.lang.CharSequence : 0x003c: INVOKE  (r12v9 java.lang.CharSequence A[REMOVE]) = 
          (r12v8 android.content.Context)
          (wrap: int : 0x003a: SGET  (r6v4 int A[REMOVE]) =  com.oplus.gallery.sharepage.R$string.share_olive_title int)
         type: VIRTUAL call: android.content.Context.getText(int):java.lang.CharSequence))] */
        public final void G(OliveType oliveType, String str) {
            boolean z;
            int i2 = 0;
            if (oliveType != null) {
                z = true;
            } else {
                z = false;
            }
            if (oliveType != null) {
                TextView textView = this.g;
                if (textView.getTag() != oliveType) {
                    textView.setTag(oliveType);
                    int i3 = a.f15466a[oliveType.ordinal()];
                    if (i3 == 1) {
                        textView.setText(textView.getContext().getText(R$string.share_olive_title));
                    } else if (i3 == 2) {
                        Context context = textView.getContext();
                        StringBuilder sb = new StringBuilder();
                        sb.append((Object) context.getText(R$string.base_4k));
                        sb.append(' ');
                        sb.append((Object) context.getText(R$string.share_olive_title));
                        textView.setText(sb.toString());
                    }
                }
            }
            ShareGalleryAdapter shareGalleryAdapter = this.h;
            if (!z || !((Boolean) shareGalleryAdapter.p.getValue()).booleanValue()) {
                i2 = 8;
            }
            this.e.setVisibility(i2);
            if (z && str != null) {
                vxd vxd = (vxd) shareGalleryAdapter.g.get(str);
                Drawable drawable = null;
                if (vxd != null) {
                    if (vxd.b) {
                        i7k i7k = shareGalleryAdapter.k;
                        if (i7k != null) {
                            drawable = i7k.b;
                        }
                    } else {
                        i7k i7k2 = shareGalleryAdapter.k;
                        if (i7k2 != null) {
                            drawable = i7k2.c;
                        }
                    }
                    this.f.setImageDrawable(drawable);
                    return;
                }
                shareGalleryAdapter.g.put(str, new vxd(true, 2));
                Job unused = BuildersKt__Builders_commonKt.launch$default(shareGalleryAdapter.c, Dispatchers.getIO(), null, new b(str, shareGalleryAdapter, this, null), 2, null);
            }
        }

        public final void H(boolean z) {
            int i2;
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            this.d.setVisibility(i2);
        }
    }

    /* compiled from: ShareGalleryAdapter.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/sharepage/ShareGalleryAdapter$OliveType;", "", "(Ljava/lang/String;I)V", "OLIVE", "OLIVE_4K", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes10.dex */
    public static final class OliveType extends Enum<OliveType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ OliveType[] $VALUES;
        public static final OliveType OLIVE = new OliveType("OLIVE", 0);
        public static final OliveType OLIVE_4K = new OliveType("OLIVE_4K", 1);

        private static final /* synthetic */ OliveType[] $values() {
            return new OliveType[]{OLIVE, OLIVE_4K};
        }

        static {
            OliveType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private OliveType(String str, int i) {
        }

        public static EnumEntries<OliveType> getEntries() {
            return $ENTRIES;
        }

        public static OliveType valueOf(String str) {
            return (OliveType) Enum.valueOf(OliveType.class, str);
        }

        public static OliveType[] values() {
            return (OliveType[]) $VALUES.clone();
        }
    }

    /* compiled from: ShareGalleryAdapter.kt */
    @VisibleForTesting(otherwise = 2)
    @SourceDebugExtension({"SMAP\nShareGalleryAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareGalleryAdapter.kt\ncom/oplus/gallery/sharepage/ShareGalleryAdapter$BindDataRequest\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1045:1\n1#2:1046\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f15467a;
        public final nrj b;
        public final ItemViewHolder c;

        /* compiled from: ShareGalleryAdapter.kt */
        /* renamed from: com.oplus.gallery.sharepage.ShareGalleryAdapter$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C1000a extends Lambda implements Function0<String> {
            final /* synthetic */ a this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C1000a(a aVar) {
                super(0);
                this.this$0 = aVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "consume: not valid, position=" + this.this$0.f15467a + ", layoutPosition=" + this.this$0.c.getLayoutPosition();
            }
        }

        /* compiled from: ShareGalleryAdapter.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function1<Drawable, Unit> {
            final /* synthetic */ float $aspectRatio;
            final /* synthetic */ b $mediaTypeData;
            final /* synthetic */ vbb $viewData;
            final /* synthetic */ a this$0;

            /* compiled from: ShareGalleryAdapter.kt */
            /* renamed from: com.oplus.gallery.sharepage.ShareGalleryAdapter$a$b$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C1001a extends Lambda implements Function0<String> {
                final /* synthetic */ String $bindViewDataId;
                final /* synthetic */ String $currentViewDataId;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C1001a(String str, String str2) {
                    super(0);
                    this.$currentViewDataId = str;
                    this.$bindViewDataId = str2;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "consume: ids are different. currentViewDataId=" + this.$currentViewDataId + ", bindViewDataId=" + this.$bindViewDataId;
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(vbb vbb, a aVar, float f, b bVar) {
                super(1);
                this.$viewData = vbb;
                this.this$0 = aVar;
                this.$aspectRatio = f;
                this.$mediaTypeData = bVar;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
                invoke(drawable);
                return Unit.INSTANCE;
            }

            public final void invoke(Drawable drawable) {
                String id = this.$viewData.getId();
                Object tag = this.this$0.c.itemView.getTag();
                String str = tag instanceof String ? (String) tag : null;
                if (Intrinsics.areEqual(str, id)) {
                    ItemViewHolder.E(this.this$0.c, drawable, this.$aspectRatio, false, 4);
                    this.this$0.c.F(this.$mediaTypeData);
                    return;
                }
                kg8.c("ShareGalleryAdapter", 3, new C1001a(id, str));
            }
        }

        /* compiled from: ShareGalleryAdapter.kt */
        /* loaded from: classes10.dex */
        public static final class c extends Lambda implements Function0<String> {
            final /* synthetic */ a this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(a aVar) {
                super(0);
                this.this$0 = aVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return cic.a(new StringBuilder("[BindDataRequest] consume fail, position: "), this.this$0.f15467a, ". thumbnailTask.content is null!");
            }
        }

        /* compiled from: ShareGalleryAdapter.kt */
        /* loaded from: classes10.dex */
        public static final class d extends Lambda implements Function0<String> {
            final /* synthetic */ a this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(a aVar) {
                super(0);
                this.this$0 = aVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return cic.a(new StringBuilder("[BindDataRequest] consume fail, position: "), this.this$0.f15467a, ". thumbnailTask is null!");
            }
        }

        public a(LifecycleCoroutineScope lifecycleCoroutineScope, int i, nrj nrj, ItemViewHolder itemViewHolder) {
            Intrinsics.checkNotNullParameter(lifecycleCoroutineScope, "lifecycleScope");
            Intrinsics.checkNotNullParameter(nrj, "selection");
            Intrinsics.checkNotNullParameter(itemViewHolder, "viewHolder");
            this.f15467a = i;
            this.b = nrj;
            this.c = itemViewHolder;
        }

        public final void a(vbb vbb) {
            boolean z;
            boolean z2;
            Size size;
            int i;
            Unit unit;
            int i2;
            OliveType oliveType;
            Unit unit2;
            OliveType oliveType2;
            int i3;
            Intrinsics.checkNotNullParameter(vbb, "viewData");
            ItemViewHolder itemViewHolder = this.c;
            int layoutPosition = itemViewHolder.getLayoutPosition();
            int i4 = this.f15467a;
            if (i4 == layoutPosition) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                kg8.c("ShareGalleryAdapter", 3, new C1000a(this));
                return;
            }
            itemViewHolder.itemView.setTag(vbb.getId());
            Intrinsics.checkNotNullParameter(vbb, "<this>");
            ExtraMap extraMap = vbb.e;
            if (ExtraMap.getInt$default(extraMap, "mediaRotation", 0, 2, null) % 180 != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            int int$default = ExtraMap.getInt$default(extraMap, "width", 0, 2, null);
            int int$default2 = ExtraMap.getInt$default(extraMap, "height", 0, 2, null);
            if (int$default > 0 || int$default2 > 0) {
                if (z2) {
                    i3 = int$default2;
                } else {
                    i3 = int$default;
                }
                if (!z2) {
                    int$default = int$default2;
                }
                size = new Size(i3, int$default);
            } else {
                size = new Size(720, 720);
            }
            float coerceIn = RangesKt.coerceIn(((float) size.getWidth()) / ((float) RangesKt.coerceAtLeast(size.getHeight(), 1)), 0.15319149f, 1.3787234f);
            com.oplus.gallery.basebiz.task.a aVar = vbb.d;
            if (aVar != null) {
                itemViewHolder.b.setChecked(this.b.isItemSelected(i4));
                qlc qlc = aVar.l;
                boolean h = t0d.h(qlc.H());
                boolean U = qlc.U();
                int G = qlc.G();
                long t = (long) qlc.t();
                if (!vlc.r(qlc)) {
                    oliveType = null;
                } else {
                    if (vlc.o(qlc)) {
                        oliveType2 = OliveType.OLIVE_4K;
                    } else {
                        oliveType2 = OliveType.OLIVE;
                    }
                    oliveType = oliveType2;
                }
                String w = qlc.w();
                Intrinsics.checkNotNullExpressionValue(w, "getFilePath(...)");
                b bVar = new b(h, U, G, t, oliveType, w);
                aVar.e = new b(vbb, this, coerceIn, bVar);
                Drawable d2 = aVar.d();
                if (d2 != null) {
                    ItemViewHolder.E(itemViewHolder, d2, coerceIn, false, 4);
                    itemViewHolder.F(bVar);
                    unit2 = Unit.INSTANCE;
                } else {
                    unit2 = null;
                }
                if (unit2 == null) {
                    i2 = 5;
                    ItemViewHolder.E(itemViewHolder, null, coerceIn, false, 5);
                    itemViewHolder.F(null);
                    i = 2;
                    kg8.P("ShareGalleryAdapter", null, new c(this), 2);
                } else {
                    i2 = 5;
                    i = 2;
                }
                unit = Unit.INSTANCE;
            } else {
                i = 2;
                i2 = 5;
                unit = null;
            }
            if (unit == null) {
                ItemViewHolder.E(itemViewHolder, null, coerceIn, false, i2);
                itemViewHolder.F(null);
                kg8.P("ShareGalleryAdapter", null, new d(this), i);
            }
        }
    }

    /* compiled from: ShareGalleryAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f15468a;
        public final boolean b;
        public final int c;
        public final long d;
        public final OliveType e;
        public final String f;

        public b(boolean z, boolean z2, int i, long j, OliveType oliveType, String str) {
            Intrinsics.checkNotNullParameter(str, "filePath");
            this.f15468a = z;
            this.b = z2;
            this.c = i;
            this.d = j;
            this.e = oliveType;
            this.f = str;
        }

        public final boolean equals(Object obj) {
            b bVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && this.f15468a == (bVar = (b) obj).f15468a && this.b == bVar.b && this.c == bVar.c && this.d == bVar.d && this.e == bVar.e && Intrinsics.areEqual(this.f, bVar.f)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int a2 = u8b.a(this.d, l65.a(this.c, rd5.a(this.b, Boolean.hashCode(this.f15468a) * 31, 31), 31), 31);
            OliveType oliveType = this.e;
            if (oliveType == null) {
                i = 0;
            } else {
                i = oliveType.hashCode();
            }
            return this.f.hashCode() + ((a2 + i) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("MediaTypeData(isGif=");
            sb.append(this.f15468a);
            sb.append(", isFavorites=");
            sb.append(this.b);
            sb.append(", mediaType=");
            sb.append(this.c);
            sb.append(", durationInSec=");
            sb.append(this.d);
            sb.append(", oliveType=");
            sb.append(this.e);
            sb.append(", filePath=");
            return q15.a(sb, this.f, ')');
        }
    }

    /* compiled from: ShareGalleryAdapter.kt */
    /* loaded from: classes10.dex */
    public interface c {
        void a(View view);
    }

    /* compiled from: ShareGalleryAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class d {
        public IntRange b;
        public List<? extends vbb> c;

        /* renamed from: a  reason: collision with root package name */
        public int f15469a = 0;
        public int d = 0;

        /* compiled from: ShareGalleryAdapter.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[SourceData.get] activeRange is invalid";
            }
        }

        /* compiled from: ShareGalleryAdapter.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ int $position;
            final /* synthetic */ d this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i, d dVar) {
                super(0);
                this.$position = i;
                this.this$0 = dVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[SourceData.get] " + this.$position + " is not in " + this.this$0.b;
            }
        }

        public d(IntRange intRange, List list) {
            Intrinsics.checkNotNullParameter(intRange, "activeRange");
            Intrinsics.checkNotNullParameter(list, "activeData");
            this.b = intRange;
            this.c = list;
        }

        public final vbb a(int i) {
            if (w65.j(this.b)) {
                kg8.H("ShareGalleryAdapter", 3, a.INSTANCE);
                return null;
            } else if (this.b.contains(i)) {
                return (vbb) this.c.get(i % RangesKt.coerceAtLeast(this.d, 1));
            } else {
                kg8.H("ShareGalleryAdapter", 3, new b(i, this));
                return null;
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (this.f15469a == dVar.f15469a && Intrinsics.areEqual(this.b, dVar.b) && Intrinsics.areEqual(this.c, dVar.c) && this.d == dVar.d) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode = this.b.hashCode();
            return Integer.hashCode(this.d) + ra3.a(this.c, (hashCode + (Integer.hashCode(this.f15469a) * 31)) * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("SourceData(totalCount=");
            sb.append(this.f15469a);
            sb.append(", activeRange=");
            sb.append(this.b);
            sb.append(", activeData=");
            sb.append(this.c);
            sb.append(", activeSize=");
            return kj1.a(sb, this.d, ')');
        }
    }

    public ShareGalleryAdapter(Context context, LifecycleCoroutineScope lifecycleCoroutineScope, AlbumViewModel albumViewModel, Function2 function2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleCoroutineScope, "lifecycleScope");
        Intrinsics.checkNotNullParameter(albumViewModel, "selection");
        Intrinsics.checkNotNullParameter(function2, "onVisibleRangeChanged");
        this.c = lifecycleCoroutineScope;
        this.d = albumViewModel;
        this.e = function2;
        this.f = (float) COUIContextUtil.getAttrDimens(context, R$attr.couiRoundCornerM);
    }

    public final RelativeLayout A(Context context) {
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setLayoutParams(new RecyclerView.LayoutParams(-1, -1));
        ImageView imageView = new ImageView(context);
        imageView.setId(R$id.picture);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        imageView.setOutlineProvider(new d7k(this));
        imageView.setClipToOutline(true);
        imageView.setLayoutParams(layoutParams);
        imageView.setMaxWidth(context.getResources().getDimensionPixelSize(R$dimen.gallery_recycle_view_max_width));
        imageView.setMinimumWidth(context.getResources().getDimensionPixelSize(R$dimen.gallery_recycle_view_min_width));
        imageView.setClickable(false);
        imageView.setContentDescription(null);
        imageView.setFocusable(false);
        imageView.setForceDarkAllowed(false);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        relativeLayout.addView(imageView);
        CheckBox checkBox = new CheckBox(context, null, 0);
        checkBox.setId(R$id.checkbox);
        Resources resources = checkBox.getResources();
        int i = R$dimen.main_resolver_img_item_checkbox_wh;
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(resources.getDimensionPixelSize(i), checkBox.getResources().getDimensionPixelSize(i));
        layoutParams2.addRule(21);
        layoutParams2.addRule(12);
        Resources resources2 = checkBox.getResources();
        int i2 = R$dimen.main_resolver_img_item_checkbox_margin;
        layoutParams2.setMargins(0, 0, resources2.getDimensionPixelSize(i2), checkBox.getResources().getDimensionPixelSize(i2));
        checkBox.setLayoutParams(layoutParams2);
        checkBox.setButtonDrawable((Drawable) null);
        checkBox.setClickable(false);
        checkBox.setFocusable(false);
        checkBox.setForceDarkAllowed(false);
        checkBox.setVisibility(4);
        relativeLayout.addView(checkBox);
        AppCompatTextView appCompatTextView = new AppCompatTextView(context);
        appCompatTextView.setId(R$id.tv_duration);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, appCompatTextView.getResources().getDimensionPixelSize(R$dimen.main_resolver_share_tv_duration_height));
        layoutParams3.addRule(20);
        layoutParams3.addRule(12);
        layoutParams3.setMargins(appCompatTextView.getResources().getDimensionPixelSize(R$dimen.main_resolver_share_tv_duration_margin_start), 0, 0, appCompatTextView.getResources().getDimensionPixelSize(R$dimen.main_resolver_share_tv_duration_margin_bottom));
        appCompatTextView.setLayoutParams(layoutParams3);
        appCompatTextView.setGravity(17);
        appCompatTextView.setPadding(appCompatTextView.getResources().getDimensionPixelSize(R$dimen.main_resolver_share_tv_duration_padding_start), 0, appCompatTextView.getResources().getDimensionPixelSize(R$dimen.main_resolver_share_tv_duration_padding_end), 0);
        appCompatTextView.setTextColor(appCompatTextView.getResources().getColor(R$color.base_white, null));
        appCompatTextView.setTextDirection(5);
        appCompatTextView.setTypeface(c2n.b());
        appCompatTextView.setTextSize(0, appCompatTextView.getResources().getDimension(R$dimen.main_resolver_share_tv_duration_text_size));
        appCompatTextView.setVisibility(8);
        relativeLayout.addView(appCompatTextView);
        ImageView imageView2 = new ImageView(context);
        imageView2.setId(R$id.image_favorites);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(imageView2.getResources().getDimensionPixelSize(R$dimen.main_resolver_share_image_favorites_width), imageView2.getResources().getDimensionPixelSize(R$dimen.main_resolver_share_image_favorites_height));
        layoutParams4.addRule(10);
        layoutParams4.addRule(21);
        layoutParams4.setMargins(0, imageView2.getResources().getDimensionPixelSize(R$dimen.main_resolver_share_image_layout_margin_top), imageView2.getResources().getDimensionPixelSize(R$dimen.main_resolver_share_image_layout_margin_End), 0);
        imageView2.setLayoutParams(layoutParams4);
        imageView2.setContentDescription(null);
        imageView2.setImageResource(R$drawable.base_icon_albumfavorite_small);
        imageView2.setVisibility(8);
        relativeLayout.addView(imageView2);
        View inflate = LayoutInflater.from(context).inflate(R$layout.share_page_olive, (ViewGroup) relativeLayout, false);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams5.addRule(20);
        layoutParams5.addRule(10);
        Resources resources3 = inflate.getResources();
        int i3 = R$dimen.share_page_common_margin;
        layoutParams5.setMargins(resources3.getDimensionPixelSize(i3), inflate.getResources().getDimensionPixelSize(i3), 0, 0);
        inflate.setLayoutParams(layoutParams5);
        Intrinsics.checkNotNullExpressionValue(inflate, "apply(...)");
        relativeLayout.addView(inflate);
        return relativeLayout;
    }

    public final void B() {
        boolean z;
        RecyclerView.LayoutManager layoutManager;
        kg8.e("ShareGalleryAdapter", "refreshGalleryView:", null);
        ShareGalleryRecyclerView shareGalleryRecyclerView = this.f15505a;
        if (!(shareGalleryRecyclerView == null || (layoutManager = shareGalleryRecyclerView.getLayoutManager()) == null)) {
            shareGalleryRecyclerView.post(new t1c(5, layoutManager, shareGalleryRecyclerView));
        }
        ShareGalleryRecyclerView shareGalleryRecyclerView2 = this.f15505a;
        if (shareGalleryRecyclerView2 != null) {
            int centerPosition = shareGalleryRecyclerView2.getCenterPosition();
            ArrayList arrayList = this.i;
            CollectionsKt.sortWith(arrayList, new c7k(centerPosition));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                a aVar = (a) it.next();
                int layoutPosition = aVar.c.getLayoutPosition();
                int i = aVar.f15467a;
                if (i == layoutPosition) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    it.remove();
                } else {
                    vbb a2 = this.r.a(i);
                    if (a2 != null) {
                        it.remove();
                        aVar.a(a2);
                    }
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.r.f15469a;
    }

    @Override // com.oplus.gallery.sharepage.widget.ShareGalleryRecyclerAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        recyclerView.addOnScrollListener(this.q);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Unit unit;
        float f;
        ItemViewHolder itemViewHolder = (ItemViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(itemViewHolder, "holder");
        a aVar = new a(this.c, i, this.d, itemViewHolder);
        vbb a2 = this.r.a(i);
        if (a2 != null) {
            aVar.a(a2);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            this.i.add(aVar);
            ShareGalleryRecyclerView shareGalleryRecyclerView = this.f15505a;
            if (shareGalleryRecyclerView != null) {
                if (shareGalleryRecyclerView.getHeight() == 0 || shareGalleryRecyclerView.getWidth() == 0) {
                    f = 0.55744684f;
                } else {
                    f = ((float) shareGalleryRecyclerView.getWidth()) / ((float) shareGalleryRecyclerView.getHeight());
                }
                ItemViewHolder.E(itemViewHolder, this.h, f, false, 4);
                itemViewHolder.F(null);
            }
            kg8.i("ShareGalleryAdapter", new g(i), 2);
        }
        itemViewHolder.itemView.setOnClickListener(new d1m(this, itemViewHolder, 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        ArrayList arrayList = this.n;
        int i2 = this.o;
        this.o = i2 + 1;
        View view = (View) CollectionsKt.getOrNull(arrayList, i2);
        if (view == null) {
            Context context = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            view = A(context);
        }
        return new ItemViewHolder(this, view);
    }

    @Override // com.oplus.gallery.sharepage.widget.ShareGalleryRecyclerAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        recyclerView.removeOnScrollListener(this.q);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        ItemViewHolder itemViewHolder = (ItemViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(itemViewHolder, "holder");
        super.onViewRecycled(itemViewHolder);
        ItemViewHolder.E(itemViewHolder, this.h, 0.0f, true, 2);
        itemViewHolder.F(null);
        itemViewHolder.b.setChecked(false);
    }

    public final String toString() {
        return super.toString() + "data.size = " + this.r.f15469a;
    }
}
