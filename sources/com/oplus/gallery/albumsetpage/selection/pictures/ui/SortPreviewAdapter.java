package com.oplus.gallery.albumsetpage.selection.pictures.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.dka;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.ggl;
import com.oplus.aiunit.vision.h1l;
import com.oplus.aiunit.vision.i1l;
import com.oplus.aiunit.vision.k1l;
import com.oplus.aiunit.vision.m6m;
import com.oplus.aiunit.vision.ovi;
import com.oplus.aiunit.vision.p35;
import com.oplus.aiunit.vision.pkm;
import com.oplus.aiunit.vision.pxa;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.rxi;
import com.oplus.aiunit.vision.sxi;
import com.oplus.aiunit.vision.txi;
import com.oplus.aiunit.vision.uam;
import com.oplus.aiunit.vision.vlc;
import com.oplus.aiunit.vision.yu2;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionSortPreviewFragment;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SortPreviewAdapter.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/albumsetpage/selection/pictures/ui/SortPreviewAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/oplus/gallery/albumsetpage/selection/pictures/ui/SortPreviewViewHolder;", "Lcom/oplus/aiunit/vision/pkm;", "Lcom/oplus/aiunit/vision/ovi;", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class SortPreviewAdapter extends RecyclerView.Adapter<SortPreviewViewHolder> implements pkm, ovi {

    /* renamed from: a  reason: collision with root package name */
    public final Context f13424a;
    public final p35 b;
    public List<fue> d;
    public final ArrayList c = new ArrayList();
    public final SortPreviewAdapter$diffCallback$1 e = new SortPreviewAdapter$diffCallback$1(this);
    public final Lazy f = LazyKt.lazy(new h1l(this));

    public SortPreviewAdapter(Context context, SelectionSortPreviewFragment.a aVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aVar, "dataChangeListener");
        this.f13424a = context;
        this.b = aVar;
    }

    @Override // com.oplus.aiunit.vision.pkm
    public final void b() {
        this.b.e(this.c);
    }

    @Override // com.oplus.aiunit.vision.ovi
    public final void d(fue fue) {
        Intrinsics.checkNotNullParameter(fue, "path");
        this.b.d(fue);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size();
    }

    @Override // com.oplus.aiunit.vision.pkm
    public final void l(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
        Integer num;
        Integer num2 = null;
        if (viewHolder != null) {
            num = Integer.valueOf(viewHolder.getAdapterPosition());
        } else {
            num = null;
        }
        if (viewHolder2 != null) {
            num2 = Integer.valueOf(viewHolder2.getAdapterPosition());
        }
        if (num != null && num2 != null) {
            int intValue = num.intValue();
            ArrayList arrayList = this.c;
            if (intValue < arrayList.size() && num2.intValue() < arrayList.size()) {
                Collections.swap(arrayList, num.intValue(), num2.intValue());
                notifyItemMoved(num.intValue(), num2.intValue());
            }
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, int] */
    /* JADX DEBUG: Multi-variable search result rejected for r6v6, resolved type: com.oplus.aiunit.vision.ggl */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Throwable, com.oplus.aiunit.vision.k5a, com.oplus.gallery.standard_lib.graphics.StyleData] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(SortPreviewViewHolder sortPreviewViewHolder, int i) {
        qlc qlc;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Bitmap bitmap;
        SortPreviewViewHolder sortPreviewViewHolder2 = sortPreviewViewHolder;
        Intrinsics.checkNotNullParameter(sortPreviewViewHolder2, "holder");
        k1l k1l = (k1l) this.f.getValue();
        fue fue = (fue) this.c.get(i);
        k1l.getClass();
        Intrinsics.checkNotNullParameter(sortPreviewViewHolder2, "holder");
        Intrinsics.checkNotNullParameter(fue, "path");
        MediaObject f = fue.f();
        th = 0;
        if (f instanceof qlc) {
            qlc = (qlc) f;
        } else {
            qlc = th;
        }
        int i2 = 0;
        if (qlc != null) {
            Context applicationContext = k1l.f6127a.getApplicationContext();
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(dka.class);
            } else {
                autoCloseable = th;
            }
            dka dka = (dka) autoCloseable;
            if (dka != null) {
                try {
                    sxi b = txi.b(qlc);
                    if (b != null) {
                        rxi rxi = new rxi(m6m.d(0), 0, 0, null, null, null, 62);
                        yu2.g gVar = yu2.g.b;
                        Intrinsics.checkNotNullParameter(gVar, "<set-?>");
                        rxi.g = gVar;
                        Unit unit = Unit.INSTANCE;
                        pxa a2 = dka.a.a(dka, b, rxi, th, 12);
                        if (a2 != null) {
                            bitmap = (Bitmap) a2.f8733a;
                        }
                    }
                    bitmap = th;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            } else {
                bitmap = th;
            }
            if (bitmap != null) {
                sortPreviewViewHolder2.f13426a.setImageDrawable(new ggl(k1l.d).a(bitmap, 0, th));
            }
            if (vlc.x(qlc)) {
                TextView textView = sortPreviewViewHolder2.c;
                int s = qlc.s();
                uam.k kVar = uam.f10726a;
                textView.setText(String.format(Locale.ENGLISH, "%ds", Integer.valueOf(s / 1000)));
                i2 = 0;
                sortPreviewViewHolder2.c.setVisibility(0);
            } else {
                i2 = 0;
                sortPreviewViewHolder2.c.setVisibility(8);
            }
        }
        sortPreviewViewHolder2.b.setOnClickListener(new i1l(i2, k1l, fue));
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$ViewHolder' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final SortPreviewViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        k1l k1l = (k1l) this.f.getValue();
        k1l.getClass();
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        Intrinsics.checkNotNullParameter(this, "deleteItemListener");
        View inflate = ((LayoutInflater) k1l.b.getValue()).inflate(R$layout.item_sort_preview_layout, viewGroup, false);
        k1l.c = this;
        Intrinsics.checkNotNull(inflate);
        return new SortPreviewViewHolder(inflate);
    }

    @Override // com.oplus.aiunit.vision.pkm
    public final void n() {
    }

    @Override // com.oplus.aiunit.vision.pkm
    public final void r() {
    }
}
