package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.ViewGroup;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.R$array;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.photoeditor.widget.EditorBottomActionBar;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.ClipRatio;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.common.GifSynthesisDataManager;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.ratio.GifSynthesisRatioUIController$initTabView$1;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: GifSynthesisRatioUIController.kt */
@SourceDebugExtension({"SMAP\nGifSynthesisRatioUIController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GifSynthesisRatioUIController.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/ratio/GifSynthesisRatioUIController\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,241:1\n11065#2:242\n11400#2,3:243\n37#3,2:246\n*S KotlinDebug\n*F\n+ 1 GifSynthesisRatioUIController.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/ratio/GifSynthesisRatioUIController\n*L\n226#1:242\n226#1:243,3\n229#1:246,2\n*E\n"})
/* loaded from: classes10.dex */
public final class l49 extends pe6 {
    public GifSynthesisRatioUIController$initTabView$1 A;
    public int B;
    public GifSynthesisViewModel C;

    /* compiled from: GifSynthesisRatioUIController.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f6611a;

        static {
            int[] iArr = new int[ClipRatio.values().length];
            try {
                iArr[ClipRatio.RATIO_1X1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ClipRatio.RATIO_4X3.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ClipRatio.RATIO_3X4.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ClipRatio.RATIO_16X9.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ClipRatio.RATIO_9X16.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f6611a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l49(q8h q8h, ViewGroup viewGroup, zd6 zd6) {
        super(q8h, viewGroup, zd6);
        Intrinsics.checkNotNullParameter(q8h, "context");
        this.b = CollectionsKt.listOf(Integer.valueOf(R$id.ratio_horizontal_list));
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int Q() {
        return R$string.picture_gif_synthesis_preview_ratio;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int U(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (kw6.t(bVar)) {
            return R$layout.picture3d_gif_synthesis_ratio_toolbar_landscape;
        }
        return R$layout.picture3d_gif_synthesis_ratio_toolbar;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final boolean X() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void e0() {
        k49 k49;
        r86 r86;
        GifSynthesisViewModel gifSynthesisViewModel;
        ClipRatio clipRatio;
        int i;
        GifSynthesisDataManager gifSynthesisDataManager;
        zd6 zd6 = this.p;
        GifSynthesisRatioUIController$initTabView$1 gifSynthesisRatioUIController$initTabView$1 = null;
        if (zd6 instanceof k49) {
            k49 = (k49) zd6;
        } else {
            k49 = null;
        }
        if (k49 != null) {
            r86 = k49.b;
        } else {
            r86 = null;
        }
        if (r86 == null || (gifSynthesisDataManager = r86.H) == null) {
            gifSynthesisViewModel = null;
        } else {
            gifSynthesisViewModel = gifSynthesisDataManager.b();
        }
        this.C = gifSynthesisViewModel;
        PhotoEditorView photoEditorView = zd6.c;
        int i2 = 1;
        photoEditorView.Y = true;
        photoEditorView.t();
        EditorLinearListView editorLinearListView = (EditorLinearListView) this.g.findViewById(R$id.ratio_horizontal_list);
        this.o = editorLinearListView;
        if (editorLinearListView != null) {
            editorLinearListView.setOverScrollEnable(true);
        }
        EditorLinearListView editorLinearListView2 = this.o;
        if (editorLinearListView2 != null) {
            editorLinearListView2.setHorizontalFlingFriction(4.0f);
        }
        this.o.s = true;
        int i3 = R$array.picture_gif_synthesis_ratio_id_array;
        int i4 = R$array.picture_gif_synthesis_ratio_icon_array;
        int i5 = R$array.picture_gif_synthesis_ratio_text_array;
        Context context = this.c;
        GifSynthesisRatioUIController$initTabView$1 gifSynthesisRatioUIController$initTabView$12 = new GifSynthesisRatioUIController$initTabView$1(this, context, kw6.o(context, i3, i4, i5));
        this.A = gifSynthesisRatioUIController$initTabView$12;
        gifSynthesisRatioUIController$initTabView$12.f = new o49(this);
        gifSynthesisRatioUIController$initTabView$12.l = false;
        GifSynthesisViewModel gifSynthesisViewModel2 = this.C;
        if (gifSynthesisViewModel2 != null) {
            clipRatio = gifSynthesisViewModel2.c;
        } else {
            clipRatio = null;
        }
        if (clipRatio == null) {
            i = -1;
        } else {
            i = a.f6611a[clipRatio.ordinal()];
        }
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                i2 = 3;
                if (i != 3) {
                    i2 = 4;
                    if (i != 4) {
                        i2 = 5;
                        if (i != 5) {
                            i2 = 0;
                        }
                    }
                }
            }
        }
        this.B = i2;
        int coerceAtLeast = RangesKt.coerceAtLeast(i2, 0);
        EditorLinearListView editorLinearListView3 = this.o;
        if (editorLinearListView3 != null) {
            editorLinearListView3.smoothScrollToPosition(coerceAtLeast);
            editorLinearListView3.setKeepFocusItemPosition(coerceAtLeast);
        }
        GifSynthesisRatioUIController$initTabView$1 gifSynthesisRatioUIController$initTabView$13 = this.A;
        if (gifSynthesisRatioUIController$initTabView$13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menuAdapter");
            gifSynthesisRatioUIController$initTabView$13 = null;
        }
        gifSynthesisRatioUIController$initTabView$13.L(this.B);
        EditorLinearListView editorLinearListView4 = this.o;
        if (editorLinearListView4 != null) {
            GifSynthesisRatioUIController$initTabView$1 gifSynthesisRatioUIController$initTabView$14 = this.A;
            if (gifSynthesisRatioUIController$initTabView$14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("menuAdapter");
            } else {
                gifSynthesisRatioUIController$initTabView$1 = gifSynthesisRatioUIController$initTabView$14;
            }
            editorLinearListView4.setAdapter(gifSynthesisRatioUIController$initTabView$1);
        }
        EditorBottomActionBar editorBottomActionBar = this.k;
        if (editorBottomActionBar != null) {
            editorBottomActionBar.f();
        }
    }
}
