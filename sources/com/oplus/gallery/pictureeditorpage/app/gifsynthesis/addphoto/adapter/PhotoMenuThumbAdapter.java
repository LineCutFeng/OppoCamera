package com.oplus.gallery.pictureeditorpage.app.gifsynthesis.addphoto.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.theme.COUIThemeUtils;
import com.oplus.aiunit.vision.dxf;
import com.oplus.aiunit.vision.pkm;
import com.oplus.aiunit.vision.qn6;
import com.oplus.aiunit.vision.rga;
import com.oplus.aiunit.vision.weg;
import com.oplus.aiunit.vision.zt1;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorViewAlphaAnimViewHolder;
import com.oplus.gallery.foundation.ui.R$attr;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.addphoto.adapter.PhotoMenuThumbAdapter;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.addphoto.adapter.PhotoMenuThumbAdapter$onCreateViewHolder$holder$1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoMenuThumbAdapter.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/app/gifsynthesis/addphoto/adapter/PhotoMenuThumbAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/oplus/gallery/business_lib/template/editor/adapter/EditorViewAlphaAnimViewHolder;", "Lcom/oplus/aiunit/vision/pkm;", "Lcom/oplus/aiunit/vision/rga;", com.baidu.mapauto.auth.net.a.b, "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoMenuThumbAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoMenuThumbAdapter.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/addphoto/adapter/PhotoMenuThumbAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,446:1\n1#2:447\n1549#3:448\n1620#3,3:449\n1549#3:452\n1620#3,3:453\n1864#3,3:456\n1864#3,3:459\n1549#3:462\n1620#3,3:463\n1549#3:466\n1620#3,3:467\n1855#3:470\n1549#3:471\n1620#3,3:472\n1856#3:475\n*S KotlinDebug\n*F\n+ 1 PhotoMenuThumbAdapter.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/addphoto/adapter/PhotoMenuThumbAdapter\n*L\n304#1:448\n304#1:449,3\n305#1:452\n305#1:453,3\n310#1:456,3\n315#1:459,3\n319#1:462\n319#1:463,3\n328#1:466\n328#1:467,3\n370#1:470\n372#1:471\n372#1:472,3\n370#1:475\n*E\n"})
/* loaded from: classes10.dex */
public final class PhotoMenuThumbAdapter extends RecyclerView.Adapter<EditorViewAlphaAnimViewHolder> implements pkm, rga {

    /* renamed from: a  reason: collision with root package name */
    public final Context f15271a;
    public final List<dxf> b;
    public final int c;
    public int d;
    public WeakReference<a> g;
    public int e = -1;
    public int f = -1;
    public Integer h = -1;
    public Integer i = -1;
    public final Lazy j = LazyKt.lazy(new weg(this));

    /* compiled from: PhotoMenuThumbAdapter.kt */
    /* loaded from: classes10.dex */
    public interface a {
        void a();

        void b();

        void c(dxf dxf);

        void d(boolean z);

        void e(boolean z);

        void f(dxf dxf);
    }

    public PhotoMenuThumbAdapter(ArrayList arrayList, Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(arrayList, "data");
        this.f15271a = context;
        this.b = arrayList;
        this.c = i;
    }

    public final void A(int i) {
        List<dxf> list = this.b;
        if (!list.isEmpty() && i <= list.size() - 1 && i >= 0) {
            B(i, list.get(i));
        }
    }

    public final void B(int i, dxf dxf) {
        a aVar;
        if (dxf.isSelectable() && !dxf.isSelected()) {
            int i2 = this.f;
            List<dxf> list = this.b;
            if (i2 != -1 && i2 < list.size()) {
                dxf dxf2 = list.get(this.f);
                if (dxf2.isSelected() && dxf2.isSelectable()) {
                    dxf2.setSelected(false);
                    notifyItemChanged(this.f);
                }
            }
            dxf.setSelected(true);
            this.f = i;
            notifyItemChanged(i);
            WeakReference<a> weakReference = this.g;
            if (weakReference != null && (aVar = weakReference.get()) != null) {
                aVar.c(list.get(this.f));
            }
        }
    }

    @Override // com.oplus.aiunit.vision.pkm
    public final void b() {
        a aVar;
        Integer num = this.h;
        if (num != null) {
            int intValue = num.intValue();
            Integer num2 = this.i;
            if (num2 != null) {
                int intValue2 = num2.intValue();
                int i = this.f;
                if (intValue == i) {
                    this.f = intValue2;
                } else if (intValue < i) {
                    if (intValue2 >= i) {
                        this.f = i - 1;
                    }
                } else if (intValue2 <= i) {
                    this.f = i + 1;
                }
            }
        }
        WeakReference<a> weakReference = this.g;
        if (!(weakReference == null || (aVar = weakReference.get()) == null)) {
            aVar.b();
        }
        this.h = -1;
        this.i = -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    @Override // com.oplus.aiunit.vision.pkm
    public final void l(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
        Integer num;
        a aVar;
        WeakReference<a> weakReference = this.g;
        if (!(weakReference == null || (aVar = weakReference.get()) == null)) {
            aVar.a();
        }
        Integer num2 = null;
        if (viewHolder != null) {
            num = Integer.valueOf(viewHolder.getAdapterPosition());
        } else {
            num = null;
        }
        if (viewHolder2 != null) {
            num2 = Integer.valueOf(viewHolder2.getAdapterPosition());
        }
        this.i = num2;
        Integer num3 = this.h;
        if (num3 != null && num3.intValue() == -1) {
            this.h = num;
        }
        if (num != null && num2 != null) {
            int intValue = num.intValue();
            List<dxf> list = this.b;
            if (intValue < list.size() && num2.intValue() < list.size()) {
                Collections.swap(list, num.intValue(), num2.intValue());
                notifyItemMoved(num.intValue(), num2.intValue());
            }
        }
    }

    @Override // com.oplus.aiunit.vision.pkm
    public final void n() {
        a aVar;
        WeakReference<a> weakReference = this.g;
        if (weakReference != null && (aVar = weakReference.get()) != null) {
            aVar.c(this.b.get(this.f));
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(EditorViewAlphaAnimViewHolder editorViewAlphaAnimViewHolder, int i) {
        int i2;
        EditorViewAlphaAnimViewHolder editorViewAlphaAnimViewHolder2 = editorViewAlphaAnimViewHolder;
        Intrinsics.checkNotNullParameter(editorViewAlphaAnimViewHolder2, "holder");
        dxf dxf = this.b.get(i);
        ((ImageView) editorViewAlphaAnimViewHolder2.itemView.findViewById(R$id.editor_image)).setImageBitmap(dxf.b);
        if (dxf.isSelected()) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        zt1.b(editorViewAlphaAnimViewHolder2, i2);
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$ViewHolder' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final EditorViewAlphaAnimViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        Context context = this.f15271a;
        View inflate = LayoutInflater.from(context).inflate(R$layout.picture_gif_editor_thumbnail_list_item, viewGroup, false);
        ImageView imageView = (ImageView) inflate.findViewById(R$id.editor_image);
        PhotoMenuThumbAdapter$onCreateViewHolder$holder$1 photoMenuThumbAdapter$onCreateViewHolder$holder$1 = new PhotoMenuThumbAdapter$onCreateViewHolder$holder$1(inflate, imageView, new qn6());
        Drawable drawable = context.getDrawable(R$drawable.picture_gif_editor_thumbnail_list_item_foreground);
        if (!(drawable == null || imageView == null)) {
            int alpha = Color.alpha(COUIThemeUtils.getThemeAttrColor(imageView.getContext(), R$attr.gColorPrimary));
            drawable.setAlpha(alpha);
            imageView.setForeground(drawable);
            photoMenuThumbAdapter$onCreateViewHolder$holder$1.v(true);
            photoMenuThumbAdapter$onCreateViewHolder$holder$1.i(photoMenuThumbAdapter$onCreateViewHolder$holder$1);
            photoMenuThumbAdapter$onCreateViewHolder$holder$1.C(0.0f);
            photoMenuThumbAdapter$onCreateViewHolder$holder$1.m(0.0f);
            photoMenuThumbAdapter$onCreateViewHolder$holder$1.s((((float) alpha) * 1.0f) / ((float) 255));
        }
        photoMenuThumbAdapter$onCreateViewHolder$holder$1.itemView.setOnClickListener(new View.OnClickListener(photoMenuThumbAdapter$onCreateViewHolder$holder$1) { // from class: com.oplus.aiunit.vision.ueg
            public final /* synthetic */ PhotoMenuThumbAdapter$onCreateViewHolder$holder$1 b;

            {
                this.b = r2;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                boolean z;
                PhotoMenuThumbAdapter photoMenuThumbAdapter = PhotoMenuThumbAdapter.this;
                Intrinsics.checkNotNullParameter(photoMenuThumbAdapter, "this$0");
                PhotoMenuThumbAdapter$onCreateViewHolder$holder$1 photoMenuThumbAdapter$onCreateViewHolder$holder$12 = this.b;
                Intrinsics.checkNotNullParameter(photoMenuThumbAdapter$onCreateViewHolder$holder$12, "$this_apply");
                int id = view.getId();
                photoMenuThumbAdapter.getClass();
                if (bc3.b(200) || id != photoMenuThumbAdapter.e) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    int position = photoMenuThumbAdapter$onCreateViewHolder$holder$12.getPosition();
                    photoMenuThumbAdapter.B(position, photoMenuThumbAdapter.b.get(position));
                    photoMenuThumbAdapter.e = id;
                }
            }
        });
        return photoMenuThumbAdapter$onCreateViewHolder$holder$1;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(EditorViewAlphaAnimViewHolder editorViewAlphaAnimViewHolder) {
        EditorViewAlphaAnimViewHolder editorViewAlphaAnimViewHolder2 = editorViewAlphaAnimViewHolder;
        Intrinsics.checkNotNullParameter(editorViewAlphaAnimViewHolder2, "holder");
        super.onViewRecycled(editorViewAlphaAnimViewHolder2);
        editorViewAlphaAnimViewHolder2.onViewRecycled(editorViewAlphaAnimViewHolder2);
    }

    @Override // com.oplus.aiunit.vision.rga
    @SuppressLint({"NotifyDataSetChanged"})
    public final void setOrientation(int i) {
        if (this.d != i) {
            this.d = i;
            notifyDataSetChanged();
        }
    }

    public final void z() {
        a aVar;
        WeakReference<a> weakReference = this.g;
        if (weakReference != null && (aVar = weakReference.get()) != null) {
            List<dxf> list = this.b;
            if (list.size() >= 50) {
                aVar.d(true);
            } else {
                aVar.d(false);
            }
            if (list.size() <= 2) {
                aVar.e(true);
            } else {
                aVar.e(false);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.pkm
    public final void r() {
    }
}
