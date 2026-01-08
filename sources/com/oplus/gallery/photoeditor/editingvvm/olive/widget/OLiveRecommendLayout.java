package com.oplus.gallery.photoeditor.editingvvm.olive.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.oplus.gallery.photoeditor.editingvvm.olive.a;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveRecommendLayout;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveRecommendView;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OLiveRecommendLayout.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/olive/widget/OLiveRecommendLayout;", "Landroid/widget/RelativeLayout;", com.baidu.mapauto.auth.net.a.b, "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class OLiveRecommendLayout extends RelativeLayout {
    public static final /* synthetic */ int f = 0;

    /* renamed from: a  reason: collision with root package name */
    public final OliveCoverRecommendView f14901a;
    public final OliveOrignalRecommendView b;
    public int c;
    public int d;
    public boolean e;

    /* compiled from: OLiveRecommendLayout.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes10.dex */
    public static final class a extends Enum<a> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a COVER = new a("COVER", 0);
        public static final a ORIGINAL = new a("ORIGINAL", 1);

        private static final /* synthetic */ a[] $values() {
            return new a[]{COVER, ORIGINAL};
        }

        static {
            a[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private a(String str, int i) {
        }

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* compiled from: OLiveRecommendLayout.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14902a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.COVER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.ORIGINAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f14902a = iArr;
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OLiveRecommendLayout(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a(a aVar, com.oplus.gallery.photoeditor.editingvvm.olive.a aVar2, int i) {
        OLiveRecommendView oLiveRecommendView;
        int i2 = b.f14902a[aVar.ordinal()];
        if (i2 == 1) {
            oLiveRecommendView = this.f14901a;
        } else if (i2 == 2) {
            oLiveRecommendView = this.b;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        oLiveRecommendView.post(new Runnable(i, oLiveRecommendView, aVar2, aVar) { // from class: com.oplus.aiunit.vision.spd

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ int f10030a;
            public final /* synthetic */ OLiveRecommendView b;
            public final /* synthetic */ a c;
            public final /* synthetic */ boolean d = true;
            public final /* synthetic */ OLiveRecommendLayout.a e;

            {
                this.f10030a = r1;
                this.b = r2;
                this.c = r3;
                this.e = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i3 = OLiveRecommendLayout.f;
                OLiveRecommendView oLiveRecommendView2 = this.b;
                Intrinsics.checkNotNullParameter(oLiveRecommendView2, "$recommendView");
                a aVar3 = this.c;
                Intrinsics.checkNotNullParameter(aVar3, "$oliveEditUIConfig");
                OLiveRecommendLayout.a aVar4 = this.e;
                Intrinsics.checkNotNullParameter(aVar4, "$recommendViewType");
                int width = this.f10030a - (oLiveRecommendView2.getWidth() / 2);
                oLiveRecommendView2.a(aVar3, width);
                boolean z = this.d;
                if (z) {
                    oLiveRecommendView2.show();
                } else {
                    oLiveRecommendView2.hide();
                }
                kg8.c("OLiveRecommendLayout", 3, new com.oplus.gallery.photoeditor.editingvvm.olive.widget.a(z, aVar4, width));
            }
        });
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OLiveRecommendLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OLiveRecommendLayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public OLiveRecommendLayout(android.content.Context r3, android.util.AttributeSet r4, int r5, int r6) {
        /*
            r2 = this;
            r0 = r6 & 2
            if (r0 == 0) goto L_0x0005
            r4 = 0
        L_0x0005:
            r0 = 4
            r6 = r6 & r0
            r1 = 0
            if (r6 == 0) goto L_0x000b
            r5 = r1
        L_0x000b:
            java.lang.String r6 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r6)
            r2.<init>(r3, r4, r5, r1)
            r4 = -1
            r2.c = r4
            r2.d = r4
            r4 = 1
            r2.e = r4
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r3)
            int r5 = com.oplus.gallery.photoeditor.R$layout.olive_edit_recommend_layout
            android.view.View r3 = r3.inflate(r5, r2, r4)
            int r4 = com.oplus.gallery.photoeditor.R$id.olive_edit_olive_cover_recommend_view
            android.view.View r4 = r3.findViewById(r4)
            java.lang.String r5 = "findViewById(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            com.oplus.gallery.photoeditor.editingvvm.olive.widget.OliveCoverRecommendView r4 = (com.oplus.gallery.photoeditor.editingvvm.olive.widget.OliveCoverRecommendView) r4
            r2.f14901a = r4
            int r6 = com.oplus.gallery.photoeditor.R$id.olive_edit_olive_original_recommend_view
            android.view.View r3 = r3.findViewById(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r5)
            com.oplus.gallery.photoeditor.editingvvm.olive.widget.OliveOrignalRecommendView r3 = (com.oplus.gallery.photoeditor.editingvvm.olive.widget.OliveOrignalRecommendView) r3
            r2.b = r3
            r4.setVisibility(r0)
            r3.setVisibility(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveRecommendLayout.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
