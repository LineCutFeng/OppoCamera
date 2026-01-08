package com.oplus.gallery.photoeditor.editingvvm.pmsticker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.oplus.aiunit.vision.feh;
import com.oplus.aiunit.vision.geh;
import com.oplus.aiunit.vision.heh;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PmStickerLinearListView.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\r"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/pmsticker/PmStickerLinearListView;", "Lcom/oplus/aiunit/vision/feh;", "Lcom/oplus/gallery/business_lib/template/editor/widget/EditorLinearListView;", "Lcom/oplus/aiunit/vision/geh;", "uiController", "", "setUiController", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPmStickerLinearListView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PmStickerLinearListView.kt\ncom/oplus/gallery/photoeditor/editingvvm/pmsticker/PmStickerLinearListView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,72:1\n350#2,7:73\n1#3:80\n*S KotlinDebug\n*F\n+ 1 PmStickerLinearListView.kt\ncom/oplus/gallery/photoeditor/editingvvm/pmsticker/PmStickerLinearListView\n*L\n56#1:73,7\n*E\n"})
/* loaded from: classes10.dex */
public final class PmStickerLinearListView extends EditorLinearListView implements feh {
    public final PmStickerAdapter F;

    /* compiled from: PmStickerLinearListView.kt */
    /* loaded from: classes10.dex */
    public static final class a implements BaseRecyclerAdapter.a<heh> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ geh f14968a;

        public a(geh geh) {
            this.f14968a = geh;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final /* bridge */ /* synthetic */ void H(View view, int i, heh heh) {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final /* bridge */ /* synthetic */ void J(View view, int i, heh heh) {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void i(View view, int i, heh heh) {
            this.f14968a.Q(i, heh);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PmStickerLinearListView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView, androidx.recyclerview.widget.RecyclerView
    public final void scrollToPosition(int i) {
        super.scrollToPosition(i);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PmStickerLinearListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        PmStickerAdapter pmStickerAdapter = new PmStickerAdapter(context, new ArrayList());
        pmStickerAdapter.l = false;
        this.F = pmStickerAdapter;
        setAdapter(pmStickerAdapter);
        setItemChangeAnimationEnable(false);
        setHorizontalFlingFriction(5.0f);
    }

    public void setUiController(geh geh) {
        Intrinsics.checkNotNullParameter(geh, "uiController");
        this.F.f = new a(geh);
    }
}
