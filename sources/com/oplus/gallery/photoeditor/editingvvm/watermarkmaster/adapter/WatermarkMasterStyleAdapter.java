package com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.adapter;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.animation.COUIInEaseInterpolator;
import com.coui.appcompat.cardview.COUICardView;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.coui.appcompat.progressbar.COUICircularProgressBar;
import com.oplus.aiunit.vision.aun;
import com.oplus.aiunit.vision.bt7;
import com.oplus.aiunit.vision.bun;
import com.oplus.aiunit.vision.cun;
import com.oplus.aiunit.vision.dun;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.pzn;
import com.oplus.aiunit.vision.rbb;
import com.oplus.aiunit.vision.ztn;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.business_lib.template.editor.data.ItemStatus;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.adapter.WatermarkMasterStyleAdapter;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* compiled from: WatermarkMasterStyleAdapter.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/adapter/WatermarkMasterStyleAdapter;", "Lcom/oplus/gallery/business_lib/template/editor/adapter/BaseRecyclerAdapter;", "Lcom/oplus/aiunit/vision/pzn;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nWatermarkMasterStyleAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkMasterStyleAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/adapter/WatermarkMasterStyleAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,571:1\n1864#2,3:572\n*S KotlinDebug\n*F\n+ 1 WatermarkMasterStyleAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/adapter/WatermarkMasterStyleAdapter\n*L\n546#1:572,3\n*E\n"})
/* loaded from: classes10.dex */
public final class WatermarkMasterStyleAdapter extends BaseRecyclerAdapter<pzn> {
    public final int o;
    public final int p;
    public final Set<Integer> q;
    public final boolean r;
    public final Integer s;
    public rbb t;
    public AnimatorSet u;
    public AnimatorSet v;
    public final Lazy w;
    public int x;
    public int y;

    /* compiled from: WatermarkMasterStyleAdapter.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15090a;

        static {
            int[] iArr = new int[ItemStatus.values().length];
            try {
                iArr[ItemStatus.READY_LOAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ItemStatus.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f15090a = iArr;
        }
    }

    public WatermarkMasterStyleAdapter() {
        throw null;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public WatermarkMasterStyleAdapter(Context context, int i, int i2, List list, LinkedHashSet linkedHashSet, boolean z, Integer num, int i3) {
        super(context, list);
        linkedHashSet = (i3 & 16) != 0 ? null : linkedHashSet;
        z = (i3 & 32) != 0 ? false : z;
        num = (i3 & 64) != 0 ? null : num;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "data");
        this.o = i;
        this.p = i2;
        this.q = linkedHashSet;
        this.r = z;
        this.s = num;
        this.w = LazyKt.lazy(ztn.INSTANCE);
        this.x = -1;
        this.y = -1;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final void B() {
        this.l = true;
        super.L(F());
        this.l = false;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final int D(int i) {
        Integer num = this.s;
        if (num == null || i != 1) {
            return this.o;
        }
        return num.intValue();
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final void I(int i, int i2, View view) {
        ItemStatus itemStatus = null;
        if (i < 0 || i >= this.c.size()) {
            kg8.s("WatermarkMasterStyleAdapter", 3, null, aun.INSTANCE, 4);
        } else if (!((pzn) this.c.get(i)).h) {
            kg8.c("WatermarkMasterStyleAdapter", 3, bun.INSTANCE);
            BaseRecyclerAdapter.a<T> aVar = this.f;
            if (aVar != 0) {
                aVar.i(view, i, this.c.get(i));
            }
        } else if (i == F()) {
            BaseRecyclerAdapter.a<T> aVar2 = this.f;
            if (aVar2 != 0) {
                aVar2.i(view, i, this.c.get(i));
            }
        } else if (this.r) {
            BaseRecyclerAdapter.a<T> aVar3 = this.f;
            if (aVar3 != 0) {
                aVar3.i(view, i, this.c.get(i));
            }
        } else {
            pzn pzn = (pzn) this.c.get(i);
            if (pzn != null) {
                itemStatus = pzn.getStatus();
            }
            if (itemStatus == ItemStatus.DEFAULT) {
                super.I(i, i2, view);
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    /* renamed from: K */
    public final BaseRecycleViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        BaseRecycleViewHolder K = super.onCreateViewHolder(viewGroup, i);
        Intrinsics.checkNotNullExpressionValue(K, "onCreateViewHolder(...)");
        bt7.a(null, K.itemView, new COUIPressFeedbackHelper(K.itemView.findViewById(R$id.style_item_card_view), 0));
        return K;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final void L(int i) {
        if (i == F()) {
            pzn E = E(i);
            boolean z = false;
            if (E != null && E.isSelected()) {
                z = true;
            }
            if (z) {
                return;
            }
        }
        super.L(i);
    }

    public final int R(String str) {
        Intrinsics.checkNotNullParameter(str, "styleId");
        int i = 0;
        for (T t : this.c) {
            int i2 = i + 1;
            if (Intrinsics.areEqual(t.f8760a, str)) {
                return i;
            }
            i = i2;
        }
        return -1;
    }

    public final Integer S(String str) {
        Intrinsics.checkNotNullParameter(str, "series");
        Iterable iterable = this.c;
        Intrinsics.checkNotNullExpressionValue(iterable, "getData(...)");
        int i = 0;
        for (Object obj : iterable) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (Intrinsics.areEqual(WatermarkMasterStyle.Companion.getSeries(((pzn) obj).f8760a), str)) {
                return Integer.valueOf(i);
            }
            i = i2;
        }
        return null;
    }

    public final void T(ImageView imageView, int i, pzn pzn) {
        if (pzn.getStatus() == ItemStatus.DEFAULT) {
            imageView.setOnClickListener(null);
            imageView.setClickable(false);
            return;
        }
        imageView.setOnClickListener(new View.OnClickListener(i, pzn) { // from class: com.oplus.aiunit.vision.ytn
            public final /* synthetic */ pzn b;

            {
                this.b = r3;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WatermarkMasterStyleAdapter watermarkMasterStyleAdapter = WatermarkMasterStyleAdapter.this;
                Intrinsics.checkNotNullParameter(watermarkMasterStyleAdapter, "this$0");
                pzn pzn2 = this.b;
                Intrinsics.checkNotNullParameter(pzn2, "$item");
                rbb rbb = watermarkMasterStyleAdapter.t;
                if (rbb != null) {
                    rbb.a(pzn2);
                }
            }
        });
    }

    public final void U(String str) {
        Intrinsics.checkNotNullParameter(str, "styleId");
        int R = R(str);
        if (R >= 0) {
            int i = this.x;
            if (R != i) {
                this.y = i;
                this.x = R;
            }
            L(R);
        }
    }

    public final void V(float f, String str) {
        pzn pzn;
        Intrinsics.checkNotNullParameter(str, "styleId");
        int R = R(str);
        if (R >= 0 && (pzn = (pzn) this.c.get(R)) != null) {
            pzn.setStatus(ItemStatus.LOADING);
            pzn.setLoadProgress(f);
            Q(R);
        }
    }

    public final void W(String str, ItemStatus itemStatus) {
        pzn pzn;
        Intrinsics.checkNotNullParameter(str, "styleId");
        Intrinsics.checkNotNullParameter(itemStatus, "status");
        int R = R(str);
        if (R >= 0 && (pzn = (pzn) this.c.get(R)) != null) {
            pzn.setStatus(itemStatus);
            if (itemStatus == ItemStatus.DEFAULT) {
                pzn.setLoadProgress(100.0f);
            } else if (itemStatus == ItemStatus.READY_LOAD) {
                pzn.setLoadProgress(0.0f);
            }
            Q(R);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return WatermarkMasterStyle.Companion.isHasselXPANFrame(((pzn) this.c.get(i)).f8760a) ? 1 : 0;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder, int, com.oplus.aiunit.vision.fy1] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, pzn pzn) {
        ImageView imageView;
        pzn pzn2 = pzn;
        Intrinsics.checkNotNullParameter(pzn2, MapController.ITEM_LAYER_TAG);
        if (baseRecycleViewHolder != null) {
            baseRecycleViewHolder.itemView.setId(pzn2.getViewId());
            baseRecycleViewHolder.itemView.setClickable(pzn2.getStatus() != ItemStatus.LOADING);
            if (pzn2.getImage() != null) {
                ImageView imageView2 = (ImageView) baseRecycleViewHolder.itemView.findViewById(R$id.style_item_view);
                if (imageView2 != null) {
                    imageView2.setImageBitmap(pzn2.getImage());
                }
            } else {
                ImageView imageView3 = (ImageView) baseRecycleViewHolder.itemView.findViewById(R$id.style_item_view);
                if (imageView3 != null) {
                    imageView3.setBackgroundResource(pzn2.getIconResId());
                }
            }
            boolean z = this.r;
            if (z && !((Boolean) this.w.getValue()).booleanValue()) {
                ((TextView) baseRecycleViewHolder.itemView.findViewById(R$id.tv_watermark_in_use_tips)).setBackgroundResource(R$drawable.watermark_camera_style_list_item_in_use_tips_background_not_hassel);
            }
            View findViewById = baseRecycleViewHolder.itemView.findViewById(R$id.style_item_head);
            int i2 = 8;
            if (findViewById != null) {
                findViewById.setVisibility(i == 0 ? 0 : 8);
            }
            ImageView imageView4 = (ImageView) baseRecycleViewHolder.itemView.findViewById(R$id.style_item_divider_tv);
            ImageView imageView5 = (ImageView) baseRecycleViewHolder.itemView.findViewById(R$id.style_item_divider_iv);
            Set<Integer> set = this.q;
            int i3 = set != null && set.contains(Integer.valueOf(i)) ? 0 : 8;
            if (imageView4 != null) {
                imageView4.setVisibility(i3);
            }
            if (imageView5 != null) {
                imageView5.setVisibility(i3);
            }
            View view = baseRecycleViewHolder.itemView;
            int i4 = R$id.style_item_mask;
            View findViewById2 = view.findViewById(i4);
            if (findViewById2 != null) {
                Intrinsics.checkNotNull(findViewById2);
                findViewById2.setClickable(false);
            }
            int i5 = a.f15090a[pzn2.getStatus().ordinal()];
            if (i5 == 1) {
                if (!z) {
                    ((COUICardView) baseRecycleViewHolder.itemView.findViewById(R$id.style_item_card_view)).setBackgroundResource(17170445);
                } else {
                    ((COUICardView) baseRecycleViewHolder.itemView.findViewById(R$id.style_item_card_view)).setBackgroundResource(17170445);
                    ((TextView) baseRecycleViewHolder.itemView.findViewById(R$id.tv_watermark_in_use_tips)).setVisibility(8);
                }
                View findViewById3 = baseRecycleViewHolder.itemView.findViewById(i4);
                if (findViewById3 != null) {
                    findViewById3.setVisibility(0);
                }
                View findViewById4 = baseRecycleViewHolder.itemView.findViewById(R$id.style_item_loading);
                if (findViewById4 != null) {
                    findViewById4.setVisibility(8);
                }
                COUICircularProgressBar cOUICircularProgressBar = (COUICircularProgressBar) baseRecycleViewHolder.itemView.findViewById(R$id.download_progress_bar);
                cOUICircularProgressBar.setVisibility(8);
                cOUICircularProgressBar.setProgress(MathKt.roundToInt(pzn2.getLoadProgress()), false);
                ImageView imageView6 = (ImageView) baseRecycleViewHolder.itemView.findViewById(R$id.style_item_edit);
                if (imageView6 != null) {
                    imageView6.setImageResource(R$drawable.picture3d_editor_ic_watermark_master_download);
                    T(imageView6, i, pzn2);
                    imageView6.setVisibility(0);
                }
            } else if (i5 != 2) {
                if (pzn2.isSelected()) {
                    if (!z) {
                        ((COUICardView) baseRecycleViewHolder.itemView.findViewById(R$id.style_item_card_view)).setBackgroundResource(this.p);
                    } else {
                        ((COUICardView) baseRecycleViewHolder.itemView.findViewById(R$id.style_item_card_view)).setBackgroundResource(17170445);
                        ((TextView) baseRecycleViewHolder.itemView.findViewById(R$id.tv_watermark_in_use_tips)).setVisibility(0);
                    }
                    COUICircularProgressBar cOUICircularProgressBar2 = (COUICircularProgressBar) baseRecycleViewHolder.itemView.findViewById(R$id.download_progress_bar);
                    cOUICircularProgressBar2.setVisibility(8);
                    cOUICircularProgressBar2.setProgress(MathKt.roundToInt(pzn2.getLoadProgress()), false);
                    if (z || this.x != i) {
                        ImageView imageView7 = (ImageView) baseRecycleViewHolder.itemView.findViewById(i4);
                        if (imageView7 != null) {
                            imageView7.setVisibility(z ? 8 : 0);
                        }
                        View findViewById5 = baseRecycleViewHolder.itemView.findViewById(R$id.style_item_loading);
                        if (findViewById5 != null) {
                            findViewById5.setVisibility(8);
                        }
                        ImageView imageView8 = (ImageView) baseRecycleViewHolder.itemView.findViewById(R$id.style_item_edit);
                        if (!z) {
                            imageView8.setImageResource(R$drawable.picture3d_editor_ic_watermark_master_edit);
                            Intrinsics.checkNotNull(imageView8);
                            T(imageView8, i, pzn2);
                            i2 = 0;
                        }
                        imageView8.setVisibility(i2);
                    } else {
                        ImageView imageView9 = (ImageView) baseRecycleViewHolder.itemView.findViewById(R$id.style_item_edit);
                        imageView9.setImageResource(R$drawable.picture3d_editor_ic_watermark_master_edit);
                        Intrinsics.checkNotNull(imageView9);
                        T(imageView9, i, pzn2);
                    }
                } else {
                    if (!z) {
                        ((COUICardView) baseRecycleViewHolder.itemView.findViewById(R$id.style_item_card_view)).setBackgroundResource(17170445);
                    } else {
                        ((COUICardView) baseRecycleViewHolder.itemView.findViewById(R$id.style_item_card_view)).setBackgroundResource(17170445);
                        ((TextView) baseRecycleViewHolder.itemView.findViewById(R$id.tv_watermark_in_use_tips)).setVisibility(8);
                    }
                    ImageView imageView10 = (ImageView) baseRecycleViewHolder.itemView.findViewById(i4);
                    if (imageView10 != null) {
                        imageView10.setVisibility(8);
                    }
                    View findViewById6 = baseRecycleViewHolder.itemView.findViewById(R$id.style_item_loading);
                    if (findViewById6 != null) {
                        findViewById6.setVisibility(8);
                    }
                    COUICircularProgressBar cOUICircularProgressBar3 = (COUICircularProgressBar) baseRecycleViewHolder.itemView.findViewById(R$id.download_progress_bar);
                    cOUICircularProgressBar3.setVisibility(8);
                    cOUICircularProgressBar3.setProgress(MathKt.roundToInt(pzn2.getLoadProgress()), false);
                    View findViewById7 = baseRecycleViewHolder.itemView.findViewById(R$id.style_item_edit);
                    if (findViewById7 != null) {
                        findViewById7.setVisibility(8);
                    }
                }
                if (!pzn2.h && (imageView = (ImageView) baseRecycleViewHolder.itemView.findViewById(i4)) != null) {
                    imageView.setVisibility(0);
                }
                if (!z) {
                    int i6 = this.x;
                    if (i == i6) {
                        boolean z2 = i6 != this.y;
                        ImageView imageView11 = (ImageView) baseRecycleViewHolder.findViewById(R$id.style_item_edit);
                        View findViewById8 = baseRecycleViewHolder.findViewById(i4);
                        if (!z2) {
                            if (imageView11 != null) {
                                imageView11.setVisibility(0);
                            }
                            if (imageView11 != null) {
                                imageView11.setImageResource(R$drawable.picture3d_editor_ic_watermark_master_edit);
                            }
                            if (findViewById8 != null) {
                                findViewById8.setVisibility(0);
                                return;
                            }
                            return;
                        }
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(imageView11, "alpha", 0.0f, 1.0f);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(findViewById8, "alpha", 0.0f, 0.4f);
                        if (imageView11 != null) {
                            imageView11.setVisibility(0);
                        }
                        if (findViewById8 != null) {
                            findViewById8.setVisibility(0);
                        }
                        AnimatorSet animatorSet = this.u;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        AnimatorSet animatorSet2 = this.u;
                        if (animatorSet2 == null) {
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.u = animatorSet3;
                            animatorSet3.setDuration(250L);
                            animatorSet3.setInterpolator(new COUIInEaseInterpolator());
                            animatorSet3.addListener(new cun(imageView11, this));
                            animatorSet3.playTogether(ofFloat, ofFloat2);
                            animatorSet3.setStartDelay(0);
                            animatorSet3.start();
                            return;
                        }
                        animatorSet2.start();
                    } else if (i == this.y) {
                        boolean z3 = pzn2.h;
                        ImageView imageView12 = (ImageView) baseRecycleViewHolder.findViewById(R$id.style_item_edit);
                        View findViewById9 = baseRecycleViewHolder.findViewById(i4);
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(imageView12, "alpha", 1.0f, 0.0f);
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(findViewById9, "alpha", 0.4f, 0.0f);
                        if (imageView12 != null) {
                            imageView12.setVisibility(0);
                        }
                        if (findViewById9 != null) {
                            findViewById9.setVisibility(0);
                        }
                        AnimatorSet animatorSet4 = this.v;
                        if (animatorSet4 != null) {
                            animatorSet4.cancel();
                        }
                        AnimatorSet animatorSet5 = this.v;
                        if (animatorSet5 == null) {
                            AnimatorSet animatorSet6 = new AnimatorSet();
                            this.v = animatorSet6;
                            animatorSet6.setDuration(250L);
                            animatorSet6.setInterpolator(new COUIInEaseInterpolator());
                            animatorSet6.addListener(new dun(imageView12, z3, findViewById9, this));
                            ArrayList arrayList = new ArrayList();
                            Intrinsics.checkNotNull(ofFloat3);
                            arrayList.add(ofFloat3);
                            if (z3) {
                                Intrinsics.checkNotNull(ofFloat4);
                                arrayList.add(ofFloat4);
                            }
                            animatorSet6.playTogether(arrayList);
                            animatorSet6.setStartDelay(0);
                            animatorSet6.start();
                            return;
                        }
                        animatorSet5.start();
                    }
                }
            } else {
                if (!z) {
                    ((COUICardView) baseRecycleViewHolder.itemView.findViewById(R$id.style_item_card_view)).setBackgroundResource(17170445);
                } else {
                    ((COUICardView) baseRecycleViewHolder.itemView.findViewById(R$id.style_item_card_view)).setBackgroundResource(17170445);
                    ((TextView) baseRecycleViewHolder.itemView.findViewById(R$id.tv_watermark_in_use_tips)).setVisibility(8);
                }
                View findViewById10 = baseRecycleViewHolder.itemView.findViewById(i4);
                if (findViewById10 != null) {
                    findViewById10.setOnClickListener(null);
                    findViewById10.setVisibility(0);
                }
                View findViewById11 = baseRecycleViewHolder.itemView.findViewById(R$id.style_item_loading);
                if (findViewById11 != null) {
                    findViewById11.setVisibility(8);
                }
                COUICircularProgressBar cOUICircularProgressBar4 = (COUICircularProgressBar) baseRecycleViewHolder.itemView.findViewById(R$id.download_progress_bar);
                if (cOUICircularProgressBar4.getProgress() == 0) {
                    cOUICircularProgressBar4.setProgress(MathKt.roundToInt(pzn2.getLoadProgress()), false);
                } else {
                    cOUICircularProgressBar4.setProgress(MathKt.roundToInt(pzn2.getLoadProgress()));
                }
                cOUICircularProgressBar4.setVisibility(0);
                View findViewById12 = baseRecycleViewHolder.itemView.findViewById(R$id.style_item_edit);
                if (findViewById12 != null) {
                    findViewById12.setVisibility(8);
                }
            }
        }
    }
}
