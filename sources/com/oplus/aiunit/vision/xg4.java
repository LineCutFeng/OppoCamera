package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.NinePatch;
import android.graphics.drawable.NinePatchDrawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.oplus.gallery.cobox.solutions.SolutionType;
import com.oplus.gallery.collagepage.R$dimen;
import com.oplus.gallery.collagepage.R$drawable;
import com.oplus.gallery.collagepage.R$id;
import com.oplus.gallery.collagepage.R$layout;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CollageSolutionViewBinder.kt */
@SourceDebugExtension({"SMAP\nCollageSolutionViewBinder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageSolutionViewBinder.kt\ncom/oplus/gallery/collagepage/ui/solution/CollageSolutionViewBinder$CollageSolutionAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,489:1\n1549#2:490\n1620#2,3:491\n*S KotlinDebug\n*F\n+ 1 CollageSolutionViewBinder.kt\ncom/oplus/gallery/collagepage/ui/solution/CollageSolutionViewBinder$CollageSolutionAdapter\n*L\n260#1:490\n260#1:491,3\n*E\n"})
/* loaded from: classes8.dex */
public final class xg4 extends RecyclerView.Adapter<b> {

    /* renamed from: a  reason: collision with root package name */
    public final RecyclerView f12103a;
    public final Function1<qg4, Unit> b;
    public final Function2<Uri, Function1<? super Bitmap, Unit>, Unit> c;
    public final Function1<Uri, Unit> d;
    public final Function0<Unit> e;
    public List<qg4> f = CollectionsKt.emptyList();

    /* compiled from: CollageSolutionViewBinder.kt */
    /* loaded from: classes8.dex */
    public static final class a extends DiffUtil.Callback {

        /* renamed from: a  reason: collision with root package name */
        public final List<qg4> f12104a;
        public final List<qg4> b;

        public a(List<qg4> list, List<qg4> list2) {
            Intrinsics.checkNotNullParameter(list, "oldList");
            Intrinsics.checkNotNullParameter(list2, "newList");
            this.f12104a = list;
            this.b = list2;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public final boolean areContentsTheSame(int i, int i2) {
            qg4 qg4 = this.f12104a.get(i);
            qg4 qg42 = this.b.get(i2);
            if (qg4.f8979a != qg42.f8979a || !Intrinsics.areEqual(qg4.b, qg42.b) || !Intrinsics.areEqual(qg4.e, qg42.e)) {
                return false;
            }
            return true;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public final boolean areItemsTheSame(int i, int i2) {
            return Intrinsics.areEqual(this.f12104a.get(i).b.getId(), this.b.get(i2).b.getId());
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public final int getNewListSize() {
            return this.b.size();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public final int getOldListSize() {
            return this.f12104a.size();
        }
    }

    /* compiled from: CollageSolutionViewBinder.kt */
    /* loaded from: classes8.dex */
    public static final class b extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public final Function2<Uri, Function1<? super Bitmap, Unit>, Unit> f12105a;
        public final View b;
        public final ImageView c;
        public final View d;
        public final COUIRoundImageView e;
        public final ImageView f;
        public final ImageView g;

        /* compiled from: CollageSolutionViewBinder.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f12106a;

            static {
                int[] iArr = new int[SolutionType.values().length];
                try {
                    iArr[SolutionType.Poster.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[SolutionType.Join.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f12106a = iArr;
            }
        }

        /* compiled from: CollageSolutionViewBinder.kt */
        /* renamed from: com.oplus.aiunit.vision.xg4$b$b  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0562b extends Lambda implements Function1<Bitmap, Unit> {
            final /* synthetic */ ImageView $imageView;
            final /* synthetic */ Uri $uri;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0562b(ImageView imageView, Uri uri) {
                super(1);
                this.$imageView = imageView;
                this.$uri = uri;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
                invoke(bitmap);
                return Unit.INSTANCE;
            }

            public final void invoke(Bitmap bitmap) {
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                Object tag = this.$imageView.getTag();
                if (!Intrinsics.areEqual(tag instanceof Uri ? (Uri) tag : null, this.$uri)) {
                    return;
                }
                if (NinePatch.isNinePatchChunk(bitmap.getNinePatchChunk())) {
                    this.$imageView.setImageDrawable(new NinePatchDrawable(this.$imageView.getContext().getResources(), bitmap, bitmap.getNinePatchChunk(), null, null));
                } else {
                    this.$imageView.setImageBitmap(bitmap);
                }
            }
        }

        /* compiled from: CollageSolutionViewBinder.kt */
        /* loaded from: classes8.dex */
        public static final class c extends Lambda implements Function0<String> {
            final /* synthetic */ Throwable $e;
            final /* synthetic */ Uri $uri;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(Throwable th, Uri uri) {
                super(0);
                this.$e = th;
                this.$uri = uri;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[loadImageFromUri] error, errorMessage: " + this.$e.getMessage() + ", uri: " + this.$uri + ", suggestion: Need to check if the file exists And Is the resource loading method correct";
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function2<? super android.net.Uri, ? super kotlin.jvm.functions.Function1<? super android.graphics.Bitmap, kotlin.Unit>, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view, Function2<? super Uri, ? super Function1<? super Bitmap, Unit>, Unit> function2) {
            super(view);
            Intrinsics.checkNotNullParameter(view, MapController.ITEM_LAYER_TAG);
            Intrinsics.checkNotNullParameter(function2, "loadImage");
            this.f12105a = function2;
            this.b = view.findViewById(R$id.collage_solution_selected_bg);
            this.c = (ImageView) view.findViewById(R$id.collage_solution_image_item);
            this.d = view.findViewById(R$id.collage_solution_bg);
            this.e = (COUIRoundImageView) view.findViewById(R$id.collage_solution_poster_image_item);
            this.f = (ImageView) view.findViewById(R$id.collage_details_menu_item);
            this.g = (ImageView) view.findViewById(R$id.collage_details_menu_item_mask);
        }

        public static void D(b bVar, View view, pg4 pg4) {
            bVar.getClass();
            ah4 ah4 = new ah4(-2, view);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = ah4.invoke((ah4) Integer.valueOf(pg4.f8493a)).intValue();
            layoutParams.height = ah4.invoke((ah4) Integer.valueOf(pg4.b)).intValue();
            view.setLayoutParams(layoutParams);
        }

        public final void E(ImageView imageView, Uri uri) {
            Object obj;
            imageView.setTag(uri);
            try {
                Result.Companion companion = Result.Companion;
                this.f12105a.invoke(uri, new C0562b(imageView, uri));
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r1 = Result.m102exceptionOrNullimpl(obj);
            if (r1 != null) {
                kg8.P("CollageSolutionViewBinder", null, new c(r1, uri), 2);
            }
        }
    }

    public xg4(RecyclerView recyclerView, gh4 gh4, hh4 hh4, ih4 ih4, jh4 jh4) {
        Intrinsics.checkNotNullParameter(recyclerView, "solutionRecyclerView");
        Intrinsics.checkNotNullParameter(gh4, "onSolutionSelected");
        Intrinsics.checkNotNullParameter(hh4, "loadImage");
        Intrinsics.checkNotNullParameter(ih4, "cancelLoad");
        Intrinsics.checkNotNullParameter(jh4, "onDetailsMenuClicked");
        this.f12103a = recyclerView;
        this.b = gh4;
        this.c = hh4;
        this.d = ih4;
        this.e = jh4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f.size();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(b bVar, int i) {
        int i2;
        b bVar2 = bVar;
        Intrinsics.checkNotNullParameter(bVar2, "holder");
        qg4 qg4 = this.f.get(i);
        bh4 bh4 = new bh4(this, qg4);
        ch4 ch4 = new ch4(this);
        bVar2.getClass();
        Intrinsics.checkNotNullParameter(qg4, "data");
        Intrinsics.checkNotNullParameter(bh4, "onSolutionSelected");
        Intrinsics.checkNotNullParameter(ch4, "onDetailsMenuClicked");
        if (qg4.f8979a) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        View view = bVar2.b;
        view.setVisibility(i2);
        View view2 = bVar2.d;
        Intrinsics.checkNotNullExpressionValue(view2, "collageSolutionBg");
        b.D(bVar2, view2, qg4.c);
        Intrinsics.checkNotNullExpressionValue(view, "collageSolutionContainerSelectedBg");
        b.D(bVar2, view, qg4.d);
        bVar2.itemView.setOnClickListener(new yg4(bh4, 0));
        zg4 zg4 = new zg4(ch4, 0);
        ImageView imageView = bVar2.g;
        imageView.setOnClickListener(zg4);
        szk szk = qg4.b;
        int i3 = b.a.f12106a[szk.getType().ordinal()];
        ImageView imageView2 = bVar2.c;
        COUIRoundImageView cOUIRoundImageView = bVar2.e;
        pg4 pg4 = qg4.e;
        ImageView imageView3 = bVar2.f;
        if (i3 == 1) {
            view2.setVisibility(8);
            view.setBackgroundResource(R$drawable.collage_solution_item_selected_bg_poster);
            imageView2.setVisibility(8);
            cOUIRoundImageView.setVisibility(0);
            imageView3.setVisibility(8);
            imageView.setVisibility(8);
            Intrinsics.checkNotNullExpressionValue(cOUIRoundImageView, "collageSolutionPosterImageItem");
            b.D(bVar2, cOUIRoundImageView, pg4);
            Intrinsics.checkNotNullExpressionValue(cOUIRoundImageView, "collageSolutionPosterImageItem");
            bVar2.E(cOUIRoundImageView, szk.b());
        } else if (i3 != 2) {
            view2.setVisibility(0);
            view.setBackgroundResource(R$drawable.collage_solution_item_selected_bg);
            imageView2.setVisibility(0);
            cOUIRoundImageView.setVisibility(8);
            imageView3.setVisibility(i2);
            imageView.setVisibility(i2);
            Intrinsics.checkNotNullExpressionValue(imageView2, "collageSolutionImageItem");
            b.D(bVar2, imageView2, pg4);
            imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
            Intrinsics.checkNotNullExpressionValue(imageView2, "collageSolutionImageItem");
            bVar2.E(imageView2, szk.b());
        } else {
            view2.setVisibility(0);
            view.setBackgroundResource(R$drawable.collage_solution_item_selected_bg);
            imageView2.setVisibility(0);
            cOUIRoundImageView.setVisibility(8);
            imageView3.setVisibility(8);
            imageView.setVisibility(8);
            int dimensionPixelSize = imageView2.getContext().getResources().getDimensionPixelSize(R$dimen.collage_solution_image_item_width);
            int dimensionPixelSize2 = imageView2.getContext().getResources().getDimensionPixelSize(R$dimen.collage_solution_image_item_height);
            ViewGroup.LayoutParams layoutParams = imageView2.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = dimensionPixelSize;
                layoutParams.height = dimensionPixelSize2;
            } else {
                layoutParams = new ViewGroup.LayoutParams(dimensionPixelSize, dimensionPixelSize2);
            }
            imageView2.setLayoutParams(layoutParams);
            imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            Intrinsics.checkNotNullExpressionValue(imageView2, "collageSolutionImageItem");
            bVar2.E(imageView2, szk.b());
        }
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$ViewHolder' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final b onCreateViewHolder(ViewGroup viewGroup, int i) {
        View inflate = z63.a(viewGroup, "parent").inflate(R$layout.item_collage_solution_view, viewGroup, false);
        Intrinsics.checkNotNull(inflate);
        return new b(inflate, this.c);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(b bVar) {
        Uri uri;
        b bVar2 = bVar;
        Intrinsics.checkNotNullParameter(bVar2, "holder");
        super.onViewRecycled(bVar2);
        Object tag = bVar2.c.getTag();
        if (tag instanceof Uri) {
            uri = (Uri) tag;
        } else {
            uri = null;
        }
        if (uri != null) {
            this.d.invoke(uri);
        }
    }
}
