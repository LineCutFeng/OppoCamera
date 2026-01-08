package com.oplus.gallery.videoeditorpage.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import androidx.annotation.AttrRes;
import com.coui.appcompat.chip.COUIChip;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.ee6;
import com.oplus.aiunit.vision.is6;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.rok;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BottomActionBar.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0003\u0005\u000e\u0016R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR.\u0010\u0014\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u001c\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010$\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0017\u0010*\u001a\u00020%8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R$\u0010,\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00062"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/widget/BottomActionBar;", "Landroid/widget/RelativeLayout;", "Landroid/view/View$OnClickListener;", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "", com.baidu.mapauto.auth.net.a.b, "Z", "getButtonsClickable", "()Z", "setButtonsClickable", "(Z)V", "buttonsClickable", "", "value", "b", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "title", "Lcom/oplus/gallery/videoeditorpage/widget/BottomActionBar$a;", "c", "Lcom/oplus/gallery/videoeditorpage/widget/BottomActionBar$a;", "getItemClickListener", "()Lcom/oplus/gallery/videoeditorpage/widget/BottomActionBar$a;", "setItemClickListener", "(Lcom/oplus/gallery/videoeditorpage/widget/BottomActionBar$a;)V", "itemClickListener", "Lcom/oplus/gallery/videoeditorpage/widget/BottomActionBar$b;", "d", "Lcom/oplus/gallery/videoeditorpage/widget/BottomActionBar$b;", "getApplyAllListener", "()Lcom/oplus/gallery/videoeditorpage/widget/BottomActionBar$b;", "setApplyAllListener", "(Lcom/oplus/gallery/videoeditorpage/widget/BottomActionBar$b;)V", "applyAllListener", "Lcom/coui/appcompat/textview/COUITextView;", "g", "Lcom/coui/appcompat/textview/COUITextView;", "getTitleView", "()Lcom/coui/appcompat/textview/COUITextView;", "titleView", "Lcom/oplus/gallery/videoeditorpage/widget/BottomActionBar$c;", "checkedChangeListener", "Lcom/oplus/gallery/videoeditorpage/widget/BottomActionBar$c;", "getCheckedChangeListener", "()Lcom/oplus/gallery/videoeditorpage/widget/BottomActionBar$c;", "setCheckedChangeListener", "(Lcom/oplus/gallery/videoeditorpage/widget/BottomActionBar$c;)V", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class BottomActionBar extends RelativeLayout implements View.OnClickListener, CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public boolean f15870a;
    public String b;
    public a c;
    public b d;
    public final COUITextView e;
    public final COUITextView f;
    public final COUITextView g;
    public final COUIChip h;

    /* compiled from: BottomActionBar.kt */
    /* loaded from: classes11.dex */
    public interface a {
    }

    /* compiled from: BottomActionBar.kt */
    /* loaded from: classes11.dex */
    public interface b {
    }

    /* compiled from: BottomActionBar.kt */
    /* loaded from: classes11.dex */
    public interface c {
    }

    /* compiled from: BottomActionBar.kt */
    /* loaded from: classes11.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isChecked;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z) {
            super(0);
            this.$isChecked = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onCheckedChanged] isChecked: " + this.$isChecked;
        }
    }

    /* compiled from: BottomActionBar.kt */
    /* loaded from: classes11.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ BottomActionBar this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(BottomActionBar bottomActionBar) {
            super(0);
            this.this$0 = bottomActionBar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onClick] itemClickListener: " + this.this$0.getItemClickListener();
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BottomActionBar(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a(boolean z) {
        int i;
        int i2 = 8;
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        this.g.setVisibility(i);
        if (z) {
            i2 = 0;
        }
        this.h.setVisibility(i2);
    }

    public final b getApplyAllListener() {
        return this.d;
    }

    public final boolean getButtonsClickable() {
        return this.f15870a;
    }

    public final c getCheckedChangeListener() {
        return null;
    }

    public final a getItemClickListener() {
        return this.c;
    }

    public final String getTitle() {
        return this.b;
    }

    public final COUITextView getTitleView() {
        return this.g;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(compoundButton, "buttonView");
        kg8.c("BottomActionBar", 3, new d(z));
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Intrinsics.checkNotNullParameter(view, "v");
        kg8.c("BottomActionBar", 3, new e(this));
        if (view.getId() == R$id.editor_id_title_checkbox) {
            b bVar = this.d;
            if (bVar != null) {
                ((EditorBaseUIController) ((rok) bVar).f9561a).e0();
                return;
            }
            return;
        }
        a aVar = this.c;
        if (aVar != null) {
            is6 is6 = (is6) aVar;
            if (e8k.g()) {
                kg8.b("EditorStateManager", 3, "[onActionItemClick]:isFastDoubleClick. ");
                return;
            }
            ee6 d2 = is6.d();
            kg8.d("EditorStateManager", "onActionItemClick, state = " + d2 + ", view = " + view);
            int id = view.getId();
            if (id == R$id.editor_id_action_cancel) {
                kg8.d("EditorStateManager", "onActionItemClick.editor_id_action_cancel, state = " + d2);
                if (d2 != null) {
                    d2.N();
                }
            } else if (id == R$id.editor_id_action_done) {
                kg8.d("EditorStateManager", "onActionItemClick.editor_id_action_done, state = " + d2);
                if (d2 != null) {
                    d2.O();
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "ev");
        if (!this.f15870a || super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override // android.widget.RelativeLayout, android.view.View, android.view.ViewGroup
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        COUITextView cOUITextView = this.e;
        int width = cOUITextView.getWidth();
        COUITextView cOUITextView2 = this.f;
        if (width < cOUITextView2.getWidth()) {
            cOUITextView.setWidth(cOUITextView2.getWidth());
        } else if (cOUITextView.getWidth() > cOUITextView2.getWidth()) {
            cOUITextView2.setWidth(cOUITextView.getWidth());
        }
    }

    public final void setApplyAllListener(b bVar) {
        this.d = bVar;
    }

    public final void setButtonsClickable(boolean z) {
        this.f15870a = z;
    }

    public final void setItemClickListener(a aVar) {
        this.c = aVar;
    }

    public final void setTitle(String str) {
        if (str != null && !Intrinsics.areEqual(str, this.b)) {
            this.g.setText(str);
            this.b = str;
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BottomActionBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BottomActionBar(Context context, AttributeSet attributeSet, @AttrRes int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0088 A[Catch: all -> 0x00d1, TryCatch #0 {all -> 0x00d1, blocks: (B:9:0x0070, B:11:0x0078, B:19:0x0088, B:20:0x008b, B:22:0x0093, B:30:0x00a3, B:31:0x00a6, B:33:0x00ae, B:40:0x00bc, B:41:0x00bf, B:43:0x00c7), top: B:49:0x0070 }] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0093 A[Catch: all -> 0x00d1, TryCatch #0 {all -> 0x00d1, blocks: (B:9:0x0070, B:11:0x0078, B:19:0x0088, B:20:0x008b, B:22:0x0093, B:30:0x00a3, B:31:0x00a6, B:33:0x00ae, B:40:0x00bc, B:41:0x00bf, B:43:0x00c7), top: B:49:0x0070 }] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00a3 A[Catch: all -> 0x00d1, TryCatch #0 {all -> 0x00d1, blocks: (B:9:0x0070, B:11:0x0078, B:19:0x0088, B:20:0x008b, B:22:0x0093, B:30:0x00a3, B:31:0x00a6, B:33:0x00ae, B:40:0x00bc, B:41:0x00bf, B:43:0x00c7), top: B:49:0x0070 }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00ae A[Catch: all -> 0x00d1, TryCatch #0 {all -> 0x00d1, blocks: (B:9:0x0070, B:11:0x0078, B:19:0x0088, B:20:0x008b, B:22:0x0093, B:30:0x00a3, B:31:0x00a6, B:33:0x00ae, B:40:0x00bc, B:41:0x00bf, B:43:0x00c7), top: B:49:0x0070 }] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00bc A[Catch: all -> 0x00d1, TryCatch #0 {all -> 0x00d1, blocks: (B:9:0x0070, B:11:0x0078, B:19:0x0088, B:20:0x008b, B:22:0x0093, B:30:0x00a3, B:31:0x00a6, B:33:0x00ae, B:40:0x00bc, B:41:0x00bf, B:43:0x00c7), top: B:49:0x0070 }] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00c7 A[Catch: all -> 0x00d1, TRY_LEAVE, TryCatch #0 {all -> 0x00d1, blocks: (B:9:0x0070, B:11:0x0078, B:19:0x0088, B:20:0x008b, B:22:0x0093, B:30:0x00a3, B:31:0x00a6, B:33:0x00ae, B:40:0x00bc, B:41:0x00bf, B:43:0x00c7), top: B:49:0x0070 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public BottomActionBar(android.content.Context r8, android.util.AttributeSet r9, int r10, int r11) {
        /*
            r7 = this;
            r0 = r11 & 2
            if (r0 == 0) goto L_0x0005
            r9 = 0
        L_0x0005:
            r11 = r11 & 4
            r0 = 0
            if (r11 == 0) goto L_0x000b
            r10 = r0
        L_0x000b:
            java.lang.String r11 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r11)
            r7.<init>(r8, r9, r10, r0)
            r11 = 1
            r7.f15870a = r11
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r8)
            int r2 = com.oplus.gallery.videoeditorpage.R$layout.videoeditor_base_bottom_action_bar_layout
            android.view.View r1 = r1.inflate(r2, r7, r11)
            int r2 = com.oplus.gallery.videoeditorpage.R$id.editor_id_action_cancel
            android.view.View r2 = r1.findViewById(r2)
            java.lang.String r3 = "findViewById(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            com.coui.appcompat.textview.COUITextView r2 = (com.coui.appcompat.textview.COUITextView) r2
            r7.e = r2
            r2.setOnClickListener(r7)
            int r4 = com.oplus.gallery.videoeditorpage.R$id.editor_id_action_done
            android.view.View r4 = r1.findViewById(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r3)
            com.coui.appcompat.textview.COUITextView r4 = (com.coui.appcompat.textview.COUITextView) r4
            r7.f = r4
            r4.setOnClickListener(r7)
            int r5 = com.oplus.gallery.videoeditorpage.R$id.editor_id_title
            android.view.View r5 = r1.findViewById(r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r3)
            com.coui.appcompat.textview.COUITextView r5 = (com.coui.appcompat.textview.COUITextView) r5
            r7.g = r5
            int r6 = com.oplus.gallery.videoeditorpage.R$id.editor_id_title_checkbox
            android.view.View r1 = r1.findViewById(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            com.coui.appcompat.chip.COUIChip r1 = (com.coui.appcompat.chip.COUIChip) r1
            r7.h = r1
            r1.setOnCheckedChangeListener(r7)
            r1.setOnClickListener(r7)
            r1.setChecked(r11)
            int[] r7 = com.oplus.gallery.videoeditorpage.R$styleable.BottomActionBar
            android.content.res.TypedArray r7 = r8.obtainStyledAttributes(r9, r7, r10, r0)
            java.lang.String r8 = "obtainStyledAttributes(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r8)
            int r8 = com.oplus.gallery.videoeditorpage.R$styleable.BottomActionBar_actionCancelText     // Catch: all -> 0x00d1
            java.lang.String r8 = r7.getString(r8)     // Catch: all -> 0x00d1
            if (r8 == 0) goto L_0x0085
            int r9 = r8.length()     // Catch: all -> 0x00d1
            if (r9 <= 0) goto L_0x0080
            r9 = r11
            goto L_0x0081
        L_0x0080:
            r9 = r0
        L_0x0081:
            if (r9 != r11) goto L_0x0085
            r9 = r11
            goto L_0x0086
        L_0x0085:
            r9 = r0
        L_0x0086:
            if (r9 == 0) goto L_0x008b
            r2.setText(r8)     // Catch: all -> 0x00d1
        L_0x008b:
            int r8 = com.oplus.gallery.videoeditorpage.R$styleable.BottomActionBar_actionDoneText     // Catch: all -> 0x00d1
            java.lang.String r8 = r7.getString(r8)     // Catch: all -> 0x00d1
            if (r8 == 0) goto L_0x00a0
            int r9 = r8.length()     // Catch: all -> 0x00d1
            if (r9 <= 0) goto L_0x009b
            r9 = r11
            goto L_0x009c
        L_0x009b:
            r9 = r0
        L_0x009c:
            if (r9 != r11) goto L_0x00a0
            r9 = r11
            goto L_0x00a1
        L_0x00a0:
            r9 = r0
        L_0x00a1:
            if (r9 == 0) goto L_0x00a6
            r4.setText(r8)     // Catch: all -> 0x00d1
        L_0x00a6:
            int r8 = com.oplus.gallery.videoeditorpage.R$styleable.BottomActionBar_titleText     // Catch: all -> 0x00d1
            java.lang.String r8 = r7.getString(r8)     // Catch: all -> 0x00d1
            if (r8 == 0) goto L_0x00ba
            int r9 = r8.length()     // Catch: all -> 0x00d1
            if (r9 <= 0) goto L_0x00b6
            r9 = r11
            goto L_0x00b7
        L_0x00b6:
            r9 = r0
        L_0x00b7:
            if (r9 != r11) goto L_0x00ba
            r0 = r11
        L_0x00ba:
            if (r0 == 0) goto L_0x00bf
            r5.setText(r8)     // Catch: all -> 0x00d1
        L_0x00bf:
            int r8 = com.oplus.gallery.videoeditorpage.R$styleable.BottomActionBar_titleTintColor     // Catch: all -> 0x00d1
            android.content.res.ColorStateList r8 = r7.getColorStateList(r8)     // Catch: all -> 0x00d1
            if (r8 == 0) goto L_0x00cd
            r5.setTextColor(r8)     // Catch: all -> 0x00d1
            r5.setBackgroundTintList(r8)     // Catch: all -> 0x00d1
        L_0x00cd:
            r7.recycle()
            return
        L_0x00d1:
            r8 = move-exception
            r7.recycle()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.widget.BottomActionBar.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }

    public final void setCheckedChangeListener(c cVar) {
    }
}
