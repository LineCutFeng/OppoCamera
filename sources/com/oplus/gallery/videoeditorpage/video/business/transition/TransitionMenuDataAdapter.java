package com.oplus.gallery.videoeditorpage.video.business.transition;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.content.res.AppCompatResources;
import com.bumptech.glide.a;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.oplus.aiunit.vision.a28;
import com.oplus.aiunit.vision.aua;
import com.oplus.aiunit.vision.cl5;
import com.oplus.aiunit.vision.fvi;
import com.oplus.aiunit.vision.hua;
import com.oplus.aiunit.vision.hyl;
import com.oplus.aiunit.vision.k03;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.qui;
import com.oplus.aiunit.vision.r0m;
import com.oplus.aiunit.vision.t0d;
import com.oplus.aiunit.vision.wb5;
import com.oplus.aiunit.vision.ww1;
import com.oplus.aiunit.vision.x5m;
import com.oplus.aiunit.vision.yta;
import com.oplus.aiunit.vision.yw1;
import com.oplus.gallery.videoeditorpage.R$color;
import com.oplus.gallery.videoeditorpage.R$drawable;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.resource.room.entity.TransitionEntity;
import com.oplus.gallery.videoeditorpage.widget.RoundProgressView;
import com.oplus.gallery.videoeditorpage.widget.adapter.BaseThumbNailRecycleAdapter;
import com.oplus.gallery.videoeditorpage.widget.viewholder.BaseRecycleViewHolder;
import java.util.UUID;

/* loaded from: classes11.dex */
public class TransitionMenuDataAdapter extends BaseThumbNailRecycleAdapter<TransitionEntity> {
    @Override // com.oplus.gallery.videoeditorpage.widget.adapter.BaseRecycleAdapter
    public final int B() {
        return R$layout.videoeditor_transition_menu_item;
    }

    @Override // com.oplus.gallery.videoeditorpage.widget.adapter.BaseRecycleAdapter
    /* renamed from: D */
    public final void onBindViewHolder(BaseRecycleViewHolder baseRecycleViewHolder, int i) {
        boolean z;
        super.onBindViewHolder(baseRecycleViewHolder, i);
        TextView textView = (TextView) baseRecycleViewHolder.D(R$id.icon_text);
        if (textView != null) {
            textView.setTextColor(this.b.getColorStateList(R$color.videoeditor_transition_item_text_color_selector));
            if (i == this.e) {
                z = true;
            } else {
                z = false;
            }
            textView.setSelected(z);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.widget.adapter.BaseRecycleAdapter
    public final void z(@NonNull BaseRecycleViewHolder baseRecycleViewHolder, int i, @NonNull Object obj) {
        Drawable drawable;
        boolean z;
        boolean z2;
        yta yta;
        Bitmap bitmap;
        boolean z3;
        TransitionEntity transitionEntity = (TransitionEntity) obj;
        RelativeLayout relativeLayout = (RelativeLayout) baseRecycleViewHolder.D(R$id.icon_border);
        if (i == this.e) {
            drawable = AppCompatResources.getDrawable(this.b, R$drawable.videoeditor_transition_menu_item_selected_foreground);
        } else {
            drawable = null;
        }
        relativeLayout.setBackground(drawable);
        ImageView imageView = (ImageView) baseRecycleViewHolder.D(R$id.icon_image);
        if (i == this.e) {
            z = true;
        } else {
            z = false;
        }
        imageView.setSelected(z);
        String iconPath = transitionEntity.getIconPath();
        if (iconPath.endsWith(".gif")) {
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            if (hua.f5230a == null) {
                synchronized (hua.class) {
                    if (hua.f5230a == null) {
                        hua.f5230a = new hua();
                    }
                }
            }
            hua hua = hua.f5230a;
            Context context = this.b;
            hua.getClass();
            if (!(context instanceof Activity) || !((Activity) context).isDestroyed()) {
                String b = t0d.b(iconPath, null);
                if (b == null || !t0d.h(b)) {
                    kg8.l("ImageLoader", 3, k03.b("[startLoaderGif] mimeType error: ", b, ", path = ", iconPath), null);
                } else {
                    try {
                        fvi b2 = a.b(context).b(context);
                        b2.getClass();
                        qui F = new qui(b2.f4297a, b2, GifDrawable.class, b2.b).A(fvi.l).F(iconPath);
                        F.getClass();
                        ((qui) F.p(DownsampleStrategy.f1263a, new a28(), true)).e(cl5.b).D(imageView);
                    } catch (Exception e) {
                        kg8.l("ImageLoader", 3, "[startLoaderGif] load error: ", e);
                    }
                }
            } else {
                kg8.l("ImageLoader", 3, "[startLoaderGif] check context error:" + context + ", path:" + iconPath, null);
            }
            imageView.setForeground(AppCompatResources.getDrawable(this.b, R$drawable.videoeditor_transition_menu_icon_foreground));
        } else {
            aua aua = this.g;
            aua.getClass();
            imageView.setTag(transitionEntity);
            wb5 wb5 = new wb5(imageView);
            synchronized (aua) {
                yta = new yta(aua);
                String str = transitionEntity.toString();
                synchronized (aua) {
                    bitmap = yw1.i.get(str);
                }
                imageView.setForeground(null);
            }
            if (bitmap != null) {
                aua.g.post(new ww1(wb5, transitionEntity, bitmap));
            } else {
                x5m x5m = new x5m(0);
                x5m.f11986a = transitionEntity;
                x5m.c = null;
                x5m.b = wb5;
                String transitionEntity2 = transitionEntity.toString();
                if (hyl.a(transitionEntity2)) {
                    x5m.d = UUID.randomUUID().toString();
                } else {
                    x5m.d = transitionEntity2;
                }
                yw1.a aVar = new yw1.a(aua.g, aua.f12742a, x5m, yta);
                if (!aua.b.contains(aVar)) {
                    aua.b.addLast(aVar);
                    aua.d.put(transitionEntity, aVar);
                } else {
                    synchronized (aVar) {
                        synchronized (aVar) {
                            if (aVar.f7893a == 2) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                        }
                    }
                    if (z3) {
                        aVar.f7893a = 0;
                    }
                }
                ImageView imageView2 = wb5.f11630a.get();
                synchronized (aua) {
                    yw1.a aVar2 = aua.c.get(imageView2);
                    aua.b.remove(aVar2);
                    if (aVar2 != null) {
                        synchronized (aVar2) {
                            if (aVar2.f7893a == 1) {
                                aVar2.f7893a = 0;
                                r0m.f fVar = aVar2.b;
                                if (fVar != null) {
                                    fVar.d();
                                }
                            }
                        }
                    }
                    aua.c.put(imageView2, aVar);
                    aua.b();
                }
            }
            imageView.setForeground(null);
        }
        TextView textView = (TextView) baseRecycleViewHolder.D(R$id.icon_text);
        textView.setText(transitionEntity.getName());
        if (i == this.e) {
            z2 = true;
        } else {
            z2 = false;
        }
        textView.setSelected(z2);
        RoundProgressView roundProgressView = (RoundProgressView) baseRecycleViewHolder.D(R$id.download_progress);
        View D = baseRecycleViewHolder.D(R$id.download_icon);
        if (!transitionEntity.isNeedDownloadFile()) {
            D.setVisibility(8);
            roundProgressView.setVisibility(8);
        } else if (transitionEntity.getItemStatus() == 1) {
            D.setVisibility(8);
            roundProgressView.setVisibility(0);
            roundProgressView.setProgress(transitionEntity.getProgress());
        } else {
            D.setVisibility(0);
            roundProgressView.setVisibility(8);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.widget.adapter.BaseRecycleAdapter
    public final void C() {
    }

    @Override // com.oplus.gallery.videoeditorpage.widget.adapter.BaseRecycleAdapter
    public final void E() {
    }
}
