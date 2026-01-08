package com.oplus.gallery.albumsetpage.albumset.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.oplus.aiunit.vision.co;
import com.oplus.aiunit.vision.thc;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MediaAlbumItemView.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016J\u000e\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\tJ\u000e\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eR$\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00118\u0006@BX\u000e¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R(\u0010\u001d\u001a\u0004\u0018\u00010\u00182\b\u0010\u0012\u001a\u0004\u0018\u00010\u00188\u0006@BX\u000e¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010#\u001a\u00020\u001e8BX\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/oplus/gallery/albumsetpage/albumset/view/MediaAlbumItemView;", "Lcom/coui/appcompat/cardlist/COUICardListSelectedItemLayout;", "", "typeText", "", "setTitleText", "Landroid/graphics/drawable/Drawable;", "icon", "setMediaTypeIcon", "", "enabled", "setEnabled", "show", "setItemDividerVisibility", "Landroid/view/View$OnClickListener;", "clickListener", "setActionStatusIconClickListener", "", "<set-?>", "j", "I", "getItemTypeIndex", "()I", "itemTypeIndex", "Lcom/oplus/aiunit/vision/thc;", "k", "Lcom/oplus/aiunit/vision/thc;", "getEntry", "()Lcom/oplus/aiunit/vision/thc;", TrackHelper.KEY_ENTRY, "Landroidx/asynclayoutinflater/view/AsyncLayoutInflater;", "p", "Lkotlin/Lazy;", "getAsyncLayoutInflater", "()Landroidx/asynclayoutinflater/view/AsyncLayoutInflater;", "asyncLayoutInflater", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMediaAlbumItemView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaAlbumItemView.kt\ncom/oplus/gallery/albumsetpage/albumset/view/MediaAlbumItemView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,196:1\n262#2,2:197\n262#2,2:199\n262#2,2:201\n262#2,2:203\n262#2,2:205\n1#3:207\n*S KotlinDebug\n*F\n+ 1 MediaAlbumItemView.kt\ncom/oplus/gallery/albumsetpage/albumset/view/MediaAlbumItemView\n*L\n118#1:197,2\n120#1:199,2\n132#1:201,2\n148#1:203,2\n180#1:205,2\n*E\n"})
/* loaded from: classes8.dex */
public final class MediaAlbumItemView extends COUICardListSelectedItemLayout {
    public static final /* synthetic */ int q = 0;

    /* renamed from: a  reason: collision with root package name */
    public TextView f13309a;
    public TextView b;
    public ImageView c;
    public COUIHintRedDot d;
    public View e;
    public View f;
    public ImageView g;
    public ImageView h;
    public ImageView i;
    public int j;
    public thc k;
    public volatile Boolean l;
    public Boolean m;
    public Boolean n;
    public View.OnClickListener o;
    public final Lazy p;

    /* compiled from: MediaAlbumItemView.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<AsyncLayoutInflater> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final AsyncLayoutInflater invoke() {
            return new AsyncLayoutInflater(this.$context);
        }
    }

    /* compiled from: MediaAlbumItemView.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ thc $entry;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(thc thc) {
            super(0);
            this.$entry = thc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateView: entry : " + this.$entry;
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MediaAlbumItemView(Context context) {
        this(context, null, 0, 14, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final AsyncLayoutInflater getAsyncLayoutInflater() {
        return (AsyncLayoutInflater) this.p.getValue();
    }

    private final void setMediaTypeIcon(Drawable drawable) {
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setBackground(drawable);
        }
    }

    private final void setTitleText(String str) {
        TextView textView = this.b;
        if (textView != null) {
            if (str == null) {
                str = "";
            }
            textView.setText(str);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0094, code lost:
        if (r0 != false) goto L_0x0098;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(com.oplus.aiunit.vision.thc r7) {
        /*
        // Method dump skipped, instructions count: 246
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.albumset.view.MediaAlbumItemView.a(com.oplus.aiunit.vision.thc):void");
    }

    public final thc getEntry() {
        return this.k;
    }

    public final int getItemTypeIndex() {
        return this.j;
    }

    public final void setActionStatusIconClickListener(View.OnClickListener onClickListener) {
        ImageView imageView;
        Intrinsics.checkNotNullParameter(onClickListener, "clickListener");
        this.o = onClickListener;
        if (Intrinsics.areEqual(this.l, Boolean.TRUE) && (imageView = this.i) != null) {
            imageView.setOnClickListener(onClickListener);
        }
    }

    @Override // com.coui.appcompat.preference.ListSelectedItemLayout, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.n = Boolean.valueOf(z);
        if (Intrinsics.areEqual(this.l, Boolean.TRUE)) {
            COUIHintRedDot cOUIHintRedDot = this.d;
            if (cOUIHintRedDot != null) {
                cOUIHintRedDot.setEnabled(z);
            }
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.setEnabled(z);
            }
            TextView textView = this.f13309a;
            if (textView != null) {
                textView.setEnabled(z);
            }
            TextView textView2 = this.b;
            if (textView2 != null) {
                textView2.setEnabled(z);
            }
        }
    }

    public final void setItemDividerVisibility(boolean z) {
        View view;
        int i;
        this.m = Boolean.valueOf(z);
        if (Intrinsics.areEqual(this.l, Boolean.TRUE) && (view = this.f) != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MediaAlbumItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MediaAlbumItemView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ MediaAlbumItemView(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MediaAlbumItemView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = -1;
        this.p = LazyKt.lazy(new a(context));
        getAsyncLayoutInflater().inflate(R$layout.main_media_album_item_layout, null, new co(this));
    }
}
